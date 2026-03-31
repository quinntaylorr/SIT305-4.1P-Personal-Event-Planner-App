package com.example.personaleventplanner;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import java.util.List;

public class EventListFragment extends Fragment {

    LinearLayout listContainer;
    TextView emptyMsg;
    EventDao dao;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_event_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // hook up the views
        listContainer = view.findViewById(R.id.eventListContainer);
        emptyMsg = view.findViewById(R.id.tvNoEvents);

        // get database access
        dao = EventDatabase.getInstance(requireContext()).eventDao();
    }

    @Override
    public void onResume() {
        super.onResume();
        // refresh list when coming back to this screen
        showEvents();
    }

    // pulls all events from db and displays them
    private void showEvents() {
        listContainer.removeAllViews();
        List<Event> allEvents = dao.getAllEvents();

        if (allEvents.isEmpty()) {
            emptyMsg.setVisibility(View.VISIBLE);
            return;
        }

        emptyMsg.setVisibility(View.GONE);
        for (Event e : allEvents) {
            listContainer.addView(buildCard(e));
        }
    }

    // creates a simple card view for each event
    private View buildCard(Event e) {
        // card layout
        LinearLayout card = new LinearLayout(requireContext());
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackgroundColor(0xFFFFFFFF);
        card.setPadding(30, 20, 30, 20);
        card.setElevation(3f);

        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        cardParams.setMargins(0, 0, 0, 10);
        card.setLayoutParams(cardParams);

        // title text
        TextView title = new TextView(requireContext());
        title.setText(e.title);
        title.setTextSize(17);
        title.setTextColor(0xFF000000);
        title.setTypeface(null, android.graphics.Typeface.BOLD);
        card.addView(title);

        // category text
        TextView cat = new TextView(requireContext());
        cat.setText("Category: " + e.category);
        cat.setTextSize(13);
        card.addView(cat);

        // location text
        TextView loc = new TextView(requireContext());
        loc.setText("Location: " + e.location);
        loc.setTextSize(13);
        card.addView(loc);

        // date text
        TextView date = new TextView(requireContext());
        date.setText("When: " + e.dateTime);
        date.setTextSize(13);
        card.addView(date);

        // row for the buttons
        LinearLayout buttons = new LinearLayout(requireContext());
        buttons.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams btnParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        btnParams.setMargins(0, 10, 0, 0);
        buttons.setLayoutParams(btnParams);

        // edit button - opens the add/edit screen with this event loaded
        Button editBtn = new Button(requireContext());
        editBtn.setText("Edit");
        editBtn.setTextSize(11);
        editBtn.setOnClickListener(v -> {
            Bundle args = new Bundle();
            args.putInt("eventId", e.id);
            Navigation.findNavController(v).navigate(R.id.addEditFragment, args);
        });
        buttons.addView(editBtn);

        // delete button - asks to confirm first
        Button deleteBtn = new Button(requireContext());
        deleteBtn.setText("Delete");
        deleteBtn.setTextSize(11);
        deleteBtn.setOnClickListener(v -> {
            new AlertDialog.Builder(requireContext())
                    .setTitle("Delete")
                    .setMessage("Are you sure you want to delete " + e.title + "?")
                    .setPositiveButton("Yes", (d, w) -> {
                        dao.delete(e);
                        showEvents();
                        Toast.makeText(requireContext(), "Deleted!", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("No", null)
                    .show();
        });
        buttons.addView(deleteBtn);

        card.addView(buttons);
        return card;
    }
}