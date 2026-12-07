package com.yunke.whats4b.other;
public class SystemParams {
    private static com.yunke.whats4b.other.SystemParams instance;
    private static android.content.SharedPreferences sharedPrederences;

    static SystemParams()
    {
        return;
    }

    private SystemParams()
    {
        return;
    }

    public static com.yunke.whats4b.other.SystemParams getInstance()
    {
        if (com.yunke.whats4b.other.SystemParams.instance == null) {
            try {
                if (com.yunke.whats4b.other.SystemParams.instance == null) {
                    com.yunke.whats4b.other.SystemParams.instance = new com.yunke.whats4b.other.SystemParams();
                }
            } catch (com.yunke.whats4b.other.SystemParams v1_3) {
                throw v1_3;
            }
        }
        return com.yunke.whats4b.other.SystemParams.instance;
    }

    public static void init(android.content.Context p2)
    {
        com.yunke.whats4b.other.SystemParams.sharedPrederences = p2.getSharedPreferences("yunkeenterprise", 0);
        return;
    }

    public void clear()
    {
        com.yunke.whats4b.other.SystemParams.sharedPrederences.edit().clear().commit();
        return;
    }

    public boolean getBoolean(String p3)
    {
        return com.yunke.whats4b.other.SystemParams.sharedPrederences.getBoolean(p3, 0);
    }

    public boolean getBoolean(String p2, boolean p3)
    {
        return com.yunke.whats4b.other.SystemParams.sharedPrederences.getBoolean(p2, p3);
    }

    public float getFloat(String p3)
    {
        return com.yunke.whats4b.other.SystemParams.sharedPrederences.getFloat(p3, 0);
    }

    public float getFloat(String p2, float p3)
    {
        return com.yunke.whats4b.other.SystemParams.sharedPrederences.getFloat(p2, p3);
    }

    public int getInt(String p3)
    {
        return com.yunke.whats4b.other.SystemParams.sharedPrederences.getInt(p3, 0);
    }

    public int getInt(String p2, int p3)
    {
        return com.yunke.whats4b.other.SystemParams.sharedPrederences.getInt(p2, p3);
    }

    public long getLong(String p4)
    {
        return com.yunke.whats4b.other.SystemParams.sharedPrederences.getLong(p4, 0);
    }

    public long getLong(String p2, long p3)
    {
        return com.yunke.whats4b.other.SystemParams.sharedPrederences.getLong(p2, p3);
    }

    public String getString(String p3)
    {
        return com.yunke.whats4b.other.SystemParams.sharedPrederences.getString(p3, 0);
    }

    public String getString(String p2, String p3)
    {
        return com.yunke.whats4b.other.SystemParams.sharedPrederences.getString(p2, p3);
    }

    public void remove(String p2)
    {
        android.content.SharedPreferences$Editor v0_1 = com.yunke.whats4b.other.SystemParams.sharedPrederences.edit();
        v0_1.remove(p2);
        v0_1.commit();
        return;
    }

    public void setBoolean(String p2, boolean p3)
    {
        android.content.SharedPreferences$Editor v0_1 = com.yunke.whats4b.other.SystemParams.sharedPrederences.edit();
        v0_1.putBoolean(p2, p3);
        v0_1.commit();
        return;
    }

    public void setFloat(String p2, float p3)
    {
        android.content.SharedPreferences$Editor v0_1 = com.yunke.whats4b.other.SystemParams.sharedPrederences.edit();
        v0_1.putFloat(p2, p3);
        v0_1.commit();
        return;
    }

    public void setInt(String p2, int p3)
    {
        android.content.SharedPreferences$Editor v0_1 = com.yunke.whats4b.other.SystemParams.sharedPrederences.edit();
        v0_1.putInt(p2, p3);
        v0_1.commit();
        return;
    }

    public void setLong(String p2, long p3)
    {
        android.content.SharedPreferences$Editor v0_1 = com.yunke.whats4b.other.SystemParams.sharedPrederences.edit();
        v0_1.putLong(p2, p3);
        v0_1.commit();
        return;
    }

    public void setSetString(String p2, java.util.Set p3)
    {
        android.content.SharedPreferences$Editor v0_1 = com.yunke.whats4b.other.SystemParams.sharedPrederences.edit();
        v0_1.putStringSet(p2, p3);
        v0_1.commit();
        return;
    }

    public void setString(String p2, String p3)
    {
        android.content.SharedPreferences$Editor v0_1 = com.yunke.whats4b.other.SystemParams.sharedPrederences.edit();
        v0_1.putString(p2, p3);
        v0_1.commit();
        return;
    }
}
