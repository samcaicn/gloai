package com.yunke.versioncontrol.manager;
public class VersionManager {
    private static final String TAG = "VersionManager";
    public static final int VERSION_EQUAL = 3;
    public static final int VERSION_NEW = 1;
    public static final int VERSION_OLD = 0;
    public static final int VERSION_UNKONW = 2;
    public static final int VERSION_UN_INSTALL = 255;
    public static java.util.List blackWhiteList;
    public static int blackWhiteType;
    public static java.util.concurrent.ConcurrentHashMap mInstalledApkVersinCodeMap;
    public static java.util.concurrent.ConcurrentHashMap mServerApkVersionMap;

    static VersionManager()
    {
        com.yunke.versioncontrol.manager.VersionManager.mInstalledApkVersinCodeMap = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.versioncontrol.manager.VersionManager.mServerApkVersionMap = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.versioncontrol.manager.VersionManager.blackWhiteType = -1;
        com.yunke.versioncontrol.manager.VersionManager.blackWhiteList = 0;
        return;
    }

    public VersionManager()
    {
        return;
    }

    public static synthetic String access$000()
    {
        return com.yunke.versioncontrol.manager.VersionManager.TAG;
    }

    public static int compareVersionToInstalledAk(com.yunke.versioncontrol.model.DownloadInfo p5)
    {
        if (p5 != 0) {
            com.yunke.versioncontrol.model.InstalledApkInfo v0_2 = ((com.yunke.versioncontrol.model.InstalledApkInfo) com.yunke.versioncontrol.manager.VersionManager.mInstalledApkVersinCodeMap.get(p5.pkg));
            if (v0_2 != null) {
                long v1_1 = p5.versionCode;
                long v3 = v0_2.versionCode;
                if (v1_1 <= v3) {
                    if (v1_1 != v3) {
                        return 1;
                    } else {
                        return 3;
                    }
                } else {
                    return 0;
                }
            } else {
                return -1;
            }
        } else {
            return 2;
        }
    }

