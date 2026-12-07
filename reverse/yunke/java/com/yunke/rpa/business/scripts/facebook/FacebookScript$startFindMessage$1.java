package com.yunke.rpa.business.scripts.facebook;
final class FacebookScript$startFindMessage$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public FacebookScript$startFindMessage$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.business.scripts.facebook.FacebookScript$startFindMessage$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.facebook.FacebookScript$startFindMessage$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        Object v1 = kotlin.coroutines.intrinsics.a.e();
        int v2_2 = this.label;
        if (v2_2 == 0) {
            kotlin.e.b(p9);
        } else {
            if (v2_2 != 1) {
                kotlin.l v8_2 = new IllegalStateException;
                v8_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v8_2;
            } else {
                kotlin.e.b(p9);
                int v2_1 = 0;
                if ((!com.yunke.rpa.business.scripts.facebook.e.c) && (com.yunke.rpa.business.scripts.facebook.e.b)) {
                    if (!com.yunke.rpa.business.scripts.facebook.e.d) {
                        com.yunke.rpa.business.scripts.facebook.a v5_2;
                        java.util.ArrayList v9_12 = com.yunke.rpa.util.By.a.c("androidx.recyclerview.widget.RecyclerView").j("Comments will appear here").s(1000);
                        if (v9_12 == null) {
                            com.yunke.rpa.business.scripts.facebook.a v5_0 = new Object[0];
                            timber.log.Timber.a.v("FacebookHelper").r("未找到 RecyclerView", v5_0);
                            v5_2 = kotlin.collections.o.j();
                            if (!v5_2.isEmpty()) {
                                java.util.ArrayList v9_18 = new java.util.ArrayList();
                                int v4_12 = v5_2.iterator();
                                while (v4_12.hasNext()) {
                                    com.yunke.rpa.business.scripts.facebook.a v5_7 = v4_12.next();
                                    if (!com.yunke.rpa.business.scripts.facebook.b.a.contains(((com.yunke.rpa.business.scripts.facebook.a) v5_7).a())) {
                                        v9_18.add(v5_7);
                                    }
                                }
                                if (!v9_18.isEmpty()) {
                                    int v4_14 = v9_18.size();
                                    while (v2_1 < v4_14) {
                                        com.yunke.rpa.business.scripts.facebook.a v5_5 = v9_18.get(v2_1);
                                        v2_1++;
                                        com.yunke.rpa.business.scripts.facebook.a v5_6 = ((com.yunke.rpa.business.scripts.facebook.a) v5_5);
                                        com.yunke.rpa.business.scripts.facebook.b.c(v5_6);
                                        com.yunke.rpa.business.scripts.facebook.b.e(v5_6);
                                    }
                                }
                            }
                        } else {
                            int v4_7 = v9_12.getChildCount();
                            v5_2 = new java.util.ArrayList();
                            boolean v6_1 = kotlin.ranges.a.d((v4_7 - 1), 0);
                            int v4_9 = kotlin.ranges.a.d((v4_7 - 10), 0);
                            if (v4_9 > v6_1) {
                            }
                            while(true) {
                                kotlin.collections.ArrayDeque v7_0 = v9_12.getChild(v6_1);
                                if (v7_0 != null) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v7_0);
                                    kotlin.collections.ArrayDeque v7_1 = com.yunke.rpa.business.scripts.facebook.b.a(v7_0);
                                    if (v7_1 != null) {
                                        v5_2.add(0, v7_1);
                                    }
                                } else {
                                }
                                if (v6_1 == v4_9) {
                                    break;
                                }
                                v6_1--;
                            }
                        }
                    }
                } else {
                    int v2_0 = new Object[0];
                    timber.log.Timber.a.v("FacebookScript").a("直播已停止或未开始，跳过消息处理", v2_0);
                }
            }
        }
        if ((!com.yunke.rpa.business.scripts.facebook.e.b) || (com.yunke.rpa.business.scripts.facebook.e.c)) {
            return kotlin.l.a;
        } else {
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(3000, this) != v1) {
            } else {
                return v1;
            }
        }
    }
}
