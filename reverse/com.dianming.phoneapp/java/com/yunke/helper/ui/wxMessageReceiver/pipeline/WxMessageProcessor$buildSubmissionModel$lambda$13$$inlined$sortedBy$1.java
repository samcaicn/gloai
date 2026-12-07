package com.yunke.helper.ui.wxMessageReceiver.pipeline;
public final class WxMessageProcessor$buildSubmissionModel$lambda$13$$inlined$sortedBy$1 implements java.util.Comparator {

    public WxMessageProcessor$buildSubmissionModel$lambda$13$$inlined$sortedBy$1()
    {
        return;
    }

    public final int compare(Object p3, Object p4)
    {
        return kotlin.comparisons.ComparisonsKt.compareValues(Long.valueOf(((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p3).x()), Long.valueOf(((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p4).x()));
    }
}
