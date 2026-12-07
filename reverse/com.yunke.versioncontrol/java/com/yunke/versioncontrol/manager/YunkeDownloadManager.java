package com.yunke.versioncontrol.manager;
public class YunkeDownloadManager {
    public static final int FLAG_SLIENT_SETUP = 1;
    private static final int MAX_RETRY_COUNT = 3;
    private static final int MAX_STALL_AT_SAME_POSITION = 2;
    private static final long RETRY_BASE_DELAY_MS = 2000;
    public static final int STATE_404 = 404;
    public static final int STATE_DOWNLOADING = 2;
    public static final int STATE_ERROR = 4;
    public static final int STATE_NONE = 0;
    public static final int STATE_PAUSE = 3;
    public static final int STATE_SUCCESS = 5;
    public static final int STATE_URL_NULL = 741;
    public static final int STATE_WAITING = 1;
    private static final String TAG = "YunkeDownloadManager";
    public static java.util.concurrent.ConcurrentHashMap mDownloadTaskMap;
    private static final com.yunke.versioncontrol.manager.YunkeDownloadManager sInstance;
    private static final java.util.concurrent.ScheduledExecutorService sRetryScheduler;
    public java.util.concurrent.ConcurrentHashMap mDownloadInfoMap;
    private final java.util.ArrayList mObservers;
    private final java.util.concurrent.ConcurrentHashMap mRetryCountMap;
    private final java.util.concurrent.ConcurrentHashMap mStallPositionMap;

    static YunkeDownloadManager()
    {
        com.yunke.versioncontrol.manager.YunkeDownloadManager.mDownloadTaskMap = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.versioncontrol.manager.YunkeDownloadManager.sRetryScheduler = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(new com.yunke.versioncontrol.manager.YunkeDownloadManager$1());
        com.yunke.versioncontrol.manager.YunkeDownloadManager.sInstance = new com.yunke.versioncontrol.manager.YunkeDownloadManager();
        return;
    }

    private YunkeDownloadManager()
    {
        this.mObservers = new java.util.ArrayList();
        this.mDownloadInfoMap = new java.util.concurrent.ConcurrentHashMap();
        this.mRetryCountMap = new java.util.concurrent.ConcurrentHashMap();
        this.mStallPositionMap = new java.util.concurrent.ConcurrentHashMap();
        return;
    }

    public static synthetic java.util.concurrent.ConcurrentHashMap access$000(com.yunke.versioncontrol.manager.YunkeDownloadManager p0)
    {
        return p0.mRetryCountMap;
    }

    public static synthetic void access$100(com.yunke.versioncontrol.manager.YunkeDownloadManager p0, com.yunke.versioncontrol.model.DownloadInfo p1)
    {
        p0.executeTask(p1);
        return;
    }

    private declared_synchronized void executeTask(com.yunke.versioncontrol.model.DownloadInfo p11)
    {
        try {
            com.yunke.versioncontrol.utils.FileUtils.createDir("/storage/emulated/0/backup_yunke/app");
        } catch (String v0_10) {
            try {
                com.elvishew.xlog.XLog$Log.e("YunkeDownloadManager", "Failed to create backup directories", v0_10);
            } catch (String v0_1) {
                String v11_5 = v0_1;
                throw v11_5;
            }
        } catch (String v0_6) {
            v11_5 = v0_6;
        }
        long[] v8 = new long[1];
        v8[0] = System.currentTimeMillis();
        String v0_5 = new com.yunke.versioncontrol.download.DownloadTask(p11, new com.yunke.versioncontrol.manager.YunkeDownloadManager$3(this, p11.path, p11.name, v8, p11));
        com.yunke.versioncontrol.manager.DownloadWakeLockManager.acquire(p11.pkg);
        if (!com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(v0_5)) {
            String v0_8 = new StringBuilder("executeTask submit failed: ");
            v0_8.append(p11.pkg);
            com.elvishew.xlog.XLog$Log.e("YunkeDownloadManager", v0_8.toString());
            com.yunke.versioncontrol.manager.DownloadWakeLockManager.release(p11.pkg);
            p11.currentState = 4;
            this.notifyDownloadStateChanged(p11);
        } else {
            com.yunke.versioncontrol.manager.YunkeDownloadManager.mDownloadTaskMap.put(p11.pkg, v0_5);
        }
        return;
    }

    public static com.yunke.versioncontrol.manager.YunkeDownloadManager getInstance()
    {
        return com.yunke.versioncontrol.manager.YunkeDownloadManager.sInstance;
    }

