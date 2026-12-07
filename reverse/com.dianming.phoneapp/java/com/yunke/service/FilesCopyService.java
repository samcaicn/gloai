package com.yunke.service;
public final class FilesCopyService extends android.app.IntentService {
    public static final com.yunke.service.FilesCopyService$Companion e;
    private static com.yunke.service.FilesCopyCallBack f;
    private java.util.ArrayList a;
    private int b;
    private boolean c;
    private boolean d;

    static FilesCopyService()
    {
        com.yunke.service.FilesCopyService.e = new com.yunke.service.FilesCopyService$Companion(0);
        return;
    }

    public FilesCopyService()
    {
        super(com.yunke.service.DownloadResourcesService.getName());
        super.c = 1;
        return;
    }

    public static final synthetic void a(com.yunke.service.FilesCopyCallBack p0)
    {
        com.yunke.service.FilesCopyService.f = p0;
        return;
    }

    private final void b()
    {
        boolean v0_0 = this.a;
        String v2 = 0;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("files");
            v0_0 = 0;
        }
        if (v0_0.size() > 0) {
            boolean v0_6 = this.b;
            int v3 = this.a;
            if (v3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("files");
                v3 = 0;
            }
            if (v0_6 < v3.size()) {
                if (!this.d) {
                    this.c();
                    return;
                } else {
                    this.d();
                    return;
                }
            }
        }
        t2.c.d().e("fl_loading");
        boolean v0_2 = com.yunke.service.FilesCopyService.f;
        if (v0_2) {
            v2 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mCallBack");
        }
        v2.b();
        return;
    }

    private final void c()
    {
        com.yunke.service.FilesCopyCallBack v3 = 0;
        try {
            java.io.FileOutputStream v5_4 = this.a;
        } catch (Exception) {
            t2.c.d().e("fl_loading");
            String v0_1 = com.yunke.service.FilesCopyService.f;
            if (v0_1 != null) {
                v3 = v0_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mCallBack");
            }
            v3.a("资源异常");
            return;
        }
        if (v5_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("files");
            v5_4 = 0;
        }
        java.io.FileInputStream v4_1 = new java.io.File(((String) v5_4.get(this.b)));
        java.io.FileOutputStream v5_3 = new java.io.File(android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_PICTURES), com.yunke.common.b.b());
        if (!v5_3.exists()) {
            v5_3.mkdirs();
        }
        int v7_4 = this.a;
        if (v7_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("files");
            v7_4 = 0;
        }
        int v7_5 = v7_4.get(this.b);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_5, "files[copyPosition]");
        int v7_6 = ((String) v7_5);
        int v8_3 = this.a;
        if (v8_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("files");
            v8_3 = 0;
        }
        int v8_4 = v8_3.get(this.b);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "files[copyPosition]");
        int v2_7 = v7_6.substring(kotlin.text.StringsKt.lastIndexOf$default(((CharSequence) v8_4), ".", 0, 0, 6, 0));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "this as java.lang.String).substring(startIndex)");
        int v7_9 = new StringBuilder();
        v7_9.append(v5_3.getPath());
        v7_9.append(java.io.File.separator);
        v7_9.append(System.currentTimeMillis());
        v7_9.append(v2_7);
        int v2_8 = v7_9.toString();
        if ((v4_1.exists()) && (v4_1.isFile())) {
            if (v4_1.canRead()) {
                java.io.FileOutputStream v5_9 = this.a;
                if (v5_9 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("files");
                    v5_9 = 0;
                }
                java.io.FileInputStream v4_5 = new java.io.FileInputStream(((String) v5_9.get(this.b)));
                java.io.FileOutputStream v5_13 = new java.io.FileOutputStream(v2_8);
                byte[] v6_3 = new byte[1024];
                while(true) {
                    int v7_10 = v4_5.read(v6_3);
                    if (v7_10 == -1) {
                        break;
                    }
                    v5_13.write(v6_3, 0, v7_10);
                }
                v4_5.close();
                v5_13.flush();
                v5_13.close();
                com.yunke.common.utils.m.D(this, v2_8);
                this.b = (this.b + 1);
                this.b();
                return;
            } else {
            }
        }
        int v2_2 = com.yunke.service.FilesCopyService.f;
        if (v2_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mCallBack");
            v2_2 = 0;
        }
        v2_2.a("文件不存在");
        t2.c.d().e("fl_loading");
        return;
    }

    private final void d()
    {
        com.yunke.service.FilesCopyCallBack v3 = 0;
        java.io.FileOutputStream v5_9 = this.a;
        if (v5_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("files");
            v5_9 = 0;
        }
        java.io.FileInputStream v4_2 = new java.io.File(((String) v5_9.get(this.b)));
        int v7_2 = new java.io.File(android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_DOCUMENTS), com.yunke.common.b.b());
        if (!v7_2.exists()) {
            v7_2.mkdirs();
        }
        if (this.b == 0) {
            this.e(v7_2);
        }
        java.io.FileOutputStream v5_6 = this.a;
        if (v5_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("files");
            v5_6 = 0;
        }
        java.io.FileOutputStream v5_7 = v5_6.get(this.b);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_7, "files[copyPosition]");
        java.io.FileOutputStream v5_8 = ((String) v5_7);
        int v8_3 = this.a;
        if (v8_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("files");
            v8_3 = 0;
        }
        int v8_4 = v8_3.get(this.b);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "files[copyPosition]");
        int v0_9 = v5_8.substring(kotlin.text.StringsKt.lastIndexOf$default(((CharSequence) v8_4), ".", 0, 0, 6, 0));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "this as java.lang.String).substring(startIndex)");
        java.io.FileOutputStream v5_12 = new StringBuilder();
        v5_12.append(v7_2.getPath());
        v5_12.append(java.io.File.separator);
        v5_12.append(System.currentTimeMillis());
        v5_12.append(v0_9);
        int v0_10 = v5_12.toString();
        if ((v4_2.exists()) && (v4_2.isFile())) {
            if (v4_2.canRead()) {
                java.io.FileOutputStream v5_15 = this.a;
                if (v5_15 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("files");
                    v5_15 = 0;
                }
                java.io.FileInputStream v4_6 = new java.io.FileInputStream(((String) v5_15.get(this.b)));
                java.io.FileOutputStream v5_19 = new java.io.FileOutputStream(v0_10);
                byte[] v6_3 = new byte[1024];
                while(true) {
                    int v7_6 = v4_6.read(v6_3);
                    if (v7_6 == -1) {
                        break;
                    }
                    v5_19.write(v6_3, 0, v7_6);
                }
                v4_6.close();
                v5_19.flush();
                v5_19.close();
                com.yunke.common.utils.m.D(this, v0_10);
                this.b = (this.b + 1);
                this.b();
                return;
            } else {
            }
        }
        int v0_2 = com.yunke.service.FilesCopyService.f;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mCallBack");
            v0_2 = 0;
        }
        v0_2.a("文件不存在");
        t2.c.d().e("fl_loading");
        return;
    }

    private final void e(java.io.File p10)
    {
        try {
            if ((p10.exists()) && (p10.isDirectory())) {
                java.io.File[] v0_2 = p10.listFiles();
                if (v0_2 != null) {
                    int v1 = v0_2.length;
                    int v3 = 0;
                    while (v3 < v1) {
                        String v4_0 = v0_2[v3];
                        if (!v4_0.isFile()) {
                            if (v4_0.isDirectory()) {
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "file");
                                this.e(v4_0);
                                v4_0.delete();
                            }
                        } else {
                            if (v4_0.delete()) {
                                String v5_4 = p10.getPath();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "directory.path");
                                String v6_2 = android.os.Environment.getExternalStorageDirectory().getPath();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "getExternalStorageDirectory().path");
                                if (kotlin.text.StringsKt.contains$default(v5_4, v6_2, 0, 2, 0)) {
                                    com.yunke.common.utils.m.D(this, v4_0.getAbsolutePath());
                                }
                            }
                        }
                        v3++;
                    }
                }
            }
        } catch (Exception) {
        }
        return;
    }

    public static final void f(android.content.Context p1, java.util.ArrayList p2, com.yunke.service.FilesCopyCallBack p3)
    {
        com.yunke.service.FilesCopyService.e.d(p1, p2, p3);
        return;
    }

    public static final void g(android.content.Context p1, java.util.ArrayList p2, com.yunke.service.FilesCopyCallBack p3)
    {
        com.yunke.service.FilesCopyService.e.e(p1, p2, p3);
        return;
    }

    protected void onHandleIntent(android.content.Intent p5)
    {
        java.util.ArrayList v0_0;
        if (p5 == null) {
            v0_0 = 0;
        } else {
            v0_0 = p5.getStringArrayListExtra("data");
        }
        if (v0_0 == null) {
            v0_0 = new java.util.ArrayList();
        }
        boolean v2_0;
        if (p5 == null) {
            v2_0 = 1;
        } else {
            v2_0 = p5.getBooleanExtra("sort", 1);
        }
        this.c = v2_0;
        boolean v2_2 = 0;
        if (p5 != null) {
            v2_2 = p5.getBooleanExtra("saveToDocuments", 0);
        }
        this.d = v2_2;
        if ((v0_0.size() > 1) && (this.c)) {
            java.util.List v5_3 = kotlin.collections.CollectionsKt.reversed(v0_0);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_3, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
            v0_0 = ((java.util.ArrayList) v5_3);
        }
        this.a = v0_0;
        this.b();
        return;
    }
}
