package com.yunke.yunxiaozhi.common;
public final class AlbumImageSaver {
    private static final String ALBUM_DIR_NAME = "云小智";
    private static final String DEFAULT_MIME_TYPE = "image/png";
    private static final java.util.concurrent.atomic.AtomicInteger FILE_SEQ = None;
    private static final String TAG = "相册保存";

    static AlbumImageSaver()
    {
        com.yunke.yunxiaozhi.common.AlbumImageSaver.FILE_SEQ = new java.util.concurrent.atomic.AtomicInteger(0);
        return;
    }

    private AlbumImageSaver()
    {
        return;
    }

    static String buildFileName(String p3, long p4)
    {
        return new StringBuilder("yunxiaozhi_").append(new java.text.SimpleDateFormat("yyyyMMdd_HHmmss_SSS", java.util.Locale.US).format(new java.util.Date(p4))).append(com.yunke.yunxiaozhi.common.AlbumImageSaver.extensionForMimeType(p3)).toString();
    }

    private static void deleteQuietly(android.content.ContentResolver p1, android.net.Uri p2)
    {
        try {
            p1.delete(p2, 0, 0);
        } catch (Exception v1_1) {
            com.yunke.yunxiaozhi.common.XzLog.e("相册保存", "清理失败的相册占位记录异常", v1_1);
        }
        return;
    }

    static String extensionForMimeType(String p2)
    {
        String v2_1 = com.yunke.yunxiaozhi.common.AlbumImageSaver.normalizeMimeType(p2);
        v2_1.hashCode();
        int v1 = -1;
        switch (v2_1.hashCode()) {
            case -1487394660:
                if (v2_1.equals("image/jpeg")) {
                    v1 = 0;
                } else {
                }
                break;
            case -1487018032:
                if (v2_1.equals("image/webp")) {
                    v1 = 1;
                } else {
                }
                break;
            case -879272239:
                if (v2_1.equals("image/bmp")) {
                    v1 = 2;
                } else {
                }
                break;
            case -879267568:
                if (v2_1.equals("image/gif")) {
                    v1 = 3;
                } else {
                }
                break;
            case 1544502791:
                if (v2_1.equals("image/x-ms-bmp")) {
                    v1 = 4;
                } else {
                }
                break;
            default:
        }
        switch (v1) {
            case 0:
                return ".jpg";
            case 1:
                return ".webp";
            case 2:
            case 4:
                return ".bmp";
            case 3:
                return ".gif";
            default:
                return ".png";
        }
    }

    static String normalizeMimeType(String p1)
    {
        if (p1 != null) {
            String v1_1 = p1.trim().toLowerCase(java.util.Locale.US);
            if ("image/jpg".equals(v1_1)) {
                v1_1 = "image/jpeg";
            }
            return v1_1;
        } else {
            return "";
        }
    }

