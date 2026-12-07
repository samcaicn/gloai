package com.yunke.aioutbound.provider;
public final class UpgradeGuardProvider extends android.content.ContentProvider {

    public UpgradeGuardProvider()
    {
        return;
    }

    public final android.os.Bundle call(String p23, String p24, android.os.Bundle p25)
    {
        p23.getClass();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p23, "can_silent_upgrade")) {
            String v0_6 = new android.os.Bundle();
            v0_6.putBoolean("allowed", 0);
            v0_6.putString("reason", "unknown_method");
            v0_6.putBoolean("in_takeover_window", 0);
            v0_6.putBoolean("in_call", 0);
            v0_6.putBoolean("task_running", 0);
            return v0_6;
        } else {
            int v15;
            String v0_9 = this.getContext();
            boolean v7_1 = java.time.LocalTime.now();
            v7_1.getClass();
            if ((!tm2.Y(v7_1)) && (!tm2.U(v7_1, tm2.n(com.yunke.module_api.bean.CallTypeEnum.CALL_IN.getType())))) {
                v15 = 0;
            } else {
                v15 = 1;
            }
            boolean v13_1;
            if (!g2.K()) {
                boolean v7_5 = hy.a.ordinal();
                if ((v7_5 == 1) || ((v7_5 == 2) || (v7_5 == 3))) {
                    v13_1 = 1;
                } else {
                    String v0_15;
                    String v0_11;
                    if (v0_9 == null) {
                        v0_11 = 0;
                        v0_11.getClass();
                        String v0_14 = ((android.telephony.TelephonyManager) v0_11).getCallState();
                        if ((v0_14 == 1) || (v0_14 == 2)) {
                            v0_15 = 1;
                        } else {
                            v0_15 = 0;
                        }
                    } else {
                        v0_11 = v0_9.getSystemService("phone");
                    }
                    v13_1 = v0_15;
                }
            }
            if ((!g2.p) && ((!g2.G()) || (g2.n))) {
                String v0_22 = ((ks0) js0.c.getValue()).ordinal();
                if ((v0_22 == null) || (v0_22 == 6)) {
                    int v14 = 0;
                } else {
                    v14 = 1;
                }
            }
            ls4 v10_1;
            if (v15 != 0) {
                if ((v13_1) || (v14 != 0)) {
                    boolean v11_2 = 0;
                } else {
                    v11_2 = 1;
                }
                String v12_0;
                String v0_1;
                if (!v11_2) {
                    if ((!v13_1) || (v14 == 0)) {
                        if (!v13_1) {
                            v12_0 = "task_running";
                        } else {
                            v12_0 = "in_call";
                        }
                    } else {
                        v0_1 = "in_call_and_task";
                        v12_0 = v0_1;
                    }
                } else {
                    v0_1 = "ok";
                }
                v10_1 = new ls4(v11_2, v12_0, v13_1, v14, v15);
            } else {
                v10_1 = new ls4(1, "outside_takeover", v13_1, v14, 0);
            }
            boolean v7_0 = v10_1.e;
            boolean v8_0 = v10_1.c;
            boolean v9_0 = v10_1.d;
            String v0_4 = ax3.u("can_silent_upgrade allowed=", " reason=", v10_1.b, " inTakeover=", v10_1.a);
            qq0.z(v0_4, v7_0, " inCall=", v8_0, " taskRunning=");
            v0_4.append(v9_0);
            com.yunke.lib_common.util.LogUtil.w("UpgradeGuardProvider", v0_4.toString());
            String v0_8 = new android.os.Bundle();
            v0_8.putBoolean("allowed", v10_1.a);
            v0_8.putString("reason", v10_1.b);
            v0_8.putBoolean("in_takeover_window", v10_1.e);
            v0_8.putBoolean("in_call", v10_1.c);
            v0_8.putBoolean("task_running", v10_1.d);
            return v0_8;
        }
    }

    public final int delete(android.net.Uri p1, String p2, String[] p3)
    {
        p1.getClass();
        return 0;
    }

    public final String getType(android.net.Uri p1)
    {
        p1.getClass();
        return 0;
    }

    public final android.net.Uri insert(android.net.Uri p1, android.content.ContentValues p2)
    {
        p1.getClass();
        return 0;
    }

    public final boolean onCreate()
    {
        return 1;
    }

    public final android.database.Cursor query(android.net.Uri p1, String[] p2, String p3, String[] p4, String p5)
    {
        p1.getClass();
        return 0;
    }

    public final int update(android.net.Uri p1, android.content.ContentValues p2, String p3, String[] p4)
    {
        p1.getClass();
        return 0;
    }
}
