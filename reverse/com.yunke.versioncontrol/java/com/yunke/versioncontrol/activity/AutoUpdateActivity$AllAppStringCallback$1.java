package com.yunke.versioncontrol.activity;
 class AutoUpdateActivity$AllAppStringCallback$1 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.activity.AutoUpdateActivity$AllAppStringCallback this$1;
    final synthetic int val$id;
    final synthetic String val$response;

    public AutoUpdateActivity$AllAppStringCallback$1(com.yunke.versioncontrol.activity.AutoUpdateActivity$AllAppStringCallback p1, String p2, int p3)
    {
        this.this$1 = p1;
        this.val$response = p2;
        this.val$id = p3;
        return;
    }

    public static synthetic void a(com.yunke.versioncontrol.activity.AutoUpdateActivity$AllAppStringCallback$1 p0)
    {
        p0.lambda$run$1();
        return;
    }

    public static synthetic void b(com.yunke.versioncontrol.activity.AutoUpdateActivity$AllAppStringCallback$1 p0)
    {
        p0.lambda$run$2();
        return;
    }

    public static synthetic void c(com.yunke.versioncontrol.activity.AutoUpdateActivity$AllAppStringCallback$1 p0)
    {
        p0.lambda$run$0();
        return;
    }

    private synthetic void lambda$run$0()
    {
        com.yunke.versioncontrol.activity.AutoUpdateActivity.access$1100(this.this$1.this$0);
        return;
    }

    private synthetic void lambda$run$1()
    {
        com.yunke.versioncontrol.activity.AutoUpdateActivity.access$500(this.this$1.this$0).notifyDataSetChanged();
        com.yunke.versioncontrol.activity.AutoUpdateActivity.access$1100(this.this$1.this$0);
        return;
    }

    private synthetic void lambda$run$2()
    {
        com.yunke.versioncontrol.activity.AutoUpdateActivity.access$500(this.this$1.this$0).notifyDataSetChanged();
        com.yunke.versioncontrol.activity.AutoUpdateActivity.access$1100(this.this$1.this$0);
        return;
    }

    public void run()
    {
        int v1_9 = new StringBuilder("AllAppStringCallback onResponse: ");
        v1_9.append(this.val$response);
        v1_9.append(" id : ");
        v1_9.append(this.val$id);
        com.elvishew.xlog.XLog$Log.d("AutoUpdateActivity", v1_9.toString());
        int v1_3 = 0;
        try {
            int v3_1 = new org.json.JSONObject(this.val$response);
            try {
                v3_1.optString("message");
                int v1_8 = v3_1.optInt("code");
            } catch (com.yunke.versioncontrol.activity.AutoUpdateActivity$AllAppStringCallback$1$1 v0_9) {
                v1_3 = v3_1;
                v0_9.printStackTrace();
                v3_1 = v1_3;
                if (v3_1 != 0) {
                    if (this.val$id == 100) {
                        com.yunke.versioncontrol.activity.AutoUpdateActivity$AllAppStringCallback$1$1 v0_13 = com.yunke.versioncontrol.activity.AutoUpdateActivity.access$300(this.this$1.this$0).parseJson(v3_1.optString("data"));
                        if ((v0_13 != null) && (v0_13.size() != 0)) {
                            int v1_15 = v0_13.size();
                            int v3_2 = 0;
                            int v4_0 = 0;
                            while (v4_0 < v1_15) {
                                com.yunke.versioncontrol.model.DownloadInfo v5_0 = v0_13.get(v4_0);
                                v4_0++;
                                com.yunke.versioncontrol.model.DownloadInfo v5_1 = ((com.yunke.versioncontrol.model.DownloadInfo) v5_0);
                                boolean v6_15 = new StringBuilder("manu info  ");
                                v6_15.append(v5_1.toString());
                                com.elvishew.xlog.XLog$Log.d("AutoUpdateActivity", v6_15.toString());
                            }
                            com.yunke.versioncontrol.manager.VersionManager.loadInstalledApkVersionCode(v0_13);
                            com.yunke.versioncontrol.manager.VersionManager.loadServerApkVersion(v0_13);
                            com.yunke.versioncontrol.activity.AutoUpdateActivity.access$400(this.this$1.this$0).clear();
                            com.yunke.versioncontrol.manager.VersionManager.getBlackWhiteTypeAndList();
                            if (com.yunke.versioncontrol.manager.VersionManager.blackWhiteType == 1) {
                                int v1_20 = com.yunke.versioncontrol.manager.VersionManager.blackWhiteList;
                                if ((v1_20 == 0) || (v1_20.size() == 0)) {
                                    com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.activity.c(this, 2));
                                    return;
                                }
                            }
                            int v1_23 = com.yunke.versioncontrol.database.DBUtil.query(com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWNLOADINFO);
                            int v4_5 = v0_13.size();
                            while (v3_2 < v4_5) {
                                com.yunke.versioncontrol.model.DownloadInfo v5_4 = v0_13.get(v3_2);
                                v3_2++;
                                com.yunke.versioncontrol.model.DownloadInfo v5_5 = ((com.yunke.versioncontrol.model.DownloadInfo) v5_4);
                                boolean v6_16 = com.yunke.versioncontrol.manager.VersionManager.compareVersionToInstalledAk(v5_5);
                                if ((v6_16 != 3) && ((v6_16 != 1) || (v5_5.update == 10))) {
                                    boolean v6_18 = com.yunke.versioncontrol.manager.VersionManager.blackWhiteType;
                                    if (v6_18 != 1) {
                                        if (v6_18 != 2) {
                                            com.yunke.versioncontrol.activity.AutoUpdateActivity.access$400(this.this$1.this$0).add(v5_5);
                                        } else {
                                            boolean v6_22 = com.yunke.versioncontrol.manager.VersionManager.blackWhiteList;
                                            if ((!v6_22) || ((v6_22.size() <= 0) || (!com.yunke.versioncontrol.manager.VersionManager.blackWhiteList.contains(v5_5.pkg)))) {
                                                com.yunke.versioncontrol.activity.AutoUpdateActivity.access$400(this.this$1.this$0).add(v5_5);
                                            }
                                        }
                                    } else {
                                        if (com.yunke.versioncontrol.manager.VersionManager.blackWhiteList.contains(v5_5.pkg)) {
                                            com.yunke.versioncontrol.activity.AutoUpdateActivity.access$400(this.this$1.this$0).add(v5_5);
                                        }
                                    }
                                    if (v1_23 != 0) {
                                        boolean v6_13 = ((com.yunke.versioncontrol.model.DownloadInfo) v1_23.get(v5_5.pkg));
                                        if (v6_13) {
                                            v5_5.compareSyncData(v6_13);
                                        }
                                    }
                                }
                            }
                            com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.activity.AutoUpdateActivity$AllAppStringCallback$1$1(this));
                        } else {
                            com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.activity.c(this, 1));
                        }
                    }
                    return;
                } else {
                    com.elvishew.xlog.XLog$Log.d("AutoUpdateActivity", "AllAppStringCallback onResponse null");
                    return;
                }
            }
            if (v1_8 == 10000) {
            } else {
                int v4_2 = new StringBuilder("AllAppStringCallback code : ");
                v4_2.append(v1_8);
                com.elvishew.xlog.XLog$Log.d("AutoUpdateActivity", v4_2.toString());
                com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.activity.c(this, 0));
                return;
            }
        } catch (com.yunke.versioncontrol.activity.AutoUpdateActivity$AllAppStringCallback$1$1 v0_9) {
        }
    }
}
