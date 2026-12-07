package com.yunke.tts;
final class TTSAudioPlayer$playAndAwait$2$1$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic kotlinx.coroutines.l $continuation;

    public TTSAudioPlayer$playAndAwait$2$1$1(kotlinx.coroutines.l p1)
    {
        this.$continuation = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        if (this.$continuation.isActive()) {
            this.$continuation.resumeWith(kotlin.Result.constructor-impl(Boolean.TRUE));
        }
        return;
    }
}
