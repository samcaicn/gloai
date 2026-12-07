package com.yunke.rpa.business.scripts.lazada;
final class LazadaScript$startFindMessage$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public LazadaScript$startFindMessage$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.business.scripts.lazada.LazadaScript$startFindMessage$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.lazada.LazadaScript$startFindMessage$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1_1 = this.label;
        if (v1_1 == 0) {
            kotlin.e.b(p9);
        } else {
            if (v1_1 != 1) {
                kotlin.l v8_1 = new IllegalStateException;
                v8_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v8_1;
            } else {
                kotlin.e.b(p9);
                int v1_0 = 0;
                if ((!com.yunke.rpa.business.scripts.lazada.e.c) && (com.yunke.rpa.business.scripts.lazada.e.b)) {
                    int v9_3 = com.yunke.rpa.business.scripts.lazada.b.a();
                    if (!v9_3.isEmpty()) {
                        java.util.ArrayList v3_2 = new java.util.ArrayList();
                        int v9_4 = v9_3.iterator();
                        while (v9_4.hasNext()) {
                            String v4_3 = v9_4.next();
                            if (!com.yunke.rpa.business.scripts.lazada.e.i.contains(((String) v4_3))) {
                                v3_2.add(v4_3);
                            }
                        }
                        if (!v3_2.isEmpty()) {
                            int v9_6 = v3_2.size();
                            while (v1_0 < v9_6) {
                                String v4_1 = v3_2.get(v1_0);
                                v1_0++;
                                String v4_2 = ((String) v4_1);
                                kotlin.collections.ArrayDeque v5_0 = com.yunke.rpa.business.scripts.lazada.e.i;
                                if (v5_0.size() >= 50) {
                                    v5_0.removeFirst();
                                }
                                v5_0.addLast(v4_2);
                                com.yunke.rpa.business.scripts.lazada.b.b(v4_2);
                            }
                        }
                    } else {
                        int v1_2 = new Object[0];
                        timber.log.Timber.a.v("").p("未提取到有效评论", v1_2);
                    }
                } else {
                    int v1_3 = new Object[0];
                    timber.log.Timber.a.v("lazada").a("直播已停止或未开始，跳过消息处理", v1_3);
                }
            }
        }
        if ((!com.yunke.rpa.business.scripts.lazada.e.b) || (com.yunke.rpa.business.scripts.lazada.e.c)) {
            return kotlin.l.a;
        } else {
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(3000, this) != v0) {
            } else {
                return v0;
            }
        }
    }
}
