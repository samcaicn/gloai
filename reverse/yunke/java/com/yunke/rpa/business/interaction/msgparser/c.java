package com.yunke.rpa.business.interaction.msgparser;
public final class c extends com.yunke.rpa.business.interaction.msgparser.a {
    public long c;
    public long d;
    public long e;
    public final java.util.ArrayList f;
    public final java.util.List g;
    public final java.util.List h;
    public String i;

    public c(long p7, com.yunke.rpa.data.d p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "livingDataRepository");
        super(p7, p9);
        super.f = new java.util.ArrayList();
        String v2 = "* * ";
        super.g = kotlin.collections.o.o(new String[] {"‎* * ", "‎*"}));
        super.h = kotlin.collections.o.o(new String[] {"为你点赞了", "为主播点赞了"}));
        return;
    }

    public static com.yunke.api.live.model.LiveLoginInfo a()
    {
        com.yunke.api.live.model.LiveLoginInfo v0_7 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
        com.yunke.base.utils.JsonUtils v1_4 = com.yunke.api.live.model.LivePlatform.DY.getValue();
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

    public final Object b(String p34, kotlin.coroutines.c p35)
    {
        com.yunke.rpa.data.d v3_3;
        long v0_0 = this;
        if (!(p35 instanceof com.yunke.rpa.business.interaction.msgparser.DyRPAMessageParser$parse$1)) {
            v3_3 = new com.yunke.rpa.business.interaction.msgparser.DyRPAMessageParser$parse$1(this, p35);
        } else {
            v3_3 = ((com.yunke.rpa.business.interaction.msgparser.DyRPAMessageParser$parse$1) p35);
            CharSequence v4_56 = ((com.yunke.rpa.business.interaction.msgparser.DyRPAMessageParser$parse$1) p35).label;
            if ((v4_56 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.msgparser.DyRPAMessageParser$parse$1) p35).label = (v4_56 - -2147483648);
            }
        }
        long v0_8;
        long v0_3;
        long v0_11;
        com.yunke.rpa.model.db.BarrageEntity v1_16;
        com.yunke.rpa.model.db.BarrageEntity v1_27;
        com.yunke.rpa.data.d v3_52;
        String v15_3;
        long v0_23;
        com.yunke.rpa.business.interaction.msgparser.DyRPAMessageParser$parse$1 v7 = v3_3;
        Object v2_3 = v7.result;
        Object v8 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.data.d v3_4 = v7.label;
        if (v3_4 == null) {
            Object v2_35;
            kotlin.e.b(v2_3);
            v15_3 = new kotlin.jvm.internal.Ref$BooleanRef();
            com.yunke.rpa.data.d v3_26 = new StringBuilder();
            v3_26.append("received: ");
            v3_26.append(p34);
            CharSequence v4_40 = new Object[0];
            timber.log.Timber.a.a(v3_26.toString(), v4_40);
            com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.DyRPAMessageParser$parse$2(p34));
            Object v2_21 = this.g;
            if ((v2_21 == null) || (!v2_21.isEmpty())) {
                Object v2_30 = v2_21.iterator();
                while (v2_30.hasNext()) {
                    if (kotlin.text.t.F(p34, ((String) v2_30.next()), 0, 2, 0)) {
                        v2_35 = 1;
                    }
                }
                v2_35 = 0;
            }
            CharSequence v4_55 = new kotlin.jvm.internal.Ref$ObjectRef();
            v4_55.element = p34;
            if (v2_35 == 1) {
                Object v2_37 = this.g.iterator();
                while (v2_37.hasNext()) {
                    String v5_9 = v2_37.next();
                    if (kotlin.text.t.F(((String) v4_55.element), ((String) v5_9), 0, 2, 0)) {
                    }
                    String v17_11 = ((String) v5_9);
                    if (v17_11 != null) {
                        v4_55.element = kotlin.text.t.B(((String) v4_55.element), v17_11, "", 0, 4, 0);
                    }
                }
                v5_9 = 0;
            }
            com.yunke.rpa.model.db.BarrageEntity v1_7;
            String v9_1 = v4_55;
            com.yunke.rpa.model.db.BarrageEntity v1_1 = kotlin.text.t.B(p34, "* *", "", 0, 4, 0);
            v9_1.element = v1_1;
            if ((!kotlin.text.StringsKt__StringsKt.K(v1_1, "：", 0, 2, 0)) || (!kotlin.text.StringsKt__StringsKt.K(((CharSequence) v9_1.element), "来了·", 0, 2, 0))) {
                v1_7 = kotlin.text.StringsKt__StringsKt.z0(((CharSequence) v9_1.element), new String[] {"："}), 0, 0, 6, 0);
            } else {
                v1_7 = kotlin.collections.n.e(v9_1.element);
            }
            CharSequence v4_3;
            Object v2_2 = new kotlin.jvm.internal.Ref$ObjectRef();
            String v5_0 = "";
            if (v1_7.size() <= 1) {
                v4_3 = "";
            } else {
                v4_3 = kotlin.text.StringsKt__StringsKt.V0(((String) v1_7.get(0))).toString();
            }
            CharSequence v4_11;
            v2_2.element = v4_3;
            CharSequence v4_7 = this.c(v4_3);
            v2_2.element = v4_7.getFirst();
            if (((Number) v4_7.getSecond()).intValue() != 1) {
                v4_11 = 0;
            } else {
                v4_11 = 1;
            }
            com.yunke.rpa.model.db.BarrageEntity v1_9;
            v15_3.element = v4_11;
            if (v1_7.size() <= 1) {
                v1_9 = v1_7.get(0);
            } else {
                v1_9 = v1_7.get(1);
            }
            com.yunke.rpa.model.db.BarrageEntity v1_10 = ((String) v1_9);
            if ((v15_3.element) || (!kotlin.text.StringsKt__StringsKt.K(v1_10, "关注了主播", 0, 2, 0))) {
                if ((v15_3.element) || ((!kotlin.text.t.t(v1_10, " 来了", 0, 2, 0)) && ((!kotlin.text.t.t(v1_10, " 来了·你的粉丝", 0, 2, 0)) && ((!kotlin.text.t.t(v1_10, " 通过 关注 来了", 0, 2, 0)) && (!kotlin.text.StringsKt__StringsKt.K(v1_10, "来了·", 0, 2, 0)))))) {
                    if (!v15_3.element) {
                        com.yunke.rpa.data.d v3_7 = this.h;
                        if ((v3_7 == null) || (!v3_7.isEmpty())) {
                            com.yunke.rpa.data.d v3_8 = v3_7.iterator();
                            while (v3_8.hasNext()) {
                                if (kotlin.text.StringsKt__StringsKt.K(v1_10, ((String) v3_8.next()), 0, 2, 0)) {
                                    this.e = (this.e + 1);
                                    com.yunke.rpa.data.d v3_12 = this.h.iterator();
                                    while (v3_12.hasNext()) {
                                        CharSequence v4_32 = ((CharSequence) v2_2.element);
                                        if (v4_32.length() == 0) {
                                            v4_32 = v1_10;
                                        }
                                        CharSequence v4_33 = kotlin.text.t.B(((String) v4_32), ((String) v3_12.next()), "", 0, 4, 0);
                                        int v10_3 = v4_33.length();
                                        int v12_3 = 0;
                                        while (v12_3 < v10_3) {
                                            char v13_2 = v4_33.charAt(v12_3);
                                            if ((v13_2 != 42) && (v13_2 != 32)) {
                                                CharSequence v4_34 = v4_33.subSequence(v12_3, v4_33.length());
                                            } else {
                                                v12_3++;
                                            }
                                            v2_2.element = v4_34.toString();
                                        }
                                        v4_34 = "";
                                    }
                                    com.yunke.rpa.data.d v3_13 = v2_2.element;
                                    CharSequence v4_28 = this.e;
                                    int v6_3 = new StringBuilder();
                                    v6_3.append(" 点赞 昵称= ");
                                    v6_3.append(v3_13);
                                    v6_3.append("  本场点赞= ");
                                    v6_3.append(v4_28);
                                    CharSequence v4_29 = new Object[0];
                                    timber.log.Timber.a.a(v6_3.toString(), v4_29);
                                    com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.DyRPAMessageParser$parse$10(v2_2, this));
                                    int v12_2 = new com.yunke.rpa.model.db.LikeEntity(0, this.a, ((String) v2_2.element), 1, this.e, 0, 0, 97, 0);
                                    long v0_1 = this.b;
                                    v7.L$0 = v12_2;
                                    v7.label = 3;
                                    if (v0_1.g(v12_2, v7) != v8) {
                                        v0_3 = v12_2;
                                        return kotlin.collections.o.o(new Object[] {v0_3}));
                                    } else {
                                        return v8;
                                    }
                                }
                            }
                        }
                    }
                    if (((CharSequence) v2_2.element).length() != 0) {
                        com.yunke.rpa.data.d v3_22 = kotlin.text.StringsKt__StringsKt.m0(((String) v2_2.element), "‎* ");
                        v2_2.element = v3_22;
                        CharSequence v4_37 = timber.log.Timber.a;
                        String v5_2 = new StringBuilder();
                        v5_2.append("弹幕 昵称= ");
                        v5_2.append(v3_22);
                        v5_2.append(" 内容= ");
                        v5_2.append(v1_10);
                        String v5_3 = new Object[0];
                        v4_37.a(v5_2.toString(), v5_3);
                        com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.DyRPAMessageParser$parse$11(v2_2, v1_10));
                        if ((v15_3.element) || (!kotlin.text.t.F(v1_10, "@", 0, 2, 0))) {
                            int v23_1;
                            int v22_3 = ((String) v2_2.element);
                            String v5_4 = this.a;
                            if (v22_3.length() != 0) {
                                v23_1 = v22_3;
                            } else {
                                com.yunke.rpa.data.d v3_35 = java.util.UUID.randomUUID().toString();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_35, "toString(...)");
                                v23_1 = v3_35;
                            }
                            int v24_1;
                            if (((CharSequence) v2_2.element).length() != 0) {
                                v24_1 = 0;
                            } else {
                                v24_1 = 1;
                            }
                            long v25_0 = v1_10;
                            v1_16 = new com.yunke.rpa.model.db.BarrageEntity(0, v5_4, v22_3, v23_1, v24_1, v25_0, 0, 0, 0, d4.a.c(v15_3.element), 0, 1473, 0);
                            Object v2_10 = v25_0;
                            if (!v15_3.element) {
                                Object v2_32 = v0_0.b;
                                v7.L$0 = v0_0;
                                v7.L$1 = v15_3;
                                v7.L$2 = v1_16;
                                v7.label = 5;
                                if (v2_32.d(v1_16, v7) != v8) {
                                    v3_52 = v0_0;
                                    v0_23 = v1_16;
                                    v1_27 = v15_3;
                                }
                            } else {
                                com.yunke.rpa.data.d v3_38 = new Object[0];
                                v4_37.p("当前是自己发的，查看是否重复", v3_38);
                                com.yunke.rpa.data.d v3_39 = this.b;
                                CharSequence v4_39 = this.a;
                                v7.L$0 = this;
                                v7.L$1 = v15_3;
                                v7.L$2 = v1_16;
                                v7.label = 4;
                                v3_39.getClass();
                                v2_3 = com.yunke.rpa.data.d.a(v4_39, v2_10, v7);
                                if (v2_3 != v8) {
                                    if (v2_3 == null) {
                                    } else {
                                        Object v2_34 = new Object[0];
                                        timber.log.Timber.a.k("当前消息重复,不去存储", v2_34);
                                        return v0_0.f;
                                    }
                                }
                            }
                        } else {
                            com.yunke.rpa.model.db.BarrageEntity v1_17 = new Object[0];
                            v4_37.a("@开头的，可能是自己发的，或其他人at的，忽略", v1_17);
                            com.yunke.base.utils.g.b(com.yunke.rpa.business.interaction.msgparser.DyRPAMessageParser$parse$12.INSTANCE);
                            return this.f;
                        }
                    } else {
                        return this.f;
                    }
                } else {
                    this.d = (this.d + 1);
                    com.yunke.rpa.model.db.BarrageEntity v1_19 = kotlin.text.t.B(kotlin.text.StringsKt__StringsKt.s0(v1_10, " 来了", "", 0, 4, 0), " 来了", "", 0, 4, 0);
                    Object v2_16 = v1_19.length();
                    com.yunke.rpa.data.d v3_40 = 0;
                    while (v3_40 < v2_16) {
                        CharSequence v4_41 = v1_19.charAt(v3_40);
                        if ((v4_41 != 42) && (v4_41 != 32)) {
                            v5_0 = v1_19.subSequence(v3_40, v1_19.length());
                            break;
                        } else {
                            v3_40++;
                        }
                    }
                    com.yunke.rpa.model.db.BarrageEntity v1_20 = v5_0.toString();
                    com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.DyRPAMessageParser$parse$7(v1_20, this));
                    com.yunke.rpa.data.d v3_42 = new StringBuilder();
                    v3_42.append(" ");
                    v3_42.append(v1_20);
                    v3_42.append(" 进入了直播间");
                    CharSequence v4_44 = new Object[0];
                    timber.log.Timber.a.a(v3_42.toString(), v4_44);
                    String v15_5 = new com.yunke.rpa.model.db.AudienceEntity(0, this.a, v1_20, this.d, 0, 0, 49, 0);
                    long v0_6 = this.b;
                    v7.L$0 = v15_5;
                    v7.label = 2;
                    if (v0_6.c(v15_5, v7) != v8) {
                        v0_8 = v15_5;
                        return kotlin.collections.o.o(new Object[] {v0_8}));
                    }
                }
            } else {
                this.c = (this.c + 1);
                com.yunke.rpa.model.db.BarrageEntity v1_23 = kotlin.text.StringsKt__StringsKt.U0(kotlin.text.StringsKt__StringsKt.o0(v1_10, "关注了主播")).toString();
                Object v2_25 = v1_23.length();
                com.yunke.rpa.data.d v3_45 = 0;
                while (v3_45 < v2_25) {
                    CharSequence v4_47 = v1_23.charAt(v3_45);
                    if ((v4_47 != 42) && (v4_47 != 32)) {
                        v5_0 = v1_23.subSequence(v3_45, v1_23.length());
                        break;
                    } else {
                        v3_45++;
                    }
                }
                com.yunke.rpa.model.db.BarrageEntity v1_24 = v5_0.toString();
                com.yunke.rpa.data.d v3_46 = this.c;
                String v5_7 = new StringBuilder();
                v5_7.append(" 关注 昵称= ");
                v5_7.append(v1_24);
                v5_7.append(" 关注了主播 , 本场关注数= ");
                v5_7.append(v3_46);
                CharSequence v4_48 = new Object[0];
                timber.log.Timber.a.a(v5_7.toString(), v4_48);
                com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.DyRPAMessageParser$parse$6(v1_24, this));
                String v15_7 = new com.yunke.rpa.model.db.FollowEntity(0, this.a, v1_24, this.c, 0, 0, 49, 0);
                long v0_9 = this.b;
                v7.L$0 = v15_7;
                v7.label = 1;
                if (v0_9.f(v15_7, v7) != v8) {
                    v0_11 = v15_7;
                    return kotlin.collections.o.o(new Object[] {v0_11}));
                }
            }
        } else {
            if (v3_4 == 1) {
                v0_11 = ((com.yunke.rpa.model.db.FollowEntity) v7.L$0);
                kotlin.e.b(v2_3);
                return kotlin.collections.o.o(new Object[] {v0_11}));
            } else {
                if (v3_4 == 2) {
                    v0_8 = ((com.yunke.rpa.model.db.AudienceEntity) v7.L$0);
                    kotlin.e.b(v2_3);
                    return kotlin.collections.o.o(new Object[] {v0_8}));
                } else {
                    if (v3_4 == 3) {
                        v0_3 = ((com.yunke.rpa.model.db.LikeEntity) v7.L$0);
                        kotlin.e.b(v2_3);
                        return kotlin.collections.o.o(new Object[] {v0_3}));
                    } else {
                        if (v3_4 == 4) {
                            long v0_22 = ((com.yunke.rpa.model.db.BarrageEntity) v7.L$2);
                            com.yunke.rpa.model.db.BarrageEntity v1_26 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.L$1);
                            com.yunke.rpa.data.d v3_50 = ((com.yunke.rpa.business.interaction.msgparser.c) v7.L$0);
                            kotlin.e.b(v2_3);
                            v15_3 = v1_26;
                            v1_16 = v0_22;
                            v0_0 = v3_50;
                        } else {
                            if (v3_4 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v0_23 = ((com.yunke.rpa.model.db.BarrageEntity) v7.L$2);
                                v1_27 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.L$1);
                                v3_52 = ((com.yunke.rpa.business.interaction.msgparser.c) v7.L$0);
                                kotlin.e.b(v2_3);
                            }
                        }
                    }
                }
            }
        }
        if (!v1_27.element) {
            return kotlin.collections.o.o(new Object[] {v0_23}));
        } else {
            return v3_52.f;
        }
    }

    public final kotlin.Pair c(String p7)
    {
        Integer v7_2 = kotlin.text.StringsKt__StringsKt.V0(p7).toString();
        String v1 = "";
        if (this.i == null) {
            Integer v0_0;
            Integer v0_7 = com.yunke.rpa.business.interaction.msgparser.c.a();
            if (v0_7 == null) {
                v0_0 = "";
            } else {
                v0_0 = v0_7.getName();
                if (v0_0 == null) {
                }
            }
            this.i = v0_0;
        }
        boolean v6_1 = this.i;
        if (v6_1) {
            v1 = v6_1;
        }
        Integer v0_2 = new StringBuilder();
        v0_2.append("trimmedSender:");
        v0_2.append(v7_2);
        v0_2.append(", userName:");
        v0_2.append(v1);
        int v3_0 = new Object[0];
        timber.log.Timber.a.a(v0_2.toString(), v3_0);
        if (((!kotlin.jvm.internal.Intrinsics.areEqual(v7_2, v1)) || (v7_2.length() <= 0)) && ((!kotlin.text.t.t(v7_2, "我的", 0, 2, 0)) && ((v1.length() <= 0) || ((v7_2.length() < (v1.length() + 1)) || (!kotlin.text.t.t(v7_2, v1, 0, 2, 0)))))) {
            boolean v6_10 = new kotlin.Pair;
            v6_10(v7_2, Integer.valueOf(0));
            return v6_10;
        } else {
            boolean v6_11 = new kotlin.Pair;
            v6_11(v1, Integer.valueOf(1));
            return v6_11;
        }
    }
}
