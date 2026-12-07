package com.yunke.versioncontrol;
 class MainActivity$2 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.MainActivity this$0;

    public MainActivity$2(com.yunke.versioncontrol.MainActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        com.yunke.versioncontrol.MainActivity$2$1 v0_7 = com.yunke.versioncontrol.MainActivity.access$300(this.this$0).iterator();
        int v1 = 0;
        int v2 = 0;
        while (v0_7.hasNext()) {
            int v3_1 = ((com.yunke.versioncontrol.model.DownloadInfo) v0_7.next());
            int v5 = com.yunke.versioncontrol.manager.VersionManager.compareVersionToInstalledAk(v3_1);
            int v6_1 = new StringBuilder("compareResult:");
            v6_1.append(v5);
            com.elvishew.xlog.XLog$Log.e("MainActivity_VER", v6_1.toString());
            if ((v5 == 3) || ((v5 == 1) && (v3_1.update != 10))) {
                v2++;
            }
        }
        if (v2 == com.yunke.versioncontrol.MainActivity.access$300(this.this$0).size()) {
            v1 = 1;
        }
        com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.MainActivity$2$1(this, v1));
        return;
    }
}
