package com.yunke.home.model;
public final synthetic class b implements com.sdk.android.download.callback.OSSProgressCallback {
    public final synthetic ref.WeakReference a;
    public final synthetic String b;
    public final synthetic com.yunke.api.live.model.LivePlatform c;
    public final synthetic String d;
    public final synthetic String e;

    public synthetic b(ref.WeakReference p1, String p2, com.yunke.api.live.model.LivePlatform p3, String p4, String p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        return;
    }

    public final void onProgress(Object p11, long p12, long p14)
    {
        com.yunke.home.model.MaterialDownloadManager.a(this.a, this.b, this.c, this.d, this.e, ((com.sdk.android.download.model.ResumableDownloadRequest) p11), p12, p14);
        return;
    }
}
