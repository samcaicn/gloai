package com.yunke.service;
public final class DownloadResourcesService extends android.app.IntentService {
    public static final com.yunke.service.DownloadResourcesService$Companion e = None;
    private static com.yunke.service.DownloadResourcesCallBack f = None;
    private static final long g = 21600000;
    public static final String h = "phrasery";
    private static final long i = 604800000;
    private java.util.ArrayList a;
    private int b;
    private boolean c;
    private boolean d;

    static DownloadResourcesService()
    {
        com.yunke.service.DownloadResourcesService.e = new com.yunke.service.DownloadResourcesService$Companion(0);
        return;
    }

    public DownloadResourcesService()
    {
        super(com.yunke.service.DownloadResourcesService.getName());
        super.c = 1;
        super.d = 1;
        return;
    }

    public static final synthetic void a(com.yunke.service.DownloadResourcesCallBack p0)
    {
        com.yunke.service.DownloadResourcesService.f = p0;
        return;
    }

    private final boolean b()
    {
        com.yunke.common.net.entity.DownloadModel v1_13;
        com.yunke.common.net.entity.DownloadModel v1_11 = this.getExternalFilesDir(android.os.Environment.DIRECTORY_DOWNLOADS);
        java.util.ArrayList v2 = 0;
        if (v1_11 == null) {
            v1_13 = 0;
        } else {
            v1_13 = v1_11.getPath();
        }
        String v3_0 = this.a;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
            v3_0 = 0;
        }
        boolean v0_20 = new java.io.File(v1_13, ((com.yunke.common.net.entity.DownloadModel) v3_0.get(this.b)).getSourceType());
        v0_20.exists();
        v0_20.getPath();
        if (!v0_20.exists()) {
            v0_20.mkdirs();
        }
        boolean v0_26 = v0_20.getPath();
        String v3_16 = this.a;
        if (v3_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
            v3_16 = 0;
        }
        com.yunke.common.net.entity.DownloadModel v1_12 = new java.io.File(v0_26, ((com.yunke.common.net.entity.DownloadModel) v3_16.get(this.b)).getMediaType());
        if (!v1_12.exists()) {
            v1_12.mkdirs();
        }
        boolean v0_28 = this.a;
        if (!v0_28) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
            v0_28 = 0;
        }
        if (((com.yunke.common.net.entity.DownloadModel) v0_28.get(this.b)).getMediaType().equals("file")) {
            boolean v0_33 = this.a;
            if (!v0_33) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                v0_33 = 0;
            }
            boolean v0_35 = ((com.yunke.common.net.entity.DownloadModel) v0_33.get(this.b));
            String v3_23 = this.a;
            if (v3_23 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                v3_23 = 0;
            }
            v0_35.setFileRemark(((com.yunke.common.net.entity.DownloadModel) v3_23.get(this.b)).getFileName());
            boolean v0_36 = this.a;
            if (!v0_36) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                v0_36 = 0;
            }
            ((com.yunke.common.net.entity.DownloadModel) v0_36.get(this.b)).getFileRemark();
        }
        boolean v0_39 = this.a;
        if (!v0_39) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
            v0_39 = 0;
        }
        boolean v0_10;
        boolean v0_42 = ((com.yunke.common.net.entity.DownloadModel) v0_39.get(this.b)).getUrl();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_42, "downloadResuorces[downloadPosition].url");
        if (!kotlin.text.StringsKt.contains$default(v0_42, "?", 0, 2, 0)) {
            boolean v0_2 = this.a;
            if (!v0_2) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                v0_2 = 0;
            }
            boolean v0_5 = ((com.yunke.common.net.entity.DownloadModel) v0_2.get(this.b)).getUrl();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "downloadResuorces[downloadPosition].url");
            if (!kotlin.text.StringsKt.contains$default(v0_5, "/", 0, 2, 0)) {
                boolean v0_7 = this.a;
                if (!v0_7) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                    v0_7 = 0;
                }
                v0_10 = ((com.yunke.common.net.entity.DownloadModel) v0_7.get(this.b)).getUrl();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "downloadResuorces[downloadPosition].url");
            } else {
                boolean v0_11 = this.a;
                if (!v0_11) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                    v0_11 = 0;
                }
                boolean v0_14 = ((com.yunke.common.net.entity.DownloadModel) v0_11.get(this.b)).getUrl();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_14, "downloadResuorces[downloadPosition].url");
                com.yunke.common.net.entity.DownloadModel v6_2 = this.a;
                if (v6_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                    v6_2 = 0;
                }
                String v7_2 = ((com.yunke.common.net.entity.DownloadModel) v6_2.get(this.b)).getUrl();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "downloadResuorces[downloadPosition].url");
                v0_10 = v0_14.substring((kotlin.text.StringsKt.lastIndexOf$default(v7_2, "/", 0, 0, 6, 0) + 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "this as java.lang.String).substring(startIndex)");
            }
        } else {
            boolean v0_15 = this.a;
            if (!v0_15) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                v0_15 = 0;
            }
            boolean v0_18 = ((com.yunke.common.net.entity.DownloadModel) v0_15.get(this.b)).getUrl();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_18, "downloadResuorces[downloadPosition].url");
            String v7_4 = this.a;
            if (v7_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                v7_4 = 0;
            }
            String v8_4 = ((com.yunke.common.net.entity.DownloadModel) v7_4.get(this.b)).getUrl();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "downloadResuorces[downloadPosition].url");
            String v7_7 = v0_18.substring(0, kotlin.text.StringsKt.indexOf$default(v8_4, "?", 0, 0, 6, 0));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_7, "this as java.lang.String…ing(startIndex, endIndex)");
            v0_10 = v7_7.substring((kotlin.text.StringsKt.lastIndexOf$default(v7_7, "/", 0, 0, 6, 0) + 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "this as java.lang.String).substring(startIndex)");
        }
        v1_12.getPath();
        String v3_7 = this.a;
        if (v3_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
            v3_7 = 0;
        }
        ((com.yunke.common.net.entity.DownloadModel) v3_7.get(this.b)).setFileName(v0_10);
        com.yunke.common.net.entity.DownloadModel v1_1 = v1_12.getPath();
        String v3_10 = this.a;
        if (v3_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
            v3_10 = 0;
        }
        boolean v0_24 = new java.io.File(v1_1, ((com.yunke.common.net.entity.DownloadModel) v3_10.get(this.b)).getFileName());
        com.yunke.common.net.entity.DownloadModel v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
            v1_2 = 0;
        }
        ((com.yunke.common.net.entity.DownloadModel) v1_2.get(this.b)).setFilePath(v0_24.getPath());
        com.yunke.common.net.entity.DownloadModel v1_6 = this.a;
        if (v1_6 != null) {
            v2 = v1_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
        }
        ((com.yunke.common.net.entity.DownloadModel) v2.get(this.b)).getFilePath();
        return v0_24.exists();
    }

    private final boolean c()
    {
        boolean v2_16;
        boolean v2_14 = this.getExternalCacheDir();
        String v3_0 = 0;
        if (!v2_14) {
            v2_16 = 0;
        } else {
            v2_16 = v2_14.getPath();
        }
        int v4_2 = this.a;
        if (v4_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
            v4_2 = 0;
        }
        int v1_1 = new java.io.File(v2_16, ((com.yunke.common.net.entity.DownloadModel) v4_2.get(this.b)).getSourceType());
        v1_1.exists();
        v1_1.getPath();
        if (!v1_1.exists()) {
            v1_1.mkdirs();
        }
        int v1_2 = v1_1.getPath();
        int v4_19 = this.a;
        if (v4_19 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
            v4_19 = 0;
        }
        boolean v2_15 = new java.io.File(v1_2, ((com.yunke.common.net.entity.DownloadModel) v4_19.get(this.b)).getMediaType());
        if (!v2_15.exists()) {
            v2_15.mkdirs();
        }
        try {
            int v4_23 = this.a;
        } catch (Exception) {
            return 0;
        }
        if (v4_23 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
            v4_23 = 0;
        }
        int v6_1 = 1;
        if (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.DownloadModel) v4_23.get(this.b)).getFileName())) {
            int v4_28 = this.a;
            if (v4_28 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                v4_28 = 0;
            }
            if (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.DownloadModel) v4_28.get(this.b)).getUrl())) {
                int v4_33 = this.a;
                if (v4_33 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                    v4_33 = 0;
                }
                int v4_36 = ((com.yunke.common.net.entity.DownloadModel) v4_33.get(this.b)).getUrl();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_36, "downloadResuorces[downloadPosition].url");
                String v7_4 = this.a;
                if (v7_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                    v7_4 = 0;
                }
                String v8_2 = ((com.yunke.common.net.entity.DownloadModel) v7_4.get(this.b)).getUrl();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "downloadResuorces[downloadPosition].url");
                String v7_0 = v4_36.substring((kotlin.text.StringsKt.lastIndexOf$default(v8_2, "/", 0, 0, 6, 0) + 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_0, "this as java.lang.String).substring(startIndex)");
                if (kotlin.text.StringsKt.contains$default(v7_0, "?", 0, 2, 0)) {
                    v7_0 = v7_0.substring(0, kotlin.text.StringsKt.lastIndexOf$default(v7_0, "?", 0, 0, 6, 0));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_0, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                if ((!android.text.TextUtils.isEmpty(v7_0)) && (v7_0.length() >= 100)) {
                    com.yunke.common.net.entity.DownloadModel v0_11 = new StringBuilder();
                    v0_11.append("--转码前--");
                    v0_11.append(v7_0);
                    com.yunke.util.j.d(v0_11.toString());
                    v7_0 = com.yunke.util.FileNameDecoder.a.c(v7_0);
                    com.yunke.common.net.entity.DownloadModel v0_15 = new StringBuilder();
                    v0_15.append("--转码后--");
                    v0_15.append(v7_0);
                    com.yunke.util.j.d(v0_15.toString());
                }
                com.yunke.common.net.entity.DownloadModel v0_17 = this.a;
                if (v0_17 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                    v0_17 = 0;
                }
                ((com.yunke.common.net.entity.DownloadModel) v0_17.get(this.b)).setFileName(v7_0);
            }
        }
        boolean v2_0 = v2_15.getPath();
        int v4_7 = this.a;
        if (v4_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
            v4_7 = 0;
        }
        com.yunke.common.net.entity.DownloadModel v0_21 = new java.io.File(v2_0, ((com.yunke.common.net.entity.DownloadModel) v4_7.get(this.b)).getFileName());
        boolean v2_1 = this.a;
        if (!v2_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
            v2_1 = 0;
        }
        ((com.yunke.common.net.entity.DownloadModel) v2_1.get(this.b)).setFilePath(v0_21.getPath());
        int v4_14 = this.a;
        if (v4_14 != 0) {
            v3_0 = v4_14;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual("video", ((com.yunke.common.net.entity.DownloadModel) v3_0.get(this.b)).getMediaType())) {
            if (!v0_21.exists()) {
                return 0;
            } else {
                v0_21.delete();
                return 0;
            }
        } else {
            if ((!v0_21.exists()) || ((System.currentTimeMillis() - v0_21.lastModified()) >= 21600000)) {
                v6_1 = 0;
            } else {
            }
            if ((v0_21.exists()) && (v6_1 == 0)) {
                v0_21.getPath();
                v0_21.delete();
            }
            return v6_1;
        }
    }

    private final boolean d()
    {
        boolean v0_0 = this.a;
        String v1_0 = 0;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
            v0_0 = 0;
        }
        boolean v0_4 = v0_0.get(this.b);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "downloadResuorces[downloadPosition]");
        boolean v0_1 = ((com.yunke.common.net.entity.DownloadModel) v0_4);
        String v4_1 = this.getExternalFilesDir(android.os.Environment.DIRECTORY_DOWNLOADS);
        if (v4_1 != null) {
            v1_0 = v4_1.getPath();
        }
        String v2_1 = new java.io.File(new java.io.File(v1_0, "phrasery"), v0_1.getMediaType());
        if (!v2_1.exists()) {
            v2_1.mkdirs();
        }
        String v1_3 = v0_1.getUrl();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "model.url");
        String v1_4 = this.l(v1_3);
        if (v0_1.getMediaType().equals("file")) {
            String v3_7;
            if (!android.text.TextUtils.isEmpty(v0_1.getFileName())) {
                v3_7 = v0_1.getFileName();
            } else {
                v3_7 = v1_4;
            }
            v0_1.setFileRemark(v3_7);
        }
        v0_1.setFileName(v1_4);
        String v3_9 = new java.io.File(v2_1.getPath(), v1_4);
        v0_1.setFilePath(v3_9.getPath());
        return v3_9.exists();
    }

    private final void e()
    {
        String v0_0 = this.a;
        String v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
            v0_0 = 0;
        }
        if (v0_0.size() > 0) {
            String v0_83 = this.b;
            String v3_0 = this.a;
            if (v3_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                v3_0 = 0;
            }
            if (v0_83 < v3_0.size()) {
                String v0_63 = this.a;
                if (v0_63 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                    v0_63 = 0;
                }
                if (((com.yunke.common.net.entity.DownloadModel) v0_63.get(this.b)).getDownloadStatus() == 0) {
                    String v0_67 = this.a;
                    if (v0_67 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                        v0_67 = 0;
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual("phrasery", ((com.yunke.common.net.entity.DownloadModel) v0_67.get(this.b)).getSourceType())) {
                        if (!com.yunke.common.net.PrivateDomainAddress.a.b()) {
                            String v0_74 = this.a;
                            if (v0_74 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                v0_74 = 0;
                            }
                            if (!kotlin.jvm.internal.Intrinsics.areEqual("money_material", ((com.yunke.common.net.entity.DownloadModel) v0_74.get(this.b)).getSourceType())) {
                                String v0_80 = this.a;
                                if (v0_80 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                    v0_80 = 0;
                                }
                                if (!kotlin.jvm.internal.Intrinsics.areEqual("voice", ((com.yunke.common.net.entity.DownloadModel) v0_80.get(this.b)).getMediaType())) {
                                    if (this.c()) {
                                        String v3_1 = this.a;
                                        if (v3_1 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                            v3_1 = 0;
                                        }
                                        com.yunke.util.GsonUtils.a.d(v3_1);
                                        String v0_1 = this.a;
                                        if (v0_1 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                            v0_1 = 0;
                                        }
                                        if (((com.yunke.common.net.entity.DownloadModel) v0_1.get(this.b)).isInsertAlbum()) {
                                            String v0_6 = new java.io.File(android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_PICTURES), com.yunke.common.b.b());
                                            if (!v0_6.exists()) {
                                                v0_6.mkdirs();
                                            }
                                            String v3_6 = this.a;
                                            if (v3_6 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                                v3_6 = 0;
                                            }
                                            String v3_9 = ((com.yunke.common.net.entity.DownloadModel) v3_6.get(this.b)).getFilePath();
                                            StringBuilder v4_3 = new StringBuilder();
                                            v4_3.append(v0_6.getPath());
                                            v4_3.append(java.io.File.separator);
                                            String v0_9 = this.a;
                                            if (v0_9 != null) {
                                                v2 = v0_9;
                                            } else {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                            }
                                            v4_3.append(((com.yunke.common.net.entity.DownloadModel) v2.get(this.b)).getFileName());
                                            this.g(v3_9, v4_3.toString());
                                        }
                                        this.b = (this.b + 1);
                                        this.e();
                                        return;
                                    } else {
                                        String v3_11 = this.a;
                                        if (v3_11 != null) {
                                            v2 = v3_11;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                        }
                                        com.yunke.util.GsonUtils.a.d(v2);
                                        this.j();
                                        return;
                                    }
                                } else {
                                    if (this.f()) {
                                        this.b = (this.b + 1);
                                        this.e();
                                        return;
                                    } else {
                                        String v3_12 = this.a;
                                        if (v3_12 != null) {
                                            v2 = v3_12;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                        }
                                        com.yunke.util.GsonUtils.a.d(v2);
                                        this.j();
                                        return;
                                    }
                                }
                            }
                        }
                        if (this.b()) {
                            String v3_14 = this.a;
                            if (v3_14 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                v3_14 = 0;
                            }
                            com.yunke.util.GsonUtils.a.d(v3_14);
                            String v0_25 = this.a;
                            if (v0_25 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                v0_25 = 0;
                            }
                            if (((com.yunke.common.net.entity.DownloadModel) v0_25.get(this.b)).isInsertAlbum()) {
                                String v0_31 = new java.io.File(android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_PICTURES), com.yunke.common.b.b());
                                if (!v0_31.exists()) {
                                    v0_31.mkdirs();
                                }
                                String v3_19 = this.a;
                                if (v3_19 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                    v3_19 = 0;
                                }
                                String v3_23 = ((com.yunke.common.net.entity.DownloadModel) v3_19.get(this.b)).getFilePath();
                                StringBuilder v4_7 = new StringBuilder();
                                v4_7.append(v0_31.getPath());
                                v4_7.append(java.io.File.separator);
                                String v0_34 = this.a;
                                if (v0_34 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                    v0_34 = 0;
                                }
                                v4_7.append(((com.yunke.common.net.entity.DownloadModel) v0_34.get(this.b)).getFileName());
                                this.g(v3_23, v4_7.toString());
                            }
                            String v0_39 = this.a;
                            if (v0_39 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                v0_39 = 0;
                            }
                            if (((com.yunke.common.net.entity.DownloadModel) v0_39.get(this.b)).getMediaType().equals("file")) {
                                String v0_45 = new java.io.File(android.os.Environment.getExternalStorageDirectory(), "YunKeHelper");
                                if (!v0_45.exists()) {
                                    v0_45.mkdirs();
                                }
                                String v3_28 = this.a;
                                if (v3_28 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                    v3_28 = 0;
                                }
                                String v3_31 = ((com.yunke.common.net.entity.DownloadModel) v3_28.get(this.b)).getFilePath();
                                StringBuilder v4_11 = new StringBuilder();
                                v4_11.append(v0_45.getPath());
                                v4_11.append(java.io.File.separator);
                                String v0_49 = this.a;
                                if (v0_49 != null) {
                                    v2 = v0_49;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                }
                                v4_11.append(((com.yunke.common.net.entity.DownloadModel) v2.get(this.b)).getFileRemark());
                                this.g(v3_31, v4_11.toString());
                            }
                            this.b = (this.b + 1);
                            this.e();
                        } else {
                            String v3_32 = this.a;
                            if (v3_32 != null) {
                                v2 = v3_32;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                            }
                            com.yunke.util.GsonUtils.a.d(v2);
                            this.j();
                            return;
                        }
                    } else {
                        if (this.b == 0) {
                            this.r();
                        }
                        if (this.d()) {
                            this.h();
                            this.b = (this.b + 1);
                            this.e();
                            return;
                        } else {
                            this.j();
                            return;
                        }
                    }
                }
                return;
            }
        }
        t2.c.d().e("fl_loading");
        String v3_20 = this.a;
        if (v3_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
            v3_20 = 0;
        }
        com.yunke.util.GsonUtils.a.d(v3_20);
        String v0_46 = com.yunke.service.DownloadResourcesService.f;
        if (v0_46 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mCallBack");
            v0_46 = 0;
        }
        String v3_33 = this.a;
        if (v3_33 != null) {
            v2 = v3_33;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
        }
        v0_46.b(v2);
        return;
    }

    private final boolean f()
    {
        com.yunke.common.net.entity.DownloadModel v0_18;
        com.yunke.common.net.entity.DownloadModel v0_14 = this.getExternalFilesDir(android.os.Environment.DIRECTORY_DOWNLOADS);
        int v1_0 = 0;
        if (v0_14 == null) {
            v0_18 = 0;
        } else {
            v0_18 = v0_14.getPath();
        }
        if (v0_18 != null) {
            String v3_0 = this.a;
            if (v3_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                v3_0 = 0;
            }
            java.io.File v2_1 = new java.io.File(v0_18, ((com.yunke.common.net.entity.DownloadModel) v3_0.get(this.b)).getSourceType());
            if (!v2_1.exists()) {
                v2_1.mkdirs();
            }
            java.io.File v2_2 = v2_1.getPath();
            String v3_12 = this.a;
            if (v3_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                v3_12 = 0;
            }
            com.yunke.common.net.entity.DownloadModel v0_17 = new java.io.File(v2_2, ((com.yunke.common.net.entity.DownloadModel) v3_12.get(this.b)).getMediaType());
            if (!v0_17.exists()) {
                v0_17.mkdirs();
            }
            java.io.File v2_4 = this.a;
            if (v2_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                v2_4 = 0;
            }
            int v5_3 = ((com.yunke.common.net.entity.DownloadModel) v2_4.get(this.b)).getUrl();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "resourceUrl");
            java.io.File v2_10 = v5_3.substring((kotlin.text.StringsKt.lastIndexOf$default(v5_3, "/", 0, 0, 6, 0) + 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_10, "this as java.lang.String).substring(startIndex)");
            String v3_18 = this.a;
            if (v3_18 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                v3_18 = 0;
            }
            String v3_20 = ((com.yunke.common.net.entity.DownloadModel) v3_18.get(this.b));
            int v5_6 = new StringBuilder();
            v5_6.append(v3_20.getFileName());
            v5_6.append(v2_10);
            v3_20.setFileName(v5_6.toString());
            java.io.File v2_12 = this.a;
            if (v2_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                v2_12 = 0;
            }
            ((com.yunke.common.net.entity.DownloadModel) v2_12.get(this.b)).getFileName();
            com.yunke.common.net.entity.DownloadModel v0_19 = v0_17.getPath();
            String v3_1 = this.a;
            if (v3_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                v3_1 = 0;
            }
            java.io.File v2_0 = new java.io.File(v0_19, ((com.yunke.common.net.entity.DownloadModel) v3_1.get(this.b)).getFileName());
            com.yunke.common.net.entity.DownloadModel v0_1 = this.a;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                v0_1 = 0;
            }
            ((com.yunke.common.net.entity.DownloadModel) v0_1.get(this.b)).setFilePath(v2_0.getPath());
            com.yunke.common.net.entity.DownloadModel v0_4 = this.a;
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                v0_4 = 0;
            }
            ((com.yunke.common.net.entity.DownloadModel) v0_4.get(this.b)).getFilePath();
            if (v2_0.exists()) {
                com.yunke.common.net.entity.DownloadModel v0_8 = this.a;
                if (v0_8 != null) {
                    v1_0 = v0_8;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                }
                com.yunke.common.net.entity.DownloadModel v0_11 = ((com.yunke.common.net.entity.DownloadModel) v1_0.get(this.b));
                int v1_1 = v2_0.getPath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "audioFile.path");
                v0_11.setVoiceDuration(this.k(v1_1));
            }
            return v2_0.exists();
        } else {
            return 0;
        }
    }

    private final void h()
    {
        String v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
            v0_0 = 0;
        }
        String v0_4 = v0_0.get(this.b);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "downloadResuorces[downloadPosition]");
        String v0_1 = ((com.yunke.common.net.entity.DownloadModel) v0_4);
        String v1_6 = new java.io.File(v0_1.getFilePath());
        if ((v1_6.exists()) && (v1_6.canRead())) {
            boolean v2_4 = v0_1.getMediaType().equals("file");
            java.io.File v3_2 = v0_1.getMediaType().equals("voice");
            if ((v3_2 == null) || (v0_1.isInsertAlbum())) {
                if ((!v2_4) && (v3_2 == null)) {
                    java.io.FileInputStream v4_3 = new java.io.File(android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_PICTURES), com.yunke.common.b.b());
                } else {
                    v4_3 = new java.io.File(android.os.Environment.getExternalStorageDirectory(), "YunKeHelper");
                }
                if (!v4_3.exists()) {
                    v4_3.mkdirs();
                }
                if ((!v2_4) || (android.text.TextUtils.isEmpty(v0_1.getFileRemark()))) {
                    byte[] v5_6 = v0_1.getFileName();
                } else {
                    v5_6 = v0_1.getFileRemark();
                }
                java.io.File v6_3 = new java.io.File(v4_3.getPath(), v5_6);
                if ((!v6_3.exists()) || ((!v2_4) && (v3_2 == null))) {
                    java.io.File v3_3;
                    boolean v2_5 = v6_3.exists();
                    if (!v2_5) {
                        v3_3 = v6_3;
                    } else {
                        java.io.FileInputStream v4_5 = v4_3.getPath();
                        int v7_3 = new StringBuilder();
                        v7_3.append("tmp_");
                        v7_3.append(System.currentTimeMillis());
                        v7_3.append(95);
                        v7_3.append(v5_6);
                        v3_3 = new java.io.File(v4_5, v7_3.toString());
                    }
                    try {
                        java.io.FileInputStream v4_7 = new java.io.FileInputStream(v1_6);
                        String v1_10 = new java.io.FileOutputStream(v3_3);
                        byte[] v5_9 = new byte[1024];
                    } catch (Exception) {
                        v3_3.delete();
                    }
                    while(true) {
                        int v7_4 = v4_7.read(v5_9);
                        if (-1 == v7_4) {
                            break;
                        }
                        v1_10.write(v5_9, 0, v7_4);
                    }
                    v4_7.close();
                    v1_10.flush();
                    v1_10.close();
                    if (!v2_5) {
                        v0_1.setCopyFilePath(v6_3.getAbsolutePath());
                    } else {
                        v6_3.delete();
                        if (!v3_3.renameTo(v6_3)) {
                            v0_1.setCopyFilePath(v3_3.getAbsolutePath());
                        } else {
                            v0_1.setCopyFilePath(v6_3.getAbsolutePath());
                        }
                    }
                    com.yunke.common.utils.m.D(this, v0_1.getCopyFilePath());
                    return;
                } else {
                    v0_1.setCopyFilePath(v6_3.getAbsolutePath());
                    return;
                }
            }
        }
        return;
    }

    private final void i()
    {
        String v1_0 = this.b;
        boolean v2_0 = this.a;
        StringBuilder v3_0 = 0;
        if (!v2_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
            v2_0 = 0;
        }
        if (v1_0 >= v2_0.size()) {
            return;
        } else {
            String v1_1 = this.a;
            if (v1_1 != null) {
                v3_0 = v1_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
            }
            String v1_5 = ((com.yunke.common.net.entity.DownloadModel) v3_0.get(this.b)).getFilePath();
            if (v1_5 != null) {
                if (v1_5.length() != 0) {
                    boolean v2_3 = new java.io.File(v1_5);
                    if (!v2_3.exists()) {
                        return;
                    } else {
                        boolean v2_4 = v2_3.delete();
                        StringBuilder v3_3 = new StringBuilder();
                        v3_3.append("删除下载失败的文件: ");
                        v3_3.append(v1_5);
                        v3_3.append(", 删除结果: ");
                        v3_3.append(v2_4);
                        com.yunke.util.j.c("wxz", v3_3.toString());
                    }
                } else {
                }
            }
            return;
        }
    }

    private final void j()
    {
        String v3_54 = new StringBuilder();
        v3_54.append("-------downloadResuorces");
        String v4_0 = this.a;
        com.yunke.service.DownloadResourcesCallBack v6 = 0;
        if (v4_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
            v4_0 = 0;
        }
        v3_54.append(v4_0.size());
        com.yunke.util.j.c("wxz", v3_54.toString());
        String v3_17 = new StringBuilder();
        v3_17.append("----downloadPosition");
        v3_17.append(this.b);
        com.yunke.util.j.c("wxz", v3_17.toString());
        String v3_37 = this.b;
        String v7_2 = this.a;
        if (v7_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
            v7_2 = 0;
        }
        if (v3_37 < v7_2.size()) {
            String v3_49 = this.a;
            if (v3_49 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                v3_49 = 0;
            }
            if (!v3_49.isEmpty()) {
                String v3_58 = this.a;
                if (v3_58 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                    v3_58 = 0;
                }
                String v3_61 = ((com.yunke.common.net.entity.DownloadModel) v3_58.get(this.b)).getUrl();
                if ((v3_61 != null) && ((v3_61.length() != 0) && (!android.text.TextUtils.isEmpty(v3_61)))) {
                    int v8_16 = com.yunke.common.net.d.with();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_61, "urlStr");
                    String v3_65 = v8_16.downloadFile(kotlin.text.StringsKt.trim(v3_61).toString()).execute();
                    if (v3_65.body() != null) {
                        int v10_13;
                        boolean v9_31 = new StringBuilder();
                        v9_31.append("---下载成功---contentLength=");
                        int v10_12 = ((okhttp3.ResponseBody) v3_65.body());
                        if (v10_12 == 0) {
                            v10_13 = 0;
                        } else {
                            v10_13 = Long.valueOf(v10_12.contentLength());
                        }
                        v9_31.append(v10_13);
                        com.yunke.util.j.c("DownloadResourcesService", v9_31.toString());
                    }
                    if ((!v3_65.isSuccessful()) || (v3_65.body() == null)) {
                        this.i();
                        String v0_1 = com.yunke.service.DownloadResourcesService.f;
                        if (v0_1 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mCallBack");
                            v0_1 = 0;
                        }
                        v0_1.a("下载失败");
                        com.yunke.util.j.c("wxz", "-------DownloadResourcesService下载失败222不满足response.isSuccessful && response.body() != null");
                        t2.c.d().e("fl_loading");
                        return;
                    } else {
                        int v8_0 = this.b;
                        boolean v9_0 = this.a;
                        if (!v9_0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                            v9_0 = 0;
                        }
                        if (v8_0 < v9_0.size()) {
                            boolean v9_2 = this.a;
                            if (!v9_2) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                v9_2 = 0;
                            }
                            com.yunke.util.GsonUtils.a.d(v9_2.get(this.b));
                            boolean v9_4 = this.a;
                            if (!v9_4) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                v9_4 = 0;
                            }
                            boolean v9_9 = new java.io.FileOutputStream(new java.io.File(((com.yunke.common.net.entity.DownloadModel) v9_4.get(this.b)).getFilePath()));
                            String v3_0 = v3_65.body();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_0);
                            String v3_2 = ((okhttp3.ResponseBody) v3_0).byteStream();
                            int v8_5 = new byte[2048];
                            while(true) {
                                int v10_2 = v3_2.read(v8_5);
                                if (v10_2 == -1) {
                                    break;
                                }
                                v9_9.write(v8_5, 0, v10_2);
                            }
                            boolean v9_10 = this.a;
                            if (!v9_10) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                v9_10 = 0;
                            }
                            com.yunke.util.GsonUtils.a.d(v9_10.get(this.b));
                            v3_2.close();
                            String v3_3 = this.a;
                            if (v3_3 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                v3_3 = 0;
                            }
                            int v8_8 = "MaterialDownLoad";
                            if (!kotlin.jvm.internal.Intrinsics.areEqual("phrasery", ((com.yunke.common.net.entity.DownloadModel) v3_3.get(this.b)).getSourceType())) {
                                String v3_9 = this.a;
                                if (v3_9 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                    v3_9 = 0;
                                }
                                if (((com.yunke.common.net.entity.DownloadModel) v3_9.get(this.b)).isInsertAlbum()) {
                                    int v10_5;
                                    com.yunke.util.LogUtils.a.c("---素材下载的换个文件夹--");
                                    boolean v9_15 = android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_PICTURES);
                                    if (this.d) {
                                        v10_5 = com.yunke.common.b.b();
                                    } else {
                                        v10_5 = "MaterialDownLoad";
                                    }
                                    String v3_16 = new java.io.File(v9_15, v10_5);
                                    if (!v3_16.exists()) {
                                        v3_16.mkdirs();
                                    }
                                    boolean v9_17 = this.a;
                                    if (!v9_17) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                        v9_17 = 0;
                                    }
                                    boolean v9_20 = ((com.yunke.common.net.entity.DownloadModel) v9_17.get(this.b)).getFilePath();
                                    int v10_8 = new StringBuilder();
                                    v10_8.append(v3_16.getPath());
                                    v10_8.append(java.io.File.separator);
                                    String v3_20 = this.a;
                                    if (v3_20 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                        v3_20 = 0;
                                    }
                                    v10_8.append(((com.yunke.common.net.entity.DownloadModel) v3_20.get(this.b)).getFileName());
                                    this.g(v9_20, v10_8.toString());
                                }
                            } else {
                                this.h();
                            }
                            String v3_25 = this.a;
                            if (v3_25 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                v3_25 = 0;
                            }
                            if (!kotlin.jvm.internal.Intrinsics.areEqual("phrasery", ((com.yunke.common.net.entity.DownloadModel) v3_25.get(this.b)).getSourceType())) {
                                String v0_5 = this.a;
                                if (v0_5 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                    v0_5 = 0;
                                }
                                if (((com.yunke.common.net.entity.DownloadModel) v0_5.get(this.b)).getMediaType().equals("file")) {
                                    com.yunke.util.LogUtils.a.c("---素材下载的换个文件夹--file--");
                                    String v3_33 = android.os.Environment.getExternalStorageDirectory();
                                    if (this.d) {
                                        v8_8 = "YunKeHelper";
                                    } else {
                                    }
                                    String v0_12 = new java.io.File(v3_33, v8_8);
                                    if (!v0_12.exists()) {
                                        v0_12.mkdirs();
                                    }
                                    String v3_36 = new StringBuilder();
                                    v3_36.append(v0_12.getPath());
                                    int v8_10 = java.io.File.separator;
                                    v3_36.append(v8_10);
                                    boolean v9_23 = this.a;
                                    if (!v9_23) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                        v9_23 = 0;
                                    }
                                    v3_36.append(((com.yunke.common.net.entity.DownloadModel) v9_23.get(this.b)).getFileName());
                                    String v3_39 = v3_36.toString();
                                    if (com.yunke.common.net.PrivateDomainAddress.a.b()) {
                                        String v3_41 = new StringBuilder();
                                        v3_41.append(v0_12.getPath());
                                        v3_41.append(v8_10);
                                        String v0_14 = this.a;
                                        if (v0_14 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                            v0_14 = 0;
                                        }
                                        v3_41.append(((com.yunke.common.net.entity.DownloadModel) v0_14.get(this.b)).getFileRemark());
                                        v3_39 = v3_41.toString();
                                    }
                                    String v0_18 = this.a;
                                    if (v0_18 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                        v0_18 = 0;
                                    }
                                    this.g(((com.yunke.common.net.entity.DownloadModel) v0_18.get(this.b)).getFilePath(), v3_39);
                                }
                            }
                            String v0_22 = this.a;
                            if (v0_22 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                v0_22 = 0;
                            }
                            if (((com.yunke.common.net.entity.DownloadModel) v0_22.get(this.b)).getMediaType().equals("voice")) {
                                String v0_27 = this.a;
                                if (v0_27 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                    v0_27 = 0;
                                }
                                String v0_29 = ((com.yunke.common.net.entity.DownloadModel) v0_27.get(this.b));
                                String v3_45 = this.a;
                                if (v3_45 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                                    v3_45 = 0;
                                }
                                String v3_48 = ((com.yunke.common.net.entity.DownloadModel) v3_45.get(this.b)).getFilePath();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_48, "downloadResuorces[downloadPosition].filePath");
                                v0_29.setVoiceDuration(this.k(v3_48));
                            }
                            this.b = (this.b + 1);
                            com.yunke.util.j.c("wxz", "-------DownloadResources---downloadPosition++");
                            this.e();
                            return;
                        } else {
                            com.yunke.util.LogUtils.a.c("-----当前位置已经到达上限，在执行就报错了--111");
                            return;
                        }
                    }
                } else {
                    String v0_39 = com.yunke.service.DownloadResourcesService.f;
                    if (v0_39 != null) {
                        v6 = v0_39;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mCallBack");
                    }
                    v6.a("下载失败，下载链接为空");
                    return;
                }
            } else {
                String v0_41 = com.yunke.service.DownloadResourcesService.f;
                if (v0_41 != null) {
                    v6 = v0_41;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mCallBack");
                }
                v6.a("下载失败，下载对象为空");
                return;
            }
        } else {
            com.yunke.util.LogUtils.a.c("-----当前位置已经到达上限，在执行就报错了");
            return;
        }
    }

    private final String l(String p10)
    {
        boolean v2_0 = p10.substring((kotlin.text.StringsKt.lastIndexOf$default(p10, "/", 0, 0, 6, 0) + 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "this as java.lang.String).substring(startIndex)");
        if (kotlin.text.StringsKt.contains$default(v2_0, "?", 0, 2, 0)) {
            v2_0 = v2_0.substring(0, kotlin.text.StringsKt.indexOf$default(v2_0, "?", 0, 0, 6, 0));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        if ((!android.text.TextUtils.isEmpty(v2_0)) && (v2_0.length() >= 100)) {
            v2_0 = com.yunke.util.FileNameDecoder.a.c(v2_0);
        }
        if (!android.text.TextUtils.isEmpty(v2_0)) {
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

    public static final boolean m(android.content.Context p1, java.util.ArrayList p2, com.yunke.service.DownloadResourcesCallBack p3)
    {
        return com.yunke.service.DownloadResourcesService.e.d(p1, p2, p3);
    }

    public static final void n(android.content.Context p1, java.util.ArrayList p2, com.yunke.service.DownloadResourcesCallBack p3)
    {
        com.yunke.service.DownloadResourcesService.e.e(p1, p2, p3);
        return;
    }

    public static final void o(android.content.Context p1, boolean p2, java.util.ArrayList p3, com.yunke.service.DownloadResourcesCallBack p4)
    {
        com.yunke.service.DownloadResourcesService.e.f(p1, p2, p3, p4);
        return;
    }

    public static final void p(android.content.Context p6, boolean p7, java.util.ArrayList p8, boolean p9, com.yunke.service.DownloadResourcesCallBack p10)
    {
        com.yunke.service.DownloadResourcesService.e.g(p6, p7, p8, p9, p10);
        return;
    }

    public static final void q(android.content.Context p6, boolean p7, boolean p8, java.util.ArrayList p9, com.yunke.service.DownloadResourcesCallBack p10)
    {
        com.yunke.service.DownloadResourcesService.e.h(p6, p7, p8, p9, p10);
        return;
    }

    private final void r()
    {
        java.io.File v1_8;
        java.io.File v1_6 = this.getExternalFilesDir(android.os.Environment.DIRECTORY_DOWNLOADS);
        if (v1_6 == null) {
            v1_8 = 0;
        } else {
            v1_8 = v1_6.getPath();
        }
        java.util.Iterator v0_4 = new java.io.File(v1_8, "phrasery");
        if (v0_4.exists()) {
            java.util.Iterator v0_3 = kotlin.sequences.SequencesKt.filter(kotlin.io.FilesKt.walkTopDown(v0_4), new com.yunke.service.DownloadResourcesService$a((System.currentTimeMillis() - 604800000))).iterator();
            while (v0_3.hasNext()) {
                ((java.io.File) v0_3.next()).delete();
            }
        }
        return;
    }

    public final boolean g(String p10, String p11)
    {
        java.io.FileInputStream v0_0 = this.a;
        java.util.ArrayList v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
            v0_0 = 0;
        }
        if (((com.yunke.common.net.entity.DownloadModel) v0_0.get(this.b)).getMediaType().equals("image")) {
            StringBuilder v11_4 = new java.io.File(android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_PICTURES), com.yunke.common.b.b());
            if (!v11_4.exists()) {
                v11_4.mkdirs();
            }
            java.io.FileInputStream v0_13 = this.a;
            if (v0_13 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                v0_13 = 0;
            }
            java.io.FileInputStream v0_16;
            StringBuilder v3_5 = ((com.yunke.common.net.entity.DownloadModel) v0_13.get(this.b)).getFileName();
            if (v3_5 == null) {
                v0_16 = 0;
            } else {
                v0_16 = v3_5.substring(kotlin.text.StringsKt.lastIndexOf$default(v3_5, ".", 0, 0, 6, 0));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_16, "this as java.lang.String).substring(startIndex)");
            }
            StringBuilder v3_9 = new StringBuilder();
            v3_9.append(v11_4.getPath());
            v3_9.append(java.io.File.separator);
            v3_9.append(System.currentTimeMillis());
            v3_9.append(v0_16);
            p11 = v3_9.toString();
        } else {
            java.io.FileInputStream v0_5 = this.a;
            if (v0_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                v0_5 = 0;
            }
            if (((com.yunke.common.net.entity.DownloadModel) v0_5.get(this.b)).getMediaType().equals("video")) {
            }
        }
        java.io.FileInputStream v0_19 = new java.io.File(p10);
        if (v0_19.exists()) {
            if (v0_19.isFile()) {
                if (v0_19.canRead()) {
                    java.io.FileInputStream v0_24 = new java.io.FileInputStream(p10);
                    int v10_11 = new java.io.FileOutputStream(p11);
                    byte[] v4_5 = new byte[1024];
                    while(true) {
                        int v5_1 = v0_24.read(v4_5);
                        if (-1 == v5_1) {
                            break;
                        }
                        v10_11.write(v4_5, 0, v5_1);
                    }
                    v0_24.close();
                    v10_11.flush();
                    v10_11.close();
                    int v10_1 = this.a;
                    if (v10_1 != 0) {
                        v2 = v10_1;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
                    }
                    ((com.yunke.common.net.entity.DownloadModel) v2.get(this.b)).setCopyFilePath(p11);
                    com.yunke.common.utils.m.D(this, p11);
                    com.yunke.util.j.d("--copy成功，sendBroad");
                    return 1;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final int k(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "mp3FilePath");
        android.media.MediaPlayer v0_2 = new android.media.MediaPlayer();
        try {
            v0_2.setDataSource(p3);
            v0_2.prepare();
            int v3_5 = (v0_2.getDuration() / 1000);
        } catch (Exception) {
            if (v0_2.isPlaying()) {
                v0_2.stop();
            }
            v0_2.release();
            return -1;
        } catch (int v3_1) {
            if (v0_2.isPlaying()) {
                v0_2.stop();
            }
            v0_2.release();
            throw v3_1;
        }
        if (v0_2.isPlaying()) {
            v0_2.stop();
        }
        v0_2.release();
        return v3_5;
    }

    public void onDestroy()
    {
        super.onDestroy();
        this.b = 0;
        return;
    }

    protected void onHandleIntent(android.content.Intent p8)
    {
        String v1_0;
        this.b = 0;
        int v0_1 = 0;
        if (p8 == null) {
            v1_0 = 0;
        } else {
            v1_0 = p8.getParcelableArrayListExtra("data");
        }
        if (v1_0 == null) {
            v1_0 = new java.util.ArrayList();
        }
        com.yunke.util.GsonUtils v3_0;
        if (p8 == null) {
            v3_0 = 1;
        } else {
            v3_0 = p8.getBooleanExtra("sort", 1);
        }
        String v8_2;
        this.c = v3_0;
        if (p8 == null) {
            v8_2 = 1;
        } else {
            v8_2 = p8.getBooleanExtra("delete", 1);
        }
        this.d = v8_2;
        String v8_4 = new StringBuilder();
        v8_4.append("-------资源下载 copy 0 ");
        com.yunke.util.GsonUtils v3_4 = com.yunke.util.GsonUtils.a;
        v8_4.append(v3_4.d(v1_0));
        com.yunke.util.j.c("wxz", v8_4.toString());
        String v8_7 = new StringBuilder();
        v8_7.append("-------delete--");
        v8_7.append(this.d);
        v8_7.append("---sort--");
        v8_7.append(this.c);
        com.yunke.util.j.c("wxz", v8_7.toString());
        if (this.d) {
            com.yunke.util.j.d("-----删除----WeiXiaoZhu---YunKeHelper");
            com.yunke.common.utils.m.a(new java.io.File(android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_PICTURES), com.yunke.common.b.b()));
            com.yunke.common.utils.m.a(new java.io.File(android.os.Environment.getExternalStorageDirectory(), "YunKeHelper"));
        }
        if ((v1_0.size() > 1) && (this.c)) {
            String v8_17 = kotlin.collections.CollectionsKt.reversed(v1_0);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v8_17, "null cannot be cast to non-null type java.util.ArrayList<com.yunke.common.net.entity.DownloadModel>{ kotlin.collections.TypeAliasesKt.ArrayList<com.yunke.common.net.entity.DownloadModel> }");
            v1_0 = ((java.util.ArrayList) v8_17);
        }
        this.a = v1_0;
        String v8_19 = new StringBuilder();
        v8_19.append("-------资源下载 copy 1 ");
        String v1_5 = this.a;
        if (v1_5 != null) {
            v0_1 = v1_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("downloadResuorces");
        }
        v8_19.append(v3_4.d(v0_1));
        com.yunke.util.j.c("wxz", v8_19.toString());
        String v8_22 = new StringBuilder();
        v8_22.append("-------资源下载 copy 1 downloadPosition");
        v8_22.append(this.b);
        com.yunke.util.j.c("wxz", v8_22.toString());
        this.e();
        return;
    }
}
