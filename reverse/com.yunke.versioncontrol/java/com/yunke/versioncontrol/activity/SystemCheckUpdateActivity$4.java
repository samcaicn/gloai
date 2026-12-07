package com.yunke.versioncontrol.activity;
 class SystemCheckUpdateActivity$4 extends H1.d {
    final synthetic com.yunke.versioncontrol.activity.SystemCheckUpdateActivity this$0;

    public SystemCheckUpdateActivity$4(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p1, String p2, String p3)
    {
        this.this$0 = p1;
        super(p2, p3);
        return;
    }

    public static synthetic void a(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$4 p0, java.io.File p1)
    {
        p0.lambda$onResponse$3(p1);
        return;
    }

    public static synthetic void b(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$4 p0, int p1)
    {
        p0.lambda$inProgress$0(p1);
        return;
    }

    public static synthetic void c(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$4 p0, java.io.File p1)
    {
        p0.lambda$onResponse$2(p1);
        return;
    }

    public static synthetic void d(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$4 p0)
    {
        p0.lambda$onError$1();
        return;
    }

    private synthetic void lambda$inProgress$0(int p4)
    {
        com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$2000(this.this$0).setProgress(p4);
        com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$2100(this.this$0).setText(this.this$0.getString(2131755122, new Object[] {Integer.valueOf(p4)})));
        return;
    }

    private synthetic void lambda$onError$1()
    {
        com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$1900(this.this$0);
        android.widget.Toast.makeText(this.this$0.getApplicationContext(), this.this$0.getString(2131755088), 1).show();
        return;
    }

    private synthetic void lambda$onResponse$2(java.io.File p2)
    {
        com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$1800(this.this$0, p2);
        return;
    }

    private synthetic void lambda$onResponse$3(java.io.File p4)
    {
        com.yunke.versioncontrol.activity.SystemCheckUpdateActivity v0_0 = p4.getAbsolutePath();
        com.yunke.versioncontrol.activity.p v1_3 = new StringBuilder("cp ");
        v1_3.append(v0_0);
        v1_3.append(" /data/local/tmp/ykmk-update.apk");
        com.yunke.versioncontrol.utils.RootUtils.execRootCommand(v1_3.toString());
        com.yunke.versioncontrol.utils.RootUtils.execRootCommand("chmod 644 /data/local/tmp/ykmk-update.apk");
        p4.delete();
        this.this$0.runOnUiThread(new com.yunke.versioncontrol.activity.p(this, new java.io.File("/data/local/tmp/ykmk-update.apk"), 0));
        return;
    }

    public void inProgress(float p1, long p2, int p4)
    {
        this.this$0.runOnUiThread(new com.yunke.versioncontrol.activity.q(this, ((int) (p1 * 1120403456))));
        return;
    }

    public void onError(okhttp3.Call p1, Exception p2, int p3)
    {
        this.this$0.runOnUiThread(new com.yunke.versioncontrol.activity.b(this, 6));
        return;
    }

    public void onResponse(java.io.File p3, int p4)
    {
        new Thread(new com.yunke.versioncontrol.activity.p(this, p3, 1)).start();
        return;
    }

    public bridge synthetic void onResponse(Object p1, int p2)
    {
        this.onResponse(((java.io.File) p1), p2);
        return;
    }
}
