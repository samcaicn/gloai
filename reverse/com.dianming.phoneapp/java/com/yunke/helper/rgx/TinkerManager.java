package com.yunke.helper.rgx;
public class TinkerManager {
    private static volatile com.yunke.helper.rgx.TinkerManager INSTANCE = None;
    private static final String TAG = "TinkerManager";
    private static final java.util.concurrent.ExecutorService executor;
    private boolean isInstalled;

    static TinkerManager()
    {
        com.yunke.helper.rgx.TinkerManager.executor = java.util.concurrent.Executors.newSingleThreadExecutor();
        return;
    }

    private TinkerManager()
    {
        this.isInstalled = 0;
        if (com.yunke.helper.rgx.TinkerManager.INSTANCE != null) {
            throw new RuntimeException("请使用getInstance()获取单例");
        } else {
            return;
        }
    }

    static bridge synthetic boolean a(com.yunke.helper.rgx.TinkerManager p0)
    {
        return p0.isInstalled;
    }

    private boolean checkIfFromPatchRestart(android.content.Context p3)
    {
        try {
            boolean v3_5 = p3.getPackageManager().getLaunchIntentForPackage(p3.getPackageName());
        } catch (boolean v3_1) {
            v3_1.getMessage();
            return 0;
        }
        if ((!v3_5) || (v3_5.getExtras() == null)) {
            return 0;
        } else {
            return v3_5.getExtras().getBoolean("tinker_patch_restart", 0);
        }
    }

    public static com.yunke.helper.rgx.TinkerManager getInstance()
    {
        if (com.yunke.helper.rgx.TinkerManager.INSTANCE == null) {
            if (com.yunke.helper.rgx.TinkerManager.INSTANCE == null) {
                com.yunke.helper.rgx.TinkerManager.INSTANCE = new com.yunke.helper.rgx.TinkerManager();
            }
        }
        return com.yunke.helper.rgx.TinkerManager.INSTANCE;
    }

    public void cleanPatch(android.content.Context p3)
    {
        com.yunke.helper.rgx.TinkerManager.executor.execute(new com.yunke.helper.rgx.TinkerManager$4(this, p3));
        return;
    }

    public void cleanPatchAndForceRestartApp()
    {
        com.yunke.helper.rgx.TinkerManager.executor.execute(new com.yunke.helper.rgx.TinkerManager$5(this));
        return;
    }

    public void forceRestartApp(android.content.Context p2)
    {
        this.forceRestartApp(p2, 0);
        return;
    }

