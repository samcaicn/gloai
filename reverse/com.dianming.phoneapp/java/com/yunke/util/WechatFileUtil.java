package com.yunke.util;
public final class WechatFileUtil {
    public static final com.yunke.util.WechatFileUtil a = None;
    private static final long b = 52428800;
    private static final long c = 30000;
    private static volatile String d;

    static WechatFileUtil()
    {
        com.yunke.util.WechatFileUtil.a = new com.yunke.util.WechatFileUtil();
        return;
    }

    private WechatFileUtil()
    {
        return;
    }

    public static final synthetic String a(com.yunke.util.WechatFileUtil p0, long p1)
    {
        return p0.h(p1);
    }

    public static final synthetic String b(com.yunke.util.WechatFileUtil p0, String p1)
    {
        return p0.i(p1);
    }

    public static final synthetic String c()
    {
        return com.yunke.util.WechatFileUtil.d;
    }

    public static final synthetic Object d(com.yunke.util.WechatFileUtil p0, android.content.Context p1, com.yunke.util.WechatFileUtil$FileType p2, String p3, kotlin.coroutines.Continuation p4)
    {
        return p0.l(p1, p2, p3, p4);
    }

    public static final synthetic java.util.List e(com.yunke.util.WechatFileUtil p0, com.yunke.util.WechatFileUtil$FileType p1, String p2)
    {
        return p0.n(p1, p2);
    }

    public static final synthetic boolean f(com.yunke.util.WechatFileUtil p0, String p1, com.yunke.util.WechatFileUtil$FileType p2)
    {
        return p0.p(p1, p2);
    }

    public static final synthetic void g(String p0)
    {
        com.yunke.util.WechatFileUtil.d = p0;
        return;
    }

