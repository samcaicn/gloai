package com.yunke.home.ui.script.create;
public final class CreateRoomScriptActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.script.create.CreateRoomScriptActivity$Companion Companion;

    static CreateRoomScriptActivity()
    {
        com.yunke.home.ui.script.create.CreateRoomScriptActivity.Companion = new com.yunke.home.ui.script.create.CreateRoomScriptActivity$Companion(0);
        return;
    }

    public CreateRoomScriptActivity()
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
        androidx.fragment.app.FragmentTransaction v8_1 = Long.valueOf(this.getIntent().getLongExtra("script_id", -1));
        if (v8_1.longValue() <= 0) {
            v8_1 = 0;
        }
        com.yunke.home.ui.script.create.CreateRoomScriptFragment v2_1 = com.yunke.home.ui.script.create.CreateRoomScriptFragment.Companion.newInstance(v8_1);
        androidx.fragment.app.FragmentTransaction v8_3 = this.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "beginTransaction(...)");
        androidx.fragment.app.FragmentManager v7_1 = this.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v7_1, v8_3), v2_1, 0, 0, 6, 0);
        v8_3.commit();
        return;
    }
}
