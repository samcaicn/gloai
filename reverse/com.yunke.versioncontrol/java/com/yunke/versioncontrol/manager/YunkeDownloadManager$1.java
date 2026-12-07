package com.yunke.versioncontrol.manager;
 class YunkeDownloadManager$1 implements java.util.concurrent.ThreadFactory {

    public YunkeDownloadManager$1()
    {
        return;
    }

    public Thread newThread(Runnable p3)
    {
        Thread v0_1 = new Thread(p3, "YunkeDownloadRetry");
        v0_1.setDaemon(1);
        return v0_1;
    }
}
