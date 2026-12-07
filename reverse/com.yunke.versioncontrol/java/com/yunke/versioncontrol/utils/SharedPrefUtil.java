package com.yunke.versioncontrol.utils;
public class SharedPrefUtil {
    private android.content.Context context;
    private android.content.SharedPreferences mPreferences;

    public SharedPrefUtil(android.content.Context p2, String p3)
    {
        this.context = p2;
        this.mPreferences = p2.getSharedPreferences(p3, 0);
        return;
    }

    public void clear()
    {
        try {
            this.mPreferences.edit().clear().apply();
            return;
        } catch (Exception v0_3) {
            v0_3.printStackTrace();
            return;
        }
    }

    public boolean getBoolean(String p2, boolean p3)
    {
        try {
            return this.mPreferences.getBoolean(p2, p3);
        } catch (int v2_2) {
            v2_2.printStackTrace();
            return 0;
        }
    }

    public float getFloat(String p2, float p3)
    {
        try {
            return this.mPreferences.getFloat(p2, p3);
        } catch (int v2_2) {
            v2_2.printStackTrace();
            return 0;
        }
    }

    public int getInt(String p2, int p3)
    {
        try {
            return this.mPreferences.getInt(p2, p3);
        } catch (int v2_2) {
            v2_2.printStackTrace();
            return 0;
        }
    }

    public long getLong(String p2, long p3)
    {
        try {
            return this.mPreferences.getLong(p2, p3);
        } catch (long v2_2) {
            v2_2.printStackTrace();
            return 0;
        }
    }

    public String getString(String p2, String p3)
    {
        try {
            return this.mPreferences.getString(p2, p3);
        } catch (String v2_2) {
            v2_2.printStackTrace();
            return "";
        }
    }

    public void putBoolean(String p2, boolean p3)
    {
        try {
            this.mPreferences.edit().putBoolean(p2, p3).apply();
            return;
        } catch (Exception v2_2) {
            v2_2.printStackTrace();
            return;
        }
    }

    public void putFloat(String p2, float p3)
    {
        try {
            this.mPreferences.edit().putFloat(p2, p3).apply();
            return;
        } catch (Exception v2_2) {
            v2_2.printStackTrace();
            return;
        }
    }

    public void putInt(String p2, int p3)
    {
        try {
            this.mPreferences.edit().putInt(p2, p3).apply();
            return;
        } catch (Exception v2_2) {
            v2_2.printStackTrace();
            return;
        }
    }

    public void putLong(String p2, long p3)
    {
        try {
            this.mPreferences.edit().putLong(p2, p3).apply();
            return;
        } catch (Exception v2_2) {
            v2_2.printStackTrace();
            return;
        }
    }

    public void putString(String p2, String p3)
    {
        try {
            this.mPreferences.edit().putString(p2, p3).apply();
            return;
        } catch (Exception v2_2) {
            v2_2.printStackTrace();
            return;
        }
    }

    public void remove(String p2)
    {
        try {
            this.mPreferences.edit().remove(p2).apply();
            return;
        } catch (Exception v2_2) {
            v2_2.printStackTrace();
            return;
        }
    }
}
