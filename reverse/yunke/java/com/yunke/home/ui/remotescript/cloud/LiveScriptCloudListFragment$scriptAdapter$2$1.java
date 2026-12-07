package com.yunke.home.ui.remotescript.cloud;
final class LiveScriptCloudListFragment$scriptAdapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment this$0;

    public LiveScriptCloudListFragment$scriptAdapter$2$1(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.home.model.response.ScriptLibrary) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.response.ScriptLibrary p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "script");
        com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment$Companion v9_4 = this.this$0.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_4, "requireActivity(...)");
        androidx.fragment.app.FragmentTransaction v0_1 = v9_4.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "beginTransaction(...)");
        com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment$Companion v9_1 = v9_4.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v9_1, v0_1), 0, com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment.Companion.newInstance(p10.getId()), 0, 0, 13, 0);
        v0_1.commit();
        return;
    }
}
