package com.yunke.lib_call.dialer;
public final class InCallActivity extends android.app.Activity {
    public static volatile android.telecom.Call Q;
    public static volatile android.telecom.CallAudioState R;
    public static volatile ref.WeakReference S;
    public com.yunke.lib_call.dialer.widget.AudioLevelBar A;
    public volatile long B;
    public final android.os.Handler C;
    public final a0 E;
    public kotlinx.coroutines.Job F;
    public android.view.View G;
    public android.widget.TextView H;
    public android.widget.TextView I;
    public kotlinx.coroutines.Job J;
    public boolean K;
    public final StringBuilder L;
    public final kotlinx.coroutines.CoroutineScope M;
    public String N;
    public boolean O;
    public final ft1 P;
    public android.widget.ImageView a;
    public android.widget.TextView b;
    public android.widget.TextView c;
    public android.widget.TextView d;
    public android.widget.TextView e;
    public android.widget.Chronometer f;
    public com.yunke.lib_call.dialer.widget.CheckableLabeledButton g;
    public com.yunke.lib_call.dialer.widget.CheckableLabeledButton h;
    public com.yunke.lib_call.dialer.widget.CheckableLabeledButton i;
    public com.yunke.lib_call.dialer.widget.CheckableLabeledButton j;
    public com.yunke.lib_call.dialer.widget.CheckableLabeledButton k;
    public android.widget.ImageButton l;
    public android.widget.FrameLayout m;
    public android.widget.TextView n;
    public android.widget.LinearLayout o;
    public android.widget.RelativeLayout p;
    public com.yunke.lib_call.dialer.widget.SwipeToAnswerView q;
    public com.airbnb.lottie.LottieAnimationView r;
    public com.airbnb.lottie.LottieAnimationView s;
    public android.view.View t;
    public android.view.View u;
    public android.widget.TextView v;
    public android.view.View w;
    public android.view.View x;
    public android.widget.TextView y;
    public com.yunke.lib_call.dialer.widget.AudioLevelBar z;

