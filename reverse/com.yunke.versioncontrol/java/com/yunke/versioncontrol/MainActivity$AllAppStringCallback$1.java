package com.yunke.versioncontrol;
 class MainActivity$AllAppStringCallback$1 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.MainActivity$AllAppStringCallback this$1;
    final synthetic int val$id;
    final synthetic String val$response;

    public MainActivity$AllAppStringCallback$1(com.yunke.versioncontrol.MainActivity$AllAppStringCallback p1, String p2, int p3)
    {
        this.this$1 = p1;
        this.val$response = p2;
        this.val$id = p3;
        return;
    }

    public static synthetic void a(com.yunke.versioncontrol.MainActivity$AllAppStringCallback$1 p0)
    {
        p0.lambda$run$0();
        return;
    }

    public static synthetic void b(com.yunke.versioncontrol.MainActivity$AllAppStringCallback$1 p0)
    {
        p0.lambda$run$1();
        return;
    }

    public static synthetic void c(com.yunke.versioncontrol.MainActivity$AllAppStringCallback$1 p0)
    {
        p0.lambda$run$2();
        return;
    }

    private synthetic void lambda$run$0()
    {
        com.yunke.versioncontrol.MainActivity.access$1600(this.this$1.this$0, 0);
        com.yunke.versioncontrol.MainActivity.access$1900(this.this$1.this$0);
        return;
    }

    private synthetic void lambda$run$1()
    {
        com.yunke.versioncontrol.MainActivity.access$1600(this.this$1.this$0, 0);
        com.yunke.versioncontrol.MainActivity.access$1700(this.this$1.this$0).notifyDataSetChanged();
        com.yunke.versioncontrol.utils.UIUtils.setListViewHeightBasedOnChildren(com.yunke.versioncontrol.MainActivity.access$1800(this.this$1.this$0), this.this$1.this$0);
        com.yunke.versioncontrol.MainActivity.access$1900(this.this$1.this$0);
        return;
    }

    private synthetic void lambda$run$2()
    {
        com.yunke.versioncontrol.MainActivity.access$1600(this.this$1.this$0, 0);
        com.yunke.versioncontrol.MainActivity.access$1700(this.this$1.this$0).notifyDataSetChanged();
        com.yunke.versioncontrol.utils.UIUtils.setListViewHeightBasedOnChildren(com.yunke.versioncontrol.MainActivity.access$1800(this.this$1.this$0), this.this$1.this$0);
        com.yunke.versioncontrol.MainActivity.access$1900(this.this$1.this$0);
        return;
    }

    public void run()
    {
        int v1_10 = new StringBuilder("AllAppStringCallback onResponse: ");
        v1_10.append(this.val$response);
        v1_10.append(" id : ");
        v1_10.append(this.val$id);
        com.elvishew.xlog.XLog$Log.d("MainActivity_VER", v1_10.toString());
        int v1_2 = 0;
        try {
            int v3_1 = new org.json.JSONObject(this.val$response);
            try {
                v3_1.optString("message");
                int v1_9 = v3_1.optInt("code");
            } catch (com.yunke.versioncontrol.MainActivity$AllAppStringCallback$1$1 v0_11) {
                v1_2 = v3_1;
                v0_11.printStackTrace();
                v3_1 = v1_2;
                if (v3_1 != 0) {
                    if (this.val$id == 100) {
                        com.yunke.versioncontrol.MainActivity$AllAppStringCallback$1$1 v0_19 = com.yunke.versioncontrol.MainActivity.access$1500(this.this$1.this$0).parseJson(v3_1.optString("data"));
                        if ((v0_19 != null) && (v0_19.size() != 0)) {
                            int v3_3 = v0_19.size();
                            int v4_0 = 0;
                            int v5_0 = 0;
                            while (v5_0 < v3_3) {
                                int v6_0 = v0_19.get(v5_0);
                                v5_0++;
                                int v6_1 = ((com.yunke.versioncontrol.model.DownloadInfo) v6_0);
                                com.yunke.versioncontrol.model.DownloadInfo v7_2 = new StringBuilder("manu info  ");
                                v7_2.append(v6_1.toString());
                                com.elvishew.xlog.XLog$Log.d("MainActivity_VER", v7_2.toString());
                            }
                            com.yunke.versioncontrol.manager.VersionManager.loadInstalledApkVersionCode(v0_19);
                            com.yunke.versioncontrol.manager.VersionManager.loadServerApkVersion(v0_19);
                            com.yunke.versioncontrol.MainActivity.access$300(this.this$1.this$0).clear();
                            com.yunke.versioncontrol.manager.VersionManager.getBlackWhiteTypeAndList();
                            if (com.yunke.versioncontrol.manager.VersionManager.blackWhiteType == 1) {
                                int v3_8 = com.yunke.versioncontrol.manager.VersionManager.blackWhiteList;
                                if ((v3_8 == 0) || (v3_8.size() == 0)) {
                                    com.yunke.versioncontrol.MainActivity.access$1302(this.this$1.this$0, 2);
                                    com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.d(this, 2));
                                    return;
                                }
                            }
                            int v3_11 = com.yunke.versioncontrol.database.DBUtil.query(com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWNLOADINFO);
                            int v6_4 = v0_19.size();
                            while (v4_0 < v6_4) {
                                com.yunke.versioncontrol.model.DownloadInfo v7_3 = v0_19.get(v4_0);
                                v4_0++;
                                com.yunke.versioncontrol.model.DownloadInfo v7_0 = ((com.yunke.versioncontrol.model.DownloadInfo) v7_3);
                                boolean v8_0 = com.yunke.versioncontrol.manager.VersionManager.blackWhiteType;
                                if (v8_0 != 1) {
                                    if (v8_0 != 2) {
                                        com.yunke.versioncontrol.MainActivity.access$300(this.this$1.this$0).add(v7_0);
                                    } else {
                                        boolean v8_4 = com.yunke.versioncontrol.manager.VersionManager.blackWhiteList;
                                        if ((!v8_4) || ((v8_4.size() <= 0) || (!com.yunke.versioncontrol.manager.VersionManager.blackWhiteList.contains(v7_0.pkg)))) {
                                            com.yunke.versioncontrol.MainActivity.access$300(this.this$1.this$0).add(v7_0);
                                        }
                                    }
                                } else {
                                    if (com.yunke.versioncontrol.manager.VersionManager.blackWhiteList.contains(v7_0.pkg)) {
                                        com.yunke.versioncontrol.MainActivity.access$300(this.this$1.this$0).add(v7_0);
                                    }
                                }
                                if (v3_11 != 0) {
                                    boolean v8_18 = ((com.yunke.versioncontrol.model.DownloadInfo) v3_11.get(v7_0.pkg));
                                    if (v8_18) {
                                        v7_0.compareSyncData(v8_18);
                                    }
                                }
                            }
                            com.yunke.versioncontrol.MainActivity$AllAppStringCallback$1$1 v0_21 = new StringBuilder("mAllAppList size:");
                            v0_21.append(com.yunke.versioncontrol.MainActivity.access$300(this.this$1.this$0).size());
                            com.elvishew.xlog.XLog$Log.e("MainActivity_VER", v0_21.toString());
                            this.this$1.this$0.isAllNew();
                            com.yunke.versioncontrol.MainActivity.access$1302(this.this$1.this$0, 4);
                            com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.MainActivity$AllAppStringCallback$1$1(this));
                        } else {
                            com.yunke.versioncontrol.MainActivity.access$1302(this.this$1.this$0, 2);
                            com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.d(this, 1));
                        }
                    }
                    return;
                } else {
                    com.elvishew.xlog.XLog$Log.d("MainActivity_VER", "AllAppStringCallback onResponse null");
                    return;
                }
            }
            if (v1_9 == 10000) {
            } else {
                int v4_3 = new StringBuilder("AllAppStringCallback code : ");
                v4_3.append(v1_9);
                com.elvishew.xlog.XLog$Log.d("MainActivity_VER", v4_3.toString());
                com.yunke.versioncontrol.MainActivity.access$1302(this.this$1.this$0, 3);
                com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.d(this, 0));
                return;
            }
        } catch (com.yunke.versioncontrol.MainActivity$AllAppStringCallback$1$1 v0_11) {
        }
    }
}
