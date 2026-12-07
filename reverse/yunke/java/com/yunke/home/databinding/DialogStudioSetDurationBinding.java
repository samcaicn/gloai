package com.yunke.home.databinding;
public final class DialogStudioSetDurationBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.LinearLayoutCompat bottomSheet;
    public final android.widget.Button btnCommit;
    public final android.widget.ImageView ivClose;
    public final com.shawnlin.numberpicker.NumberPicker npStartHour;
    public final com.shawnlin.numberpicker.NumberPicker npStartMinute;
    private final androidx.appcompat.widget.LinearLayoutCompat rootView;
    public final android.widget.TextView tvTitle;

    private DialogStudioSetDurationBinding(androidx.appcompat.widget.LinearLayoutCompat p1, androidx.appcompat.widget.LinearLayoutCompat p2, android.widget.Button p3, android.widget.ImageView p4, com.shawnlin.numberpicker.NumberPicker p5, com.shawnlin.numberpicker.NumberPicker p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.bottomSheet = p2;
        this.btnCommit = p3;
        this.ivClose = p4;
        this.npStartHour = p5;
        this.npStartMinute = p6;
        this.tvTitle = p7;
        return;
    }

    public static com.yunke.home.databinding.DialogStudioSetDurationBinding bind(android.view.View p8)
    {
        com.yunke.home.databinding.DialogStudioSetDurationBinding v0_0 = com.yunke.home.R$id.btn_commit;
        android.widget.Button v3_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v3_1 != null) {
            v0_0 = com.yunke.home.R$id.ivClose;
            android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v4_1 != null) {
                v0_0 = com.yunke.home.R$id.npStartHour;
                com.shawnlin.numberpicker.NumberPicker v5_1 = ((com.shawnlin.numberpicker.NumberPicker) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v5_1 != null) {
                    v0_0 = com.yunke.home.R$id.npStartMinute;
                    com.shawnlin.numberpicker.NumberPicker v6_1 = ((com.shawnlin.numberpicker.NumberPicker) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                    if (v6_1 != null) {
                        v0_0 = com.yunke.home.R$id.tvTitle;
                        android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                        if (v7_1 != null) {
                            return new com.yunke.home.databinding.DialogStudioSetDurationBinding(((androidx.appcompat.widget.LinearLayoutCompat) p8), ((androidx.appcompat.widget.LinearLayoutCompat) p8), v3_1, v4_1, v5_1, v6_1, v7_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.DialogStudioSetDurationBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogStudioSetDurationBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogStudioSetDurationBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogStudioSetDurationBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_studio_set_duration, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogStudioSetDurationBinding.bind(v2_1);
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
