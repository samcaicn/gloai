package com.yunke.helper.script.notification;
public final class WechatSendSmallRoutineNineManager$executeAllPendingXcxTasks$$inlined$sortedByDescending$1 implements java.util.Comparator {

    public WechatSendSmallRoutineNineManager$executeAllPendingXcxTasks$$inlined$sortedByDescending$1()
    {
        return;
    }

    public final int compare(Object p3, Object p4)
    {
        return kotlin.comparisons.ComparisonsKt.compareValues(Long.valueOf(((com.yunke.common.net.entity.XcxSendTask) p4).getCreateTime()), Long.valueOf(((com.yunke.common.net.entity.XcxSendTask) p3).getCreateTime()));
    }
}
