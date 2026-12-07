package com.yunke.rpa.business.interaction.msgparser;
public final class m extends com.yunke.rpa.business.interaction.msgparser.a {
    public final java.util.List c;
    public long d;
    public long e;
    public long f;
    public final java.util.ArrayList g;

    public m(long p18, com.yunke.rpa.data.d p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "livingDataRepository");
        super(p18, p20);
        String v4 = "Duration: 0 min";
        String v6 = "Invite another host";
        String v8 = "Claim and use flares to attract more viewers";
        String v10 = "Just followed you";
        String v12 = "needed to reach stage";
        String v14 = "Welcome to TikTok LIVE! Have fun interacting with your viewers in real time.";
        super.c = kotlin.collections.o.m(new String[] {"You waved at", "Keep going! We’re letting more viewers know you’re LIVE."}));
        super.g = new java.util.ArrayList();
        return;
    }

    public final Object a(com.yunke.rpa.model.TikTokBarrageInfo p28, String p29, kotlin.coroutines.jvm.internal.ContinuationImpl p30)
    {
        String v3_1;
        java.util.ArrayList v0_0 = this;
        if (!(p30 instanceof com.yunke.rpa.business.interaction.msgparser.TiktokRPAMessageParser$parse$1)) {
            v3_1 = new com.yunke.rpa.business.interaction.msgparser.TiktokRPAMessageParser$parse$1(this, p30);
        } else {
            v3_1 = ((com.yunke.rpa.business.interaction.msgparser.TiktokRPAMessageParser$parse$1) p30);
            Object v4_2 = ((com.yunke.rpa.business.interaction.msgparser.TiktokRPAMessageParser$parse$1) p30).label;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.msgparser.TiktokRPAMessageParser$parse$1) p30).label = (v4_2 - -2147483648);
            }
        }
        java.util.ArrayList v0_3;
        Object[] v2_18;
        com.yunke.rpa.model.db.BarrageEntity v1_10;
        java.util.ArrayList v0_6;
        java.util.ArrayList v0_9;
        Object[] v2_4 = v3_1.result;
        Object v4_1 = kotlin.coroutines.intrinsics.a.e();
        timber.log.Timber$a v5_7 = v3_1.label;
        if (v5_7 == null) {
            kotlin.e.b(v2_4);
            Object[] v2_19 = p28.getMsg();
            if ((v2_19 != null) && (v2_19.length() != 0)) {
                if ((!kotlin.text.t.t(p28.getMsg(), " joined", 0, 2, 0)) && (!kotlin.text.t.t(p28.getMsg(), " 进入直播间", 0, 2, 0))) {
                    if ((!kotlin.text.StringsKt__StringsKt.K(p28.getMsg(), "LIKE", 0, 2, 0)) && (!kotlin.text.StringsKt__StringsKt.K(p28.getMsg(), "点赞", 0, 2, 0))) {
                        if ((!kotlin.text.StringsKt__StringsKt.K(p28.getMsg(), " followed the LIVE creator", 0, 2, 0)) && (!kotlin.text.StringsKt__StringsKt.K(p28.getMsg(), "关注了主播", 0, 2, 0))) {
                            Object[] v7_15 = new Object[0];
                            timber.log.Timber.a.p("info.msg消息不满足---", v7_15);
                            Object[] v2_11 = p28.getName();
                            if ((v2_11 != null) && (v2_11.length() != 0)) {
                                Object[] v2_13 = p28.getBarrage();
                                if ((v2_13 != null) && (v2_13.length() != 0)) {
                                    Object[] v2_16 = this.c.iterator();
                                    while (v2_16.hasNext()) {
                                        Object[] v7_13 = ((String) v2_16.next());
                                        com.yunke.rpa.model.db.BarrageEntity v11_8 = p28.getName();
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v11_8);
                                        if (!kotlin.text.StringsKt__StringsKt.K(v11_8, v7_13, 0, 2, 0)) {
                                            com.yunke.rpa.model.db.BarrageEntity v11_10 = p28.getBarrage();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v11_10);
                                            if (kotlin.text.StringsKt__StringsKt.K(v11_10, v7_13, 0, 2, 0)) {
                                            }
                                        }
                                        Object[] v2_22 = new Object[0];
                                        timber.log.Timber.a.p("当前是异常数据，直接舍弃---", v2_22);
                                        return this.g;
                                    }
                                    v2_18 = kotlin.jvm.internal.Intrinsics.areEqual(p28.getName(), p29);
                                    timber.log.Timber$a v5_15 = timber.log.Timber.a;
                                    Object[] v7_2 = p28.getName();
                                    String v9_2 = p28.getBarrage();
                                    com.yunke.rpa.model.db.BarrageEntity v11_5 = new StringBuilder();
                                    v11_5.append("弹幕 昵称=");
                                    v11_5.append(v7_2);
                                    v11_5.append(",内容=");
                                    v11_5.append(v9_2);
                                    v11_5.append(", msgType:");
                                    v11_5.append(v2_18);
                                    String v9_3 = new Object[0];
                                    v5_15.a(v11_5.toString(), v9_3);
                                    if (v2_18 != 1) {
                                        Object[] v7_6 = p28.getName();
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v7_6);
                                        long v14_3 = this.a;
                                        String v16_3 = p28.getName();
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v16_3);
                                        if (v7_6.length() == 0) {
                                            v7_6 = java.util.UUID.randomUUID().toString();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_6, "toString(...)");
                                        }
                                        long v18_1;
                                        String v17_3 = v7_6;
                                        Object[] v7_8 = p28.getName();
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v7_8);
                                        if (v7_8.length() != 0) {
                                            v18_1 = 0;
                                        } else {
                                            v18_1 = 1;
                                        }
                                        String v19_2 = p28.getBarrage();
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v19_2);
                                        com.yunke.rpa.model.db.BarrageEntity v11_7 = new com.yunke.rpa.model.db.BarrageEntity(0, v14_3, v16_3, v17_3, v18_1, v19_2, 0, 0, 0, d4.a.c(v2_18), 0, 1473, 0);
                                        com.yunke.rpa.model.db.BarrageEntity v1_6 = new StringBuilder();
                                        v1_6.append("插入的弹幕消息--");
                                        v1_6.append(v11_7);
                                        Object[] v7_11 = new Object[0];
                                        v5_15.p(v1_6.toString(), v7_11);
                                        com.yunke.rpa.model.db.BarrageEntity v1_8 = this.b;
                                        v3_1.L$0 = this;
                                        v3_1.L$1 = v11_7;
                                        v3_1.I$0 = v2_18;
                                        v3_1.label = 4;
                                        if (v1_8.d(v11_7, v3_1) != v4_1) {
                                            v1_10 = v11_7;
                                            if (v2_18 != 1) {
                                                return kotlin.collections.o.o(new Object[] {v1_10}));
                                            } else {
                                                return v0_0.g;
                                            }
                                        }
                                    } else {
                                        return this.g;
                                    }
                                    return v4_1;
                                }
                            }
                            return this.g;
                        } else {
                            this.d = (this.d + 1);
                            p28.setName(kotlin.text.t.B(kotlin.text.t.B(p28.getMsg(), " followed the LIVE creator", "", 0, 4, 0), "关注了主播", "", 0, 4, 0));
                            timber.log.Timber$a v5_20 = p28.getName();
                            com.yunke.rpa.model.db.FollowEntity v8_5 = this.d;
                            Object[] v6_9 = new StringBuilder();
                            v6_9.append("关注  昵称= $");
                            v6_9.append(v5_20);
                            v6_9.append(" 关注了主播 , 本场关注数= ");
                            v6_9.append(v8_5);
                            Object[] v6_0 = new Object[0];
                            timber.log.Timber.a.k(v6_9.toString(), v6_0);
                            com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.TiktokRPAMessageParser$parse$4(p28, this));
                            com.yunke.rpa.model.db.FollowEntity v8_1 = new com.yunke.rpa.model.db.FollowEntity(0, this.a, p28.getName(), this.d, 0, 0, 49, 0);
                            java.util.ArrayList v0_1 = this.b;
                            v3_1.L$0 = v8_1;
                            v3_1.label = 3;
                            if (v0_1.f(v8_1, v3_1) != v4_1) {
                                v0_3 = v8_1;
                                return kotlin.collections.o.o(new Object[] {v0_3}));
                            }
                        }
                    } else {
                        this.f = (this.f + 1);
                        p28.setName(kotlin.text.t.B(p28.getMsg(), " liked the LIVE", "", 0, 4, 0));
                        timber.log.Timber$a v5_4 = p28.getName();
                        Object[] v6_1 = this.f;
                        com.yunke.rpa.model.db.FollowEntity v8_3 = new StringBuilder();
                        v8_3.append("WebcastLikeMessage 点赞 昵称= ");
                        v8_3.append(v5_4);
                        v8_3.append("  本场点赞= ");
                        v8_3.append(v6_1);
                        Object[] v6_2 = new Object[0];
                        timber.log.Timber.a.k(v8_3.toString(), v6_2);
                        com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.TiktokRPAMessageParser$parse$3(p28, this));
                        long v12_2 = this.a;
                        com.yunke.rpa.model.db.BarrageEntity v1_1 = p28.getName();
                        if (v1_1 == null) {
                            v1_1 = "";
                        }
                        long v10_2 = new com.yunke.rpa.model.db.LikeEntity(0, v12_2, v1_1, 1, this.f, 0, 0, 97, 0);
                        java.util.ArrayList v0_4 = this.b;
                        v3_1.L$0 = v10_2;
                        v3_1.label = 2;
                        if (v0_4.g(v10_2, v3_1) != v4_1) {
                            v0_6 = v10_2;
                            return kotlin.collections.o.o(new Object[] {v0_6}));
                        }
                    }
                } else {
                    this.e = (this.e + 1);
                    com.yunke.rpa.model.db.BarrageEntity v1_4 = kotlin.text.StringsKt__StringsKt.o0(p28.getMsg(), " joined");
                    com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.TiktokRPAMessageParser$parse$2(v1_4, this));
                    timber.log.Timber$a v5_11 = new StringBuilder();
                    v5_11.append("进场 昵称= ");
                    v5_11.append(v1_4);
                    v5_11.append(" 进入了直播间");
                    Object[] v6_6 = new Object[0];
                    timber.log.Timber.a.k(v5_11.toString(), v6_6);
                    long v12_4 = new com.yunke.rpa.model.db.AudienceEntity(0, this.a, v1_4, this.e, 0, 0, 49, 0);
                    java.util.ArrayList v0_7 = this.b;
                    v3_1.L$0 = v12_4;
                    v3_1.label = 1;
                    if (v0_7.c(v12_4, v3_1) != v4_1) {
                        v0_9 = v12_4;
                        return kotlin.collections.o.o(new Object[] {v0_9}));
                    }
                }
            }
            return v4_1;
        } else {
            if (v5_7 == 1) {
                v0_9 = ((com.yunke.rpa.model.db.AudienceEntity) v3_1.L$0);
                kotlin.e.b(v2_4);
                return kotlin.collections.o.o(new Object[] {v0_9}));
            } else {
                if (v5_7 == 2) {
                    v0_6 = ((com.yunke.rpa.model.db.LikeEntity) v3_1.L$0);
                    kotlin.e.b(v2_4);
                    return kotlin.collections.o.o(new Object[] {v0_6}));
                } else {
                    if (v5_7 == 3) {
                        v0_3 = ((com.yunke.rpa.model.db.FollowEntity) v3_1.L$0);
                        kotlin.e.b(v2_4);
                        return kotlin.collections.o.o(new Object[] {v0_3}));
                    } else {
                        if (v5_7 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            java.util.ArrayList v0_24 = v3_1.I$0;
                            v1_10 = ((com.yunke.rpa.model.db.BarrageEntity) v3_1.L$1);
                            String v3_5 = ((com.yunke.rpa.business.interaction.msgparser.m) v3_1.L$0);
                            kotlin.e.b(v2_4);
                            v2_18 = v0_24;
                            v0_0 = v3_5;
                        }
                    }
                }
            }
        }
    }

    public final Object b(String p25, kotlin.coroutines.c p26)
    {
        timber.log.Timber$a v3_1;
        if (!(p26 instanceof com.yunke.rpa.business.interaction.msgparser.TiktokRPAMessageParser$parse$6)) {
            v3_1 = new com.yunke.rpa.business.interaction.msgparser.TiktokRPAMessageParser$parse$6(this, p26);
        } else {
            v3_1 = ((com.yunke.rpa.business.interaction.msgparser.TiktokRPAMessageParser$parse$6) p26);
            Object[] v4_8 = ((com.yunke.rpa.business.interaction.msgparser.TiktokRPAMessageParser$parse$6) p26).label;
            if ((v4_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.msgparser.TiktokRPAMessageParser$parse$6) p26).label = (v4_8 - -2147483648);
            }
        }
        com.yunke.rpa.model.db.LikeEntity v0_6;
        com.yunke.rpa.model.db.LikeEntity v0_3;
        com.yunke.rpa.model.db.LikeEntity v0_9;
        com.yunke.rpa.business.interaction.msgparser.TiktokRPAMessageParser$parse$6 v7 = v3_1;
        kotlin.jvm.internal.Ref$ObjectRef v2_0 = v7.result;
        Object v8 = kotlin.coroutines.intrinsics.a.e();
        timber.log.Timber$a v3_10 = v7.label;
        if (v3_10 == null) {
            kotlin.e.b(v2_0);
            if (!kotlin.text.t.t(p25, " joined", 0, 2, 0)) {
                timber.log.Timber$a v3_16;
                long v1_14 = kotlin.text.StringsKt__StringsKt.z0(kotlin.text.t.B(p25, "* *", "", 0, 4, 0), new String[] {":"}), 0, 0, 6, 0);
                kotlin.jvm.internal.Ref$ObjectRef v2_9 = new kotlin.jvm.internal.Ref$ObjectRef();
                if (v1_14.size() <= 1) {
                    v3_16 = "";
                } else {
                    v3_16 = ((String) v1_14.get(0));
                }
                long v1_15;
                v2_9.element = v3_16;
                if (v1_14.size() <= 1) {
                    v1_15 = v1_14.get(0);
                } else {
                    v1_15 = v1_14.get(1);
                }
                long v1_16 = ((String) v1_15);
                if (!kotlin.text.StringsKt__StringsKt.K(v1_16, " followed the LIVE creator", 0, 2, 0)) {
                    if (!kotlin.text.StringsKt__StringsKt.K(v1_16, "LIKE", 0, 2, 0)) {
                        return this.g;
                    } else {
                        this.f = (this.f + 1);
                        long v1_19 = kotlin.text.t.B(((String) v2_9.element), "LIKE", "", 0, 4, 0);
                        v2_9.element = v1_19;
                        Object[] v4_9 = this.f;
                        StringBuilder v6_5 = new StringBuilder();
                        v6_5.append("WebcastLikeMessage 点赞 昵称= ");
                        v6_5.append(v1_19);
                        v6_5.append("  本场点赞= ");
                        v6_5.append(v4_9);
                        Object[] v4_0 = new Object[0];
                        timber.log.Timber.a.p(v6_5.toString(), v4_0);
                        com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.TiktokRPAMessageParser$parse$9(v2_9, this));
                        com.yunke.rpa.model.db.LikeEntity v10_1 = new com.yunke.rpa.model.db.LikeEntity(0, this.a, ((String) v2_9.element), 1, this.f, 0, 0, 97, 0);
                        com.yunke.rpa.model.db.LikeEntity v0_1 = this.b;
                        v7.L$0 = v10_1;
                        v7.label = 3;
                        if (v0_1.g(v10_1, v7) != v8) {
                            v0_3 = v10_1;
                            return kotlin.collections.o.o(new Object[] {v0_3}));
                        }
                    }
                } else {
                    timber.log.Timber$a v3_3 = (this.d + 1);
                    this.d = v3_3;
                    String v5_0 = v2_9.element;
                    StringBuilder v6_1 = new StringBuilder();
                    v6_1.append("关注  昵称= ");
                    v6_1.append(v5_0);
                    v6_1.append(" 关注了主播 , 本场关注数= ");
                    v6_1.append(v3_3);
                    Object[] v4_2 = new Object[0];
                    timber.log.Timber.a.p(v6_1.toString(), v4_2);
                    com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.TiktokRPAMessageParser$parse$8(v2_9, this));
                    int v11_2 = new com.yunke.rpa.model.db.FollowEntity(0, this.a, ((String) v2_9.element), this.d, 0, 0, 49, 0);
                    com.yunke.rpa.model.db.LikeEntity v0_4 = this.b;
                    v7.L$0 = v11_2;
                    v7.label = 2;
                    if (v0_4.f(v11_2, v7) != v8) {
                        v0_6 = v11_2;
                        return kotlin.collections.o.o(new Object[] {v0_6}));
                    }
                }
            } else {
                this.e = (this.e + 1);
                long v1_11 = kotlin.text.StringsKt__StringsKt.o0(p25, " joined");
                com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.TiktokRPAMessageParser$parse$7(v1_11, this));
                timber.log.Timber$a v3_8 = new StringBuilder();
                v3_8.append("进场 昵称= ");
                v3_8.append(v1_11);
                v3_8.append(" 进入了直播间");
                Object[] v4_5 = new Object[0];
                timber.log.Timber.a.p(v3_8.toString(), v4_5);
                String v13_2 = new com.yunke.rpa.model.db.AudienceEntity(0, this.a, v1_11, this.e, 0, 0, 49, 0);
                com.yunke.rpa.model.db.LikeEntity v0_7 = this.b;
                v7.L$0 = v13_2;
                v7.label = 1;
                if (v0_7.c(v13_2, v7) != v8) {
                    v0_9 = v13_2;
                    return kotlin.collections.o.o(new Object[] {v0_9}));
                }
            }
            return v8;
        } else {
            if (v3_10 == 1) {
                v0_9 = ((com.yunke.rpa.model.db.AudienceEntity) v7.L$0);
                kotlin.e.b(v2_0);
                return kotlin.collections.o.o(new Object[] {v0_9}));
            } else {
                if (v3_10 == 2) {
                    v0_6 = ((com.yunke.rpa.model.db.FollowEntity) v7.L$0);
                    kotlin.e.b(v2_0);
                    return kotlin.collections.o.o(new Object[] {v0_6}));
                } else {
                    if (v3_10 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_3 = ((com.yunke.rpa.model.db.LikeEntity) v7.L$0);
                        kotlin.e.b(v2_0);
                    }
                }
            }
        }
        return kotlin.collections.o.o(new Object[] {v0_3}));
    }
}
