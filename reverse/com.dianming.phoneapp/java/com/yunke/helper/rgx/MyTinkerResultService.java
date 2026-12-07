package com.yunke.helper.rgx;
public class MyTinkerResultService extends com.tencent.tinker.lib.service.AbstractResultService {
    public static final String ACTION_PATCH_RESULT = "com.yunke.helper.tinker.PATCH_RESULT";
    public static final String EXTRA_PATCH_PATH = "patch_path";
    public static final String EXTRA_PATCH_SUCCESS = "patch_success";
    public static final String EXTRA_PATCH_VERSION = "patch_version";
    private static final String TAG = "DownApkManagerService";
    private static final android.os.Handler sMainHandler;

    static MyTinkerResultService()
    {
        com.yunke.helper.rgx.MyTinkerResultService.sMainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public MyTinkerResultService()
    {
        return;
    }

    static bridge synthetic void a(com.yunke.helper.rgx.MyTinkerResultService p0)
    {
        p0.restartApp();
        return;
    }

    private void copyFile(java.io.File p4, java.io.File p5)
    {
        int v0_0 = 0;
        try {
            java.io.FileInputStream v1_1 = new java.io.FileInputStream(p4);
            try {
                int v4_1 = new java.io.FileOutputStream(p5);
                try {
                    Throwable v5_1 = new byte[4096];
                } catch (Throwable v5_2) {
                    v0_0 = v1_1;
                    try {
                        if (v0_0 != 0) {
                            v0_0.close();
                        }
                        try {
                            if (v4_1 != 0) {
                                v4_1.close();
                            }
                        } catch (java.io.IOException) {
                        }
                        throw v5_2;
                    } catch (java.io.IOException) {
                    }
                }
                while(true) {
                    int v0_1 = v1_1.read(v5_1);
                    if (v0_1 <= 0) {
                        break;
                    }
                    v4_1.write(v5_1, 0, v0_1);
                }
                v1_1.close();
                try {
                    v4_1.close();
                } catch (java.io.IOException) {
                }
                return;
            } catch (Throwable v5_2) {
                v4_1 = 0;
            }
        } catch (Throwable v5_2) {
            v4_1 = 0;
        }
    }

    private void restartApp()
    {
        try {
            com.yunke.helper.rgx.TinkerManager.getInstance().forceRestartApp(this.getApplicationContext());
            return;
        } catch (Exception v0_1) {
            v0_1.getMessage();
            return;
        }
    }

    private void updatePatchStatus(String p10, String p11, com.yunke.common.module.PatchStatus p12)
    {
        if ((p10 != null) && ((!p10.isEmpty()) && ((p11 != null) && (!p11.isEmpty())))) {
            String v10_2 = this.getApplicationContext().getPackageName();
            String v1_1 = String.valueOf(com.blankj.utilcode.util.h.E());
            com.yunke.common.module.AppApkConfigModel v3_0 = com.yunke.common.utils.b0.h("key_loaded_patches", "");
            java.util.List v4_1 = new java.util.ArrayList();
            if (!v3_0.isEmpty()) {
                v4_1 = ((java.util.List) new com.google.gson.Gson().fromJson(v3_0, new com.yunke.helper.rgx.MyTinkerResultService$1(this).getType()));
            }
            com.yunke.common.module.AppApkConfigModel v3_2 = v4_1.iterator();
            do {
                int v6 = 1;
                if (!v3_2.hasNext()) {
                    com.yunke.common.module.AppApkConfigModel v3_4 = new com.yunke.common.module.AppApkConfigModel();
                    v3_4.w(v10_2);
                    v3_4.u(v1_1);
                    v3_4.y(p11);
                    v3_4.x(p12);
                    if (p12 != com.yunke.common.module.PatchStatus.c) {
                        if (p12 != com.yunke.common.module.PatchStatus.d) {
                            v6 = 0;
                        } else {
                        }
                    }
                    v3_4.v(v6);
                    v3_4.B("");
                    v3_4.A("");
                    v4_1.add(v3_4);
                } else {
                    com.yunke.common.module.AppApkConfigModel v5_5 = ((com.yunke.common.module.AppApkConfigModel) v3_2.next());
                }
                com.yunke.common.utils.b0.s("key_loaded_patches", new com.google.gson.Gson().toJson(v4_1));
                java.util.Objects.toString(p12);
                return;
            } while(!v5_5.m().equals(v10_2));
            v5_5.x(p12);
            if (p12 != com.yunke.common.module.PatchStatus.c) {
                if (p12 != com.yunke.common.module.PatchStatus.d) {
                    v6 = 0;
                } else {
                }
            }
            v5_5.v(v6);
            com.yunke.common.utils.b0.s("key_loaded_patches", new com.google.gson.Gson().toJson(v4_1));
            java.util.Objects.toString(p12);
            return;
        }
        return;
    }

    public void onCreate()
    {
        super.onCreate();
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        return;
    }

    public void onPatchResult(com.tencent.tinker.lib.service.PatchResult p5)
    {
        if (p5 != null) {
            p5.toString();
            com.yunke.helper.rgx.MyTinkerResultService$RestartAppRunnable v0_10 = com.tencent.tinker.lib.tinker.Tinker.with(this.getApplicationContext());
            com.tencent.tinker.lib.tinker.Tinker.isTinkerInstalled();
            v0_10.isTinkerLoaded();
            com.yunke.helper.rgx.MyTinkerResultService$RestartAppRunnable v0_0 = new java.io.File(this.getApplicationContext().getFilesDir(), "patch");
            long v1_3 = new java.io.File(v0_0, "patch.apk");
            v0_0.exists();
            v1_3.exists();
            if (v1_3.exists()) {
                v1_3.length();
            }
            if (p5.isSuccess) {
                this.updatePatchStatus(p5.rawPatchFilePath, p5.patchVersion, com.yunke.common.module.PatchStatus.c);
                com.yunke.helper.rgx.MyTinkerResultService.sMainHandler.post(new com.yunke.helper.rgx.MyTinkerResultService$ToastRunnable(this.getApplicationContext(), "补丁加载成功，即将重启应用以应用补丁"));
            } else {
                com.yunke.helper.rgx.MyTinkerResultService$RestartAppRunnable v0_6 = p5.e;
                if (v0_6 != null) {
                    v0_6.getMessage();
                }
                com.yunke.helper.rgx.MyTinkerResultService$RestartAppRunnable v0_7 = p5.e;
                if (v0_7 != null) {
                    android.util.Log.getStackTraceString(v0_7);
                }
            }
            if (p5.isSuccess) {
                com.yunke.helper.rgx.MyTinkerResultService.sMainHandler.postDelayed(new com.yunke.helper.rgx.MyTinkerResultService$RestartAppRunnable(this), 3000);
            }
        }
        return;
    }
}
