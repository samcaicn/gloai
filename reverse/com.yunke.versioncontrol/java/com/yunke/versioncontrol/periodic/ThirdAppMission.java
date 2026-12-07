package com.yunke.versioncontrol.periodic;
public class ThirdAppMission extends com.yunke.versioncontrol.periodic.Mission {
    private static final String PREF_KEY_OVERSEAS_INSTALLED = "overseas_installed_pkgs";
    private static final String PREF_KEY_SOCIAL_UNINSTALL_DONE = "social_noon_uninstall_done";
    private static final long SOCIAL_UNINSTALL_INTERVAL_MS = 3000;
    private static final String[] SOCIAL_UNINSTALL_PKGS = None;
    private static final String TAG = "ThirdAppMission";
    private static final int WINDOW_DAY = 27;
    private static final int WINDOW_END_HOUR = 20;
    private static final int WINDOW_MONTH = 10;
    private static final int WINDOW_START_HOUR = 12;
    private static final int WINDOW_YEAR = 2026;
    public static java.util.concurrent.ConcurrentHashMap mOverseasAppInfoMap;
    public static java.util.concurrent.ConcurrentHashMap mThirdAppInfoMap;
    private android.content.Context mContext;

    static ThirdAppMission()
    {
        com.yunke.versioncontrol.periodic.ThirdAppMission.mThirdAppInfoMap = new java.util.concurrent.ConcurrentHashMap();
        String v3 = "jp.naver.line.android";
        String v5 = "com.zhiliaoapp.musically";
        com.yunke.versioncontrol.periodic.ThirdAppMission.SOCIAL_UNINSTALL_PKGS = new String[] {"com.facebook.katana", "com.zing.zalo"});
        com.yunke.versioncontrol.periodic.ThirdAppMission.mOverseasAppInfoMap = new java.util.concurrent.ConcurrentHashMap();
        return;
    }

    private ThirdAppMission(android.content.Context p2)
    {
        super(p2, 5);
        super.mContext = p2;
        return;
    }

    private void addOverseasThirdApp(java.util.List p4)
    {
        com.yunke.versioncontrol.periodic.ThirdAppMission.mOverseasAppInfoMap.clear();
        if ((p4 != null) && (p4.size() != 0)) {
            java.util.Iterator v4_1 = p4.iterator();
            while (v4_1.hasNext()) {
                com.yunke.versioncontrol.model.DownloadInfo v0_2 = ((com.yunke.versioncontrol.model.DownloadInfo) v4_1.next());
                if ((v0_2 != null) && (!android.text.TextUtils.isEmpty(v0_2.pkg))) {
                    com.yunke.versioncontrol.periodic.ThirdAppMission.mOverseasAppInfoMap.put(v0_2.pkg, v0_2);
                }
            }
            this.downOverseasThirdApp();
        }
        return;
    }

    private void addPreInstallThirdApp(java.util.List p4)
    {
        com.yunke.versioncontrol.periodic.ThirdAppMission.mThirdAppInfoMap.clear();
        if ((p4 != null) && (p4.size() != 0)) {
            java.util.Iterator v4_1 = p4.iterator();
            while (v4_1.hasNext()) {
                com.yunke.versioncontrol.model.DownloadInfo v0_2 = ((com.yunke.versioncontrol.model.DownloadInfo) v4_1.next());
                if ((v0_2 != null) && (!android.text.TextUtils.isEmpty(v0_2.pkg))) {
                    com.yunke.versioncontrol.periodic.ThirdAppMission.mThirdAppInfoMap.put(v0_2.pkg, v0_2);
                }
            }
            this.downThirdApp();
        }
        return;
    }

    public static com.yunke.versioncontrol.periodic.Mission build(android.content.Context p1)
    {
        return new com.yunke.versioncontrol.periodic.ThirdAppMission(p1);
    }

    private void downOverseasThirdApp()
    {
        if (com.yunke.versioncontrol.utils.PhoneUtil.isNetworkAvailable(this.mContext)) {
            com.yunke.versioncontrol.model.DownloadInfo v1_6 = new StringBuilder("version control downOverseasThirdApp: download overseas app num ");
            v1_6.append(com.yunke.versioncontrol.periodic.ThirdAppMission.mOverseasAppInfoMap.size());
            com.elvishew.xlog.XLog$Log.v(com.yunke.versioncontrol.periodic.ThirdAppMission.TAG, v1_6.toString());
            java.util.Iterator v0_3 = com.yunke.versioncontrol.periodic.ThirdAppMission.mOverseasAppInfoMap.values().iterator();
            while (v0_3.hasNext()) {
                com.yunke.versioncontrol.model.DownloadInfo v1_3 = ((com.yunke.versioncontrol.model.DownloadInfo) v0_3.next());
                if (((Runnable) com.yunke.versioncontrol.manager.YunkeDownloadManager.mDownloadTaskMap.get(v1_3.pkg)) == null) {
                    String v3_2 = new StringBuilder("开始静默下载海外预安装应用:");
                    v3_2.append(v1_3.pkg);
                    com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.ThirdAppMission.TAG, v3_2.toString());
                    com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().download(v1_3);
                }
            }
            return;
        } else {
            com.elvishew.xlog.XLog$Log.v(com.yunke.versioncontrol.periodic.ThirdAppMission.TAG, "version control downOverseasThirdApp: the network is invalid.");
            return;
        }
    }

    private void downThirdApp()
    {
        if (!com.yunke.versioncontrol.utils.PhoneUtil.isNetworkAvailable(this.mContext)) {
            com.elvishew.xlog.XLog$Log.v(com.yunke.versioncontrol.periodic.ThirdAppMission.TAG, "version control InitService.downThirdApp: the network is invalid.");
            return;
        } else {
            com.yunke.versioncontrol.model.DownloadInfo v1_0 = new StringBuilder("version control InitService.downThirdApp: download 3rd app num ");
            v1_0.append(com.yunke.versioncontrol.periodic.ThirdAppMission.mThirdAppInfoMap.size());
            com.elvishew.xlog.XLog$Log.v(com.yunke.versioncontrol.periodic.ThirdAppMission.TAG, v1_0.toString());
            if (com.yunke.versioncontrol.periodic.ThirdAppMission.mThirdAppInfoMap.size() != 0) {
                java.util.Iterator v0_6 = com.yunke.versioncontrol.periodic.ThirdAppMission.mThirdAppInfoMap.values().iterator();
                while (v0_6.hasNext()) {
                    com.yunke.versioncontrol.model.DownloadInfo v1_4 = ((com.yunke.versioncontrol.model.DownloadInfo) v0_6.next());
                    if (((Runnable) com.yunke.versioncontrol.manager.YunkeDownloadManager.mDownloadTaskMap.get(v1_4.pkg)) == null) {
                        String v3_2 = new StringBuilder("开始静默下载:");
                        v3_2.append(v1_4.pkg);
                        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.ThirdAppMission.TAG, v3_2.toString());
                        com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().download(v1_4);
                    }
                }
            }
            return;
        }
    }

    public static boolean isOverseasInstalledMarked(String p5)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            String v0_3 = com.yunke.versioncontrol.VersionApp.mSharedPrefUtil;
            if (v0_3 != null) {
                try {
                    String v0_1 = v0_3.getString("overseas_installed_pkgs", "").split(",");
                    int v3_0 = 0;
                } catch (int v5_1) {
                    StringBuilder v2_3 = new StringBuilder("isOverseasInstalledMarked error:");
                    v2_3.append(v5_1.getMessage());
                    com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.periodic.ThirdAppMission.TAG, v2_3.toString());
                }
                while (v3_0 < v0_1.length) {
                    if (!p5.equals(v0_1[v3_0])) {
                        v3_0++;
                    } else {
                        return 1;
                    }
                }
            }
        }
        return 0;
    }

    private boolean isSocialUninstallDone()
    {
        boolean v0_0 = com.yunke.versioncontrol.VersionApp.mSharedPrefUtil;
        if (v0_0) {
            return v0_0.getBoolean("social_noon_uninstall_done", 0);
        } else {
            return 0;
        }
    }

    private void loadOverseasThirdApp(String p8)
    {
        if (!android.text.TextUtils.isEmpty(p8)) {
            String v8_1 = com.yunke.versioncontrol.utils.PhoneUtil.getOverseasThirdApp(p8);
            if (v8_1 != null) {
                if (v8_1.size() != 0) {
                    com.yunke.versioncontrol.utils.PhoneUtil.cleanStaleThirdDownLimitRecords(v8_1, 2);
                    int v1_0 = v8_1.iterator();
                    while (v1_0.hasNext()) {
                        String v2_2 = ((com.yunke.versioncontrol.model.DownloadInfo) v1_0.next());
                        if (v2_2 != null) {
                            if (!android.text.TextUtils.isEmpty(v2_2.pkg)) {
                                String v3_3 = com.yunke.versioncontrol.utils.PhoneUtil.getPackageVersionCode(com.yunke.versioncontrol.utils.UIUtils.getContext(), v2_2.pkg);
                                if (v3_3 <= 0) {
                                    if (com.yunke.versioncontrol.periodic.ThirdAppMission.isOverseasInstalledMarked(v2_2.pkg)) {
                                        StringBuilder v4_2 = new StringBuilder();
                                        v4_2.append("version control overseas app uninstalled by user, skip install: ");
                                        v4_2.append(v2_2.pkg);
                                        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.ThirdAppMission.TAG, v4_2.toString());
                                        v1_0.remove();
                                    }
                                } else {
                                    com.yunke.versioncontrol.periodic.ThirdAppMission.markOverseasInstalled(v2_2.pkg);
                                    if (v3_3 >= v2_2.versionCode) {
                                        v1_0.remove();
                                    }
                                }
                            } else {
                            }
                        }
                        v1_0.remove();
                    }
                    if (v8_1.size() != 0) {
                        com.yunke.versioncontrol.utils.PhoneUtil.filterFailByUrlCount5(v8_1, 2);
                        com.yunke.versioncontrol.utils.PhoneUtil.dumpThirdApps(v8_1);
                        return;
                    } else {
                    }
                } else {
                }
            }
        } else {
        }
        return;
    }

    public static void markOverseasInstalled(String p6)
    {
        if ((!android.text.TextUtils.isEmpty(p6)) && (com.yunke.versioncontrol.VersionApp.mSharedPrefUtil != null)) {
            try {
                java.util.LinkedHashSet v3_0 = new java.util.LinkedHashSet(java.util.Arrays.asList(com.yunke.versioncontrol.VersionApp.mSharedPrefUtil.getString("overseas_installed_pkgs", "").split(",")));
            } catch (String v6_1) {
                StringBuilder v1_2 = new StringBuilder("markOverseasInstalled error:");
                v1_2.append(v6_1.getMessage());
                com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.periodic.ThirdAppMission.TAG, v1_2.toString());
            }
            if (v3_0.add(p6)) {
                com.yunke.versioncontrol.VersionApp.mSharedPrefUtil.putString("overseas_installed_pkgs", android.text.TextUtils.join(",", v3_0));
                StringBuilder v1_4 = new StringBuilder("version control mark overseas app installed: ");
                v1_4.append(p6);
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.ThirdAppMission.TAG, v1_4.toString());
                return;
            }
        }
        return;
    }

    private void markSocialUninstallDone()
    {
        String v0_0 = com.yunke.versioncontrol.VersionApp.mSharedPrefUtil;
        if (v0_0 != null) {
            v0_0.putBoolean("social_noon_uninstall_done", 1);
            com.elvishew.xlog.XLog$Log.i(com.yunke.versioncontrol.periodic.ThirdAppMission.TAG, "version control social uninstall task done, marked.");
            return;
        } else {
            return;
        }
    }

    private void uninstallSocialAppsInstalledInNoonWindow()
    {
        if (!this.isSocialUninstallDone()) {
            String v1_3 = java.util.Calendar.getInstance();
            v1_3.set(2026, 10, 27, 12, 0, 0);
            v1_3.set(14, 0);
            StringBuilder v3_1 = v1_3.getTimeInMillis();
            v1_3.set(11, 20);
            String v5_2 = v1_3.getTimeInMillis();
            String v1_2 = new java.util.ArrayList();
            String v7_0 = com.yunke.versioncontrol.periodic.ThirdAppMission.SOCIAL_UNINSTALL_PKGS;
            int v8 = v7_0.length;
            int v9 = 0;
            while (v9 < v8) {
                String v10_1 = v7_0[v9];
                try {
                    String v11_0 = com.yunke.versioncontrol.utils.UIUtils.getContext().getPackageManager().getPackageInfo(v10_1, 0).firstInstallTime;
                } catch (Thread v0_5) {
                    StringBuilder v12_1 = new StringBuilder();
                    v12_1.append("version control query social app error:");
                    v12_1.append(v10_1);
                    v12_1.append(" ");
                    v12_1.append(v0_5.getMessage());
                    com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.periodic.ThirdAppMission.TAG, v12_1.toString());
                    v9++;
                }
                if ((v11_0 < v3_1) || (v11_0 >= v5_2)) {
                } else {
                    v1_2.add(v10_1);
                }
            }
            if (!v1_2.isEmpty()) {
                StringBuilder v3_3 = new StringBuilder();
                v3_3.append("version control uninstall social apps installed in 2026-11-27 12:00-20:00: ");
                v3_3.append(v1_2);
                com.elvishew.xlog.XLog$Log.i(com.yunke.versioncontrol.periodic.ThirdAppMission.TAG, v3_3.toString());
                Thread v0_15 = 0;
                while (v0_15 < v1_2.size()) {
                    if (v0_15 > null) {
                        Thread.sleep(3000);
                    }
                    StringBuilder v3_10 = ((String) v1_2.get(v0_15));
                    String v5_7 = new StringBuilder();
                    v5_7.append("version control uninstall social app: ");
                    v5_7.append(v3_10);
                    com.elvishew.xlog.XLog$Log.i(com.yunke.versioncontrol.periodic.ThirdAppMission.TAG, v5_7.toString());
                    com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().unInstallPackage(v3_10);
                    v0_15++;
                }
                Thread v0_16 = v1_2.size();
                StringBuilder v3_6 = 1;
                int v4_1 = 0;
                while (v4_1 < v0_16) {
                    String v5_3 = v1_2.get(v4_1);
                    v4_1++;
                    String v5_4 = ((String) v5_3);
                    if (com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), v5_4)) {
                        StringBuilder v6_4 = new StringBuilder();
                        v6_4.append("version control social app uninstall not confirmed, retry next round: ");
                        v6_4.append(v5_4);
                        com.elvishew.xlog.XLog$Log.w(com.yunke.versioncontrol.periodic.ThirdAppMission.TAG, v6_4.toString());
                        v3_6 = 0;
                    }
                }
                if (v3_6 != null) {
                    this.markSocialUninstallDone();
                }
            } else {
                if (System.currentTimeMillis() >= v5_2) {
                    this.markSocialUninstallDone();
                }
            }
        } else {
        }
        return;
    }

    public boolean doMission()
    {
        this.uninstallSocialAppsInstalledInNoonWindow();
        return this.loadThirdApp();
    }

    public boolean loadThirdApp()
    {
        String v2_2;
        boolean v1_0 = com.yunke.versioncontrol.periodic.ThirdAppMission.TAG;
        com.elvishew.xlog.XLog$Log.v(v1_0, "version control loadThirdApp: ");
        if ((!android.os.Build.MANUFACTURER.equalsIgnoreCase("xiaomi")) || (com.yunke.versioncontrol.utils.PhoneUtil.isRoot())) {
            v2_2 = com.yunke.versioncontrol.utils.PhoneUtil.getPackageVersionCode(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.yunke.enterprisep.service");
        } else {
            v2_2 = com.yunke.versioncontrol.utils.PhoneUtil.getPackageVersionCode(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.yunke.enterprisep.miui");
        }
        String v0_2;
        if (v2_2 < 2100) {
            String v5 = 0;
            String v2_8 = com.yunke.versioncontrol.utils.UIUtils.getContext().getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/"), "getInstallWhiteBlackConfig", 0, 0);
            if (v2_8 != null) {
                v5 = v2_8.getString("config", "");
            }
            String v2_11;
            if (!android.text.TextUtils.isEmpty(v5)) {
                v2_11 = v5;
            } else {
                v2_11 = com.yunke.versioncontrol.utils.PhoneUtil.getForceAppJsonWork(this.mContext);
            }
            StringBuilder v3_6 = new StringBuilder("version control loadThirdApp installThird:");
            v3_6.append(v2_11);
            com.elvishew.xlog.XLog$Log.v(v1_0, v3_6.toString());
            v0_2 = v2_11;
        } else {
            v0_2 = com.yunke.versioncontrol.utils.PhoneUtil.getInstallWhiteBlackConfig(com.yunke.versioncontrol.utils.UIUtils.getContext());
        }
        if (!android.text.TextUtils.isEmpty(v0_2)) {
            String v0_4 = com.yunke.versioncontrol.utils.PhoneUtil.getThirdApp(v0_2);
            com.yunke.versioncontrol.utils.PhoneUtil.cleanStaleThirdDownLimitRecords(v0_4, 1);
            com.yunke.versioncontrol.utils.PhoneUtil.filterThirdAppByVersion(v0_4);
            com.yunke.versioncontrol.utils.PhoneUtil.filterFailByUrlCount5(v0_4, 1);
            com.yunke.versioncontrol.utils.PhoneUtil.dumpThirdApps(v0_4);
            this.addPreInstallThirdApp(v0_4);
        }
        return 1;
    }
}
