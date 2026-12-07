package com.yunke.lib_common.util;
public final class SharedManage {
    public static final com.yunke.lib_common.util.SharedManage INSTANCE;
    private static final String SHARED_NAME;
    private static android.content.SharedPreferences sharedReadable;
    private static android.content.SharedPreferences$Editor sharedWritable;

    static SharedManage()
    {
        int v0_2;
        com.yunke.lib_common.util.SharedManage.INSTANCE = new com.yunke.lib_common.util.SharedManage();
        com.yunke.lib_common.util.SharedManage.SHARED_NAME = "aioutbound_shared";
        int v0_4 = com.yunke.lib_common.BaseApplication.getContext().getSharedPreferences("aioutbound_shared", 4);
        com.yunke.lib_common.util.SharedManage.sharedReadable = v0_4;
        if (v0_4 == 0) {
            v0_2 = 0;
        } else {
            v0_2 = v0_4.edit();
        }
        com.yunke.lib_common.util.SharedManage.sharedWritable = v0_2;
        return;
    }

    private SharedManage()
    {
        return;
    }

    public final void edit(kotlin.jvm.functions.Function1 p1)
    {
        p1.getClass();
        this = com.yunke.lib_common.util.SharedManage.sharedWritable;
        if (this != null) {
            p1.invoke(this);
            this.commit();
            return;
        } else {
            return;
        }
    }

    public final boolean getBoolean(String p1, boolean p2)
    {
        boolean v0_0 = com.yunke.lib_common.util.SharedManage.sharedReadable;
        if (!v0_0) {
            return p2;
        } else {
            return v0_0.getBoolean(p1, p2);
        }
    }

    public final int getInt(String p1, int p2)
    {
        int v0_0 = com.yunke.lib_common.util.SharedManage.sharedReadable;
        if (v0_0 == 0) {
            return p2;
        } else {
            return v0_0.getInt(p1, p2);
        }
    }

    public final long getLong(String p1, long p2)
    {
        long v0_0 = com.yunke.lib_common.util.SharedManage.sharedReadable;
        if (v0_0 == 0) {
            return p2;
        } else {
            return v0_0.getLong(p1, p2);
        }
    }

    public final String getString(String p2)
    {
        return this.getString(p2, "");
    }

    public final String getString(String p1, String p2)
    {
        p2.getClass();
        String v0_0 = com.yunke.lib_common.util.SharedManage.sharedReadable;
        if (v0_0 != null) {
            String v0_1 = v0_0.getString(p1, p2);
            if (v0_1 != null) {
                return v0_1;
            }
        }
        return p2;
    }

    public final boolean isRemoteMqttEnabled(boolean p2)
    {
        if (p2 != null) {
            return this.getBoolean("key_remote_mqtt_enable", 1);
        } else {
            return 0;
        }
    }

    public final boolean isTaskIgnoreCommonPrompt(String p4)
    {
        if ((p4 != null) && (p4.length() != 0)) {
            StringBuilder v1_2 = new StringBuilder("ignore_common_prompt_");
            v1_2.append(p4);
            return this.getBoolean(v1_2.toString(), 0);
        } else {
            return 0;
        }
    }

    public final void putBoolean(String p1, boolean p2)
    {
        android.content.SharedPreferences$Editor v0_0 = com.yunke.lib_common.util.SharedManage.sharedWritable;
        if (v0_0 != null) {
            v0_0.putBoolean(p1, p2);
        }
        android.content.SharedPreferences$Editor v0_1 = com.yunke.lib_common.util.SharedManage.sharedWritable;
        if (v0_1 != null) {
            v0_1.commit();
        }
        return;
    }

    public final void putInt(String p1, int p2)
    {
        android.content.SharedPreferences$Editor v0_0 = com.yunke.lib_common.util.SharedManage.sharedWritable;
        if (v0_0 != null) {
            v0_0.putInt(p1, p2);
        }
        android.content.SharedPreferences$Editor v0_1 = com.yunke.lib_common.util.SharedManage.sharedWritable;
        if (v0_1 != null) {
            v0_1.commit();
        }
        return;
    }

    public final void putLong(String p1, long p2)
    {
        android.content.SharedPreferences$Editor v0_0 = com.yunke.lib_common.util.SharedManage.sharedWritable;
        if (v0_0 != null) {
            v0_0.putLong(p1, p2);
        }
        android.content.SharedPreferences$Editor v0_1 = com.yunke.lib_common.util.SharedManage.sharedWritable;
        if (v0_1 != null) {
            v0_1.commit();
        }
        return;
    }

    public final void putString(String p1, String p2)
    {
        android.content.SharedPreferences$Editor v0_0 = com.yunke.lib_common.util.SharedManage.sharedWritable;
        if (v0_0 != null) {
            v0_0.putString(p1, p2);
        }
        android.content.SharedPreferences$Editor v0_1 = com.yunke.lib_common.util.SharedManage.sharedWritable;
        if (v0_1 != null) {
            v0_1.commit();
        }
        return;
    }

    public final void setRemoteMqttEnabled(boolean p2)
    {
        this.putBoolean("key_remote_mqtt_enable", p2);
        return;
    }

    public final void setTaskIgnoreCommonPrompt(String p3, boolean p4)
    {
        p3.getClass();
        StringBuilder v0_1 = new StringBuilder("ignore_common_prompt_");
        v0_1.append(p3);
        String v3_1 = v0_1.toString();
        if (p4 == 0) {
            android.content.SharedPreferences$Editor v2_2 = com.yunke.lib_common.util.SharedManage.sharedWritable;
            if (v2_2 != null) {
                v2_2.remove(v3_1);
            }
            android.content.SharedPreferences$Editor v2_1 = com.yunke.lib_common.util.SharedManage.sharedWritable;
            if (v2_1 != null) {
                v2_1.commit();
            }
            return;
        } else {
            this.putBoolean(v3_1, 1);
            return;
        }
    }
}
