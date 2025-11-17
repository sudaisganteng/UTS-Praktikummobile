package com.informatika.myexpensetrackersudais.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.informatika.myexpensetrackersudais.model.Expense;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class SharedPreferencesUtil {

    private static final String PREF_NAME = "MyExpenseTrackerPrefs";
    private static final String KEY_EXPENSES = "expenses";

    public static void saveExpenses(Context context, List<Expense> expenses) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        Gson gson = new Gson();
        String json = gson.toJson(expenses);
        editor.putString(KEY_EXPENSES, json);
        editor.apply();
    }

    public static ArrayList<Expense> getExpenses(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        Gson gson = new Gson();
        String json = sharedPreferences.getString(KEY_EXPENSES, null);
        Type type = new TypeToken<ArrayList<Expense>>() {}.getType();
        ArrayList<Expense> expenses = gson.fromJson(json, type);
        if (expenses == null) {
            expenses = new ArrayList<>();
        }
        return expenses;
    }
}