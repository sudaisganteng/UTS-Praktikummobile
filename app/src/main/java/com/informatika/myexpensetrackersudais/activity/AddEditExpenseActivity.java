package com.informatika.myexpensetrackersudais.activity;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.informatika.myexpensetrackersudais.R;
import com.informatika.myexpensetrackersudais.model.Expense;
import com.informatika.myexpensetrackersudais.utils.SharedPreferencesUtil;

import java.util.ArrayList;
import java.util.Calendar;

public class AddEditExpenseActivity extends AppCompatActivity {

    private EditText etName, etNominal, etCategory, etDate;
    private Button btnSave, btnDelete;
    private ArrayList<Expense> expenseList;
    private Expense expenseToEdit;
    private int expensePosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_expense);

        etName = findViewById(R.id.et_name);
        etNominal = findViewById(R.id.et_nominal);
        etCategory = findViewById(R.id.et_category);
        etDate = findViewById(R.id.et_date);
        btnSave = findViewById(R.id.btn_save);
        btnDelete = findViewById(R.id.btn_delete);

        expenseList = SharedPreferencesUtil.getExpenses(this);

        if (getIntent().hasExtra("expense")) {
            expenseToEdit = (Expense) getIntent().getSerializableExtra("expense");
            expensePosition = getIntent().getIntExtra("position", -1);
            etName.setText(expenseToEdit.getName());
            etNominal.setText(String.valueOf(expenseToEdit.getNominal()));
            etCategory.setText(expenseToEdit.getCategory());
            etDate.setText(expenseToEdit.getDate());
            btnDelete.setVisibility(View.VISIBLE);
        }

        etDate.setOnClickListener(v -> showDatePickerDialog());

        btnSave.setOnClickListener(v -> saveExpense());
        btnDelete.setOnClickListener(v -> deleteExpense());
    }

    private void showDatePickerDialog() {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year1, monthOfYear, dayOfMonth) ->
                        etDate.setText(dayOfMonth + "/" + (monthOfYear + 1) + "/" + year1),
                year, month, day);
        datePickerDialog.show();
    }

    private void saveExpense() {
        String name = etName.getText().toString().trim();
        String nominalStr = etNominal.getText().toString().trim();
        String category = etCategory.getText().toString().trim();
        String date = etDate.getText().toString().trim();

        if (name.isEmpty() || nominalStr.isEmpty() || category.isEmpty() || date.isEmpty()) {
            Toast.makeText(this, "Harap isi semua kolom", Toast.LENGTH_SHORT).show();
            return;
        }

        double nominal = Double.parseDouble(nominalStr);

        if (expenseToEdit != null) {
            // Edit
            expenseToEdit.setName(name);
            expenseToEdit.setNominal(nominal);
            expenseToEdit.setCategory(category);
            expenseToEdit.setDate(date);
            expenseList.set(expensePosition, expenseToEdit);
        } else {
            // Add
            long id = System.currentTimeMillis();
            Expense newExpense = new Expense(id, name, nominal, category, date);
            expenseList.add(newExpense);
        }

        SharedPreferencesUtil.saveExpenses(this, expenseList);
        finish();
    }

    private void deleteExpense() {
        if (expenseToEdit != null && expensePosition != -1) {
            expenseList.remove(expensePosition);
            SharedPreferencesUtil.saveExpenses(this, expenseList);
        }
        finish();
    }
}