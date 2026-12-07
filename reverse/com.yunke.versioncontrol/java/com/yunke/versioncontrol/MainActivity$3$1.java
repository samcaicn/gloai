package com.yunke.versioncontrol;
 class MainActivity$3$1 extends H1.e {
    final synthetic com.yunke.versioncontrol.MainActivity$3 this$1;

    public MainActivity$3$1(com.yunke.versioncontrol.MainActivity$3 p1)
    {
        this.this$1 = p1;
        return;
    }

    public static synthetic void a(com.yunke.versioncontrol.MainActivity$3$1 p0)
    {
        p0.lambda$onError$0();
        return;
    }

    private synthetic void lambda$onError$0()
    {
        com.yunke.versioncontrol.MainActivity.access$1600(this.this$1.this$0, 0);
        com.yunke.versioncontrol.MainActivity.access$1900(this.this$1.this$0);
        return;
    }

    public void onError(okhttp3.Call p1, Exception p2, int p3)
    {
        com.yunke.versioncontrol.MainActivity v1_7 = new StringBuilder("DOMAIN_REQUEST_URL_YUNKE onError: ");
        v1_7.append(p2.getMessage());
        com.elvishew.xlog.XLog$Log.e("MainActivity_VER", v1_7.toString());
        com.yunke.versioncontrol.MainActivity.access$1302(this.this$1.this$0, 3);
        com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.c(this, 0));
        com.yunke.versioncontrol.MainActivity.access$1402(this.this$1.this$0, 0);
        return;
    }

    public bridge synthetic void onResponse(Object p1, int p2)
    {
        this.onResponse(((String) p1), p2);
        return;
    }

    public void onResponse(String p2, int p3)
    {
        com.yunke.versioncontrol.manager.YunkeThreadManager.getSingleDataThreadPool().execute(new com.yunke.versioncontrol.MainActivity$3$1$1(this, p2));
        return;
    }
}
