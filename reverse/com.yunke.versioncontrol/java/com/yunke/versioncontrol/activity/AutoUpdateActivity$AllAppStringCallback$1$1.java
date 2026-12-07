package com.yunke.versioncontrol.activity;
 class AutoUpdateActivity$AllAppStringCallback$1$1 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.activity.AutoUpdateActivity$AllAppStringCallback$1 this$2;

    public AutoUpdateActivity$AllAppStringCallback$1$1(com.yunke.versioncontrol.activity.AutoUpdateActivity$AllAppStringCallback$1 p1)
    {
        this.this$2 = p1;
        return;
    }

    public void run()
    {
        if (com.yunke.versioncontrol.activity.AutoUpdateActivity.access$500(this.this$2.this$1.this$0) != null) {
            com.yunke.versioncontrol.activity.AutoUpdateActivity.access$500(this.this$2.this$1.this$0).notifyDataSetChanged();
        }
        if (com.yunke.versioncontrol.activity.AutoUpdateActivity.access$400(this.this$2.this$1.this$0).size() <= 0) {
            com.yunke.versioncontrol.activity.AutoUpdateActivity.access$600(this.this$2.this$1.this$0).setText(this.this$2.this$1.this$0.getString(2131755036));
            com.yunke.versioncontrol.activity.AutoUpdateActivity.access$700(this.this$2.this$1.this$0).setVisibility(8);
            com.yunke.versioncontrol.activity.AutoUpdateActivity.access$800(this.this$2.this$1.this$0).setVisibility(8);
        } else {
            int v1_14 = this.this$2.this$1.this$0;
            com.yunke.versioncontrol.activity.AutoUpdateActivity.access$600(this.this$2.this$1.this$0).setText(v1_14.getString(2131755085, new Object[] {Integer.valueOf(com.yunke.versioncontrol.activity.AutoUpdateActivity.access$400(v1_14).size())})));
            com.yunke.versioncontrol.activity.AutoUpdateActivity.access$700(this.this$2.this$1.this$0).setVisibility(0);
            com.yunke.versioncontrol.activity.AutoUpdateActivity.access$800(this.this$2.this$1.this$0).setVisibility(0);
            com.bumptech.glide.Glide.with(this.this$2.this$1.this$0).asGif().load("file:///android_asset/updating.gif").into(com.yunke.versioncontrol.activity.AutoUpdateActivity.access$900(this.this$2.this$1.this$0));
            com.yunke.versioncontrol.activity.AutoUpdateActivity.access$000(this.this$2.this$1.this$0).removeCallbacks(com.yunke.versioncontrol.activity.AutoUpdateActivity.access$1000(this.this$2.this$1.this$0));
            com.yunke.versioncontrol.activity.AutoUpdateActivity.access$000(this.this$2.this$1.this$0).postDelayed(com.yunke.versioncontrol.activity.AutoUpdateActivity.access$1000(this.this$2.this$1.this$0), 1000);
        }
        com.yunke.versioncontrol.activity.AutoUpdateActivity.access$1100(this.this$2.this$1.this$0);
        com.yunke.versioncontrol.activity.AutoUpdateActivity.access$1200(this.this$2.this$1.this$0);
        return;
    }
}
