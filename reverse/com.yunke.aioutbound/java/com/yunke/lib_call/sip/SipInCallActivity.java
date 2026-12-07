package com.yunke.lib_call.sip;
public final class SipInCallActivity extends android.app.Activity {
    public static final synthetic int F;
    public final kotlinx.coroutines.CoroutineScope A;
    public String B;
    public boolean C;
    public final com.yunke.lib_call.sip.SipInCallActivity$uiListener$1 E;
    public q52 a;
    public android.widget.ImageView b;
    public android.widget.TextView c;
    public android.widget.TextView d;
    public android.widget.TextView e;
    public android.widget.TextView f;
    public android.widget.Chronometer g;
    public android.widget.TextView h;
    public com.yunke.lib_call.dialer.widget.CheckableLabeledButton i;
    public com.yunke.lib_call.dialer.widget.CheckableLabeledButton j;
    public com.yunke.lib_call.dialer.widget.CheckableLabeledButton k;
    public com.yunke.lib_call.dialer.widget.CheckableLabeledButton l;
    public com.yunke.lib_call.dialer.widget.CheckableLabeledButton m;
    public android.widget.ImageButton n;
    public android.widget.LinearLayout o;
    public android.widget.LinearLayout p;
    public android.widget.FrameLayout q;
    public android.widget.TextView r;
    public boolean s;
    public final StringBuilder t;
    public android.widget.RelativeLayout u;
    public com.yunke.lib_call.dialer.widget.SwipeToAnswerView v;
    public com.airbnb.lottie.LottieAnimationView w;
    public com.airbnb.lottie.LottieAnimationView x;
    public android.view.View y;
    public android.view.View z;

