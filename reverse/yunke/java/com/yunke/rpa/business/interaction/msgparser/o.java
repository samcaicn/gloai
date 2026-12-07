package com.yunke.rpa.business.interaction.msgparser;
public final class o extends com.yunke.rpa.business.interaction.msgparser.a {
    public long c;
    public long d;
    public long e;
    public final java.util.ArrayList f;

    public o(long p2, com.yunke.rpa.data.d p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "livingDataRepository");
        super(p2, p4);
        super.f = new java.util.ArrayList();
        return;
    }

    public final Object a(String p29, String p30, kotlin.coroutines.jvm.internal.ContinuationImpl p31)
    {
        long v3_3;
        if (!(p31 instanceof com.yunke.rpa.business.interaction.msgparser.XHSMessageParser$parse$1)) {
            v3_3 = new com.yunke.rpa.business.interaction.msgparser.XHSMessageParser$parse$1(this, p31);
        } else {
            v3_3 = ((com.yunke.rpa.business.interaction.msgparser.XHSMessageParser$parse$1) p31);
            long v4_7 = ((com.yunke.rpa.business.interaction.msgparser.XHSMessageParser$parse$1) p31).label;
            if ((v4_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.msgparser.XHSMessageParser$parse$1) p31).label = (v4_7 - -2147483648);
            }
        }
        com.yunke.rpa.model.db.BarrageEntity v0_3;
        com.yunke.rpa.model.db.BarrageEntity v0_6;
        com.yunke.rpa.model.db.BarrageEntity v0_9;
        com.yunke.rpa.model.db.BarrageEntity v0_12;
        int v2_2 = v3_3;
        long v3_8 = v2_2.result;
        long v4_2 = kotlin.coroutines.intrinsics.a.e();
        long v5_4 = v2_2.label;
        String v8_0 = 1;
        if (v5_4 == 0) {
            kotlin.e.b(v3_8);
            if ((!kotlin.text.t.F(p29, "小助手", 0, 2, 0)) && ((!kotlin.text.t.F(p29, "通知", 0, 2, 0)) && (!kotlin.text.t.F(p29, "主播", 0, 2, 0)))) {
                long v3_4;
                com.yunke.rpa.business.interaction.msgparser.XHSMessageParser$parse$2 v12_6 = kotlin.text.StringsKt__StringsKt.U0(kotlin.text.StringsKt__StringsKt.m0(p30, "粉丝")).toString();
                com.yunke.rpa.model.db.BarrageEntity v1_10 = kotlin.text.StringsKt__StringsKt.U0(kotlin.text.StringsKt__StringsKt.V0(kotlin.text.StringsKt__StringsKt.m0(kotlin.text.StringsKt__StringsKt.V0(p29).toString(), "粉丝")).toString()).toString();
                if (!kotlin.text.t.t(v12_6, "关注了主播", 0, 2, 0)) {
                    if ((!kotlin.text.t.t(v12_6, "为你点赞了", 0, 2, 0)) && (!kotlin.text.StringsKt__StringsKt.K(v12_6, "为你连赞", 0, 2, 0))) {
                        if (!kotlin.text.t.t(v12_6, "来了", 0, 2, 0)) {
                            int v11_0;
                            String v7_2;
                            String v7_8 = new StringBuilder();
                            v7_8.append("弹幕 昵称=");
                            v7_8.append(v1_10);
                            v7_8.append("，内容=");
                            v7_8.append(p30);
                            int v10_11 = new Object[0];
                            timber.log.Timber.a.a(v7_8.toString(), v10_11);
                            long v3_32 = new StringBuilder();
                            v3_32.append("弹幕：  ");
                            v3_32.append(v1_10);
                            v3_32.append(" ： ");
                            v3_32.append(p30);
                            long v3_0 = v3_32.toString();
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_0, "message");
                            h.a.a.setValue(v3_0);
                            long v3_1 = v4_2;
                            long v4_0 = this.a;
                            if (v1_10.length() != 0) {
                                v11_0 = 0;
                                v7_2 = v1_10;
                            } else {
                                int v10_2 = java.util.UUID.randomUUID().toString();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_2, "toString(...)");
                                v11_0 = 0;
                                v7_2 = v10_2;
                            }
                            if (v1_10.length() != 0) {
                                v8_0 = v11_0;
                            }
                            long v27 = v3_1;
                            com.yunke.rpa.business.interaction.msgparser.XHSMessageParser$parse$2 v26 = v2_2;
                            com.yunke.rpa.model.db.BarrageEntity v1_2 = new com.yunke.rpa.model.db.BarrageEntity(0, v4_0, v1_10, v7_2, v8_0, p30, 0, 0, 0, 0, 0, 1985, 0);
                            com.yunke.rpa.model.db.BarrageEntity v0_1 = this.b;
                            com.yunke.rpa.business.interaction.msgparser.XHSMessageParser$parse$2 v12_2 = v26;
                            v12_2.L$0 = v1_2;
                            v12_2.label = 4;
                            v3_4 = v27;
                            if (v0_1.d(v1_2, v12_2) != v3_4) {
                                v0_3 = v1_2;
                                return kotlin.collections.o.o(new Object[] {v0_3}));
                            }
                        } else {
                            long v5_1 = (this.e + 1);
                            this.e = v5_1;
                            long v3_6 = new StringBuilder();
                            v3_6.append(v1_10);
                            v3_6.append(" 进入了直播间, 观众数：");
                            v3_6.append(v5_1);
                            long v3_7 = v3_6.toString();
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_7, "message");
                            h.a.a.setValue(v3_7);
                            int v13_3 = new com.yunke.rpa.model.db.AudienceEntity(0, this.a, v1_10, this.e, 0, 0, 49, 0);
                            com.yunke.rpa.model.db.BarrageEntity v0_4 = this.b;
                            v2_2.L$0 = v13_3;
                            v2_2.label = 3;
                            if (v0_4.c(v13_3, v2_2) != v4_2) {
                                v0_6 = v13_3;
                                return kotlin.collections.o.o(new Object[] {v0_6}));
                            } else {
                                v3_4 = v4_2;
                            }
                        }
                    } else {
                        com.yunke.rpa.business.interaction.msgparser.XHSMessageParser$parse$2 v12_3 = v2_2;
                        v3_4 = v4_2;
                        long v4_4 = (this.d + 1);
                        this.d = v4_4;
                        String v6_3 = new StringBuilder();
                        v6_3.append(" 点赞 昵称= ");
                        v6_3.append(v1_10);
                        v6_3.append("  本场点赞= ");
                        v6_3.append(v4_4);
                        long v5_5 = new Object[0];
                        timber.log.Timber.a.a(v6_3.toString(), v5_5);
                        com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.XHSMessageParser$parse$2(v1_10, this));
                        int v13_5 = new com.yunke.rpa.model.db.LikeEntity(0, this.a, v1_10, 1, this.d, 0, 0, 97, 0);
                        com.yunke.rpa.model.db.BarrageEntity v0_7 = this.b;
                        v12_3.L$0 = v13_5;
                        v12_3.label = 2;
                        if (v0_7.g(v13_5, v12_3) != v3_4) {
                            v0_9 = v13_5;
                            return kotlin.collections.o.o(new Object[] {v0_9}));
                        }
                    }
                } else {
                    String v6_7 = (this.c + 1);
                    this.c = v6_7;
                    long v9_2 = new StringBuilder();
                    v9_2.append("关注  昵称= ");
                    v9_2.append(v1_10);
                    v9_2.append(" 关注了主播 , 本场关注数= ");
                    v9_2.append(v6_7);
                    long v5_6 = new Object[0];
                    timber.log.Timber.a.a(v9_2.toString(), v5_6);
                    long v5_7 = this.c;
                    long v3_11 = new StringBuilder();
                    v3_11.append(v1_10);
                    v3_11.append(" 关注了主播, 本场关注数= ");
                    v3_11.append(v5_7);
                    long v3_12 = v3_11.toString();
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_12, "message");
                    h.a.a.setValue(v3_12);
                    int v13_7 = new com.yunke.rpa.model.db.FollowEntity(0, this.a, v1_10, this.c, 0, 0, 49, 0);
                    com.yunke.rpa.model.db.BarrageEntity v0_10 = this.b;
                    v2_2.L$0 = v13_7;
                    v2_2.label = 1;
                    if (v0_10.f(v13_7, v2_2) != v4_2) {
                        v0_12 = v13_7;
                        return kotlin.collections.o.o(new Object[] {v0_12}));
                    }
                }
                return v3_4;
            } else {
                return this.f;
            }
        } else {
            if (v5_4 == 1) {
                v0_12 = ((com.yunke.rpa.model.db.FollowEntity) v2_2.L$0);
                kotlin.e.b(v3_8);
                return kotlin.collections.o.o(new Object[] {v0_12}));
            } else {
                if (v5_4 == 2) {
                    v0_9 = ((com.yunke.rpa.model.db.LikeEntity) v2_2.L$0);
                    kotlin.e.b(v3_8);
                    return kotlin.collections.o.o(new Object[] {v0_9}));
                } else {
                    if (v5_4 == 3) {
                        v0_6 = ((com.yunke.rpa.model.db.AudienceEntity) v2_2.L$0);
                        kotlin.e.b(v3_8);
                        return kotlin.collections.o.o(new Object[] {v0_6}));
                    } else {
                        if (v5_4 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_3 = ((com.yunke.rpa.model.db.BarrageEntity) v2_2.L$0);
                            kotlin.e.b(v3_8);
                        }
                    }
                }
            }
        }
        return kotlin.collections.o.o(new Object[] {v0_3}));
    }
}
