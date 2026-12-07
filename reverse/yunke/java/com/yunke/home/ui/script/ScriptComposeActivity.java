package com.yunke.home.ui.script;
public final class ScriptComposeActivity extends com.android.lib.base.activity.BaseActivity implements com.yunke.home.ui.script.b {
    public static final com.yunke.home.ui.script.ScriptComposeActivity$Companion Companion;
    public com.yunke.api.home.model.LiveScriptEntity a;
    public final androidx.activity.result.ActivityResultLauncher b;

    static ScriptComposeActivity()
    {
        com.yunke.home.ui.script.ScriptComposeActivity.Companion = new com.yunke.home.ui.script.ScriptComposeActivity$Companion(0);
        return;
    }

    public ScriptComposeActivity()
    {
        androidx.activity.result.ActivityResultLauncher v0_2 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.script.e(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "registerForActivityResult(...)");
        this.b = v0_2;
        return;
    }

    public static synthetic void n(com.yunke.home.ui.script.ScriptComposeActivity p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.script.ScriptComposeActivity.o(p0, p1);
        return;
    }

    public static final void o(com.yunke.home.ui.script.ScriptComposeActivity p7, androidx.activity.result.ActivityResult p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "this$0");
        if (p8.getResultCode() == -1) {
            androidx.fragment.app.FragmentTransaction v8_4 = p8.getData();
            if ((v8_4 != null) && (v8_4.getLongExtra("room_script_id", -1) >= 0)) {
                androidx.fragment.app.FragmentTransaction v8_3 = p7.getSupportFragmentManager().beginTransaction();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "beginTransaction(...)");
                com.yunke.home.ui.script.RoomScriptListFragment$Companion v7_1 = p7.getSupportFragmentManager();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "getSupportFragmentManager(...)");
                com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v7_1, v8_3), com.yunke.home.ui.script.RoomScriptListFragment.Companion.newInstance(0), 0, 0, 6, 0);
                v8_3.commit();
            }
        }
        return;
    }

    public void a()
    {
        this.b.launch(new android.content.Intent(this, com.yunke.home.ui.script.create.CreateRoomScriptActivity));
        return;
    }

    public void b(com.yunke.api.home.model.LiveScriptEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "entity");
        this.a = p2;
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
        com.yunke.home.ui.script.RoomScriptListFragment$Companion v7_1 = this.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v7_1, v8_1), com.yunke.home.ui.script.RoomScriptListFragment.Companion.newInstance(0), 0, 0, 6, 0);
        v8_1.commit();
        return;
    }
}
