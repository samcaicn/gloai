package com.yunke.home.ui.remotescript.cloud;
final class LiveScriptCloudPickFragment$scriptAdapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment this$0;

    public LiveScriptCloudPickFragment$scriptAdapter$2$1(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment p1)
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
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment.M(this.this$0).w(p2);
        return;
    }
}
