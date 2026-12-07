package com.yunke.lib_call.sip;
public final class SipInCallActivity$uiListener$1 implements ca4 {
    public final synthetic com.yunke.lib_call.sip.SipInCallActivity a;

    public SipInCallActivity$uiListener$1(com.yunke.lib_call.sip.SipInCallActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(da4 p12, String p13)
    {
        p13.getClass();
        int v0_12 = new StringBuilder("UI状态变化: state=");
        v0_12.append(p12);
        v0_12.append(", phone=");
        v0_12.append(p13);
        com.yunke.lib_common.util.LogUtil.i("SipInCallActivity", v0_12.toString());
        String v3 = 0;
        String v11_2 = this.a;
        if ((p13.length() > 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(p13, v11_2.B))) {
            v11_2.B = p13;
            v11_2.C = 0;
            int v0_11 = q40.o(p13);
            if (v0_11.length() == 0) {
                v0_11 = v11_2.getString(com.yunke.lib_common.R$string.incall_unknown_number);
                v0_11.getClass();
            }
            int v5_1 = v11_2.d;
            if (v5_1 != 0) {
                v5_1.setText(v0_11);
            }
            v11_2.a(v0_11);
            if (!v11_2.C) {
                v11_2.C = 1;
                kotlinx.coroutines.BuildersKt.launch$default(v11_2.A, 0, 0, new ia4(v11_2, p13, 0), 3, 0);
                if (af2.m(v11_2, "android.permission.READ_CONTACTS") == 0) {
                    kotlinx.coroutines.BuildersKt.launch$default(v11_2.A, 0, 0, new ja4(v11_2, p13, 0), 3, 0);
                }
            }
        }
        long v13_18 = p12.ordinal();
        if ((v13_18 == 0) || (v13_18 == 4)) {
            com.yunke.lib_common.util.LogUtil.w("SipInCallActivity", "通话结束，关闭界面");
            v11_2.finish();
            return;
        } else {
            long v13_20;
            Class vtmp13 = v11_2.getClass();
            if (p12 != da4.b) {
                v13_20 = 0;
            } else {
                v13_20 = 1;
            }
            int v1_3;
            if (p12 != da4.d) {
                v1_3 = 0;
            } else {
                v1_3 = 1;
            }
            int v0_19 = v11_2.u;
            if (v13_20 == 0) {
                if (v0_19 != 0) {
                    v0_19.setVisibility(8);
                }
                long v13_21 = v11_2.w;
                if (v13_21 != 0) {
                    v13_21.a();
                }
                long v13_22 = v11_2.x;
                if (v13_22 != 0) {
                    v13_22.a();
                }
                if (af2.i) {
                    int v0_22 = af2.h;
                    if (v0_22 != 0) {
                        v0_22.cancel();
                    }
                    af2.i = 0;
                    com.yunke.lib_common.util.LogUtil.i("InCallVibrator", "停止震动");
                }
                if (!v11_2.s) {
                    long v13_2 = v11_2.o;
                    if (v13_2 != 0) {
                        v13_2.setVisibility(0);
                    }
                }
                long v13_3 = v11_2.p;
                if (v13_3 != 0) {
                    v13_3.setVisibility(0);
                }
            } else {
                if (v0_19 != 0) {
                    v0_19.setVisibility(0);
                }
                long v13_4 = v11_2.o;
                if (v13_4 != 0) {
                    v13_4.setVisibility(8);
                }
                long v13_5 = v11_2.p;
                if (v13_5 != 0) {
                    v13_5.setVisibility(8);
                }
                long v13_6 = v11_2.v;
                if (v13_6 != 0) {
                    v13_6.b();
                    v13_6.u = 0;
                    v13_6.s = 0;
                    v13_6.v = 0;
                    v13_6.r = 0;
                    int v0_3 = v13_6.o;
                    v13_6.n = v0_3;
                    v13_6.p = v0_3;
                    v13_6.l = v13_6.j;
                    v13_6.invalidate();
                }
                long v13_7 = v11_2.w;
                if (v13_7 != 0) {
                    v13_7.d();
                }
                long v13_8 = v11_2.x;
                if (v13_8 != 0) {
                    v13_8.d();
                }
                long v13_9 = v11_2.y;
                if (v13_9 != 0) {
                    v13_9.setAlpha(1065353216);
                }
                long v13_10 = v11_2.z;
                if (v13_10 != 0) {
                    v13_10.setAlpha(1065353216);
                }
                af2.r0(v11_2);
            }
            if (v1_3 == 0) {
                long v13_11 = v11_2.g;
                if (v13_11 != 0) {
                    v13_11.stop();
                }
                long v13_12 = v11_2.g;
                if (v13_12 != 0) {
                    v13_12.setVisibility(8);
                }
                long v13_13 = v11_2.f;
                if (v13_13 != 0) {
                    v13_13.setVisibility(0);
                }
                long v13_14 = v11_2.f;
                if (v13_14 != 0) {
                    String v11_1;
                    int v12_1 = p12.ordinal();
                    if (v12_1 == 1) {
                        v11_1 = v11_2.getString(com.yunke.lib_common.R$string.incall_state_ringing);
                    } else {
                        if (v12_1 == 2) {
                            v11_1 = v11_2.getString(com.yunke.lib_common.R$string.incall_state_dialing);
                        } else {
                            v11_1 = v11_2.getString(com.yunke.lib_common.R$string.incall_state_disconnected);
                        }
                    }
                    v13_14.setText(v11_1);
                }
            } else {
                int v12_5 = v11_2.f;
                if (v12_5 != 0) {
                    v12_5.setVisibility(8);
                }
                int v12_6 = v11_2.g;
                if (v12_6 != 0) {
                    v12_6.setVisibility(0);
                }
                int v12_7 = v11_2.g;
                if (v12_7 != 0) {
                    long v13_15 = v11_2.a;
                    if (v13_15 != 0) {
                        v3 = v13_15;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("linphoneManager");
                    }
                    long v2_2;
                    int v0_8 = v3.y;
                    if (v0_8 <= 0) {
                        v2_2 = android.os.SystemClock.elapsedRealtime();
                    } else {
                        v2_2 = (android.os.SystemClock.elapsedRealtime() - (System.currentTimeMillis() - v0_8));
                    }
                    v12_7.setBase(v2_2);
                }
                String v11_3 = v11_2.g;
                if (v11_3 != null) {
                    v11_3.start();
                }
            }
            return;
        }
    }
}
