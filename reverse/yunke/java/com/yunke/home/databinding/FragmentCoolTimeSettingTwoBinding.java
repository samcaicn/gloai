package com.yunke.home.databinding;
public final class FragmentCoolTimeSettingTwoBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.LinearLayoutCompat bottomSheet;
    public final com.shawnlin.numberpicker.NumberPicker np;
    private final androidx.appcompat.widget.LinearLayoutCompat rootView;
    public final com.lihang.ShadowLayout slBtn;

    private FragmentCoolTimeSettingTwoBinding(androidx.appcompat.widget.LinearLayoutCompat p1, androidx.appcompat.widget.LinearLayoutCompat p2, com.shawnlin.numberpicker.NumberPicker p3, com.lihang.ShadowLayout p4)
    {
        this.rootView = p1;
        this.bottomSheet = p2;
        this.np = p3;
        this.slBtn = p4;
        return;
    }

    public static com.yunke.home.databinding.FragmentCoolTimeSettingTwoBinding bind(android.view.View p4)
    {
        String v1_1 = com.yunke.home.R$id.np;
        com.shawnlin.numberpicker.NumberPicker v2_1 = ((com.shawnlin.numberpicker.NumberPicker) androidx.viewbinding.ViewBindings.findChildViewById(p4, v1_1));
        if (v2_1 != null) {
            v1_1 = com.yunke.home.R$id.sl_btn;
            com.lihang.ShadowLayout v3_0 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, v1_1));
            if (v3_0 != null) {
                return new com.yunke.home.databinding.FragmentCoolTimeSettingTwoBinding(((androidx.appcompat.widget.LinearLayoutCompat) p4), ((androidx.appcompat.widget.LinearLayoutCompat) p4), v2_1, v3_0);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v1_1)));
    }

    public static com.yunke.home.databinding.FragmentCoolTimeSettingTwoBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentCoolTimeSettingTwoBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentCoolTimeSettingTwoBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentCoolTimeSettingTwoBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_cool_time_setting_two, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentCoolTimeSettingTwoBinding.bind(v2_1);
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
