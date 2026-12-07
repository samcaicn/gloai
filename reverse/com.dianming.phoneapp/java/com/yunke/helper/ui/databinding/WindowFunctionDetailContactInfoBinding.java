package com.yunke.helper.ui.databinding;
public final class WindowFunctionDetailContactInfoBinding implements androidx.viewbinding.ViewBinding {
    public final com.liuguangqiang.swipeback.SwipeBackLayout container;
    public final android.widget.LinearLayout llUsernameCellphone;
    public final android.widget.ImageView rlDismiss;
    private final android.widget.FrameLayout rootView;
    public final net.lucode.hackware.magicindicator.MagicIndicator tabLayout;
    public final android.widget.TextView tvArea;
    public final android.widget.TextView tvRemark;
    public final android.widget.TextView tvWechatId;
    public final android.widget.TextView tvWxNickName;
    public final androidx.viewpager.widget.ViewPager viewPager;

    private WindowFunctionDetailContactInfoBinding(android.widget.FrameLayout p1, com.liuguangqiang.swipeback.SwipeBackLayout p2, android.widget.LinearLayout p3, android.widget.ImageView p4, net.lucode.hackware.magicindicator.MagicIndicator p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, androidx.viewpager.widget.ViewPager p10)
    {
        this.rootView = p1;
        this.container = p2;
        this.llUsernameCellphone = p3;
        this.rlDismiss = p4;
        this.tabLayout = p5;
        this.tvArea = p6;
        this.tvRemark = p7;
        this.tvWechatId = p8;
        this.tvWxNickName = p9;
        this.viewPager = p10;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowFunctionDetailContactInfoBinding bind(android.view.View p13)
    {
        int v0_0 = 2131362831;
        com.liuguangqiang.swipeback.SwipeBackLayout v4_1 = ((com.liuguangqiang.swipeback.SwipeBackLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362831));
        if (v4_1 != null) {
            v0_0 = 2131364024;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364024));
            if (v5_0 != null) {
                v0_0 = 2131364358;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364358));
                if (v6_1 != null) {
                    v0_0 = 2131364798;
                    net.lucode.hackware.magicindicator.MagicIndicator v7_1 = ((net.lucode.hackware.magicindicator.MagicIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364798));
                    if (v7_1 != null) {
                        v0_0 = 2131365054;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365054));
                        if (v8_1 != null) {
                            v0_0 = 2131365770;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365770));
                            if (v9_1 != null) {
                                v0_0 = 2131366145;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366145));
                                if (v10_1 != null) {
                                    v0_0 = 2131366200;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366200));
                                    if (v11_1 != null) {
                                        v0_0 = 2131366345;
                                        androidx.viewpager.widget.ViewPager v12_1 = ((androidx.viewpager.widget.ViewPager) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366345));
                                        if (v12_1 != null) {
                                            return new com.yunke.helper.ui.databinding.WindowFunctionDetailContactInfoBinding(((android.widget.FrameLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowFunctionDetailContactInfoBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowFunctionDetailContactInfoBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowFunctionDetailContactInfoBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowFunctionDetailContactInfoBinding v2_1 = p2.inflate(2131560530, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowFunctionDetailContactInfoBinding.bind(v2_1);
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