    private final String h(long p7)
    {
        if (p7 >= 1024) {
            if (p7 >= 1048576) {
                if (p7 >= 1073741824) {
                    StringBuilder v0_4 = new StringBuilder();
                    String v7_6 = String.format("%.2f", java.util.Arrays.copyOf(new Object[] {Double.valueOf((((double) p7) / 4742290407621132288))}), 1));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_6, "format(format, *args)");
                    v0_4.append(v7_6);
                    v0_4.append("GB");
                    return v0_4.toString();
                } else {
                    StringBuilder v0_7 = new StringBuilder();
                    String v7_14 = String.format("%.2f", java.util.Arrays.copyOf(new Object[] {Double.valueOf((((double) p7) / 4697254411347427328))}), 1));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_14, "format(format, *args)");
                    v0_7.append(v7_14);
                    v0_7.append("MB");
                    return v0_7.toString();
                }
            } else {
                StringBuilder v0_10 = new StringBuilder();
                String v7_22 = String.format("%.2f", java.util.Arrays.copyOf(new Object[] {Double.valueOf((((double) p7) / 4652218415073722368))}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_22, "format(format, *args)");
                v0_10.append(v7_22);
                v0_10.append("KB");
                return v0_10.toString();
            }
        } else {
            StringBuilder v0_12 = new StringBuilder();
            v0_12.append(p7);
            v0_12.append(66);
            return v0_12.toString();
        }
    }

    private final String i(String p3)
    {
        String v3_14 = kotlin.text.StringsKt.substringAfterLast(p3, 46, "").toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_14, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        switch (v3_14.hashCode()) {
            case 52316:
                if (v3_14.equals("3gp")) {
                    return "video";
                } else {
                }
            case 96980:
                if (v3_14.equals("avi")) {
                    return "video";
                } else {
                }
            case 97669:
                if (v3_14.equals("bmp")) {
                    return "image";
                } else {
                }
            case 101488:
                if (v3_14.equals("flv")) {
                    return "video";
                } else {
                }
            case 102340:
                if (v3_14.equals("gif")) {
                    return "image";
                } else {
                }
            case 105441:
                if (v3_14.equals("jpg")) {
                    return "image";
                } else {
                }
            case 108184:
                if (v3_14.equals("mkv")) {
                    return "video";
                } else {
                }
            case 108273:
                if (v3_14.equals("mp4")) {
                    return "video";
                } else {
                }
            case 108308:
                if (v3_14.equals("mov")) {
                    return "video";
                } else {
                }
            case 111145:
                if (v3_14.equals("png")) {
                    return "image";
                } else {
                }
            case 117856:
                if (v3_14.equals("wmv")) {
                    return "video";
                } else {
                }
            case 3268712:
                if (v3_14.equals("jpeg")) {
                    return "image";
                } else {
                }
            case 3645340:
                if (v3_14.equals("webp")) {
                    return "image";
                } else {
                }
            default:
        }
        return "file";
    }

    public static synthetic Object k(com.yunke.util.WechatFileUtil p0, android.content.Context p1, com.yunke.util.WechatFileUtil$FileType p2, String p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = com.yunke.util.WechatFileUtil$FileType.d;
        }
        if ((p5 & 4) != 0) {
            p3 = "微信";
        }
        return p0.j(p1, p2, p3, p4);
    }

    private final Object l(android.content.Context p4, com.yunke.util.WechatFileUtil$FileType p5, String p6, kotlin.coroutines.Continuation p7)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.util.WechatFileUtil$b(p6, p4, p5, 0), p7);
    }

    static synthetic Object m(com.yunke.util.WechatFileUtil p0, android.content.Context p1, com.yunke.util.WechatFileUtil$FileType p2, String p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = "微信";
        }
        return p0.l(p1, p2, p3, p4);
    }

    private final java.util.List n(com.yunke.util.WechatFileUtil$FileType p18, String p19)
    {
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        java.util.List v2_13 = new StringBuilder();
        v2_13.append("当前Android版本: ");
        StringBuilder v3_23 = android.os.Build$VERSION.SDK_INT;
        v2_13.append(v3_23);
        v2_13.append(", 文件类型: ");
        v2_13.append(p18);
        com.yunke.util.LogUtils.a.c(v2_13.toString());
        java.util.List v2_11 = "/storage/emulated/0";
        if (v3_23 < 29) {
            try {
                v2_11 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
            } catch (java.util.List v0_4) {
                int v5_2 = new StringBuilder();
                v5_2.append("获取外部存储路径失败: ");
                v5_2.append(v0_4.getMessage());
                com.yunke.util.LogUtils.a.c(v5_2.toString());
            }
        }
        java.util.List v0_7 = com.yunke.util.LogUtils.a;
        StringBuilder v3_12 = new StringBuilder();
        v3_12.append("外部存储根目录: ");
        v3_12.append(v2_11);
        v0_7.c(v3_12.toString());
        StringBuilder v3_15 = com.yunke.util.WechatFileUtil$WhenMappings.a[p18.ordinal()];
        if ((v3_15 == 1) || (v3_15 == 2)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p19, "企微")) {
                StringBuilder v3_20 = new StringBuilder();
                v3_20.append(v2_11);
                v3_20.append("/Pictures/WeiXin");
                int v7_2 = v3_20.toString();
                StringBuilder v3_22 = new StringBuilder();
                v3_22.append(v2_11);
                v3_22.append("/DCIM/WeiXin");
                v3_22.toString();
                String v11 = "/storage/emulated/0/DCIM/WeiXin";
                String v9 = "/sdcard/Pictures/WeiXin";
                v1_1.addAll(kotlin.collections.CollectionsKt.listOf(new String[] {v7_2, "/sdcard/DCIM/WeiXin"})));
            } else {
                StringBuilder v3_25 = new StringBuilder();
                v3_25.append(v2_11);
                v3_25.append("/Pictures/WeixinWork");
                int v5_5 = v3_25.toString();
                StringBuilder v3_27 = new StringBuilder();
                v3_27.append(v2_11);
                v3_27.append("/DCIM/WeixinWork");
                v3_27.toString();
                v9 = "/sdcard/DCIM/WeixinWork";
                String v8 = "/storage/emulated/0/DCIM/WeixinWork";
                v1_1.addAll(kotlin.collections.CollectionsKt.listOf(new String[] {v5_5, "/sdcard/Pictures/WeixinWork"})));
            }
        } else {
            if (v3_15 == 3) {
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append(v2_11);
                v3_1.append("/Download/WeiXin");
                v1_1.addAll(kotlin.collections.CollectionsKt.listOf(new String[] {v3_1.toString(), "/storage/emulated/0/Download/WeiXin", "/sdcard/Download/WeiXin"})));
            } else {
                if (v3_15 == 4) {
                    StringBuilder v3_4 = new StringBuilder();
                    v3_4.append(v2_11);
                    v3_4.append("/Pictures/WeiXin");
                    String v8_0 = v3_4.toString();
                    StringBuilder v3_6 = new StringBuilder();
                    v3_6.append(v2_11);
                    v3_6.append("/DCIM/WeiXin");
                    v3_6.toString();
                    StringBuilder v3_8 = new StringBuilder();
                    v3_8.append(v2_11);
                    v3_8.append("/Download/WeiXin");
                    v3_8.toString();
                    String v15 = "/storage/emulated/0/Download/WeiXin";
                    String v10 = "/sdcard/Pictures/WeiXin";
                    String v13 = "/sdcard/DCIM/WeiXin";
                    v1_1.addAll(kotlin.collections.CollectionsKt.listOf(new String[] {v8_0, "/sdcard/Download/WeiXin"})));
                }
            }
        }
        String v10_1 = new StringBuilder();
        v10_1.append("微信路径列表: ");
        v10_1.append(kotlin.collections.CollectionsKt.joinToString$default(v1_1, ", ", 0, 0, 0, 0, 0, 62, 0));
        v0_7.c(v10_1.toString());
        return kotlin.collections.CollectionsKt.distinct(v1_1);
    }

    static synthetic java.util.List o(com.yunke.util.WechatFileUtil p0, com.yunke.util.WechatFileUtil$FileType p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = com.yunke.util.WechatFileUtil$FileType.d;
        }
        if ((p3 & 2) != 0) {
            p2 = "微信";
        }
        return p0.n(p1, p2);
    }

    private final boolean p(String p3, com.yunke.util.WechatFileUtil$FileType p4)
    {
        if (p4 != com.yunke.util.WechatFileUtil$FileType.d) {
            kotlin.NoWhenBranchMatchedException v3_7 = this.i(p3);
            String v4_5 = com.yunke.util.WechatFileUtil$WhenMappings.a[p4.ordinal()];
            if (v4_5 == 1) {
                return kotlin.jvm.internal.Intrinsics.areEqual(v3_7, "image");
            } else {
                if (v4_5 == 2) {
                    return kotlin.jvm.internal.Intrinsics.areEqual(v3_7, "video");
                } else {
                    if (v4_5 == 3) {
                        return kotlin.jvm.internal.Intrinsics.areEqual(v3_7, "file");
                    } else {
                        if (v4_5 != 4) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        } else {
                            return 1;
                        }
                    }
                }
            }
        } else {
            return 1;
        }
    }

    public final Object j(android.content.Context p4, com.yunke.util.WechatFileUtil$FileType p5, String p6, kotlin.coroutines.Continuation p7)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.util.WechatFileUtil$a(p5, p4, p6, 0), p7);
    }
}
