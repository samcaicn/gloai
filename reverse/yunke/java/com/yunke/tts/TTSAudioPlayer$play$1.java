package com.yunke.tts;
final class TTSAudioPlayer$play$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic byte[] $audioData;
    final synthetic String $format;
    final synthetic j4.a $onCompletion;
    Object L$0;
    int label;
    final synthetic com.yunke.tts.TTSAudioPlayer this$0;

    public TTSAudioPlayer$play$1(String p1, com.yunke.tts.TTSAudioPlayer p2, byte[] p3, j4.a p4, kotlin.coroutines.c p5)
    {
        this.$format = p1;
        this.this$0 = p2;
        this.$audioData = p3;
        this.$onCompletion = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.tts.TTSAudioPlayer$play$1(this.$format, this.this$0, this.$audioData, this.$onCompletion, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.tts.TTSAudioPlayer$play$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_4 = this.label;
        try {
            if (v1_4 == null) {
                kotlin.e.b(p8);
                String v8_2 = this.$format.toLowerCase(java.util.Locale.ROOT);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "toLowerCase(...)");
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_2, "pcm")) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_2, "mp3")) {
                        String v1_6 = this.$format;
                        StringBuilder v5_1 = new StringBuilder();
                        v5_1.append("Unsupported audio format: ");
                        v5_1.append(v1_6);
                        throw new IllegalArgumentException(v5_1.toString());
                    } else {
                        String v8_6 = this.this$0;
                        String v1_8 = this.$audioData;
                        String v6_1 = this.$onCompletion;
                        this.label = 2;
                        this = com.yunke.tts.TTSAudioPlayer.f(v8_6, v1_8, v6_1, this);
                        if (this != v0) {
                            return kotlin.l.a;
                        } else {
                        }
                    }
                } else {
                    String v8_7 = this.this$0;
                    String v1_9 = this.$audioData;
                    StringBuilder v5_2 = this.$onCompletion;
                    this.label = 1;
                    this = com.yunke.tts.TTSAudioPlayer.g(v8_7, v1_9, v5_2, this);
                    if (this != v0) {
                        return kotlin.l.a;
                    } else {
                    }
                }
            } else {
                if ((v1_4 == 1) || (v1_4 == 2)) {
                    kotlin.e.b(p8);
                    return kotlin.l.a;
                } else {
                    if (v1_4 == 3) {
                        String v7_3 = ((java.util.concurrent.CancellationException) this.L$0);
                        kotlin.e.b(p8);
                        throw v7_3;
                    } else {
                        if (v1_4 != 4) {
                            String v7_5 = new IllegalStateException;
                            v7_5("call to \'resume\' before \'invoke\' with coroutine");
                            throw v7_5;
                        } else {
                            kotlin.e.b(p8);
                            return kotlin.l.a;
                        }
                    }
                }
            }
        } catch (String v8_9) {
            com.yunke.tts.TTSAudioPlayer.h(this.this$0, com.yunke.tts.ITTSAudioPlayer$PlayerState.STOPPED);
            String v1_14 = kotlinx.coroutines.x0.c().plus(kotlinx.coroutines.c2.INSTANCE);
            com.yunke.tts.TTSAudioPlayer$play$1$1 v3_4 = new com.yunke.tts.TTSAudioPlayer$play$1$1(this.$onCompletion, 0);
            this.L$0 = v8_9;
            this.label = 3;
            if (kotlinx.coroutines.g.e(v1_14, v3_4, this) != v0) {
                v7_3 = v8_9;
            }
        } catch (String v8_8) {
            com.yunke.tts.TTSAudioPlayer.h(this.this$0, com.yunke.tts.ITTSAudioPlayer$PlayerState.ERROR);
            String v1_11 = kotlinx.coroutines.x0.c();
            com.yunke.tts.TTSAudioPlayer$play$1$2 v4_3 = new com.yunke.tts.TTSAudioPlayer$play$1$2(this.this$0, v8_8, this.$onCompletion, 0);
            this.label = 4;
            if (kotlinx.coroutines.g.e(v1_11, v4_3, this) != v0) {
                return kotlin.l.a;
            }
        }
        return v0;
    }
}
