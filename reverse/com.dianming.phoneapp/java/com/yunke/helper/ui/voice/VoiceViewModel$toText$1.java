package com.yunke.helper.ui.voice;
final class VoiceViewModel$toText$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.voice.VoiceUiModel b;
    final synthetic com.yunke.helper.ui.voice.VoiceViewModel c;

    VoiceViewModel$toText$1(com.yunke.helper.ui.voice.VoiceUiModel p1, com.yunke.helper.ui.voice.VoiceViewModel p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.voice.VoiceViewModel$toText$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.voice.VoiceViewModel$toText$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v1_0 = this.a;
        try {
            if (!v1_0) {
                kotlin.ResultKt.throwOnFailure(p13);
                boolean v1_8 = this.b.q();
                this.a = 1;
                p13 = com.yunke.helper.ui.voice.VoiceApi.a.i(v1_8, this);
                if (p13 != v0_0) {
                    boolean v1_1;
                    String v0_2 = 0;
                    if (((com.yunke.entity.YunkeDataEntity) p13) == null) {
                        v1_1 = 0;
                    } else {
                        v1_1 = ((com.yunke.entity.YunkeDataEntity) p13).getCode();
                    }
                    String v2_2 = "解析失败";
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v1_1, "10000")) {
                        String v13_5 = ((com.yunke.common.net.entity.VoiceToCharacterEntity) ((com.yunke.entity.YunkeDataEntity) p13).getData());
                        if (v13_5 != null) {
                            java.util.List v3 = v13_5.getResult();
                            if (v3 != null) {
                                String v13_6 = kotlin.collections.CollectionsKt.joinToString$default(v3, "", 0, 0, 0, 0, com.yunke.helper.ui.voice.VoiceViewModel$toText$1$text$1.a, 30, 0);
                                if (v13_6 != null) {
                                    if (!kotlin.text.StringsKt.isBlank(v13_6)) {
                                        v0_2 = v13_6;
                                    }
                                    if (v0_2 != null) {
                                        v2_2 = v0_2;
                                    } else {
                                    }
                                }
                            }
                        }
                    }
                    com.yunke.helper.ui.voice.VoiceViewModel.p(this.c, this.b.q(), new com.yunke.helper.ui.voice.VoiceViewModel$toText$1$1(v2_2));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p13);
                }
            }
        } catch (Exception) {
            com.yunke.helper.ui.voice.VoiceViewModel.p(this.c, this.b.q(), com.yunke.helper.ui.voice.VoiceViewModel$toText$1$2.a);
        }
        return kotlin.Unit.INSTANCE;
    }
}
