package com.yunke.lib_call.dialer.widget;
public final class CheckableLabeledButton extends android.widget.LinearLayout implements android.widget.Checkable {
    public boolean a;
    public final boolean b;
    public kf0 c;
    public final android.widget.ImageView d;
    public final android.widget.TextView e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    public CheckableLabeledButton(android.content.Context p7)
    {
        p7.getClass();
        this(p7, 0, 0, 6, 0);
        return;
    }

    public CheckableLabeledButton(android.content.Context p7, android.util.AttributeSet p8)
    {
        p7.getClass();
        this(p7, p8, 0, 4, 0);
        return;
    }

    public CheckableLabeledButton(android.content.Context p10, android.util.AttributeSet p11, int p12)
    {
        p10.getClass();
        super(p10, p11, p12);
        super.b = 1;
        super.setOrientation(1);
        super.setGravity(17);
        int v1_0 = super.getResources().getDimensionPixelSize(com.yunke.module_call.R$dimen.incall_button_size);
        int v2_3 = ((v1_0 - super.getResources().getDimensionPixelSize(com.yunke.module_call.R$dimen.incall_button_icon_size)) / 2);
        int v3_2 = super.getResources().getDimensionPixelOffset(com.yunke.module_call.R$dimen.incall_button_label_margin_top);
        int v4_2 = fn0.a(p10, com.yunke.module_call.R$color.incall_button_normal);
        super.f = v4_2;
        super.g = fn0.a(p10, com.yunke.module_call.R$color.incall_button_checked);
        int v5_3 = fn0.a(p10, com.yunke.module_call.R$color.incall_button_background);
        super.h = v5_3;
        super.i = fn0.a(p10, com.yunke.module_call.R$color.incall_button_background_checked);
        android.widget.TextView v11_1 = p10.obtainStyledAttributes(p11, com.yunke.module_call.R$styleable.CheckableLabeledButton);
        v11_1.getClass();
        android.graphics.drawable.Drawable v6_4 = v11_1.getDrawable(com.yunke.module_call.R$styleable.CheckableLabeledButton_buttonIcon);
        String v7_1 = v11_1.getString(com.yunke.module_call.R$styleable.CheckableLabeledButton_buttonLabel);
        super.b = v11_1.getBoolean(com.yunke.module_call.R$styleable.CheckableLabeledButton_isCheckable, 1);
        v11_1.recycle();
        android.widget.TextView v11_3 = super.getResources().getDimensionPixelOffset(com.yunke.module_call.R$dimen.incall_button_margin);
        super.setPadding(v11_3, (v11_3 / 2), v11_3, (v11_3 / 2));
        android.widget.TextView v11_5 = new android.widget.ImageView(p10);
        v11_5.setLayoutParams(new android.widget.LinearLayout$LayoutParams(v1_0, v1_0));
        v11_5.setPadding(v2_3, v2_3, v2_3, v2_3);
        v11_5.setImageDrawable(v6_4);
        v11_5.setImageTintMode(android.graphics.PorterDuff$Mode.SRC_IN);
        v11_5.setImageTintList(android.content.res.ColorStateList.valueOf(v4_2));
        v11_5.setBackgroundResource(com.yunke.module_call.R$drawable.bg_incall_button);
        int v1_4 = v11_5.getBackground();
        if (v1_4 != 0) {
            v1_4.setTint(v5_3);
        }
        v11_5.setScaleType(android.widget.ImageView$ScaleType.FIT_CENTER);
        v11_5.setDuplicateParentStateEnabled(1);
        super.d = v11_5;
        super.addView(v11_5);
        android.widget.TextView v11_7 = new android.widget.TextView(p10);
        int v10_3 = new android.widget.LinearLayout$LayoutParams(-2, -2);
        v10_3.topMargin = v3_2;
        v11_7.setLayoutParams(v10_3);
        v11_7.setText(v7_1);
        v11_7.setTextColor(v4_2);
        v11_7.setTextSize(1094713344);
        v11_7.setSingleLine(1);
        v11_7.setMaxEms(9);
        v11_7.setGravity(17);
        v11_7.setDuplicateParentStateEnabled(1);
        super.e = v11_7;
        super.addView(v11_7);
        super.setFocusable(1);
        super.setClickable(1);
        super.setOutlineProvider(0);
        return;
    }

    public synthetic CheckableLabeledButton(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public final boolean isChecked()
    {
        return this.a;
    }

    public final void onRestoreInstanceState(android.os.Parcelable p2)
    {
        if (!(p2 instanceof com.yunke.lib_call.dialer.widget.CheckableLabeledButton$SavedState)) {
            super.onRestoreInstanceState(p2);
            return;
        } else {
            super.onRestoreInstanceState(((com.yunke.lib_call.dialer.widget.CheckableLabeledButton$SavedState) p2).getSuperState());
            this.setChecked(((com.yunke.lib_call.dialer.widget.CheckableLabeledButton$SavedState) p2).a);
            return;
        }
    }

    public final android.os.Parcelable onSaveInstanceState()
    {
        return new com.yunke.lib_call.dialer.widget.CheckableLabeledButton$SavedState(this.a, super.onSaveInstanceState());
    }

    public final boolean performClick()
    {
        if (this.b) {
            this.toggle();
        }
        return super.performClick();
    }

    public void setChecked(boolean p5)
    {
        if (this.a != p5) {
            kotlin.jvm.functions.Function2 v0_4;
            this.a = p5;
            if (p5 == null) {
                v0_4 = this.f;
            } else {
                v0_4 = this.g;
            }
            android.widget.TextView v1_1;
            if (p5 == null) {
                v1_1 = this.h;
            } else {
                v1_1 = this.i;
            }
            android.widget.ImageView v3 = this.d;
            v3.setImageTintList(android.content.res.ColorStateList.valueOf(v0_4));
            android.graphics.drawable.Drawable v2_1 = v3.getBackground();
            if (v2_1 != null) {
                v2_1.setTint(v1_1);
            }
            this.e.setTextColor(v0_4);
            this.refreshDrawableState();
            kotlin.jvm.functions.Function2 v0_1 = this.c;
            if (v0_1 != null) {
                ((com.yunke.lib_call.dialer.widget.CheckableLabeledButton$setOnCheckedChangeListener$1) v0_1).a.invoke(this, Boolean.valueOf(p5));
            }
        }
        return;
    }

    public void setEnabled(boolean p1)
    {
        int v1_1;
        super.setEnabled(p1);
        if (p1 == 0) {
            v1_1 = 1053609165;
        } else {
            v1_1 = 1065353216;
        }
        this.setAlpha(v1_1);
        return;
    }

    public final void setIconDrawable(android.graphics.drawable.Drawable p1)
    {
        this.d.setImageDrawable(p1);
        return;
    }

    public final void setIconResource(int p1)
    {
        this.d.setImageResource(p1);
        return;
    }

    public final void setLabelText(int p1)
    {
        this.e.setText(p1);
        return;
    }

    public final void setLabelText(String p1)
    {
        this.e.setText(p1);
        return;
    }

    public final void setOnCheckedChangeListener(kf0 p1)
    {
        this.c = p1;
        return;
    }

    public final void setOnCheckedChangeListener(kotlin.jvm.functions.Function2 p2)
    {
        p2.getClass();
        this.c = new com.yunke.lib_call.dialer.widget.CheckableLabeledButton$setOnCheckedChangeListener$1(p2);
        return;
    }

    public final void toggle()
    {
        if (this.b) {
            this.setChecked((this.a ^ 1));
        }
        return;
    }
}
