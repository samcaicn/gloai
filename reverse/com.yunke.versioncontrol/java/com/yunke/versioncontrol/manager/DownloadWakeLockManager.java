package com.yunke.versioncontrol.manager;
public class DownloadWakeLockManager {
    private static final String TAG = "DownloadWakeLockManager";
    private static final String WAKE_LOCK_TAG = "yunke:versioncontrol:download";
    private static final long WAKE_LOCK_TIMEOUT_MS = 3600000;
    private static final java.util.Set sHeldPkgs;
    private static volatile android.os.PowerManager$WakeLock sWakeLock;

    static DownloadWakeLockManager()
    {
        com.yunke.versioncontrol.manager.DownloadWakeLockManager.sHeldPkgs = new java.util.HashSet();
        return;
    }

    private DownloadWakeLockManager()
    {
        return;
    }

    public static void acquire(String p4)
    {
        try {
            String v1_0 = com.yunke.versioncontrol.manager.DownloadWakeLockManager.sHeldPkgs;
        } catch (String v4_3) {
            B2.a.C(v4_3, new StringBuilder("acquire wakelock error: "), com.yunke.versioncontrol.manager.DownloadWakeLockManager.TAG);
            return;
        }
        if (p4 != null) {
            if (!v1_0.contains(p4)) {
                v1_0.add(p4);
                String v1_4 = com.yunke.versioncontrol.manager.DownloadWakeLockManager.ensureWakeLock();
                if (v1_4 != null) {
                    v1_4.acquire(3600000);
                    com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.manager.DownloadWakeLockManager.TAG, "download wakelock acquired for: ".concat(p4));
                    return;
                } else {
                    return;
                }
            } else {
            }
        }
        return;
    }

    private static android.os.PowerManager$WakeLock ensureWakeLock()
    {
        if (com.yunke.versioncontrol.manager.DownloadWakeLockManager.sWakeLock == null) {
            try {
                if (com.yunke.versioncontrol.manager.DownloadWakeLockManager.sWakeLock == null) {
                    try {
                        android.os.PowerManager$WakeLock v3_5 = com.yunke.versioncontrol.VersionApp.getContext();
                    } catch (android.os.PowerManager$WakeLock v3_4) {
                        String v5_3 = new StringBuilder("create wakelock error: ");
                        v5_3.append(v3_4.getMessage());
                        com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.manager.DownloadWakeLockManager.TAG, v5_3.toString());
                        return 0;
                    }
                    if (v3_5 != null) {
                        android.os.PowerManager$WakeLock v3_1 = ((android.os.PowerManager) v3_5.getSystemService("power"));
                        if (v3_1 != null) {
                            if (v3_1.isWakeLockLevelSupported(1)) {
                                android.os.PowerManager$WakeLock v3_2 = v3_1.newWakeLock(1, "yunke:versioncontrol:download");
                                v3_2.setReferenceCounted(1);
                                com.yunke.versioncontrol.manager.DownloadWakeLockManager.sWakeLock = v3_2;
                            } else {
                                com.elvishew.xlog.XLog$Log.w(com.yunke.versioncontrol.manager.DownloadWakeLockManager.TAG, "PARTIAL_WAKE_LOCK not supported on this device");
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                }
            } catch (String v0_4) {
                throw v0_4;
            }
        }
        return com.yunke.versioncontrol.manager.DownloadWakeLockManager.sWakeLock;
    }

    public static void release(String p4)
    {
        try {
            if ((p4 == null) || (!com.yunke.versioncontrol.manager.DownloadWakeLockManager.sHeldPkgs.remove(p4))) {
                String v2_4 = 0;
                if (v2_4 != null) {
                    android.os.PowerManager$WakeLock v1_1 = com.yunke.versioncontrol.manager.DownloadWakeLockManager.sWakeLock;
                    if (v1_1 != null) {
                        if (v1_1.isHeld()) {
                            v1_1.release();
                            StringBuilder v3_1 = new StringBuilder("download wakelock released for: ");
                            v3_1.append(p4);
                            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.manager.DownloadWakeLockManager.TAG, v3_1.toString());
                        }
                        return;
                    } else {
                    }
                }
            } else {
                v2_4 = 1;
            }
        } catch (String v4_3) {
            B2.a.C(v4_3, new StringBuilder("release wakelock error: "), com.yunke.versioncontrol.manager.DownloadWakeLockManager.TAG);
        }
        return;
    }
}
