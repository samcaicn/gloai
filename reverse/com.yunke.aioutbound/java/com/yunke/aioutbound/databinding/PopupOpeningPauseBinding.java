package com.yunke.aioutbound.databinding;
public final class PopupOpeningPauseBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout llPauseOptions;
    private final android.widget.LinearLayout rootView;

    private PopupOpeningPauseBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2)
    {
        this.rootView = p1;
        this.llPauseOptions = p2;
        return;
    }

    public static com.yunke.aioutbound.databinding.PopupOpeningPauseBinding bind(android.view.View p2)
    {
        String v0_0 = jo3.llPauseOptions;
        android.widget.LinearLayout v1_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p2));
        if (v1_1 == null) {
            mv4.b("Missing required view with ID: ".concat(p2.getResources().getResourceName(v0_0)));
            return 0;
        } else {
            return new com.yunke.aioutbound.databinding.PopupOpeningPauseBinding(((android.widget.LinearLayout) p2), v1_1);
        }
    }

    public static com.yunke.aioutbound.databinding.PopupOpeningPauseBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.PopupOpeningPauseBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.PopupOpeningPauseBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.PopupOpeningPauseBinding v2_1 = p2.inflate(ap3.popup_opening_pause, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.PopupOpeningPauseBinding.bind(v2_1);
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
