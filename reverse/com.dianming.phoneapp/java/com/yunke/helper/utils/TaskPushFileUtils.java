package com.yunke.helper.utils;
public final class TaskPushFileUtils {
    public static final com.yunke.helper.utils.TaskPushFileUtils a = None;
    public static final long b = 52428800;
    private static final long c;
    private static final java.util.List d;
    public static final int e;

    static TaskPushFileUtils()
    {
        com.yunke.helper.utils.TaskPushFileUtils.a = new com.yunke.helper.utils.TaskPushFileUtils();
        com.yunke.helper.utils.TaskPushFileUtils.c = 1024;
        String v4 = "docx";
        String v6 = "xlsx";
        String v8 = "pptx";
        com.yunke.helper.utils.TaskPushFileUtils.d = kotlin.collections.CollectionsKt.listOf(new String[] {"txt", "excel"}));
        com.yunke.helper.utils.TaskPushFileUtils.e = 8;
        return;
    }

    private TaskPushFileUtils()
    {
        return;
    }

    private final String b(String p2)
    {
        if (p2 != null) {
            switch (p2.hashCode()) {
                case -1248334925:
                    if (p2.equals("application/pdf")) {
                        return "pdf";
                    }
                case -1073633483:
                    if (p2.equals("application/vnd.openxmlformats-officedocument.presentationml.presentation")) {
                        return "pptx";
                    }
                case -1071817359:
                    if (p2.equals("application/vnd.ms-powerpoint")) {
                        return "ppt";
                    }
                case -1050893613:
                    if (p2.equals("application/vnd.openxmlformats-officedocument.wordprocessingml.document")) {
                        return "docx";
                    }
                case -366307023:
                    if (p2.equals("application/vnd.ms-excel")) {
                        return "xls";
                    }
                case 817335912:
                    if (p2.equals("text/plain")) {
                        return "txt";
                    }
                case 904647503:
                    if (p2.equals("application/msword")) {
                        return "doc";
                    }
                case 1993842850:
                    if (p2.equals("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")) {
                        return "xlsx";
                    }
                default:
            }
        }
        return "";
    }

    public final String a(android.content.Context p6, android.net.Uri p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "uri");
        String v6_14 = this.f(p6, p7);
        if ((v6_14 != null) && (v6_14.longValue() > 0)) {
            String v6_3 = (((double) v6_14.longValue()) / 4652218415073722368);
            if (v6_3 >= 4652218415073722368) {
                String v6_8 = String.format("%.1f MB", java.util.Arrays.copyOf(new Object[] {Double.valueOf((v6_3 / 4652218415073722368))}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_8, "format(format, *args)");
                return v6_8;
            } else {
                String v6_12 = String.format("%.1f KB", java.util.Arrays.copyOf(new Object[] {Double.valueOf(v6_3)}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_12, "format(format, *args)");
                return v6_12;
            }
        } else {
            return "";
        }
    }

    public final String c(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "fileName");
        return kotlin.text.StringsKt.substringAfterLast(p3, 46, "");
    }

    public final String d(String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "mimeType");
        String v7_1 = this.b(p7);
        String v3 = kotlin.text.StringsKt.substringBeforeLast$default(p6, 46, 0, 2, 0);
        if ((!kotlin.text.StringsKt.contains$default(p6, 46, 0, 2, 0)) || (!com.yunke.helper.utils.TaskPushFileUtils.d.contains(kotlin.text.StringsKt.substringAfterLast$default(p6, 46, 0, 2, 0)))) {
            String v6_2 = new StringBuilder();
            v6_2.append(v3);
            v6_2.append(".");
            v6_2.append(v7_1);
            return v6_2.toString();
        } else {
            return p6;
        }
    }

    public final String e(android.content.Context p9, android.net.Uri p10)
    {
        int v3_0;
        String v10_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "uri");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p10.getScheme(), "content")) {
            v3_0 = p10;
            v10_1 = 0;
        } else {
            v3_0 = p10;
            String v9_1 = p9.getContentResolver().query(p10, 0, 0, 0, 0);
            if (v9_1 == null) {
            } else {
                String v9_2 = ((java.io.Closeable) v9_1);
                String v10_3 = ((android.database.Cursor) v9_2);
                if (!v10_3.moveToFirst()) {
                    v10_1 = 0;
                } else {
                    v10_1 = v10_3.getString(v10_3.getColumnIndexOrThrow("_display_name"));
                }
                kotlin.io.CloseableKt.closeFinally(v9_2, 0);
            }
        }
        if (v10_1 != null) {
            return v10_1;
        } else {
            String v9_3;
            String v2_1 = v3_0.getPath();
            if (v2_1 == null) {
                v9_3 = 0;
            } else {
                v9_3 = Integer.valueOf(kotlin.text.StringsKt.lastIndexOf$default(v2_1, 47, 0, 0, 6, 0));
            }
            if ((v9_3 == null) || (v9_3.intValue() == -1)) {
                return v2_1;
            } else {
                if (v2_1 == null) {
                    return 0;
                } else {
                    String v9_7 = v2_1.substring((v9_3.intValue() + 1));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_7, "this as java.lang.String).substring(startIndex)");
                    return v9_7;
                }
            }
        }
    }

    public final Long f(android.content.Context p9, android.net.Uri p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "uri");
        if (kotlin.jvm.internal.Intrinsics.areEqual(p10.getScheme(), "content")) {
            java.io.Closeable v9_1 = p9.getContentResolver().query(p10, 0, 0, 0, 0);
            if (v9_1 != null) {
                java.io.Closeable v9_2 = ((java.io.Closeable) v9_1);
                Long v10_3;
                Long v10_2 = ((android.database.Cursor) v9_2);
                if (!v10_2.moveToFirst()) {
                    v10_3 = 0;
                } else {
                    Throwable v0_4 = v10_2.getColumnIndex("_size");
                    if (v10_2.isNull(v0_4)) {
                    } else {
                        v10_3 = Long.valueOf(v10_2.getLong(v0_4));
                    }
                }
                kotlin.io.CloseableKt.closeFinally(v9_2, 0);
                return v10_3;
            }
        }
        return 0;
    }

    public final boolean g(android.content.Context p5, java.io.File p6, String p7, long p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "file");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "fileName");
        long v0_3 = p6.length();
        if (v0_3 >= com.yunke.helper.utils.TaskPushFileUtils.c) {
            if (v0_3 <= p8) {
                if (com.yunke.helper.utils.TaskPushFileUtils.d.contains(this.c(p7))) {
                    return 1;
                } else {
                    com.yunke.common.util.a.b(p5, "请上传正确格式的文件，当前支持格式TXT/Word/Excel/PPT/PDF");
                    return 0;
                }
            } else {
                com.yunke.common.util.a.b(p5, "文件超出限制，请重新上传");
                return 0;
            }
        } else {
            com.yunke.common.util.a.b(p5, "文件过小无法使用，请重新上传");
            return 0;
        }
    }
}
