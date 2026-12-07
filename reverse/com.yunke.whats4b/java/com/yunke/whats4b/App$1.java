package com.yunke.whats4b;
 class App$1 extends com.geek.thread.task.GeekRunnable {
    final synthetic com.yunke.whats4b.App this$0;

    App$1(com.yunke.whats4b.App p1, com.geek.thread.ThreadPriority p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void run()
    {
        String v0_3 = com.yunke.whats4b.util.YunkeUtil.getAccountAttr(this.this$0.getApplicationContext());
        if ((v0_3 != null) && (v0_3.length >= 3)) {
            String v0_1 = v0_3[0];
            if (!android.text.TextUtils.isEmpty(v0_1)) {
                com.umeng.analytics.MobclickAgent.onProfileSignIn(v0_1);
            }
        }
        return;
    }
}
