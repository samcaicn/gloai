package com.yunke.helper.script.bilibili;
final class BiliBiliSocialMediaScript$y extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript b;
    int c;

    BiliBiliSocialMediaScript$y(com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript.d0(this.b, 0, this);
    }
}
