package com.yunke.live.model.info;
public final class UploadLogParam {
    private final String endDate;
    private final String logFolderPath;
    private final String startDate;

    public UploadLogParam(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "logFolderPath");
        this.logFolderPath = p2;
        this.startDate = p3;
        this.endDate = p4;
        return;
    }

    public final String getEndDate()
    {
        return this.endDate;
    }

    public final String getLogFolderPath()
    {
        return this.logFolderPath;
    }

    public final String getStartDate()
    {
        return this.startDate;
    }
}
