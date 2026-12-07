package com.yunke.versioncontrol.periodic;
public class AppMission extends com.yunke.versioncontrol.periodic.Mission {
    private static final String TAG = "AppMission";
    private android.content.Context mContext;

    private AppMission(android.content.Context p2)
    {
        super(p2, 2);
        super.mContext = p2;
        return;
    }

    public static com.yunke.versioncontrol.periodic.Mission build(android.content.Context p1)
    {
        return new com.yunke.versioncontrol.periodic.AppMission(p1);
    }

    private void cleanStaleDownLimitRecords(java.util.List p6)
    {
        String v0_1 = new java.util.HashSet();
        java.util.Iterator v6_3 = p6.iterator();
        while (v6_3.hasNext()) {
            String v1_4 = ((com.yunke.versioncontrol.model.DownloadInfo) v6_3.next());
            if ((v1_4 != null) && (!android.text.TextUtils.isEmpty(v1_4.pkg))) {
                v0_1.add(v1_4.pkg);
            }
        }
        java.util.Iterator v6_2 = com.yunke.versioncontrol.database.DBUtil.queryDownLimitPkgsByType(com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWN_LIMIT_APP, 0).iterator();
        while (v6_2.hasNext()) {
            String v1_2 = ((String) v6_2.next());
            if (!v0_1.contains(v1_2)) {
                String v3_1 = new StringBuilder();
                v3_1.append("clean stale down limit record, pkg not in server list: ");
                v3_1.append(v1_2);
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.AppMission.TAG, v3_1.toString());
                com.yunke.versioncontrol.database.DBUtil.delete(v1_2, com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWN_LIMIT_APP);
            }
        }
        return;
    }

    private boolean handleAllAppResponse(String p13)
    {
        try {
            String v1_2 = new org.json.JSONObject(p13);
        } catch (String v13_9) {
            v13_9.printStackTrace();
            return 0;
        }
        if (v1_2.optInt("code") == 10000) {
            String v13_3 = com.yunke.versioncontrol.utils.StringUtils.parseJson(v1_2.optString("data"));
            if ((v13_3 != null) && (!v13_3.isEmpty())) {
                String v1_3 = v13_3.size();
                int v2_0 = 0;
                while (v2_0 < v1_3) {
                    int v3_1 = v13_3.get(v2_0);
                    v2_0++;
                    int v3_2 = ((com.yunke.versioncontrol.model.DownloadInfo) v3_1);
                    com.yunke.versioncontrol.manager.YunkeDownloadManager v5_16 = new StringBuilder("info slient: ");
                    v5_16.append(v3_2.toString());
                    com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.AppMission.TAG, v5_16.toString());
                }
                this.cleanStaleDownLimitRecords(v13_3);
                com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().reconcileStuckInstallStates();
                com.yunke.versioncontrol.manager.VersionManager.loadInstalledApkVersionCode(v13_3);
                com.yunke.versioncontrol.manager.VersionManager.loadServerApkVersion(v13_3);
                com.yunke.versioncontrol.manager.VersionManager.getBlackWhiteTypeAndList();
                String v13_6 = com.yunke.versioncontrol.database.DBUtil.query(com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWNLOADINFO);
                if (com.yunke.versioncontrol.manager.VersionManager.blackWhiteType == 1) {
                    String v1_6 = com.yunke.versioncontrol.manager.VersionManager.blackWhiteList;
                    if ((v1_6 == null) || (v1_6.isEmpty())) {
                        return 1;
                    }
                }
                String v1_10 = com.yunke.versioncontrol.manager.VersionManager.mServerApkVersionMap.values().iterator();
                int v3_0 = 0;
                while (v1_10.hasNext()) {
                    String v4_8 = ((com.yunke.versioncontrol.model.DownloadInfo) v1_10.next());
                    com.yunke.versioncontrol.manager.YunkeDownloadManager v5_17 = com.yunke.versioncontrol.manager.VersionManager.blackWhiteType;
                    if (v5_17 != 1) {
                        if (v5_17 == 2) {
                            com.yunke.versioncontrol.manager.YunkeDownloadManager v5_18 = com.yunke.versioncontrol.manager.VersionManager.blackWhiteList;
                            if ((v5_18 != null) && ((!v5_18.isEmpty()) && (com.yunke.versioncontrol.manager.VersionManager.blackWhiteList.contains(v4_8.pkg)))) {
                            }
                        }
                    } else {
                        if (!com.yunke.versioncontrol.manager.VersionManager.blackWhiteList.contains(v4_8.pkg)) {
                        }
                    }
                    if (v13_6 != null) {
                        com.yunke.versioncontrol.manager.YunkeDownloadManager v5_26 = ((com.yunke.versioncontrol.model.DownloadInfo) v13_6.get(v4_8.pkg));
                        if (v5_26 != null) {
                            v4_8.compareSyncSilent(v5_26);
                            String v7_13 = new StringBuilder("info compareSyncData MD5:");
                            v7_13.append(v4_8.md5);
                            v7_13.append(",totalSize:");
                            v7_13.append(v4_8.totalSize);
                            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.AppMission.TAG, v7_13.toString());
                        }
                    }
                    if (!this.verifyIsInProgress(v4_8)) {
                        com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().cancelTask(v4_8);
                        com.yunke.versioncontrol.manager.YunkeDownloadManager v5_2 = com.yunke.versioncontrol.manager.VersionManager.compareVersionToInstalledAk(v4_8);
                        String v7_1 = com.yunke.versioncontrol.periodic.AppMission.TAG;
                        int v8_1 = B2.a.p(v5_2, "compareResult :", " info.update : ");
                        v8_1.append(v4_8.update);
                        com.elvishew.xlog.XLog$Log.d(v7_1, v8_1.toString());
                        if ((v5_2 == -1) || ((v5_2 == 2) || ((v5_2 == null) || ((v5_2 == 1) && (v4_8.update == 10))))) {
                            v3_0++;
                            com.yunke.versioncontrol.manager.YunkeDownloadManager v5_4 = com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWN_LIMIT_APP;
                            int v6_2 = com.yunke.versioncontrol.database.DBUtil.queryThirdApp(v5_4, v4_8.pkg);
                            if (v6_2 == 0) {
                                if (!this.verifyIsInProgress(v4_8)) {
                                    v4_8.isSlientSetup = 1;
                                    com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().download(v4_8);
                                }
                            } else {
                                if ((android.text.TextUtils.isEmpty(v6_2.downUrl)) || ((!v6_2.downUrl.equalsIgnoreCase(v4_8.url)) || (v6_2.versionCode != v4_8.versionCode))) {
                                    int v8_11 = new StringBuilder("down limit entry changed, reset failDownCount. old:");
                                    v8_11.append(v6_2);
                                    v8_11.append(" newUrl:");
                                    v8_11.append(v4_8.url);
                                    v8_11.append(" newVersionCode:");
                                    v8_11.append(v4_8.versionCode);
                                    com.elvishew.xlog.XLog$Log.d(v7_1, v8_11.toString());
                                    com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().restDownloadStatus(v4_8, 1);
                                    int v6_9 = new android.content.ContentValues();
                                    v6_9.put("pkg", v4_8.pkg);
                                    v6_9.put("downUrl", v4_8.url);
                                    v6_9.put("versionCode", Long.valueOf(v4_8.versionCode));
                                    v6_9.put("failDownCount", Integer.valueOf(0));
                                    v6_9.put("apkType", Integer.valueOf(0));
                                    com.yunke.versioncontrol.database.DBUtil.insertOrReplaceValue(v6_9, v5_4, v4_8.pkg);
                                    if (!this.verifyIsInProgress(v4_8)) {
                                        v4_8.isSlientSetup = 1;
                                        com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().download(v4_8);
                                    }
                                } else {
                                    if (v6_2.failDownCount < 5) {
                                        if (!this.verifyIsInProgress(v4_8)) {
                                            v4_8.isSlientSetup = 1;
                                            com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().download(v4_8);
                                        }
                                    } else {
                                        String v4_1 = new StringBuilder("内容校验失败已达5次，跳过本次下载（URL或versionCode变更发新版后自动重置计数）：");
                                        v4_1.append(v6_2.toString());
                                        com.elvishew.xlog.XLog$Log.d(v7_1, v4_1.toString());
                                    }
                                }
                            }
                        }
                    } else {
                        int v6_11 = new StringBuilder("download in progress, skip reset: ");
                        v6_11.append(v4_8.pkg);
                        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.AppMission.TAG, v6_11.toString());
                    }
                }
                String v0_2 = new StringBuilder("需要更新的app数量：");
                v0_2.append(v3_0);
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.AppMission.TAG, v0_2.toString());
                return 1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private boolean loadApp()
    {
        boolean v2_2 = com.yunke.versioncontrol.enterprise.AccountUtil.getAccount(this.mContext);
        StringBuilder v3_4 = com.yunke.versioncontrol.utils.Constants.getAPI_URL();
        if (!android.text.TextUtils.isEmpty(v3_4)) {
            String v4_1 = new StringBuilder();
            v4_1.append(v3_4);
            v4_1.append(com.yunke.versioncontrol.utils.Constants.GET_ALL_APP_URL_SLIENT);
            StringBuilder v3_1 = v4_1.toString();
            String v4_2 = com.yunke.versioncontrol.periodic.AppMission.TAG;
            StringBuilder v5_1 = new StringBuilder("appMission loadApp called getAllLastApp : ");
            v5_1.append(v3_1);
            com.elvishew.xlog.XLog$Log.d(v4_2, v5_1.toString());
            if ((v3_1.startsWith("http:")) || (v3_1.startsWith("https:"))) {
                boolean v0_6 = com.yunke.versioncontrol.net.OkHttpHelper.postSync(v3_1, v2_2);
                if (!android.text.TextUtils.isEmpty(v0_6)) {
                    return this.handleAllAppResponse(v0_6);
                } else {
                    com.elvishew.xlog.XLog$Log.d(v4_2, "appMission loadApp response is empty");
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.AppMission.TAG, "api_url  null!!! retry request!!!");
            return 0;
        }
    }

    private boolean verifyIsInProgress(com.yunke.versioncontrol.model.DownloadInfo p2)
    {
        com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance();
        return com.yunke.versioncontrol.manager.YunkeDownloadManager.mDownloadTaskMap.containsKey(p2.pkg);
    }

    public boolean doMission()
    {
        return this.loadApp();
    }
}
