package com.yunke.rpa.business.interaction.msgparser;
public final class i extends com.yunke.rpa.business.interaction.msgparser.a {
    public long c;
    public long d;

    public i(long p2, com.yunke.rpa.data.d p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "livingDataRepository");
        super(p2, p4);
        return;
    }

    public final Object a(String p33, kotlin.coroutines.c p34)
    {
        long v3_1;
        if (!(p34 instanceof com.yunke.rpa.business.interaction.msgparser.PddMessageParser$parse$1)) {
            v3_1 = new com.yunke.rpa.business.interaction.msgparser.PddMessageParser$parse$1(this, p34);
        } else {
            v3_1 = ((com.yunke.rpa.business.interaction.msgparser.PddMessageParser$parse$1) p34);
            kotlinx.coroutines.flow.q v4_15 = ((com.yunke.rpa.business.interaction.msgparser.PddMessageParser$parse$1) p34).label;
            if ((v4_15 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.msgparser.PddMessageParser$parse$1) p34).label = (v4_15 - -2147483648);
            }
        }
        com.yunke.rpa.model.db.BarrageEntity v0_8;
        com.yunke.rpa.model.db.BarrageEntity v0_3;
        com.yunke.rpa.model.db.BarrageEntity v0_11;
        com.yunke.rpa.business.interaction.msgparser.PddMessageParser$parse$1 v7 = v3_1;
        String v2_4 = v7.result;
        Object v8 = kotlin.coroutines.intrinsics.a.e();
        long v3_7 = v7.label;
        if (v3_7 == 0) {
            kotlin.e.b(v2_4);
            if ((!kotlin.text.t.F(p33, "美化设置", 0, 2, 0)) && (!android.text.TextUtils.isEmpty(p33))) {
                if (!kotlin.text.StringsKt__StringsKt.K(p33, "关注了主播", 0, 2, 0)) {
                    if ((!kotlin.text.StringsKt__StringsKt.K(p33, "来了", 0, 2, 0)) || (!kotlin.text.StringsKt__StringsKt.K(p33, "通过", 0, 2, 0))) {
                        com.yunke.rpa.model.db.BarrageEntity v1_11 = kotlin.text.StringsKt__StringsKt.z0(p33, new String[] {"："}), 0, 0, 6, 0);
                        if ((v1_11 != null) && (v1_11.size() == 2)) {
                            String v22;
                            String v2_26 = ((String) v1_11.get(1));
                            com.yunke.rpa.model.db.BarrageEntity v1_13 = ((String) v1_11.get(0));
                            kotlinx.coroutines.flow.q v4_16 = new StringBuilder();
                            v4_16.append("弹幕 昵称= ");
                            v4_16.append(v1_13);
                            v4_16.append(" 内容= ");
                            v4_16.append(v2_26);
                            int v5_12 = new Object[0];
                            timber.log.Timber.a.a(v4_16.toString(), v5_12);
                            long v3_18 = new StringBuilder();
                            v3_18.append("弹幕：  ");
                            v3_18.append(v1_13);
                            v3_18.append(" ： ");
                            v3_18.append(v2_26);
                            long v3_19 = v3_18.toString();
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_19, "message");
                            h.a.a.setValue(v3_19);
                            long v3_20 = this.a;
                            if (v1_13.length() != 0) {
                                v22 = v1_13;
                            } else {
                                int v5_1 = java.util.UUID.randomUUID().toString();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "toString(...)");
                                v22 = v5_1;
                            }
                            int v23_0;
                            if (v1_13.length() != 0) {
                                v23_0 = 0;
                            } else {
                                v23_0 = 1;
                            }
                            com.yunke.rpa.model.db.BarrageEntity v1_1 = new com.yunke.rpa.model.db.BarrageEntity(0, v3_20, v1_13, v22, v23_0, v2_26, 0, 0, 0, 0, 0, 1985, 0);
                            com.yunke.rpa.model.db.BarrageEntity v0_1 = this.b;
                            v7.L$0 = v1_1;
                            v7.label = 3;
                            if (v0_1.d(v1_1, v7) != v8) {
                                v0_3 = v1_1;
                                return kotlin.collections.o.o(new Object[] {v0_3}));
                            }
                        } else {
                            return new java.util.ArrayList();
                        }
                    } else {
                        com.yunke.rpa.model.db.BarrageEntity v1_4 = ((String) kotlin.text.StringsKt__StringsKt.z0(p33, new String[] {"通过"}), 0, 0, 6, 0).get(0));
                        String v2_2 = (this.d + 1);
                        this.d = v2_2;
                        kotlinx.coroutines.flow.q v4_3 = new StringBuilder();
                        v4_3.append(v1_4);
                        v4_3.append(" 进入了直播间, 观众数：");
                        v4_3.append(v2_2);
                        String v2_3 = v4_3.toString();
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v2_3, "message");
                        h.a.a.setValue(v2_3);
                        long v3_5 = new StringBuilder();
                        v3_5.append("WebcastSocialMessage 进入  昵称= ");
                        v3_5.append(v1_4);
                        v3_5.append(" 进入了直播间");
                        kotlinx.coroutines.flow.q v4_6 = new Object[0];
                        timber.log.Timber.a.p(v3_5.toString(), v4_6);
                        com.yunke.rpa.model.db.BarrageEntity v1_5 = new com.yunke.rpa.model.db.AudienceEntity(0, this.a, v1_4, this.d, 0, 0, 49, 0);
                        com.yunke.rpa.model.db.BarrageEntity v0_6 = this.b;
                        v7.L$0 = v1_5;
                        v7.label = 2;
                        if (v0_6.c(v1_5, v7) != v8) {
                            v0_8 = v1_5;
                            return kotlin.collections.o.o(new Object[] {v0_8}));
                        }
                    }
                } else {
                    com.yunke.rpa.model.db.BarrageEntity v1_6 = kotlin.text.t.B(p33, "关注了主播", "", 0, 4, 0);
                    String v2_10 = (this.c + 1);
                    this.c = v2_10;
                    int v5_7 = new StringBuilder();
                    v5_7.append("WebcastSocialMessage 关注  昵称= ");
                    v5_7.append(v1_6);
                    v5_7.append(" 关注了主播 , 本场关注数= ");
                    v5_7.append(v2_10);
                    long v3_9 = new Object[0];
                    timber.log.Timber.a.p(v5_7.toString(), v3_9);
                    String v2_12 = this.c;
                    kotlinx.coroutines.flow.q v4_11 = new StringBuilder();
                    v4_11.append(v1_6);
                    v4_11.append(" 关注了主播, 本场关注数= ");
                    v4_11.append(v2_12);
                    String v2_13 = v4_11.toString();
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v2_13, "message");
                    h.a.a.setValue(v2_13);
                    com.yunke.rpa.model.db.BarrageEntity v1_7 = new com.yunke.rpa.model.db.FollowEntity(0, this.a, v1_6, this.c, 0, 0, 49, 0);
                    com.yunke.rpa.model.db.BarrageEntity v0_9 = this.b;
                    v7.L$0 = v1_7;
                    v7.label = 1;
                    if (v0_9.f(v1_7, v7) != v8) {
                        v0_11 = v1_7;
                        return kotlin.collections.o.o(new Object[] {v0_11}));
                    }
                }
                return v8;
            } else {
                return new java.util.ArrayList();
            }
        } else {
            if (v3_7 == 1) {
                v0_11 = ((com.yunke.rpa.model.db.FollowEntity) v7.L$0);
                kotlin.e.b(v2_4);
                return kotlin.collections.o.o(new Object[] {v0_11}));
            } else {
                if (v3_7 == 2) {
                    v0_8 = ((com.yunke.rpa.model.db.AudienceEntity) v7.L$0);
                    kotlin.e.b(v2_4);
                    return kotlin.collections.o.o(new Object[] {v0_8}));
                } else {
                    if (v3_7 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_3 = ((com.yunke.rpa.model.db.BarrageEntity) v7.L$0);
                        kotlin.e.b(v2_4);
                    }
                }
            }
        }
        return kotlin.collections.o.o(new Object[] {v0_3}));
    }
}
