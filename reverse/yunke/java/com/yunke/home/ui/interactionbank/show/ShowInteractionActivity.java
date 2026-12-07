package com.yunke.home.ui.interactionbank.show;
public final class ShowInteractionActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.interactionbank.show.ShowInteractionActivity$Companion Companion;

    static ShowInteractionActivity()
    {
        com.yunke.home.ui.interactionbank.show.ShowInteractionActivity.Companion = new com.yunke.home.ui.interactionbank.show.ShowInteractionActivity$Companion(0);
        return;
    }

    public ShowInteractionActivity()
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
        androidx.fragment.app.FragmentTransaction v8_1 = this.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "beginTransaction(...)");
        androidx.fragment.app.FragmentManager v0_1 = this.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v1_1 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v0_1, v8_1);
        com.yunke.home.ui.interactionbank.show.ShowInteractionCommentDetailsFragment v2_2 = new com.yunke.home.ui.interactionbank.show.ShowInteractionCommentDetailsFragment();
        v2_2.setArguments(this.getIntent().getExtras());
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(v1_1, v2_2, 0, 0, 6, 0);
        v8_1.commit();
        return;
    }
}
