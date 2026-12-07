package com.yunke.helper.ui.materialHome.windowReply.viewModel;
final class AddWindowNotificationReplyGroupViewModel$parseListString$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.materialHome.windowReply.viewModel.AddWindowNotificationReplyGroupViewModel$parseListString$1 a;

    static AddWindowNotificationReplyGroupViewModel$parseListString$1()
    {
        com.yunke.helper.ui.materialHome.windowReply.viewModel.AddWindowNotificationReplyGroupViewModel$parseListString$1.a = new com.yunke.helper.ui.materialHome.windowReply.viewModel.AddWindowNotificationReplyGroupViewModel$parseListString$1();
        return;
    }

    AddWindowNotificationReplyGroupViewModel$parseListString$1()
    {
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((String) p1));
    }

    public final String invoke(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        String v2_3 = kotlin.text.StringsKt.trim(p2).toString();
        char[] v0_2 = new char[2];
        v0_2 = {34, 39};
        return kotlin.text.StringsKt.trim(v2_3, v0_2);
    }
}
