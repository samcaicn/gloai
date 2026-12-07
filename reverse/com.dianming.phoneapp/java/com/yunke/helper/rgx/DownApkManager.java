package com.yunke.helper.rgx;
public class DownApkManager {
    private static volatile com.yunke.helper.rgx.DownApkManager INSTANCE = None;
    private static final String KEY_LOADED_PATCHES = "key_loaded_patches";
    private static final String PATCH_FOLDER = "patches";
    private static final String TAG = "DownApkManager";
    private com.yunke.helper.rgx.DownApkManager$DownloadService downloadService;
    private retrofit2.Retrofit retrofit;

    private DownApkManager()
    {
        if (com.yunke.helper.rgx.DownApkManager.INSTANCE != null) {
            throw new RuntimeException("请使用getInstance()获取单例");
        } else {
            return;
        }
    }

    static bridge synthetic String a(com.yunke.helper.rgx.DownApkManager p0, java.io.File p1)
    {
        return p0.getFileMd5(p1);
    }

    static bridge synthetic void b(com.yunke.helper.rgx.DownApkManager p0, String p1, com.yunke.common.module.AppApkConfigModel p2)
    {
        p0.loadPatch(p1, p2);
        return;
    }

    static bridge synthetic void c(com.yunke.helper.rgx.DownApkManager p0, com.yunke.common.module.AppApkConfigModel p1)
    {
        p0.saveLoadedPatchInfo(p1);
        return;
    }

    private void checkPatchLoadStatusLater(String p3, com.yunke.common.module.AppApkConfigModel p4)
    {
        new Thread(new com.yunke.helper.rgx.DownApkManager$2(this, p4, p3)).start();
        return;
    }

    static bridge synthetic boolean d(com.yunke.helper.rgx.DownApkManager p0, okhttp3.ResponseBody p1, java.io.File p2)
    {
        return p0.writeResponseBodyToDisk(p1, p2);
    }

