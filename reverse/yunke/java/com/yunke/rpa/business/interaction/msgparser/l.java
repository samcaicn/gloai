package com.yunke.rpa.business.interaction.msgparser;
public final class l extends com.yunke.rpa.business.interaction.msgparser.a {
    public final String c;
    public long d;
    public long e;
    public long f;

    public l(long p2, com.yunke.rpa.data.d p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "livingDataRepository");
        super(p2, p4);
        super.c = p5;
        return;
    }

    public final Object a(com.yunke.api.live.model.BaseMessageNano p21, kotlin.coroutines.jvm.internal.ContinuationImpl p22)
    {
        com.yunke.rpa.business.interaction.msgparser.TiktokHookMessageParser$parseActionMessage$1 v3_1;
        if (!(p22 instanceof com.yunke.rpa.business.interaction.msgparser.TiktokHookMessageParser$parseActionMessage$1)) {
            v3_1 = new com.yunke.rpa.business.interaction.msgparser.TiktokHookMessageParser$parseActionMessage$1(this, p22);
        } else {
            v3_1 = ((com.yunke.rpa.business.interaction.msgparser.TiktokHookMessageParser$parseActionMessage$1) p22);
            Object v4_2 = ((com.yunke.rpa.business.interaction.msgparser.TiktokHookMessageParser$parseActionMessage$1) p22).label;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.msgparser.TiktokHookMessageParser$parseActionMessage$1) p22).label = (v4_2 - -2147483648);
            }
        }
        com.yunke.rpa.business.interaction.msgparser.TiktokHookMessageParser$parseActionMessage$4 v2_3 = v3_1.result;
        Object v4_1 = kotlin.coroutines.intrinsics.a.e();
        String v5_0 = v3_1.label;
        if (v5_0 == null) {
            kotlin.e.b(v2_3);
            if (!(p21 instanceof com.yunke.api.live.model.YKEnterRoomMessage)) {
                if (!(p21 instanceof com.yunke.api.live.model.YKFollowMessage)) {
                    if (!(p21 instanceof com.yunke.api.live.model.YKLikeMessage)) {
                        return 0;
                    } else {
                        String v11_1;
                        this.f = (this.f + 1);
                        com.yunke.rpa.model.db.LikeEntity v7_6 = p21.getUserName();
                        long v10_3 = this.f;
                        int v8_4 = new StringBuilder();
                        v8_4.append(" 点赞 昵称= ");
                        v8_4.append(v7_6);
                        v8_4.append("  本场点赞= ");
                        v8_4.append(v10_3);
                        int v8_5 = new Object[0];
                        timber.log.Timber.a.a(v8_4.toString(), v8_5);
                        com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.TiktokHookMessageParser$parseActionMessage$4(p21, this));
                        int v9_4 = this.a;
                        String v1_4 = p21.getUserName();
                        if (v1_4 != null) {
                            v11_1 = v1_4;
                        } else {
                            v11_1 = "";
                        }
                        com.yunke.rpa.model.db.LikeEntity v7_10 = new com.yunke.rpa.model.db.LikeEntity(0, v9_4, v11_1, 1, this.f, 0, 0, 97, 0);
                        Object v0_12 = this.b;
                        v3_1.L$0 = v7_10;
                        v3_1.label = 3;
                        if (v0_12.g(v7_10, v3_1) != v4_1) {
                            return v7_10;
                        }
                    }
                } else {
                    long v12_0;
                    this.d = (this.d + 1);
                    String v6_6 = p21.getUserName();
                    long v10_4 = this.d;
                    int v8_8 = new StringBuilder();
                    v8_8.append(" 关注 昵称= ");
                    v8_8.append(v6_6);
                    v8_8.append(" 关注了主播 , 本场关注数= ");
                    v8_8.append(v10_4);
                    int v8_9 = new Object[0];
                    timber.log.Timber.a.a(v8_8.toString(), v8_9);
                    com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.TiktokHookMessageParser$parseActionMessage$3(p21, this));
                    long v10_0 = this.a;
                    String v1_1 = p21.getUserName();
                    if (v1_1 != null) {
                        v12_0 = v1_1;
                    } else {
                        v12_0 = "";
                    }
                    int v8_1 = new com.yunke.rpa.model.db.FollowEntity(0, v10_0, v12_0, this.d, 0, 0, 49, 0);
                    Object v0_1 = this.b;
                    v3_1.L$0 = v8_1;
                    v3_1.label = 2;
                    if (v0_1.f(v8_1, v3_1) != v4_1) {
                        return v8_1;
                    }
                }
            } else {
                long v13_1;
                this.e = (this.e + 1);
                com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.TiktokHookMessageParser$parseActionMessage$2(p21, this));
                String v6_2 = p21.getUserName();
                com.yunke.rpa.model.db.LikeEntity v7_1 = new StringBuilder();
                v7_1.append(v6_2);
                v7_1.append(" 进入了直播间");
                com.yunke.rpa.model.db.LikeEntity v7_2 = new Object[0];
                timber.log.Timber.a.a(v7_1.toString(), v7_2);
                String v11_0 = this.a;
                String v1_2 = p21.getUserName();
                if (v1_2 != null) {
                    v13_1 = v1_2;
                } else {
                    v13_1 = "";
                }
                int v9_2 = new com.yunke.rpa.model.db.AudienceEntity(0, v11_0, v13_1, this.e, 0, 0, 49, 0);
                Object v0_3 = this.b;
                v3_1.L$0 = v9_2;
                v3_1.label = 1;
                if (v0_3.c(v9_2, v3_1) != v4_1) {
                    return v9_2;
                }
            }
            return v4_1;
        } else {
            Object v0_6;
            if (v5_0 == 1) {
                v0_6 = ((com.yunke.rpa.model.db.AudienceEntity) v3_1.L$0);
            } else {
                if (v5_0 == 2) {
                    v0_6 = ((com.yunke.rpa.model.db.FollowEntity) v3_1.L$0);
                } else {
                    if (v5_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_6 = ((com.yunke.rpa.model.db.LikeEntity) v3_1.L$0);
                    }
                }
            }
            kotlin.e.b(v2_3);
            return v0_6;
        }
    }

    public final Object b(com.yunke.api.live.model.YKDanmakuMessage p25, kotlin.coroutines.jvm.internal.ContinuationImpl p26)
    {
        com.yunke.rpa.business.interaction.msgparser.TiktokHookMessageParser$parse$1 v3_1;
        if (!(p26 instanceof com.yunke.rpa.business.interaction.msgparser.TiktokHookMessageParser$parse$1)) {
            v3_1 = new com.yunke.rpa.business.interaction.msgparser.TiktokHookMessageParser$parse$1(this, p26);
        } else {
            v3_1 = ((com.yunke.rpa.business.interaction.msgparser.TiktokHookMessageParser$parse$1) p26);
            Object v4_2 = ((com.yunke.rpa.business.interaction.msgparser.TiktokHookMessageParser$parse$1) p26).label;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.msgparser.TiktokHookMessageParser$parse$1) p26).label = (v4_2 - -2147483648);
            }
        }
        com.yunke.rpa.model.db.BarrageEntity v0_3;
        boolean v2_0 = v3_1.result;
        Object v4_1 = kotlin.coroutines.intrinsics.a.e();
        String v5_0 = v3_1.label;
        if (v5_0 == null) {
            kotlin.e.b(v2_0);
            com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.TiktokHookMessageParser$parse$2(p25));
            String v5_2 = new StringBuilder();
            v5_2.append("收到弹幕：");
            v5_2.append(p25);
            Object[] v7_2 = new Object[0];
            timber.log.Timber.a.a(v5_2.toString(), v7_2);
            long v11 = this.a;
            boolean v2_5 = p25.getUserName();
            if (!v2_5) {
                v2_5 = "";
            }
            com.yunke.rpa.model.db.BarrageEntity v8_1 = new com.yunke.rpa.model.db.BarrageEntity(0, v11, v2_5, p25.getUserId(), 0, p25.getText(), 0, 0, 0, d4.a.c(kotlin.jvm.internal.Intrinsics.areEqual(this.c, p25.getUserName())), 0, 1473, 0);
            com.yunke.rpa.model.db.BarrageEntity v0_1 = this.b;
            v3_1.L$0 = v8_1;
            v3_1.label = 1;
            if (v0_1.d(v8_1, v3_1) != v4_1) {
                v0_3 = v8_1;
            } else {
                return v4_1;
            }
        } else {
            if (v5_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_3 = ((com.yunke.rpa.model.db.BarrageEntity) v3_1.L$0);
                kotlin.e.b(v2_0);
            }
        }
        return kotlin.collections.o.o(new Object[] {v0_3}));
    }
}
