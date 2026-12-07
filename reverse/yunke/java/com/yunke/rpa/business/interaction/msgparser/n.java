package com.yunke.rpa.business.interaction.msgparser;
public final class n extends com.yunke.rpa.business.interaction.msgparser.a {
    public long c;
    public long d;
    public long e;
    public String f;

    public n(long p2, com.yunke.rpa.data.d p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "livingDataRepository");
        super(p2, p4);
        super.f = "";
        return;
    }

    public final Object a(String p31, kotlin.coroutines.c p32)
    {
        int v3_3;
        if (!(p32 instanceof com.yunke.rpa.business.interaction.msgparser.WechatMessageParser$parse$1)) {
            v3_3 = new com.yunke.rpa.business.interaction.msgparser.WechatMessageParser$parse$1(this, p32);
        } else {
            v3_3 = ((com.yunke.rpa.business.interaction.msgparser.WechatMessageParser$parse$1) p32);
            int v4_11 = ((com.yunke.rpa.business.interaction.msgparser.WechatMessageParser$parse$1) p32).label;
            if ((v4_11 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.msgparser.WechatMessageParser$parse$1) p32).label = (v4_11 - -2147483648);
            }
        }
        com.yunke.rpa.model.db.BarrageEntity v0_3;
        com.yunke.rpa.model.db.BarrageEntity v0_14;
        com.yunke.rpa.model.db.BarrageEntity v0_8;
        com.yunke.rpa.model.db.BarrageEntity v0_19;
        com.yunke.rpa.model.db.BarrageEntity v0_11;
        com.yunke.rpa.business.interaction.msgparser.WechatMessageParser$parse$1 v7 = v3_3;
        String v2_0 = v7.result;
        Object v8 = kotlin.coroutines.intrinsics.a.e();
        int v3_12 = v7.label;
        if (v3_12 == 0) {
            kotlin.e.b(v2_0);
            if ((!kotlin.text.t.F(p31, "美化设置", 0, 2, 0)) && (!android.text.TextUtils.isEmpty(p31))) {
                if (!kotlin.text.t.F(p31, "通知", 0, 2, 0)) {
                    if (!kotlin.text.t.F(p31, "主题", 0, 2, 0)) {
                        if (!kotlin.text.t.t(p31, " 关注了主播", 0, 2, 0)) {
                            if ((!kotlin.text.StringsKt__StringsKt.K(p31, "通过", 0, 2, 0)) || (!kotlin.text.StringsKt__StringsKt.K(p31, "进入", 0, 2, 0))) {
                                if (!kotlin.text.t.t(p31, "来了", 0, 2, 0)) {
                                    if (!kotlin.text.t.t(p31, "赞了直播", 0, 2, 0)) {
                                        String v1_17 = kotlin.text.StringsKt__StringsKt.z0(p31, new String[] {"："}), 0, 0, 6, 0);
                                        if (v1_17.size() == 2) {
                                            int v4_16;
                                            String v2_37 = ((String) v1_17.get(1));
                                            String v1_19 = ((String) v1_17.get(0));
                                            if ((!kotlin.text.t.F(v1_19, "主播", 0, 2, 0)) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_19, this.b()))) {
                                                v4_16 = 0;
                                            } else {
                                                v4_16 = 1;
                                            }
                                            String v20_0;
                                            String v1_3 = kotlin.text.StringsKt__StringsKt.V0(kotlin.text.StringsKt__StringsKt.m0(kotlin.text.StringsKt__StringsKt.m0(v1_19, "主播"), "粉丝")).toString();
                                            long v5_1 = new StringBuilder();
                                            v5_1.append("弹幕 昵称= ");
                                            v5_1.append(v1_3);
                                            v5_1.append(" 内容= ");
                                            v5_1.append(v2_37);
                                            Object[] v6_2 = new Object[0];
                                            timber.log.Timber.a.a(v5_1.toString(), v6_2);
                                            int v3_4 = new StringBuilder();
                                            v3_4.append("弹幕：  ");
                                            v3_4.append(v1_3);
                                            v3_4.append(" ： ");
                                            v3_4.append(v2_37);
                                            int v3_5 = v3_4.toString();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_5, "message");
                                            h.a.a.setValue(v3_5);
                                            long v5_7 = this.a;
                                            if (v1_3.length() != 0) {
                                                v20_0 = v1_3;
                                            } else {
                                                int v3_8 = java.util.UUID.randomUUID().toString();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "toString(...)");
                                                v20_0 = v3_8;
                                            }
                                            int v21_0;
                                            if (v1_3.length() != 0) {
                                                v21_0 = 0;
                                            } else {
                                                v21_0 = 1;
                                            }
                                            com.yunke.rpa.model.db.BarrageEntity v14_1 = new com.yunke.rpa.model.db.BarrageEntity(0, v5_7, v1_3, v20_0, v21_0, v2_37, 0, 0, 0, d4.a.c(v4_16), 0, 1473, 0);
                                            com.yunke.rpa.model.db.BarrageEntity v0_1 = this.b;
                                            v7.L$0 = v14_1;
                                            v7.label = 5;
                                            if (v0_1.d(v14_1, v7) != v8) {
                                                v0_3 = v14_1;
                                                return kotlin.collections.o.o(new Object[] {v0_3}));
                                            }
                                        } else {
                                            return new java.util.ArrayList();
                                        }
                                    } else {
                                        this.e = (this.e + 1);
                                        String v1_6 = kotlin.text.StringsKt__StringsKt.U0(kotlin.text.StringsKt__StringsKt.o0(p31, "赞了直播")).toString();
                                        long v5_10 = this.e;
                                        int v3_11 = new StringBuilder();
                                        v3_11.append("昵称= ");
                                        v3_11.append(v1_6);
                                        v3_11.append(" 赞了主播 , 本场点赞数= ");
                                        v3_11.append(v5_10);
                                        long v5_11 = new Object[0];
                                        timber.log.Timber.a.a(v3_11.toString(), v5_11);
                                        com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.WechatMessageParser$parse$5(v1_6, this));
                                        com.yunke.rpa.model.db.LikeEntity v13_1 = new com.yunke.rpa.model.db.LikeEntity(0, this.a, v1_6, 0, this.e, 0, 0, 105, 0);
                                        com.yunke.rpa.model.db.BarrageEntity v0_6 = this.b;
                                        v7.L$0 = v13_1;
                                        v7.label = 4;
                                        if (v0_6.g(v13_1, v7) != v8) {
                                            v0_8 = v13_1;
                                            return kotlin.collections.o.o(new Object[] {v0_8}));
                                        }
                                    }
                                } else {
                                    String v1_9 = kotlin.text.StringsKt__StringsKt.U0(kotlin.text.StringsKt__StringsKt.o0(p31, "来了")).toString();
                                    String v9_4 = (this.d + 1);
                                    this.d = v9_4;
                                    int v4_3 = new StringBuilder();
                                    v4_3.append(v1_9);
                                    v4_3.append(" 进入了直播间, 观众数：");
                                    v4_3.append(v9_4);
                                    int v4_4 = new Object[0];
                                    timber.log.Timber.a.a(v4_3.toString(), v4_4);
                                    com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.WechatMessageParser$parse$4(v1_9, this));
                                    String v1_10 = new com.yunke.rpa.model.db.AudienceEntity(0, this.a, v1_9, this.d, 0, 0, 49, 0);
                                    com.yunke.rpa.model.db.BarrageEntity v0_9 = this.b;
                                    v7.L$0 = v1_10;
                                    v7.label = 3;
                                    if (v0_9.c(v1_10, v7) != v8) {
                                        v0_11 = v1_10;
                                        return kotlin.collections.o.o(new Object[] {v0_11}));
                                    }
                                }
                            } else {
                                String v1_11 = kotlin.text.StringsKt__StringsKt.z0(p31, new String[] {"通过"}), 0, 2, 2, 0);
                                if (v1_11.size() == 2) {
                                    String v1_13 = ((String) v1_11.get(0));
                                    String v2_14 = (this.d + 1);
                                    this.d = v2_14;
                                    long v5_16 = new StringBuilder();
                                    v5_16.append(v1_13);
                                    v5_16.append(" 进入了直播间, 观众数：");
                                    v5_16.append(v2_14);
                                    int v3_17 = new Object[0];
                                    timber.log.Timber.a.a(v5_16.toString(), v3_17);
                                    com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.WechatMessageParser$parse$3(v1_13, this));
                                    String v1_14 = new com.yunke.rpa.model.db.AudienceEntity(0, this.a, v1_13, this.d, 0, 0, 49, 0);
                                    com.yunke.rpa.model.db.BarrageEntity v0_12 = this.b;
                                    v7.L$0 = v1_14;
                                    v7.label = 2;
                                    if (v0_12.c(v1_14, v7) != v8) {
                                        v0_14 = v1_14;
                                        return kotlin.collections.o.o(new Object[] {v0_14}));
                                    }
                                } else {
                                    return new java.util.ArrayList();
                                }
                            }
                        } else {
                            this.c = (this.c + 1);
                            String v1_15 = kotlin.text.StringsKt__StringsKt.o0(p31, " 关注了主播");
                            int v3_21 = this.c;
                            long v5_18 = new StringBuilder();
                            v5_18.append(" ");
                            v5_18.append(v1_15);
                            v5_18.append(" 关注了主播 , 本场关注数= ");
                            v5_18.append(v3_21);
                            int v4_9 = new Object[0];
                            timber.log.Timber.a.p(v5_18.toString(), v4_9);
                            com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.WechatMessageParser$parse$2(v1_15, this));
                            com.yunke.rpa.model.db.LikeEntity v13_4 = new com.yunke.rpa.model.db.FollowEntity(0, this.a, v1_15, this.c, 0, 0, 49, 0);
                            com.yunke.rpa.model.db.BarrageEntity v0_17 = this.b;
                            v7.L$0 = v13_4;
                            v7.label = 1;
                            if (v0_17.f(v13_4, v7) != v8) {
                                v0_19 = v13_4;
                                return kotlin.collections.o.o(new Object[] {v0_19}));
                            }
                        }
                        return v8;
                    } else {
                        return new java.util.ArrayList();
                    }
                } else {
                    return new java.util.ArrayList();
                }
            } else {
                return new java.util.ArrayList();
            }
        } else {
            if (v3_12 == 1) {
                v0_19 = ((com.yunke.rpa.model.db.FollowEntity) v7.L$0);
                kotlin.e.b(v2_0);
                return kotlin.collections.o.o(new Object[] {v0_19}));
            } else {
                if (v3_12 == 2) {
                    v0_14 = ((com.yunke.rpa.model.db.AudienceEntity) v7.L$0);
                    kotlin.e.b(v2_0);
                    return kotlin.collections.o.o(new Object[] {v0_14}));
                } else {
                    if (v3_12 == 3) {
                        v0_11 = ((com.yunke.rpa.model.db.AudienceEntity) v7.L$0);
                        kotlin.e.b(v2_0);
                        return kotlin.collections.o.o(new Object[] {v0_11}));
                    } else {
                        if (v3_12 == 4) {
                            v0_8 = ((com.yunke.rpa.model.db.LikeEntity) v7.L$0);
                            kotlin.e.b(v2_0);
                            return kotlin.collections.o.o(new Object[] {v0_8}));
                        } else {
                            if (v3_12 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v0_3 = ((com.yunke.rpa.model.db.BarrageEntity) v7.L$0);
                                kotlin.e.b(v2_0);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.collections.o.o(new Object[] {v0_3}));
    }

    public final String b()
    {
        if (this.f.length() == 0) {
            String v0_1 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
            com.yunke.base.utils.JsonUtils v1_1 = com.yunke.api.live.model.LivePlatform.WX_VIDEO.getValue();
            Class v2_1 = new StringBuilder();
            v2_1.append("home_platform_login_info");
            v2_1.append(v1_1);
            String v0_3 = v0_1.b(v2_1.toString());
            if ((v0_3 != null) && (v0_3.length() != 0)) {
                String v0_6;
                String v0_5 = ((com.yunke.api.live.model.LiveLoginInfo) com.yunke.base.utils.JsonUtils.a.a(v0_3, com.yunke.api.live.model.LiveLoginInfo));
                if (v0_5 == null) {
                    v0_6 = "";
                } else {
                    v0_6 = v0_5.getName();
                    if (v0_6 == null) {
                    }
                }
                this.f = v0_6;
            }
        }
        return this.f;
    }
}
