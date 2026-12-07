package com.yunke.versioncontrol.databinding;
public final class MainTitleBarBinding {
    public final android.widget.TextView barTitle;
    public final android.widget.ImageView imgMenu;
    private final android.widget.RelativeLayout rootView;

    private MainTitleBarBinding(android.widget.RelativeLayout p1, android.widget.TextView p2, android.widget.ImageView p3)
    {
        this.rootView = p1;
        this.barTitle = p2;
        this.imgMenu = p3;
        return;
    }

    public static com.yunke.versioncontrol.databinding.MainTitleBarBinding bind(android.view.View p3)
    {
        com.yunke.versioncontrol.databinding.MainTitleBarBinding v0_0 = 2131230809;
        String v1_2 = ((android.widget.TextView) o2.i.e(p3, 2131230809));
        if (v1_2 != null) {
            v0_0 = 2131230990;
            android.widget.ImageView v2_1 = ((android.widget.ImageView) o2.i.e(p3, 2131230990));
            if (v2_1 != null) {
                return new com.yunke.versioncontrol.databinding.MainTitleBarBinding(((android.widget.RelativeLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.versioncontrol.databinding.MainTitleBarBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.MainTitleBarBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.MainTitleBarBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.MainTitleBarBinding v2_1 = p2.inflate(2131427401, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.MainTitleBarBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.RelativeLayout getRoot()
    {
        return this.rootView;
    }
}
