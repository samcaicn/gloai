package com.yunke.live.business.upgrade;
public final synthetic class b implements com.sdk.android.download.callback.OSSProgressCallback {
    public final synthetic String a;
    public final synthetic String b;

    public synthetic b(com.yunke.live.business.upgrade.a p1, String p2, String p3)
    {
        this.a = p2;
        this.b = p3;
        return;
    }

    public final void onProgress(Object p9, long p10, long p12)
    {
        com.yunke.live.business.upgrade.AppDownloadManager.a(0, this.a, this.b, ((com.sdk.android.download.model.ResumableDownloadRequest) p9), p10, p12);
        return;
    }
}
