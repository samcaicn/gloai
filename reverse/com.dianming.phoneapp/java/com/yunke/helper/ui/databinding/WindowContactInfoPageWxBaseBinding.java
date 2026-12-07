package com.yunke.helper.ui.databinding;
public final class WindowContactInfoPageWxBaseBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout llPersonInfo;
    public final android.widget.LinearLayout llWxInfo;
    private final android.widget.ScrollView rootView;
    public final android.widget.TextView tvWxInfo;

    private WindowContactInfoPageWxBaseBinding(android.widget.ScrollView p1, android.widget.LinearLayout p2, android.widget.LinearLayout p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.llPersonInfo = p2;
        this.llWxInfo = p3;
        this.tvWxInfo = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowContactInfoPageWxBaseBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.WindowContactInfoPageWxBaseBinding v0_0 = 2131364000;
        String v1_2 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364000));
        if (v1_2 != null) {
            v0_0 = 2131364031;
            android.widget.LinearLayout v2_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364031));
            if (v2_1 != null) {
                v0_0 = 2131366198;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131366198));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.WindowContactInfoPageWxBaseBinding(((android.widget.ScrollView) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowContactInfoPageWxBaseBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowContactInfoPageWxBaseBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowContactInfoPageWxBaseBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowContactInfoPageWxBaseBinding v2_1 = p2.inflate(2131560525, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowContactInfoPageWxBaseBinding.bind(v2_1);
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
