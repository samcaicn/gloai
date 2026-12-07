package com.yunke.rpa.business.interaction.msgparser;
public final class g extends com.yunke.rpa.business.interaction.msgparser.a {
    public long c;
    public long d;
    public long e;
    public final java.util.ArrayList f;
    public final java.util.List g;
    public String h;

    public g(long p2, com.yunke.rpa.data.d p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "livingDataRepository");
        super(p2, p4);
        super.f = new java.util.ArrayList();
        super.g = kotlin.collections.o.o(new String[] {"like"}));
        return;
    }

    public static com.yunke.api.live.model.LiveLoginInfo a()
    {
        com.yunke.api.live.model.LiveLoginInfo v0_7 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
        com.yunke.base.utils.JsonUtils v1_4 = com.yunke.api.live.model.LivePlatform.SHOPEE.getValue();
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

    public final Object b(String p32, kotlin.coroutines.c p33)
    {
        java.util.List v3_1;
        String v0_0 = this;
        if (!(p33 instanceof com.yunke.rpa.business.interaction.msgparser.LazadaRPAMessageParser$parse$1)) {
            v3_1 = new com.yunke.rpa.business.interaction.msgparser.LazadaRPAMessageParser$parse$1(this, p33);
        } else {
            v3_1 = ((com.yunke.rpa.business.interaction.msgparser.LazadaRPAMessageParser$parse$1) p33);
            Object v4_2 = ((com.yunke.rpa.business.interaction.msgparser.LazadaRPAMessageParser$parse$1) p33).label;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.msgparser.LazadaRPAMessageParser$parse$1) p33).label = (v4_2 - -2147483648);
            }
        }
        String v14_16;
        String v0_7;
        String v0_22;
        java.util.List v3_3;
        String v0_10;
        String v1_28;
        String v0_3;
        String v2_1 = v3_1.result;
        Object v4_1 = kotlin.coroutines.intrinsics.a.e();
        long v5_7 = v3_1.label;
        if (v5_7 == 0) {
            kotlin.e.b(v2_1);
            String v2_11 = new kotlin.jvm.internal.Ref$BooleanRef();
            com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.LazadaRPAMessageParser$parse$2(p32));
            String v12_2 = kotlin.text.StringsKt__StringsKt.U0(kotlin.text.StringsKt__StringsKt.V0(p32).toString()).toString();
            if (kotlin.text.t.D(v12_2, "Host", 1)) {
                v2_11.element = 1;
            }
            String v1_49;
            String v12_3;
            long v5_23 = timber.log.Timber.a;
            kotlin.jvm.internal.Ref$ObjectRef v13_1 = new StringBuilder();
            v13_1.append("received: ");
            v13_1.append(p32);
            kotlin.jvm.internal.Ref$ObjectRef v13_2 = new Object[0];
            v5_23.a(v13_1.toString(), v13_2);
            if (kotlin.text.StringsKt__StringsKt.K(v12_2, ": ", 0, 2, 0)) {
                v1_49 = 0;
                v12_3 = kotlin.text.StringsKt__StringsKt.z0(v12_2, new String[] {": "}), 0, 0, 6, 0);
            } else {
                v12_3 = kotlin.collections.n.e(v12_2);
                v1_49 = 0;
            }
            String v14_21;
            kotlin.jvm.internal.Ref$ObjectRef v13_6 = new kotlin.jvm.internal.Ref$ObjectRef();
            if (v12_3.size() <= 1) {
                v14_21 = "";
            } else {
                v14_21 = kotlin.text.StringsKt__StringsKt.V0(((String) v12_3.get(0))).toString();
            }
            String v14_0;
            v13_6.element = v14_21;
            String v14_25 = this.c(v14_21);
            v13_6.element = v14_25.getFirst();
            if (((Number) v14_25.getSecond()).intValue() != 1) {
                v14_0 = 0;
            } else {
                v14_0 = 1;
            }
            String v12_0;
            v2_11.element = v14_0;
            if (v12_3.size() <= 1) {
                v12_0 = v12_3.get(0);
            } else {
                v12_0 = v12_3.get(1);
            }
            String v12_1 = ((String) v12_0);
            if ((v2_11.element) || (!kotlin.text.StringsKt__StringsKt.K(v12_1, " followed the host!", 0, 2, v1_49))) {
                if ((v2_11.element) || (!kotlin.text.t.t(v12_1, " joined the Live", 0, 2, v1_49))) {
                    if (!v2_11.element) {
                        long v5_1 = this.g;
                        if ((v5_1 == 0) || (!v5_1.isEmpty())) {
                            long v5_2 = v5_1.iterator();
                            while (v5_2.hasNext()) {
                                if (kotlin.text.StringsKt__StringsKt.K(v12_1, ((String) v5_2.next()), 0, 2, v1_49)) {
                                    this.e = (this.e + 1);
                                    String v1_4 = this.g.iterator();
                                    while (v1_4.hasNext()) {
                                        String v2_7 = ((CharSequence) v13_6.element);
                                        if (v2_7.length() == 0) {
                                            v2_7 = v12_1;
                                        }
                                        v13_6.element = kotlin.text.t.B(((String) v2_7), ((String) v1_4.next()), "", 0, 4, 0);
                                    }
                                    String v2_2 = v13_6.element;
                                    long v5_3 = this.e;
                                    StringBuilder v7_1 = new StringBuilder();
                                    v7_1.append(" 点赞 昵称= ");
                                    v7_1.append(v2_2);
                                    v7_1.append("  本场点赞= ");
                                    v7_1.append(v5_3);
                                    long v5_4 = new Object[0];
                                    timber.log.Timber.a.a(v7_1.toString(), v5_4);
                                    com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.LazadaRPAMessageParser$parse$8(v13_6, this));
                                    String v14_12 = new com.yunke.rpa.model.db.LikeEntity(0, this.a, ((String) v13_6.element), 1, this.e, 0, 0, 97, 0);
                                    String v0_1 = this.b;
                                    v3_1.L$0 = v14_12;
                                    v3_1.label = 3;
                                    if (v0_1.g(v14_12, v3_1) != v4_1) {
                                        v0_3 = v14_12;
                                        return kotlin.collections.o.o(new Object[] {v0_3}));
                                    } else {
                                        return v4_1;
                                    }
                                }
                            }
                        }
                    }
                    if (((CharSequence) v13_6.element).length() != 0) {
                        String v20_0;
                        String v1_14 = kotlin.text.StringsKt__StringsKt.m0(((String) v13_6.element), "‎* ");
                        v13_6.element = v1_14;
                        long v8_2 = new StringBuilder();
                        v8_2.append("弹幕 昵称= ");
                        v8_2.append(v1_14);
                        v8_2.append(" 内容= ");
                        v8_2.append(v12_1);
                        long v8_3 = new Object[0];
                        timber.log.Timber.a.a(v8_2.toString(), v8_3);
                        com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.LazadaRPAMessageParser$parse$9(v13_6, v12_1));
                        int v19_3 = ((String) v13_6.element);
                        long v8_4 = this.a;
                        if (v19_3.length() != 0) {
                            v20_0 = v19_3;
                        } else {
                            String v1_22 = java.util.UUID.randomUUID().toString();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_22, "toString(...)");
                            v20_0 = v1_22;
                        }
                        long v21_1;
                        if (((CharSequence) v13_6.element).length() != 0) {
                            v21_1 = 0;
                        } else {
                            v21_1 = 1;
                        }
                        v14_16 = new com.yunke.rpa.model.db.BarrageEntity(0, v8_4, v19_3, v20_0, v21_1, v12_1, 0, 0, 0, d4.a.c(v2_11.element), 0, 1473, 0);
                        if (!v2_11.element) {
                            v1_28 = v2_11;
                            String v2_22 = v0_0.b;
                            v3_1.L$0 = v0_0;
                            v3_1.L$1 = v1_28;
                            v3_1.L$2 = v14_16;
                            v3_1.label = 5;
                            if (v2_22.d(v14_16, v3_1) != v4_1) {
                                v3_3 = v0_0;
                                v0_22 = v14_16;
                            }
                        } else {
                            String v1_29 = this.b;
                            long v8_5 = this.a;
                            v3_1.L$0 = this;
                            v3_1.L$1 = v2_11;
                            v3_1.L$2 = v14_16;
                            v3_1.label = 4;
                            v1_29.getClass();
                            String v1_30 = com.yunke.rpa.data.d.a(v8_5, v12_1, v3_1);
                            if (v1_30 != v4_1) {
                                v2_1 = v1_30;
                                v1_28 = v2_11;
                                if (v2_1 == null) {
                                } else {
                                    String v2_24 = new Object[0];
                                    timber.log.Timber.a.k("当前消息重复,不去存储", v2_24);
                                    return v0_0.f;
                                }
                            }
                        }
                    } else {
                        return this.f;
                    }
                } else {
                    this.d = (this.d + 1);
                    String v1_35 = kotlin.text.StringsKt__StringsKt.o0(((String) v13_6.element), " joined the Live");
                    com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.LazadaRPAMessageParser$parse$5(v1_35, this));
                    String v2_15 = new StringBuilder();
                    v2_15.append(" ");
                    v2_15.append(v1_35);
                    v2_15.append(" 进入了直播间");
                    Object[] v6_3 = new Object[0];
                    v5_23.a(v2_15.toString(), v6_3);
                    int v15_6 = new com.yunke.rpa.model.db.AudienceEntity(0, this.a, v1_35, this.d, 0, 0, 49, 0);
                    String v0_5 = this.b;
                    v3_1.L$0 = v15_6;
                    v3_1.label = 2;
                    if (v0_5.c(v15_6, v3_1) != v4_1) {
                        v0_7 = v15_6;
                        return kotlin.collections.o.o(new Object[] {v0_7}));
                    }
                }
            } else {
                this.c = (this.c + 1);
                String v1_40 = kotlin.text.StringsKt__StringsKt.o0(((String) v13_6.element), " followed the host!");
                Object[] v6_4 = this.c;
                String v2_18 = new StringBuilder();
                v2_18.append(" 关注 昵称= ");
                v2_18.append(v1_40);
                v2_18.append(" 关注了主播 , 本场关注数= ");
                v2_18.append(v6_4);
                Object[] v6_5 = new Object[0];
                v5_23.a(v2_18.toString(), v6_5);
                com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.LazadaRPAMessageParser$parse$4(v1_40, this));
                int v15_8 = new com.yunke.rpa.model.db.FollowEntity(0, this.a, v1_40, this.c, 0, 0, 49, 0);
                String v0_8 = this.b;
                v3_1.L$0 = v15_8;
                v3_1.label = 1;
                if (v0_8.f(v15_8, v3_1) != v4_1) {
                    v0_10 = v15_8;
                    return kotlin.collections.o.o(new Object[] {v0_10}));
                }
            }
        } else {
            if (v5_7 == 1) {
                v0_10 = ((com.yunke.rpa.model.db.FollowEntity) v3_1.L$0);
                kotlin.e.b(v2_1);
                return kotlin.collections.o.o(new Object[] {v0_10}));
            } else {
                if (v5_7 == 2) {
                    v0_7 = ((com.yunke.rpa.model.db.AudienceEntity) v3_1.L$0);
                    kotlin.e.b(v2_1);
                    return kotlin.collections.o.o(new Object[] {v0_7}));
                } else {
                    if (v5_7 == 3) {
                        v0_3 = ((com.yunke.rpa.model.db.LikeEntity) v3_1.L$0);
                        kotlin.e.b(v2_1);
                        return kotlin.collections.o.o(new Object[] {v0_3}));
                    } else {
                        if (v5_7 == 4) {
                            String v0_21 = ((com.yunke.rpa.model.db.BarrageEntity) v3_1.L$2);
                            v1_28 = ((kotlin.jvm.internal.Ref$BooleanRef) v3_1.L$1);
                            long v5_21 = ((com.yunke.rpa.business.interaction.msgparser.g) v3_1.L$0);
                            kotlin.e.b(v2_1);
                            v14_16 = v0_21;
                            v0_0 = v5_21;
                        } else {
                            if (v5_7 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v0_22 = ((com.yunke.rpa.model.db.BarrageEntity) v3_1.L$2);
                                v1_28 = ((kotlin.jvm.internal.Ref$BooleanRef) v3_1.L$1);
                                v3_3 = ((com.yunke.rpa.business.interaction.msgparser.g) v3_1.L$0);
                                kotlin.e.b(v2_1);
                            }
                        }
                    }
                }
            }
        }
        if (!v1_28.element) {
            return kotlin.collections.o.o(new Object[] {v0_22}));
        } else {
            return v3_3.f;
        }
    }

    public final kotlin.Pair c(String p5)
    {
        Integer v5_2 = kotlin.text.StringsKt__StringsKt.V0(p5).toString();
        String v1 = "";
        if (this.h == null) {
            Integer v0_0;
            Integer v0_7 = com.yunke.rpa.business.interaction.msgparser.g.a();
            if (v0_7 == null) {
                v0_0 = "";
            } else {
                v0_0 = v0_7.getName();
                if (v0_0 == null) {
                }
            }
            this.h = v0_0;
        }
        boolean v4_1 = this.h;
        if (v4_1) {
            v1 = v4_1;
        }
        Integer v0_2 = new StringBuilder();
        v0_2.append("trimmedSender:");
        v0_2.append(v5_2);
        v0_2.append(", userName:");
        v0_2.append(v1);
        int v3_0 = new Object[0];
        timber.log.Timber.a.a(v0_2.toString(), v3_0);
        if (((!kotlin.jvm.internal.Intrinsics.areEqual(v5_2, v1)) || (v5_2.length() <= 0)) && ((v1.length() <= 0) || ((v5_2.length() < (v1.length() + 1)) || (!kotlin.text.t.t(v5_2, v1, 0, 2, 0))))) {
            boolean v4_9 = new kotlin.Pair;
            v4_9(v5_2, Integer.valueOf(0));
            return v4_9;
        } else {
            boolean v4_10 = new kotlin.Pair;
            v4_10(v1, Integer.valueOf(1));
            return v4_10;
        }
    }
}
