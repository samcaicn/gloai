package com.yunke.live.data;
public final class UploadLogRepository$uploadLog$2$a implements java.util.Comparator {

    public UploadLogRepository$uploadLog$2$a()
    {
        return;
    }

    public final int compare(Object p3, Object p4)
    {
        return b4.a.a(Long.valueOf(((java.io.File) p4).lastModified()), Long.valueOf(((java.io.File) p3).lastModified()));
    }
}
