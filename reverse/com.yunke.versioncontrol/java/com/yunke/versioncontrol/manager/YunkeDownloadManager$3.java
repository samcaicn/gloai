package com.yunke.versioncontrol.manager;
 class YunkeDownloadManager$3 extends H1.d {
    final synthetic com.yunke.versioncontrol.manager.YunkeDownloadManager this$0;
    final synthetic com.yunke.versioncontrol.model.DownloadInfo val$info;
    final synthetic long[] val$startTime;

    public YunkeDownloadManager$3(com.yunke.versioncontrol.manager.YunkeDownloadManager p1, String p2, String p3, long[] p4, com.yunke.versioncontrol.model.DownloadInfo p5)
    {
        this.this$0 = p1;
        this.val$startTime = p4;
        this.val$info = p5;
        super(p2, p3);
        return;
    }

    public void inProgress(float p7, long p8, int p10)
    {
        long v0 = System.currentTimeMillis();
        p10 = this.val$startTime;
        long v3_1 = (v0 - p10[0]);
        com.yunke.versioncontrol.model.DownloadInfo v5 = this.val$info;
        v5.size = p8;
        v5.progress = p7;
        v5.currentPostion = ((long) (((float) p8) * p7));
        com.yunke.versioncontrol.manager.YunkeDownloadManager v7_2 = v5.currentState;
        if (v7_2 != 5) {
            if ((v3_1 >= 1000) && ((v7_2 == null) || ((v7_2 == 1) || (v7_2 == 2)))) {
                p10[0] = v0;
                this.this$0.notifyDownloadProgressChanged(v5);
            }
            return;
        } else {
            this.this$0.notifyDownloadStateChanged(v5);
            return;
        }
    }

    public void onError(okhttp3.Call p3, Exception p4, int p5)
    {
        com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.manager.YunkeDownloadManager$3$1(this, p4, p5, p3));
        return;
    }

    public void onResponse(java.io.File p1, int p2)
    {
        com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.manager.YunkeDownloadManager$3$2(this));
        return;
    }

    public bridge synthetic void onResponse(Object p1, int p2)
    {
        this.onResponse(((java.io.File) p1), p2);
        return;
    }
}
