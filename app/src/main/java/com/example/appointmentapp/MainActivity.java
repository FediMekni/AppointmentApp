package com.example.appointmentapp;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    EditText etClient, etPhone, etDate, etTime, etReason;
    Button btnAdd, btnUpdate, btnDelete;
    ListView listAppointments;

    DatabaseHelper db;
    List<Appointment> appointments;
    int selectedId = -1; // -1 means nothing is selected

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Link Java variables to the XML views
        etClient = findViewById(R.id.etClient);
        etPhone = findViewById(R.id.etPhone);
        etDate = findViewById(R.id.etDate);
        etTime = findViewById(R.id.etTime);
        etReason = findViewById(R.id.etReason);
        btnAdd = findViewById(R.id.btnAdd);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        listAppointments = findViewById(R.id.listAppointments);

        // 2. Create the database helper and show existing data
        db = new DatabaseHelper(this);
        refreshList();

        // 3. Date and time pickers
        etDate.setOnClickListener(v -> showDatePicker());
        etTime.setOnClickListener(v -> showTimePicker());

        // 4. ADD
        btnAdd.setOnClickListener(v -> {
            if (!isValid()) return;
            long r = db.addAppointment(
                    etClient.getText().toString().trim(),
                    etPhone.getText().toString().trim(),
                    etDate.getText().toString(),
                    etTime.getText().toString(),
                    etReason.getText().toString().trim());
            if (r != -1) {
                Toast.makeText(this, "Appointment added", Toast.LENGTH_SHORT).show();
                clearFields();
                refreshList();
            } else {
                Toast.makeText(this, "Error while adding", Toast.LENGTH_SHORT).show();
            }
        });

        // 5. Tap a list item: fill the form and remember its id
        listAppointments.setOnItemClickListener((parent, view, position, id) -> {
            Appointment a = appointments.get(position);
            selectedId = a.getId();
            etClient.setText(a.getClientName());
            etPhone.setText(a.getPhone());
            etDate.setText(a.getDate());
            etTime.setText(a.getTime());
            etReason.setText(a.getReason());
        });

        // 6. UPDATE
        btnUpdate.setOnClickListener(v -> {
            if (selectedId == -1) {
                Toast.makeText(this, "Select an appointment first", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!isValid()) return;
            db.updateAppointment(selectedId,
                    etClient.getText().toString().trim(),
                    etPhone.getText().toString().trim(),
                    etDate.getText().toString(),
                    etTime.getText().toString(),
                    etReason.getText().toString().trim());
            Toast.makeText(this, "Appointment updated", Toast.LENGTH_SHORT).show();
            clearFields();
            refreshList();
        });

        // 7. DELETE
        btnDelete.setOnClickListener(v -> {
            if (selectedId == -1) {
                Toast.makeText(this, "Select an appointment first", Toast.LENGTH_SHORT).show();
                return;
            }
            db.deleteAppointment(selectedId);
            Toast.makeText(this, "Appointment deleted", Toast.LENGTH_SHORT).show();
            clearFields();
            refreshList();
        });
    }

    // Opens the calendar popup and writes yyyy-MM-dd in the field
    private void showDatePicker() {
        Calendar cal = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, day) -> {
            // January = 0 in Android, so we add 1
            etDate.setText(String.format("%04d-%02d-%02d", year, month + 1, day));
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)).show();
    }

    // Opens the clock popup and writes HH:mm in the field
    private void showTimePicker() {
        Calendar cal = Calendar.getInstance();
        new TimePickerDialog(this, (view, hour, minute) -> {
            etTime.setText(String.format("%02d:%02d", hour, minute));
        }, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), true).show();
    }

    // Reloads data from SQLite and refreshes the list
    private void refreshList() {
        appointments = db.getAllAppointments();
        ArrayAdapter<Appointment> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, appointments);
        listAppointments.setAdapter(adapter);
    }

    private void clearFields() {
        etClient.setText("");
        etPhone.setText("");
        etDate.setText("");
        etTime.setText("");
        etReason.setText("");
        selectedId = -1;
    }

    // Reason is optional; the other four fields are required
    private boolean isValid() {
        if (etClient.getText().toString().trim().isEmpty()
                || etPhone.getText().toString().trim().isEmpty()
                || etDate.getText().toString().isEmpty()
                || etTime.getText().toString().isEmpty()) {
            Toast.makeText(this, "Fill in name, phone, date and time",
                    Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }
}