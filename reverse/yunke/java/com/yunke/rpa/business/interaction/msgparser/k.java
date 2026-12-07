package com.yunke.rpa.business.interaction.msgparser;
public final class k extends com.yunke.rpa.business.interaction.msgparser.a {
    public long c;
    public String d;

    public k(long p2, com.yunke.rpa.data.d p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "livingDataRepository");
        super(p2, p4);
        return;
    }

    public static com.yunke.api.live.model.LiveLoginInfo a()
    {
        com.yunke.api.live.model.LiveLoginInfo v0_7 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
        com.yunke.base.utils.JsonUtils v1_4 = com.yunke.api.live.model.LivePlatform.TB.getValue();
        Class v2_1 = new StringBuilder();
        v2_1.append("home_platform_login_info");
        v2_1.append(v1_4);
        com.yunke.api.live.model.LiveLoginInfo v0_1 = v0_7.b(v2_1.toString());
        if ((v0_1 != null) && (v0_1.length() != 0)) {
            return ((com.yunke.api.live.model.LiveLoginInfo) com.yunke.base.utils.JsonUtils.a.a(v0_1, com.yunke.api.live.model.LiveLoginInfo));
        } else {
            return 0;
        }
    }

    public final Object b(String p20, String p21, kotlin.coroutines.jvm.internal.ContinuationImpl p22)
    {
        com.yunke.rpa.business.interaction.msgparser.TaoBaoMessageParser$parseAudienceEnterMessage$1 v4_1;
        if (!(p22 instanceof com.yunke.rpa.business.interaction.msgparser.TaoBaoMessageParser$parseAudienceEnterMessage$1)) {
            v4_1 = new com.yunke.rpa.business.interaction.msgparser.TaoBaoMessageParser$parseAudienceEnterMessage$1(this, p22);
        } else {
            v4_1 = ((com.yunke.rpa.business.interaction.msgparser.TaoBaoMessageParser$parseAudienceEnterMessage$1) p22);
            Object v5_2 = ((com.yunke.rpa.business.interaction.msgparser.TaoBaoMessageParser$parseAudienceEnterMessage$1) p22).label;
            if ((v5_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.msgparser.TaoBaoMessageParser$parseAudienceEnterMessage$1) p22).label = (v5_2 - -2147483648);
            }
        }
        int v0_7;
        double v2_0 = v4_1.result;
        Object v5_1 = kotlin.coroutines.intrinsics.a.e();
        int v6_0 = v4_1.label;
        if (v6_0 == 0) {
            kotlin.e.b(v2_0);
            double v2_3 = new StringBuilder();
            v2_3.append(p20);
            v2_3.append(" 进入了直播间, 当前观众数：");
            v2_3.append(p21);
            double v2_4 = v2_3.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v2_4, "message");
            h.a.a.setValue(v2_4);
            long v8_0 = 0;
            if (p21 != null) {
                int v0_1 = kotlin.text.StringsKt__StringsKt.o0(p21, "人观看");
                if (v0_1 != 0) {
                    if (!kotlin.text.t.t(v0_1, "万", 0, 2, 0)) {
                        v8_0 = Long.parseLong(v0_1);
                    } else {
                        v8_0 = ((long) (Double.parseDouble(kotlin.text.StringsKt__StringsKt.o0(v0_1, "万")) * ((double) 10000)));
                    }
                }
            }
            long v8_3 = new com.yunke.rpa.model.db.AudienceEntity(0, this.a, p20, v8_0, 0, 0, 49, 0);
            int v0_5 = this.b;
            v4_1.L$0 = v8_3;
            v4_1.label = 1;
            if (v0_5.c(v8_3, v4_1) != v5_1) {
                v0_7 = v8_3;
            } else {
                return v5_1;
            }
        } else {
            if (v6_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_7 = ((com.yunke.rpa.model.db.AudienceEntity) v4_1.L$0);
                kotlin.e.b(v2_0);
            }
        }
        return kotlin.collections.o.o(new Object[] {v0_7}));
    }

    public final Object c(String p31, kotlin.coroutines.c p32)
    {
        String v3_1;
        if (!(p32 instanceof com.yunke.rpa.business.interaction.msgparser.TaoBaoMessageParser$parse$1)) {
            v3_1 = new com.yunke.rpa.business.interaction.msgparser.TaoBaoMessageParser$parse$1(this, p32);
        } else {
            v3_1 = ((com.yunke.rpa.business.interaction.msgparser.TaoBaoMessageParser$parse$1) p32);
            long v4_3 = ((com.yunke.rpa.business.interaction.msgparser.TaoBaoMessageParser$parse$1) p32).label;
            if ((v4_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.msgparser.TaoBaoMessageParser$parse$1) p32).label = (v4_3 - -2147483648);
            }
        }
        com.yunke.rpa.model.db.BarrageEntity v0_3;
        com.yunke.rpa.model.db.BarrageEntity v0_6;
        com.yunke.rpa.business.interaction.msgparser.TaoBaoMessageParser$parse$1 v7 = v3_1;
        String v2_1 = v7.result;
        Object v8 = kotlin.coroutines.intrinsics.a.e();
        String v3_7 = v7.label;
        if (v3_7 == null) {
            kotlin.e.b(v2_1);
            if (!kotlin.text.t.t(p31, "[action]", 0, 2, 0)) {
                String v13_1 = kotlin.text.StringsKt__StringsKt.U0(kotlin.text.StringsKt__StringsKt.V0(kotlin.text.t.B(p31, "[fanslevel]", "", 0, 4, 0)).toString()).toString();
                if (!kotlin.text.t.t(p31, "关注了主播", 0, 2, 0)) {
                    String v2_15;
                    String v1_13 = kotlin.text.StringsKt__StringsKt.U(v13_1, " ", 0, 0, 6, 0);
                    String v3_2 = "";
                    if (v1_13 == -1) {
                        v2_15 = "";
                    } else {
                        v2_15 = v13_1.substring(0, v1_13);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_15, "substring(...)");
                        v13_1 = v13_1.substring((v1_13 + 1));
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_1, "substring(...)");
                    }
                    String v20_0;
                    String v5_9 = new StringBuilder();
                    v5_9.append("弹幕 昵称= ");
                    v5_9.append(v2_15);
                    v5_9.append(" 内容= ");
                    v5_9.append(v13_1);
                    String v6_5 = new Object[0];
                    timber.log.Timber.a.a(v5_9.toString(), v6_5);
                    String v1_17 = new StringBuilder();
                    v1_17.append("弹幕：  ");
                    v1_17.append(v2_15);
                    v1_17.append(" ： ");
                    v1_17.append(v13_1);
                    String v1_18 = v1_17.toString();
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_18, "message");
                    h.a.a.setValue(v1_18);
                    long v4_5 = this.a;
                    if (v2_15.length() != 0) {
                        v20_0 = v2_15;
                    } else {
                        String v1_2 = java.util.UUID.randomUUID().toString();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "toString(...)");
                        v20_0 = v1_2;
                    }
                    int v21_0;
                    if (v2_15.length() != 0) {
                        v21_0 = 0;
                    } else {
                        v21_0 = 1;
                    }
                    if (this.d == null) {
                        String v1_5 = com.yunke.rpa.business.interaction.msgparser.k.a();
                        if (v1_5 != null) {
                            String v1_6 = v1_5.getName();
                            if (v1_6 != null) {
                                v3_2 = v1_6;
                            }
                        }
                        this.d = v3_2;
                    }
                    com.yunke.rpa.model.db.BarrageEntity v14_1 = new com.yunke.rpa.model.db.BarrageEntity(0, v4_5, v2_15, v20_0, v21_0, v13_1, 0, 0, 0, d4.a.c(kotlin.jvm.internal.Intrinsics.areEqual(this.d, v2_15)), 0, 1473, 0);
                    com.yunke.rpa.model.db.BarrageEntity v0_1 = this.b;
                    v7.L$0 = v14_1;
                    v7.label = 2;
                    if (v0_1.d(v14_1, v7) != v8) {
                        v0_3 = v14_1;
                        return kotlin.collections.o.o(new Object[] {v0_3}));
                    }
                } else {
                    this.c = (this.c + 1);
                    String v1_11 = kotlin.text.StringsKt__StringsKt.T0(kotlin.text.StringsKt__StringsKt.o0(p31, "关注了主播")).toString();
                    String v5_2 = this.c;
                    String v3_4 = new StringBuilder();
                    v3_4.append("关注 : 昵称= ");
                    v3_4.append(v1_11);
                    v3_4.append(" 关注了主播 , 本场关注数= ");
                    v3_4.append(v5_2);
                    String v5_3 = new Object[0];
                    timber.log.Timber.a.a(v3_4.toString(), v5_3);
                    String v2_2 = this.c;
                    String v5_5 = new StringBuilder();
                    v5_5.append(v1_11);
                    v5_5.append(" 关注了主播, 本场关注数= ");
                    v5_5.append(v2_2);
                    String v2_3 = v5_5.toString();
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v2_3, "message");
                    h.a.a.setValue(v2_3);
                    com.yunke.rpa.model.db.FollowEntity v12_2 = new com.yunke.rpa.model.db.FollowEntity(0, this.a, v1_11, this.c, 0, 0, 49, 0);
                    com.yunke.rpa.model.db.BarrageEntity v0_4 = this.b;
                    v7.L$0 = v12_2;
                    v7.label = 1;
                    if (v0_4.f(v12_2, v7) != v8) {
                        v0_6 = v12_2;
                        return kotlin.collections.o.o(new Object[] {v0_6}));
                    }
                }
                return v8;
            } else {
                return new java.util.ArrayList();
            }
        } else {
            if (v3_7 == 1) {
                v0_6 = ((com.yunke.rpa.model.db.FollowEntity) v7.L$0);
                kotlin.e.b(v2_1);
                return kotlin.collections.o.o(new Object[] {v0_6}));
            } else {
                if (v3_7 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_3 = ((com.yunke.rpa.model.db.BarrageEntity) v7.L$0);
                    kotlin.e.b(v2_1);
                }
            }
        }
        return kotlin.collections.o.o(new Object[] {v0_3}));
    }
}
