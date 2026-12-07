package com.yunke.home.data;
public final class LocalTaskFileRepository$Companion {

    private LocalTaskFileRepository$Companion()
    {
        return;
    }

    public synthetic LocalTaskFileRepository$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic String access$buildFilePath(com.yunke.home.data.LocalTaskFileRepository$Companion p0, android.content.Context p1, String p2, String p3)
    {
        return p0.buildFilePath(p1, p2, p3);
    }

    private final String buildFilePath(android.content.Context p8, String p9, String p10)
    {
        String v7_1 = p8.getExternalFilesDir("localTaskSource");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v7_1);
        String v7_4 = v7_1.getAbsolutePath();
        String v8_1 = java.io.File.separator;
        StringBuilder v1_0 = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "toString(...)");
        String v0_1 = kotlin.text.t.B(v1_0, "-", "", 0, 4, 0);
        String v10_1 = kotlin.text.t.B(p10, " ", "", 0, 4, 0);
        StringBuilder v1_3 = new StringBuilder();
        v1_3.append(v7_4);
        v1_3.append(v8_1);
        v1_3.append(p9);
        v1_3.append(v8_1);
        v1_3.append(v0_1);
        v1_3.append("_");
        v1_3.append(v10_1);
        return v1_3.toString();
    }

    private final String getType(String p2)
    {
        String v1_2;
        String v1_0 = p2.hashCode();
        if (v1_0 == -1406804131) {
            v1_2 = "audios";
            p2.equals(v1_2);
        } else {
            if (v1_0 == -816678056) {
                if (p2.equals("videos")) {
                    return ".mp4";
                }
            } else {
                if (v1_0 == 1844104722) {
                    v1_2 = "interaction";
                }
            }
        }
        return ".mp3";
    }
}
