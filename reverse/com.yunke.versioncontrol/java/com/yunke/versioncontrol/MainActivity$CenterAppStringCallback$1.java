package com.yunke.versioncontrol;
 class MainActivity$CenterAppStringCallback$1 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.MainActivity$CenterAppStringCallback this$1;
    final synthetic int val$id;
    final synthetic String val$response;

    public MainActivity$CenterAppStringCallback$1(com.yunke.versioncontrol.MainActivity$CenterAppStringCallback p1, String p2, int p3)
    {
        this.this$1 = p1;
        this.val$response = p2;
        this.val$id = p3;
        return;
    }

    public static synthetic void a(com.yunke.versioncontrol.MainActivity$CenterAppStringCallback$1 p0)
    {
        p0.lambda$run$3();
        return;
    }

    public static synthetic void b(com.yunke.versioncontrol.MainActivity$CenterAppStringCallback$1 p0)
    {
        p0.lambda$run$0();
        return;
    }

    public static synthetic void c(com.yunke.versioncontrol.MainActivity$CenterAppStringCallback$1 p0)
    {
        p0.lambda$run$2();
        return;
    }

    public static synthetic void d(com.yunke.versioncontrol.MainActivity$CenterAppStringCallback$1 p0)
    {
        p0.lambda$run$4();
        return;
    }

    public static synthetic void e(com.yunke.versioncontrol.MainActivity$CenterAppStringCallback$1 p0)
    {
        p0.lambda$run$1();
        return;
    }

    private synthetic void lambda$run$0()
    {
        com.yunke.versioncontrol.MainActivity.access$1200(this.this$1.this$0).setVisibility(8);
        if (com.yunke.versioncontrol.MainActivity.access$900(this.this$1.this$0) != null) {
            com.yunke.versioncontrol.MainActivity.access$900(this.this$1.this$0).notifyDataSetChanged();
            com.yunke.versioncontrol.utils.UIUtils.setListViewHeightBasedOnChildren(com.yunke.versioncontrol.MainActivity.access$1000(this.this$1.this$0), this.this$1.this$0);
        }
        return;
    }

    private synthetic void lambda$run$1()
    {
        com.yunke.versioncontrol.MainActivity.access$1200(this.this$1.this$0).setVisibility(0);
        return;
    }

    private synthetic void lambda$run$2()
    {
        com.yunke.versioncontrol.MainActivity.access$1100(this.this$1.this$0).setVisibility(0);
        return;
    }

    private synthetic void lambda$run$3()
    {
        com.yunke.versioncontrol.MainActivity.access$1100(this.this$1.this$0).setVisibility(8);
        return;
    }

    private synthetic void lambda$run$4()
    {
        if (com.yunke.versioncontrol.MainActivity.access$900(this.this$1.this$0) != null) {
            com.yunke.versioncontrol.MainActivity.access$900(this.this$1.this$0).notifyDataSetChanged();
            com.yunke.versioncontrol.utils.UIUtils.setListViewHeightBasedOnChildren(com.yunke.versioncontrol.MainActivity.access$1000(this.this$1.this$0), this.this$1.this$0);
        }
        return;
    }

    public void run()
    {
        int v1_10 = new StringBuilder("CenterAppStringCallback onResponse: ");
        v1_10.append(this.val$response);
        v1_10.append(" id : ");
        v1_10.append(this.val$id);
        com.elvishew.xlog.XLog$Log.d("MainActivity_VER", v1_10.toString());
        int v1_5 = 0;
        try {
            int v3_1 = new org.json.JSONObject(this.val$response);
            try {
                v3_1.optString("message");
                int v1_9 = v3_1.optInt("code");
            } catch (com.yunke.versioncontrol.e v0_9) {
                v1_5 = v3_1;
                v0_9.printStackTrace();
                v3_1 = v1_5;
                if (v3_1 != 0) {
                    if (this.val$id == 300) {
                        com.yunke.versioncontrol.e v0_13 = com.yunke.versioncontrol.MainActivity.access$600(this.this$1.this$0).parseJson(v3_1.optString("data"));
                        if ((v0_13 != null) && (v0_13.size() != 0)) {
                            int v1_16 = v0_13.size();
                            int v4_1 = 0;
                            while (v4_1 < v1_16) {
                                com.yunke.versioncontrol.model.DownloadInfo v5_2 = v0_13.get(v4_1);
                                v4_1++;
                                com.yunke.versioncontrol.model.DownloadInfo v5_3 = ((com.yunke.versioncontrol.model.DownloadInfo) v5_2);
                                com.yunke.versioncontrol.model.DownloadInfo v6_7 = new StringBuilder("recommend info  ");
                                v6_7.append(v5_3.toString());
                                com.elvishew.xlog.XLog$Log.d("MainActivity_VER", v6_7.toString());
                            }
                            com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.e(this, 1));
                            com.yunke.versioncontrol.manager.VersionManager.loadInstalledApkVersionCode(v0_13);
                            int v1_20 = com.yunke.versioncontrol.database.DBUtil.query(com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWNLOADINFO);
                            com.yunke.versioncontrol.MainActivity.access$700(this.this$1.this$0).clear();
                            com.yunke.versioncontrol.MainActivity.access$800(this.this$1.this$0).clear();
                            java.util.List v2_13 = v0_13.size();
                            int v4_0 = 0;
                            while (v4_0 < v2_13) {
                                com.yunke.versioncontrol.model.DownloadInfo v5_0 = v0_13.get(v4_0);
                                v4_0++;
                                com.yunke.versioncontrol.model.DownloadInfo v5_1 = ((com.yunke.versioncontrol.model.DownloadInfo) v5_0);
                                com.yunke.versioncontrol.MainActivity.access$800(this.this$1.this$0).add(v5_1);
                                if (v1_20 != 0) {
                                    com.yunke.versioncontrol.model.DownloadInfo v6_5 = ((com.yunke.versioncontrol.model.DownloadInfo) v1_20.get(v5_1.pkg));
                                    if (v6_5 != null) {
                                        v5_1.compareSyncData(v6_5);
                                    }
                                }
                            }
                            if (com.yunke.versioncontrol.MainActivity.access$800(this.this$1.this$0).size() <= 3) {
                                com.yunke.versioncontrol.MainActivity.access$700(this.this$1.this$0).addAll(com.yunke.versioncontrol.MainActivity.access$800(this.this$1.this$0));
                                com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.e(this, 3));
                            } else {
                                com.yunke.versioncontrol.MainActivity.access$700(this.this$1.this$0).addAll(com.yunke.versioncontrol.MainActivity.access$800(this.this$1.this$0).subList(0, 3));
                                com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.e(this, 2));
                            }
                            com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.e(this, 4));
                        } else {
                            com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.e(this, 0));
                        }
                    }
                    return;
                } else {
                    com.elvishew.xlog.XLog$Log.d("MainActivity_VER", "CenterAppStringCallback onResponse null");
                    return;
                }
            }
            if (v1_9 == 10000) {
            } else {
                int v4_3 = new StringBuilder("CenterAppStringCallback code : ");
                v4_3.append(v1_9);
                com.elvishew.xlog.XLog$Log.d("MainActivity_VER", v4_3.toString());
                return;
            }
        } catch (com.yunke.versioncontrol.e v0_9) {
        }
    }
}
