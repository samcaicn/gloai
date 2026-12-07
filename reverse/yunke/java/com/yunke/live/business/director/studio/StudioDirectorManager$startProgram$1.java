package com.yunke.live.business.director.studio;
final class StudioDirectorManager$startProgram$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.live.business.director.studio.StudioDirectorManager this$0;

    public StudioDirectorManager$startProgram$1(com.yunke.live.business.director.studio.StudioDirectorManager p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.studio.StudioDirectorManager$startProgram$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.StudioDirectorManager$startProgram$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        java.util.Iterator v1_5;
        com.yunke.live.business.director.studio.StudioDirectorManager v4_2;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        java.util.Iterator v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p8);
            Object v8_1 = com.yunke.live.business.director.studio.StudioDirectorManager.m(this.this$0);
            if (v8_1 == null) {
                this.label = 2;
                if (kotlinx.coroutines.DelayKt.b(200, this) != v0) {
                    Object v8_4 = com.yunke.live.business.director.studio.StudioDirectorManager.m(this.this$0);
                    if (v8_4 != null) {
                        Object v8_5 = v8_4.c();
                        if (v8_5 != null) {
                            v8_5.requestRender();
                        }
                    }
                    Object v8_6 = this.this$0;
                    com.yunke.live.business.director.studio.StudioDirectorManager.r(v8_6, v8_6.e().getBackgroundPath());
                    v4_2 = this.this$0;
                    v1_5 = kotlin.collections.CollectionsKt___CollectionsKt.y0(this.this$0.e().getComponents(), new com.yunke.live.business.director.studio.StudioDirectorManager$startProgram$1$a()).iterator();
                    if (!v1_5.hasNext()) {
                        return kotlin.l.a;
                    } else {
                        Object v8_14 = ((com.yunke.api.studio.model.BaseComponent) v1_5.next());
                        this.L$0 = v4_2;
                        this.L$1 = v1_5;
                        this.label = 3;
                        if (com.yunke.live.business.director.studio.StudioDirectorManager.k(v4_2, v8_14, this) != v0) {
                            this.L$0 = v4_2;
                            this.L$1 = v1_5;
                            this.label = 4;
                            if (kotlinx.coroutines.DelayKt.b(100, this) == v0) {
                            }
                        }
                    }
                }
            } else {
                this.label = 1;
                if (v8_1.h(this) != v0) {
                }
            }
        } else {
            if (v1_0 == 1) {
                kotlin.e.b(p8);
            } else {
                if (v1_0 == 2) {
                    kotlin.e.b(p8);
                } else {
                    if (v1_0 == 3) {
                        v1_5 = ((java.util.Iterator) this.L$1);
                        v4_2 = ((com.yunke.live.business.director.studio.StudioDirectorManager) this.L$0);
                        kotlin.e.b(p8);
                    } else {
                        if (v1_0 != 4) {
                            kotlin.l v7_1 = new IllegalStateException;
                            v7_1("call to \'resume\' before \'invoke\' with coroutine");
                            throw v7_1;
                        } else {
                            v1_5 = ((java.util.Iterator) this.L$1);
                            v4_2 = ((com.yunke.live.business.director.studio.StudioDirectorManager) this.L$0);
                            kotlin.e.b(p8);
                        }
                    }
                }
            }
        }
        return v0;
    }
}
