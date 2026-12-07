package com.yunke.helper.rgx;
public class DownApkManagerService extends android.app.IntentService {
    private static final String ACTION_DOWNLOAD_PATCH = "com.yunke.helper.rgx.action.DOWNLOAD_PATCH";
    private static final String EXTRA_PATCH_INFO = "com.yunke.helper.rgx.extra.PATCH_INFO";
    public static final String KEY_LOADED_PATCHES = "key_loaded_patches";
    private static final int MAX_RETRY_COUNT = 3;
    private static final String PATCH_FOLDER = "rgx";
    private static final String TAG = "DownApkManagerService";
    private static final java.util.Map callbackMap;
    private static final java.util.concurrent.ExecutorService threadPool;
    private com.yunke.helper.rgx.DownApkManagerService$DownloadService downloadService;
    private retrofit2.Retrofit retrofit;

    static DownApkManagerService()
    {
        com.yunke.helper.rgx.DownApkManagerService.threadPool = java.util.concurrent.Executors.newCachedThreadPool();
        com.yunke.helper.rgx.DownApkManagerService.callbackMap = new java.util.concurrent.ConcurrentHashMap();
        return;
    }

    public DownApkManagerService()
    {
        super("DownApkManagerService");
        return;
    }

    static bridge synthetic void a(com.yunke.helper.rgx.DownApkManagerService p0, String p1, java.io.File p2, String p3, com.yunke.common.module.AppApkConfigModel p4, String p5, int p6)
    {
        p0.downloadFile(p1, p2, p3, p4, p5, p6);
        return;
    }

    static bridge synthetic String b(com.yunke.helper.rgx.DownApkManagerService p0, java.io.File p1)
    {
        return p0.getFileMd5(p1);
    }

    static bridge synthetic void c(com.yunke.helper.rgx.DownApkManagerService p0, String p1, com.yunke.common.module.AppApkConfigModel p2, String p3)
    {
        p0.loadPatch(p1, p2, p3);
        return;
    }

    private void checkPatchLoadStatusLater(String p2, com.yunke.common.module.AppApkConfigModel p3, String p4)
    {
        new java.util.concurrent.atomic.AtomicInteger(0);
        com.yunke.helper.rgx.DownApkManagerService.threadPool.execute(new com.yunke.helper.rgx.DownApkManagerService$2(this, p3, p4));
        return;
    }

    static bridge synthetic void d(com.yunke.helper.rgx.DownApkManagerService p0, String p1, String p2)
    {
        p0.notifyError(p1, p2);
        return;
    }

    private void downloadFile(String p10, java.io.File p11, String p12, com.yunke.common.module.AppApkConfigModel p13, String p14, int p15)
    {
        if (p15 < 3) {
            this.initRetrofit();
            this.downloadService.downloadFile(p10).enqueue(new com.yunke.helper.rgx.DownApkManagerService$3(this, p11, p12, p13, p14, p10, p15));
            return;
        } else {
            this.notifyError("下载失败，已达到最大重试次数", p14);
            return;
        }
    }

    static bridge synthetic void e(com.yunke.helper.rgx.DownApkManagerService p0, com.yunke.common.module.AppApkConfigModel p1, String p2)
    {
        p0.notifySuccess(p1, p2);
        return;
    }

    static bridge synthetic void f(com.yunke.helper.rgx.DownApkManagerService p0, com.yunke.common.module.AppApkConfigModel p1)
    {
        p0.saveLoadedPatchInfo(p1);
        return;
    }

    static bridge synthetic boolean g(com.yunke.helper.rgx.DownApkManagerService p0, okhttp3.ResponseBody p1, java.io.File p2)
    {
        return p0.writeResponseBodyToDisk(p1, p2);
    }

    private String getFileMd5(java.io.File p3)
    {
        try {
            if (p3.exists()) {
                if (p3.isFile()) {
                    return com.blankj.utilcode.util.f0.X(com.blankj.utilcode.util.g0.e(p3));
                } else {
                }
            }
        } catch (String v3_2) {
            v3_2.getMessage();
            return "";
        }
        return "";
    }

