package com.yunke.lib_common.file;
public final class FileUtil {
    public static final com.yunke.lib_common.file.FileUtil INSTANCE = None;
    private static final String TAG = "FileUtil";

    static FileUtil()
    {
        com.yunke.lib_common.file.FileUtil.INSTANCE = new com.yunke.lib_common.file.FileUtil();
        return;
    }

    private FileUtil()
    {
        return;
    }

    public static synthetic void pcmToWav$default(com.yunke.lib_common.file.FileUtil p0, java.io.File p1, java.io.File p2, int p3, int p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 1;
        }
        p0.pcmToWav(p1, p2, p3, p4);
        return;
    }

    private final void writeInt(byte[] p2, int p3, int p4)
    {
        p2[p3] = ((byte) (p4 & 255));
        p2[(p3 + 1)] = ((byte) ((p4 >> 8) & 255));
        p2[(p3 + 2)] = ((byte) ((p4 >> 16) & 255));
        p2[(p3 + 3)] = ((byte) ((p4 >> 24) & 255));
        return;
    }

    private final void writeShort(byte[] p1, int p2, short p3)
    {
        p1[p2] = ((byte) (p3 & 255));
        p1[(p2 + 1)] = ((byte) ((p3 >> 8) & 255));
        return;
    }

    public final boolean copyFile(java.io.File p6, java.io.File p7)
    {
        p6.getClass();
        p7.getClass();
        try {
            if (p6.exists()) {
                if (!p7.exists()) {
                    Throwable v2_1 = p6.getAbsolutePath();
                    StringBuilder v4_1 = new StringBuilder("开始复制文件  ");
                    v4_1.append(v2_1);
                    com.yunke.lib_common.util.LogUtil.w("FileUtil", v4_1.toString());
                    java.io.FileOutputStream v0_3 = new java.io.FileOutputStream(p7);
                    try {
                        Throwable v7_2 = new java.io.FileInputStream(p6);
                    } catch (int v6_5) {
                        try {
                            throw v6_5;
                        } catch (Throwable v7_3) {
                            kotlin.io.CloseableKt.closeFinally(v0_3, v6_5);
                            throw v7_3;
                        }
                    }
                    int v6_2 = new byte[1024];
                    while(true) {
                        Throwable v2_2 = v7_2.read(v6_2);
                        if (v2_2 <= null) {
                            break;
                        }
                        v0_3.write(v6_2, 0, v2_2);
                    }
                    kotlin.io.CloseableKt.closeFinally(v7_2, 0);
                    kotlin.io.CloseableKt.closeFinally(v0_3, 0);
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } catch (int v6_6) {
            v6_6.printStackTrace();
            Throwable v7_5 = new StringBuilder("复制文件错误: ");
            v7_5.append(v6_6);
            com.yunke.lib_common.util.LogUtil.e("FileUtil", v7_5.toString());
        }
        return 1;
    }

    public final java.io.File copyFileToPrivateStorage(android.content.Context p12, android.net.Uri p13)
    {
        p13.getClass();
        if (p12 == null) {
            p12 = com.yunke.lib_common.BaseApplication.getContext();
        }
        String v8_0 = this.getFileNameFromUri(p12, p13);
        if (kotlin.text.StringsKt.isBlank(v8_0)) {
            String v8_1 = System.currentTimeMillis();
            StringBuilder v10_1 = new StringBuilder("unknown_file_");
            v10_1.append(v8_1);
            v8_0 = v10_1.toString();
        }
        if (kotlin.text.StringsKt.Y(v8_0, "primary:")) {
            v8_0 = kotlin.text.StringsKt.J(v8_0, "primary:");
        }
        StringBuilder v0_3 = new kotlin.text.Regex("[\\\\/:*?\"<>|]").replace(v8_0, "_");
        StringBuilder v5_4 = new StringBuilder("fileName: ");
        v5_4.append(v0_3);
        com.yunke.lib_common.util.LogUtil.w("copyFileToPrivateStorage", v5_4.toString());
        Object v11_9 = this.getCopyFileDir();
        if (!v11_9.exists()) {
            v11_9.mkdirs();
        }
        java.io.File v4_4 = new java.io.File(v11_9, v0_3);
        Object v11_10 = v4_4.getAbsolutePath();
        StringBuilder v0_5 = new StringBuilder("privateFile: ");
        v0_5.append(v11_10);
        com.yunke.lib_common.util.LogUtil.w("copyFileToPrivateStorage", v0_5.toString());
        Object v11_13 = p12.getContentResolver().openInputStream(p13);
        if (v11_13 != null) {
            try {
                kotlin.Result$Companion v12_3 = new java.io.FileOutputStream(v4_4);
                try {
                    kotlin.io.ByteStreamsKt.copyTo$default(v11_13, v12_3, 0, 2, 0);
                } catch (Throwable v13_2) {
                    try {
                        throw v13_2;
                    } catch (StringBuilder v0_7) {
                        kotlin.io.CloseableKt.closeFinally(v12_3, v13_2);
                        throw v0_7;
                    }
                }
                kotlin.io.CloseableKt.closeFinally(v12_3, 0);
                kotlin.io.CloseableKt.closeFinally(v11_13, 0);
                if (v4_4.exists()) {
                    if (v4_4.length() > 0) {
                        return v4_4;
                    } else {
                    }
                }
                Object v11_17 = v4_4.exists();
                kotlin.Result$Companion v12_5 = v4_4.length();
                StringBuilder v0_9 = new StringBuilder("copied file invalid, exists=");
                v0_9.append(v11_17);
                v0_9.append(" size=");
                v0_9.append(v12_5);
                com.yunke.lib_common.util.LogUtil.w("copyFileToPrivateStorage", v0_9.toString());
                try {
                    kotlin.Result.constructor-impl(Boolean.valueOf(v4_4.delete()));
                    return 0;
                } catch (Object v11_3) {
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v11_3));
                    return 0;
                }
            } catch (kotlin.Result$Companion v12_4) {
                try {
                    throw v12_4;
                } catch (Throwable v13_3) {
                    kotlin.io.CloseableKt.closeFinally(v11_13, v12_4);
                    throw v13_3;
                }
            }
        } else {
            Object v11_7 = new StringBuilder;
            v11_7("openInputStream returned null for uri=");
            v11_7.append(p13);
            com.yunke.lib_common.util.LogUtil.w("copyFileToPrivateStorage", v11_7.toString());
            return 0;
        }
    }

    public final void createFileOnSDCard(android.content.Context p4, String p5)
    {
        p4.getClass();
        p5.getClass();
        java.io.File v4_3 = p4.getExternalFilesDir(0);
        String v0_4 = new StringBuilder("fileDir=");
        v0_4.append(v4_3);
        com.yunke.lib_common.util.LogUtil.i("FileUtil", v0_4.toString());
        qq0.r("getSDPath=", this.getSDPath(), "FileUtil");
        if (v4_3 != null) {
            java.io.File v4_2 = new java.io.File(this.getSDPath(), p5);
            try {
                if (!v4_2.exists()) {
                    v4_2.createNewFile();
                    return;
                }
            } catch (java.io.IOException v3_3) {
                v3_3.printStackTrace();
            }
        }
        return;
    }

    public final java.io.File getCopyFileDir()
    {
        return this.getFile("copyFile");
    }

    public final String getDownloadPath()
    {
        String v0_2 = android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_DOWNLOADS).getAbsolutePath();
        v0_2.getClass();
        return v0_2;
    }

    public final java.io.File getFile(String p2)
    {
        p2.getClass();
        java.io.File v0_1 = new java.io.File(this.getFileDir(), p2);
        if (!v0_1.exists()) {
            v0_1.mkdirs();
        }
        return v0_1;
    }

    public final java.io.File getFileDir()
    {
        return com.yunke.lib_common.BaseApplication.getContext().getExternalFilesDir(android.os.Environment.DIRECTORY_DOCUMENTS);
    }

    public final String getFileNameFromUri(android.content.Context p10, android.net.Uri p11)
    {
        p11.getClass();
        android.database.Cursor v9_2 = p11.getPathSegments();
        v9_2.getClass();
        Throwable v0_6 = ((String) kotlin.collections.CollectionsKt.lastOrNull(v9_2));
        if (v0_6 == null) {
            v0_6 = "";
        }
        String v1 = v0_6;
        Throwable v0_1 = new StringBuilder("pathSegments=");
        v0_1.append(v9_2);
        v0_1.append("  lastSegment=");
        v0_1.append(v1);
        com.yunke.lib_common.util.LogUtil.w("FileUtil", v0_1.toString());
        android.database.Cursor v9_3 = p11.getScheme();
        Throwable v0_3 = new StringBuilder("uri.scheme=");
        v0_3.append(v9_3);
        com.yunke.lib_common.util.LogUtil.w("FileUtil", v0_3.toString());
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p11.getScheme(), "content")) {
            if (kotlin.text.StringsKt.Y(v1, "primary:")) {
                return v1.substring(8);
            }
        } else {
            if (p10 != null) {
                try {
                    android.content.ContentResolver v3_1 = p10.getContentResolver();
                } catch (Exception) {
                    com.yunke.lib_common.util.LogUtil.w("FileUtil", "Error getting filename from URI");
                    return v1;
                }
                if (v3_1 != null) {
                    android.database.Cursor v9_11 = v3_1.query(p11, 0, 0, 0, 0);
                    if (v9_11 != null) {
                        try {
                            String v10_5;
                            if (!v9_11.moveToFirst()) {
                                v10_5 = v1;
                            } else {
                                String v10_3 = v9_11.getColumnIndex("_display_name");
                                if (v10_3 == -1) {
                                } else {
                                    v10_5 = v9_11.getString(v10_3);
                                }
                            }
                        } catch (Throwable v0_7) {
                            String v10_4 = v0_7;
                            try {
                                throw v10_4;
                            } catch (Throwable v0_8) {
                                Throwable v11_2 = v0_8;
                                kotlin.io.CloseableKt.closeFinally(v9_11, v10_4);
                                throw v11_2;
                            }
                        }
                        kotlin.io.CloseableKt.closeFinally(v9_11, 0);
                        if (v10_5 != null) {
                            return v10_5;
                        }
                    }
                }
            }
        }
        return v1;
    }

    public final String getFilePath(android.content.Context p3, android.net.Uri p4)
    {
        p4.getClass();
        if (!kotlin.text.StringsKt.v(p4.getScheme(), "file")) {
            if (!android.provider.DocumentsContract.isDocumentUri(p3, p4)) {
                int v2_1 = this.getTempFileFromUri(p3, p4);
                if (v2_1 == 0) {
                    return 0;
                } else {
                    return v2_1.getAbsolutePath();
                }
            } else {
                return this.getFilePathFromDocumentUri(p3, p4);
            }
        } else {
            return p4.getPath();
        }
    }

    public final String getFilePathFromDocumentUri(android.content.Context p2, android.net.Uri p3)
    {
        p3.getClass();
        if ((android.provider.DocumentsContract.isDocumentUri(p2, p3)) && (kotlin.jvm.internal.Intrinsics.areEqual(p3.getAuthority(), "com.android.externalstorage.documents"))) {
            String v1_0 = android.provider.DocumentsContract.getDocumentId(p3);
            v1_0.getClass();
            String v1_1 = kotlin.text.StringsKt.S(v1_0, new String[] {":"}), 0, 6);
            if (kotlin.text.StringsKt.v("primary", ((String) v1_1.get(0)))) {
                String v2_7 = android.os.Environment.getExternalStorageDirectory().getPath();
                String v1_4 = v1_1.get(1);
                StringBuilder v3_5 = new StringBuilder();
                v3_5.append(v2_7);
                v3_5.append("/");
                v3_5.append(v1_4);
                return v3_5.toString();
            }
        }
        return 0;
    }

    public final String getFilePathFromUri(android.content.Context p8, android.net.Uri p9)
    {
        android.database.Cursor v8_1;
        p9.getClass();
        if (p8 == null) {
            v8_1 = 0;
        } else {
            Throwable v0_2 = p8.getContentResolver();
            if (v0_2 == null) {
            } else {
                v8_1 = v0_2.query(p9, new String[] {"_data"}), 0, 0, 0);
            }
        }
        if (v8_1 != null) {
            try {
                if (!v8_1.moveToFirst()) {
                    kotlin.io.CloseableKt.closeFinally(v8_1, 0);
                } else {
                    kotlin.Unit v7_3 = v8_1.getString(v8_1.getColumnIndexOrThrow("_data"));
                    kotlin.io.CloseableKt.closeFinally(v8_1, 0);
                    return v7_3;
                }
            } catch (Throwable v0_0) {
                kotlin.Unit v7_1 = v0_0;
                try {
                    throw v7_1;
                } catch (Throwable v0_1) {
                    Throwable v9_2 = v0_1;
                    kotlin.io.CloseableKt.closeFinally(v8_1, v7_1);
                    throw v9_2;
                }
            }
        }
        return 0;
    }

    public final String getLogPath()
    {
        String v2_3 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        String v0 = java.io.File.separator;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v2_3);
        v1_1.append(v0);
        v1_1.append(".yunke_log");
        v1_1.append(v0);
        v1_1.append("aioutbound");
        v1_1.append(v0);
        return v1_1.toString();
    }

    public final java.io.File getPicFileDir()
    {
        return this.getFile("pic");
    }

    public final String getRecordPath()
    {
        String v1_2 = this.getFile("Record").getPath();
        v1_2.getClass();
        return v1_2;
    }

    public final String getSDPath()
    {
        String v0_1 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        v0_1.getClass();
        return v0_1;
    }

    public final java.io.File getTempFileFromUri(android.content.Context p4, android.net.Uri p5)
    {
        p5.getClass();
        try {
            if (p4 != null) {
                Throwable v0_3 = p4.getContentResolver();
                if (v0_3 != null) {
                    java.io.InputStream v5_1 = v0_3.openInputStream(p5);
                    if (v5_1 != null) {
                        Throwable v4_2 = java.io.File.createTempFile("temp_", 0, p4.getCacheDir());
                        try {
                            v4_2.getClass();
                            Throwable v0_1 = new java.io.FileOutputStream(v4_2);
                            try {
                                kotlin.io.ByteStreamsKt.copyTo$default(v5_1, v0_1, 0, 2, 0);
                            } catch (Throwable v4_3) {
                                try {
                                    throw v4_3;
                                } catch (Throwable v1_1) {
                                    kotlin.io.CloseableKt.closeFinally(v0_1, v4_3);
                                    throw v1_1;
                                }
                            }
                            kotlin.io.CloseableKt.closeFinally(v0_1, 0);
                            kotlin.io.CloseableKt.closeFinally(v5_1, 0);
                            return v4_2;
                        } catch (Throwable v4_4) {
                            try {
                                throw v4_4;
                            } catch (Throwable v0_2) {
                                kotlin.io.CloseableKt.closeFinally(v5_1, v4_4);
                                throw v0_2;
                            }
                        }
                    } else {
                    }
                }
            }
        } catch (java.io.IOException) {
        }
        return 0;
    }

    public final void pcmToWav(java.io.File p12, java.io.File p13, int p14, int p15)
    {
        p12.getClass();
        p13.getClass();
        int v0_2 = (((p14 * p15) * 16) / 8);
        int v3_1 = ((int) p12.length());
        int v4_0 = (v3_1 + 36);
        byte[] v5_1 = new byte[44];
        v5_1[0] = 82;
        v5_1[1] = 73;
        v5_1[2] = 70;
        v5_1[3] = 70;
        this.writeInt(v5_1, 4, v4_0);
        v5_1[8] = 87;
        v5_1[9] = 65;
        v5_1[10] = 86;
        v5_1[11] = 69;
        v5_1[12] = 102;
        v5_1[13] = 109;
        v5_1[14] = 116;
        v5_1[15] = 32;
        this.writeInt(v5_1, 16, 16);
        this.writeShort(v5_1, 20, 1);
        this.writeShort(v5_1, 22, ((short) p15));
        this.writeInt(v5_1, 24, p14);
        this.writeInt(v5_1, 28, v0_2);
        this.writeShort(v5_1, 32, ((short) ((p15 * 16) / 8)));
        this.writeShort(v5_1, 34, 16);
        v5_1[36] = 100;
        v5_1[37] = 97;
        v5_1[38] = 116;
        v5_1[39] = 97;
        this.writeInt(v5_1, 40, v3_1);
        java.io.FileOutputStream v11_1 = new java.io.FileOutputStream;
        v11_1(p13);
        try {
            v11_1.write(v5_1);
            Throwable v13_2 = new java.io.FileInputStream(p12);
            try {
                kotlin.io.ByteStreamsKt.copyTo$default(v13_2, v11_1, 0, 2, 0);
            } catch (Throwable v12_2) {
                try {
                    throw v12_2;
                } catch (Throwable v14_9) {
                    kotlin.io.CloseableKt.closeFinally(v13_2, v12_2);
                    throw v14_9;
                }
            }
            kotlin.io.CloseableKt.closeFinally(v13_2, 0);
            kotlin.io.CloseableKt.closeFinally(v11_1, 0);
            return;
        } catch (Throwable v12_3) {
            try {
                throw v12_3;
            } catch (Throwable v13_3) {
                kotlin.io.CloseableKt.closeFinally(v11_1, v12_3);
                throw v13_3;
            }
        }
    }
}
