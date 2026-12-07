package com.yunke.helper.service;
public final class PushYunkeLogService$getFileList$$inlined$sortByDescending$1 implements java.util.Comparator {

    public PushYunkeLogService$getFileList$$inlined$sortByDescending$1()
    {
        return;
    }

    public final int compare(Object p3, Object p4)
    {
        return kotlin.comparisons.ComparisonsKt.compareValues(Long.valueOf(((java.io.File) p4).lastModified()), Long.valueOf(((java.io.File) p3).lastModified()));
    }
}