    public static com.yunke.yunxiaozhi.common.AlbumImageSaver$ParsedDataUrl parseDataUrl(String p11)
    {
        com.yunke.yunxiaozhi.common.AlbumImageSaver$ParsedDataUrl v0_0 = 0;
        if (p11 != null) {
            boolean v1_1 = p11.indexOf(44);
            if ((v1_1) && (v1_1 < (p11.length() - 1))) {
                int v2_0 = 0;
                boolean v4_1 = p11.substring(0, v1_1).trim();
                if (v4_1.regionMatches(1, 0, "data:", 0, 5)) {
                    boolean v4_3 = v4_1.substring(5).trim();
                    if (!v4_3.isEmpty()) {
                        boolean v4_4 = v4_3.split(";", -1);
                        String v6_2 = "";
                        int v5_6 = 0;
                        while (v2_0 < v4_4.length) {
                            String v7_3 = v4_4[v2_0].trim();
                            if (!"base64".equalsIgnoreCase(v7_3)) {
                                if ((v2_0 == 0) && (v7_3.contains("/"))) {
                                    v6_2 = v7_3;
                                }
                            } else {
                                v5_6 = 1;
                            }
                            v2_0++;
                        }
                        if (v5_6 != 0) {
                            int v2_1 = com.yunke.yunxiaozhi.common.AlbumImageSaver.normalizeMimeType(v6_2);
                            if ((v2_1.isEmpty()) || (v2_1.startsWith("image/"))) {
                                String v11_2 = p11.substring((v1_1 + 1)).trim();
                                if (!v11_2.isEmpty()) {
                                    v0_0 = new com.yunke.yunxiaozhi.common.AlbumImageSaver$ParsedDataUrl(v2_1, v11_2);
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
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
            return v0_0;
        } else {
            return 0;
        }
    }

    static String resolveMimeType(String p2, String p3)
    {
        String v2_1 = com.yunke.yunxiaozhi.common.AlbumImageSaver.normalizeMimeType(p2);
        if ((v2_1.isEmpty()) || (!v2_1.startsWith("image/"))) {
            String v2_2 = com.yunke.yunxiaozhi.common.AlbumImageSaver.normalizeMimeType(p3);
            if ((v2_2.isEmpty()) || (!v2_2.startsWith("image/"))) {
                return "image/png";
            } else {
                return v2_2;
            }
        } else {
            return v2_1;
        }
    }

    private static java.io.File resolveUniqueTargetFile(java.io.File p2, String p3, String p4)
    {
        java.io.File v0_1 = new java.io.File(p2, p3);
        if (v0_1.exists()) {
            String v4_1 = com.yunke.yunxiaozhi.common.AlbumImageSaver.extensionForMimeType(p4);
            if (p3.endsWith(v4_1)) {
                p3 = p3.substring(0, (p3.length() - v4_1.length()));
            }
            return new java.io.File(p2, new StringBuilder().append(p3).append("_").append(com.yunke.yunxiaozhi.common.AlbumImageSaver.FILE_SEQ.incrementAndGet()).append(v4_1).toString());
        } else {
            return v0_1;
        }
    }

    public static android.net.Uri saveDataUrlToAlbum(android.content.Context p7, String p8)
    {
        if (p7 != null) {
            String v1_1 = p7.getApplicationContext();
            android.net.Uri v7_7 = com.yunke.yunxiaozhi.common.AlbumImageSaver.parseDataUrl(p8);
            if (v7_7 != null) {
                try {
                    byte[] v2_0 = android.util.Base64.decode(v7_7.base64Body, 0);
                } catch (android.net.Uri v7_1) {
                    com.yunke.yunxiaozhi.common.XzLog.e("相册保存", "Base64 解码失败", v7_1);
                    return 0;
                }
                if ((v2_0 != null) && (v2_0.length != 0)) {
                    android.net.Uri v4_2 = new android.graphics.BitmapFactory$Options();
                    v4_2.inJustDecodeBounds = 1;
                    android.graphics.BitmapFactory.decodeByteArray(v2_0, 0, v2_0.length, v4_2);
                    if ((v4_2.outWidth > 0) && (v4_2.outHeight > 0)) {
                        String v3_3 = com.yunke.yunxiaozhi.common.AlbumImageSaver.resolveMimeType(v4_2.outMimeType, v7_7.mimeType);
                        android.net.Uri v7_3 = com.yunke.yunxiaozhi.common.AlbumImageSaver.buildFileName(v3_3, System.currentTimeMillis());
                        try {
                            if (android.os.Build$VERSION.SDK_INT < 29) {
                                return com.yunke.yunxiaozhi.common.AlbumImageSaver.saveViaLegacyStorage(v1_1, v2_0, v3_3, v7_3, v4_2.outWidth, v4_2.outHeight);
                            } else {
                                return com.yunke.yunxiaozhi.common.AlbumImageSaver.saveViaMediaStoreQ(v1_1, v2_0, v3_3, v7_3);
                            }
                        } catch (android.net.Uri v7_6) {
                            com.yunke.yunxiaozhi.common.XzLog.e("相册保存", "保存图片到相册失败", v7_6);
                            return 0;
                        }
                    } else {
                        com.yunke.yunxiaozhi.common.XzLog.e("相册保存", "字节数据不是有效图片");
                        return 0;
                    }
                } else {
                    com.yunke.yunxiaozhi.common.XzLog.e("相册保存", "解码后的图片数据为空");
                    return 0;
                }
            } else {
                com.yunke.yunxiaozhi.common.XzLog.e("相册保存", "dataUrl 格式不合法，无法保存");
                return 0;
            }
        } else {
            return 0;
        }
    }

    private static android.net.Uri saveViaLegacyStorage(android.content.Context p5, byte[] p6, String p7, String p8, int p9, int p10)
    {
        if (androidx.core.content.ContextCompat.checkSelfPermission(p5, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            int v3_1 = new java.io.File(android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_PICTURES), "云小智");
            if ((v3_1.exists()) || ((v3_1.mkdirs()) || (v3_1.isDirectory()))) {
                java.io.File v8_1 = com.yunke.yunxiaozhi.common.AlbumImageSaver.resolveUniqueTargetFile(v3_1, p8, p7);
                try {
                    String v0_6 = new java.io.FileOutputStream(v8_1);
                } catch (String v5_11) {
                    if (v8_1.exists()) {
                        v8_1.delete();
                    }
                    if (!(v5_11 instanceof java.io.IOException)) {
                        throw new java.io.IOException("写入相册文件失败", v5_11);
                    } else {
                        throw ((java.io.IOException) v5_11);
                    }
                }
                try {
                    v0_6.write(p6);
                    v0_6.flush();
                } catch (String v5_10) {
                    try {
                        v0_6.close();
                    } catch (android.net.Uri v6_4) {
                        v5_10.addSuppressed(v6_4);
                    }
                    throw v5_10;
                }
                v0_6.close();
                try {
                    String v0_8 = new android.content.ContentValues();
                    v0_8.put("title", v8_1.getName());
                    v0_8.put("_display_name", v8_1.getName());
                    v0_8.put("mime_type", p7);
                    v0_8.put("_data", v8_1.getAbsolutePath());
                    v0_8.put("_size", Integer.valueOf(p6.length));
                    v0_8.put("width", Integer.valueOf(p9));
                    v0_8.put("height", Integer.valueOf(p10));
                    String[] v9_5 = (System.currentTimeMillis() / 1000);
                    v0_8.put("date_added", Long.valueOf(v9_5));
                    v0_8.put("date_modified", Long.valueOf(v9_5));
                    android.net.Uri v6_1 = p5.getContentResolver().insert(android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI, v0_8);
                } catch (android.net.Uri v6_16) {
                    com.yunke.yunxiaozhi.common.XzLog.e("相册保存", "MediaStore 索引写入异常，回退交由媒体扫描器处理", v6_16);
                    v6_1 = 0;
                }
                String[] v10_1 = new String[1];
                v10_1[0] = v8_1.getAbsolutePath();
                String[] v9_1 = new String[1];
                v9_1[0] = p7;
                android.media.MediaScannerConnection.scanFile(p5, v10_1, v9_1, 0);
                com.yunke.yunxiaozhi.common.XzLog.i("相册保存", new StringBuilder("图片已保存至相册(Legacy): ").append(v8_1.getName()).toString());
                if (v6_1 == null) {
                    v6_1 = android.net.Uri.fromFile(v8_1);
                }
                return v6_1;
            } else {
                com.yunke.yunxiaozhi.common.XzLog.e("相册保存", new StringBuilder("创建相册目录失败: ").append(v3_1.getAbsolutePath()).toString());
                return 0;
            }
        } else {
            com.yunke.yunxiaozhi.common.XzLog.e("相册保存", "缺少 WRITE_EXTERNAL_STORAGE 权限，无法保存图片");
            return 0;
        }
    }

    private static android.net.Uri saveViaMediaStoreQ(android.content.Context p4, byte[] p5, String p6, String p7)
    {
        String v4_1 = p4.getContentResolver();
        String v0_1 = new android.content.ContentValues();
        v0_1.put("_display_name", p7);
        v0_1.put("mime_type", p6);
        v0_1.put("relative_path", new StringBuilder().append(android.os.Environment.DIRECTORY_PICTURES).append(java.io.File.separator).append("云小智").toString());
        v0_1.put("is_pending", Integer.valueOf(1));
        String v6_8 = v4_1.insert(android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI, v0_1);
        if (v6_8 != null) {
            try {
                Integer v3_0 = v4_1.openOutputStream(v6_8);
                try {
                    if (v3_0 != null) {
                        v3_0.write(p5);
                        v3_0.flush();
                        if (v3_0 != null) {
                            v3_0.close();
                        }
                        String v5_2 = new android.content.ContentValues();
                        v5_2.put("is_pending", Integer.valueOf(0));
                        v4_1.update(v6_8, v5_2, 0, 0);
                        com.yunke.yunxiaozhi.common.XzLog.i("相册保存", new StringBuilder("图片已保存至相册(API29+): ").append(p7).toString());
                        return v6_8;
                    } else {
                        com.yunke.yunxiaozhi.common.AlbumImageSaver.deleteQuietly(v4_1, v6_8);
                        if (v3_0 != null) {
                            v3_0.close();
                        }
                        return 0;
                    }
                } catch (String v5_4) {
                    if (v3_0 != null) {
                        try {
                            v3_0.close();
                        } catch (Throwable v7_1) {
                            v5_4.addSuppressed(v7_1);
                        }
                    }
                    throw v5_4;
                }
            } catch (String v5_5) {
                com.yunke.yunxiaozhi.common.AlbumImageSaver.deleteQuietly(v4_1, v6_8);
                if (!(v5_5 instanceof java.io.IOException)) {
                    throw new java.io.IOException("写入相册流失败", v5_5);
                } else {
                    throw ((java.io.IOException) v5_5);
                }
                return 0;
            }
        } else {
            com.yunke.yunxiaozhi.common.XzLog.e("相册保存", "MediaStore insert 返回 null");
            return 0;
        }
    }
}
