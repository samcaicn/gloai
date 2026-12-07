package com.yunke.helper.script.notification;
final class WechatSendSmallRoutineNineManager$removeCompletedTaskList$removed$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.common.net.entity.XcxSendTask $bean;

    WechatSendSmallRoutineNineManager$removeCompletedTaskList$removed$1(com.yunke.common.net.entity.XcxSendTask p1)
    {
        this.$bean = p1;
        super(1);
        return;
    }

    public final Boolean invoke(com.yunke.common.net.entity.XcxSendTask p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return Boolean.valueOf(kotlin.jvm.internal.Intrinsics.areEqual(p2.getTaskId(), this.$bean.getTaskId()));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((com.yunke.common.net.entity.XcxSendTask) p1));
    }
}