    private boolean hasStoragePermission()
    {
        try {
            Throwable v1_1 = com.yunke.versioncontrol.utils.UIUtils.getContext();
        } catch (Throwable v1_0) {
            B2.a.C(v1_0, new StringBuilder("hasStoragePermission error:"), "YunkeDownloadManager");
            return 1;
        }
        if (v1_1.getPackageManager().checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", v1_1.getPackageName()) != 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public declared_synchronized void cancelTask(com.yunke.versioncontrol.model.DownloadInfo p3)
    {
        if (p3 != null) {
            try {
                java.util.concurrent.ConcurrentHashMap v0_0 = com.yunke.versioncontrol.manager.YunkeDownloadManager.mDownloadTaskMap;
            } catch (String v3_4) {
                com.elvishew.xlog.XLog$Log.d("YunkeDownloadManager", v3_4.toString());
            } catch (String v3_2) {
                throw v3_2;
            }
            if (v0_0 != null) {
                java.util.concurrent.ConcurrentHashMap v0_4 = ((Runnable) v0_0.get(p3.pkg));
                if (v0_4 != null) {
                    com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().cancel(v0_4);
                    com.yunke.versioncontrol.net.OkHttpHelper.cancelRequestByTag(p3.url);
                    com.yunke.versioncontrol.manager.YunkeDownloadManager.mDownloadTaskMap.remove(p3.pkg);
                    com.yunke.versioncontrol.manager.DownloadWakeLockManager.release(p3.pkg);
                }
            }
        }
        return;
    }

    public void clearStallRecord(String p2)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            this.mStallPositionMap.remove(p2);
        }
        return;
    }

