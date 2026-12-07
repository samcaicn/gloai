package com.yunke.versioncontrol.databinding;
public final class DialogConfirmBinding {
    public final android.widget.TextView btnDialogCancel;
    public final android.widget.TextView btnDialogConfirm;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvDialogMessage;
    public final android.widget.TextView tvDialogTitle;

    private DialogConfirmBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.btnDialogCancel = p2;
        this.btnDialogConfirm = p3;
        this.tvDialogMessage = p4;
        this.tvDialogTitle = p5;
        return;
    }

    public static com.yunke.versioncontrol.databinding.DialogConfirmBinding bind(android.view.View p8)
    {
        int v0_0 = 2131230830;
        android.widget.TextView v4_1 = ((android.widget.TextView) o2.i.e(p8, 2131230830));
        if (v4_1 != null) {
            v0_0 = 2131230831;
            android.widget.TextView v5_0 = ((android.widget.TextView) o2.i.e(p8, 2131230831));
            if (v5_0 != null) {
                v0_0 = 2131231300;
                android.widget.TextView v6_1 = ((android.widget.TextView) o2.i.e(p8, 2131231300));
                if (v6_1 != null) {
                    v0_0 = 2131231301;
                    android.widget.TextView v7_1 = ((android.widget.TextView) o2.i.e(p8, 2131231301));
                    if (v7_1 != null) {
                        return new com.yunke.versioncontrol.databinding.DialogConfirmBinding(((android.widget.LinearLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.versioncontrol.databinding.DialogConfirmBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.DialogConfirmBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.DialogConfirmBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.DialogConfirmBinding v2_1 = p2.inflate(2131427380, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.DialogConfirmBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
