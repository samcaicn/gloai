package com.yunke.home.data.checker;
final class NewPasterChecker$processChecker$flow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.List $components;
    final synthetic com.yunke.home.data.checker.a $request;
    private synthetic Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.home.data.checker.NewPasterChecker this$0;

    public NewPasterChecker$processChecker$flow$1(java.util.List p1, com.yunke.home.data.checker.NewPasterChecker p2, com.yunke.home.data.checker.a p3, kotlin.coroutines.c p4)
    {
        this.$components = p1;
        this.this$0 = p2;
        this.$request = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        com.yunke.home.data.checker.NewPasterChecker$processChecker$flow$1 v0_1 = new com.yunke.home.data.checker.NewPasterChecker$processChecker$flow$1(this.$components, this.this$0, this.$request, p5);
        v0_1.L$0 = p4;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.d) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.d p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.checker.NewPasterChecker$processChecker$flow$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlinx.coroutines.flow.d v5_0;
        int v1_3;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1_5 = this.label;
        if (v1_5 == 0) {
            kotlin.e.b(p8);
            com.yunke.home.model.vo.LiveCheckVO v8_1 = ((kotlinx.coroutines.flow.d) this.L$0);
            if (!this.$components.isEmpty()) {
                v1_3 = this.$components.iterator();
                v5_0 = v8_1;
                if (!v1_3.hasNext()) {
                    this.$request.a().setComponentsContent(this.$request.a().syncComponentsToContent());
                    com.yunke.home.model.vo.LiveCheckVO v8_8 = com.yunke.home.model.vo.LiveCheckVO.Companion.success(this.this$0.c(), "贴片准备就绪");
                    this.L$0 = 0;
                    this.L$1 = 0;
                    this.label = 3;
                    if (v5_0.emit(v8_8, this) == v0) {
                        return v0;
                    }
                } else {
                    com.yunke.home.model.vo.LiveCheckVO v8_10 = ((com.yunke.api.studio.model.ImageComponent) v1_3.next());
                    com.yunke.home.data.checker.NewPasterChecker v6 = this.this$0;
                    this.L$0 = v5_0;
                    this.L$1 = v1_3;
                    this.label = 2;
                    p8 = com.yunke.home.data.checker.NewPasterChecker.h(v6, v8_10, v5_0, this);
                    if (p8 == v0) {
                        return v0;
                    } else {
                        if (((Boolean) p8).booleanValue()) {
                        } else {
                            return kotlin.l.a;
                        }
                    }
                }
            } else {
                int v1_6 = com.yunke.home.model.vo.LiveCheckVO.Companion.success(this.this$0.c(), "贴片准备就绪");
                this.label = 1;
                if (v8_1.emit(v1_6, this) != v0) {
                    return kotlin.l.a;
                }
            }
        } else {
            if (v1_5 == 1) {
                kotlin.e.b(p8);
                return kotlin.l.a;
            } else {
                if (v1_5 == 2) {
                    v1_3 = ((java.util.Iterator) this.L$1);
                    v5_0 = ((kotlinx.coroutines.flow.d) this.L$0);
                    kotlin.e.b(p8);
                } else {
                    if (v1_5 != 3) {
                        kotlin.l v7_5 = new IllegalStateException;
                        v7_5("call to \'resume\' before \'invoke\' with coroutine");
                        throw v7_5;
                    } else {
                        kotlin.e.b(p8);
                    }
                }
            }
        }
        return kotlin.l.a;
    }
}
