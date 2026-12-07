package com.yunke.versioncontrol.databinding;
public final class DialogSystemNotificationBinding {
    public final android.widget.TextView btnCancel;
    public final android.widget.TextView btnGo;
    public final android.widget.ImageView ivNotificationIcon;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvNotificationMessage;
    public final android.widget.TextView tvNotificationTitle;

    private DialogSystemNotificationBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.ImageView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.btnCancel = p2;
        this.btnGo = p3;
        this.ivNotificationIcon = p4;
        this.tvNotificationMessage = p5;
        this.tvNotificationTitle = p6;
        return;
    }

    public static com.yunke.versioncontrol.databinding.DialogSystemNotificationBinding bind(android.view.View p9)
    {
        int v0_0 = 2131230827;
        android.widget.TextView v4_1 = ((android.widget.TextView) o2.i.e(p9, 2131230827));
        if (v4_1 != null) {
            v0_0 = 2131230833;
            android.widget.TextView v5_0 = ((android.widget.TextView) o2.i.e(p9, 2131230833));
            if (v5_0 != null) {
                v0_0 = 2131231010;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) o2.i.e(p9, 2131231010));
                if (v6_1 != null) {
                    v0_0 = 2131231321;
                    android.widget.TextView v7_1 = ((android.widget.TextView) o2.i.e(p9, 2131231321));
                    if (v7_1 != null) {
                        v0_0 = 2131231322;
                        android.widget.TextView v8_1 = ((android.widget.TextView) o2.i.e(p9, 2131231322));
                        if (v8_1 != null) {
                            return new com.yunke.versioncontrol.databinding.DialogSystemNotificationBinding(((android.widget.LinearLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.versioncontrol.databinding.DialogSystemNotificationBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.DialogSystemNotificationBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.DialogSystemNotificationBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.DialogSystemNotificationBinding v2_1 = p2.inflate(2131427382, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.DialogSystemNotificationBinding.bind(v2_1);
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
