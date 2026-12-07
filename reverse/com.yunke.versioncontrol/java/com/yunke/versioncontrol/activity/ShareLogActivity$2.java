package com.yunke.versioncontrol.activity;
 class ShareLogActivity$2 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.activity.ShareLogActivity this$0;

    public ShareLogActivity$2(com.yunke.versioncontrol.activity.ShareLogActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public static synthetic int a(com.yunke.versioncontrol.fileexplorer.FileInfo p0, com.yunke.versioncontrol.fileexplorer.FileInfo p1)
    {
        return com.yunke.versioncontrol.activity.ShareLogActivity$2.lambda$run$0(p0, p1);
    }

    public static synthetic void b(com.yunke.versioncontrol.activity.ShareLogActivity$2 p0, java.util.ArrayList p1)
    {
        p0.lambda$run$1(p1);
        return;
    }

    private static synthetic int lambda$run$0(com.yunke.versioncontrol.fileexplorer.FileInfo p2, com.yunke.versioncontrol.fileexplorer.FileInfo p3)
    {
        return Long.compare(p3.ModifiedDate, p2.ModifiedDate);
    }

    private synthetic void lambda$run$1(java.util.List p4)
    {
        if ((!this.this$0.isFinishing()) && (!this.this$0.isDestroyed())) {
            boolean v0_8;
            com.yunke.versioncontrol.activity.ShareLogActivity.access$000(this.this$0).clear();
            com.yunke.versioncontrol.activity.ShareLogActivity.access$000(this.this$0).addAll(p4);
            com.yunke.versioncontrol.activity.ShareLogActivity.access$300(this.this$0).notifyDataSetChanged();
            android.widget.ListView v4_4 = com.yunke.versioncontrol.activity.ShareLogActivity.access$400(this.this$0);
            int v1 = 8;
            if (!com.yunke.versioncontrol.activity.ShareLogActivity.access$000(this.this$0).isEmpty()) {
                v0_8 = 8;
            } else {
                v0_8 = 0;
            }
            v4_4.setVisibility(v0_8);
            android.widget.ListView v4_6 = com.yunke.versioncontrol.activity.ShareLogActivity.access$500(this.this$0);
            if (!com.yunke.versioncontrol.activity.ShareLogActivity.access$000(this.this$0).isEmpty()) {
                v1 = 0;
            }
            v4_6.setVisibility(v1);
        }
        return;
    }

    public void run()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.versioncontrol.activity.ShareLogActivity v1_6 = new java.io.File("/storage/emulated/0/.yunke_log/version_control").listFiles();
        if (v1_6 != null) {
            com.yunke.versioncontrol.activity.h v2_5 = v1_6.length;
            int v3_0 = 0;
            while (v3_0 < v2_5) {
                com.yunke.versioncontrol.activity.ShareLogActivity v4 = v1_6[v3_0];
                if ((v4 != null) && (v4.isFile())) {
                    if (v4.canRead()) {
                        com.yunke.versioncontrol.fileexplorer.FileInfo v5_3 = new com.yunke.versioncontrol.fileexplorer.FileInfo();
                        v5_3.fileName = v4.getName();
                        v5_3.filePath = v4.getAbsolutePath();
                        v5_3.fileSize = v4.length();
                        v5_3.ModifiedDate = v4.lastModified();
                        v0_1.add(v5_3);
                    } else {
                    }
                }
                v3_0++;
            }
        }
        java.util.Collections.sort(v0_1, new com.yunke.versioncontrol.activity.g());
        this.this$0.runOnUiThread(new com.yunke.versioncontrol.activity.h(this, v0_1, 0));
        return;
    }
}
