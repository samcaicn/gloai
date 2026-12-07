package com.yunke.home.ui.remotescript.cloud;
public final synthetic class a implements androidx.activity.result.ActivityResultCallback {
    public final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment a;

    public synthetic a(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void onActivityResult(Object p1)
    {
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment.M(this.a, ((android.net.Uri) p1));
        return;
    }
}
