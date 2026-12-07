package com.yunke.helper.ui.mine;
public final class MoneyLogActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int d = 8;
    private boolean a;
    private androidx.fragment.app.FragmentPagerAdapter b;
    private com.yunke.helper.ui.databinding.ActivityMoneyLogBinding c;

    static MoneyLogActivity()
    {
        return;
    }

    public MoneyLogActivity()
    {
        this.a = 1;
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityMoneyLogBinding J(com.yunke.helper.ui.mine.MoneyLogActivity p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.fragment.app.FragmentPagerAdapter K(com.yunke.helper.ui.mine.MoneyLogActivity p0)
    {
        return p0.b;
    }

    private final void L()
    {
        net.lucode.hackware.magicindicator.MagicIndicator v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this);
        v0_1.setAdjustMode(1);
        v0_1.setAdapter(new com.yunke.helper.ui.mine.MoneyLogActivity$initIndicator$1(this));
        int v2_0 = this.c;
        String v4 = 0;
        if (v2_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        v2_0.magicIndicator.setNavigator(v0_1);
        net.lucode.hackware.magicindicator.MagicIndicator v0_2 = this.c;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        net.lucode.hackware.magicindicator.MagicIndicator v0_3 = v0_2.magicIndicator;
        int v2_2 = this.b;
        if (v2_2 != 0) {
            v4 = v2_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        int v1_1;
        if (v4.getCount() != 1) {
            v1_1 = 0;
        } else {
            v1_1 = 8;
        }
        v0_3.setVisibility(v1_1);
        return;
    }

    private final void M()
    {
        androidx.viewpager.widget.ViewPager v1_0 = this.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "supportFragmentManager");
        this.b = new com.yunke.helper.ui.mine.MoneyLogActivity$MoneyAdapter(v1_0);
        net.lucode.hackware.magicindicator.MagicIndicator v0_1 = this.c;
        com.yunke.helper.ui.databinding.ActivityMoneyLogBinding v2_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        net.lucode.hackware.magicindicator.MagicIndicator v0_2 = v0_1.vpMoneyLog;
        com.yunke.helper.ui.databinding.ActivityMoneyLogBinding v3_0 = this.b;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_0 = 0;
        }
        v0_2.setAdapter(v3_0);
        net.lucode.hackware.magicindicator.MagicIndicator v0_3 = this.c;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        net.lucode.hackware.magicindicator.MagicIndicator v0_4 = v0_3.magicIndicator;
        com.yunke.helper.ui.databinding.ActivityMoneyLogBinding v3_2 = this.c;
        if (v3_2 != null) {
            v2_0 = v3_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        net.lucode.hackware.magicindicator.e.a(v0_4, v2_0.vpMoneyLog);
        return;
    }

    private final void N()
    {
        boolean v0_2 = com.yunke.common.utils.b0.h("key_make_money_setting", 0);
        int v2 = 1;
        if (!com.yunke.login.l0.A().x()) {
            this.a = 1;
            return;
        } else {
            if ((android.text.TextUtils.isEmpty(v0_2)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v0_2, "1"))) {
                v2 = 0;
            }
            this.a = v2;
            return;
        }
    }

    protected void initView()
    {
        com.yunke.view.TitlebarUI v0_0 = this.c;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titlebar.a(this, "钱包");
        this.N();
        this.M();
        this.L();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityMoneyLogBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…m(this@MoneyLogActivity))");
        this.c = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
