package com.yunke.helper.script;
final class ChatContentScript$j extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.script.ChatContentScript$j a;

    static ChatContentScript$j()
    {
        com.yunke.helper.script.ChatContentScript$j.a = new com.yunke.helper.script.ChatContentScript$j();
        return;
    }

    ChatContentScript$j()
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