    public InCallActivity()
    {
        this.C = new android.os.Handler(android.os.Looper.getMainLooper());
        this.E = new a0(this, 21);
        this.L = new StringBuilder();
        this.M = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getMain().plus(kotlinx.coroutines.JobKt.Job$default(0, 1, 0)));
        this.P = new ft1(this);
        return;
    }

    public static String c(long p4)
    {
        String v4_4 = kotlin.ranges.RangesKt.coerceAtMost(p4, 5999);
        return String.format("%02d:%02d", java.util.Arrays.copyOf(new Object[] {Long.valueOf((v4_4 / 60)), Long.valueOf((v4_4 % 60))}), 2));
    }

    public static String d(int p2)
    {
        if (p2 == 1) {
            return "EARPIECE";
        } else {
            if (p2 == 2) {
                return "BLUETOOTH";
            } else {
                if (p2 == 4) {
                    return "WIRED_HEADSET";
                } else {
                    if (p2 == 8) {
                        return "SPEAKER";
                    } else {
                        return qq0.f(p2, "UNKNOWN(", ")");
                    }
                }
            }
        }
    }

    public static String e(int p2)
    {
        switch (p2) {
            case 0:
                return "NEW";
            case 1:
                return "DIALING";
            case 2:
                return "RINGING";
            case 3:
                return "HOLDING";
            case 4:
                return "ACTIVE";
            case 5:
            case 6:
            case 11:
            default:
                return qq0.f(p2, "UNKNOWN(", ")");
            case 7:
                return "DISCONNECTED";
            case 8:
                return "SELECT_PHONE_ACCOUNT";
            case 9:
                return "CONNECTING";
            case 10:
                return "DISCONNECTING";
            case 12:
                return "AUDIO_PROCESSING";
            case 13:
                return "SIMULATED_RINGING";
        }
    }

    public final void a(android.telecom.Call p4)
    {
        String v3_1 = jb3.f(this);
        if (v3_1 != null) {
            ec4.w("自动选卡: ", v3_1.getId(), "InCallActivity");
            try {
                p4.phoneAccountSelected(v3_1, 0);
                return;
            } catch (String v3_2) {
                ec4.n("phoneAccountSelected 异常: ", v3_2.getMessage(), "InCallActivity");
                return;
            }
        } else {
            com.yunke.lib_common.util.LogUtil.e("InCallActivity", "无法自动选卡，挂断当前 Call 避免卡死");
            try {
                p4.disconnect();
                return;
            } catch (String v3_5) {
                ec4.n("选卡失败后挂断异常: ", v3_5.getMessage(), "InCallActivity");
                return;
            }
        }
    }

    public final void b(String p2)
    {
        if ((!this.isFinishing()) && (!this.isDestroyed())) {
            com.yunke.lib_common.util.LogUtil.w("InCallActivity", "关闭通话界面: ".concat(p2));
            q50.e();
            v20.b();
            this.finish();
        }
        return;
    }

    public final void f(String p6)
    {
        String v6_1;
        if (!kotlin.text.StringsKt.isBlank(p6)) {
            String v6_9 = kotlin.text.StringsKt.trim(p6).toString();
            android.widget.TextView v0_2 = kotlin.text.StringsKt.first(v6_9);
            if ((19968 > v0_2) || (v0_2 >= 40960)) {
                if (!Character.isLetter(v0_2)) {
                    if (!Character.isDigit(v0_2)) {
                        v6_1 = String.valueOf(v0_2);
                    } else {
                        int v2_4 = 0;
                        while (v2_4 < v6_9.length()) {
                            char v3_1 = v6_9.charAt(v2_4);
                            if ((Character.isDigit(v3_1)) || (kotlin.text.CharsKt.isWhitespace(v3_1))) {
                                v2_4++;
                            } else {
                                String v6_2 = Character.valueOf(v3_1);
                            }
                            if (v6_2 != null) {
                                v6_1 = String.valueOf(Character.toUpperCase(v6_2.charValue()));
                                if (v6_1 != null) {
                                    android.widget.TextView v0_1 = this.b;
                                    if (v0_1 != null) {
                                        v0_1.setText(v6_1);
                                    }
                                    String v6_7 = this.b;
                                    if (v6_7 != null) {
                                        v6_7.setVisibility(0);
                                    }
                                    android.widget.ImageView v5_1 = this.a;
                                    if (v5_1 != null) {
                                        v5_1.setVisibility(8);
                                    }
                                    return;
                                }
                            }
                            v6_1 = String.valueOf(v0_2);
                        }
                        v6_2 = 0;
                    }
                } else {
                    v6_1 = String.valueOf(Character.toUpperCase(v0_2));
                }
            } else {
                v6_1 = String.valueOf(v0_2);
            }
        } else {
            v6_1 = "?";
        }
    }

    public final void g(android.telecom.Call$Details p7)
    {
        android.widget.Chronometer v6_1 = this.f;
        if (v6_1 != null) {
            long v2;
            if (p7 == 0) {
                v2 = 0;
            } else {
                v2 = p7.getConnectTimeMillis();
            }
            long v0_0;
            if (v2 <= 0) {
                v0_0 = android.os.SystemClock.elapsedRealtime();
            } else {
                v0_0 = (android.os.SystemClock.elapsedRealtime() - (System.currentTimeMillis() - v2));
            }
            v6_1.setBase(v0_0);
            return;
        } else {
            return;
        }
    }

    public final void h()
    {
        String v0_0 = com.yunke.lib_call.dialer.InCallActivity.R;
        if (v0_0 != null) {
            int v1_1 = this.g;
            if (v1_1 != 0) {
                v1_1.setChecked(v0_0.isMuted());
            }
            int v2_0;
            int v1_2 = v0_0.getRoute();
            String v3_0 = 0;
            if (v1_2 != 8) {
                v2_0 = 0;
            } else {
                v2_0 = 1;
            }
            int v1_0;
            if (v1_2 != 2) {
                v1_0 = 0;
            } else {
                v1_0 = 1;
            }
            int v6_0 = this.h;
            if (v6_0 != 0) {
                v6_0.setChecked(v2_0);
            }
            int v6_1 = this.i;
            if (v6_1 != 0) {
                v6_1.setChecked(v1_0);
            }
            if ((2 & v0_0.getSupportedRouteMask()) != 0) {
                v3_0 = 1;
            }
            String v4_1 = this.i;
            if (v4_1 != null) {
                int v5_2;
                if (v3_0 == null) {
                    v5_2 = 1056964608;
                } else {
                    v5_2 = 1065353216;
                }
                v4_1.setAlpha(v5_2);
            }
            String v7_1 = this.i;
            if (v7_1 != null) {
                v7_1.setEnabled(v3_0);
            }
            String v7_3 = s12.o("音频状态: 静音=", v0_0.isMuted(), ", 扬声器=", v2_0, ", 蓝牙=");
            v7_3.append(v1_0);
            com.yunke.lib_common.util.LogUtil.i("InCallActivity", v7_3.toString());
            return;
        } else {
            return;
        }
    }

    public final void i()
    {
        String v0_0 = com.yunke.lib_call.dialer.InCallActivity.Q;
        if (v0_0 != null) {
            String v0_1;
            String v0_2 = v0_0.getDetails();
            if (v0_2 == null) {
                v0_1 = 0;
            } else {
                String v0_3 = v0_2.getHandle();
                if (v0_3 == null) {
                } else {
                    v0_1 = v0_3.getSchemeSpecificPart();
                }
            }
            if ((v0_1 == null) || ((kotlin.jvm.internal.Intrinsics.areEqual(v0_1, this.N)) && (this.O))) {
                int v3_3 = 0;
            } else {
                v3_3 = 1;
            }
            if ((!this.O) || (!kotlin.jvm.internal.Intrinsics.areEqual(v0_1, this.N))) {
                kotlinx.coroutines.CoroutineScope v4_3;
                if (v0_1 == null) {
                    v4_3 = this.getString(com.yunke.lib_common.R$string.incall_unknown_number);
                    v4_3.getClass();
                } else {
                    v4_3 = q40.o(v0_1);
                    if (v4_3 == null) {
                    }
                }
                int v5_0 = this.c;
                if (v5_0 != 0) {
                    v5_0.setText(v4_3);
                }
                this.f(v4_3);
                if (v3_3 != 0) {
                    this.N = v0_1;
                    kotlinx.coroutines.BuildersKt.launch$default(this.M, 0, 0, new lt1(this, v0_1, 0), 3, 0);
                    if (af2.m(this, "android.permission.READ_CONTACTS") != 0) {
                        this.O = 1;
                    } else {
                        kotlinx.coroutines.BuildersKt.launch$default(this.M, 0, 0, new mt1(this, v0_1, 0), 3, 0);
                        return;
                    }
                }
            }
        }
        return;
    }

    public final void j(int p15)
    {
        android.widget.TextView v0_18;
        if (p15 != 2) {
            v0_18 = 0;
        } else {
            v0_18 = 1;
        }
        int v3_1;
        if (p15 != 4) {
            v3_1 = 0;
        } else {
            v3_1 = 1;
        }
        String v4_0 = this.p;
        android.telecom.Call$Details v6 = 0;
        if (v0_18 == null) {
            if (v4_0 != null) {
                v4_0.setVisibility(8);
            }
            android.widget.TextView v0_10 = this.r;
            if (v0_10 != null) {
                v0_10.a();
            }
            android.widget.TextView v0_11 = this.s;
            if (v0_11 != null) {
                v0_11.a();
            }
            if (af2.i) {
                android.widget.TextView v0_13 = af2.h;
                if (v0_13 != null) {
                    v0_13.cancel();
                }
                af2.i = 0;
                com.yunke.lib_common.util.LogUtil.i("InCallVibrator", "停止震动");
            }
            android.widget.TextView v0_17 = this.F;
            if ((v0_17 != null) && (v0_17.isActive())) {
                com.yunke.lib_common.util.LogUtil.i("InCallActivity", "[AutoAnswer] stop observer");
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_17, 0, 1, 0);
            }
            this.F = 0;
            android.widget.TextView v0_19 = this.v;
            if (v0_19 != null) {
                v0_19.setVisibility(8);
            }
            if (!this.K) {
                android.widget.TextView v0_21 = this.o;
                if (v0_21 != null) {
                    v0_21.setVisibility(0);
                }
            }
            android.widget.TextView v0_24 = ((android.widget.LinearLayout) this.findViewById(com.yunke.module_call.R$id.bottom_buttons));
            if (v0_24 != null) {
                v0_24.setVisibility(0);
            }
        } else {
            if (v4_0 != null) {
                v4_0.setVisibility(0);
            }
            android.widget.TextView v0_26 = this.findViewById(com.yunke.module_call.R$id.incall_ui_container);
            if (v0_26 != null) {
                v0_26.setVisibility(0);
            }
            android.widget.TextView v0_27 = this.o;
            if (v0_27 != null) {
                v0_27.setVisibility(8);
            }
            android.widget.TextView v0_30 = ((android.widget.LinearLayout) this.findViewById(com.yunke.module_call.R$id.bottom_buttons));
            if (v0_30 != null) {
                v0_30.setVisibility(8);
            }
            android.widget.TextView v0_31 = this.q;
            if (v0_31 != null) {
                v0_31.b();
                v0_31.u = 0;
                v0_31.s = 0;
                v0_31.v = 0;
                v0_31.r = 0;
                String v4_5 = v0_31.o;
                v0_31.n = v4_5;
                v0_31.p = v4_5;
                v0_31.l = v0_31.j;
                v0_31.invalidate();
            }
            android.widget.TextView v0_32 = this.r;
            if (v0_32 != null) {
                v0_32.d();
            }
            android.widget.TextView v0_33 = this.s;
            if (v0_33 != null) {
                v0_33.d();
            }
            android.widget.TextView v0_34 = this.t;
            if (v0_34 != null) {
                v0_34.setAlpha(1065353216);
            }
            android.widget.TextView v0_1 = this.u;
            if (v0_1 != null) {
                v0_1.setAlpha(1065353216);
            }
            af2.r0(this);
            android.widget.TextView v0_2 = this.F;
            if ((v0_2 == null) || (v0_2.isActive() != 1)) {
                com.yunke.lib_common.util.LogUtil.i("InCallActivity", "[AutoAnswer] start observer");
                this.F = kotlinx.coroutines.BuildersKt.launch$default(this.M, 0, 0, new it1(this, 0), 3, 0);
            }
        }
        if (v3_1 == 0) {
            android.widget.TextView v0_6 = this.f;
            if (v0_6 != null) {
                v0_6.stop();
            }
            android.widget.TextView v0_7 = this.f;
            if (v0_7 != null) {
                v0_7.setVisibility(8);
            }
            android.widget.TextView v0_8 = this.e;
            if (v0_8 != null) {
                v0_8.setVisibility(0);
            }
            android.widget.TextView v0_9 = this.e;
            if (v0_9 != null) {
                String v14_1;
                switch (p15) {
                    case 0:
                        v14_1 = this.getString(com.yunke.lib_common.R$string.incall_state_new);
                        v14_1.getClass();
                        break;
                    case 1:
                        v14_1 = this.getString(com.yunke.lib_common.R$string.incall_state_dialing);
                        v14_1.getClass();
                        break;
                    case 2:
                        v14_1 = this.getString(com.yunke.lib_common.R$string.incall_state_ringing);
                        v14_1.getClass();
                        break;
                    case 3:
                        v14_1 = this.getString(com.yunke.lib_common.R$string.incall_state_holding);
                        v14_1.getClass();
                        break;
                    case 4:
                        v14_1 = this.getString(com.yunke.lib_common.R$string.incall_state_active);
                        v14_1.getClass();
                        break;
                    case 5:
                    case 6:
                    case 11:
                    default:
                        v14_1 = this.getString(com.yunke.lib_common.R$string.incall_state_unknown);
                        v14_1.getClass();
                        break;
                    case 7:
                        v14_1 = this.getString(com.yunke.lib_common.R$string.incall_state_disconnected);
                        v14_1.getClass();
                        break;
                    case 8:
                        v14_1 = this.getString(com.yunke.lib_common.R$string.incall_state_select_account);
                        v14_1.getClass();
                        break;
                    case 9:
                        v14_1 = this.getString(com.yunke.lib_common.R$string.incall_state_connecting);
                        v14_1.getClass();
                        break;
                    case 10:
                        v14_1 = this.getString(com.yunke.lib_common.R$string.incall_state_disconnecting);
                        v14_1.getClass();
                        break;
                    case 12:
                        v14_1 = this.getString(com.yunke.lib_common.R$string.incall_state_audio_processing);
                        v14_1.getClass();
                        break;
                    case 13:
                        v14_1 = this.getString(com.yunke.lib_common.R$string.incall_state_simulated_ringing);
                        v14_1.getClass();
                        break;
                }
                v0_9.setText(v14_1);
            }
        } else {
            int v15_13 = this.e;
            if (v15_13 != 0) {
                v15_13.setVisibility(8);
            }
            int v15_14 = this.f;
            if (v15_14 != 0) {
                v15_14.setVisibility(0);
            }
            int v15_15 = com.yunke.lib_call.dialer.InCallActivity.Q;
            if (v15_15 != 0) {
                v6 = v15_15.getDetails();
            }
            this.g(v6);
            String v14_2 = this.f;
            if (v14_2 != null) {
                v14_2.start();
                return;
            }
        }
        return;
    }

    public final void onBackPressed()
    {
        if (!this.K) {
            this.moveTaskToBack(1);
            return;
        } else {
            com.yunke.lib_call.dialer.widget.CheckableLabeledButton v1_1 = this.k;
            if (v1_1 != null) {
                v1_1.setChecked(0);
            }
            return;
        }
    }

    public final void onCreate(android.os.Bundle p22)
    {
        super.onCreate(p22);
        com.yunke.lib_call.dialer.InCallActivity.S = new ref.WeakReference(this);
        kotlinx.coroutines.Job v1_114 = com.yunke.lib_call.dialer.InCallActivity.Q;
        String v3_0 = 1;
        kotlinx.coroutines.CoroutineScope v4_0 = 0;
        if ((v1_114 != null) && (v1_114.getState() != 7)) {
            this.setShowWhenLocked(1);
            this.setTurnScreenOn(1);
            this.getWindow().addFlags(128);
            this.getWindow().setStatusBarColor(0);
            this.getWindow().getDecorView().setSystemUiVisibility(1280);
            this.setContentView(com.yunke.module_call.R$layout.activity_incall);
            this.a = ((android.widget.ImageView) this.findViewById(com.yunke.module_call.R$id.contactgrid_avatar));
            this.b = ((android.widget.TextView) this.findViewById(com.yunke.module_call.R$id.contactgrid_avatar_text));
            this.c = ((android.widget.TextView) this.findViewById(com.yunke.module_call.R$id.contactgrid_contact_name));
            this.d = ((android.widget.TextView) this.findViewById(com.yunke.module_call.R$id.contactgrid_phone_location));
            this.e = ((android.widget.TextView) this.findViewById(com.yunke.module_call.R$id.call_state_label));
            this.f = ((android.widget.Chronometer) this.findViewById(com.yunke.module_call.R$id.call_duration));
            this.g = ((com.yunke.lib_call.dialer.widget.CheckableLabeledButton) this.findViewById(com.yunke.module_call.R$id.btn_mute));
            this.h = ((com.yunke.lib_call.dialer.widget.CheckableLabeledButton) this.findViewById(com.yunke.module_call.R$id.btn_speaker));
            this.i = ((com.yunke.lib_call.dialer.widget.CheckableLabeledButton) this.findViewById(com.yunke.module_call.R$id.btn_bluetooth));
            this.j = ((com.yunke.lib_call.dialer.widget.CheckableLabeledButton) this.findViewById(com.yunke.module_call.R$id.btn_hold));
            this.k = ((com.yunke.lib_call.dialer.widget.CheckableLabeledButton) this.findViewById(com.yunke.module_call.R$id.btn_dialpad));
            this.l = ((android.widget.ImageButton) this.findViewById(com.yunke.module_call.R$id.btn_end_call));
            this.m = ((android.widget.FrameLayout) this.findViewById(com.yunke.module_call.R$id.incall_dialpad_container));
            this.o = ((android.widget.LinearLayout) this.findViewById(com.yunke.module_call.R$id.incall_button_grid));
            this.p = ((android.widget.RelativeLayout) this.findViewById(com.yunke.module_call.R$id.incoming_call_container));
            this.q = ((com.yunke.lib_call.dialer.widget.SwipeToAnswerView) this.findViewById(com.yunke.module_call.R$id.swipe_to_answer));
            this.r = ((com.airbnb.lottie.LottieAnimationView) this.findViewById(com.yunke.module_call.R$id.lottie_swipe_hint));
            this.s = ((com.airbnb.lottie.LottieAnimationView) this.findViewById(com.yunke.module_call.R$id.lottie_swipe_circle));
            this.t = this.findViewById(com.yunke.module_call.R$id.answer_hint_area);
            this.u = this.findViewById(com.yunke.module_call.R$id.reject_hint_area);
            this.v = ((android.widget.TextView) this.findViewById(com.yunke.module_call.R$id.ai_auto_answer_countdown));
            this.w = this.findViewById(com.yunke.module_call.R$id.dialer_record_indicator);
            this.x = this.findViewById(com.yunke.module_call.R$id.record_pulse_dot);
            this.y = ((android.widget.TextView) this.findViewById(com.yunke.module_call.R$id.record_duration));
            this.z = ((com.yunke.lib_call.dialer.widget.AudioLevelBar) this.findViewById(com.yunke.module_call.R$id.record_level_up));
            this.A = ((com.yunke.lib_call.dialer.widget.AudioLevelBar) this.findViewById(com.yunke.module_call.R$id.record_level_down));
            this.G = this.findViewById(com.yunke.module_call.R$id.call_assist_panel);
            this.H = ((android.widget.TextView) this.findViewById(com.yunke.module_call.R$id.call_assist_user_text));
            this.I = ((android.widget.TextView) this.findViewById(com.yunke.module_call.R$id.call_assist_ai_text));
            kotlinx.coroutines.Job v1_41 = this.g;
            if (v1_41 != null) {
                v1_41.setOnCheckedChangeListener(new kk(4));
            }
            kotlinx.coroutines.Job v1_42 = this.h;
            if (v1_42 != null) {
                v1_42.setOnClickListener(new u2(this, 17));
            }
            kotlinx.coroutines.Job v1_43 = this.i;
            if (v1_43 != null) {
                v1_43.setOnClickListener(new u2(this, 18));
            }
            kotlinx.coroutines.Job v1_44 = this.j;
            if (v1_44 != null) {
                v1_44.setOnCheckedChangeListener(new kk(5));
            }
            kotlinx.coroutines.Job v1_45 = this.k;
            if (v1_45 != null) {
                v1_45.setOnCheckedChangeListener(new qh(this, 14));
            }
            kotlinx.coroutines.Job v1_47 = this.l;
            if (v1_47 != null) {
                v1_47.setOnClickListener(new ct1(this, 1));
            }
            kotlinx.coroutines.Job v1_49;
            kotlinx.coroutines.Job v1_48 = this.m;
            if (v1_48 == null) {
                v1_49 = 0;
            } else {
                v1_49 = ((android.widget.TextView) v1_48.findViewById(com.yunke.module_call.R$id.dialpad_digits));
            }
            this.n = v1_49;
            kotlinx.coroutines.Job v1_52 = this.m;
            if (v1_52 != null) {
                kotlinx.coroutines.Job v1_53 = v1_52.findViewById(com.yunke.module_call.R$id.dialpad_close);
                if (v1_53 != null) {
                    v1_53.setOnClickListener(new ct1(this, 0));
                }
            }
            int v9_0 = qq0.p("1", "", Integer.valueOf(com.yunke.module_call.R$id.dialpad_1));
            qq0.p("2", "ABC", Integer.valueOf(com.yunke.module_call.R$id.dialpad_2));
            qq0.p("3", "DEF", Integer.valueOf(com.yunke.module_call.R$id.dialpad_3));
            qq0.p("4", "GHI", Integer.valueOf(com.yunke.module_call.R$id.dialpad_4));
            qq0.p("5", "JKL", Integer.valueOf(com.yunke.module_call.R$id.dialpad_5));
            qq0.p("6", "MNO", Integer.valueOf(com.yunke.module_call.R$id.dialpad_6));
            qq0.p("7", "PQRS", Integer.valueOf(com.yunke.module_call.R$id.dialpad_7));
            qq0.p("8", "TUV", Integer.valueOf(com.yunke.module_call.R$id.dialpad_8));
            qq0.p("9", "WXYZ", Integer.valueOf(com.yunke.module_call.R$id.dialpad_9));
            qq0.p("*", "", Integer.valueOf(com.yunke.module_call.R$id.dialpad_star));
            qq0.p("0", "+", Integer.valueOf(com.yunke.module_call.R$id.dialpad_0));
            kotlinx.coroutines.Job v1_86 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v9_0, qq0.p("#", "", Integer.valueOf(com.yunke.module_call.R$id.dialpad_pound))})).entrySet().iterator();
            while (v1_86.hasNext()) {
                kt1 v7_22;
                int v6_26 = ((java.util.Map$Entry) v1_86.next());
                int vtmp71 = ((Number) v6_26.getKey()).intValue();
                int v6_28 = ((kotlin.Pair) v6_26.getValue());
                dt1 v8_2 = this.m;
                if (v8_2 == null) {
                    v7_22 = 0;
                } else {
                    v7_22 = v8_2.findViewById(vtmp71);
                }
                dt1 v8_3;
                if (v7_22 == null) {
                    v8_3 = 0;
                } else {
                    v8_3 = ((android.widget.TextView) v7_22.findViewById(com.yunke.module_call.R$id.dialpad_key_number));
                }
                int v9_2;
                if (v7_22 == null) {
                    v9_2 = 0;
                } else {
                    v9_2 = ((android.widget.TextView) v7_22.findViewById(com.yunke.module_call.R$id.dialpad_key_letters));
                }
                if (v8_3 != null) {
                    v8_3.setText(((CharSequence) v6_28.getFirst()));
                }
                if (((CharSequence) v6_28.getSecond()).length() > 0) {
                    if (v9_2 != 0) {
                        v9_2.setText(((CharSequence) v6_28.getSecond()));
                    }
                    if (v9_2 != 0) {
                        v9_2.setVisibility(0);
                    }
                }
                if (v7_22 != null) {
                    v7_22.setOnClickListener(new dt1(0, this, v6_28));
                }
            }
            kotlinx.coroutines.Job v1_87 = this.q;
            if (v1_87 != null) {
                v1_87.setOnAnswerListener(new at1(this, 1));
            }
            kotlinx.coroutines.Job v1_88 = this.q;
            if (v1_88 != null) {
                v1_88.setOnRejectListener(new at1(this, 0));
            }
            kotlinx.coroutines.Job v1_89 = this.q;
            if (v1_89 != null) {
                v1_89.setOnSwipeProgressListener(new bv0(this, 17));
            }
            kotlinx.coroutines.Job v1_91 = com.yunke.lib_call.dialer.InCallActivity.Q;
            if (v1_91 != null) {
                v1_91.registerCallback(this.P);
            }
            this.i();
            kotlinx.coroutines.Job v1_92 = com.yunke.lib_call.dialer.InCallActivity.Q;
            if (v1_92 != null) {
                v4_0 = v1_92.getState();
            }
            this.j(v4_0);
            this.h();
            if (v4_0 == 8) {
                kotlinx.coroutines.Job v1_95 = com.yunke.lib_call.dialer.InCallActivity.Q;
                if (v1_95 != null) {
                    com.yunke.lib_common.util.LogUtil.w("InCallActivity", "★ InCallActivity 启动时 Call 已在 SELECT_PHONE_ACCOUNT，触发兜底选卡");
                    this.a(v1_95);
                }
            }
            q50.h = new com.yunke.lib_call.dialer.InCallActivity$registerRecordIndicator$1(this);
            kotlinx.coroutines.Job v1_98 = this.J;
            if ((v1_98 == null) || (v1_98.isActive() != 1)) {
                this.J = kotlinx.coroutines.BuildersKt.launch$default(this.M, 0, 0, new kt1(this, 0), 3, 0);
            }
            com.yunke.lib_common.util.LogUtil.w("InCallActivity", "InCallActivity 创建");
            return;
        } else {
            if (v1_114 == null) {
                v3_0 = 0;
            }
            kotlinx.coroutines.Job v1_107 = new StringBuilder("onCreate 时无有效通话（call=");
            v1_107.append(v3_0);
            v1_107.append("），直接关闭");
            com.yunke.lib_common.util.LogUtil.w("InCallActivity", v1_107.toString());
            this.finish();
            return;
        }
    }

    public final void onDestroy()
    {
        kotlinx.coroutines.Job v0_8;
        super.onDestroy();
        kotlinx.coroutines.Job v0_0 = com.yunke.lib_call.dialer.InCallActivity.S;
        if (v0_0 == null) {
            v0_8 = 0;
        } else {
            v0_8 = ((com.yunke.lib_call.dialer.InCallActivity) v0_0.get());
        }
        if (v0_8 == this) {
            com.yunke.lib_call.dialer.InCallActivity.S = 0;
        }
        kotlinx.coroutines.Job v0_1 = this.f;
        if (v0_1 != null) {
            v0_1.stop();
        }
        kotlinx.coroutines.Job v0_2 = this.r;
        if (v0_2 != null) {
            v0_2.a();
        }
        kotlinx.coroutines.Job v0_3 = this.s;
        if (v0_3 != null) {
            v0_3.a();
        }
        kotlinx.coroutines.Job v0_4 = af2.h;
        if (v0_4 != null) {
            v0_4.cancel();
        }
        af2.h = 0;
        af2.i = 0;
        kotlinx.coroutines.Job v0_6 = com.yunke.lib_call.dialer.InCallActivity.Q;
        if (v0_6 != null) {
            v0_6.unregisterCallback(this.P);
        }
        kotlinx.coroutines.Job v0_7 = this.F;
        if ((v0_7 != null) && (v0_7.isActive())) {
            com.yunke.lib_common.util.LogUtil.i("InCallActivity", "[AutoAnswer] stop observer");
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_7, 0, 1, 0);
        }
        this.F = 0;
        q50.h = 0;
        this.C.removeCallbacksAndMessages(0);
        kotlinx.coroutines.Job v0_10 = this.x;
        if (v0_10 != null) {
            v0_10.clearAnimation();
        }
        q50.e();
        kotlinx.coroutines.Job v0_11 = this.J;
        if (v0_11 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_11, 0, 1, 0);
        }
        this.J = 0;
        v20.b();
        kotlinx.coroutines.CoroutineScopeKt.cancel$default(this.M, 0, 1, 0);
        com.yunke.lib_common.util.LogUtil.w("InCallActivity", "InCallActivity 销毁");
        return;
    }

    public final void onResume()
    {
        int v1_2;
        super.onResume();
        String v0_0 = com.yunke.lib_call.dialer.InCallActivity.Q;
        if (v0_0 == null) {
            v1_2 = "null(无通话)";
        } else {
            v1_2 = com.yunke.lib_call.dialer.InCallActivity.e(v0_0.getState());
        }
        com.yunke.lib_common.util.LogUtil.w("InCallActivity", "onResume callState=".concat(v1_2));
        if ((v0_0 != null) && (v0_0.getState() != 7)) {
            this.h();
            return;
        } else {
            this.b("onResume 检测到无有效通话");
            return;
        }
    }
}
