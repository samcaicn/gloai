package com.yunke.util;
public final class FileNameDecoder {
    public static final com.yunke.util.FileNameDecoder a = None;
    private static final String b = "FileNameDecoder";
    private static final int c = 20;
    private static final int d = 120;

    static FileNameDecoder()
    {
        com.yunke.util.FileNameDecoder.a = new com.yunke.util.FileNameDecoder();
        return;
    }

    private FileNameDecoder()
    {
        return;
    }

    private final String a(String p4)
    {
        String v4_1 = new kotlin.text.Regex("[^\\w\一-\龥_-]").replace(new kotlin.text.Regex("[,，、\\s]+").replace(p4, "_"), "");
        int v0_2 = new char[1];
        v0_2[0] = 95;
        String v4_2 = kotlin.text.StringsKt.trim(v4_1, v0_2);
        if (v4_2.length() <= 0) {
            v4_2 = 0;
        }
        if (v4_2 == null) {
            v4_2 = "file";
        }
        return v4_2;
    }

    private final String b(String p7)
    {
        StringBuilder v3_0;
        String v7_4 = kotlin.text.StringsKt.lastIndexOf$default(p7, ".", 0, 0, 6, 0);
        if (v7_4 <= null) {
            v3_0 = p7;
        } else {
            v3_0 = p7.substring(0, v7_4);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        String v7_1;
        if (v7_4 <= null) {
            v7_1 = "jpg";
        } else {
            v7_1 = p7.substring((v7_4 + 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "this as java.lang.String).substring(startIndex)");
        }
        int v0_1 = this.a(v3_0);
        if (v0_1.length() > 105) {
            v0_1 = v0_1.substring(0, 105);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        long v1_1 = System.currentTimeMillis();
        StringBuilder v3_3 = new StringBuilder();
        v3_3.append(v0_1);
        v3_3.append(95);
        v3_3.append(v1_1);
        v3_3.append(46);
        v3_3.append(v7_1);
        return v3_3.toString();
    }

    private final String d(String p4)
    {
        if (!kotlin.text.StringsKt.contains(p4, ".jpeg", 1)) {
            if (!kotlin.text.StringsKt.contains(p4, ".jpg", 1)) {
                if (!kotlin.text.StringsKt.contains(p4, ".png", 1)) {
                    if (!kotlin.text.StringsKt.contains(p4, ".gif", 1)) {
                        if (!kotlin.text.StringsKt.contains(p4, ".webp", 1)) {
                            return "jpg";
                        } else {
                            return "webp";
                        }
                    } else {
                        return "gif";
                    }
                } else {
                    return "png";
                }
            } else {
                return "jpg";
            }
        } else {
            return "jpeg";
        }
    }

    public final String c(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "encodedFileName");
        try {
            int v0_9 = java.net.URLDecoder.decode(p5, java.nio.charset.StandardCharsets.UTF_8.name());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "decoded");
            String v5_1 = this.b(v0_9);
            return v5_1;
        } catch (int v0_1) {
            v0_1.getMessage();
            if (v5_1.length() <= 20) {
                int v0_3 = v5_1;
            } else {
                v0_3 = v5_1.substring(0, 20);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            String v5_2 = this.d(v5_1);
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append(v0_3);
            v1_3.append(95);
            v1_3.append(System.currentTimeMillis());
            v1_3.append(46);
            v1_3.append(v5_2);
            return v1_3.toString();
        }
    }

    public final String e(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "encodedFileName");
        try {
            int v1_6 = java.net.URLDecoder.decode(p6, java.nio.charset.StandardCharsets.UTF_8.name());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "decoded");
            int v1_0 = this.d(v1_6);
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("decoded_");
            v2_1.append(System.currentTimeMillis());
            v2_1.append(46);
            v2_1.append(v1_0);
            String v6_1 = v2_1.toString();
            return v6_1;
        } catch (Exception) {
            int v1_2 = kotlin.text.StringsKt.take(v6_1, 20);
            String v6_2 = this.d(v6_1);
            StringBuilder v2_3 = new StringBuilder();
            v2_3.append(v1_2);
            v2_3.append(95);
            v2_3.append(System.currentTimeMillis());
            v2_3.append(46);
            v2_3.append(v6_2);
            return v2_3.toString();
        }
    }
}
