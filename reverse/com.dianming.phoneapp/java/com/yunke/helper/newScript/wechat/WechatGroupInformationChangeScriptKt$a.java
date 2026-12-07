package com.yunke.helper.newScript.wechat;
final class WechatGroupInformationChangeScriptKt$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    int b;

    WechatGroupInformationChangeScriptKt$a(kotlin.coroutines.Continuation p1)
    {
        super(p1);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.b = (this.b | -2147483648);
        return com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScriptKt.startWechatGroupInformationChangeScript(0, 0, this);
    }
}