    private void downloadFile(String p2, java.io.File p3, String p4, com.yunke.common.module.AppApkConfigModel p5)
    {
        this.initRetrofit();
        this.downloadService.downloadFile(p2).enqueue(new com.yunke.helper.rgx.DownApkManager$3(this, p3, p4, p5));
        return;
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

    public static com.yunke.helper.rgx.DownApkManager getInstance()
    {
        if (com.yunke.helper.rgx.DownApkManager.INSTANCE == null) {
            if (com.yunke.helper.rgx.DownApkManager.INSTANCE == null) {
                com.yunke.helper.rgx.DownApkManager.INSTANCE = new com.yunke.helper.rgx.DownApkManager();
            }
        }
        return com.yunke.helper.rgx.DownApkManager.INSTANCE;
    }

    private java.util.List getLoadedPatches()
    {
        java.util.ArrayList v0_10 = com.yunke.common.utils.b0.h("key_loaded_patches", "");
        if (!android.text.TextUtils.isEmpty(v0_10)) {
            java.util.ArrayList v0_2 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_10, new com.yunke.helper.rgx.DownApkManager$1(this).getType()));
            if (v0_2 == null) {
                return new java.util.ArrayList();
            } else {
                return v0_2;
            }
        } else {
            return new java.util.ArrayList();
        }
    }

    private String getMaxPatchVersion(String p6, String p7)
    {
        String v1_1 = this.getLoadedPatches();
        com.yunke.common.module.AppApkConfigModel v2_4 = new java.util.ArrayList();
        String v1_2 = v1_1.iterator();
        while (v1_2.hasNext()) {
            int v3_3 = ((com.yunke.common.module.AppApkConfigModel) v1_2.next());
            if ((v3_3.m().equals(p6)) && ((v3_3.l().equals(p7)) && (v3_3.t()))) {
                v2_4.add(v3_3);
            }
        }
        if (!v2_4.isEmpty()) {
            java.util.Iterator v6_2 = v2_4.iterator();
            int v7_1 = 0;
            String v1_0 = "0";
            while (v6_2.hasNext()) {
                com.yunke.common.module.AppApkConfigModel v2_2 = ((com.yunke.common.module.AppApkConfigModel) v6_2.next());
                int v3_1 = Integer.parseInt(v2_2.o());
                if (v3_1 > v7_1) {
                    try {
                        v1_0 = v2_2.o();
                    } catch (NumberFormatException) {
                    }
                    v7_1 = v3_1;
                }
            }
            return v1_0;
        } else {
            return "0";
        }
    }

    private void initRetrofit()
    {
        if (this.retrofit == null) {
            Class v1_5 = java.util.concurrent.TimeUnit.SECONDS;
            com.yunke.helper.rgx.DownApkManager$DownloadService v0_6 = new retrofit2.Retrofit$Builder().baseUrl("https://placeholder.url/").client(new okhttp3.OkHttpClient$Builder().connectTimeout(60, v1_5).readTimeout(60, v1_5).writeTimeout(60, v1_5).build()).addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).build();
            this.retrofit = v0_6;
            this.downloadService = ((com.yunke.helper.rgx.DownApkManager$DownloadService) v0_6.create(com.yunke.helper.rgx.DownApkManager$DownloadService));
        }
        return;
    }

    private boolean isNewerPatchVersion(String p4, String p5)
    {
        int v0 = 0;
        try {
            int v2 = Integer.parseInt(p4);
            int v4_1 = Integer.parseInt(p5);
        } catch (Exception) {
            if (v4_1.compareTo(p5) > 0) {
                v0 = 1;
            }
            return v0;
        }
        if (v2 <= v4_1) {
            return 0;
        } else {
            return 1;
        }
    }

    private boolean isPatchLoaded(com.yunke.common.module.AppApkConfigModel p5)
    {
        java.util.Iterator v0_1 = this.getLoadedPatches().iterator();
        while (v0_1.hasNext()) {
            boolean v1_1 = ((com.yunke.common.module.AppApkConfigModel) v0_1.next());
            if ((v1_1.m().equals(p5.m())) && ((v1_1.l().equals(p5.l())) && ((v1_1.o().equals(p5.o())) && (v1_1.t())))) {
                return 1;
            }
        }
        return 0;
    }

    private void loadPatch(String p3, com.yunke.common.module.AppApkConfigModel p4)
    {
        com.yunke.helper.rgx.TinkerManager.getInstance().loadPatch(com.yunke.helper.UiApp.mContext, p3);
        if (!com.yunke.helper.rgx.TinkerManager.getInstance().isPatchLoaded(com.yunke.helper.UiApp.mContext)) {
            this.checkPatchLoadStatusLater(p3, p4);
            return;
        } else {
            p4.v(1);
            this.saveLoadedPatchInfo(p4);
            return;
        }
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

    private boolean writeResponseBodyToDisk(okhttp3.ResponseBody p5, java.io.File p6)
    {
        java.io.InputStream v2_1 = 0;
        try {
            byte[] v0_1 = new byte[4096];
            p5.contentLength();
            int v5_3 = p5.byteStream();
            try {
                int v3_0 = new java.io.FileOutputStream(p6);
                try {
                    while(true) {
                        Throwable v6_3 = v5_3.read(v0_1);
                        v3_0.write(v0_1, 0, v6_3);
                    }
                    v3_0.flush();
                    v5_3.close();
                    try {
                        v3_0.close();
                    } catch (java.io.IOException) {
                    }
                    return 1;
                } catch (Throwable v6_2) {
                    v2_1 = v5_3;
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
                        } catch (java.io.IOException) {
                        }
                        if (v3_0 != 0) {
                            v3_0.close();
                        }
                        throw v6_1;
                    }
                } catch (Throwable v6_1) {
                    v2_1 = v5_3;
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
        } catch (int v5_1) {
            v5_1.getMessage();
            return 0;
        }
    }

    public void down(com.yunke.common.module.AppApkConfigModel p5)
    {
        if (p5 != null) {
            com.yunke.util.j.a("补丁", new com.google.gson.Gson().toJson(p5));
            String v0_15 = com.blankj.utilcode.util.h.n();
            String v1_1 = String.valueOf(com.blankj.utilcode.util.h.E());
            if ((v0_15.equals(p5.m())) && ((v1_1.equals(p5.l())) && (!android.text.TextUtils.isEmpty(p5.r())))) {
                if (p5.s() == 1) {
                    String v0_9 = this.getMaxPatchVersion(p5.m(), p5.l());
                    p5.o();
                    if (this.isNewerPatchVersion(p5.o(), v0_9)) {
                        if (!this.isPatchLoaded(p5)) {
                            p5.r();
                            String v0_14 = new java.io.File(com.blankj.utilcode.util.v0.K(), "patches");
                            if (!v0_14.exists()) {
                                v0_14.mkdirs();
                            }
                            String v1_9 = new StringBuilder();
                            v1_9.append("patch_");
                            v1_9.append(p5.m());
                            v1_9.append("_");
                            v1_9.append(p5.l());
                            v1_9.append("_");
                            v1_9.append(p5.o());
                            v1_9.append(".apk");
                            java.io.File v2_8 = new java.io.File(v0_14, v1_9.toString());
                            if (v2_8.exists()) {
                                if (!this.getFileMd5(v2_8).equalsIgnoreCase(p5.q())) {
                                    com.blankj.utilcode.util.h0.o(v2_8);
                                } else {
                                    this.loadPatch(v2_8.getAbsolutePath(), p5);
                                    return;
                                }
                            }
                            this.downloadFile(p5.r(), v2_8, p5.q(), p5);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        p5.o();
                        return;
                    }
                } else {
                    p5.s();
                    return;
                }
            }
        }
        return;
    }
}
