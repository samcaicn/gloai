package com.yunke.home.ui.remotescript.cloud;
final class LiveScriptCloudListFragment$pickTxtLauncher$1$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic Integer $categoryId;
    final synthetic String $text;
    final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment this$0;

    public LiveScriptCloudListFragment$pickTxtLauncher$1$1(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p1, Integer p2, String p3)
    {
        this.this$0 = p1;
        this.$categoryId = p2;
        this.$text = p3;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.l.a;
    }

    public final void invoke(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "title");
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel.u(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment.T(this.this$0), this.$categoryId.intValue(), p9, this.$text, 0, 8, 0);
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment.U(this.this$0, 0);
        return;
    }
}
