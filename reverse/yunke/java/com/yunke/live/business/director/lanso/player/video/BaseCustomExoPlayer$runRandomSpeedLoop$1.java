package com.yunke.live.business.director.lanso.player.video;
final class BaseCustomExoPlayer$runRandomSpeedLoop$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer this$0;

    public BaseCustomExoPlayer$runRandomSpeedLoop$1(com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer.b(this.this$0, this);
    }
}
