package com.yunke.phonebridge;
public class PhoneBridgeProvider extends android.content.ContentProvider {

    public PhoneBridgeProvider()
    {
        return;
    }

    public final android.os.Bundle call(String p7, String p8, android.os.Bundle p9)
    {
        java.util.Iterator v0_5 = new StringBuilder("call method: ");
        v0_5.append(p7);
        q0.j.m("PhoneBridgeProvider", v0_5.toString());
        if (!android.text.TextUtils.isEmpty(p7)) {
            p7.getClass();
            try {
                if (p7.equals("killPb")) {
                    java.util.Iterator v0_4 = this.getContext();
                    int v1_3 = java.util.Collections.singletonList(Integer.valueOf(android.os.Process.myPid()));
                    java.util.Iterator v0_7 = ((android.app.ActivityManager) v0_4.getSystemService("activity"));
                    int v2_2 = new java.util.ArrayList();
                    if (v0_7 != null) {
                        java.util.Iterator v0_8 = v0_7.getRunningAppProcesses();
                        if (v0_8 != null) {
                            java.util.Iterator v0_9 = v0_8.iterator();
                            while (v0_9.hasNext()) {
                                v2_2.add(Integer.valueOf(((android.app.ActivityManager$RunningAppProcessInfo) v0_9.next()).pid));
                            }
                        }
                    }
                    java.util.Iterator v0_10 = v2_2.iterator();
                    while (v0_10.hasNext()) {
                        int v2_5 = ((Integer) v0_10.next());
                        if (!v1_3.contains(v2_5)) {
                            android.os.Process.killProcess(v2_5.intValue());
                        }
                    }
                    java.util.Iterator v0_11 = v1_3.iterator();
                    while (v0_11.hasNext()) {
                        android.os.Process.killProcess(((Integer) v0_11.next()).intValue());
                    }
                } else {
                    if ((p7.equals("putSettingsString")) && (p9 != null)) {
                        java.util.Iterator v0_16 = p9.getString("key");
                        int v2_8 = p9.getString("value");
                        try {
                            android.provider.Settings$Secure.putString(this.getContext().getContentResolver(), v0_16, v2_8);
                        } catch (Integer v3_8) {
                            String v4_1 = new StringBuilder("writeAccessibilitySettingValue err: ");
                            v4_1.append(v3_8);
                            q0.j.g("PhoneBridgeProvider", v4_1.toString());
                        }
                        Integer v3_11 = new StringBuilder("putSettingsString : ");
                        v3_11.append(v0_16);
                        v3_11.append(" ");
                        v3_11.append(v2_8);
                        q0.j.g("PhoneBridgeProvider", v3_11.toString());
                    }
                }
            } catch (Exception) {
            }
            return super.call(p7, p8, p9);
        } else {
            return super.call(p7, p8, p9);
        }
    }

    public final int delete(android.net.Uri p1, String p2, String[] p3)
    {
        return 0;
    }

    public final String getType(android.net.Uri p1)
    {
        return "";
    }

    public final android.net.Uri insert(android.net.Uri p1, android.content.ContentValues p2)
    {
        return 0;
    }

    public final boolean onCreate()
    {
        return 0;
    }

    public final android.database.Cursor query(android.net.Uri p1, String[] p2, String p3, String[] p4, String p5)
    {
        return 0;
    }

    public final int update(android.net.Uri p1, android.content.ContentValues p2, String p3, String[] p4)
    {
        return 0;
    }
}
