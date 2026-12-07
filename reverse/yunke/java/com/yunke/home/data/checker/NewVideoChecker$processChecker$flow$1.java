package com.yunke.home.data.checker;
final class NewVideoChecker$processChecker$flow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.List $components;
    final synthetic com.yunke.home.data.checker.a $request;
    private synthetic Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.home.data.checker.NewVideoChecker this$0;

    public NewVideoChecker$processChecker$flow$1(java.util.List p1, com.yunke.home.data.checker.NewVideoChecker p2, com.yunke.home.data.checker.a p3, kotlin.coroutines.c p4)
    {
        this.$components = p1;
        this.this$0 = p2;
        this.$request = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        com.yunke.home.data.checker.NewVideoChecker$processChecker$flow$1 v0_1 = new com.yunke.home.data.checker.NewVideoChecker$processChecker$flow$1(this.$components, this.this$0, this.$request, p5);
        v0_1.L$0 = p4;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.d) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.d p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.checker.NewVideoChecker$processChecker$flow$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        java.util.Iterator v5_0;
        int v1_4;
        int v1_1;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1_2 = this.label;
        if (v1_2 == 0) {
            kotlin.e.b(p8);
            v1_1 = ((kotlinx.coroutines.flow.d) this.L$0);
            if (!this.$components.isEmpty()) {
                Object v8_5 = this.this$0;
                com.yunke.home.data.checker.NewVideoChecker v6_1 = this.$request.a();
                this.L$0 = v1_1;
                this.label = 2;
                p8 = com.yunke.home.data.checker.NewVideoChecker.m(v8_5, v6_1, v1_1, this);
                if (p8 != v0) {
                    if (((Boolean) p8).booleanValue()) {
                        v5_0 = v1_1;
                        v1_4 = this.$components.iterator();
                        while (v1_4.hasNext()) {
                            Object v8_20 = ((com.yunke.api.studio.model.BaseComponent) v1_4.next());
                            if ((v8_20 instanceof com.yunke.api.studio.model.VideoComponent)) {
                                Object v8_22 = ((com.yunke.api.studio.model.VideoComponent) v8_20).getVideoList();
                                com.yunke.home.data.checker.NewVideoChecker v6_4 = this.this$0;
                                this.L$0 = v5_0;
                                this.L$1 = v1_4;
                                this.label = 3;
                                p8 = com.yunke.home.data.checker.NewVideoChecker.i(v6_4, v8_22, v5_0, this);
                                if (p8 == v0) {
                                    return v0;
                                } else {
                                    if (((Boolean) p8).booleanValue()) {
                                    } else {
                                        return kotlin.l.a;
                                    }
                                }
                            }
                        }
                        this.$request.a().setComponentsContent(this.$request.a().syncComponentsToContent());
                        Object v8_18 = com.yunke.home.model.vo.LiveCheckVO.Companion.success(this.this$0.c(), "直播视频准备就绪");
                        this.L$0 = 0;
                        this.L$1 = 0;
                        this.label = 4;
                        if (v5_0.emit(v8_18, this) == v0) {
                            return v0;
                        }
                    } else {
                        return kotlin.l.a;
                    }
                }
            } else {
                Object v8_7 = com.yunke.home.model.vo.LiveCheckVO.Companion.success(this.this$0.c(), "直播视频准备就绪");
                this.label = 1;
                if (v1_1.emit(v8_7, this) != v0) {
                    return kotlin.l.a;
                }
            }
        } else {
            if (v1_2 == 1) {
                kotlin.e.b(p8);
                return kotlin.l.a;
            } else {
                if (v1_2 == 2) {
                    v1_1 = ((kotlinx.coroutines.flow.d) this.L$0);
                    kotlin.e.b(p8);
                } else {
                    if (v1_2 == 3) {
                        v1_4 = ((java.util.Iterator) this.L$1);
                        v5_0 = ((kotlinx.coroutines.flow.d) this.L$0);
                        kotlin.e.b(p8);
                    } else {
                        if (v1_2 != 4) {
                            Object v7_2 = new IllegalStateException;
                            v7_2("call to \'resume\' before \'invoke\' with coroutine");
                            throw v7_2;
                        } else {
                            kotlin.e.b(p8);
                        }
                    }
                }
            }
        }
        return kotlin.l.a;
    }
}
