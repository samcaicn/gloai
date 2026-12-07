package com.yunke.versioncontrol.activity;
 class ShareLogActivity$1 implements android.widget.AdapterView$OnItemClickListener {
    final synthetic com.yunke.versioncontrol.activity.ShareLogActivity this$0;

    public ShareLogActivity$1(com.yunke.versioncontrol.activity.ShareLogActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onItemClick(android.widget.AdapterView p1, android.view.View p2, int p3, long p4)
    {
        if ((p3 >= null) && (p3 < com.yunke.versioncontrol.activity.ShareLogActivity.access$000(this.this$0).size())) {
            com.yunke.versioncontrol.activity.ShareLogActivity v1_2 = ((com.yunke.versioncontrol.fileexplorer.FileInfo) com.yunke.versioncontrol.activity.ShareLogActivity.access$000(this.this$0).get(p3));
            String v2_1 = new java.io.File(v1_2.filePath);
            if (v2_1.exists()) {
                com.yunke.versioncontrol.activity.ShareLogActivity.access$200(this.this$0, v2_1);
            } else {
                String v2_3 = new StringBuilder("selected log file not exists: ");
                v2_3.append(v1_2.filePath);
                com.elvishew.xlog.XLog$Log.w("ShareLogActivity", v2_3.toString());
                com.yunke.versioncontrol.activity.ShareLogActivity.access$100(this.this$0);
                return;
            }
        }
        return;
    }
}
