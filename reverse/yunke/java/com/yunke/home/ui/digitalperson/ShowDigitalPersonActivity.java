package com.yunke.home.ui.digitalperson;
public final class ShowDigitalPersonActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.digitalperson.ShowDigitalPersonActivity$Companion Companion;

    static ShowDigitalPersonActivity()
    {
        com.yunke.home.ui.digitalperson.ShowDigitalPersonActivity.Companion = new com.yunke.home.ui.digitalperson.ShowDigitalPersonActivity$Companion(0);
        return;
    }

    public ShowDigitalPersonActivity()
    {
        return;
    }

    public Integer layout()
    {
        return Integer.valueOf(com.yunke.base.R$layout.app_base_activity);
    }

    public bridge synthetic Object layout()
    {
        return this.layout();
    }

    public void setupViews(android.os.Bundle p8)
    {
        com.gyf.immersionbar.i.m0(this).f0(1, 1045220557).E();
        androidx.fragment.app.FragmentTransaction v8_2 = Integer.valueOf(this.getIntent().getIntExtra("script_id", 0));
        if (v8_2.intValue() == 0) {
            v8_2 = 0;
        }
        com.yunke.home.ui.digitalperson.DigitalPersonFragment v2 = com.yunke.home.ui.digitalperson.DigitalPersonFragment.Companion.newInstance(v8_2);
        androidx.fragment.app.FragmentTransaction v8_4 = this.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "beginTransaction(...)");
        androidx.fragment.app.FragmentManager v7_1 = this.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v7_1, v8_4), v2, 0, 0, 6, 0);
        v8_4.commit();
        return;
    }
}
