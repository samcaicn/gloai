package com.yunke.tts;
final class PlaybackController$maybePauseAtSentenceBoundary$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic kotlinx.coroutines.l $continuation;
    final synthetic com.yunke.tts.PlaybackController this$0;

    public PlaybackController$maybePauseAtSentenceBoundary$2$1(com.yunke.tts.PlaybackController p1, kotlinx.coroutines.l p2)
    {
        this.this$0 = p1;
        this.$continuation = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Throwable) p1));
        return kotlin.l.a;
    }

    public final void invoke(Throwable p2)
    {
        if (com.yunke.tts.PlaybackController.l(this.this$0) == this.$continuation) {
            com.yunke.tts.PlaybackController.u(this.this$0, 0);
        }
        return;
    }
}
