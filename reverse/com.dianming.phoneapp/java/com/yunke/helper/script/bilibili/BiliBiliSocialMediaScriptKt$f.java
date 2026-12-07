package com.yunke.helper.script.bilibili;
final class BiliBiliSocialMediaScriptKt$f extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    int b;

    BiliBiliSocialMediaScriptKt$f(kotlin.coroutines.Continuation p1)
    {
        super(p1);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.b = (this.b | -2147483648);
        return com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt.startBiliBiliSocialMediaScript(0, 0, this);
    }
}
