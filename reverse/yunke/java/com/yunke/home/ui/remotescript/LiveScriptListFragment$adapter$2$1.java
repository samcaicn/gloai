package com.yunke.home.ui.remotescript;
final class LiveScriptListFragment$adapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.LiveScriptListFragment this$0;

    public LiveScriptListFragment$adapter$2$1(com.yunke.home.ui.remotescript.LiveScriptListFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.home.model.response.LiveScriptResponse) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.response.LiveScriptResponse p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "script");
        com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment$Companion v0_4 = this.this$0.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "requireActivity(...)");
        String v10_2 = this.this$0;
        androidx.fragment.app.FragmentTransaction v1_0 = v0_4.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "beginTransaction(...)");
        com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment$Companion v0_1 = v0_4.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v0_1, v1_0), 0, com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment.Companion.newInstance(com.yunke.home.ui.remotescript.LiveScriptListFragment.J(v10_2), p11.getId()), 0, 0, 13, 0);
        v1_0.commit();
        return;
    }
}
