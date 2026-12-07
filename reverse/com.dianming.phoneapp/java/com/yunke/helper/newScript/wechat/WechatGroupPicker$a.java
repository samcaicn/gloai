package com.yunke.helper.newScript.wechat;
final class WechatGroupPicker$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int a;
    int b;
    int c;
    synthetic Object d;
    final synthetic com.yunke.helper.newScript.wechat.WechatGroupPicker e;
    int f;

    WechatGroupPicker$a(com.yunke.helper.newScript.wechat.WechatGroupPicker p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.d = p2;
        this.f = (this.f | -2147483648);
        return this.e.g(this);
    }
}
