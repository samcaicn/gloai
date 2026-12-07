package com.yunke.versioncontrol.activity;
 class AutoUpdateActivity$3$1 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.activity.AutoUpdateActivity$3 this$1;
    final synthetic boolean val$allNew;

    public AutoUpdateActivity$3$1(com.yunke.versioncontrol.activity.AutoUpdateActivity$3 p1, boolean p2)
    {
        this.this$1 = p1;
        this.val$allNew = p2;
        return;
    }

    public void run()
    {
        if (this.val$allNew) {
            com.yunke.versioncontrol.activity.AutoUpdateActivity.access$600(this.this$1.this$0).setText(this.this$1.this$0.getString(2131755036));
            com.yunke.versioncontrol.activity.AutoUpdateActivity.access$700(this.this$1.this$0).setVisibility(8);
            com.yunke.versioncontrol.activity.AutoUpdateActivity.access$800(this.this$1.this$0).setVisibility(8);
        }
        return;
    }
}
