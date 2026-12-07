package com.yunke.home.model;
public final synthetic class a implements com.sdk.android.download.callback.OSSProgressCallback {
    public final synthetic com.yunke.home.model.AppDownloadCallback a;
    public final synthetic String b;
    public final synthetic String c;

    public synthetic a(com.yunke.home.model.AppDownloadCallback p1, String p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onProgress(Object p9, long p10, long p12)
    {
        com.yunke.home.model.AppDownloadManager.a(this.a, this.b, this.c, ((com.sdk.android.download.model.ResumableDownloadRequest) p9), p10, p12);
        return;
    }
}
