package com.yunke.versioncontrol.databinding;
public final class DialogTerminalFullBinding {
    public final android.widget.TextView btnClose;
    public final android.widget.TextView btnReboot;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvTerminal;
    public final android.widget.TextView tvTitle;

    private DialogTerminalFullBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.btnClose = p2;
        this.btnReboot = p3;
        this.tvTerminal = p4;
        this.tvTitle = p5;
        return;
    }

    public static com.yunke.versioncontrol.databinding.DialogTerminalFullBinding bind(android.view.View p8)
    {
        int v0_0 = 2131230828;
        android.widget.TextView v4_1 = ((android.widget.TextView) o2.i.e(p8, 2131230828));
        if (v4_1 != null) {
            v0_0 = 2131230838;
            android.widget.TextView v5_0 = ((android.widget.TextView) o2.i.e(p8, 2131230838));
            if (v5_0 != null) {
                v0_0 = 2131231334;
                android.widget.TextView v6_1 = ((android.widget.TextView) o2.i.e(p8, 2131231334));
                if (v6_1 != null) {
                    v0_0 = 2131231335;
                    android.widget.TextView v7_1 = ((android.widget.TextView) o2.i.e(p8, 2131231335));
                    if (v7_1 != null) {
                        return new com.yunke.versioncontrol.databinding.DialogTerminalFullBinding(((android.widget.LinearLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.versioncontrol.databinding.DialogTerminalFullBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.DialogTerminalFullBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.DialogTerminalFullBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.DialogTerminalFullBinding v2_1 = p2.inflate(2131427383, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.DialogTerminalFullBinding.bind(v2_1);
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
