package com.yunke.helper.newScript.wechat;
final class WechatGroupPicker$n extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    int c;
    int d;
    synthetic Object e;
    final synthetic com.yunke.helper.newScript.wechat.WechatGroupPicker f;
    int g;

    WechatGroupPicker$n(com.yunke.helper.newScript.wechat.WechatGroupPicker p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.e = p2;
        this.g = (this.g | -2147483648);
        return com.yunke.helper.newScript.wechat.WechatGroupPicker.c(this.f, 0, this);
    }
}
