package com.yunke.lib_ble_audio.overlay;
public final class UsbConnectionOverlayView extends android.widget.FrameLayout {
    public static final synthetic int u;
    public final androidx.cardview.widget.CardView a;
    public final android.widget.TextView b;
    public final android.widget.TextView c;
    public final android.widget.TextView d;
    public final android.widget.TextView e;
    public final android.widget.TextView f;
    public final java.util.List g;
    public final android.view.View h;
    public final android.view.View i;
    public final android.view.View j;
    public final android.widget.TextView k;
    public final android.widget.TextView l;
    public final android.widget.TextView m;
    public final android.view.View n;
    public final android.view.View o;
    public android.animation.AnimatorSet p;
    public android.animation.ValueAnimator q;
    public kotlin.jvm.functions.Function0 r;
    public t75 s;
    public boolean t;

    public UsbConnectionOverlayView(android.content.Context p7)
    {
        p7.getClass();
        super(p7);
        super.s = v73.x;
        android.view.LayoutInflater.from(p7).inflate(bp3.view_usb_connection_overlay, super, 1);
        androidx.cardview.widget.CardView v7_1 = super.findViewById(ko3.card_container);
        v7_1.getClass();
        androidx.cardview.widget.CardView v7_2 = ((androidx.cardview.widget.CardView) v7_1);
        super.a = v7_2;
        android.widget.ImageView v0_1 = super.findViewById(ko3.btn_close);
        v0_1.getClass();
        android.widget.ImageView v0_2 = ((android.widget.ImageView) v0_1);
        super.findViewById(ko3.icon_phone).getClass();
        ro4 v1_13 = super.findViewById(ko3.icon_device);
        v1_13.getClass();
        super.b = ((android.widget.TextView) v1_13);
        ro4 v1_16 = super.findViewById(ko3.icon_status);
        v1_16.getClass();
        super.c = ((android.widget.TextView) v1_16);
        ro4 v1_19 = super.findViewById(ko3.tv_device_name);
        v1_19.getClass();
        super.d = ((android.widget.TextView) v1_19);
        ro4 v1_22 = super.findViewById(ko3.tv_status);
        v1_22.getClass();
        super.e = ((android.widget.TextView) v1_22);
        ro4 v1_25 = super.findViewById(ko3.tv_error_message);
        v1_25.getClass();
        super.f = ((android.widget.TextView) v1_25);
        super.g = kotlin.collections.CollectionsKt.listOf(new android.view.View[] {super.findViewById(ko3.dot1), super.findViewById(ko3.dot2), super.findViewById(ko3.dot3), super.findViewById(ko3.dot4), super.findViewById(ko3.dot5)}));
        ro4 v1_33 = super.findViewById(ko3.step1_indicator);
        v1_33.getClass();
        super.h = v1_33;
        ro4 v1_35 = super.findViewById(ko3.step2_indicator);
        v1_35.getClass();
        super.i = v1_35;
        ro4 v1_37 = super.findViewById(ko3.step3_indicator);
        v1_37.getClass();
        super.j = v1_37;
        ro4 v1_39 = super.findViewById(ko3.step1_label);
        v1_39.getClass();
        super.k = ((android.widget.TextView) v1_39);
        ro4 v1_42 = super.findViewById(ko3.step2_label);
        v1_42.getClass();
        super.l = ((android.widget.TextView) v1_42);
        ro4 v1_2 = super.findViewById(ko3.step3_label);
        v1_2.getClass();
        super.m = ((android.widget.TextView) v1_2);
        ro4 v1_5 = super.findViewById(ko3.step_line1);
        v1_5.getClass();
        super.n = v1_5;
        ro4 v1_7 = super.findViewById(ko3.step_line2);
        v1_7.getClass();
        super.o = v1_7;
        v0_2.setOnClickListener(new ro4(super, 3));
        v7_2.setAlpha(0);
        v7_2.setScaleX(1061997773);
        v7_2.setScaleY(1061997773);
        return;
    }

    public final String a(String p5)
    {
        int v5_1;
        boolean v0_0 = 0;
        if (p5 == 0) {
            v5_1 = 0;
        } else {
            v5_1 = kotlin.text.StringsKt.trim(p5).toString();
        }
        if (v5_1 == 0) {
            v5_1 = "";
        }
        kotlin.text.Regex v1_1;
        kotlin.text.Regex v1_0 = lt4.c;
        if (v1_0 == null) {
            v1_1 = 0;
        } else {
            v1_1 = v1_0.a();
        }
        kotlin.text.Regex v1_4 = kotlin.Result.constructor-impl(v1_1);
        if (!kotlin.Result.isFailure-impl(v1_4)) {
            v0_0 = v1_4;
        }
        boolean v0_1 = ((st4) v0_0);
        if (((!v0_1) || ((v0_1.d != 6790) || (v0_1.e != 65031))) && ((!kotlin.text.StringsKt.o(v5_1, "Outbot BT")) && ((!kotlin.text.StringsKt.o(v5_1, "OutBot BT")) && ((!kotlin.text.StringsKt.o(v5_1, "Outbot Headset")) && (!kotlin.text.StringsKt.o(v5_1, "OutBot Headset")))))) {
            int v5_4;
            boolean v0_12 = kotlin.text.StringsKt.o(v5_1, "Outbot AI Audio");
            boolean vtmp16 = new kotlin.text.Regex("\\bGO\\b", kotlin.text.RegexOption.IGNORE_CASE).containsMatchIn(v5_1);
            if ((!v0_12) || (vtmp16)) {
                v5_4 = lp3.overlay_device_name;
            } else {
                v5_4 = lp3.overlay_device_name_headphone;
            }
            String v4_2 = this.getContext().getString(v5_4);
            v4_2.getClass();
            return v4_2;
        } else {
            String v4_4 = this.getContext().getString(lp3.overlay_device_name_advanced);
            v4_4.getClass();
            return v4_4;
        }
    }

    public final void b()
    {
        int v0_0 = this.p;
        if (v0_0 != 0) {
            v0_0.cancel();
        }
        this.p = 0;
        this.c();
        return;
    }

    public final void c()
    {
        int v0_0 = this.q;
        if (v0_0 != 0) {
            v0_0.cancel();
        }
        this.q = 0;
        android.widget.TextView v1_1 = this.c;
        v1_1.setScaleX(1065353216);
        v1_1.setScaleY(1065353216);
        v1_1.setAlpha(1065353216);
        v1_1.setRotation(0);
        return;
    }

    public final void d(int p10, boolean p11)
    {
        int v0_5 = kotlin.collections.CollectionsKt.listOf(new android.view.View[] {this.h, this.i, this.j}));
        int v1_2 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {this.k, this.l, this.m}));
        java.util.List v2_2 = kotlin.collections.CollectionsKt.listOf(new android.view.View[] {this.n, this.o}));
        android.graphics.drawable.Drawable v3_3 = ((java.util.Collection) v0_5).size();
        android.view.View v5_0 = 0;
        while (v5_0 < v3_3) {
            if (v5_0 >= p10) {
                if ((v5_0 != p10) || (p10 >= 3)) {
                    ((android.view.View) v0_5.get(v5_0)).setBackground(en0.b(this.getContext(), do3.bg_step_indicator_inactive));
                    ((android.widget.TextView) v1_2.get(v5_0)).setTextColor(fn0.a(this.getContext(), vn3.overlay_text_hint));
                } else {
                    ((android.view.View) v0_5.get(v5_0)).setBackground(en0.b(this.getContext(), do3.bg_step_indicator_active));
                    ((android.widget.TextView) v1_2.get(v5_0)).setTextColor(fn0.a(this.getContext(), vn3.overlay_primary));
                }
            } else {
                android.content.Context v6_12;
                if (!p11) {
                    v6_12 = do3.bg_step_indicator_active;
                } else {
                    v6_12 = do3.bg_step_indicator_success;
                }
                int v8_0;
                ((android.view.View) v0_5.get(v5_0)).setBackground(en0.b(this.getContext(), v6_12));
                android.content.Context v6_1 = ((android.widget.TextView) v1_2.get(v5_0));
                int v7_0 = this.getContext();
                if (!p11) {
                    v8_0 = vn3.overlay_primary;
                } else {
                    v8_0 = vn3.overlay_success;
                }
                v6_1.setTextColor(fn0.a(v7_0, v8_0));
            }
            v5_0++;
        }
        int v0_3 = ((java.util.Collection) v2_2).size();
        int v1_3 = 0;
        while (v1_3 < v0_3) {
            android.graphics.drawable.Drawable v3_4;
            if (v1_3 >= p10) {
                v3_4 = 0;
            } else {
                v3_4 = 1;
            }
            android.graphics.drawable.Drawable v3_5;
            android.view.View v5_2 = ((android.view.View) v2_2.get(v1_3));
            android.content.Context v6_2 = this.getContext();
            if (v3_4 == null) {
                v3_5 = do3.bg_step_line;
            } else {
                v3_5 = do3.bg_step_line_active;
            }
            v5_2.setBackground(en0.b(v6_2, v3_5));
            v1_3++;
        }
        return;
    }

    public final kotlin.jvm.functions.Function0 getOnCloseClick()
    {
        return this.r;
    }

    public final boolean getPureUsbMode()
    {
        return this.t;
    }

    public final void setOnCloseClick(kotlin.jvm.functions.Function0 p1)
    {
        this.r = p1;
        return;
    }

    public final void setPureUsbMode(boolean p2)
    {
        if (this.t != p2) {
            int v2_1;
            this.t = p2;
            if (p2 == 0) {
                v2_1 = lp3.overlay_step_bluetooth;
            } else {
                v2_1 = lp3.overlay_step_usb_data;
            }
            this.l.setText(v2_1);
            return;
        } else {
            return;
        }
    }
}
