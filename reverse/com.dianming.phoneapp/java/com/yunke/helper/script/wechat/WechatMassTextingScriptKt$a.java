package com.yunke.helper.script.wechat;
final class WechatMassTextingScriptKt$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    int b;

    WechatMassTextingScriptKt$a(kotlin.coroutines.Continuation p1)
    {
        super(p1);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.b = (this.b | -2147483648);
        return com.yunke.helper.script.wechat.WechatMassTextingScriptKt.startWechatMassTextingScript(0, this);
    }
}
