package com.yunke.versioncontrol;
 class MainActivity$2$1 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.MainActivity$2 this$1;
    final synthetic boolean val$allNew;

    public MainActivity$2$1(com.yunke.versioncontrol.MainActivity$2 p1, boolean p2)
    {
        this.this$1 = p1;
        this.val$allNew = p2;
        return;
    }

    public void run()
    {
        com.yunke.versioncontrol.MainActivity.access$400(this.this$1.this$0).setVisibility(0);
        if (!this.val$allNew) {
            com.yunke.versioncontrol.MainActivity.access$500(this.this$1.this$0).setText(this.this$1.this$0.getString(2131755330));
            com.yunke.versioncontrol.MainActivity.access$400(this.this$1.this$0).setOnClickListener(new com.yunke.versioncontrol.MainActivity$2$1$2(this));
            return;
        } else {
            com.yunke.versioncontrol.MainActivity.access$500(this.this$1.this$0).setText(this.this$1.this$0.getString(2131755036));
            com.yunke.versioncontrol.MainActivity.access$400(this.this$1.this$0).setOnClickListener(new com.yunke.versioncontrol.MainActivity$2$1$1(this));
            return;
        }
    }
}
