package com.yunke.rpa.business.scripts.taobao;
final class TaoBaoScript$startFindAudienceEnter$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    int label;

    public TaoBaoScript$startFindAudienceEnter$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.business.scripts.taobao.TaoBaoScript$startFindAudienceEnter$1;
        this(p2);
        this.L$0 = p1;
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.taobao.TaoBaoScript$startFindAudienceEnter$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlinx.coroutines.m0 v1_1;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.m0 v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p7);
            v1_1 = ((kotlinx.coroutines.m0) this.L$0);
            if ((!com.yunke.rpa.business.scripts.taobao.f.b) || ((!kotlinx.coroutines.n0.e(v1_1)) || (com.yunke.rpa.business.scripts.taobao.f.c))) {
                return kotlin.l.a;
            } else {
                this.L$0 = v1_1;
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(3000, this) != v0) {
                    if ((!com.yunke.rpa.business.scripts.taobao.f.d) && (!com.yunke.rpa.business.scripts.taobao.f.c)) {
                        this.L$0 = v1_1;
                        this.label = 2;
                        if (com.yunke.rpa.business.scripts.taobao.f.a.a(this) == v0) {
                        }
                    }
                }
            }
        } else {
            if (v1_3 == 1) {
                v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                kotlin.e.b(p7);
            } else {
                if (v1_3 != 2) {
                    kotlin.l v6_1 = new IllegalStateException;
                    v6_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_1;
                } else {
                    v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                    kotlin.e.b(p7);
                }
            }
        }
        return v0;
    }
}
