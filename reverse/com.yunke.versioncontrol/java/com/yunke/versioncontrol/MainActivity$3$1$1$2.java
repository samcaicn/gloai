package com.yunke.versioncontrol;
 class MainActivity$3$1$1$2 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.MainActivity$3$1$1 this$3;
    final synthetic Object val$finalErrMessage1;

    public MainActivity$3$1$1$2(com.yunke.versioncontrol.MainActivity$3$1$1 p1, Object p2)
    {
        this.this$3 = p1;
        this.val$finalErrMessage1 = p2;
        return;
    }

    public void run()
    {
        com.yunke.versioncontrol.MainActivity v0_3 = this.this$3.this$2.this$1.this$0;
        String v1_2 = new StringBuilder();
        v1_2.append(this.val$finalErrMessage1);
        v1_2.append(": ");
        v1_2.append(this.this$3.this$2.this$1.val$imei);
        com.yunke.versioncontrol.MainActivity.access$1600(v0_3, v1_2.toString());
        return;
    }
}
