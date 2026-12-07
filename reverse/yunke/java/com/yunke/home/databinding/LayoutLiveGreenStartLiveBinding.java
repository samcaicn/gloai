package com.yunke.home.databinding;
public final class LayoutLiveGreenStartLiveBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatTextView btnBackToBackground;
    public final com.yunke.home.databinding.LayoutCoverAndTitleSettingBinding layoutCoverAndSetting;
    public final com.yunke.home.databinding.LayoutLiveGreenAddItemBinding layoutStartLive;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private LayoutLiveGreenStartLiveBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatTextView p2, com.yunke.home.databinding.LayoutCoverAndTitleSettingBinding p3, com.yunke.home.databinding.LayoutLiveGreenAddItemBinding p4)
    {
        this.rootView = p1;
        this.btnBackToBackground = p2;
        this.layoutCoverAndSetting = p3;
        this.layoutStartLive = p4;
        return;
    }

    public static com.yunke.home.databinding.LayoutLiveGreenStartLiveBinding bind(android.view.View p4)
    {
        com.yunke.home.databinding.LayoutLiveGreenAddItemBinding v0_0 = com.yunke.home.R$id.btnBackToBackground;
        String v1_2 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.layoutCoverAndSetting;
            com.yunke.home.databinding.LayoutLiveGreenAddItemBinding v2_2 = androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0);
            if (v2_2 != null) {
                com.yunke.home.databinding.LayoutLiveGreenAddItemBinding v0_1 = com.yunke.home.databinding.LayoutCoverAndTitleSettingBinding.bind(v2_2);
                com.yunke.home.databinding.LayoutLiveGreenAddItemBinding v2_0 = com.yunke.home.R$id.layoutStartLive;
                com.yunke.home.databinding.LayoutLiveGreenStartLiveBinding v3_0 = androidx.viewbinding.ViewBindings.findChildViewById(p4, v2_0);
                if (v3_0 == null) {
                    v0_0 = v2_0;
                } else {
                    return new com.yunke.home.databinding.LayoutLiveGreenStartLiveBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v0_1, com.yunke.home.databinding.LayoutLiveGreenAddItemBinding.bind(v3_0));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.LayoutLiveGreenStartLiveBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.LayoutLiveGreenStartLiveBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.LayoutLiveGreenStartLiveBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.LayoutLiveGreenStartLiveBinding v2_1 = p2.inflate(com.yunke.home.R$layout.layout_live_green_start_live, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.LayoutLiveGreenStartLiveBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
