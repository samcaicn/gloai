package com.yunke.home.ui.remotescript.cloud;
public final class LiveScriptCloudListFragment$c implements com.yunke.home.ui.dialog.ChooseThreeItemDialog$a {
    public final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment a;
    public final synthetic Integer b;

    public LiveScriptCloudListFragment$c(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p1, Integer p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(int p10)
    {
        if (p10 == null) {
            String v10_4 = this.a.requireActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_4, "requireActivity(...)");
            androidx.activity.result.ActivityResultLauncher v9_5 = this.b;
            android.content.Intent v0_0 = v10_4.getSupportFragmentManager().beginTransaction();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "beginTransaction(...)");
            String v10_2 = v10_4.getSupportFragmentManager();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_2, "getSupportFragmentManager(...)");
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v10_2, v0_0), 0, com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment.Companion.newInstance(v9_5), 0, 0, 13, 0);
            v0_0.commit();
            return;
        } else {
            if (p10 == 1) {
                com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment.R(this.a).launch(new android.content.Intent(this.a.requireContext(), com.yunke.home.ui.script.ManualInputScriptActivity));
                return;
            } else {
                if (p10 == 2) {
                    com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment.S(this.a).launch("text/*");
                    return;
                } else {
                    return;
                }
            }
        }
    }
}
