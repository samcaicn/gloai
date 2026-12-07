package com.yunke.rpa.business.interaction.msgparser;
public final class h extends com.yunke.rpa.business.interaction.msgparser.a {
    public long c;
    public long d;
    public long e;
    public final kotlin.c f;

    public h(long p2, com.yunke.rpa.data.d p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "livingDataRepository");
        super(p2, p4);
        super.f = kotlin.d.a(com.yunke.rpa.business.interaction.msgparser.MtMessageParser$anchorNickname$2.INSTANCE);
        return;
    }

    public final Object a(String p32, String p33, String p34, kotlin.coroutines.jvm.internal.ContinuationImpl p35)
    {
        kotlinx.coroutines.flow.q v5_1;
        if (!(p35 instanceof com.yunke.rpa.business.interaction.msgparser.MtMessageParser$parse$1)) {
            v5_1 = new com.yunke.rpa.business.interaction.msgparser.MtMessageParser$parse$1(this, p35);
        } else {
            v5_1 = ((com.yunke.rpa.business.interaction.msgparser.MtMessageParser$parse$1) p35);
            long v6_10 = ((com.yunke.rpa.business.interaction.msgparser.MtMessageParser$parse$1) p35).label;
            if ((v6_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.msgparser.MtMessageParser$parse$1) p35).label = (v6_10 - -2147483648);
            }
        }
        com.yunke.rpa.model.db.BarrageEntity v0_9;
        com.yunke.rpa.model.db.BarrageEntity v0_12;
        com.yunke.rpa.model.db.BarrageEntity v0_3;
        com.yunke.rpa.model.db.BarrageEntity v0_6;
        long v7_2 = v5_1;
        long v4_3 = v7_2.result;
        int v8_2 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.flow.q v5_5 = v7_2.label;
        Object v10_0 = 1;
        if (v5_5 == null) {
            kotlin.e.b(v4_3);
            if ((p34 == null) || (kotlin.text.t.F(p34, "主播", 0, 2, 0) != 1)) {
                if (!kotlin.text.t.F(p32, "【主播】", 0, 2, 0)) {
                    if ((p33 == null) || ((p33.length() == 0) || (!kotlin.text.StringsKt__StringsKt.K(p33, ((String) this.f.getValue()), 0, 2, 0)))) {
                        Object v12_2;
                        if (!kotlin.text.StringsKt__StringsKt.K(p32, "关注了主播", 0, 2, 0)) {
                            if (!kotlin.text.t.t(p32, "为主播点赞了", 0, 2, 0)) {
                                if (!kotlin.text.t.t(p32, "进入直播间", 0, 2, 0)) {
                                    String v9_0;
                                    kotlinx.coroutines.flow.q v5_18 = new StringBuilder();
                                    v5_18.append("弹幕 昵称= ");
                                    v5_18.append(p33);
                                    v5_18.append(" 内容= ");
                                    v5_18.append(p32);
                                    String v9_5 = new Object[0];
                                    timber.log.Timber.a.a(v5_18.toString(), v9_5);
                                    long v3_29 = new StringBuilder();
                                    v3_29.append("弹幕：  ");
                                    v3_29.append(p33);
                                    v3_29.append(" ： ");
                                    v3_29.append(p32);
                                    long v3_30 = v3_29.toString();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_30, "message");
                                    h.a.a.setValue(v3_30);
                                    long v3_1 = 0;
                                    long v4_18 = this.a;
                                    if (p33 != null) {
                                        v9_0 = p33;
                                    } else {
                                        v9_0 = "";
                                    }
                                    if (p33 != null) {
                                        if (p33.length() != 0) {
                                            v3_1 = p33;
                                        } else {
                                            v3_1 = java.util.UUID.randomUUID().toString();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "toString(...)");
                                        }
                                    }
                                    if ((p33 != null) && (p33.length() != 0)) {
                                        v10_0 = 0;
                                    }
                                    Object v30 = v8_2;
                                    com.yunke.rpa.business.interaction.msgparser.MtMessageParser$parse$1 v29 = v7_2;
                                    com.yunke.rpa.model.db.BarrageEntity v1_2 = new com.yunke.rpa.model.db.BarrageEntity(0, v4_18, v9_0, v3_1, v10_0, p32, 0, 0, 0, d4.a.c(0), 0, 1473, 0);
                                    com.yunke.rpa.model.db.BarrageEntity v0_1 = this.b;
                                    com.yunke.rpa.business.interaction.msgparser.MtMessageParser$parse$1 v11_3 = v29;
                                    v11_3.L$0 = v1_2;
                                    v11_3.label = 4;
                                    v12_2 = v30;
                                    if (v0_1.d(v1_2, v11_3) != v12_2) {
                                        v0_3 = v1_2;
                                        return kotlin.collections.o.o(new Object[] {v0_3}));
                                    }
                                } else {
                                    com.yunke.rpa.model.db.BarrageEntity v1_5 = ((String) kotlin.text.StringsKt__StringsKt.z0(p32, new String[] {"进入直播间"}), 0, 0, 6, 0).get(0));
                                    int v2_5 = (this.d + 1);
                                    this.d = v2_5;
                                    long v4_2 = new StringBuilder();
                                    v4_2.append(v1_5);
                                    v4_2.append(" 进入了直播间, 观众数：");
                                    v4_2.append(v2_5);
                                    int v2_6 = v4_2.toString();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v2_6, "message");
                                    h.a.a.setValue(v2_6);
                                    long v3_6 = new StringBuilder();
                                    v3_6.append("WebcastSocialMessage 进入  昵称= ");
                                    v3_6.append(v1_5);
                                    v3_6.append(" 进入了直播间");
                                    long v4_6 = new Object[0];
                                    timber.log.Timber.a.p(v3_6.toString(), v4_6);
                                    com.yunke.rpa.model.db.BarrageEntity v1_6 = new com.yunke.rpa.model.db.AudienceEntity(0, this.a, v1_5, this.d, 0, 0, 49, 0);
                                    com.yunke.rpa.model.db.BarrageEntity v0_4 = this.b;
                                    v7_2.L$0 = v1_6;
                                    v7_2.label = 3;
                                    if (v0_4.c(v1_6, v7_2) != v8_2) {
                                        v0_6 = v1_6;
                                        return kotlin.collections.o.o(new Object[] {v0_6}));
                                    } else {
                                        v12_2 = v8_2;
                                    }
                                }
                            } else {
                                com.yunke.rpa.model.db.BarrageEntity v1_9 = kotlin.text.StringsKt__StringsKt.T0(kotlin.text.t.B(p32, "为主播点赞了", "", 0, 4, 0)).toString();
                                int v2_12 = (this.e + 1);
                                this.e = v2_12;
                                kotlinx.coroutines.flow.q v5_7 = new StringBuilder();
                                v5_7.append(" 点赞 昵称= ");
                                v5_7.append(v1_9);
                                v5_7.append("  本场点赞= ");
                                v5_7.append(v2_12);
                                long v3_9 = new Object[0];
                                timber.log.Timber.a.a(v5_7.toString(), v3_9);
                                com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.MtMessageParser$parse$2(v1_9, this));
                                com.yunke.rpa.model.db.BarrageEntity v1_10 = new com.yunke.rpa.model.db.LikeEntity(0, this.a, v1_9, 1, this.e, 0, 0, 97, 0);
                                com.yunke.rpa.model.db.BarrageEntity v0_7 = this.b;
                                v7_2.L$0 = v1_10;
                                v7_2.label = 2;
                                if (v0_7.g(v1_10, v7_2) != v8_2) {
                                    v0_9 = v1_10;
                                    return kotlin.collections.o.o(new Object[] {v0_9}));
                                }
                            }
                        } else {
                            com.yunke.rpa.model.db.BarrageEntity v1_11 = kotlin.text.t.B(p32, "关注了主播", "", 0, 4, 0);
                            int v2_19 = (this.c + 1);
                            this.c = v2_19;
                            kotlinx.coroutines.flow.q v5_10 = new StringBuilder();
                            v5_10.append("关注  昵称= ");
                            v5_10.append(v1_11);
                            v5_10.append(" 关注了主播 , 本场关注数= ");
                            v5_10.append(v2_19);
                            long v3_11 = new Object[0];
                            timber.log.Timber.a.a(v5_10.toString(), v3_11);
                            int v2_21 = this.c;
                            long v4_15 = new StringBuilder();
                            v4_15.append(v1_11);
                            v4_15.append(" 关注了主播, 本场关注数= ");
                            v4_15.append(v2_21);
                            int v2_22 = v4_15.toString();
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v2_22, "message");
                            h.a.a.setValue(v2_22);
                            com.yunke.rpa.model.db.BarrageEntity v1_12 = new com.yunke.rpa.model.db.FollowEntity(0, this.a, v1_11, this.c, 0, 0, 49, 0);
                            com.yunke.rpa.model.db.BarrageEntity v0_10 = this.b;
                            v7_2.L$0 = v1_12;
                            v7_2.label = 1;
                            if (v0_10.f(v1_12, v7_2) != v8_2) {
                                v0_12 = v1_12;
                                return kotlin.collections.o.o(new Object[] {v0_12}));
                            }
                        }
                        return v12_2;
                    } else {
                        com.yunke.rpa.model.db.BarrageEntity v1_15 = new Object[0];
                        timber.log.Timber.a.a("主播发送的消息忽略", v1_15);
                        return new java.util.ArrayList();
                    }
                } else {
                    com.yunke.rpa.model.db.BarrageEntity v1_13 = new Object[0];
                    timber.log.Timber.a.a("主播发送的消息忽略", v1_13);
                    return new java.util.ArrayList();
                }
            } else {
                return new java.util.ArrayList();
            }
        } else {
            if (v5_5 == 1) {
                v0_12 = ((com.yunke.rpa.model.db.FollowEntity) v7_2.L$0);
                kotlin.e.b(v4_3);
                return kotlin.collections.o.o(new Object[] {v0_12}));
            } else {
                if (v5_5 == 2) {
                    v0_9 = ((com.yunke.rpa.model.db.LikeEntity) v7_2.L$0);
                    kotlin.e.b(v4_3);
                    return kotlin.collections.o.o(new Object[] {v0_9}));
                } else {
                    if (v5_5 == 3) {
                        v0_6 = ((com.yunke.rpa.model.db.AudienceEntity) v7_2.L$0);
                        kotlin.e.b(v4_3);
                        return kotlin.collections.o.o(new Object[] {v0_6}));
                    } else {
                        if (v5_5 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_3 = ((com.yunke.rpa.model.db.BarrageEntity) v7_2.L$0);
                            kotlin.e.b(v4_3);
                        }
                    }
                }
            }
        }
        return kotlin.collections.o.o(new Object[] {v0_3}));
    }
}