    private java.util.List getLoadedPatches()
    {
        java.util.ArrayList v0_10 = com.yunke.common.utils.b0.h("key_loaded_patches", "");
        if (!android.text.TextUtils.isEmpty(v0_10)) {
            java.util.ArrayList v0_2 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_10, new com.yunke.helper.rgx.DownApkManagerService$1(this).getType()));
            if (v0_2 == null) {
                return new java.util.ArrayList();
            } else {
                return v0_2;
            }
        } else {
            return new java.util.ArrayList();
        }
    }

    private String getMaxPatchVersion(String p7, String p8)
    {
        String v1_1 = this.getLoadedPatches();
        com.yunke.common.module.AppApkConfigModel v2_4 = new java.util.ArrayList();
        String v1_2 = v1_1.iterator();
        while (v1_2.hasNext()) {
            int v3_3 = ((com.yunke.common.module.AppApkConfigModel) v1_2.next());
            if ((v3_3.m().equals(p7)) && (v3_3.l().equals(p8))) {
                if (v3_3.n() != com.yunke.common.module.PatchStatus.d) {
                    if (v3_3.n() != com.yunke.common.module.PatchStatus.c) {
                        if (v3_3.t()) {
                            v2_4.add(v3_3);
                        }
                    } else {
                    }
                }
                v2_4.add(v3_3);
            }
        }
        if (!v2_4.isEmpty()) {
            java.util.Iterator v7_2 = v2_4.iterator();
            int v8_1 = 0;
            String v1_0 = "0";
            while (v7_2.hasNext()) {
                com.yunke.common.module.AppApkConfigModel v2_2 = ((com.yunke.common.module.AppApkConfigModel) v7_2.next());
                int v3_1 = Integer.parseInt(v2_2.o());
                if (v3_1 > v8_1) {
                    try {
                        v1_0 = v2_2.o();
                    } catch (NumberFormatException) {
                    }
                    v8_1 = v3_1;
                }
            }
            return v1_0;
        } else {
            return "0";
        }
    }

    static bridge synthetic java.util.Map h()
    {
        return com.yunke.helper.rgx.DownApkManagerService.callbackMap;
    }

    private void handleDownloadPatch(com.yunke.common.module.AppApkConfigModel p11, String p12)
    {
        if (p11 != null) {
            com.yunke.util.j.a("补丁", new com.google.gson.Gson().toJson(p11));
            String v1_40 = com.blankj.utilcode.util.h.n();
            String v2_1 = String.valueOf(com.blankj.utilcode.util.h.E());
            if (v1_40.equals(p11.m())) {
                if (v2_1.equals(p11.l())) {
                    if (!android.text.TextUtils.isEmpty(p11.r())) {
                        if (p11.s() == 1) {
                            String v1_34 = this.getMaxPatchVersion(p11.m(), p11.l());
                            p11.o();
                            if (this.isNewerPatchVersion(p11.o(), v1_34)) {
                                String v1_38 = this.getLoadedPatches().iterator();
                                while (v1_38.hasNext()) {
                                    String v2_21 = ((com.yunke.common.module.AppApkConfigModel) v1_38.next());
                                    if ((v2_21.m().equals(p11.m())) && ((v2_21.l().equals(p11.l())) && (v2_21.o().equals(p11.o())))) {
                                    }
                                    if (v2_21 != null) {
                                        String v8_4 = v2_21.n();
                                        java.util.Objects.toString(v8_4);
                                        if (v8_4 != com.yunke.common.module.PatchStatus.d) {
                                            if (v8_4 != com.yunke.common.module.PatchStatus.c) {
                                                if (v8_4 == com.yunke.common.module.PatchStatus.b) {
                                                    String v2_5 = new java.io.File(com.blankj.utilcode.util.v0.K(), "rgx");
                                                    com.yunke.common.module.AppApkConfigModel v4_3 = new StringBuilder();
                                                    v4_3.append("patch_");
                                                    v4_3.append(p11.m());
                                                    v4_3.append("_");
                                                    v4_3.append(p11.l());
                                                    v4_3.append("_");
                                                    v4_3.append(p11.o());
                                                    v4_3.append(".apk");
                                                    String v3_11 = new java.io.File(v2_5, v4_3.toString());
                                                    if (v3_11.exists()) {
                                                        String v2_6 = v3_11;
                                                        if (!p11.q().equalsIgnoreCase(this.getFileMd5(v2_6))) {
                                                            com.blankj.utilcode.util.h0.o(v2_6);
                                                            this.downloadFile(p11.r(), v2_6, p11.q(), p11, p12, 0);
                                                            return;
                                                        } else {
                                                            this.loadPatch(v2_6.getAbsolutePath(), p11, p12);
                                                            return;
                                                        }
                                                    } else {
                                                        this.downloadFile(p11.r(), v3_11, p11.q(), p11, p12, 0);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                if (!this.isNewerPatchVersion(p11.o(), v2_21.o())) {
                                                    this.notifySuccess(v2_21, p12);
                                                    return;
                                                } else {
                                                    v2_21.o();
                                                    p11.o();
                                                    String v2_9 = new java.io.File(com.blankj.utilcode.util.v0.K(), "rgx");
                                                    if (!v2_9.exists()) {
                                                        v2_9.mkdirs();
                                                    }
                                                    com.yunke.common.module.AppApkConfigModel v4_11 = new StringBuilder();
                                                    v4_11.append("patch_");
                                                    v4_11.append(p11.m());
                                                    v4_11.append("_");
                                                    v4_11.append(p11.l());
                                                    v4_11.append("_");
                                                    v4_11.append(p11.o());
                                                    v4_11.append(".apk");
                                                    this.downloadFile(p11.r(), new java.io.File(v2_9, v4_11.toString()), p11.q(), p11, p12, 0);
                                                    return;
                                                }
                                            }
                                        } else {
                                            if (!this.isNewerPatchVersion(p11.o(), v2_21.o())) {
                                                this.notifySuccess(v2_21, p12);
                                                return;
                                            } else {
                                                v2_21.o();
                                                p11.o();
                                                String v2_12 = new java.io.File(com.blankj.utilcode.util.v0.K(), "rgx");
                                                if (!v2_12.exists()) {
                                                    v2_12.mkdirs();
                                                }
                                                int v6_7 = new StringBuilder();
                                                v6_7.append("patch_");
                                                v6_7.append(p11.m());
                                                v6_7.append("_");
                                                v6_7.append(p11.l());
                                                v6_7.append("_");
                                                v6_7.append(p11.o());
                                                v6_7.append(".apk");
                                                this.downloadFile(p11.r(), new java.io.File(v2_12, v6_7.toString()), p11.q(), p11, p12, 0);
                                                return;
                                            }
                                        }
                                    }
                                    p11.r();
                                    String v2_25 = new java.io.File(com.blankj.utilcode.util.v0.K(), "rgx");
                                    if (!v2_25.exists()) {
                                        v2_25.mkdirs();
                                    }
                                    int v6_0 = new StringBuilder();
                                    v6_0.append("patch_");
                                    v6_0.append(p11.m());
                                    v6_0.append("_");
                                    v6_0.append(p11.l());
                                    v6_0.append("_");
                                    v6_0.append(p11.o());
                                    v6_0.append(".apk");
                                    String v3_4 = new java.io.File(v2_25, v6_0.toString());
                                    if (v3_4.exists()) {
                                        if (!this.getFileMd5(v3_4).equalsIgnoreCase(p11.q())) {
                                            com.blankj.utilcode.util.h0.o(v3_4);
                                        } else {
                                            this.loadPatch(v3_4.getAbsolutePath(), p11, p12);
                                            return;
                                        }
                                    }
                                    this.downloadFile(p11.r(), v3_4, p11.q(), p11, p12, 0);
                                    return;
                                }
                                v2_21 = 0;
                            } else {
                                p11.o();
                                this.notifyError("补丁版本不是最新", p12);
                                return;
                            }
                        } else {
                            p11.s();
                            String v1_27 = new StringBuilder();
                            v1_27.append("补丁状态异常: ");
                            v1_27.append(p11.s());
                            this.notifyError(v1_27.toString(), p12);
                            return;
                        }
                    } else {
                        this.notifyError("补丁下载地址为空", p12);
                        return;
                    }
                } else {
                    this.notifyError("应用版本不匹配", p12);
                    return;
                }
            } else {
                this.notifyError("包名不匹配", p12);
                return;
            }
        } else {
            this.notifyError("补丁信息为空", p12);
            return;
        }
    }

    static bridge synthetic java.util.concurrent.ExecutorService i()
    {
        return com.yunke.helper.rgx.DownApkManagerService.threadPool;
    }

    private declared_synchronized void initRetrofit()
    {
        if (this.retrofit == null) {
            Class v1_5 = java.util.concurrent.TimeUnit.SECONDS;
            com.yunke.helper.rgx.DownApkManagerService$DownloadService v0_7 = new retrofit2.Retrofit$Builder().baseUrl("https://placeholder.url/").client(new okhttp3.OkHttpClient$Builder().connectTimeout(60, v1_5).readTimeout(60, v1_5).writeTimeout(60, v1_5).build()).addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).build();
            this.retrofit = v0_7;
            this.downloadService = ((com.yunke.helper.rgx.DownApkManagerService$DownloadService) v0_7.create(com.yunke.helper.rgx.DownApkManagerService$DownloadService));
        }
        return;
    }

    private boolean isNewerPatchVersion(String p9, String p10)
    {
        int v1 = 1;
        String[] v3_0 = Integer.parseInt(p9);
        int v9_2 = Integer.parseInt(p10);
    }

    private boolean isPatchLoaded(com.yunke.common.module.AppApkConfigModel p6)
    {
        java.util.Iterator v0_1 = this.getLoadedPatches().iterator();
        while (v0_1.hasNext()) {
            boolean v1_1 = ((com.yunke.common.module.AppApkConfigModel) v0_1.next());
            if ((v1_1.m().equals(p6.m())) && ((v1_1.l().equals(p6.l())) && ((v1_1.o().equals(p6.o())) && ((v1_1.n() == com.yunke.common.module.PatchStatus.c) || ((v1_1.n() == com.yunke.common.module.PatchStatus.d) || (v1_1.t())))))) {
                return 1;
            }
        }
        return 0;
    }

    private void loadPatch(String p3, com.yunke.common.module.AppApkConfigModel p4, String p5)
    {
        p4.x(com.yunke.common.module.PatchStatus.b);
        p4.v(0);
        this.saveLoadedPatchInfo(p4);
        com.yunke.helper.rgx.TinkerManager.getInstance().loadPatch(com.yunke.helper.UiApp.mContext, p3);
        if (!com.yunke.helper.rgx.TinkerManager.getInstance().isPatchLoaded(com.yunke.helper.UiApp.mContext)) {
            this.checkPatchLoadStatusLater(p3, p4, p5);
            return;
        } else {
            p4.x(com.yunke.common.module.PatchStatus.c);
            p4.v(1);
            this.saveLoadedPatchInfo(p4);
            this.notifySuccess(p4, p5);
            return;
        }
    }

    private void notifyError(String p3, String p4)
    {
        new android.os.Handler(this.getMainLooper()).post(new com.yunke.helper.rgx.DownApkManagerService$5(this, p4, p3));
        return;
    }

    private void notifySuccess(com.yunke.common.module.AppApkConfigModel p3, String p4)
    {
        new android.os.Handler(this.getMainLooper()).post(new com.yunke.helper.rgx.DownApkManagerService$4(this, p4, p3));
        return;
    }

    private void saveLoadedPatchInfo(com.yunke.common.module.AppApkConfigModel p6)
    {
        java.util.ArrayList v1_1 = new java.util.ArrayList(this.getLoadedPatches());
        String v0_1 = 0;
        while (v0_1 < v1_1.size()) {
            boolean v2_1 = ((com.yunke.common.module.AppApkConfigModel) v1_1.get(v0_1));
            if ((!v2_1.m().equals(p6.m())) || ((!v2_1.l().equals(p6.l())) || (!v2_1.o().equals(p6.o())))) {
                v0_1++;
            } else {
                v1_1.set(v0_1, p6);
            }
            com.yunke.common.utils.b0.s("key_loaded_patches", new com.google.gson.Gson().toJson(v1_1));
            return;
        }
        v1_1.add(p6);
        com.yunke.common.utils.b0.s("key_loaded_patches", new com.google.gson.Gson().toJson(v1_1));
        return;
    }

    public static void startDownloadPatch(android.content.Context p3, com.yunke.common.module.AppApkConfigModel p4, com.yunke.helper.rgx.DownApkManagerService$DownloadPatchCallback p5)
    {
        String v0_1 = new StringBuilder();
        v0_1.append(p4.m());
        v0_1.append("_");
        v0_1.append(p4.l());
        v0_1.append("_");
        v0_1.append(p4.o());
        String v0_2 = v0_1.toString();
        if (p5 != null) {
            com.yunke.helper.rgx.DownApkManagerService.callbackMap.put(v0_2, p5);
        }
        android.content.Intent v5_2 = new android.content.Intent(p3, com.yunke.helper.rgx.DownApkManagerService);
        v5_2.setAction("com.yunke.helper.rgx.action.DOWNLOAD_PATCH");
        v5_2.putExtra("com.yunke.helper.rgx.extra.PATCH_INFO", new com.google.gson.Gson().toJson(p4));
        v5_2.putExtra("callback_id", v0_2);
        p3.startService(v5_2);
        return;
    }

    private boolean writeResponseBodyToDisk(okhttp3.ResponseBody p5, java.io.File p6)
    {
        java.io.InputStream v2_1 = 0;
        try {
            byte[] v0_1 = new byte[4096];
            p5.contentLength();
            int v5_2 = p5.byteStream();
            try {
                int v3_0 = new java.io.FileOutputStream(p6);
                try {
                    while(true) {
                        Throwable v6_3 = v5_2.read(v0_1);
                        v3_0.write(v0_1, 0, v6_3);
                    }
                    v3_0.flush();
                    v5_2.close();
                    try {
                        v3_0.close();
                    } catch (java.io.IOException) {
                    }
                    return 1;
                } catch (Throwable v6_2) {
                    v2_1 = v5_2;
                    try {
                        v6_2.getMessage();
                        try {
                            if (v2_1 != null) {
                                v2_1.close();
                            }
                            try {
                                if (v3_0 != 0) {
                                    v3_0.close();
                                }
                            } catch (java.io.IOException) {
                            }
                            return 0;
                        } catch (java.io.IOException) {
                        }
                    } catch (Throwable v6_1) {
                        try {
                            if (v2_1 != null) {
                                v2_1.close();
                            }
                            try {
                                if (v3_0 != 0) {
                                    v3_0.close();
                                }
                            } catch (java.io.IOException) {
                            }
                            throw v6_1;
                        } catch (java.io.IOException) {
                        }
                    }
                } catch (Throwable v6_1) {
                    v2_1 = v5_2;
                }
                if (v6_3 != -1) {
                }
            } catch (Throwable v6_2) {
                v3_0 = 0;
            } catch (Throwable v6_1) {
                v3_0 = 0;
            }
        } catch (Throwable v6_2) {
            v3_0 = 0;
        } catch (Throwable v6_1) {
            v3_0 = 0;
        }
    }

    public void onDestroy()
    {
        super.onDestroy();
        com.yunke.helper.rgx.DownApkManagerService.callbackMap.clear();
        return;
    }

    protected void onHandleIntent(android.content.Intent p4)
    {
        if ((p4 != null) && ("com.yunke.helper.rgx.action.DOWNLOAD_PATCH".equals(p4.getAction()))) {
            com.yunke.common.module.AppApkConfigModel v0_6 = p4.getStringExtra("com.yunke.helper.rgx.extra.PATCH_INFO");
            String v4_1 = p4.getStringExtra("callback_id");
            if (!android.text.TextUtils.isEmpty(v0_6)) {
                this.handleDownloadPatch(((com.yunke.common.module.AppApkConfigModel) new com.google.gson.Gson().fromJson(v0_6, com.yunke.common.module.AppApkConfigModel)), v4_1);
            } else {
                this.notifyError("补丁信息为空", v4_1);
                return;
            }
        }
        return;
    }
}
