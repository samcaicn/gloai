package com.yunke.rpa.business.interaction.msgparser;
public final class d extends com.yunke.rpa.business.interaction.msgparser.a {
    public long c;
    public long d;
    public long e;
    public final java.util.ArrayList f;
    public String g;

    public d(long p2, com.yunke.rpa.data.d p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "livingDataRepository");
        super(p2, p4);
        super.f = new java.util.ArrayList();
        return;
    }

    public static com.yunke.api.live.model.LiveLoginInfo a()
    {
        com.yunke.api.live.model.LiveLoginInfo v0_7 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
        com.yunke.base.utils.JsonUtils v1_4 = com.yunke.api.live.model.LivePlatform.FACEBOOK.getValue();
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

    public final Object b(String p30, String p31, kotlin.coroutines.jvm.internal.ContinuationImpl p32)
    {
        Object[] v2_1;
        java.util.ArrayList v0_0 = this;
        if (!(p32 instanceof com.yunke.rpa.business.interaction.msgparser.FacebookRPAMessageParser$parseBarrage$1)) {
            v2_1 = new com.yunke.rpa.business.interaction.msgparser.FacebookRPAMessageParser$parseBarrage$1(this, p32);
        } else {
            v2_1 = ((com.yunke.rpa.business.interaction.msgparser.FacebookRPAMessageParser$parseBarrage$1) p32);
            String v3_3 = ((com.yunke.rpa.business.interaction.msgparser.FacebookRPAMessageParser$parseBarrage$1) p32).label;
            if ((v3_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.msgparser.FacebookRPAMessageParser$parseBarrage$1) p32).label = (v3_3 - -2147483648);
            }
        }
        java.util.ArrayList v0_11;
        com.yunke.rpa.model.db.BarrageEntity v12_2;
        java.util.ArrayList v0_25;
        java.util.ArrayList v0_8;
        java.util.ArrayList v0_5;
        Object v1_1 = v2_1.result;
        String v3_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.data.d v4_7 = v2_1.label;
        if (v4_7 == null) {
            int v28;
            kotlin.e.b(v1_1);
            com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.FacebookRPAMessageParser$parseBarrage$2(p30, p31));
            Object v1_18 = kotlin.text.StringsKt__StringsKt.T0(p31).toString();
            com.yunke.rpa.data.d v4_12 = kotlin.text.StringsKt__StringsKt.T0(p30).toString();
            com.yunke.rpa.model.db.BarrageEntity v12_10 = timber.log.Timber.a;
            long v13_4 = v12_10.v("FacebookRPAMessageParser");
            long v14_4 = new StringBuilder();
            v14_4.append("received barrage: nickname=");
            v14_4.append(v4_12);
            v14_4.append(", content=");
            v14_4.append(v1_18);
            long v15_3 = new Object[0];
            v13_4.a(v14_4.toString(), v15_3);
            long v13_5 = this.d(v4_12);
            long v14_7 = ((String) v13_5.component1());
            if (((Number) v13_5.component2()).intValue() != 1) {
                v28 = 0;
            } else {
                v28 = 1;
            }
            if ((v28 != 0) || (!kotlin.text.StringsKt__StringsKt.I(v1_18, "joined", 1))) {
                if ((v28 != 0) || (!kotlin.text.StringsKt__StringsKt.I(v1_18, "followed", 1))) {
                    if ((v28 != 0) || (!kotlin.text.StringsKt__StringsKt.I(v1_18, "liked", 1))) {
                        if (!kotlin.text.StringsKt__StringsKt.I(v1_18, "is watching", 1)) {
                            if ((v4_12.length() != 0) || (v1_18.length() != 0)) {
                                long v18;
                                com.yunke.rpa.data.d v4_18 = v12_10.v("FacebookRPAMessageParser");
                                long v7_7 = new StringBuilder();
                                v7_7.append("弹幕 昵称= ");
                                v7_7.append(v14_7);
                                v7_7.append(" 内容= ");
                                v7_7.append(v1_18);
                                Object[] v8_1 = new Object[0];
                                v4_18.a(v7_7.toString(), v8_1);
                                com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.FacebookRPAMessageParser$parseBarrage$6(v14_7, v1_18));
                                long v7_1 = this.a;
                                if (v14_7.length() != 0) {
                                    v18 = v14_7;
                                } else {
                                    com.yunke.rpa.data.d v4_4 = java.util.UUID.randomUUID().toString();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "toString(...)");
                                    v18 = v4_4;
                                }
                                int v19_0;
                                if (v14_7.length() != 0) {
                                    v19_0 = 0;
                                } else {
                                    v19_0 = 1;
                                }
                                v12_2 = new com.yunke.rpa.model.db.BarrageEntity(0, v7_1, v14_7, v18, v19_0, v1_18, 0, 0, 0, d4.a.c(v28), 0, 1473, 0);
                                if (v28 == 0) {
                                    java.util.ArrayList v0_23 = v0_0.b;
                                    v2_1.L$0 = v12_2;
                                    v2_1.L$1 = 0;
                                    v2_1.label = 5;
                                    if (v0_23.d(v12_2, v2_1) != v3_1) {
                                        v0_25 = v12_2;
                                    } else {
                                        return v3_1;
                                    }
                                } else {
                                    com.yunke.rpa.data.d v4_6 = this.b;
                                    long v7_2 = this.a;
                                    v2_1.L$0 = this;
                                    v2_1.L$1 = v12_2;
                                    v2_1.label = 4;
                                    v4_6.getClass();
                                    v1_1 = com.yunke.rpa.data.d.a(v7_2, v1_18, v2_1);
                                    if (v1_1 != v3_1) {
                                        if (v1_1 == null) {
                                        } else {
                                            Object[] v2_3 = new Object[0];
                                            timber.log.Timber.a.v("FacebookRPAMessageParser").k("当前消息重复,不去存储", v2_3);
                                            return v0_0.f;
                                        }
                                    }
                                }
                            } else {
                                return this.f;
                            }
                        } else {
                            return this.f;
                        }
                    } else {
                        this.e = (this.e + 1);
                        Object v1_2 = v12_10.v("FacebookRPAMessageParser");
                        long v5_2 = this.e;
                        Object[] v8_3 = new StringBuilder();
                        v8_3.append(v4_12);
                        v8_3.append(" 点赞, 本场点赞= ");
                        v8_3.append(v5_2);
                        Object[] v6_0 = new Object[0];
                        v1_2.a(v8_3.toString(), v6_0);
                        com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.FacebookRPAMessageParser$parseBarrage$5(v4_12, this));
                        com.yunke.rpa.model.db.BarrageEntity v12_4 = new com.yunke.rpa.model.db.LikeEntity(0, this.a, v4_12, 1, this.e, 0, 0, 97, 0);
                        java.util.ArrayList v0_3 = this.b;
                        v2_1.L$0 = v12_4;
                        v2_1.label = 3;
                        if (v0_3.g(v12_4, v2_1) != v3_1) {
                            v0_5 = v12_4;
                            return kotlin.collections.o.o(new Object[] {v0_5}));
                        }
                    }
                } else {
                    this.c = (this.c + 1);
                    Object v1_5 = v12_10.v("FacebookRPAMessageParser");
                    long v5_8 = this.c;
                    long v7_5 = new StringBuilder();
                    v7_5.append(v4_12);
                    v7_5.append(" 关注了主播, 本场关注数= ");
                    v7_5.append(v5_8);
                    Object[] v6_2 = new Object[0];
                    v1_5.a(v7_5.toString(), v6_2);
                    com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.FacebookRPAMessageParser$parseBarrage$4(v4_12, this));
                    com.yunke.rpa.model.db.BarrageEntity v12_6 = new com.yunke.rpa.model.db.FollowEntity(0, this.a, v4_12, this.c, 0, 0, 49, 0);
                    java.util.ArrayList v0_6 = this.b;
                    v2_1.L$0 = v12_6;
                    v2_1.label = 2;
                    if (v0_6.f(v12_6, v2_1) != v3_1) {
                        v0_8 = v12_6;
                        return kotlin.collections.o.o(new Object[] {v0_8}));
                    }
                }
            } else {
                this.d = (this.d + 1);
                com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.FacebookRPAMessageParser$parseBarrage$3(v4_12, this));
                Object v1_10 = v12_10.v("FacebookRPAMessageParser");
                long v5_14 = new StringBuilder();
                v5_14.append(v4_12);
                v5_14.append(" 进入了直播间");
                Object[] v6_4 = new Object[0];
                v1_10.a(v5_14.toString(), v6_4);
                com.yunke.rpa.model.db.BarrageEntity v12_8 = new com.yunke.rpa.model.db.AudienceEntity(0, this.a, v4_12, this.d, 0, 0, 49, 0);
                java.util.ArrayList v0_9 = this.b;
                v2_1.L$0 = v12_8;
                v2_1.label = 1;
                if (v0_9.c(v12_8, v2_1) != v3_1) {
                    v0_11 = v12_8;
                    return kotlin.collections.o.o(new Object[] {v0_11}));
                }
            }
        } else {
            if (v4_7 == 1) {
                v0_11 = ((com.yunke.rpa.model.db.AudienceEntity) v2_1.L$0);
                kotlin.e.b(v1_1);
                return kotlin.collections.o.o(new Object[] {v0_11}));
            } else {
                if (v4_7 == 2) {
                    v0_8 = ((com.yunke.rpa.model.db.FollowEntity) v2_1.L$0);
                    kotlin.e.b(v1_1);
                    return kotlin.collections.o.o(new Object[] {v0_8}));
                } else {
                    if (v4_7 == 3) {
                        v0_5 = ((com.yunke.rpa.model.db.LikeEntity) v2_1.L$0);
                        kotlin.e.b(v1_1);
                        return kotlin.collections.o.o(new Object[] {v0_5}));
                    } else {
                        if (v4_7 == 4) {
                            java.util.ArrayList v0_22 = ((com.yunke.rpa.model.db.BarrageEntity) v2_1.L$1);
                            com.yunke.rpa.data.d v4_10 = ((com.yunke.rpa.business.interaction.msgparser.d) v2_1.L$0);
                            kotlin.e.b(v1_1);
                            v12_2 = v0_22;
                            v0_0 = v4_10;
                        } else {
                            if (v4_7 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v0_25 = ((com.yunke.rpa.model.db.BarrageEntity) v2_1.L$0);
                                kotlin.e.b(v1_1);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.collections.o.o(new Object[] {v0_25}));
    }

    public final Object c(String p33, kotlin.coroutines.c p34)
    {
        java.util.ArrayList v0_0 = this;
        Object v2_2 = ((com.yunke.rpa.business.interaction.msgparser.FacebookRPAMessageParser$parse$1) p34);
        com.yunke.rpa.model.db.LikeEntity v3_3 = ((com.yunke.rpa.business.interaction.msgparser.FacebookRPAMessageParser$parse$1) p34).label;
        if ((v3_3 & -2147483648) == 0) {
            v2_2 = new com.yunke.rpa.business.interaction.msgparser.FacebookRPAMessageParser$parse$1(this, p34);
        } else {
            ((com.yunke.rpa.business.interaction.msgparser.FacebookRPAMessageParser$parse$1) p34).label = (v3_3 - -2147483648);
        }
        com.yunke.rpa.model.db.LikeEntity v3_2;
        com.yunke.rpa.model.db.BarrageEntity v4_11;
        java.util.ArrayList v0_8;
        java.util.ArrayList v0_5;
        java.util.ArrayList v0_11;
        com.yunke.rpa.model.db.LikeEntity v1_1 = v2_2.result;
        com.yunke.rpa.model.db.LikeEntity v3_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.model.db.BarrageEntity v4_0 = v2_2.label;
        if (v4_0 == null) {
            int v6_11;
            com.yunke.rpa.data.d v5_5;
            String[] v10_14;
            kotlin.e.b(v1_1);
            com.yunke.rpa.model.db.LikeEntity v1_3 = new kotlin.jvm.internal.Ref$BooleanRef();
            com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.FacebookRPAMessageParser$parse$2(0));
            String[] v10_10 = kotlin.text.StringsKt__StringsKt.T0(0).toString();
            com.yunke.rpa.model.db.BarrageEntity v4_22 = timber.log.Timber.a;
            int v12_9 = v4_22.v("FacebookRPAMessageParser");
            int v13_5 = new StringBuilder();
            v13_5.append("received: ");
            v13_5.append(0);
            String v15_1 = new Object[0];
            v12_9.a(v13_5.toString(), v15_1);
            if (!kotlin.text.StringsKt__StringsKt.K(v10_10, ": ", 0, 2, 0)) {
                v6_11 = "FacebookRPAMessageParser";
                v5_5 = 0;
                if (!kotlin.text.StringsKt__StringsKt.K(v10_10, "：", 0, 2, 0)) {
                    v10_14 = kotlin.collections.n.e(v10_10);
                } else {
                    v10_14 = kotlin.text.StringsKt__StringsKt.z0(v10_10, new String[] {"："}), 0, 2, 2, 0);
                }
            } else {
                v6_11 = "FacebookRPAMessageParser";
                v5_5 = 0;
                v10_14 = kotlin.text.StringsKt__StringsKt.z0(v10_10, new String[] {": "}), 0, 2, 2, 0);
            }
            int v12_17;
            int v11_8 = new kotlin.jvm.internal.Ref$ObjectRef();
            String v15_0 = "";
            if (v10_14.size() <= 1) {
                v12_17 = "";
            } else {
                v12_17 = kotlin.text.StringsKt__StringsKt.T0(((String) v10_14.get(v5_5))).toString();
            }
            String[] v10_0;
            v11_8.element = v12_17;
            if (v10_14.size() <= 1) {
                v10_0 = v10_14.get(v5_5);
            } else {
                v10_0 = v10_14.get(1);
            }
            int v14_0;
            String[] v10_3 = kotlin.text.StringsKt__StringsKt.T0(((String) v10_0)).toString();
            int v12_2 = this.d(((String) v11_8.element));
            v11_8.element = v12_2.getFirst();
            if (((Number) v12_2.getSecond()).intValue() != 1) {
                v14_0 = v5_5;
            } else {
                v14_0 = 1;
            }
            v1_3.element = v14_0;
            if ((v14_0 != 0) || ((!kotlin.text.StringsKt__StringsKt.I(v10_3, "joined", 1)) && (!kotlin.text.StringsKt__StringsKt.I(0, "joined", 1)))) {
                if ((v1_3.element) || ((!kotlin.text.StringsKt__StringsKt.I(v10_3, "followed", 1)) && (!kotlin.text.StringsKt__StringsKt.I(0, "followed", 1)))) {
                    if ((v1_3.element) || ((!kotlin.text.StringsKt__StringsKt.I(v10_3, "liked", 1)) && (!kotlin.text.StringsKt__StringsKt.I(0, "liked", 1)))) {
                        if (!kotlin.text.StringsKt__StringsKt.I(0, "is watching", 1)) {
                            if ((((CharSequence) v11_8.element).length() != 0) || (v10_3.length() != 0)) {
                                com.yunke.rpa.model.db.BarrageEntity v4_1 = v4_22.v(v6_11);
                                int v6_0 = v11_8.element;
                                Object[] v7_9 = new StringBuilder();
                                v7_9.append("弹幕 昵称= ");
                                v7_9.append(v6_0);
                                v7_9.append(" 内容= ");
                                v7_9.append(v10_3);
                                Object[] v7_10 = new Object[v5_5];
                                v4_1.a(v7_9.toString(), v7_10);
                                com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.FacebookRPAMessageParser$parse$7(v11_8, v10_3));
                                int v6_4 = this.a;
                                com.yunke.rpa.model.db.BarrageEntity v4_4 = v11_8.element;
                                String v21_1 = ((String) v4_4);
                                com.yunke.rpa.model.db.BarrageEntity v4_5 = ((CharSequence) v4_4);
                                if (v4_5.length() == 0) {
                                    v4_5 = java.util.UUID.randomUUID().toString();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "toString(...)");
                                }
                                Object[] v23_0;
                                if (((CharSequence) v11_8.element).length() != 0) {
                                    v23_0 = v5_5;
                                } else {
                                    v23_0 = 1;
                                }
                                v4_11 = new com.yunke.rpa.model.db.BarrageEntity(0, v6_4, v21_1, ((String) v4_5), v23_0, v10_3, 0, 0, 0, d4.a.c(v1_3.element), 0, 1473, 0);
                                com.yunke.rpa.data.d v5_1 = this.b;
                                v2_2.L$0 = this;
                                v2_2.L$1 = v1_3;
                                v2_2.L$2 = v4_11;
                                v2_2.label = 4;
                                if (v5_1.d(v4_11, v2_2) != v3_1) {
                                    v3_2 = v1_3;
                                    if (!v3_2.element) {
                                        return kotlin.collections.o.o(new Object[] {v4_11}));
                                    } else {
                                        return v0_0.f;
                                    }
                                }
                            } else {
                                return this.f;
                            }
                        } else {
                            return this.f;
                        }
                    } else {
                        this.e = (this.e + 1);
                        com.yunke.rpa.model.db.LikeEntity v1_4 = kotlin.text.StringsKt__StringsKt.z0(0, new String[] {"liked"}), 1, 0, 4, 0);
                        if (!v1_4.isEmpty()) {
                            v15_0 = kotlin.text.StringsKt__StringsKt.T0(((String) v1_4.get(v5_5))).toString();
                        }
                        com.yunke.rpa.model.db.LikeEntity v1_8 = v4_22.v(v6_11);
                        int v6_6 = this.e;
                        com.yunke.rpa.model.db.BarrageEntity v4_14 = new StringBuilder();
                        v4_14.append(v15_0);
                        v4_14.append(" 点赞, 本场点赞= ");
                        v4_14.append(v6_6);
                        com.yunke.rpa.data.d v5_2 = new Object[v5_5];
                        v1_8.a(v4_14.toString(), v5_2);
                        com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.FacebookRPAMessageParser$parse$6(v15_0, this));
                        com.yunke.rpa.model.db.LikeEntity v1_11 = new com.yunke.rpa.model.db.LikeEntity(0, this.a, v15_0, 1, this.e, 0, 0, 97, 0);
                        java.util.ArrayList v0_3 = this.b;
                        v2_2.L$0 = v1_11;
                        v2_2.label = 3;
                        if (v0_3.g(v1_11, v2_2) != v3_1) {
                            v0_5 = v1_11;
                            return kotlin.collections.o.o(new Object[] {v0_5}));
                        }
                    }
                } else {
                    this.c = (this.c + 1);
                    com.yunke.rpa.model.db.LikeEntity v1_12 = kotlin.text.StringsKt__StringsKt.z0(0, new String[] {"followed"}), 1, 0, 4, 0);
                    if (!v1_12.isEmpty()) {
                        v15_0 = kotlin.text.StringsKt__StringsKt.T0(((String) v1_12.get(v5_5))).toString();
                    }
                    com.yunke.rpa.model.db.LikeEntity v1_16 = v4_22.v(v6_11);
                    String v8_3 = this.c;
                    com.yunke.rpa.model.db.BarrageEntity v4_21 = new StringBuilder();
                    v4_21.append(v15_0);
                    v4_21.append(" 关注了主播, 本场关注数= ");
                    v4_21.append(v8_3);
                    com.yunke.rpa.data.d v5_3 = new Object[v5_5];
                    v1_16.a(v4_21.toString(), v5_3);
                    com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.FacebookRPAMessageParser$parse$5(v15_0, this));
                    com.yunke.rpa.model.db.LikeEntity v1_19 = new com.yunke.rpa.model.db.FollowEntity(0, this.a, v15_0, this.c, 0, 0, 49, 0);
                    java.util.ArrayList v0_6 = this.b;
                    v2_2.L$0 = v1_19;
                    v2_2.label = 2;
                    if (v0_6.f(v1_19, v2_2) != v3_1) {
                        v0_8 = v1_19;
                        return kotlin.collections.o.o(new Object[] {v0_8}));
                    }
                }
            } else {
                this.d = (this.d + 1);
                com.yunke.rpa.model.db.LikeEntity v1_20 = kotlin.text.StringsKt__StringsKt.z0(0, new String[] {"joined"}), 1, 0, 4, 0);
                if (!v1_20.isEmpty()) {
                    v15_0 = kotlin.text.StringsKt__StringsKt.T0(((String) v1_20.get(v5_5))).toString();
                }
                com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.FacebookRPAMessageParser$parse$4(v15_0, this));
                com.yunke.rpa.model.db.LikeEntity v1_26 = v4_22.v(v6_11);
                com.yunke.rpa.model.db.BarrageEntity v4_26 = new StringBuilder();
                v4_26.append(v15_0);
                v4_26.append(" 进入了直播间");
                com.yunke.rpa.data.d v5_4 = new Object[v5_5];
                v1_26.a(v4_26.toString(), v5_4);
                com.yunke.rpa.model.db.LikeEntity v1_27 = new com.yunke.rpa.model.db.AudienceEntity(0, this.a, v15_0, this.d, 0, 0, 49, 0);
                java.util.ArrayList v0_9 = this.b;
                v2_2.L$0 = v1_27;
                v2_2.label = 1;
                if (v0_9.c(v1_27, v2_2) != v3_1) {
                    v0_11 = v1_27;
                    return kotlin.collections.o.o(new Object[] {v0_11}));
                }
            }
            return v3_1;
        } else {
            if (v4_0 == 1) {
                v0_11 = ((com.yunke.rpa.model.db.AudienceEntity) v2_2.L$0);
                kotlin.e.b(v1_1);
                return kotlin.collections.o.o(new Object[] {v0_11}));
            } else {
                if (v4_0 == 2) {
                    v0_8 = ((com.yunke.rpa.model.db.FollowEntity) v2_2.L$0);
                    kotlin.e.b(v1_1);
                    return kotlin.collections.o.o(new Object[] {v0_8}));
                } else {
                    if (v4_0 == 3) {
                        v0_5 = ((com.yunke.rpa.model.db.LikeEntity) v2_2.L$0);
                        kotlin.e.b(v1_1);
                        return kotlin.collections.o.o(new Object[] {v0_5}));
                    } else {
                        if (v4_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            java.util.ArrayList v0_24 = ((com.yunke.rpa.model.db.BarrageEntity) v2_2.L$2);
                            v3_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v2_2.L$1);
                            Object v2_4 = ((com.yunke.rpa.business.interaction.msgparser.d) v2_2.L$0);
                            kotlin.e.b(v1_1);
                            v4_11 = v0_24;
                            v0_0 = v2_4;
                        }
                    }
                }
            }
        }
    }

    public final kotlin.Pair d(String p5)
    {
        Integer v5_2 = kotlin.text.StringsKt__StringsKt.T0(p5).toString();
        String v1 = "";
        if (this.g == null) {
            Integer v0_0;
            Integer v0_8 = com.yunke.rpa.business.interaction.msgparser.d.a();
            if (v0_8 == null) {
                v0_0 = "";
            } else {
                v0_0 = v0_8.getName();
                if (v0_0 == null) {
                }
            }
            this.g = v0_0;
        }
        boolean v4_1 = this.g;
        if (v4_1) {
            v1 = v4_1;
        }
        boolean v4_3 = timber.log.Timber.a.v("FacebookRPAMessageParser");
        Integer v0_3 = new StringBuilder();
        v0_3.append("trimmedSender:");
        v0_3.append(v5_2);
        v0_3.append(", userName:");
        v0_3.append(v1);
        int v3_0 = new Object[0];
        v4_3.a(v0_3.toString(), v3_0);
        if (((!kotlin.jvm.internal.Intrinsics.areEqual(v5_2, v1)) || (v5_2.length() <= 0)) && ((v1.length() <= 0) || ((v5_2.length() < (v1.length() + 1)) || (!kotlin.text.t.t(v5_2, v1, 0, 2, 0))))) {
            boolean v4_10 = new kotlin.Pair;
            v4_10(v5_2, Integer.valueOf(0));
            return v4_10;
        } else {
            boolean v4_11 = new kotlin.Pair;
            v4_11(v1, Integer.valueOf(1));
            return v4_11;
        }
    }
}
