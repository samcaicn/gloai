package com.yunke.rpa.business.datareport;
final class LivingDataReportService$startMsgProcessor$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic kotlinx.coroutines.channels.h $channel;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final synthetic com.yunke.rpa.business.datareport.d this$0;

    public LivingDataReportService$startMsgProcessor$1(kotlinx.coroutines.channels.h p1, com.yunke.rpa.business.datareport.d p2, kotlin.coroutines.c p3)
    {
        this.$channel = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.datareport.LivingDataReportService$startMsgProcessor$1(this.$channel, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.datareport.LivingDataReportService$startMsgProcessor$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        Object v1_3;
        java.util.Iterator v6_1;
        Exception v13_1;
        long v7_0;
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object v1_4 = this.label;
        try {
            if (v1_4 == null) {
                kotlin.e.b(p13);
                v13_1 = this.$channel.iterator();
                this.L$0 = v13_1;
                this.L$1 = 0;
                this.L$2 = 0;
                this.label = 1;
                Object v1_7 = v13_1.hasNext(this);
                if (v1_7 != v0_0) {
                    v7_0 = v13_1;
                    p13 = v1_7;
                    if (!((Boolean) p13).booleanValue()) {
                        return kotlin.l.a;
                    } else {
                        Exception v13_6 = v7_0.next();
                        if (!this.this$0.g) {
                            return kotlin.l.a;
                        } else {
                            v6_1 = ((java.util.List) v13_6).iterator();
                            v13_1 = v7_0;
                            if (!v6_1.hasNext()) {
                            } else {
                                v1_3 = v6_1.next();
                                long v7_3 = this.this$0;
                                if (!v7_3.g) {
                                } else {
                                    try {
                                        this.L$0 = v13_1;
                                        this.L$1 = v6_1;
                                        this.L$2 = v1_3;
                                        this.label = 2;
                                    } catch (long v7_6) {
                                        v7_0 = v13_1;
                                        Exception v13_3 = v7_6;
                                        Object[] v9_1 = new StringBuilder();
                                        v9_1.append("processMsg error: ");
                                        v9_1.append(v1_3);
                                        Object[] v9_2 = new Object[0];
                                        timber.log.Timber.a.t(v13_3, v9_1.toString(), v9_2);
                                    }
                                    if (v7_3.b(v1_3, this) != v0_0) {
                                        this.L$0 = v13_1;
                                        this.L$1 = v6_1;
                                        this.L$2 = v1_3;
                                        this.label = 3;
                                        if (kotlinx.coroutines.DelayKt.b(100, this) == v0_0) {
                                        }
                                    } else {
                                    }
                                }
                            }
                        }
                    }
                } else {
                }
            } else {
                if (v1_4 == 1) {
                    Object v1_2 = ((kotlinx.coroutines.channels.ChannelIterator) this.L$0);
                    kotlin.e.b(p13);
                    v7_0 = v1_2;
                } else {
                    try {
                        if (v1_4 == 2) {
                            v1_3 = this.L$2;
                            v6_1 = ((java.util.Iterator) this.L$1);
                            v7_0 = ((kotlinx.coroutines.channels.ChannelIterator) this.L$0);
                            kotlin.e.b(p13);
                            v13_1 = v7_0;
                        } else {
                            if (v1_4 != 3) {
                                kotlin.l v12_2 = new IllegalStateException;
                                v12_2("call to \'resume\' before \'invoke\' with coroutine");
                                throw v12_2;
                            } else {
                                v1_3 = this.L$2;
                                v6_1 = ((java.util.Iterator) this.L$1);
                                v7_0 = ((kotlinx.coroutines.channels.ChannelIterator) this.L$0);
                                kotlin.e.b(p13);
                            }
                        }
                    } catch (Exception v13_3) {
                    }
                }
            }
        } catch (kotlin.l v12_3) {
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.t(v12_3, "msgProcessor error", v0_1);
            return kotlin.l.a;
        }
        return v0_0;
    }
}
