package com.yunke.helper.ui.tiktok;
public final class TokerHistoryActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityTokerHistoryBinding a;
    private net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator b;
    private final java.util.List c;
    private int d;

    static TokerHistoryActivity()
    {
        return;
    }

    public TokerHistoryActivity()
    {
        this.c = kotlin.collections.CollectionsKt.listOf(new String[] {"抖音视频", "抖音同城", "小红书", "朋友圈"}));
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.tiktok.TokerHistoryActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.tiktok.TokerHistoryActivity.O(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityTokerHistoryBinding K(com.yunke.helper.ui.tiktok.TokerHistoryActivity p0)
    {
        return p0.a;
    }

    public static final synthetic java.util.List L(com.yunke.helper.ui.tiktok.TokerHistoryActivity p0)
    {
        return p0.c;
    }

    public static final synthetic void M(com.yunke.helper.ui.tiktok.TokerHistoryActivity p0, int p1)
    {
        p0.d = p1;
        return;
    }

    private final void N()
    {
        net.lucode.hackware.magicindicator.MagicIndicator v0_0 = this.a;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.magicIndicator.setBackgroundColor(android.graphics.Color.parseColor("#00000000"));
        net.lucode.hackware.magicindicator.MagicIndicator v0_2 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this);
        this.b = v0_2;
        v0_2.setScrollPivotX(1051931443);
        net.lucode.hackware.magicindicator.MagicIndicator v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_3 = 0;
        }
        v0_3.setAdapter(new com.yunke.helper.ui.tiktok.TokerHistoryActivity$initIndicator$1(this));
        net.lucode.hackware.magicindicator.MagicIndicator v0_4 = this.b;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_4 = 0;
        }
        v0_4.o();
        net.lucode.hackware.magicindicator.MagicIndicator v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        net.lucode.hackware.magicindicator.MagicIndicator v0_6 = v0_5.magicIndicator;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v1_1 = this.b;
        if (v1_1 != null) {
            v2 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
        }
        v0_6.setNavigator(v2);
        return;
    }

    private static final void O(com.yunke.helper.ui.tiktok.TokerHistoryActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    private final void P()
    {
        androidx.viewpager2.widget.ViewPager2 v0_0 = this.a;
        com.yunke.helper.ui.tiktok.TokerHistoryActivity$initViewPager$2 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.vp.setAdapter(new com.yunke.helper.ui.tiktok.TokerHistoryActivity$initViewPager$1(this));
        androidx.viewpager2.widget.ViewPager2 v0_1 = this.a;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.vp.registerOnPageChangeCallback(new com.yunke.helper.ui.tiktok.TokerHistoryActivity$initViewPager$2(this));
        return;
    }

    protected void initView()
    {
        android.widget.ImageView v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivBack.setOnClickListener(new com.yunke.helper.ui.tiktok.t0(this));
        this.N();
        this.P();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityTokerHistoryBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…is@TokerHistoryActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
