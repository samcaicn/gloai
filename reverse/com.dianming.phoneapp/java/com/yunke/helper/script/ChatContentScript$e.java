package com.yunke.helper.script;
final class ChatContentScript$e extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.script.ChatContentScript$e a;

    static ChatContentScript$e()
    {
        com.yunke.helper.script.ChatContentScript$e.a = new com.yunke.helper.script.ChatContentScript$e();
        return;
    }

    ChatContentScript$e()
    {
        super(1);
        return;
    }

    public final Comparable a(com.yunke.rpa.uni.UiObject p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return Integer.valueOf(p2.l().top);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.rpa.uni.UiObject) p1));
    }
}
