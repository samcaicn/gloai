package com.yunke.home.data;
public final class HomeLiveRepository$getPreStartTaskInfoList$2$a implements java.util.Comparator {

    public HomeLiveRepository$getPreStartTaskInfoList$2$a()
    {
        return;
    }

    public final int compare(Object p1, Object p2)
    {
        return b4.a.a(Long.valueOf(((com.yunke.api.live.model.LiveInfo) p1).getTaskInfo().getStartTime()), Long.valueOf(((com.yunke.api.live.model.LiveInfo) p2).getTaskInfo().getStartTime()));
    }
}
