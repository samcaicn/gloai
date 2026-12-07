package com.yunke.tts;
final class ExoPlayerAudioPlayer$playAndAwait$2$1$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic kotlinx.coroutines.l $continuation;

    public ExoPlayerAudioPlayer$playAndAwait$2$1$1(kotlinx.coroutines.l p1)
    {
        this.$continuation = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Boolean) p1).booleanValue());
        return kotlin.l.a;
    }

    public final void invoke(boolean p2)
    {
        if (this.$continuation.isActive()) {
            this.$continuation.resumeWith(kotlin.Result.constructor-impl(Boolean.valueOf(p2)));
        }
        return;
    }
}