    public declared_synchronized void download(com.yunke.versioncontrol.model.DownloadInfo p4)
    {
        if (p4 != null) {
            try {
                if ((!com.yunke.versioncontrol.utils.PhoneUtil.isXiaomi()) || (this.hasStoragePermission())) {
                    if (!com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.manager.YunkeDownloadManager$2(this, p4))) {
                        StringBuilder v2_3 = new StringBuilder("download submit failed: ");
                        v2_3.append(p4.pkg);
                        com.elvishew.xlog.XLog$Log.e("YunkeDownloadManager", v2_3.toString());
                        p4.currentState = 4;
                        this.notifyDownloadStateChanged(p4);
                    }
                } else {
                    StringBuilder v2_5 = new StringBuilder("download skip, no storage permission: ");
                    v2_5.append(p4.pkg);
                    com.elvishew.xlog.XLog$Log.e("YunkeDownloadManager", v2_5.toString());
                    return;
                }
            } catch (String v4_1) {
                throw v4_1;
            }
        }
        return;
    }

    public com.yunke.versioncontrol.model.DownloadInfo getDownloadInfo(String p2)
    {
        if (android.text.TextUtils.isEmpty(p2)) {
            return 0;
        } else {
            return ((com.yunke.versioncontrol.model.DownloadInfo) this.mDownloadInfoMap.get(p2));
        }
    }

    public declared_synchronized void notifyDownloadProgressChanged(com.yunke.versioncontrol.model.DownloadInfo p7)
    {
        java.util.ArrayList v0 = this.mObservers;
        int v1 = v0.size();
        int v2 = 0;
        while (v2 < v1) {
            com.yunke.versioncontrol.download.DownloadObserver v3_0 = v0.get(v2);
            v2++;
            com.yunke.versioncontrol.download.DownloadObserver v3_1 = ((com.yunke.versioncontrol.download.DownloadObserver) v3_0);
            if ((!(v3_1 instanceof com.yunke.versioncontrol.widget.holder.AppHolder)) || (((com.yunke.versioncontrol.widget.holder.AppHolder) v3_1).getPkgName().equals(p7.pkg))) {
                if ((!(v3_1 instanceof com.yunke.versioncontrol.widget.holder.RecommendAppHolder)) || (((com.yunke.versioncontrol.widget.holder.RecommendAppHolder) v3_1).getPkgName().equals(p7.pkg))) {
                    v3_1.onDownloadProgressChanged(p7);
                } else {
                }
            } else {
            }
        }
        return;
    }

    public declared_synchronized void notifyDownloadStateChanged(com.yunke.versioncontrol.model.DownloadInfo p5)
    {
        java.util.ArrayList v0_0 = p5.currentState;
        if ((v0_0 == 1) || ((v0_0 == 3) || ((v0_0 == 4) || (v0_0 == 5)))) {
            com.yunke.versioncontrol.database.DBUtil.insertOrReplaceDownloadInfo(p5);
        }
        java.util.ArrayList v0_1 = this.mObservers;
        int v1_1 = v0_1.size();
        int v2 = 0;
        while (v2 < v1_1) {
            com.yunke.versioncontrol.download.DownloadObserver v3_0 = v0_1.get(v2);
            v2++;
            ((com.yunke.versioncontrol.download.DownloadObserver) v3_0).onDownloadStateChanged(p5);
        }
        return;
    }

    public declared_synchronized void pause(com.yunke.versioncontrol.model.DownloadInfo p2)
    {
        this.cancelTask(p2);
        p2.currentState = 3;
        p2.isDownloadContinue = 1;
        this.notifyDownloadStateChanged(p2);
        return;
    }

    public boolean recordAndCheckStall(String p8, long p9)
    {
        if ((!android.text.TextUtils.isEmpty(p8)) && (p9 > 0)) {
            java.util.concurrent.ConcurrentHashMap v1_1 = ((long[]) this.mStallPositionMap.get(p8));
            if ((v1_1 == null) || (v1_1[0] != p9)) {
                java.util.concurrent.ConcurrentHashMap v1_2 = this.mStallPositionMap;
                long v5_3 = new long[2];
                v5_3[0] = p9;
                v5_3[1] = 1;
                v1_2.put(p8, v5_3);
                return 0;
            } else {
                v1_1[1] = (v1_1[1] + 1);
                long v3_2 = new StringBuilder("download position stalled at ");
                v3_2.append(p9);
                v3_2.append(" count:");
                v3_2.append(v1_1[1]);
                v3_2.append(" pkg:");
                v3_2.append(p8);
                com.elvishew.xlog.XLog$Log.w("YunkeDownloadManager", v3_2.toString());
                if (v1_1[1] < 2) {
                    return 0;
                } else {
                    this.mStallPositionMap.remove(p8);
                    return 1;
                }
            }
        } else {
            this.mStallPositionMap.remove(p8);
            return 0;
        }
    }

    public declared_synchronized void registerObserver(com.yunke.versioncontrol.download.DownloadObserver p2)
    {
        try {
            if ((p2 != null) && (!this.mObservers.contains(p2))) {
                this.mObservers.add(p2);
            }
        } catch (Throwable v2_1) {
            throw v2_1;
        }
        return;
    }

    public void restDownloadStatus(com.yunke.versioncontrol.model.DownloadInfo p3, boolean p4)
    {
        com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.manager.YunkeDownloadManager$5(this, p3, p4));
        p3.currentState = 0;
        com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().notifyInstallResult(p3);
        return;
    }

    public declared_synchronized boolean scheduleRetry(com.yunke.versioncontrol.model.DownloadInfo p11)
    {
        if (p11 != null) {
            if (!android.text.TextUtils.isEmpty(p11.pkg)) {
                long v6_0 = p11.currentState;
                if (v6_0 != 3) {
                    if (v6_0 != 0) {
                        String v0_4;
                        String v0_3 = ((Integer) this.mRetryCountMap.get(p11.pkg));
                        if (v0_3 != null) {
                            v0_4 = v0_3.intValue();
                        } else {
                            v0_4 = 0;
                        }
                        if (v0_4 < 3) {
                            int v4_0 = (v0_4 + 1);
                            this.mRetryCountMap.put(p11.pkg, Integer.valueOf(v4_0));
                            long v6_5 = ((1 << v0_4) * 2000);
                            p11.currentState = 1;
                            this.notifyDownloadStateChanged(p11);
                            StringBuilder v9_1 = new StringBuilder("scheduleRetry ");
                            v9_1.append(v4_0);
                            v9_1.append("/3 pkg:");
                            v9_1.append(p11.pkg);
                            v9_1.append(" delay:");
                            v9_1.append(v6_5);
                            v9_1.append("ms");
                            com.elvishew.xlog.XLog$Log.d("YunkeDownloadManager", v9_1.toString());
                            try {
                                com.yunke.versioncontrol.manager.YunkeDownloadManager.sRetryScheduler.schedule(new com.yunke.versioncontrol.manager.YunkeDownloadManager$4(this, p11), v6_5, java.util.concurrent.TimeUnit.MILLISECONDS);
                                return 1;
                            } catch (String v11_2) {
                                StringBuilder v2_7 = new StringBuilder("scheduleRetry error:");
                                v2_7.append(v11_2.getMessage());
                                com.elvishew.xlog.XLog$Log.e("YunkeDownloadManager", v2_7.toString());
                                return 0;
                            }
                        } else {
                            StringBuilder v1_2 = new StringBuilder("scheduleRetry exhausted: ");
                            v1_2.append(p11.pkg);
                            com.elvishew.xlog.XLog$Log.d("YunkeDownloadManager", v1_2.toString());
                            return 0;
                        }
                    } else {
                    }
                }
                StringBuilder v2_9 = new StringBuilder("scheduleRetry refused, state:");
                v2_9.append(p11.currentState);
                v2_9.append(" pkg:");
                v2_9.append(p11.pkg);
                com.elvishew.xlog.XLog$Log.d("YunkeDownloadManager", v2_9.toString());
                return 0;
            } else {
            }
        }
        return 0;
    }

    public declared_synchronized void unregisterObserver(com.yunke.versioncontrol.download.DownloadObserver p2)
    {
        try {
            if ((p2 != null) && (this.mObservers.contains(p2))) {
                this.mObservers.remove(p2);
            }
        } catch (Throwable v2_1) {
            throw v2_1;
        }
        return;
    }
}