    public SipInCallActivity()
    {
        this.t = new StringBuilder();
        this.A = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getMain().plus(kotlinx.coroutines.JobKt.Job$default(0, 1, 0)));
        this.E = new com.yunke.lib_call.sip.SipInCallActivity$uiListener$1(this);
        return;
    }

    public final void a(String p3)
    {
        int v0_0 = this.c;
        if (v0_0 != 0) {
            String v3_2;
            if (!kotlin.text.StringsKt.isBlank(p3)) {
                String v3_1 = kotlin.text.StringsKt.first(kotlin.text.StringsKt.trim(p3).toString());
                if ((19968 > v3_1) || (v3_1 >= 40960)) {
                    if (!Character.isLetter(v3_1)) {
                        v3_2 = String.valueOf(v3_1);
                    } else {
                        v3_2 = String.valueOf(Character.toUpperCase(v3_1));
                    }
                } else {
                    v3_2 = String.valueOf(v3_1);
                }
            } else {
                v3_2 = "?";
            }
            v0_0.setText(v3_2);
        }
        String v3_4 = this.c;
        if (v3_4 != null) {
            v3_4.setVisibility(0);
        }
        android.widget.ImageView v2_1 = this.b;
        if (v2_1 != null) {
            v2_1.setVisibility(8);
        }
        return;
    }

    public final void onBackPressed()
    {
        if (!this.s) {
            this.moveTaskToBack(1);
            return;
        } else {
            com.yunke.lib_call.dialer.widget.CheckableLabeledButton v1_1 = this.m;
            if (v1_1 != null) {
                v1_1.setChecked(0);
            }
            return;
        }
    }

    public final void onCreate(android.os.Bundle p20)
    {
        super.onCreate(p20);
        this.setShowWhenLocked(1);
        this.setTurnScreenOn(1);
        this.getWindow().addFlags(128);
        this.getWindow().setStatusBarColor(0);
        this.getWindow().getDecorView().setSystemUiVisibility(1280);
        this.setContentView(com.yunke.module_call.R$layout.activity_incall);
        this.a = q52.I.j(this);
        this.b = ((android.widget.ImageView) this.findViewById(com.yunke.module_call.R$id.contactgrid_avatar));
        this.c = ((android.widget.TextView) this.findViewById(com.yunke.module_call.R$id.contactgrid_avatar_text));
        this.d = ((android.widget.TextView) this.findViewById(com.yunke.module_call.R$id.contactgrid_contact_name));
        this.e = ((android.widget.TextView) this.findViewById(com.yunke.module_call.R$id.contactgrid_phone_location));
        this.f = ((android.widget.TextView) this.findViewById(com.yunke.module_call.R$id.call_state_label));
        this.g = ((android.widget.Chronometer) this.findViewById(com.yunke.module_call.R$id.call_duration));
        this.h = ((android.widget.TextView) this.findViewById(com.yunke.module_call.R$id.sip_call_badge));
        this.i = ((com.yunke.lib_call.dialer.widget.CheckableLabeledButton) this.findViewById(com.yunke.module_call.R$id.btn_mute));
        this.j = ((com.yunke.lib_call.dialer.widget.CheckableLabeledButton) this.findViewById(com.yunke.module_call.R$id.btn_speaker));
        this.k = ((com.yunke.lib_call.dialer.widget.CheckableLabeledButton) this.findViewById(com.yunke.module_call.R$id.btn_bluetooth));
        this.l = ((com.yunke.lib_call.dialer.widget.CheckableLabeledButton) this.findViewById(com.yunke.module_call.R$id.btn_hold));
        this.m = ((com.yunke.lib_call.dialer.widget.CheckableLabeledButton) this.findViewById(com.yunke.module_call.R$id.btn_dialpad));
        this.n = ((android.widget.ImageButton) this.findViewById(com.yunke.module_call.R$id.btn_end_call));
        this.o = ((android.widget.LinearLayout) this.findViewById(com.yunke.module_call.R$id.incall_button_grid));
        this.p = ((android.widget.LinearLayout) this.findViewById(com.yunke.module_call.R$id.bottom_buttons));
        this.q = ((android.widget.FrameLayout) this.findViewById(com.yunke.module_call.R$id.incall_dialpad_container));
        this.u = ((android.widget.RelativeLayout) this.findViewById(com.yunke.module_call.R$id.incoming_call_container));
        this.v = ((com.yunke.lib_call.dialer.widget.SwipeToAnswerView) this.findViewById(com.yunke.module_call.R$id.swipe_to_answer));
        this.w = ((com.airbnb.lottie.LottieAnimationView) this.findViewById(com.yunke.module_call.R$id.lottie_swipe_hint));
        this.x = ((com.airbnb.lottie.LottieAnimationView) this.findViewById(com.yunke.module_call.R$id.lottie_swipe_circle));
        this.y = this.findViewById(com.yunke.module_call.R$id.answer_hint_area);
        this.z = this.findViewById(com.yunke.module_call.R$id.reject_hint_area);
        String v2_20 = this.h;
        if (v2_20 != null) {
            v2_20.setVisibility(0);
        }
        String v2_21 = this.l;
        if (v2_21 != null) {
            v2_21.setEnabled(0);
        }
        String v2_22 = this.l;
        if (v2_22 != null) {
            v2_22.setAlpha(1053609165);
        }
        String v2_24 = this.k;
        if (v2_24 != null) {
            v2_24.setEnabled(0);
        }
        String v2_25 = this.k;
        if (v2_25 != null) {
            v2_25.setAlpha(1053609165);
        }
        String v2_26 = this.j;
        if (v2_26 != null) {
            dt1 v6_0 = this.a;
            if (v6_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("linphoneManager");
                v6_0 = 0;
            }
            v6_0.getClass();
            try {
                int v7_1;
                int v7_0 = v6_0.d;
            } catch (Exception) {
                dt1 v6_3 = 1;
                v2_26.setChecked(v6_3);
            }
            if (v7_0 == 0) {
                dt1 v6_1 = v6_0.c;
                if (v6_1 == null) {
                    v7_1 = 0;
                } else {
                    v7_1 = v6_1.getDefaultOutputAudioDevice();
                }
            } else {
                v7_1 = v7_0.getOutputAudioDevice();
                if (v7_1 == 0) {
                }
            }
            dt1 v6_2;
            if (v7_1 == 0) {
                v6_2 = 0;
            } else {
                v6_2 = v7_1.getType();
            }
            if (v6_2 != org.linphone.core.AudioDevice$Type.Speaker) {
                v6_3 = 0;
            }
        }
        String v2_28 = this.i;
        if (v2_28 != null) {
            dt1 v6_4 = this.a;
            if (v6_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("linphoneManager");
                v6_4 = 0;
            }
            v6_4.getClass();
            try {
                dt1 v6_5 = v6_4.c;
            } catch (Exception) {
                dt1 v6_7 = 0;
                v2_28.setChecked(v6_7);
            }
            if ((v6_5 == null) || (v6_5.isMicEnabled())) {
            } else {
                v6_7 = 1;
            }
        }
        String v2_30 = this.i;
        if (v2_30 != null) {
            v2_30.setOnCheckedChangeListener(new ga4(this, 0));
        }
        String v2_31 = this.j;
        if (v2_31 != null) {
            v2_31.setOnCheckedChangeListener(new ga4(this, 1));
        }
        String v2_32 = this.m;
        if (v2_32 != null) {
            v2_32.setOnCheckedChangeListener(new ga4(this, 2));
        }
        String v2_33 = this.n;
        if (v2_33 != null) {
            v2_33.setOnClickListener(new ha4(this, 0));
        }
        String v2_35 = this.v;
        if (v2_35 != null) {
            v2_35.setOnAnswerListener(new fa4(this, 0));
        }
        String v2_36 = this.v;
        if (v2_36 != null) {
            v2_36.setOnRejectListener(new fa4(this, 1));
        }
        String v2_37 = this.v;
        if (v2_37 != null) {
            v2_37.setOnSwipeProgressListener(new eb3(this, 14));
        }
        String v2_40;
        String v2_38 = this.q;
        if (v2_38 == null) {
            v2_40 = 0;
        } else {
            v2_40 = ((android.widget.TextView) v2_38.findViewById(com.yunke.module_call.R$id.dialpad_digits));
        }
        this.r = v2_40;
        String v2_42 = this.q;
        if (v2_42 != null) {
            String v2_43 = v2_42.findViewById(com.yunke.module_call.R$id.dialpad_close);
            if (v2_43 != null) {
                v2_43.setOnClickListener(new ha4(this, 1));
            }
        }
        int v7_5 = qq0.p("1", "", Integer.valueOf(com.yunke.module_call.R$id.dialpad_1));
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
        da4 v1_28 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v7_5, qq0.p("#", "", Integer.valueOf(com.yunke.module_call.R$id.dialpad_pound))})).entrySet().iterator();
        while (v1_28.hasNext()) {
            e52 v5_7;
            String v2_66 = ((java.util.Map$Entry) v1_28.next());
            int vtmp67 = ((Number) v2_66.getKey()).intValue();
            String v2_69 = ((kotlin.Pair) v2_66.getValue());
            dt1 v6_28 = this.q;
            if (v6_28 == null) {
                v5_7 = 0;
            } else {
                v5_7 = v6_28.findViewById(vtmp67);
            }
            dt1 v6_29;
            if (v5_7 == null) {
                v6_29 = 0;
            } else {
                v6_29 = ((android.widget.TextView) v5_7.findViewById(com.yunke.module_call.R$id.dialpad_key_number));
            }
            int v7_6;
            if (v5_7 == null) {
                v7_6 = 0;
            } else {
                v7_6 = ((android.widget.TextView) v5_7.findViewById(com.yunke.module_call.R$id.dialpad_key_letters));
            }
            if (v6_29 != null) {
                v6_29.setText(((CharSequence) v2_69.getFirst()));
            }
            if (((CharSequence) v2_69.getSecond()).length() > 0) {
                if (v7_6 != 0) {
                    v7_6.setText(((CharSequence) v2_69.getSecond()));
                }
                if (v7_6 != 0) {
                    v7_6.setVisibility(0);
                }
            }
            if (v5_7 != null) {
                v5_7.setOnClickListener(new dt1(v2_69, this));
            }
        }
        e52 v5_1;
        da4 v1_29 = this.a;
        if (v1_29 != null) {
            v5_1 = v1_29;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("linphoneManager");
            v5_1 = 0;
        }
        String v0_1 = this.E;
        v5_1.x = v0_1;
        if (v0_1 != null) {
            da4 v1_34;
            if (v5_1.d != null) {
                if (v5_1.y <= 0) {
                    if (!v5_1.A) {
                        v1_34 = da4.c;
                    } else {
                        v1_34 = da4.b;
                    }
                } else {
                    v1_34 = da4.d;
                }
            } else {
                v1_34 = da4.a;
            }
            v5_1.e.post(new e52(v0_1, v1_34, v5_1.l, 0));
        }
        com.yunke.lib_common.util.LogUtil.w("SipInCallActivity", "SipInCallActivity 创建");
        return;
    }

    public final void onDestroy()
    {
        super.onDestroy();
        String v0_0 = this.g;
        if (v0_0 != null) {
            v0_0.stop();
        }
        String v0_4 = this.w;
        if (v0_4 != null) {
            v0_4.a();
        }
        String v0_5 = this.x;
        if (v0_5 != null) {
            v0_5.a();
        }
        af2.s0(this);
        String v0_1 = af2.h;
        if (v0_1 != null) {
            v0_1.cancel();
        }
        af2.h = 0;
        af2.i = 0;
        int v1_1 = this.a;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("linphoneManager");
            v1_1 = 0;
        }
        v1_1.x = 0;
        kotlinx.coroutines.CoroutineScopeKt.cancel$default(this.A, 0, 1, 0);
        com.yunke.lib_common.util.LogUtil.w("SipInCallActivity", "SipInCallActivity 销毁");
        return;
    }
}
