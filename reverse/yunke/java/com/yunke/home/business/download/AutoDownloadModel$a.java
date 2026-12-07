package com.yunke.home.business.download;
public final class AutoDownloadModel$a implements com.yunke.api.live.b {

    public AutoDownloadModel$a()
    {
        return;
    }

    public void a(String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "localFilePath");
        return;
    }

    public void onFailure(Exception p3)
    {
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.t(p3, "onFailure", v0_1);
        return;
    }
}
