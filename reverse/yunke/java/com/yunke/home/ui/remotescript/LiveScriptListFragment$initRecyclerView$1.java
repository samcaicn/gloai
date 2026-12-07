package com.yunke.home.ui.remotescript;
final class LiveScriptListFragment$initRecyclerView$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.LiveScriptListFragment this$0;

    public LiveScriptListFragment$initRecyclerView$1(com.yunke.home.ui.remotescript.LiveScriptListFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "it");
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment$Companion v10_4 = this.this$0.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_4, "requireActivity(...)");
        String v9_2 = this.this$0;
        androidx.fragment.app.FragmentTransaction v0_1 = v10_4.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "beginTransaction(...)");
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment$Companion v10_1 = v10_4.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v10_1, v0_1), 0, com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment.Companion.newInstance(com.yunke.home.ui.remotescript.LiveScriptListFragment.J(v9_2)), 0, 0, 13, 0);
        v0_1.commit();
        return;
    }
}
