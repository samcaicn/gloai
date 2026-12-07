package com.yunke.base.utils;
final class TaskFileDirUtil$checkPointFilePath$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.base.utils.TaskFileDirUtil$checkPointFilePath$2 INSTANCE;

    static TaskFileDirUtil$checkPointFilePath$2()
    {
        com.yunke.base.utils.TaskFileDirUtil$checkPointFilePath$2.INSTANCE = new com.yunke.base.utils.TaskFileDirUtil$checkPointFilePath$2();
        return;
    }

    public TaskFileDirUtil$checkPointFilePath$2()
    {
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }

    public final String invoke()
    {
        String v2_4 = com.yunke.base.YKAppContext.Companion.getContext().getExternalFilesDir("ykOssLocalDownload");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_4);
        String v2_5 = v2_4.getAbsolutePath();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v2_5);
        v1_1.append(java.io.File.separator);
        v1_1.append("point");
        return v1_1.toString();
    }
}
