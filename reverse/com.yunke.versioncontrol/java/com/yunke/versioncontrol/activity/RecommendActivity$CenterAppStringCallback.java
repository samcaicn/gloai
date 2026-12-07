package com.yunke.versioncontrol.activity;
 class RecommendActivity$CenterAppStringCallback extends H1.e {
    final synthetic com.yunke.versioncontrol.activity.RecommendActivity this$0;

    private RecommendActivity$CenterAppStringCallback(com.yunke.versioncontrol.activity.RecommendActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public synthetic RecommendActivity$CenterAppStringCallback(com.yunke.versioncontrol.activity.RecommendActivity p1, com.yunke.versioncontrol.activity.RecommendActivity$1 p2)
    {
        this(p1);
        return;
    }

    public static synthetic void a(com.yunke.versioncontrol.activity.RecommendActivity$CenterAppStringCallback p0)
    {
        p0.lambda$onError$0();
        return;
    }

    private synthetic void lambda$onError$0()
    {
        com.yunke.versioncontrol.activity.RecommendActivity.access$500(this.this$0);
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
            com.elvishew.xlog.XLog$Log.d("RecommendActivity", "CenterAppStringCallback onError");
            com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.activity.b(this, 1));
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
            com.yunke.versioncontrol.manager.YunkeThreadManager.getSingleDataThreadPool().execute(new com.yunke.versioncontrol.activity.RecommendActivity$CenterAppStringCallback$1(this, p3, p4));
        }
        return;
    }
}
