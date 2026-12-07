package com.yunke.base.utils;
public final class TaskFileDirUtil {
    public static final com.yunke.base.utils.TaskFileDirUtil a;
    public static final kotlin.c b;

    static TaskFileDirUtil()
    {
        com.yunke.base.utils.TaskFileDirUtil.a = new com.yunke.base.utils.TaskFileDirUtil();
        com.yunke.base.utils.TaskFileDirUtil.b = kotlin.d.b(kotlin.LazyThreadSafetyMode.SYNCHRONIZED, com.yunke.base.utils.TaskFileDirUtil$checkPointFilePath$2.INSTANCE);
        return;
    }

    private TaskFileDirUtil()
    {
        return;
    }

    public final String a(android.content.Context p7, String p8)
    {
        String v7_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "url");
        String v7_1 = kotlin.text.StringsKt__StringsKt.b0(p8, ".", 0, 0, 6, 0);
        if (v7_1 == -1) {
            v7_2 = ".media";
        } else {
            v7_2 = p8.substring(v7_1);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "substring(...)");
        }
        String v6_2 = this.c().getAbsolutePath();
        String v0_1 = com.android.lib.base.utils.f.a(p8);
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v6_2);
        v1_1.append(java.io.File.separator);
        v1_1.append(v0_1);
        v1_1.append(v7_2);
        return v1_1.toString();
    }

    public final String b()
    {
        return ((String) com.yunke.base.utils.TaskFileDirUtil.b.getValue());
    }

    public final java.io.File c()
    {
        java.io.File v1_2 = com.yunke.base.YKAppContext.Companion.getContext().getExternalFilesDir("ykOssLocalDownload");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        return v1_2;
    }
}
