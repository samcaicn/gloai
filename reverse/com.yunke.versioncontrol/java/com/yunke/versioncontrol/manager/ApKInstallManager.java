package com.yunke.versioncontrol.manager;
public class ApKInstallManager {
    private static final long INSTALL_RECONCILE_GRACE_MS = 120000;
    public static final int STATE_CHECK_MD5_FAIL = 101;
    public static final int STATE_CHECK_MD5_PASS = 100;
    public static final int STATE_INSTALL_COMPLETE = 103;
    public static final int STATE_INSTALL_ERROR = 104;
    public static final int STATE_INSTALL_PROGRESS = 102;
    public static final int STATE_SIGNATURES_FAIL = 106;
    public static final int STATE_SIGNATURES_PASS = 105;
    private static final String TAG = "ApKInstallManager";
    public static final int TYPTE_UPDATE_INSTALL = 0;
    public static final int TYPTE_UPDATE_REPLACE = 1;
    public static final int TYPTE_UPDATE_UNINSTALL_INSTALL = 10;
    private static com.yunke.versioncontrol.manager.ApKInstallManager mInstance;
    private final com.yunke.versioncontrol.install.InstallApkObserver mInstallApkObserver;
    private final java.util.ArrayList mInstallStateObserver;
    private final java.util.concurrent.ConcurrentHashMap mInstallSubmitElapsedMap;
    private final java.util.concurrent.atomic.AtomicBoolean mReconcileRunning;
    private final com.yunke.versioncontrol.install.UninstallPkgObserver mUninstallPkgObserver;

    private ApKInstallManager()
    {
        this.mInstallStateObserver = new java.util.ArrayList();
        this.mInstallSubmitElapsedMap = new java.util.concurrent.ConcurrentHashMap();
        this.mReconcileRunning = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.mInstallApkObserver = new com.yunke.versioncontrol.install.InstallApkObserver();
        this.mUninstallPkgObserver = new com.yunke.versioncontrol.install.UninstallPkgObserver();
        return;
    }

    public static synthetic String access$000()
    {
        return com.yunke.versioncontrol.manager.ApKInstallManager.TAG;
    }

    public static synthetic void access$100(com.yunke.versioncontrol.manager.ApKInstallManager p0, com.yunke.versioncontrol.model.DownloadInfo p1)
    {
        p0.installByUpdateType(p1);
        return;
    }

    public static synthetic com.yunke.versioncontrol.install.InstallApkObserver access$200(com.yunke.versioncontrol.manager.ApKInstallManager p0)
    {
        return p0.mInstallApkObserver;
    }

    public static com.yunke.versioncontrol.manager.ApKInstallManager getInstance()
    {
        if (com.yunke.versioncontrol.manager.ApKInstallManager.mInstance == null) {
            if (com.yunke.versioncontrol.manager.ApKInstallManager.mInstance == null) {
                com.yunke.versioncontrol.manager.ApKInstallManager.mInstance = new com.yunke.versioncontrol.manager.ApKInstallManager();
            }
        }
        return com.yunke.versioncontrol.manager.ApKInstallManager.mInstance;
    }

