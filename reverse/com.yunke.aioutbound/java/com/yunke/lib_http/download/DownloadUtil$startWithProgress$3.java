package com.yunke.lib_http.download;
public final class DownloadUtil$startWithProgress$3 implements com.yunke.lib_http.download.DownloadUtil$DownloadTask {
    final synthetic okhttp3.Call $call;

    public DownloadUtil$startWithProgress$3(okhttp3.Call p1)
    {
        this.$call = p1;
        return;
    }

    public void cancel()
    {
        if (!this.$call.isCanceled()) {
            this.$call.cancel();
        }
        return;
    }

    public boolean isCanceled()
    {
        return this.$call.isCanceled();
    }
}
