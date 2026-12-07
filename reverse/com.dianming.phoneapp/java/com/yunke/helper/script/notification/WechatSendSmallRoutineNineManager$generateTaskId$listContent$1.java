package com.yunke.helper.script.notification;
final class WechatSendSmallRoutineNineManager$generateTaskId$listContent$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$generateTaskId$listContent$1 INSTANCE;

    static WechatSendSmallRoutineNineManager$generateTaskId$listContent$1()
    {
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$generateTaskId$listContent$1.INSTANCE = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$generateTaskId$listContent$1();
        return;
    }

    WechatSendSmallRoutineNineManager$generateTaskId$listContent$1()
    {
        super(1);
        return;
    }

    public final CharSequence invoke(com.yunke.common.net.entity.ContentModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        String v0_1 = p3.getType();
        String v3_2 = p3.getContent();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v0_1);
        v1_1.append("_");
        v1_1.append(v3_2);
        return v1_1.toString();
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((com.yunke.common.net.entity.ContentModel) p1));
    }
}