    public static void getBlackWhiteTypeAndList()
    {
        java.util.List v0_3 = com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.yunke.czx");
        if ((v0_3 == null) && (!com.yunke.versioncontrol.utils.PhoneUtil.isNewXiaoMiEnterpriseService(com.yunke.versioncontrol.utils.UIUtils.getContext()))) {
            com.yunke.versioncontrol.manager.VersionManager.blackWhiteType = com.yunke.versioncontrol.utils.PhoneUtil.getBlackWhiteListTypeWork(com.yunke.versioncontrol.utils.UIUtils.getContext());
        } else {
            com.yunke.versioncontrol.manager.VersionManager.blackWhiteType = com.yunke.versioncontrol.utils.PhoneUtil.getBlackWhiteListType(com.yunke.versioncontrol.utils.UIUtils.getContext());
        }
        int v2_1 = new StringBuilder(" blackWhiteType white 1 ,black 2, now type : ");
        v2_1.append(com.yunke.versioncontrol.manager.VersionManager.blackWhiteType);
        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.manager.VersionManager.TAG, v2_1.toString());
        int v1_6 = com.yunke.versioncontrol.manager.VersionManager.blackWhiteType;
        if (v1_6 != 1) {
            if (v1_6 == 2) {
                if ((v0_3 == null) && (!com.yunke.versioncontrol.utils.PhoneUtil.isNewXiaoMiEnterpriseService(com.yunke.versioncontrol.utils.UIUtils.getContext()))) {
                    com.yunke.versioncontrol.manager.VersionManager.blackWhiteList = com.yunke.versioncontrol.utils.PhoneUtil.getBlackListWork(com.yunke.versioncontrol.utils.UIUtils.getContext());
                    return;
                } else {
                    com.yunke.versioncontrol.manager.VersionManager.blackWhiteList = com.yunke.versioncontrol.utils.PhoneUtil.getBlackList(com.yunke.versioncontrol.utils.UIUtils.getContext());
                }
            }
            return;
        } else {
            if ((v0_3 == null) && (!com.yunke.versioncontrol.utils.PhoneUtil.isNewXiaoMiEnterpriseService(com.yunke.versioncontrol.utils.UIUtils.getContext()))) {
                com.yunke.versioncontrol.manager.VersionManager.blackWhiteList = com.yunke.versioncontrol.utils.PhoneUtil.getWhiteListWork(com.yunke.versioncontrol.utils.UIUtils.getContext());
                return;
            } else {
                com.yunke.versioncontrol.manager.VersionManager.blackWhiteList = com.yunke.versioncontrol.utils.PhoneUtil.getWhiteList(com.yunke.versioncontrol.utils.UIUtils.getContext());
                return;
            }
        }
    }

    public static void loadInstalledApkVersionCode(String p8)
    {
        if (!android.text.TextUtils.isEmpty(p8)) {
            java.util.concurrent.ConcurrentHashMap v0_3 = com.yunke.versioncontrol.utils.PhoneUtil.getPackageVersionCode(com.yunke.versioncontrol.utils.UIUtils.getContext(), p8);
            String v2 = com.yunke.versioncontrol.manager.VersionManager.TAG;
            String v3_0 = new StringBuilder(" loadInstalledApkVersionCode pkg 1: ");
            v3_0.append(p8);
            v3_0.append(" versionCode : ");
            v3_0.append(v0_3);
            com.elvishew.xlog.XLog$Log.d(v2, v3_0.toString());
            if (v0_3 >= 0) {
                String v3_4 = com.yunke.versioncontrol.utils.PhoneUtil.getAppVersion(com.yunke.versioncontrol.utils.UIUtils.getContext(), p8);
                StringBuilder v5_2 = com.yunke.versioncontrol.utils.PhoneUtil.getAppIcon(com.yunke.versioncontrol.utils.UIUtils.getContext(), p8);
                String v6_1 = com.yunke.versioncontrol.utils.PhoneUtil.getAppName(com.yunke.versioncontrol.utils.UIUtils.getContext(), p8);
                com.yunke.versioncontrol.model.InstalledApkInfo v7_1 = new com.yunke.versioncontrol.model.InstalledApkInfo();
                v7_1.appName = v6_1;
                v7_1.pkg = p8;
                v7_1.versionCode = v0_3;
                v7_1.version = v3_4;
                v7_1.icon = v5_2;
                com.yunke.versioncontrol.manager.VersionManager.mInstalledApkVersinCodeMap.put(p8, v7_1);
                StringBuilder v5_5 = new StringBuilder(" loadInstalledApkVersionCode pkg 2 : ");
                v5_5.append(p8);
                v5_5.append(" versionCode : ");
                v5_5.append(v0_3);
                v5_5.append(" version:");
                v5_5.append(v3_4);
                com.elvishew.xlog.XLog$Log.d(v2, v5_5.toString());
                return;
            } else {
                com.yunke.versioncontrol.manager.VersionManager.mInstalledApkVersinCodeMap.remove(p8);
                return;
            }
        } else {
            return;
        }
    }

    public static void loadInstalledApkVersionCode(java.util.List p1)
    {
        if ((p1 != null) && (p1.size() != 0)) {
            java.util.Iterator v1_1 = p1.iterator();
            while (v1_1.hasNext()) {
                com.yunke.versioncontrol.manager.VersionManager.loadInstalledApkVersionCode(((com.yunke.versioncontrol.model.DownloadInfo) v1_1.next()).pkg);
            }
        }
        return;
    }

    public static void loadServerApkVersion(java.util.List p4)
    {
        if ((p4 != null) && (p4.size() != 0)) {
            if (com.yunke.versioncontrol.manager.VersionManager.mServerApkVersionMap == null) {
                com.yunke.versioncontrol.manager.VersionManager.mServerApkVersionMap = new java.util.concurrent.ConcurrentHashMap();
            }
            com.yunke.versioncontrol.manager.YunkeThreadManager$ThreadPool v0_6 = com.yunke.versioncontrol.manager.VersionManager.mServerApkVersionMap;
            if (v0_6 != null) {
                v0_6.clear();
            }
            com.yunke.versioncontrol.manager.YunkeThreadManager$ThreadPool v0_0 = p4.iterator();
            while (v0_0.hasNext()) {
                com.yunke.versioncontrol.manager.VersionManager$1 v1_4 = ((com.yunke.versioncontrol.model.DownloadInfo) v0_0.next());
                com.yunke.versioncontrol.manager.VersionManager.mServerApkVersionMap.put(v1_4.pkg, v1_4);
            }
            com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.manager.VersionManager$1(p4));
        }
        return;
    }
}
