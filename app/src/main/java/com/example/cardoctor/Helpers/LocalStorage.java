package com.example.cardoctor.Helpers;

import android.content.Context;
import android.content.SharedPreferences;

public class LocalStorage {

    private static final String PREF_NAME = "CarPreferences";
    private static final String KEY_CAR_TITLE = "carTitle";
    private static final String KEY_CAR_MODEL = "carModel";
    private static final String KEY_CAR_LOGO = "carLogo";

    public static void saveCarInfo(Context context, String carTitle, int carLogoResId) {
        SharedPreferences.Editor editor = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE).edit();
        editor.putString(KEY_CAR_TITLE, carTitle);
        editor.putInt(KEY_CAR_LOGO, carLogoResId);
        editor.apply();
    }

    public static void saveCarModel(Context context, String carModel) {
        SharedPreferences.Editor editor = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE).edit();
        editor.putString(KEY_CAR_MODEL, carModel);
        editor.apply();
    }

    public static String getCarTitle(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getString(KEY_CAR_TITLE, "");
    }

    public static String getCarModel(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getString(KEY_CAR_MODEL, "");
    }

    public static int getCarLogo(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getInt(KEY_CAR_LOGO, -1); // Return -1 if no logo is found
    }

    public static void clearCarInfo(Context context) {
        SharedPreferences.Editor editor = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE).edit();
        editor.remove(KEY_CAR_TITLE);
        editor.remove(KEY_CAR_LOGO);
        editor.remove(KEY_CAR_MODEL);
        editor.apply();
    }
}
