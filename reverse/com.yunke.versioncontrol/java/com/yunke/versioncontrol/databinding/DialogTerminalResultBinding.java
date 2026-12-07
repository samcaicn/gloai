package com.yunke.versioncontrol.databinding;
public final class DialogTerminalResultBinding {
    private final android.widget.ScrollView rootView;
    public final android.widget.TextView tvTerminal;

    private DialogTerminalResultBinding(android.widget.ScrollView p1, android.widget.TextView p2)
    {
        this.rootView = p1;
        this.tvTerminal = p2;
        return;
    }

    public static com.yunke.versioncontrol.databinding.DialogTerminalResultBinding bind(android.view.View p2)
    {
        String v1_2 = ((android.widget.TextView) o2.i.e(p2, 2131231334));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131231334)));
        } else {
            return new com.yunke.versioncontrol.databinding.DialogTerminalResultBinding(((android.widget.ScrollView) p2), v1_2);
        }
    }

    public static com.yunke.versioncontrol.databinding.DialogTerminalResultBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.DialogTerminalResultBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.DialogTerminalResultBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.DialogTerminalResultBinding v2_1 = p2.inflate(2131427384, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.DialogTerminalResultBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.ScrollView getRoot()
    {
        return this.rootView;
    }
}
