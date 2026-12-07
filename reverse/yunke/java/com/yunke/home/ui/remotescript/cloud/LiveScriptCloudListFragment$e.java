package com.yunke.home.ui.remotescript.cloud;
public final class LiveScriptCloudListFragment$e implements com.yunke.home.ui.dialog.ScriptTitleDialog$a {
    public final synthetic j4.l a;
    public final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment b;

    public LiveScriptCloudListFragment$e(j4.l p1, com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        this.a.invoke(p2);
        return;
    }

    public void onCancel()
    {
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment.U(this.b, 0);
        return;
    }
}
