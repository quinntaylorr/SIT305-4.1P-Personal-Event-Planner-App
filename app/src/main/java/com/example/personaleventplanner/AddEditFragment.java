package com.example.personaleventplanner;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class AddEditFragment extends Fragment {

    EditText titleInput, locationInput;
    Spinner categorySpinner;
    Button dateBtn, timeBtn, saveBtn;
    TextView dateText, timeText, heading;

    EventDao dao;
    Event currentEvent = null;

    String pickedDate = "";
    String pickedTime = "";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_add_edit, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // find all the views
        heading = view.findViewById(R.id.tvHeading);
        titleInput = view.findViewById(R.id.etTitle);
        locationInput = view.findViewById(R.id.etLocation);
        categorySpinner = view.findViewById(R.id.spinnerCategory);
        dateBtn = view.findViewById(R.id.btnPickDate);
        timeBtn = view.findViewById(R.id.btnPickTime);
        saveBtn = view.findViewById(R.id.btnSave);
        dateText = view.findViewById(R.id.tvSelectedDate);
        timeText = view.findViewById(R.id.tvSelectedTime);

        // database
        dao = EventDatabase.getInstance(requireContext()).eventDao();

        // set up the category dropdown
        String[] types = {"Work", "Social", "Travel", "Personal", "Other"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, types);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categorySpinner.setAdapter(spinnerAdapter);

        // if we got an event id passed in, we are editing not creating
        if (getArguments() != null && getArguments().containsKey("eventId")) {
            int id = getArguments().getInt("eventId");
            currentEvent = dao.getEventById(id);

            if (currentEvent != null) {
                // fill in the form with existing data
                heading.setText("Edit Event");
                titleInput.setText(currentEvent.title);
                locationInput.setText(currentEvent.location);

                // find matching category in spinner
                for (int i = 0; i < types.length; i++) {
                    if (types[i].equals(currentEvent.category)) {
                        categorySpinner.setSelection(i);
                        break;
                    }
                }

                // split the saved datetime into date and time
                if (currentEvent.dateTime.contains(" ")) {
                    String[] split = currentEvent.dateTime.split(" ");
                    pickedDate = split[0];
                    pickedTime = split[1];
                    dateText.setText(pickedDate);
                    timeText.setText(pickedTime);
                }

                saveBtn.setText("Update");
            }
        }

        // open date picker when button tapped
        dateBtn.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(requireContext(), (p, year, month, day) -> {
                pickedDate = String.format(Locale.getDefault(), "%04d-%02d-%02d", year, month + 1, day);
                dateText.setText(pickedDate);
            }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
        });

        // open time picker when button tapped
        timeBtn.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new TimePickerDialog(requireContext(), (p, hour, min) -> {
                pickedTime = String.format(Locale.getDefault(), "%02d:%02d", hour, min);
                timeText.setText(pickedTime);
            }, c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), true).show();
        });

        // save or update when save button tapped
        saveBtn.setOnClickListener(v -> handleSave(v));
    }

    private void handleSave(View v) {
        String title = titleInput.getText().toString().trim();
        String location = locationInput.getText().toString().trim();
        String category = categorySpinner.getSelectedItem().toString();

        // make sure title isnt empty
        if (title.isEmpty()) {
            Toast.makeText(requireContext(), "Title cant be empty", Toast.LENGTH_SHORT).show();
            return;
        }

        // make sure date is picked
        if (pickedDate.isEmpty()) {
            Toast.makeText(requireContext(), "Pick a date first", Toast.LENGTH_SHORT).show();
            return;
        }

        // make sure time is picked
        if (pickedTime.isEmpty()) {
            Toast.makeText(requireContext(), "Pick a time first", Toast.LENGTH_SHORT).show();
            return;
        }

        // dont allow past dates when creating a new event
        if (currentEvent == null) {
            try {
                SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
                Date chosen = fmt.parse(pickedDate + " " + pickedTime);
                if (chosen != null && chosen.before(new Date())) {
                    Toast.makeText(requireContext(), "Date cant be in the past", Toast.LENGTH_SHORT).show();
                    return;
                }
            } catch (ParseException ex) {
                Toast.makeText(requireContext(), "Something went wrong with the date", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        String dateTime = pickedDate + " " + pickedTime;

        if (currentEvent != null) {
            // updating existing event
            currentEvent.title = title;
            currentEvent.category = category;
            currentEvent.location = location;
            currentEvent.dateTime = dateTime;
            dao.update(currentEvent);
            Toast.makeText(requireContext(), "Updated!", Toast.LENGTH_SHORT).show();
        } else {
            // creating new event
            Event e = new Event(title, category, location, dateTime);
            dao.insert(e);
            Toast.makeText(requireContext(), "Saved!", Toast.LENGTH_SHORT).show();
        }

        // go back to the event list
        Navigation.findNavController(v).navigateUp();
    }
}