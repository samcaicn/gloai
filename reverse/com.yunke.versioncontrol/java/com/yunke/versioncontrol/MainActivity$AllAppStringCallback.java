package com.yunke.versioncontrol;
 class MainActivity$AllAppStringCallback extends H1.e {
    final synthetic com.yunke.versioncontrol.MainActivity this$0;

    private MainActivity$AllAppStringCallback(com.yunke.versioncontrol.MainActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public synthetic MainActivity$AllAppStringCallback(com.yunke.versioncontrol.MainActivity p1, com.yunke.versioncontrol.MainActivity$1 p2)
    {
        this(p1);
        return;
    }

    public static synthetic void a(com.yunke.versioncontrol.MainActivity$AllAppStringCallback p0)
    {
        p0.lambda$onError$0();
        return;
    }

    private synthetic void lambda$onError$0()
    {
        com.yunke.versioncontrol.MainActivity.access$1600(this.this$0, 0);
        com.yunke.versioncontrol.MainActivity.access$1900(this.this$0);
        return;
    }

    public void inProgress(float p1, long p2, int p4)
    {
        return;
    }

    public void onAfter(int p1)
    {
        return;
    }

    public void onBefore(okhttp3.Request p1, int p2)
    {
        return;
    }

    public void onError(okhttp3.Call p1, Exception p2, int p3)
    {
        com.yunke.versioncontrol.MainActivity v1_6 = new StringBuilder("AllAppStringCallback onError：");
        v1_6.append(p2.toString());
        com.elvishew.xlog.XLog$Log.d("MainActivity_VER", v1_6.toString());
        if ((!this.this$0.isDestroyed()) && (!this.this$0.isFinishing())) {
            com.yunke.versioncontrol.MainActivity.access$1302(this.this$0, 3);
            com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.c(this, 1));
            com.yunke.versioncontrol.MainActivity.access$1402(this.this$0, 0);
        }
        return;
    }

    public bridge synthetic void onResponse(Object p1, int p2)
    {
        this.onResponse(((String) p1), p2);
        return;
    }

    public declared_synchronized void onResponse(String p3, int p4)
    {
        com.yunke.versioncontrol.MainActivity.access$1402(this.this$0, 0);
        if (!this.this$0.isDestroyed()) {
            if (!this.this$0.isFinishing()) {
                com.yunke.versioncontrol.manager.YunkeThreadManager.getSingleDataThreadPool().execute(new com.yunke.versioncontrol.MainActivity$AllAppStringCallback$1(this, p3, p4));
                return;
            } else {
            }
        }
        return;
    }
}
