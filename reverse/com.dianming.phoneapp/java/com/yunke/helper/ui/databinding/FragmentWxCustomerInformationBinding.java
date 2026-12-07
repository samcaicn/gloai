package com.yunke.helper.ui.databinding;
public final class FragmentWxCustomerInformationBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout llUsernameCellphone;
    public final android.widget.ImageView rlDismiss;
    private final android.widget.FrameLayout rootView;
    public final net.lucode.hackware.magicindicator.MagicIndicator tabLayout;
    public final android.widget.TextView tvArea;
    public final android.widget.TextView tvRemark;
    public final android.widget.TextView tvWechatId;
    public final android.widget.TextView tvWxNickName;
    public final androidx.viewpager.widget.ViewPager viewPager;

    private FragmentWxCustomerInformationBinding(android.widget.FrameLayout p1, android.widget.LinearLayout p2, android.widget.ImageView p3, net.lucode.hackware.magicindicator.MagicIndicator p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, androidx.viewpager.widget.ViewPager p9)
    {
        this.rootView = p1;
        this.llUsernameCellphone = p2;
        this.rlDismiss = p3;
        this.tabLayout = p4;
        this.tvArea = p5;
        this.tvRemark = p6;
        this.tvWechatId = p7;
        this.tvWxNickName = p8;
        this.viewPager = p9;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentWxCustomerInformationBinding bind(android.view.View p12)
    {
        int v0_0 = 2131364024;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364024));
        if (v4_1 != null) {
            v0_0 = 2131364358;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364358));
            if (v5_0 != null) {
                v0_0 = 2131364798;
                net.lucode.hackware.magicindicator.MagicIndicator v6_1 = ((net.lucode.hackware.magicindicator.MagicIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364798));
                if (v6_1 != null) {
                    v0_0 = 2131365054;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365054));
                    if (v7_1 != null) {
                        v0_0 = 2131365770;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365770));
                        if (v8_1 != null) {
                            v0_0 = 2131366145;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131366145));
                            if (v9_1 != null) {
                                v0_0 = 2131366200;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131366200));
                                if (v10_1 != null) {
                                    v0_0 = 2131366345;
                                    androidx.viewpager.widget.ViewPager v11_1 = ((androidx.viewpager.widget.ViewPager) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131366345));
                                    if (v11_1 != null) {
                                        return new com.yunke.helper.ui.databinding.FragmentWxCustomerInformationBinding(((android.widget.FrameLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentWxCustomerInformationBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentWxCustomerInformationBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentWxCustomerInformationBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentWxCustomerInformationBinding v2_1 = p2.inflate(2131559227, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentWxCustomerInformationBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView;
    }
}
