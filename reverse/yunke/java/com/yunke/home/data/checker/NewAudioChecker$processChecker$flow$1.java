package com.yunke.home.data.checker;
final class NewAudioChecker$processChecker$flow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.List $components;
    final synthetic com.yunke.home.data.checker.a $request;
    private synthetic Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.home.data.checker.NewAudioChecker this$0;

    public NewAudioChecker$processChecker$flow$1(java.util.List p1, com.yunke.home.data.checker.NewAudioChecker p2, com.yunke.home.data.checker.a p3, kotlin.coroutines.c p4)
    {
        this.$components = p1;
        this.this$0 = p2;
        this.$request = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        com.yunke.home.data.checker.NewAudioChecker$processChecker$flow$1 v0_1 = new com.yunke.home.data.checker.NewAudioChecker$processChecker$flow$1(this.$components, this.this$0, this.$request, p5);
        v0_1.L$0 = p4;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.d) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.d p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.checker.NewAudioChecker$processChecker$flow$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        int v1_3;
        kotlinx.coroutines.flow.d v5_0;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1_5 = this.label;
        if (v1_5 == 0) {
            kotlin.e.b(p9);
            Object v9_1 = ((kotlinx.coroutines.flow.d) this.L$0);
            if (!this.$components.isEmpty()) {
                v1_3 = this.$components.iterator();
                v5_0 = v9_1;
                do {
                    java.util.List v6 = 0;
                    if (!v1_3.hasNext()) {
                        this.$request.a().setComponentsContent(this.$request.a().syncComponentsToContent());
                        Object v9_6 = com.yunke.home.model.vo.LiveCheckVO.Companion.success(this.this$0.c(), "直播音频准备就绪");
                        this.L$0 = 0;
                        this.L$1 = 0;
                        this.label = 3;
                        if (v5_0.emit(v9_6, this) == v0) {
                            return v0;
                        }
                    } else {
                        Object v9_8 = ((com.yunke.api.studio.model.BaseComponent) v1_3.next());
                        if (!(v9_8 instanceof com.yunke.api.studio.model.AudioComponent)) {
                            if ((v9_8 instanceof com.yunke.api.studio.model.BGMusicComponent)) {
                                v6 = ((com.yunke.api.studio.model.BGMusicComponent) v9_8).getAudioLibraryList();
                            }
                        } else {
                            v6 = ((com.yunke.api.studio.model.AudioComponent) v9_8).getAudioLibraryList();
                        }
                    }
                } while((v6 != null) && (!v6.isEmpty()));
            } else {
                int v1_6 = com.yunke.home.model.vo.LiveCheckVO.Companion.success(this.this$0.c(), "直播音频准备就绪");
                this.label = 1;
                if (v9_1.emit(v1_6, this) != v0) {
                    return kotlin.l.a;
                }
            }
        } else {
            if (v1_5 == 1) {
                kotlin.e.b(p9);
                return kotlin.l.a;
            } else {
                if (v1_5 == 2) {
                    v1_3 = ((java.util.Iterator) this.L$1);
                    v5_0 = ((kotlinx.coroutines.flow.d) this.L$0);
                    kotlin.e.b(p9);
                } else {
                    if (v1_5 != 3) {
                        kotlin.l v8_4 = new IllegalStateException;
                        v8_4("call to \'resume\' before \'invoke\' with coroutine");
                        throw v8_4;
                    } else {
                        kotlin.e.b(p9);
                    }
                }
            }
        }
        return kotlin.l.a;
    }
}
