package com.yunke.versioncontrol.activity;
 class RecommendActivity$CenterAppStringCallback$1 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.activity.RecommendActivity$CenterAppStringCallback this$1;
    final synthetic int val$id;
    final synthetic String val$response;

    public RecommendActivity$CenterAppStringCallback$1(com.yunke.versioncontrol.activity.RecommendActivity$CenterAppStringCallback p1, String p2, int p3)
    {
        this.this$1 = p1;
        this.val$response = p2;
        this.val$id = p3;
        return;
    }

    public static synthetic void a(com.yunke.versioncontrol.activity.RecommendActivity$CenterAppStringCallback$1 p0)
    {
        p0.lambda$run$2();
        return;
    }

    public static synthetic void b(com.yunke.versioncontrol.activity.RecommendActivity$CenterAppStringCallback$1 p0)
    {
        p0.lambda$run$1();
        return;
    }

    public static synthetic void c(com.yunke.versioncontrol.activity.RecommendActivity p0)
    {
        com.yunke.versioncontrol.activity.RecommendActivity$CenterAppStringCallback$1.lambda$run$0(p0);
        return;
    }

    private static synthetic void lambda$run$0(com.yunke.versioncontrol.activity.RecommendActivity p0)
    {
        com.yunke.versioncontrol.activity.RecommendActivity.access$500(p0);
        return;
    }

    private synthetic void lambda$run$1()
    {
        if (com.yunke.versioncontrol.activity.RecommendActivity.access$400(this.this$1.this$0) != null) {
            com.yunke.versioncontrol.activity.RecommendActivity.access$400(this.this$1.this$0).notifyDataSetChanged();
        }
        com.yunke.versioncontrol.activity.RecommendActivity.access$500(this.this$1.this$0);
        return;
    }

    private synthetic void lambda$run$2()
    {
        if (com.yunke.versioncontrol.activity.RecommendActivity.access$400(this.this$1.this$0) != null) {
            com.yunke.versioncontrol.activity.RecommendActivity.access$400(this.this$1.this$0).notifyDataSetChanged();
        }
        com.yunke.versioncontrol.activity.RecommendActivity.access$500(this.this$1.this$0);
        return;
    }

    public void run()
    {
        int v1_9 = new StringBuilder("CenterAppStringCallback onResponse: ");
        v1_9.append(this.val$response);
        v1_9.append(" id : ");
        v1_9.append(this.val$id);
        com.elvishew.xlog.XLog$Log.d("RecommendActivity", v1_9.toString());
        int v1_5 = 0;
        try {
            int v3_1 = new org.json.JSONObject(this.val$response);
            try {
                v3_1.optString("message");
                int v1_8 = v3_1.optInt("code");
            } catch (com.yunke.versioncontrol.activity.f v0_5) {
                v1_5 = v3_1;
                v0_5.printStackTrace();
                v3_1 = v1_5;
                if (v3_1 == 0) {
                    com.elvishew.xlog.XLog$Log.d("RecommendActivity", "CenterAppStringCallback onResponse null!");
                }
                if (this.val$id == 300) {
                    com.yunke.versioncontrol.activity.f v0_10 = com.yunke.versioncontrol.activity.RecommendActivity.access$200(this.this$1.this$0).parseJson(v3_1.optString("data"));
                    if ((v0_10 != null) && (v0_10.size() != 0)) {
                        int v1_15 = v0_10.size();
                        int v3_2 = 0;
                        com.yunke.versioncontrol.model.DownloadInfo v4_5 = 0;
                        while (v4_5 < v1_15) {
                            com.yunke.versioncontrol.model.DownloadInfo v5_6 = v0_10.get(v4_5);
                            v4_5++;
                            com.yunke.versioncontrol.model.DownloadInfo v5_7 = ((com.yunke.versioncontrol.model.DownloadInfo) v5_6);
                            StringBuilder v6_1 = new StringBuilder("recommend info  ");
                            v6_1.append(v5_7.toString());
                            com.elvishew.xlog.XLog$Log.d("RecommendActivity", v6_1.toString());
                        }
                        com.yunke.versioncontrol.manager.VersionManager.loadInstalledApkVersionCode(v0_10);
                        com.yunke.versioncontrol.activity.RecommendActivity.access$300(this.this$1.this$0).clear();
                        int v1_20 = com.yunke.versioncontrol.database.DBUtil.query(com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWNLOADINFO);
                        int v2_4 = v0_10.size();
                        while (v3_2 < v2_4) {
                            com.yunke.versioncontrol.model.DownloadInfo v4_6 = v0_10.get(v3_2);
                            v3_2++;
                            com.yunke.versioncontrol.model.DownloadInfo v4_7 = ((com.yunke.versioncontrol.model.DownloadInfo) v4_6);
                            com.yunke.versioncontrol.activity.RecommendActivity.access$300(this.this$1.this$0).add(v4_7);
                            if (v1_20 != 0) {
                                com.yunke.versioncontrol.model.DownloadInfo v5_5 = ((com.yunke.versioncontrol.model.DownloadInfo) v1_20.get(v4_7.pkg));
                                if (v5_5 != null) {
                                    v4_7.compareSyncData(v5_5);
                                }
                            }
                        }
                        com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.activity.f(this, 1));
                    } else {
                        com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.activity.f(this, 0));
                    }
                }
                return;
            }
            if (v1_8 == 10000) {
            } else {
                com.yunke.versioncontrol.model.DownloadInfo v4_1 = new StringBuilder("CenterAppStringCallback code : ");
                v4_1.append(v1_8);
                com.elvishew.xlog.XLog$Log.d("RecommendActivity", v4_1.toString());
                com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.activity.b(this.this$1.this$0, 2));
                return;
            }
        } catch (com.yunke.versioncontrol.activity.f v0_5) {
        }
    }
}