    private void installByUpdateType(com.yunke.versioncontrol.model.DownloadInfo p4)
    {
        if (p4 != null) {
            String v0_0 = com.yunke.versioncontrol.manager.ApKInstallManager.TAG;
            String v1_8 = new StringBuilder("installByUpdateType downloadInfo.update : ");
            v1_8.append(p4.pkg);
            v1_8.append(" : ");
            v1_8.append(p4.update);
            com.elvishew.xlog.XLog$Log.e(v0_0, v1_8.toString());
            String v1_1 = p4.update;
            if ((v1_1 == null) || ((v1_1 == 1) || (v1_1 == 2))) {
                this.installApk(p4);
                return;
            } else {
                if (v1_1 == 10) {
                    if (!com.yunke.versioncontrol.utils.PhoneUtil.isPkgInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), p4.pkg)) {
                        String v1_6 = new StringBuilder("没有安装过，直接安装：");
                        v1_6.append(p4.pkg);
                        com.elvishew.xlog.XLog$Log.d(v0_0, v1_6.toString());
                        this.installApk(p4);
                        return;
                    } else {
                        this.unInstallPackage(p4);
                        return;
                    }
                } else {
                    return;
                }
            }
        } else {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.manager.ApKInstallManager.TAG, "installByUpdateType downloadIno is null");
            return;
        }
    }

    private void oldInstallPackage(String p6)
    {
        try {
            String v1_5 = com.miui.enterprise.sdk.ApplicationManager.getDeclaredMethod("getInstance", 0).invoke(0, 0);
            Throwable v6_1 = new Object[] {p6, Integer.valueOf(4194306), new com.yunke.versioncontrol.manager.ApKInstallManager$3(this)});
            String v0_1 = com.miui.enterprise.sdk.ApplicationManager.getDeclaredMethod("installPackage", new Class[] {String, Integer.TYPE, android.content.pm.IPackageInstallObserver2}));
            v0_1.setAccessible(1);
            v0_1.invoke(v1_5, v6_1);
            return;
        } catch (Throwable v6_2) {
            String v1_2 = new StringBuilder("oldInstallPackage catch >");
            v1_2.append(v6_2);
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.manager.ApKInstallManager.TAG, v1_2.toString(), v6_2);
            return;
        }
    }

    private void recordInstallSubmit(String p4)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            this.mInstallSubmitElapsedMap.put(p4, Long.valueOf(android.os.SystemClock.elapsedRealtime()));
        }
        return;
    }

    private void unInstallPackage(com.yunke.versioncontrol.model.DownloadInfo p4)
    {
        if (p4 != null) {
            if (!android.text.TextUtils.isEmpty(p4.pkg)) {
                p4.currentState = 102;
                com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().notifyInstallResult(p4);
                String v1_1 = new StringBuilder("version control AppInstallManager : uninstall apk =");
                v1_1.append(p4.toString());
                com.elvishew.xlog.XLog$Log.v(com.yunke.versioncontrol.manager.ApKInstallManager.TAG, v1_1.toString());
                this.recordInstallSubmit(p4.pkg);
                com.yunke.versioncontrol.utils.PhoneUtil.deletePackage(p4.pkg);
                return;
            } else {
                com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.manager.ApKInstallManager.TAG, "version control AppInstallManager.unInstallPackage  invalid pkg.");
                return;
            }
        } else {
            return;
        }
    }

    private void waitForUninstall(String p3, long p4)
    {
        String v0_1 = (System.currentTimeMillis() + p4);
        while (System.currentTimeMillis() < v0_1) {
            if (com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), p3)) {
                try {
                    Thread.sleep(500);
                } catch (InterruptedException) {
                    Thread.currentThread().interrupt();
                    return;
                }
            } else {
                return;
            }
        }
        StringBuilder v5_0 = new StringBuilder("waitForUninstall timeout for pkg: ");
        v5_0.append(p3);
        com.elvishew.xlog.XLog$Log.w(com.yunke.versioncontrol.manager.ApKInstallManager.TAG, v5_0.toString());
        return;
    }

    public declared_synchronized void checkMD5Apk(com.yunke.versioncontrol.model.DownloadInfo p3)
    {
        com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.manager.ApKInstallManager$1(this, p3));
        return;
    }

    public void installApk(com.yunke.versioncontrol.model.DownloadInfo p8)
    {
        if (p8 != null) {
            StringBuilder v0_3;
            StringBuilder v0_0 = p8.path;
            if ((v0_0 == null) || (p8.name == null)) {
                v0_3 = 0;
            } else {
                v0_3 = v0_0.concat(java.io.File.separator).concat(p8.name);
            }
            boolean v1_1 = com.yunke.versioncontrol.manager.ApKInstallManager.TAG;
            String v2_3 = new StringBuilder("version control apkPath:");
            v2_3.append(v0_3);
            com.elvishew.xlog.XLog$Log.e(v1_1, v2_3.toString());
            if (!android.text.TextUtils.isEmpty(v0_3)) {
                if (!android.text.TextUtils.isEmpty(p8.pkg)) {
                    String v2_9 = com.yunke.versioncontrol.utils.FileUtils.getApkPackageName(v0_3, com.yunke.versioncontrol.utils.UIUtils.getContext());
                    String v3_4 = B2.a.q("version control AppInstallManager apkPackageName:", v2_9, ", downloadInfo.pkg:");
                    v3_4.append(p8.pkg);
                    com.elvishew.xlog.XLog$Log.v(v1_1, v3_4.toString());
                    if (!android.text.TextUtils.isEmpty(v2_9)) {
                        if (v2_9.equals(p8.pkg)) {
                            if ((p8.pkg.equals("com.android.dialer")) && (com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.yunke.dialer"))) {
                                this.unInstallPackage("com.yunke.dialer");
                                com.elvishew.xlog.XLog$Log.v(v1_1, "unInstallPackage :com.yunke.dialer");
                                this.waitForUninstall("com.yunke.dialer", 15000);
                            }
                            if ((p8.pkg.equals("com.yunke.dialer")) && (com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.android.dialer"))) {
                                this.unInstallPackage("com.android.dialer");
                                com.elvishew.xlog.XLog$Log.v(v1_1, "unInstallPackage :com.android.dialer");
                                this.waitForUninstall("com.android.dialer", 15000);
                            }
                            p8.currentState = 102;
                            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().notifyInstallResult(p8);
                            String v2_23 = new StringBuilder("version control AppInstallManager : install apk =");
                            v2_23.append(p8);
                            com.elvishew.xlog.XLog$Log.v(v1_1, v2_23.toString());
                            this.recordInstallSubmit(p8.pkg);
                            if (!com.yunke.versioncontrol.utils.PhoneUtil.isRoot()) {
                                if (!com.yunke.versioncontrol.utils.PhoneUtil.isXiaomi()) {
                                    com.yunke.versioncontrol.utils.PhoneUtil.installPackageVO(p8, v0_3);
                                    return;
                                } else {
                                    this.installPackage(v0_3);
                                    return;
                                }
                            } else {
                                com.yunke.versioncontrol.utils.PhoneUtil.installPackageRoot(com.yunke.versioncontrol.utils.UIUtils.getContext(), p8, v0_3);
                                return;
                            }
                        } else {
                            com.yunke.versioncontrol.download.DownUtil.markFailCountExhausted(p8);
                            com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().restDownloadStatus(p8, 0);
                            StringBuilder v0_4 = new StringBuilder("pkg mismatch(apk:");
                            v0_4.append(v2_9);
                            v0_4.append(" config:");
                            v0_4.append(p8.pkg);
                            v0_4.append("), mark down limit exhausted");
                            com.elvishew.xlog.XLog$Log.e(v1_1, v0_4.toString());
                            return;
                        }
                    } else {
                        com.yunke.versioncontrol.download.DownUtil.increaseFailCount(p8);
                        com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().restDownloadStatus(p8, 1);
                        com.elvishew.xlog.XLog$Log.e(v1_1, "version control AppInstallManager apkPackageName null");
                        return;
                    }
                } else {
                    com.elvishew.xlog.XLog$Log.e(v1_1, "version control AppInstallManager.uiInstallPkg: invalid pkg.");
                    return;
                }
            } else {
                com.elvishew.xlog.XLog$Log.e(v1_1, "version control AppInstallManager.uiInstallPkg: invalid install pkg name.");
                return;
            }
        } else {
            return;
        }
    }

    public void installPackage(String p5)
    {
        if (android.os.Build$VERSION.SDK_INT < 31) {
            this.oldInstallPackage(p5);
            return;
        } else {
            com.miui.enterprise.sdk.ApplicationManager.getInstance().installPackage(p5, 4194434, new com.yunke.versioncontrol.manager.ApKInstallManager$2(this), 0);
            return;
        }
    }

    public declared_synchronized void notifyInstallResult(com.yunke.versioncontrol.model.DownloadInfo p5)
    {
        com.yunke.versioncontrol.database.DBUtil.insertOrReplaceDownloadInfo(p5);
        java.util.ArrayList v0_0 = p5.currentState;
        if ((v0_0 == 103) || (v0_0 == 104)) {
            this.mInstallSubmitElapsedMap.remove(p5.pkg);
        }
        java.util.ArrayList v0_2 = this.mInstallStateObserver;
        int v1_0 = v0_2.size();
        int v2 = 0;
        while (v2 < v1_0) {
            com.yunke.versioncontrol.install.InstallStateObserver v3_0 = v0_2.get(v2);
            v2++;
            ((com.yunke.versioncontrol.install.InstallStateObserver) v3_0).onInstallResult(p5);
        }
        return;
    }

    public void onPackageDeleted(String p4)
    {
        try {
            this.mUninstallPkgObserver.packageDeleted(p4, 1);
            return;
        } catch (String v4_3) {
            StringBuilder v1_2 = new StringBuilder("onPackageDeleted  exception :");
            v1_2.append(v4_3.getMessage());
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.manager.ApKInstallManager.TAG, v1_2.toString());
            return;
        }
    }

    public void onPackageInstalled(String p5)
    {
        this.mInstallApkObserver.onPackageInstalled(p5, 1, "", 0);
        return;
    }

    public void reconcileStuckInstallStates()
    {
        if (this.mReconcileRunning.compareAndSet(0, 1)) {
            java.util.Iterator v0_9 = com.yunke.versioncontrol.database.DBUtil.query(com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWNLOADINFO);
            if (v0_9 != null) {
                if (!v0_9.isEmpty()) {
                    java.util.Iterator v0_6 = v0_9.values().iterator();
                    while (v0_6.hasNext()) {
                        com.yunke.versioncontrol.model.DownloadInfo v1_5 = ((com.yunke.versioncontrol.model.DownloadInfo) v0_6.next());
                        if ((v1_5 != null) && (!android.text.TextUtils.isEmpty(v1_5.pkg))) {
                            if (v1_5.currentState == 102) {
                                java.util.concurrent.ConcurrentHashMap v3_7 = ((com.yunke.versioncontrol.model.DownloadInfo) com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().mDownloadInfoMap.get(v1_5.pkg));
                                if ((v3_7 == null) || (v3_7.currentState == 102)) {
                                    java.util.concurrent.ConcurrentHashMap v3_11 = ((Long) this.mInstallSubmitElapsedMap.get(v1_5.pkg));
                                    if ((v3_11 == null) || ((android.os.SystemClock.elapsedRealtime() - v3_11.longValue()) >= 120000)) {
                                        java.util.concurrent.ConcurrentHashMap v3_14 = com.yunke.versioncontrol.utils.PhoneUtil.getPackageVersionCode(com.yunke.versioncontrol.utils.UIUtils.getContext(), v1_5.pkg);
                                        if (v3_14 != v1_5.versionCode) {
                                            StringBuilder v6_3 = new StringBuilder();
                                            v6_3.append("reconcile stuck install -> NONE (install request lost): ");
                                            v6_3.append(v1_5.pkg);
                                            v6_3.append(", installed versionCode:");
                                            v6_3.append(v3_14);
                                            com.elvishew.xlog.XLog$Log.w(com.yunke.versioncontrol.manager.ApKInstallManager.TAG, v6_3.toString());
                                            v1_5.currentState = 0;
                                        } else {
                                            String v4_7 = new StringBuilder();
                                            v4_7.append("reconcile stuck install -> COMPLETE (broadcast missed): ");
                                            v4_7.append(v1_5.pkg);
                                            com.elvishew.xlog.XLog$Log.w(com.yunke.versioncontrol.manager.ApKInstallManager.TAG, v4_7.toString());
                                            v1_5.currentState = 103;
                                        }
                                        com.yunke.versioncontrol.manager.VersionManager.loadInstalledApkVersionCode(v1_5.pkg);
                                        com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().mDownloadInfoMap.put(v1_5.pkg, v1_5);
                                        this.notifyInstallResult(v1_5);
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                            }
                        }
                    }
                } else {
                }
            }
            this.mReconcileRunning.set(0);
            return;
        }
        return;
    }

    public declared_synchronized void registerObserver(com.yunke.versioncontrol.install.InstallStateObserver p2)
    {
        try {
            if ((p2 != null) && (!this.mInstallStateObserver.contains(p2))) {
                this.mInstallStateObserver.add(p2);
            }
        } catch (Throwable v2_1) {
            throw v2_1;
        }
        return;
    }

    public void unInstallPackage(String p2)
    {
        if (p2 != null) {
            if (!android.text.TextUtils.isEmpty(p2)) {
                com.yunke.versioncontrol.utils.PhoneUtil.deletePackage(p2);
                return;
            } else {
                com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.manager.ApKInstallManager.TAG, "version control AppInstallManager.unInstallPackage  invalid pkg.");
                return;
            }
        } else {
            return;
        }
    }

    public void unInstallPackageSync(String p4, long p5)
    {
        String v0 = com.yunke.versioncontrol.manager.ApKInstallManager.TAG;
        String v1_1 = new StringBuilder("unInstallPackageSync start uninstall pkg: ");
        v1_1.append(p4);
        com.elvishew.xlog.XLog$Log.i(v0, v1_1.toString());
        this.unInstallPackage(p4);
        this.waitForUninstall(p4, p5);
        if (!com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), p4)) {
            StringBuilder v5_4 = new StringBuilder("unInstallPackageSync uninstall success, pkg: ");
            v5_4.append(p4);
            com.elvishew.xlog.XLog$Log.i(v0, v5_4.toString());
            return;
        } else {
            StringBuilder v5_6 = new StringBuilder("unInstallPackageSync uninstall failed (still installed), pkg: ");
            v5_6.append(p4);
            com.elvishew.xlog.XLog$Log.w(v0, v5_6.toString());
            return;
        }
    }

    public declared_synchronized void unregisterObserver(com.yunke.versioncontrol.install.InstallStateObserver p2)
    {
        try {
            if ((p2 != null) && (this.mInstallStateObserver.contains(p2))) {
                this.mInstallStateObserver.remove(p2);
            }
        } catch (Throwable v2_1) {
            throw v2_1;
        }
        return;
    }
}
