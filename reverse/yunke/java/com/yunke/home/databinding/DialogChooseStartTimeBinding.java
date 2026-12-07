package com.yunke.home.databinding;
public final class DialogChooseStartTimeBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.LinearLayoutCompat bottomSheet;
    public final android.widget.Button btnCommit;
    public final android.widget.ImageView ivClose;
    public final androidx.appcompat.widget.LinearLayoutCompat llTime;
    public final com.shawnlin.numberpicker.NumberPicker npStartDate;
    public final com.shawnlin.numberpicker.NumberPicker npStartHour;
    public final com.shawnlin.numberpicker.NumberPicker npStartMinute;
    private final androidx.appcompat.widget.LinearLayoutCompat rootView;
    public final android.widget.TextView tvMyTask;
    public final android.widget.TextView tvTitle;

    private DialogChooseStartTimeBinding(androidx.appcompat.widget.LinearLayoutCompat p1, androidx.appcompat.widget.LinearLayoutCompat p2, android.widget.Button p3, android.widget.ImageView p4, androidx.appcompat.widget.LinearLayoutCompat p5, com.shawnlin.numberpicker.NumberPicker p6, com.shawnlin.numberpicker.NumberPicker p7, com.shawnlin.numberpicker.NumberPicker p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.bottomSheet = p2;
        this.btnCommit = p3;
        this.ivClose = p4;
        this.llTime = p5;
        this.npStartDate = p6;
        this.npStartHour = p7;
        this.npStartMinute = p8;
        this.tvMyTask = p9;
        this.tvTitle = p10;
        return;
    }

    public static com.yunke.home.databinding.DialogChooseStartTimeBinding bind(android.view.View p11)
    {
        com.yunke.home.databinding.DialogChooseStartTimeBinding v0_0 = com.yunke.home.R$id.btn_commit;
        android.widget.Button v3_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v3_1 != null) {
            v0_0 = com.yunke.home.R$id.ivClose;
            android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v4_1 != null) {
                v0_0 = com.yunke.home.R$id.llTime;
                androidx.appcompat.widget.LinearLayoutCompat v5_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v5_1 != null) {
                    v0_0 = com.yunke.home.R$id.npStartDate;
                    com.shawnlin.numberpicker.NumberPicker v6_1 = ((com.shawnlin.numberpicker.NumberPicker) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v6_1 != null) {
                        v0_0 = com.yunke.home.R$id.npStartHour;
                        com.shawnlin.numberpicker.NumberPicker v7_1 = ((com.shawnlin.numberpicker.NumberPicker) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v7_1 != null) {
                            v0_0 = com.yunke.home.R$id.npStartMinute;
                            com.shawnlin.numberpicker.NumberPicker v8_1 = ((com.shawnlin.numberpicker.NumberPicker) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v8_1 != null) {
                                v0_0 = com.yunke.home.R$id.tvMyTask;
                                android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                                if (v9_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tvTitle;
                                    android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                                    if (v10_1 != null) {
                                        return new com.yunke.home.databinding.DialogChooseStartTimeBinding(((androidx.appcompat.widget.LinearLayoutCompat) p11), ((androidx.appcompat.widget.LinearLayoutCompat) p11), v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.DialogChooseStartTimeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogChooseStartTimeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogChooseStartTimeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogChooseStartTimeBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_choose_start_time, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogChooseStartTimeBinding.bind(v2_1);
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
