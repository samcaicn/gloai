package com.yunke.helper.ui.voice;
final class VoiceViewModel$loadFirst$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.voice.VoiceViewModel b;
    final synthetic com.yunke.helper.ui.voice.VoiceTab c;

    VoiceViewModel$loadFirst$2(com.yunke.helper.ui.voice.VoiceViewModel p1, com.yunke.helper.ui.voice.VoiceTab p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.voice.VoiceViewModel$loadFirst$2(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.voice.VoiceViewModel$loadFirst$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        boolean v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.voice.VoiceViewModel$UiState v1_4 = this.a;
        try {
            if (v1_4 == null) {
                kotlin.ResultKt.throwOnFailure(p11);
                kotlinx.coroutines.flow.MutableStateFlow v11_15 = this.b;
                com.yunke.helper.ui.voice.VoiceViewModel$UiState v1_10 = this.c;
                this.a = 1;
                p11 = com.yunke.helper.ui.voice.VoiceViewModel.b(v11_15, v1_10, 1, this);
                if (p11 != v0_0) {
                    com.yunke.helper.ui.voice.VoiceViewModel$UiState v1_7;
                    boolean v0_5 = 0;
                    if (((com.yunke.entity.YunkeDataEntity) p11) == null) {
                        v1_7 = 0;
                    } else {
                        com.yunke.helper.ui.voice.VoiceViewModel$UiState v1_6 = ((com.yunke.entity.YunkeListEntity) ((com.yunke.entity.YunkeDataEntity) p11).getData());
                        if (v1_6 == null) {
                        } else {
                            v1_7 = v1_6.getDataDataList();
                        }
                    }
                    if (v1_7 == null) {
                        v1_7 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    if (((com.yunke.entity.YunkeDataEntity) p11) != null) {
                        v0_5 = ((com.yunke.entity.YunkeDataEntity) p11).getCode();
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_5, "10000")) {
                        com.yunke.helper.ui.voice.VoiceViewModel.i(this.b, this.c);
                    } else {
                        kotlinx.coroutines.flow.MutableStateFlow v11_10 = this.b;
                        com.yunke.helper.ui.voice.VoiceViewModel.o(v11_10, this.c, new com.yunke.helper.ui.voice.VoiceViewModel$loadFirst$2$1(v11_10, v1_7));
                        com.yunke.helper.ui.voice.VoiceViewModel.d(this.b).put(this.c, kotlin.coroutines.jvm.internal.Boxing.boxInt(2));
                        com.yunke.helper.ui.voice.VoiceViewModel.c(this.b).add(this.c);
                    }
                    kotlinx.coroutines.flow.MutableStateFlow v11_2 = com.yunke.helper.ui.voice.VoiceViewModel.g(this.b);
                    do {
                        boolean v0_2 = v11_2.getValue();
                    } while(!v11_2.compareAndSet(v0_2, com.yunke.helper.ui.voice.VoiceViewModel$UiState.g(((com.yunke.helper.ui.voice.VoiceViewModel$UiState) v0_2), 0, 0, 0, 0, 0, 23, 0)));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_4 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p11);
                }
            }
        } catch (boolean v0_11) {
            kotlinx.coroutines.flow.MutableStateFlow v11_19 = v0_11;
            boolean v0_13 = com.yunke.helper.ui.voice.VoiceViewModel.g(this.b);
        }
        return kotlin.Unit.INSTANCE;
    }
}
