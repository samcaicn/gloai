package com.yunke.helper.script.socialMedia;
final class TiktokSocialMediaSendScript$j extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript b;
    int c;

    TiktokSocialMediaSendScript$j(com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.a = p3;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript.c(this.b, 0, this);
    }
}
