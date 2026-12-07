package com.yunke.helper.ui.materialHome.newTask;
final class LocalityWechatSendVideoTaskActivity$showTaskPeople$1$label$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity$showTaskPeople$1$label$1 a;

    static LocalityWechatSendVideoTaskActivity$showTaskPeople$1$label$1()
    {
        com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity$showTaskPeople$1$label$1.a = new com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity$showTaskPeople$1$label$1();
        return;
    }

    LocalityWechatSendVideoTaskActivity$showTaskPeople$1$label$1()
    {
        super(1);
        return;
    }

    public final CharSequence a(com.yunke.common.net.entity.WxzTreeEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        String v2_1 = p2.getName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "it.name");
        return v2_1;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.common.net.entity.WxzTreeEntity) p1));
    }
}
