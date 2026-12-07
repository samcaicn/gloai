package com.yunke.versioncontrol;
 class MainActivity$AllAppStringCallback$1$1 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.MainActivity$AllAppStringCallback$1 this$2;

    public MainActivity$AllAppStringCallback$1$1(com.yunke.versioncontrol.MainActivity$AllAppStringCallback$1 p1)
    {
        this.this$2 = p1;
        return;
    }

    public void run()
    {
        com.yunke.versioncontrol.MainActivity.access$1600(this.this$2.this$1.this$0, 0);
        if (com.yunke.versioncontrol.MainActivity.access$1700(this.this$2.this$1.this$0) != null) {
            com.yunke.versioncontrol.MainActivity.access$1700(this.this$2.this$1.this$0).notifyDataSetChanged();
            com.yunke.versioncontrol.utils.UIUtils.setListViewHeightBasedOnChildren(com.yunke.versioncontrol.MainActivity.access$1800(this.this$2.this$1.this$0), this.this$2.this$1.this$0);
        }
        com.yunke.versioncontrol.MainActivity.access$1900(this.this$2.this$1.this$0);
        return;
    }
}
