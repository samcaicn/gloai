package com.yunke.rpa.business.interaction.msgparser;
public final class b extends com.yunke.rpa.business.interaction.msgparser.a {
    public String c;

    public b(long p2, com.yunke.rpa.data.d p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "livingDataRepository");
        super(p2, p4);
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

    public final Object b(okio.ByteString p34, kotlin.coroutines.jvm.internal.ContinuationImpl p35)
    {
        com.yunke.rpa.model.db.BarrageEntity v2_0;
        String v1_1;
        if (!(p35 instanceof com.yunke.rpa.business.interaction.msgparser.DyMessageParser$parse$1)) {
            v2_0 = this;
            v1_1 = new com.yunke.rpa.business.interaction.msgparser.DyMessageParser$parse$1(this, p35);
        } else {
            v1_1 = ((com.yunke.rpa.business.interaction.msgparser.DyMessageParser$parse$1) p35);
            com.yunke.rpa.model.db.BarrageEntity v2_10 = ((com.yunke.rpa.business.interaction.msgparser.DyMessageParser$parse$1) p35).label;
            if ((v2_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.msgparser.DyMessageParser$parse$1) p35).label = (v2_10 - -2147483648);
                v2_0 = this;
            }
        }
        java.util.List v12_1;
        com.yunke.rpa.model.db.ShareEntity v13_7;
        com.yunke.rpa.model.db.ShareEntity v13_0;
        com.yunke.rpa.model.db.BarrageEntity v2_4;
        com.yunke.rpa.model.db.BarrageEntity v2_11;
        long v8_0;
        com.yunke.rpa.model.db.ShareEntity v13_4;
        java.util.Iterator v4_1;
        int v10_0;
        com.yunke.rpa.model.db.BarrageEntity v2_2;
        com.yunke.rpa.model.db.BarrageEntity v2_9;
        com.yunke.rpa.model.db.BarrageEntity v2_7;
        Object[] v6_0;
        com.yunke.rpa.model.db.ShareEntity v13_2;
        com.yunke.rpa.model.db.BarrageEntity v0_3 = v1_1.result;
        Object v3_0 = kotlin.coroutines.intrinsics.a.e();
        java.util.Iterator v4_5 = v1_1.label;
        Object v5_0 = 5;
        String v7_0 = 3;
        long v8_1 = 2;
        int v10_2 = 1;
        Object[] v11_0 = 0;
        if (v4_5 == null) {
            kotlin.e.b(v0_3);
            com.yunke.rpa.model.db.BarrageEntity v0_18 = com.yunke.dy.proto.DyProto$PushFrame.parseFrom(p34.toByteArray()).getPayload().toByteArray();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_18, "toByteArray(...)");
            java.util.List v12_6 = new java.io.ByteArrayOutputStream();
            try {
                com.yunke.rpa.model.db.ShareEntity v13_16 = new java.io.ByteArrayInputStream(v0_18);
                try {
                    StringBuilder v14_3 = new java.util.zip.GZIPInputStream(v13_16);
                } catch (com.yunke.rpa.model.db.BarrageEntity v0_39) {
                    StringBuilder v14_9 = v0_39;
                    try {
                        throw v14_9;
                    } catch (com.yunke.rpa.model.db.BarrageEntity v0_44) {
                        kotlin.io.b.a(v13_16, v14_9);
                        throw v0_44;
                    }
                }
                com.yunke.rpa.model.db.BarrageEntity v0_28 = new byte[4096];
                while(true) {
                    String v15_7 = v14_3.read(v0_28);
                    if (v15_7 < null) {
                        break;
                    }
                    v12_6.write(v0_28, 0, v15_7);
                }
                kotlin.io.b.a(v14_3, 0);
                kotlin.io.b.a(v13_16, 0);
                com.yunke.rpa.model.db.BarrageEntity v0_50 = v12_6.toByteArray();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_50, "toByteArray(...)");
                kotlin.io.b.a(v12_6, 0);
                com.yunke.rpa.model.db.BarrageEntity v0_51 = com.yunke.dy.proto.DyProto$DyMessage.parseFrom(v0_50);
                java.util.Iterator v4_9 = new java.util.ArrayList();
                com.yunke.rpa.model.db.BarrageEntity v0_52 = v0_51.getMessagesListList();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_52, "getMessagesListList(...)");
                v12_1 = v4_9;
                v4_1 = v0_52.iterator();
                if (!v4_1.hasNext()) {
                    return v12_1;
                } else {
                    com.yunke.rpa.model.db.BarrageEntity v0_6 = ((com.yunke.dy.proto.DyProto$Message) v4_1.next());
                    com.yunke.rpa.model.db.ShareEntity v13_8 = v0_6.getMethod();
                    if (v13_8 == null) {
                        v10_0 = v5_0;
                        v6_0 = v7_0;
                        v8_0 = v11_0;
                        v7_0 = v6_0;
                        v11_0 = v8_0;
                        v5_0 = v10_0;
                        v8_1 = 2;
                        v10_2 = 1;
                    } else {
                        StringBuilder v14_0 = v13_8.hashCode();
                        if (v14_0 == -1988298150) {
                            Object[] v6 = v8_1;
                            v10_0 = v5_0;
                            if (v13_8.equals("WebcastMemberMessage")) {
                                com.yunke.rpa.model.db.BarrageEntity v0_8 = com.yunke.dy.proto.DyProto$MemberMessage.parseFrom(v0_6.getPayload());
                                Object[] v11_2 = v0_8.getUser().getNickName();
                                com.yunke.rpa.model.db.ShareEntity v13_9 = v0_8.getMemberCount();
                                String v15_2 = v0_8.getUser().getSecUid();
                                Object[] v6_3 = new StringBuilder();
                                v6_3.append("WebcastMemberMessage 观众  昵称= ");
                                v6_3.append(v11_2);
                                v6_3.append(" 进入直播间 在线观众= ");
                                v6_3.append(v13_9);
                                v6_3.append(" uid=");
                                v6_3.append(v15_2);
                                v8_0 = 0;
                                Object[] v11_3 = new Object[0];
                                timber.log.Timber.a.p(v6_3.toString(), v11_3);
                                Object v5_5 = v0_8.getUser().getNickName();
                                com.yunke.rpa.model.db.ShareEntity v13_10 = v0_8.getMemberCount();
                                Object[] v6_6 = new StringBuilder();
                                v6_6.append(v5_5);
                                v6_6.append(" 进入了直播间， 在线观众：");
                                v6_6.append(v13_10);
                                Object v5_7 = v6_6.toString();
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5_7, "message");
                                h.a.a.setValue(v5_7);
                                Object v5_8 = v2_0.a;
                                long v9_3 = v0_8.getUser().getNickName();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "getNickName(...)");
                                com.yunke.rpa.model.db.BarrageEntity v0_9 = new com.yunke.rpa.model.db.AudienceEntity(0, v5_8, v9_3, v0_8.getMemberCount(), 0, 0, 49, 0);
                                Object v5_9 = v2_0.b;
                                v1_1.L$0 = v2_0;
                                v1_1.L$1 = v12_1;
                                v1_1.L$2 = v4_1;
                                v1_1.L$3 = v0_9;
                                v6_0 = 3;
                                v1_1.label = 3;
                                if (v5_9.c(v0_9, v1_1) != v3_0) {
                                    v13_4 = v2_0;
                                    v2_4 = v0_9;
                                    v12_1.add(v2_4);
                                    v2_0 = v13_4;
                                }
                            } else {
                                v6_0 = 3;
                                v8_0 = 0;
                            }
                        } else {
                            if (v14_0 == -1975915993) {
                                if (v13_8.equals("WebcastSocialMessage")) {
                                    com.yunke.rpa.model.db.BarrageEntity v0_11 = com.yunke.dy.proto.DyProto$SocialMessage.parseFrom(v0_6.getPayload());
                                    if (v0_11.getAction() != 1) {
                                        if (v0_11.getAction() != 3) {
                                            v10_0 = 5;
                                        } else {
                                            long v9_6 = v0_11.getUser().getNickName();
                                            int v10_6 = new StringBuilder();
                                            v10_6.append("WebcastSocialMessage 分享  昵称= ");
                                            v10_6.append(v9_6);
                                            v10_6.append(" 分享了直播间");
                                            Object[] v11_5 = new Object[0];
                                            timber.log.Timber.a.p(v10_6.toString(), v11_5);
                                            long v9_9 = v2_0.a;
                                            com.yunke.rpa.model.db.BarrageEntity v0_15 = v0_11.getUser().getNickName();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_15, "getNickName(...)");
                                            com.yunke.rpa.model.db.BarrageEntity v0_17 = new com.yunke.rpa.model.db.ShareEntity(0, v9_9, v0_15, 0, 0, 25, 0);
                                            Object v5_16 = v2_0.b;
                                            v1_1.L$0 = v2_0;
                                            v1_1.L$1 = v12_1;
                                            v1_1.L$2 = v4_1;
                                            v1_1.L$3 = v0_17;
                                            v10_0 = 5;
                                            v1_1.label = 5;
                                            if (v5_16.i(v0_17, v1_1) != v3_0) {
                                                v13_7 = v2_0;
                                                v2_9 = v0_17;
                                                v12_1.add(v2_9);
                                                v2_0 = v13_7;
                                            }
                                        }
                                    } else {
                                        long v8_6 = v0_11.getUser().getNickName();
                                        int v10_8 = v0_11.getFollowCount();
                                        com.yunke.rpa.model.db.ShareEntity v13_14 = new StringBuilder();
                                        v13_14.append("WebcastSocialMessage 关注  昵称= ");
                                        v13_14.append(v8_6);
                                        v13_14.append(" 关注了主播 总粉丝= ");
                                        v13_14.append(v10_8);
                                        Object[] v11_6 = new Object[0];
                                        timber.log.Timber.a.p(v13_14.toString(), v11_6);
                                        Object v5_20 = v0_11.getUser().getNickName();
                                        long v8_10 = new StringBuilder();
                                        v8_10.append(v5_20);
                                        v8_10.append(" 关注了主播");
                                        Object v5_22 = v8_10.toString();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5_22, "message");
                                        h.a.a.setValue(v5_22);
                                        long v8_12 = v2_0.a;
                                        Object v5_24 = v0_11.getUser().getNickName();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_24, "getNickName(...)");
                                        com.yunke.rpa.model.db.BarrageEntity v0_19 = new com.yunke.rpa.model.db.FollowEntity(0, v8_12, v5_24, v0_11.getFollowCount(), 0, 0, 49, 0);
                                        Object v5_25 = v2_0.b;
                                        v1_1.L$0 = v2_0;
                                        v1_1.L$1 = v12_1;
                                        v1_1.L$2 = v4_1;
                                        v1_1.L$3 = v0_19;
                                        v1_1.label = 4;
                                        if (v5_25.f(v0_19, v1_1) != v3_0) {
                                            v13_2 = v2_0;
                                            v2_7 = v0_19;
                                            v12_1.add(v2_7);
                                            v2_0 = v13_2;
                                            v6_0 = 3;
                                            v8_0 = 0;
                                            v10_0 = 5;
                                        }
                                    }
                                }
                            } else {
                                if (v14_0 == -414786051) {
                                    if (v13_8.equals("WebcastLikeMessage")) {
                                        com.yunke.rpa.model.db.BarrageEntity v0_21 = com.yunke.dy.proto.DyProto$LikeMessage.parseFrom(v0_6.getPayload());
                                        long v8_15 = v0_21.getUser().getNickName();
                                        com.yunke.rpa.model.db.ShareEntity v13_17 = v0_21.getCount();
                                        int v10_10 = v0_21.getTotal();
                                        String v15_6 = new StringBuilder();
                                        com.yunke.dy.proto.DyProto$LikeMessage v34_1 = v0_21;
                                        v15_6.append("WebcastLikeMessage 点赞 昵称= ");
                                        v15_6.append(v8_15);
                                        v15_6.append(" 点赞= ");
                                        v15_6.append(v13_17);
                                        v15_6.append(" 本场点赞= ");
                                        v15_6.append(v10_10);
                                        int v10_11 = new Object[0];
                                        timber.log.Timber.a.p(v15_6.toString(), v10_11);
                                        com.yunke.rpa.model.db.BarrageEntity v0_29 = v34_1.getUser().getNickName();
                                        int v10_12 = v34_1.getCount();
                                        com.yunke.rpa.model.db.ShareEntity v13_18 = v34_1.getTotal();
                                        Object[] v6_12 = new StringBuilder();
                                        v6_12.append("点赞：  ");
                                        v6_12.append(v0_29);
                                        v6_12.append(" ： ");
                                        v6_12.append(v10_12);
                                        v6_12.append(", 本场点赞= ");
                                        v6_12.append(v13_18);
                                        com.yunke.rpa.model.db.BarrageEntity v0_31 = v6_12.toString();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_31, "message");
                                        h.a.a.setValue(v0_31);
                                        Object v5_29 = v2_0.a;
                                        com.yunke.rpa.model.db.BarrageEntity v0_33 = v34_1.getUser().getNickName();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_33, "getNickName(...)");
                                        com.yunke.rpa.model.db.BarrageEntity v0_34 = new com.yunke.rpa.model.db.LikeEntity(0, v5_29, v0_33, v34_1.getCount(), v34_1.getTotal(), 0, 0, 97, 0);
                                        Object v5_30 = v2_0.b;
                                        v1_1.L$0 = v2_0;
                                        v1_1.L$1 = v12_1;
                                        v1_1.L$2 = v4_1;
                                        v1_1.L$3 = v0_34;
                                        v1_1.label = 2;
                                        if (v5_30.g(v0_34, v1_1) != v3_0) {
                                            v13_2 = v2_0;
                                            v2_2 = v0_34;
                                            v12_1.add(v2_2);
                                        }
                                        return v3_0;
                                    }
                                } else {
                                    if ((v14_0 == 41447196) && (v13_8.equals("WebcastChatMessage"))) {
                                        com.yunke.rpa.model.db.BarrageEntity v0_36 = com.yunke.dy.proto.DyProto$ChatMessage.parseFrom(v0_6.getPayload());
                                        com.yunke.rpa.model.db.ShareEntity v13_20 = timber.log.Timber.a;
                                        StringBuilder v14_6 = v0_36.getUser().getNickName();
                                        String v15_9 = v0_36.getContent();
                                        Object[] v6_15 = new StringBuilder();
                                        v6_15.append("WebcastChatMessage 弹幕 昵称= ");
                                        v6_15.append(v14_6);
                                        v6_15.append(" 内容= ");
                                        v6_15.append(v15_9);
                                        long v8_20 = new Object[v11_0];
                                        v13_20.p(v6_15.toString(), v8_20);
                                        Object[] v6_18 = v0_36.getUser().getNickName();
                                        long v8_21 = v0_36.getContent();
                                        StringBuilder v14_8 = new StringBuilder();
                                        v14_8.append("弹幕：  ");
                                        v14_8.append(v6_18);
                                        v14_8.append(" ： ");
                                        v14_8.append(v8_21);
                                        Object v5_32 = v14_8.toString();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5_32, "message");
                                        h.a.a.setValue(v5_32);
                                        Object v5_34 = v0_36.getUser().getSecUid();
                                        Object[] v6_20 = v2_0.c;
                                        if ((v6_20 == null) || (v6_20.length() == 0)) {
                                            Object[] v6_23;
                                            Object[] v6_22 = com.yunke.rpa.business.interaction.msgparser.b.a();
                                            if (v6_22 == null) {
                                                v6_23 = 0;
                                            } else {
                                                v6_23 = v6_22.getName();
                                            }
                                            v2_0.c = v6_23;
                                        }
                                        Object v22_3;
                                        long v8_22 = v2_0.a;
                                        Object[] v6_25 = v0_36.getUser().getNickName();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_25, "getNickName(...)");
                                        if ((v5_34 != null) && (v5_34.length() != 0)) {
                                            v22_3 = v5_34;
                                        } else {
                                            v22_3 = java.util.UUID.randomUUID().toString();
                                        }
                                        if ((v5_34 != null) && (v5_34.length() != 0)) {
                                            Object[] v23_2 = v11_0;
                                        } else {
                                            v23_2 = v10_2;
                                        }
                                        Object v5_39;
                                        Object v5_36 = v0_36.getContent();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_36, "getContent(...)");
                                        com.yunke.rpa.model.db.BarrageEntity v0_43 = new com.yunke.rpa.model.db.BarrageEntity(0, v8_22, v6_25, v22_3, v23_2, v5_36, 0, 0, 0, d4.a.c(kotlin.jvm.internal.Intrinsics.areEqual(v0_36.getUser().getNickName(), v2_0.c)), 0, 1473, 0);
                                        Object v5_37 = v0_43.getMsgType();
                                        if ((v5_37 == null) || (v5_37.intValue() != v10_2)) {
                                            v5_39 = v11_0;
                                        } else {
                                            v5_39 = v10_2;
                                        }
                                        Object[] v6_27 = new StringBuilder();
                                        v6_27.append("是否自己发言：");
                                        v6_27.append(v5_39);
                                        Object[] v6_28 = new Object[v11_0];
                                        v13_20.p(v6_27.toString(), v6_28);
                                        Object v5_41 = v2_0.b;
                                        v1_1.L$0 = v2_0;
                                        v1_1.L$1 = v12_1;
                                        v1_1.L$2 = v4_1;
                                        v1_1.L$3 = v0_43;
                                        v1_1.label = v10_2;
                                        if (v5_41.d(v0_43, v1_1) != v3_0) {
                                            v13_0 = v2_0;
                                            v2_11 = v0_43;
                                            com.yunke.rpa.model.db.BarrageEntity v0_45 = v2_11.getMsgType();
                                            if ((v0_45 != null) && (v0_45.intValue() == 0)) {
                                                v12_1.add(v2_11);
                                            }
                                            v8_0 = v11_0;
                                            v2_0 = v13_0;
                                            v6_0 = 3;
                                        }
                                    }
                                }
                                v8_0 = v11_0;
                            }
                        }
                        return v3_0;
                    }
                }
            } catch (com.yunke.rpa.model.db.BarrageEntity v0_46) {
                String v15_12 = new Object[0];
                timber.log.Timber.a.t(v0_46, "unGZip", v15_12);
            } catch (com.yunke.rpa.model.db.BarrageEntity v0_48) {
                String v1_4 = v0_48;
                try {
                    throw v1_4;
                } catch (com.yunke.rpa.model.db.BarrageEntity v0_49) {
                    kotlin.io.b.a(v12_6, v1_4);
                    throw v0_49;
                }
            }
        } else {
            if (v4_5 == 1) {
                v2_11 = ((com.yunke.rpa.model.db.BarrageEntity) v1_1.L$3);
                v4_1 = ((java.util.Iterator) v1_1.L$2);
                v12_1 = ((java.util.List) v1_1.L$1);
                v13_0 = ((com.yunke.rpa.business.interaction.msgparser.b) v1_1.L$0);
                kotlin.e.b(v0_3);
            } else {
                if (v4_5 == 2) {
                    v2_2 = ((com.yunke.rpa.model.db.LikeEntity) v1_1.L$3);
                    v4_1 = ((java.util.Iterator) v1_1.L$2);
                    v12_1 = ((java.util.List) v1_1.L$1);
                    v13_2 = ((com.yunke.rpa.business.interaction.msgparser.b) v1_1.L$0);
                    kotlin.e.b(v0_3);
                } else {
                    if (v4_5 == 3) {
                        v2_4 = ((com.yunke.rpa.model.db.AudienceEntity) v1_1.L$3);
                        v4_1 = ((java.util.Iterator) v1_1.L$2);
                        v12_1 = ((java.util.List) v1_1.L$1);
                        v13_4 = ((com.yunke.rpa.business.interaction.msgparser.b) v1_1.L$0);
                        kotlin.e.b(v0_3);
                        v10_0 = 5;
                        v6_0 = 3;
                        v8_0 = 0;
                    } else {
                        if (v4_5 == 4) {
                            v2_7 = ((com.yunke.rpa.model.db.FollowEntity) v1_1.L$3);
                            v4_1 = ((java.util.Iterator) v1_1.L$2);
                            v12_1 = ((java.util.List) v1_1.L$1);
                            v13_2 = ((com.yunke.rpa.business.interaction.msgparser.b) v1_1.L$0);
                            kotlin.e.b(v0_3);
                            v6 = 2;
                        } else {
                            if (v4_5 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v2_9 = ((com.yunke.rpa.model.db.ShareEntity) v1_1.L$3);
                                v4_1 = ((java.util.Iterator) v1_1.L$2);
                                v12_1 = ((java.util.List) v1_1.L$1);
                                v13_7 = ((com.yunke.rpa.business.interaction.msgparser.b) v1_1.L$0);
                                kotlin.e.b(v0_3);
                                v6 = 2;
                                v10_0 = 5;
                            }
                        }
                    }
                }
            }
        }
    }
}
