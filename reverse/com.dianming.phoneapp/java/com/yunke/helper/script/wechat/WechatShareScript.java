package com.yunke.helper.script.wechat;
public final class WechatShareScript {
    public static final com.yunke.helper.script.wechat.WechatShareScript a;
    public static final int b;

    static WechatShareScript()
    {
        com.yunke.helper.script.wechat.WechatShareScript.a = new com.yunke.helper.script.wechat.WechatShareScript();
        return;
    }

    private WechatShareScript()
    {
        return;
    }

    public static synthetic void a()
    {
        com.yunke.helper.script.wechat.WechatShareScript.j();
        return;
    }

    private final android.content.Intent d(String p5)
    {
        android.content.Intent v0_1 = new android.content.Intent("android.intent.action.SEND");
        v0_1.addFlags(268435456);
        v0_1.setComponent(new android.content.ComponentName("com.tencent.mm", "com.tencent.mm.ui.tools.ShareImgUI"));
        v0_1.setType("text/plain");
        v0_1.putExtra("android.intent.extra.TEXT", p5);
        v0_1.addFlags(1);
        return v0_1;
    }

    private final String f(java.io.File p5)
    {
        String v5_1 = p5.getName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "file.name");
        String v5_37 = v5_1.toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_37, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if ((!kotlin.text.StringsKt.endsWith$default(v5_37, ".jpg", 0, 2, 0)) && (!kotlin.text.StringsKt.endsWith$default(v5_37, ".jpeg", 0, 2, 0))) {
            if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".png", 0, 2, 0)) {
                if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".gif", 0, 2, 0)) {
                    if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".webp", 0, 2, 0)) {
                        if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".bmp", 0, 2, 0)) {
                            if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".mp4", 0, 2, 0)) {
                                if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".avi", 0, 2, 0)) {
                                    if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".mov", 0, 2, 0)) {
                                        if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".wmv", 0, 2, 0)) {
                                            if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".flv", 0, 2, 0)) {
                                                if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".mkv", 0, 2, 0)) {
                                                    if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".3gp", 0, 2, 0)) {
                                                        if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".mp3", 0, 2, 0)) {
                                                            if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".wav", 0, 2, 0)) {
                                                                if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".aac", 0, 2, 0)) {
                                                                    if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".ogg", 0, 2, 0)) {
                                                                        if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".flac", 0, 2, 0)) {
                                                                            if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".m4a", 0, 2, 0)) {
                                                                                if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".pdf", 0, 2, 0)) {
                                                                                    if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".doc", 0, 2, 0)) {
                                                                                        if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".docx", 0, 2, 0)) {
                                                                                            if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".xls", 0, 2, 0)) {
                                                                                                if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".xlsx", 0, 2, 0)) {
                                                                                                    if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".ppt", 0, 2, 0)) {
                                                                                                        if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".pptx", 0, 2, 0)) {
                                                                                                            if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".txt", 0, 2, 0)) {
                                                                                                                if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".rtf", 0, 2, 0)) {
                                                                                                                    if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".zip", 0, 2, 0)) {
                                                                                                                        if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".rar", 0, 2, 0)) {
                                                                                                                            if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".7z", 0, 2, 0)) {
                                                                                                                                if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".tar", 0, 2, 0)) {
                                                                                                                                    if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".gz", 0, 2, 0)) {
                                                                                                                                        if (!kotlin.text.StringsKt.endsWith$default(v5_37, ".apk", 0, 2, 0)) {
                                                                                                                                            return "application/octet-stream";
                                                                                                                                        } else {
                                                                                                                                            return "application/vnd.android.package-archive";
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        return "application/gzip";
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    return "application/x-tar";
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                return "application/x-7z-compressed";
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            return "application/x-rar-compressed";
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        return "application/zip";
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    return "application/rtf";
                                                                                                                }
                                                                                                            } else {
                                                                                                                return "text/plain";
                                                                                                            }
                                                                                                        } else {
                                                                                                            return "application/vnd.openxmlformats-officedocument.presentationml.presentation";
                                                                                                        }
                                                                                                    } else {
                                                                                                        return "application/vnd.ms-powerpoint";
                                                                                                    }
                                                                                                } else {
                                                                                                    return "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
                                                                                                }
                                                                                            } else {
                                                                                                return "application/vnd.ms-excel";
                                                                                            }
                                                                                        } else {
                                                                                            return "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
                                                                                        }
                                                                                    } else {
                                                                                        return "application/msword";
                                                                                    }
                                                                                } else {
                                                                                    return "application/pdf";
                                                                                }
                                                                            } else {
                                                                                return "audio/mp4";
                                                                            }
                                                                        } else {
                                                                            return "audio/flac";
                                                                        }
                                                                    } else {
                                                                        return "audio/ogg";
                                                                    }
                                                                } else {
                                                                    return "audio/aac";
                                                                }
                                                            } else {
                                                                return "audio/wav";
                                                            }
                                                        } else {
                                                            return "audio/mpeg";
                                                        }
                                                    } else {
                                                        return "video/3gpp";
                                                    }
                                                } else {
                                                    return "video/x-matroska";
                                                }
                                            } else {
                                                return "video/x-flv";
                                            }
                                        } else {
                                            return "video/x-ms-wmv";
                                        }
                                    } else {
                                        return "video/quicktime";
                                    }
                                } else {
                                    return "video/avi";
                                }
                            } else {
                                return "video/mp4";
                            }
                        } else {
                            return "image/bmp";
                        }
                    } else {
                        return "image/webp";
                    }
                } else {
                    return "image/gif";
                }
            } else {
                return "image/png";
            }
        } else {
            return "image/jpeg";
        }
    }

    public static synthetic void i(com.yunke.helper.script.wechat.WechatShareScript p0, com.yunke.helper.script.wechat.WechatShareScript$ShareType p1, String p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.h(p1, p2, p3);
        return;
    }

    private static final void j()
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_menu_home_move", com.yunke.helper.UiApp.mContext);
        return;
    }

    public static synthetic Object o(com.yunke.helper.script.wechat.WechatShareScript p0, String p1, Boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = Boolean.FALSE;
        }
        return p0.n(p1, p2, p3);
    }

    public final String b(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "path");
        StringBuilder v0_7 = new java.io.File(p4);
        if (v0_7.exists()) {
            String v4_10 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_10, "mContext");
            String v4_1 = this.g(v4_10, v0_7, com.yunke.helper.script.wechat.WechatShareScript$ShareType.f.b());
            if (v4_1 != null) {
                try {
                    ((android.content.ClipboardManager) com.yunke.helper.UiApp.mContext.getSystemService(android.content.ClipboardManager)).setPrimaryClip(android.content.ClipData.newUri(com.yunke.helper.UiApp.mContext.getContentResolver(), "share_file", v4_1));
                    StringBuilder v0_6 = new StringBuilder();
                    v0_6.append("--copyUriToClipboard--ok--");
                    v0_6.append(v4_1);
                    com.yunke.util.j.d(v0_6.toString());
                    return "";
                } catch (String v4_4) {
                    StringBuilder v0_8 = v4_4.getMessage();
                    String v1_8 = new StringBuilder();
                    v1_8.append("--copyUriToClipboard--fail--");
                    v1_8.append(v0_8);
                    com.yunke.util.j.d(v1_8.toString());
                    String v4_6 = v4_4.getMessage();
                    StringBuilder v0_11 = new StringBuilder();
                    v0_11.append("剪贴板写入失败:");
                    v0_11.append(v4_6);
                    return v0_11.toString();
                }
            } else {
                return "文件写入系统媒体库失败";
            }
        } else {
            return "文件不存在";
        }
    }

    public final android.content.Intent c(android.content.Context p8, android.net.Uri p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "shareFileUri");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "type");
        android.content.Intent v0_4 = new android.content.Intent();
        v0_4.setAction("android.intent.action.SEND");
        v0_4.addFlags(268435456);
        v0_4.addCategory("android.intent.category.DEFAULT");
        v0_4.setComponent(new android.content.ComponentName("com.tencent.mm", "com.tencent.mm.ui.tools.ShareImgUI"));
        v0_4.setAction("android.intent.action.SEND");
        v0_4.addCategory("android.intent.category.DEFAULT");
        v0_4.setType(p10);
        v0_4.putExtra("android.intent.extra.STREAM", p9);
        v0_4.addFlags(268435456);
        v0_4.addFlags(1);
        java.util.Iterator v1_1 = p8.getPackageManager().queryIntentActivities(v0_4, 65536);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "context\n                …nager.MATCH_DEFAULT_ONLY)");
        java.util.Iterator v1_2 = v1_1.iterator();
        while (v1_2.hasNext()) {
            p8.grantUriPermission(((android.content.pm.ResolveInfo) v1_2.next()).activityInfo.packageName, p9, 1);
        }
        return v0_4;
    }

    public final android.net.Uri e(android.content.Context p8, String p9, android.net.Uri p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "collection");
        java.io.Closeable v8_1 = p8.getContentResolver().query(p10, 0, "_display_name = ?", new String[] {p9}), 0);
        if (v8_1 != null) {
            java.io.Closeable v8_2 = ((java.io.Closeable) v8_1);
            try {
                Throwable v10_2 = ((android.database.Cursor) v8_2);
            } catch (Throwable v0_3) {
                Throwable v9_2 = v0_3;
                try {
                    throw v9_2;
                } catch (Throwable v0_4) {
                    Throwable v10_3 = v0_4;
                    kotlin.io.CloseableKt.closeFinally(v8_2, v9_2);
                    throw v10_3;
                }
            }
            if (!v10_2.moveToFirst()) {
                kotlin.io.CloseableKt.closeFinally(v8_2, 0);
            } else {
                Throwable v10_4 = android.content.ContentUris.withAppendedId(p10, v10_2.getLong(v10_2.getColumnIndexOrThrow("_id")));
                kotlin.io.CloseableKt.closeFinally(v8_2, 0);
                return v10_4;
            }
        }
        return 0;
    }

    public final android.net.Uri g(android.content.Context p12, java.io.File p13, String p14)
    {
        java.io.FileInputStream v0_8;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "file");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "mimeType");
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p14, "*/*")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p14, com.yunke.helper.script.wechat.WechatShareScript$ShareType.f.b()))) {
            v0_8 = p14;
        } else {
            v0_8 = this.f(p13);
        }
        int v1_0 = p13.getAbsolutePath();
        int v2_1 = new StringBuilder();
        v2_1.append("----file---");
        v2_1.append(v1_0);
        v2_1.append("----originalMimeType--");
        v2_1.append(p14);
        v2_1.append("----actualMimeType--");
        v2_1.append(v0_8);
        com.yunke.util.j.d(v2_1.toString());
        if (android.os.Build$VERSION.SDK_INT < 29) {
            return 0;
        } else {
            android.net.Uri v4_3;
            if (!kotlin.text.StringsKt.startsWith$default(v0_8, "image/", 0, 2, 0)) {
                if (!kotlin.text.StringsKt.startsWith$default(v0_8, "video/", 0, 2, 0)) {
                    if (!kotlin.text.StringsKt.startsWith$default(v0_8, "audio/", 0, 2, 0)) {
                        v4_3 = com.yunke.helper.script.wechat.a.a();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "EXTERNAL_CONTENT_URI");
                    } else {
                        v4_3 = android.provider.MediaStore$Audio$Media.EXTERNAL_CONTENT_URI;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "EXTERNAL_CONTENT_URI");
                    }
                } else {
                    v4_3 = android.provider.MediaStore$Video$Media.EXTERNAL_CONTENT_URI;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "EXTERNAL_CONTENT_URI");
                }
            } else {
                v4_3 = android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "EXTERNAL_CONTENT_URI");
            }
            String v8_1;
            android.content.ContentValues v7_1 = p13.getName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "file.name");
            android.content.ContentValues v7_2 = this.e(p12, v7_1, v4_3);
            if (v7_2 == null) {
                v8_1 = 0;
            } else {
                v8_1 = 1;
            }
            String v9_1 = new StringBuilder();
            v9_1.append("---existingUri--");
            v9_1.append(v8_1);
            com.yunke.util.j.d(v9_1.toString());
            if (v7_2 == null) {
                Throwable v14_1;
                android.content.ContentValues v7_4 = new android.content.ContentValues();
                v7_4.put("_display_name", p13.getName());
                v7_4.put("mime_type", v0_8);
                if (!kotlin.text.StringsKt.startsWith$default(v0_8, "image/", 0, 2, 0)) {
                    if (!kotlin.text.StringsKt.startsWith$default(v0_8, "video/", 0, 2, 0)) {
                        if (!kotlin.text.StringsKt.startsWith$default(v0_8, "audio/", 0, 2, 0)) {
                            v14_1 = android.os.Environment.DIRECTORY_DOWNLOADS;
                        } else {
                            v14_1 = android.os.Environment.DIRECTORY_MUSIC;
                        }
                    } else {
                        v14_1 = android.os.Environment.DIRECTORY_MOVIES;
                    }
                } else {
                    v14_1 = android.os.Environment.DIRECTORY_PICTURES;
                }
                v7_4.put("relative_path", v14_1);
                String v12_1 = p12.getContentResolver();
                Throwable v14_2 = v12_1.insert(v4_3, v7_4);
                if (v14_2 != null) {
                    com.yunke.util.j.d("---newUri?.let--");
                    String v12_2 = v12_1.openOutputStream(v14_2);
                    if (v12_2 != null) {
                        try {
                            java.io.FileInputStream v0_5 = new java.io.FileInputStream(p13);
                            try {
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_2, "outputStream");
                                kotlin.io.ByteStreamsKt.copyTo$default(v0_5, v12_2, 0, 2, 0);
                            } catch (Throwable v13_2) {
                                try {
                                    throw v13_2;
                                } catch (Throwable v14_3) {
                                    kotlin.io.CloseableKt.closeFinally(v0_5, v13_2);
                                    throw v14_3;
                                }
                            }
                            kotlin.io.CloseableKt.closeFinally(v0_5, 0);
                            kotlin.io.CloseableKt.closeFinally(v12_2, 0);
                        } catch (Throwable v13_3) {
                            try {
                                throw v13_3;
                            } catch (Throwable v14_4) {
                                kotlin.io.CloseableKt.closeFinally(v12_2, v13_3);
                                throw v14_4;
                            }
                        }
                    }
                }
                String v12_4 = new StringBuilder();
                v12_4.append("--newUri--");
                v12_4.append(v14_2);
                com.yunke.util.j.d(v12_4.toString());
                return v14_2;
            } else {
                return v7_2;
            }
        }
    }

    public final void h(com.yunke.helper.script.wechat.WechatShareScript$ShareType p10, String p11, boolean p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "content");
        String v0_9 = new StringBuilder();
        v0_9.append("--type--");
        v0_9.append(p10);
        v0_9.append("--content:---");
        v0_9.append(p11);
        v0_9.append("--isAccessibility--");
        v0_9.append(p12);
        com.yunke.util.j.d(v0_9.toString());
        if (com.yunke.helper.util.g.P()) {
            String v10_12 = com.yunke.helper.script.wechat.WechatShareScript$WhenMappings.a[p10.ordinal()];
            kotlin.Unit v2 = 0;
            if (v10_12 == 1) {
                if (p12 != null) {
                    com.yunke.helper.script.CoroutineScriptExecutor.a.g(new com.yunke.helper.script.wechat.WechatShareScript$a(p11, 0), "分享素材");
                } else {
                    com.yunke.helper.UiApp.mContext.startActivity(this.d(p11));
                }
            } else {
                if (v10_12 == 2) {
                    String v10_15 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_15, "mContext");
                    String v0_8 = com.yunke.helper.script.wechat.WechatShareScript$ShareType.c;
                    String v10_16 = this.g(v10_15, new java.io.File(p11), v0_8.b());
                    if (v10_16 != null) {
                        if (p12 != null) {
                            com.yunke.helper.script.CoroutineScriptExecutor.a.g(new com.yunke.helper.script.wechat.WechatShareScript$b(v10_16, 0), "分享素材");
                        } else {
                            com.yunke.helper.script.CoroutineScriptExecutor v11_12 = com.yunke.helper.UiApp.mContext;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_12, "mContext");
                            v11_12.startActivity(com.yunke.helper.script.wechat.WechatShareScript.a.c(v11_12, v10_16, v0_8.b()));
                        }
                        v2 = kotlin.Unit.INSTANCE;
                    }
                    if (v2 == null) {
                        com.yunke.common.util.a.b(com.yunke.helper.UiApp.mContext, "图片获取失败!");
                    }
                } else {
                    if (v10_12 == 3) {
                        if (p12 != null) {
                            com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.script.wechat.WechatShareScript$c(0), "分享素材");
                        } else {
                            String v10_22 = com.blankj.utilcode.util.s1.b(new java.io.File(p11));
                            com.yunke.helper.script.CoroutineScriptExecutor v11_16 = com.yunke.helper.UiApp.mContext;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_16, "mContext");
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_22, "muri");
                            v11_16.startActivity(this.c(v11_16, v10_22, com.yunke.helper.script.wechat.WechatShareScript$ShareType.e.b()));
                        }
                    } else {
                        if (v10_12 == 4) {
                            if (p12 != null) {
                                String v10_3 = p11.substring((kotlin.text.StringsKt.lastIndexOf$default(p11, "/", 0, 0, 6, 0) + 1));
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_3, "this as java.lang.String).substring(startIndex)");
                                if (v10_3 == null) {
                                    v10_3 = "";
                                }
                                com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.script.wechat.WechatShareScript$d(v10_3, 0), "分享素材");
                            } else {
                                String v10_6 = com.blankj.utilcode.util.s1.b(new java.io.File(p11));
                                com.yunke.helper.script.CoroutineScriptExecutor v11_3 = com.yunke.helper.UiApp.mContext;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_3, "mContext");
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_6, "muri");
                                v11_3.startActivity(this.c(v11_3, v10_6, com.yunke.helper.script.wechat.WechatShareScript$ShareType.f.b()));
                            }
                        }
                    }
                }
            }
            new android.os.Handler().postDelayed(new com.yunke.helper.script.wechat.b(), 1000);
            return;
        } else {
            com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
            return;
        }
    }

    public final Object k(kotlin.coroutines.Continuation p10)
    {
        String v0_3;
        if (!(p10 instanceof com.yunke.helper.script.wechat.WechatShareScript$e)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatShareScript$e(this, p10);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatShareScript$e) p10);
            com.yunke.helper.script.util.WechatChattingManager v1_3 = ((com.yunke.helper.script.wechat.WechatShareScript$e) p10).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatShareScript$e) p10).c = (v1_3 - -2147483648);
            }
        }
        int v4_0 = v0_3;
        String v10_1 = v4_0.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.util.WechatChattingManager v1_1 = v4_0.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            v4_0.c = 1;
            v10_1 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "相册", 0, v4_0, 2, 0);
            if (v10_1 != v0_1) {
                if (!((Boolean) v10_1).booleanValue()) {
                    return "查找相册失败";
                } else {
                    v4_0.c = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1500, v4_0) != v0_1) {
                        v4_0.c = 3;
                        v10_1 = com.yunke.helper.script.util.WechatChattingManager.p(com.yunke.helper.script.util.WechatChattingManager.a, 0, 1, 0, 0, v4_0, 12, 0);
                        if (v10_1 == v0_1) {
                            return v0_1;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v10_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v10_1);
                    }
                }
            }
        }
        if (v10_1 != null) {
            return "发送失败";
        } else {
            return "";
        }
    }

    public final void l(android.content.Context p5, android.net.Uri p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "uri");
        android.content.Intent v0_3 = new android.content.Intent();
        v0_3.setComponent(new android.content.ComponentName("com.tencent.mm", "com.tencent.mm.ui.tools.ShareToTimeLineUI"));
        v0_3.setAction("android.intent.action.SEND");
        v0_3.setType("image/*");
        v0_3.putExtra("android.intent.extra.STREAM", p6);
        v0_3.addFlags(1);
        p5.startActivity(v0_3);
        return;
    }

    public final void m(android.content.Context p5, java.util.ArrayList p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "uris");
        android.content.Intent v0_3 = new android.content.Intent();
        v0_3.setComponent(new android.content.ComponentName("com.tencent.mm", "com.tencent.mm.ui.tools.ShareImgUI"));
        v0_3.setAction("android.intent.action.SEND_MULTIPLE");
        v0_3.setType("image/*");
        v0_3.putParcelableArrayListExtra("android.intent.extra.STREAM", p6);
        p5.startActivity(v0_3);
        return;
    }

    public final Object n(String p18, Boolean p19, kotlin.coroutines.Continuation p20)
    {
        String v1_1;
        if (!(p20 instanceof com.yunke.helper.script.wechat.WechatShareScript$f)) {
            v1_1 = new com.yunke.helper.script.wechat.WechatShareScript$f(this, p20);
        } else {
            v1_1 = ((com.yunke.helper.script.wechat.WechatShareScript$f) p20);
            com.yunke.helper.script.wechat.WechatShareScript v2_2 = ((com.yunke.helper.script.wechat.WechatShareScript$f) p20).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatShareScript$f) p20).e = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatShareScript$f v6 = v1_1;
        int v20_1;
        Object v0_20;
        int v4_1;
        int v15;
        int v7_3;
        Boolean v3_2;
        Object v0_1 = v6.c;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                if (p18.length() != 0) {
                    v0_20 = p18;
                    v6.a = p18;
                    v3_2 = p19;
                    v6.b = p19;
                    v6.e = 1;
                    if (kotlinx.coroutines.DelayKt.delay(500, v6) != v1_2) {
                        int v7_8 = com.yunke.rpa.api.By.a.q("EditText");
                        v6.a = v0_20;
                        v6.b = v3_2;
                        v6.e = 2;
                        v20_1 = 1;
                        int v7_9 = v7_8.l0(100, v6);
                        if (v7_9 != v1_2) {
                            v7_3 = v0_20;
                            v0_1 = v7_9;
                            if (v0_1 != null) {
                                v4_1 = v7_3;
                                Object v0_5 = com.yunke.rpa.api.By.a.q("EditText");
                                v6.a = v4_1;
                                v6.b = v3_2;
                                v6.e = 5;
                                v0_1 = v0_5.l0(1000, v6);
                                if (v0_1 != v1_2) {
                                    Object v0_6 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                    if (v0_6 == null) {
                                    } else {
                                        v6.a = v3_2;
                                        v6.b = 0;
                                        v6.e = 6;
                                        if (v0_6.N0(v4_1, v6) != v1_2) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_2, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v20_1))) {
                                                Object v0_15 = com.yunke.rpa.api.By.a.q("Button").n0("发送").w0(v20_1);
                                                v6.a = 0;
                                                v6.e = 8;
                                                v0_1 = v0_15.l0(3000, v6);
                                                if (v0_1 != v1_2) {
                                                    Boolean v3_9 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                    if (v3_9 == null) {
                                                    } else {
                                                        v6.e = 9;
                                                        if (com.yunke.rpa.uni.UiObject.B(v3_9, 0, 0, v6, 3, 0) != v1_2) {
                                                        } else {
                                                            return v1_2;
                                                        }
                                                    }
                                                } else {
                                                    return v1_2;
                                                }
                                            } else {
                                                v6.a = 0;
                                                v6.e = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v1_2) {
                                                } else {
                                                    return v1_2;
                                                }
                                            }
                                        } else {
                                            return v1_2;
                                        }
                                    }
                                } else {
                                    return v1_2;
                                }
                            } else {
                                Object v0_23 = com.yunke.rpa.api.By.a.z("切换到键盘");
                                v6.a = v7_3;
                                v6.b = v3_2;
                                v6.e = 3;
                                v0_1 = v0_23.l0(500, v6);
                                if (v0_1 != v1_2) {
                                    v15 = v7_3;
                                    Boolean v14_0 = v3_2;
                                    Boolean v3_1 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                    if (v3_1 != null) {
                                        v6.a = v15;
                                        v6.b = v14_0;
                                        v6.e = 4;
                                        if (com.yunke.rpa.uni.UiObject.B(v3_1, 0, 0, v6, 3, 0) == v1_2) {
                                            return v1_2;
                                        }
                                    }
                                    v3_2 = v14_0;
                                    v4_1 = v15;
                                } else {
                                    return v1_2;
                                }
                            }
                        } else {
                            return v1_2;
                        }
                    } else {
                        return v1_2;
                    }
                } else {
                    return "";
                }
            case 1:
                v3_2 = ((Boolean) v6.b);
                int v7_5 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_20 = v7_5;
                break;
            case 2:
                v3_2 = ((Boolean) v6.b);
                v7_3 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v20_1 = 1;
                break;
            case 3:
                v3_2 = ((Boolean) v6.b);
                int v4_7 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v15 = v4_7;
                v20_1 = 1;
                break;
            case 4:
                v3_2 = ((Boolean) v6.b);
                v4_1 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v20_1 = 1;
                break;
            case 5:
                v3_2 = ((Boolean) v6.b);
                v4_1 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v20_1 = 1;
                break;
            case 6:
                v3_2 = ((Boolean) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v20_1 = 1;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v20_1 = 1;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "";
    }
}
