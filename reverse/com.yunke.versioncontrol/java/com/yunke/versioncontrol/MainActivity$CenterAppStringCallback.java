package com.yunke.versioncontrol;
 class MainActivity$CenterAppStringCallback extends H1.e {
    final synthetic com.yunke.versioncontrol.MainActivity this$0;

    private MainActivity$CenterAppStringCallback(com.yunke.versioncontrol.MainActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public synthetic MainActivity$CenterAppStringCallback(com.yunke.versioncontrol.MainActivity p1, com.yunke.versioncontrol.MainActivity$1 p2)
    {
        this(p1);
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
        if ((!this.this$0.isDestroyed()) && (!this.this$0.isFinishing())) {
            com.elvishew.xlog.XLog$Log.d("MainActivity_VER", "CenterAppStringCallback onError");
        }
        return;
    }

    public bridge synthetic void onResponse(Object p1, int p2)
    {
        this.onResponse(((String) p1), p2);
        return;
    }

    public void onResponse(String p3, int p4)
    {
        if ((!this.this$0.isDestroyed()) && (!this.this$0.isFinishing())) {
            com.yunke.versioncontrol.manager.YunkeThreadManager.getSingleDataThreadPool().execute(new com.yunke.versioncontrol.MainActivity$CenterAppStringCallback$1(this, p3, p4));
        }
        return;
    }
}
