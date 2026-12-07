package com.yunke.home.databinding;
public final class DialogChangeShowCarTimeBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.LinearLayoutCompat bottomSheet;
    public final android.widget.ImageView ivClose;
    public final com.shawnlin.numberpicker.NumberPicker npEndHour;
    public final com.shawnlin.numberpicker.NumberPicker npEndMinute;
    public final com.shawnlin.numberpicker.NumberPicker npEndSec;
    public final com.shawnlin.numberpicker.NumberPicker npStartHour;
    public final com.shawnlin.numberpicker.NumberPicker npStartMinute;
    public final com.shawnlin.numberpicker.NumberPicker npStartSec;
    private final androidx.appcompat.widget.LinearLayoutCompat rootView;
    public final com.lihang.ShadowLayout slBtn;
    public final android.widget.TextView tvTitle;

    private DialogChangeShowCarTimeBinding(androidx.appcompat.widget.LinearLayoutCompat p1, androidx.appcompat.widget.LinearLayoutCompat p2, android.widget.ImageView p3, com.shawnlin.numberpicker.NumberPicker p4, com.shawnlin.numberpicker.NumberPicker p5, com.shawnlin.numberpicker.NumberPicker p6, com.shawnlin.numberpicker.NumberPicker p7, com.shawnlin.numberpicker.NumberPicker p8, com.shawnlin.numberpicker.NumberPicker p9, com.lihang.ShadowLayout p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.bottomSheet = p2;
        this.ivClose = p3;
        this.npEndHour = p4;
        this.npEndMinute = p5;
        this.npEndSec = p6;
        this.npStartHour = p7;
        this.npStartMinute = p8;
        this.npStartSec = p9;
        this.slBtn = p10;
        this.tvTitle = p11;
        return;
    }

    public static com.yunke.home.databinding.DialogChangeShowCarTimeBinding bind(android.view.View p12)
    {
        com.yunke.home.databinding.DialogChangeShowCarTimeBinding v0_0 = com.yunke.home.R$id.ivClose;
        android.widget.ImageView v3_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
        if (v3_1 != null) {
            v0_0 = com.yunke.home.R$id.npEndHour;
            com.shawnlin.numberpicker.NumberPicker v4_1 = ((com.shawnlin.numberpicker.NumberPicker) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
            if (v4_1 != null) {
                v0_0 = com.yunke.home.R$id.npEndMinute;
                com.shawnlin.numberpicker.NumberPicker v5_1 = ((com.shawnlin.numberpicker.NumberPicker) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                if (v5_1 != null) {
                    v0_0 = com.yunke.home.R$id.npEndSec;
                    com.shawnlin.numberpicker.NumberPicker v6_1 = ((com.shawnlin.numberpicker.NumberPicker) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                    if (v6_1 != null) {
                        v0_0 = com.yunke.home.R$id.npStartHour;
                        com.shawnlin.numberpicker.NumberPicker v7_1 = ((com.shawnlin.numberpicker.NumberPicker) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                        if (v7_1 != null) {
                            v0_0 = com.yunke.home.R$id.npStartMinute;
                            com.shawnlin.numberpicker.NumberPicker v8_1 = ((com.shawnlin.numberpicker.NumberPicker) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                            if (v8_1 != null) {
                                v0_0 = com.yunke.home.R$id.npStartSec;
                                com.shawnlin.numberpicker.NumberPicker v9_1 = ((com.shawnlin.numberpicker.NumberPicker) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                if (v9_1 != null) {
                                    v0_0 = com.yunke.home.R$id.sl_btn;
                                    com.lihang.ShadowLayout v10_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                    if (v10_1 != null) {
                                        v0_0 = com.yunke.home.R$id.tvTitle;
                                        android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                        if (v11_1 != null) {
                                            return new com.yunke.home.databinding.DialogChangeShowCarTimeBinding(((androidx.appcompat.widget.LinearLayoutCompat) p12), ((androidx.appcompat.widget.LinearLayoutCompat) p12), v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.DialogChangeShowCarTimeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogChangeShowCarTimeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogChangeShowCarTimeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogChangeShowCarTimeBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_change_show_car_time, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogChangeShowCarTimeBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.appcompat.widget.LinearLayoutCompat getRoot()
    {
        return this.rootView;
    }
}
