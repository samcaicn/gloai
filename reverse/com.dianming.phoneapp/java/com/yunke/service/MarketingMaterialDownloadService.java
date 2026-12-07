package com.yunke.service;
public final class MarketingMaterialDownloadService extends android.app.IntentService {
    public static final com.yunke.service.MarketingMaterialDownloadService$Companion d = None;
    private static final String e = "data";
    private static final String f = "dirName";
    private static com.yunke.service.DownloadResourcesCallBack g;
    private java.util.ArrayList a;
    private int b;
    private String c;

    static MarketingMaterialDownloadService()
    {
        com.yunke.service.MarketingMaterialDownloadService.d = new com.yunke.service.MarketingMaterialDownloadService$Companion(0);
        return;
    }

    public MarketingMaterialDownloadService()
    {
        super(com.yunke.service.MarketingMaterialDownloadService.getName());
        super.c = "营销素材";
        return;
    }

    public static final synthetic void a(com.yunke.service.DownloadResourcesCallBack p0)
    {
        com.yunke.service.MarketingMaterialDownloadService.g = p0;
        return;
    }

    private final String b(java.io.File p8, String p9)
    {
        String v1_1;
        String v0_2 = p9;
        String v9_2 = kotlin.text.StringsKt.lastIndexOf$default(p9, ".", 0, 0, 6, 0);
        if (v9_2 <= null) {
            v1_1 = p9;
        } else {
            v1_1 = p9.substring(0, v9_2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        String v9_1;
        if (v9_2 <= null) {
            v9_1 = "";
        } else {
            v9_1 = p9.substring(v9_2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "this as java.lang.String).substring(startIndex)");
        }
        int v3_0 = 1;
        while (new java.io.File(p8, v0_2).exists()) {
            String v0_1 = new StringBuilder();
            v0_1.append(v1_1);
            v0_1.append(95);
            v0_1.append(System.currentTimeMillis());
            v0_1.append(95);
            v0_1.append(v3_0);
            v0_1.append(v9_1);
            v0_2 = v0_1.toString();
            v3_0++;
        }
        return v0_2;
    }

    private final void c()
    {
        String v0_0 = this.b;
        int v1_0 = this.a;
        com.yunke.service.DownloadResourcesCallBack v3 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResources");
            v1_0 = 0;
        }
        if (v0_0 < v1_0.size()) {
            String v0_1 = this.a;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResources");
                v0_1 = 0;
            }
            String v0_2 = v0_1.get(this.b);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "downloadResources[downloadPosition]");
            String v0_3 = ((com.yunke.common.net.entity.DownloadModel) v0_2);
            int v1_3 = v0_3.getUrl();
            if ((v1_3 != 0) && (v1_3.length() != 0)) {
                this.h(v0_3);
                this.e(v0_3);
                return;
            } else {
                t2.c.d().e("fl_loading");
                String v0_5 = com.yunke.service.MarketingMaterialDownloadService.g;
                if (v0_5 != null) {
                    v3 = v0_5;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mCallBack");
                }
                v3.a("下载失败，下载链接为空");
                return;
            }
        } else {
            t2.c.d().e("fl_loading");
            String v0_8 = com.yunke.service.MarketingMaterialDownloadService.g;
            if (v0_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mCallBack");
                v0_8 = 0;
            }
            int v1_5 = this.a;
            if (v1_5 != 0) {
                v3 = v1_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResources");
            }
            v0_8.b(v3);
            return;
        }
    }

    private final void d(String p2)
    {
        try {
            if ((p2) && (p2.length() != 0)) {
                java.io.File v0_2 = new java.io.File(p2);
                if (v0_2.exists()) {
                    v0_2.delete();
                }
            }
        } catch (Exception) {
        }
        return;
    }

    private final void e(com.yunke.common.net.entity.DownloadModel p8)
    {
        int v1_2 = com.yunke.common.net.d.with();
        java.io.File v2_5 = p8.getUrl();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "model.url");
        int v1_1 = v1_2.downloadFile(kotlin.text.StringsKt.trim(v2_5).toString()).execute();
        if ((v1_1.isSuccessful()) && (v1_1.body() != null)) {
            java.io.File v2_4 = new java.io.File(p8.getFilePath());
            java.io.FileOutputStream v3_2 = new java.io.FileOutputStream(v2_4);
            int v1_3 = v1_1.body();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
            int v1_5 = ((okhttp3.ResponseBody) v1_3).byteStream();
            byte[] v4_1 = new byte[2048];
            while(true) {
                int v5 = v1_5.read(v4_1);
                if (v5 == -1) {
                    break;
                }
                v3_2.write(v4_1, 0, v5);
            }
            v1_5.close();
            v3_2.flush();
            v3_2.close();
            com.yunke.common.utils.m.D(this, v2_4.getAbsolutePath());
            this.b = (this.b + 1);
            this.c();
            return;
        } else {
            this.d(p8.getFilePath());
            this.f("下载失败");
            return;
        }
    }

    private final void f(String p3)
    {
        t2.c.d().e("fl_loading");
        int v0_1 = com.yunke.service.MarketingMaterialDownloadService.g;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mCallBack");
            v0_1 = 0;
        }
        v0_1.a(p3);
        return;
    }

    private final String g(String p10)
    {
        boolean v2_0 = p10.substring((kotlin.text.StringsKt.lastIndexOf$default(p10, "/", 0, 0, 6, 0) + 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "this as java.lang.String).substring(startIndex)");
        if (kotlin.text.StringsKt.contains$default(v2_0, "?", 0, 2, 0)) {
            v2_0 = v2_0.substring(0, kotlin.text.StringsKt.indexOf$default(v2_0, "?", 0, 0, 6, 0));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        if ((v2_0.length() > 0) && (v2_0.length() >= 100)) {
            v2_0 = com.yunke.util.FileNameDecoder.a.c(v2_0);
        }
        if (v2_0.length() != 0) {
            return v2_0;
        } else {
            String v10_10 = ".mp4";
            if (!kotlin.text.StringsKt.contains(p10, ".mp4", 1)) {
                v10_10 = ".mov";
                if (!kotlin.text.StringsKt.contains(p10, ".mov", 1)) {
                    v10_10 = ".png";
                    if (!kotlin.text.StringsKt.contains(p10, ".png", 1)) {
                        v10_10 = ".webp";
                        if (!kotlin.text.StringsKt.contains(p10, ".webp", 1)) {
                            v10_10 = ".jpg";
                        }
                    }
                }
            }
            boolean v0_3 = new StringBuilder();
            v0_3.append(System.currentTimeMillis());
            v0_3.append(v10_10);
            return v0_3.toString();
        }
    }

    private final void h(com.yunke.common.net.entity.DownloadModel p4)
    {
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p4.getMediaType(), "file")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getMediaType(), "voice"))) {
            String v0_3 = android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_PICTURES);
        } else {
            v0_3 = android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_DOWNLOADS);
        }
        java.io.File v1_2 = new java.io.File(v0_3, this.c);
        if (!v1_2.exists()) {
            v1_2.mkdirs();
        }
        if (android.text.TextUtils.isEmpty(p4.getFileName())) {
            String v0_8 = p4.getUrl();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "model.url");
            p4.setFileName(this.g(v0_8));
        }
        String v0_10 = p4.getFileName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "model.fileName");
        String v0_12 = this.b(v1_2, v0_10);
        java.io.File v2_4 = new java.io.File(v1_2, v0_12);
        p4.setFileName(v0_12);
        p4.setFilePath(v2_4.getAbsolutePath());
        p4.setCopyFilePath(v2_4.getAbsolutePath());
        return;
    }

    public static final void i(android.content.Context p1, String p2, java.util.ArrayList p3, com.yunke.service.DownloadResourcesCallBack p4)
    {
        com.yunke.service.MarketingMaterialDownloadService.d.d(p1, p2, p3, p4);
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        this.b = 0;
        return;
    }

    protected void onHandleIntent(android.content.Intent p3)
    {
        java.util.ArrayList v1_0;
        this.b = 0;
        String v0_2 = 0;
        if (p3 == null) {
            v1_0 = 0;
        } else {
            v1_0 = p3.getParcelableArrayListExtra("data");
        }
        if (v1_0 == null) {
            v1_0 = new java.util.ArrayList();
        }
        this.a = v1_0;
        if (p3 != null) {
            v0_2 = p3.getStringExtra("dirName");
        }
        if (v0_2 == null) {
            v0_2 = "营销素材";
        }
        this.c = v0_2;
        this.c();
        return;
    }
}
