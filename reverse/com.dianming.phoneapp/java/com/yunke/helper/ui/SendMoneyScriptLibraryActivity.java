package com.yunke.helper.ui;
public final class SendMoneyScriptLibraryActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.ActivityScriptLibraryHomeBinding a;
    private net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator b;
    private final kotlin.Lazy c;

    static SendMoneyScriptLibraryActivity()
    {
        return;
    }

    public SendMoneyScriptLibraryActivity()
    {
        this.c = kotlin.LazyKt.lazy(com.yunke.helper.ui.SendMoneyScriptLibraryActivity$titleTab$2.a);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityScriptLibraryHomeBinding J(com.yunke.helper.ui.SendMoneyScriptLibraryActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.common.net.entity.ScriptGroupEntity[] K(com.yunke.helper.ui.SendMoneyScriptLibraryActivity p0)
    {
        return p0.L();
    }

    private final com.yunke.common.net.entity.ScriptGroupEntity[] L()
    {
        return ((com.yunke.common.net.entity.ScriptGroupEntity[]) this.c.getValue());
    }

    private final void M()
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
        v0_3.setAdapter(new com.yunke.helper.ui.SendMoneyScriptLibraryActivity$initIndicator$1(this));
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

    private final void N()
    {
        androidx.viewpager2.widget.ViewPager2 v0_0 = this.a;
        com.yunke.helper.ui.SendMoneyScriptLibraryActivity$initViewPager$2 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.vp.setAdapter(new com.yunke.helper.ui.SendMoneyScriptLibraryActivity$initViewPager$1(this));
        androidx.viewpager2.widget.ViewPager2 v0_1 = this.a;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.vp.registerOnPageChangeCallback(new com.yunke.helper.ui.SendMoneyScriptLibraryActivity$initViewPager$2(this));
        return;
    }

    public final void O(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "entity");
        android.content.Intent v1_1 = new android.content.Intent(this, com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity);
        if (!android.text.TextUtils.isEmpty(p5)) {
            v1_1.putExtra("entity", p5);
        }
        v1_1.putExtra("money", 1);
        String v5_1 = this.a;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        String v5_6 = this.L()[v5_1.vp.getCurrentItem()].getId();
        v1_1.putExtra("moneyGroupId", v5_6);
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("当前选中的ID: ");
        v2_1.append(v5_6);
        com.yunke.util.LogUtils.a.c(v2_1.toString());
        this.startActivity(v1_1);
        return;
    }

    protected void initView()
    {
        com.lihang.ShadowLayout v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityScriptLibraryHomeBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.D(new com.yunke.helper.ui.SendMoneyScriptLibraryActivity$initView$1(this));
        com.lihang.ShadowLayout v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titleBar.Y("发红包素材");
        com.lihang.ShadowLayout v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.clMore.setVisibility(8);
        com.lihang.ShadowLayout v0_5 = this.a;
        if (v0_5 != null) {
            v1 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.slSearch.setVisibility(8);
        this.M();
        this.N();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_5 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "window.decorView");
        v0_5.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        int v0_2 = com.yunke.helper.ui.databinding.ActivityScriptLibraryHomeBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…eyScriptLibraryActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
