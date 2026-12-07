package com.yunke.home.ui.remotescript.cloud;
final class LiveScriptCloudPickFragment$onViewPrepared$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment this$0;

    public LiveScriptCloudPickFragment$onViewPrepared$1(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment p1)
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

    public final void invoke(android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        if (!com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment.N(this.this$0)) {
            com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment.O(this.this$0, 1);
            com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment.P(this.this$0);
            this.this$0.showLoadingDialog("保存中...", 0);
            com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment.M(this.this$0).k(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment.K(this.this$0));
            return;
        } else {
            return;
        }
    }
}
