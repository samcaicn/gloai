package com.yunke.home.ui.remotescript.cloud;
final class LiveScriptCloudListFragment$categoryAdapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment this$0;

    public LiveScriptCloudListFragment$categoryAdapter$2$1(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.home.model.response.ScriptCategory) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.response.ScriptCategory p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "category");
        this.this$0.e(kotlin.collections.o.j());
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment.T(this.this$0).v(p3.getId());
        return;
    }
}
