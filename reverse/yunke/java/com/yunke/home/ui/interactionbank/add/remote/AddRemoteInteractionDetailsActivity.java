package com.yunke.home.ui.interactionbank.add.remote;
public final class AddRemoteInteractionDetailsActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionDetailsActivity$Companion Companion;

    static AddRemoteInteractionDetailsActivity()
    {
        com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionDetailsActivity.Companion = new com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionDetailsActivity$Companion(0);
        return;
    }

    public AddRemoteInteractionDetailsActivity()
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
        androidx.fragment.app.FragmentTransaction v8_1 = this.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "beginTransaction(...)");
        androidx.fragment.app.FragmentManager v0_1 = this.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v1_0 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v0_1, v8_1);
        com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment v2_1 = new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment();
        v2_1.setArguments(this.getIntent().getExtras());
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(v1_0, v2_1, 0, 0, 6, 0);
        v8_1.commit();
        return;
    }
}
