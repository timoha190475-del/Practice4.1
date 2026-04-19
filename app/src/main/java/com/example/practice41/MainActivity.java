package com.example.practice41;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast; // Для всплывающих сообщений
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextView alertResultTextView;
    private TextView timeResultTextView;
    private TextView dateResultTextView;
    private TextView customDialogResultTextView;

    private int selectedHour, selectedMinute;
    private int selectedYear, selectedMonth, selectedDay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализация элементов для сервиса
        Button startButton = findViewById(R.id.startButton);
        Button stopButton = findViewById(R.id.stopButton);

        startButton.setOnClickListener(v -> {
            Intent startIntent = new Intent(MainActivity.this, MusicService.class);
            startService(startIntent);
            Toast.makeText(this, "Music Service Started", Toast.LENGTH_SHORT).show();
        });

        stopButton.setOnClickListener(v -> {
            Intent stopIntent = new Intent(MainActivity.this, MusicService.class);
            stopService(stopIntent);
            Toast.makeText(this, "Music Service Stopped", Toast.LENGTH_SHORT).show();
        });

        // Инициализация элементов для диалогов
        alertResultTextView = findViewById(R.id.alertResultTextView);
        timeResultTextView = findViewById(R.id.timeResultTextView);
        dateResultTextView = findViewById(R.id.dateResultTextView);
        customDialogResultTextView = findViewById(R.id.customDialogResultTextView);

        Button alertDialogButton = findViewById(R.id.alertDialogButton);
        Button timePickerDialogButton = findViewById(R.id.timePickerDialogButton);
        Button datePickerDialogButton = findViewById(R.id.datePickerDialogButton);
        Button customDialogButton = findViewById(R.id.customDialogButton);

        // AlertDialog
        alertDialogButton.setOnClickListener(v -> showAlertDialog());

        // TimePickerDialog
        timePickerDialogButton.setOnClickListener(v -> showTimePickerDialog());

        // DatePickerDialog
        datePickerDialogButton.setOnClickListener(v -> showDatePickerDialog());

        // Custom Dialog
        customDialogButton.setOnClickListener(v -> showCustomDialog());

        // Инициализируем текущие значения для Date/Time Pickers
        Calendar c = Calendar.getInstance();
        selectedHour = c.get(Calendar.HOUR_OF_DAY);
        selectedMinute = c.get(Calendar.MINUTE);
        selectedYear = c.get(Calendar.YEAR);
        selectedMonth = c.get(Calendar.MONTH);
        selectedDay = c.get(Calendar.DAY_OF_MONTH);
    }

    // Методы для отображения диалоговых окон

    private void showAlertDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        builder.setTitle("Подтверждение")
                .setMessage("Вы хотите продолжить?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("Да", (dialog, which) -> {
                    alertResultTextView.setText("Результат: Выбрано ДА");
                    Toast.makeText(MainActivity.this, "Вы выбрали ДА", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("No", (dialog, which) -> {
                    alertResultTextView.setText("Результат: Выбрано НЕТ");
                    Toast.makeText(MainActivity.this, "Вы выбрали НЕТ", Toast.LENGTH_SHORT).show();
                    dialog.dismiss(); // Закрыть диалог
                })
                .setNeutralButton("Later", (dialog, which) -> {
                    alertResultTextView.setText("Результат: Выбрано Позже");
                    Toast.makeText(MainActivity.this, "Вы выбрали ПОЗЖЕ", Toast.LENGTH_SHORT).show();
                });
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void showTimePickerDialog() {
        TimePickerDialog timePickerDialog = new TimePickerDialog(
                this,
                (view, hourOfDay, minute) -> {
                    selectedHour = hourOfDay;
                    selectedMinute = minute;
                    String time = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minute);
                    timeResultTextView.setText("Результат " + time);
                    Toast.makeText(MainActivity.this, "Выбранное время: " + time, Toast.LENGTH_SHORT).show();
                },
                selectedHour,
                selectedMinute,
                true
        );
        timePickerDialog.show();
    }

    private void showDatePickerDialog() {
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    selectedYear = year;
                    selectedMonth = month;
                    selectedDay = dayOfMonth;
                    String date = String.format(Locale.getDefault(), "%02d/%02d/%04d", dayOfMonth, month + 1, year);
                    dateResultTextView.setText("Результат: " + date);
                    Toast.makeText(MainActivity.this, "Выбранная дата: " + date, Toast.LENGTH_SHORT).show();
                },
                selectedYear,
                selectedMonth,
                selectedDay
        );
        datePickerDialog.show();
    }

    private void showCustomDialog() {
        final Dialog customDialog = new Dialog(MainActivity.this);
        customDialog.setContentView(R.layout.dialog); // Устанавливаем наш макет

        EditText nameEditText = customDialog.findViewById(R.id.nameEditText);
        Button okButton = customDialog.findViewById(R.id.okButton);
        Button cancelButton = customDialog.findViewById(R.id.cancelButton);

        okButton.setOnClickListener(v -> {
            String name = nameEditText.getText().toString();
            if (!name.isEmpty()) {
                customDialogResultTextView.setText("Результат: Имя - " + name);
                Toast.makeText(MainActivity.this, "Привет, " + name + "!", Toast.LENGTH_SHORT).show();
            } else {
                customDialogResultTextView.setText("Результат: Имя не написано");
                Toast.makeText(MainActivity.this, "Имя не написано.", Toast.LENGTH_SHORT).show();
            }
            customDialog.dismiss();
        });

        cancelButton.setOnClickListener(v -> {
            customDialogResultTextView.setText("Результат: Отменено");
            Toast.makeText(MainActivity.this, "Отменено.", Toast.LENGTH_SHORT).show();
            customDialog.dismiss();
        });

        customDialog.show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Intent stopIntent = new Intent(MainActivity.this, MusicService.class);
        stopService(stopIntent);
    }
}