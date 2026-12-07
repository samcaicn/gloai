package com.yunke.tts;
final class ExoPlayerAudioPlayer$play$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic j4.a $onCompletion;

    public ExoPlayerAudioPlayer$play$1(j4.a p1)
    {
        this.$onCompletion = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Boolean) p1).booleanValue());
        return kotlin.l.a;
    }

    public final void invoke(boolean p1)
    {
        j4.a v0_1 = this.$onCompletion;
        if (v0_1 != null) {
            v0_1.invoke();
        }
        return;
    }
}
