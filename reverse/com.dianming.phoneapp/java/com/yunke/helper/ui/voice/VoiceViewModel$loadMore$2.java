package com.yunke.helper.ui.voice;
final class VoiceViewModel$loadMore$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.voice.VoiceViewModel b;
    final synthetic com.yunke.helper.ui.voice.VoiceTab c;
    final synthetic int d;

    VoiceViewModel$loadMore$2(com.yunke.helper.ui.voice.VoiceViewModel p1, com.yunke.helper.ui.voice.VoiceTab p2, int p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.voice.VoiceViewModel$loadMore$2(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.voice.VoiceViewModel$loadMore$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        kotlinx.coroutines.flow.MutableStateFlow v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v1_11 = this.a;
        try {
            if (!v1_11) {
                kotlin.ResultKt.throwOnFailure(p11);
                java.util.Map v11_25 = this.b;
                boolean v1_0 = this.c;
                int v6_0 = this.d;
                this.a = 1;
                p11 = com.yunke.helper.ui.voice.VoiceViewModel.b(v11_25, v1_0, v6_0, this);
                if (p11 != v0_0) {
                    int v6_6;
                    boolean v1_10 = 0;
                    if (((com.yunke.entity.YunkeDataEntity) p11) == null) {
                        v6_6 = 0;
                    } else {
                        int v6_5 = ((com.yunke.entity.YunkeListEntity) ((com.yunke.entity.YunkeDataEntity) p11).getData());
                        if (v6_5 == 0) {
                        } else {
                            v6_6 = v6_5.getDataDataList();
                        }
                    }
                    if (v6_6 == 0) {
                        v6_6 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    if (((com.yunke.entity.YunkeDataEntity) p11) != null) {
                        v1_10 = ((com.yunke.entity.YunkeDataEntity) p11).getCode();
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_10, "10000")) {
                        java.util.Map v11_14 = com.yunke.helper.ui.voice.VoiceViewModel.f(this.b);
                        boolean v1_13 = new com.yunke.helper.ui.voice.VoiceUiEvent$ShowToast("加载失败，请重试");
                        this.a = 2;
                        if (v11_14.send(v1_13, this) != v0_0) {
                            java.util.Map v11_3 = com.yunke.helper.ui.voice.VoiceViewModel.g(this.b);
                            do {
                                kotlinx.coroutines.flow.MutableStateFlow v0_1 = v11_3.getValue();
                            } while(!v11_3.compareAndSet(v0_1, com.yunke.helper.ui.voice.VoiceViewModel$UiState.g(((com.yunke.helper.ui.voice.VoiceViewModel$UiState) v0_1), 0, 0, 0, 0, 0, 15, 0)));
                        } else {
                            return v0_0;
                        }
                    } else {
                        java.util.Map v11_19 = ((Integer) com.yunke.helper.ui.voice.VoiceViewModel.d(this.b).get(this.c));
                        if (v11_19 != null) {
                            if (v11_19.intValue() == this.d) {
                                java.util.Map v11_21 = this.b;
                                com.yunke.helper.ui.voice.VoiceViewModel.o(v11_21, this.c, new com.yunke.helper.ui.voice.VoiceViewModel$loadMore$2$1(v11_21, v6_6));
                                com.yunke.helper.ui.voice.VoiceViewModel.d(this.b).put(this.c, kotlin.coroutines.jvm.internal.Boxing.boxInt((this.d + 1)));
                            }
                        } else {
                        }
                        kotlinx.coroutines.flow.MutableStateFlow v0_10 = com.yunke.helper.ui.voice.VoiceViewModel.g(this.b);
                        do {
                            boolean v1_18 = v0_10.getValue();
                        } while(!v0_10.compareAndSet(v1_18, com.yunke.helper.ui.voice.VoiceViewModel$UiState.g(((com.yunke.helper.ui.voice.VoiceViewModel$UiState) v1_18), 0, 0, 0, 0, 0, 15, 0)));
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_11 == 1) {
                    kotlin.ResultKt.throwOnFailure(p11);
                } else {
                    if (v1_11 == 2) {
                        kotlin.ResultKt.throwOnFailure(p11);
                    } else {
                        if (v1_11 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(p11);
                            java.util.Map v11_8 = com.yunke.helper.ui.voice.VoiceViewModel.g(this.b);
                            do {
                                kotlinx.coroutines.flow.MutableStateFlow v0_7 = v11_8.getValue();
                            } while(!v11_8.compareAndSet(v0_7, com.yunke.helper.ui.voice.VoiceViewModel$UiState.g(((com.yunke.helper.ui.voice.VoiceViewModel$UiState) v0_7), 0, 0, 0, 0, 0, 15, 0)));
                        }
                    }
                }
            }
        } catch (kotlinx.coroutines.flow.MutableStateFlow v0_4) {
            java.util.Map v11_6 = v0_4;
            kotlinx.coroutines.flow.MutableStateFlow v0_6 = com.yunke.helper.ui.voice.VoiceViewModel.g(this.b);
        }
        return kotlin.Unit.INSTANCE;
    }
}
