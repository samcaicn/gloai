package com.yunke.live.model.info;
public final class InstallRemoteApkParam {
    private final String apkUrl;

    public InstallRemoteApkParam(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "apkUrl");
        this.apkUrl = p2;
        return;
    }

    public final String getApkUrl()
    {
        return this.apkUrl;
    }
}
