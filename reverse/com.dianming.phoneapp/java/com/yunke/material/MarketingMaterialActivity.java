package com.yunke.material;
public final class MarketingMaterialActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private com.yunke.material.databinding.ActivityMarketingMaterialBinding a;

    public MarketingMaterialActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.material.MarketingMaterialActivity p0, android.view.View p1)
    {
        com.yunke.material.MarketingMaterialActivity.Q(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.material.MarketingMaterialActivity p0, android.view.View p1)
    {
        com.yunke.material.MarketingMaterialActivity.O(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.material.MarketingMaterialActivity p0, android.view.View p1)
    {
        com.yunke.material.MarketingMaterialActivity.P(p0, p1);
        return;
    }

    public static final synthetic com.yunke.material.databinding.ActivityMarketingMaterialBinding M(com.yunke.material.MarketingMaterialActivity p0)
    {
        return p0.a;
    }

    private final void N(java.util.ArrayList p3)
    {
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this);
        v0_1.setAdjustMode(1);
        v0_1.setAdapter(new com.yunke.material.MarketingMaterialActivity$initIndicator$1(p3, this));
        net.lucode.hackware.magicindicator.MagicIndicator v3_1 = this.a;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        v3_1.magicIndicator.setNavigator(v0_1);
        return;
    }

    private static final void O(com.yunke.material.MarketingMaterialActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    private static final void P(com.yunke.material.MarketingMaterialActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.startActivity(new android.content.Intent(p1, com.yunke.material.MyMarketingMaterialListActivity));
        return;
    }

    private static final void Q(com.yunke.material.MarketingMaterialActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.startActivity(new android.content.Intent(p1, com.yunke.material.MarketingMaterialSearchActivity));
        return;
    }

    private final void R(java.util.ArrayList p5)
    {
        com.yunke.material.MarketingMaterialActivity$initViewPager$2 v0_0 = this.a;
        com.yunke.material.databinding.ActivityMarketingMaterialBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.vpMaterial.setAdapter(new com.yunke.material.MarketingMaterialActivity$initViewPager$1(this, p5));
        androidx.viewpager2.widget.ViewPager2 v5_1 = this.a;
        if (v5_1 != null) {
            v1 = v5_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.vpMaterial.registerOnPageChangeCallback(new com.yunke.material.MarketingMaterialActivity$initViewPager$2(this));
        return;
    }

    protected void initView()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = new java.util.ArrayList();
        v0_1.add(com.yunke.common.net.entity.MaterialTypeEnum.TYPE_ALL);
        v0_1.add(com.yunke.common.net.entity.MaterialTypeEnum.TYPE_TEXT);
        v0_1.add(com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC);
        v0_1.add(com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO);
        if (!com.yunke.common.net.PrivateDomainAddress.a.b()) {
            v0_1.add(com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK);
        }
        this.N(v0_1);
        this.R(v0_1);
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = this.a;
        com.yunke.material.w v1_3 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.rlBack.setOnClickListener(new com.yunke.material.u(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rlAdd.setOnClickListener(new com.yunke.material.v(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_6 = this.a;
        if (v0_6 != null) {
            v1_3 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_3.clSearch.setOnClickListener(new com.yunke.material.w(this));
        return;
    }

    public void onClick(android.view.View p1)
    {
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.material.databinding.ActivityMarketingMaterialBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…rketingMaterialActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