    public void forceRestartApp(android.content.Context p6, boolean p7)
    {
        long v0_3 = p6.getPackageManager().getLaunchIntentForPackage(p6.getPackageName());
        if (v0_3 == 0) {
            new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.helper.rgx.TinkerManager$2(this), 1500);
            return;
        } else {
            v0_3.addFlags(268468224);
            v0_3.putExtra("tinker_patch_restart", 1);
            long v0_1 = android.app.PendingIntent.getActivity(p6, ((int) System.currentTimeMillis()), v0_3, 201326592);
            if (p7 == 0) {
                this.updatePatchStatusToActivated(p6);
            }
            ((android.app.AlarmManager) p6.getSystemService("alarm")).setExactAndAllowWhileIdle(0, (System.currentTimeMillis() + 3000), v0_1);
        }
    }

    public String getPatchInfo(android.content.Context p11)
    {
        try {
            if (this.isInstalled) {
                if (com.tencent.tinker.lib.tinker.Tinker.isTinkerInstalled()) {
                    int v3_4;
                    StringBuilder v0_5 = com.tencent.tinker.lib.tinker.Tinker.with(p11);
                    String v1_1 = v0_5.isTinkerLoaded();
                    com.tencent.tinker.lib.tinker.TinkerLoadResult v2 = v0_5.getTinkerLoadResultIfPresent();
                    java.io.File v4_2 = new java.io.File(new java.io.File(p11.getFilesDir(), "patch"), "patch.apk");
                    if ((!v4_2.exists()) || (v4_2.length() <= 0)) {
                        v3_4 = 0;
                    } else {
                        v3_4 = 1;
                    }
                    if ((v3_4 == 0) || (v1_1 != null)) {
                        if ((v1_1 == null) || (v2 == null)) {
                            if (v1_1 == null) {
                                if (v2 == null) {
                                    if (v3_4 == 0) {
                                        return "未加载补丁";
                                    } else {
                                        return "补丁文件已存在但未加载，可能需要重启应用";
                                    }
                                } else {
                                    return "补丁信息存在但未激活，需要重启应用";
                                }
                            } else {
                                return "补丁已标记为加载但尚未完全应用";
                            }
                        } else {
                            StringBuilder v0_7 = new StringBuilder();
                            v0_7.append("补丁已加载 [版本: ");
                            v0_7.append("未知版本");
                            v0_7.append("]");
                            return v0_7.toString();
                        }
                    } else {
                        try {
                            reflect.Field v6_2 = v0_5.getClass().getDeclaredField("isTinkerLoaded");
                            v6_2.setAccessible(1);
                            v6_2.set(v0_5, Boolean.TRUE);
                        } catch (StringBuilder v0_3) {
                            v0_3.getMessage();
                            try {
                                com.tencent.tinker.lib.tinker.TinkerInstaller.onReceiveUpgradePatch(p11, v4_2.getAbsolutePath());
                                return "已重新发送加载补丁命令，请重启应用";
                            } catch (String v11_2) {
                                v11_2.getMessage();
                            }
                        }
                        if (!v0_5.isTinkerLoaded()) {
                        } else {
                            return "补丁已通过修复方式加载";
                        }
                    }
                } else {
                }
            }
        } catch (String v11_11) {
            v11_11.getMessage();
            StringBuilder v0_9 = new StringBuilder();
            v0_9.append("获取补丁信息失败: ");
            v0_9.append(v11_11.getMessage());
            return v0_9.toString();
        }
        return "Tinker未安装";
    }

    public void installTinker(com.tencent.tinker.entry.DefaultApplicationLike p8)
    {
        if (!this.isInstalled) {
            try {
                com.tencent.tinker.lib.tinker.TinkerInstaller.install(p8, new com.tencent.tinker.lib.reporter.DefaultLoadReporter(p8.getApplication()), new com.tencent.tinker.lib.reporter.DefaultPatchReporter(p8.getApplication()), new com.tencent.tinker.lib.listener.DefaultPatchListener(p8.getApplication()), com.yunke.helper.rgx.MyTinkerResultService, new com.tencent.tinker.lib.patch.UpgradePatch());
                this.isInstalled = 1;
                this.tryFixTinkerPatch(p8.getApplication());
                return;
            } catch (Exception v0_3) {
                v0_3.getMessage();
                return;
            }
        } else {
            return;
        }
    }

    public boolean isPatchLoaded(android.content.Context p3)
    {
        try {
            if ((!this.isInstalled) || ((!com.tencent.tinker.lib.tinker.Tinker.isTinkerInstalled()) || (!com.tencent.tinker.lib.tinker.Tinker.with(p3).isTinkerLoaded()))) {
                return 0;
            } else {
                return 1;
            }
        } catch (int v3_4) {
            v3_4.getMessage();
            return 0;
        }
    }

    public void loadPatch(android.content.Context p2, String p3)
    {
        try {
            if (com.tencent.tinker.lib.tinker.Tinker.isTinkerInstalled()) {
                if (new java.io.File(p3).exists()) {
                    com.tencent.tinker.lib.tinker.TinkerInstaller.onReceiveUpgradePatch(p2, p3);
                    return;
                } else {
                    return;
                }
            } else {
                return;
            }
        } catch (Exception v2_1) {
            v2_1.getMessage();
            return;
        }
    }

    public void tryFixTinkerPatch(android.content.Context p6)
    {
        try {
            if (com.tencent.tinker.lib.tinker.Tinker.isTinkerInstalled()) {
                com.tencent.tinker.lib.tinker.Tinker v0_1 = com.tencent.tinker.lib.tinker.Tinker.with(p6);
                android.os.Handler v1_5 = v0_1.isTinkerLoaded();
                long v3_1 = new java.io.File(new java.io.File(p6.getFilesDir(), "patch"), "patch.apk");
                v3_1.getAbsolutePath();
                v3_1.exists();
                com.yunke.helper.rgx.TinkerManager$1 v2_1 = this.checkIfFromPatchRestart(p6);
                if ((v3_1.exists()) && (v1_5 == null)) {
                    try {
                        android.os.Handler v1_1 = v0_1.getClass().getDeclaredField("isTinkerLoaded");
                        v1_1.setAccessible(1);
                        v1_1.set(v0_1, Boolean.TRUE);
                        v0_1.isTinkerLoaded();
                    } catch (android.os.Handler v1_2) {
                        v1_2.getMessage();
                    }
                    if (v2_1 != null) {
                        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.helper.rgx.TinkerManager$1(this, p6, v3_1, v0_1), 3000);
                    }
                }
            } else {
                return;
            }
        } catch (Exception v6_1) {
            v6_1.getMessage();
        }
        return;
    }

    public void updatePatchStatusToActivated(android.content.Context p7)
    {
        String v0_4 = com.yunke.common.utils.b0.h("key_loaded_patches", "");
        if (!v0_4.isEmpty()) {
            String v0_2 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_4, new com.yunke.helper.rgx.TinkerManager$3(this).getType()));
            com.google.gson.Gson v1_1 = v0_2.iterator();
            int v2_2 = 0;
            while (v1_1.hasNext()) {
                com.yunke.common.module.AppApkConfigModel v3_2 = ((com.yunke.common.module.AppApkConfigModel) v1_1.next());
                if (v3_2.n() == com.yunke.common.module.PatchStatus.c) {
                    v3_2.x(com.yunke.common.module.PatchStatus.d);
                    v2_2 = 1;
                    v3_2.v(1);
                }
            }
            if (v2_2 == 0) {
                return;
            } else {
                com.yunke.common.utils.b0.s("key_loaded_patches", new com.google.gson.Gson().toJson(v0_2));
                return;
            }
        } else {
            return;
        }
    }
}
