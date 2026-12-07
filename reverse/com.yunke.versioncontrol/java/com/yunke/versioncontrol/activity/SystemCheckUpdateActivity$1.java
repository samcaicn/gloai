package com.yunke.versioncontrol.activity;
 class SystemCheckUpdateActivity$1 extends H1.e {
    final synthetic com.yunke.versioncontrol.activity.SystemCheckUpdateActivity this$0;
    final synthetic long val$start;

    public SystemCheckUpdateActivity$1(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p1, long p2)
    {
        this.this$0 = p1;
        this.val$start = p2;
        return;
    }

    public static synthetic void a(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$1 p0, long p1)
    {
        p0.lambda$onResponse$1(p1);
        return;
    }

    public static synthetic void b(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$1 p0)
    {
        p0.lambda$onError$0();
        return;
    }

    private synthetic void lambda$onError$0()
    {
        if (com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$000(this.this$0) != null) {
            com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$000(this.this$0).setText(this.this$0.getString(2131755199));
            com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$000(this.this$0).setTextColor(-50384);
        }
        return;
    }

    private synthetic void lambda$onResponse$1(long p5)
    {
        if (com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$000(this.this$0) != null) {
            com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$000(this.this$0).setText(this.this$0.getString(2131755200, new Object[] {Long.valueOf(p5)})));
            if (p5 >= 150) {
                if (p5 > 350) {
                    com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$000(this.this$0).setTextColor(-50384);
                } else {
                    com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$000(this.this$0).setTextColor(-16121);
                    return;
                }
            } else {
                com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$000(this.this$0).setTextColor(-16725933);
                return;
            }
        }
        return;
    }

    public void onError(okhttp3.Call p1, Exception p2, int p3)
    {
        this.this$0.runOnUiThread(new com.yunke.versioncontrol.activity.b(this, 3));
        return;
    }

    public bridge synthetic void onResponse(Object p1, int p2)
    {
        this.onResponse(((String) p1), p2);
        return;
    }

    public void onResponse(String p3, int p4)
    {
        this.this$0.runOnUiThread(new com.yunke.versioncontrol.activity.n(this, (System.currentTimeMillis() - this.val$start)));
        return;
    }
}
