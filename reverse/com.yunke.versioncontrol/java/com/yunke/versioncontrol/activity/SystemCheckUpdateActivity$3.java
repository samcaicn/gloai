package com.yunke.versioncontrol.activity;
 class SystemCheckUpdateActivity$3 extends H1.d {
    final synthetic com.yunke.versioncontrol.activity.SystemCheckUpdateActivity this$0;

    public SystemCheckUpdateActivity$3(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p1, String p2, String p3)
    {
        this.this$0 = p1;
        super(p2, p3);
        return;
    }

    public static synthetic void a(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$3 p0, java.io.File p1)
    {
        p0.lambda$onResponse$2(p1);
        return;
    }

    public static synthetic void b(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$3 p0)
    {
        p0.lambda$onError$1();
        return;
    }

    public static synthetic void c(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$3 p0, int p1, String p2)
    {
        p0.lambda$inProgress$0(p1, p2);
        return;
    }

    private synthetic void lambda$inProgress$0(int p2, String p3)
    {
        com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$1600(this.this$0).setProgress(p2);
        com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$1700(this.this$0).setText(p3);
        return;
    }

    private synthetic void lambda$onError$1()
    {
        if (com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$1400(this.this$0) != null) {
            com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$1400(this.this$0).dismiss();
        }
        android.widget.Toast.makeText(this.this$0.getApplicationContext(), this.this$0.getString(2131755088), 1).show();
        return;
    }

    private synthetic void lambda$onResponse$2(java.io.File p2)
    {
        if (com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$1400(this.this$0) != null) {
            com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$1400(this.this$0).dismiss();
        }
        com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$1500(this.this$0, p2);
        return;
    }

    public void inProgress(float p5, long p6, int p8)
    {
        int v8_2 = ((int) (1120403456 * p5));
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$1300(this.this$0, ((long) (((float) p6) * p5))));
        v0_1.append(" / ");
        v0_1.append(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$1300(this.this$0, p6));
        v0_1.append(" (");
        this.this$0.runOnUiThread(new com.yunke.versioncontrol.activity.o(this, v8_2, org.bouncycastle.asn1.cmc.a.g(v0_1, v8_2, "%)")));
        return;
    }

    public void onError(okhttp3.Call p1, Exception p2, int p3)
    {
        this.this$0.runOnUiThread(new com.yunke.versioncontrol.activity.b(this, 5));
        return;
    }

    public void onResponse(java.io.File p3, int p4)
    {
        this.this$0.runOnUiThread(new com.yunke.versioncontrol.activity.h(this, p3, 1));
        return;
    }

    public bridge synthetic void onResponse(Object p1, int p2)
    {
        this.onResponse(((java.io.File) p1), p2);
        return;
    }
}
