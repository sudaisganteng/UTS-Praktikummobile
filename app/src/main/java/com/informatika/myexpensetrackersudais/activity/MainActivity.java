package com.informatika.myexpensetrackersudais.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.informatika.myexpensetrackersudais.R;
import com.informatika.myexpensetrackersudais.adapter.ExpenseAdapter;
import com.informatika.myexpensetrackersudais.model.Expense;
import com.informatika.myexpensetrackersudais.utils.SharedPreferencesUtil;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvExpenses;
    private ExpenseAdapter expenseAdapter;
    private ArrayList<Expense> expenseList;
    private TextView tvTotalExpense;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvExpenses = findViewById(R.id.rv_expenses);
        tvTotalExpense = findViewById(R.id.tv_total_expense);
        FloatingActionButton fabAdd = findViewById(R.id.fab_add);

        rvExpenses.setLayoutManager(new LinearLayoutManager(this));
        expenseList = SharedPreferencesUtil.getExpenses(this);
        expenseAdapter = new ExpenseAdapter(this, expenseList);
        rvExpenses.setAdapter(expenseAdapter);

        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditExpenseActivity.class);
            startActivity(intent);
        });

        calculateTotalExpense();
    }

    @Override
    protected void onResume() {
        super.onResume();
        expenseList = SharedPreferencesUtil.getExpenses(this);
        expenseAdapter.setExpenses(expenseList);
        calculateTotalExpense();
    }

    private void calculateTotalExpense() {
        double total = 0;
        for (Expense expense : expenseList) {
            total += expense.getNominal();
        }
        tvTotalExpense.setText("Total Pengeluaran: Rp" + String.format("%,.0f", total));
    }
}