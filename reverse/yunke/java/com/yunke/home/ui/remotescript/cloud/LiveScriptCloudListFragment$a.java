package com.yunke.home.ui.remotescript.cloud;
public final class LiveScriptCloudListFragment$a implements c1.b {
    public final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment a;

    public LiveScriptCloudListFragment$a(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p3)
    {
        com.android.lib.base.fragment.tools.b.c(this.a, 0, 1, 0);
        return;
    }

    public void onRightClick(com.hjq.bar.TitleBar p9)
    {
        com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment$Companion v8_4 = this.a.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "requireActivity(...)");
        androidx.fragment.app.FragmentTransaction v9_2 = v8_4.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "beginTransaction(...)");
        com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment$Companion v8_2 = v8_4.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v8_2, v9_2), 0, com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment.Companion.newInstance(), 0, 0, 13, 0);
        v9_2.commit();
        return;
    }

    public void onTitleClick(com.hjq.bar.TitleBar p1)
    {
        return;
    }
}
