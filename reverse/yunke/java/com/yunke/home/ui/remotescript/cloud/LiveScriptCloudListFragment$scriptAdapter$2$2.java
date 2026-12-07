package com.yunke.home.ui.remotescript.cloud;
final class LiveScriptCloudListFragment$scriptAdapter$2$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment this$0;

    public LiveScriptCloudListFragment$scriptAdapter$2$2(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p1)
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

    public final void invoke(com.yunke.home.model.response.ScriptLibrary p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "script");
        com.yunke.home.ui.remotescript.cloud.ScriptLibraryOptionBottomSheetFragment.Companion.newInstance(p2).show(this.this$0.getChildFragmentManager(), com.yunke.home.ui.remotescript.cloud.ScriptLibraryOptionBottomSheetFragment.getSimpleName());
        return;
    }
}
