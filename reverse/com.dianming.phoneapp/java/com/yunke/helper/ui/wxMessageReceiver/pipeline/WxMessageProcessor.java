package com.yunke.helper.ui.wxMessageReceiver.pipeline;
public final class WxMessageProcessor {
    private final String a;
    private final int b;
    private final long c;
    private final kotlinx.coroutines.CoroutineScope d;
    private final com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageSubmitter e;
    private final com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageQueue f;
    private volatile String g;
    private volatile String h;
    private volatile long i;

    public WxMessageProcessor(String p2, int p3, long p4, kotlinx.coroutines.CoroutineScope p6, com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageSubmitter p7, com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageQueue p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "scope");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "submitter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "queue");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p6;
        this.e = p7;
        this.f = p8;
        this.g = "";
        this.h = "";
        return;
    }

    public static final synthetic long a(com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor p2)
    {
        return p2.c;
    }

    public static final synthetic String b(com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor p0)
    {
        return p0.a;
    }

    public static final synthetic Object c(com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor p0, java.util.Map p1, java.util.List p2, kotlin.coroutines.Continuation p3)
    {
        return p0.n(p1, p2, p3);
    }

    public static final synthetic Object d(com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.u(p1, p2);
    }

    public static final synthetic Object e(com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.v(p1, p2);
    }

    public static final synthetic Object f(com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor p0, com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage p1, kotlin.coroutines.Continuation p2)
    {
        return p0.w(p1, p2);
    }

    public static final synthetic Object g(com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor p0, com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage p1, kotlin.coroutines.Continuation p2)
    {
        return p0.x(p1, p2);
    }

    private final com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel h(java.util.List p28, String p29, String p30)
    {
        java.util.ArrayList v1_3;
        com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage v3_1 = ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) kotlin.collections.CollectionsKt.first(p28));
        int v4_2 = this.a;
        java.util.ArrayList v5_4 = new StringBuilder();
        v5_4.append("buildSubmissionModel : user信息=");
        v5_4.append(p29);
        v5_4.append(", ");
        v5_4.append(p30);
        com.yunke.util.j.c(v4_2, v5_4.toString());
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v6_2 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
        v6_2.setType("message_reply_wechat");
        v6_2.setThirdUserId(p29);
        v6_2.setThirdUserNickName(p30);
        v6_2.setThirdFriendId(v3_1.M());
        if (v3_1.y() == 2) {
            v1_3 = "";
        } else {
            v1_3 = v3_1.D();
            if (v1_3.length() == 0) {
                v1_3 = v3_1.E();
            }
        }
        java.util.ArrayList v1_5;
        v6_2.setThirdFriendNickName(v1_3);
        if (v3_1.y() != 2) {
            v1_5 = "";
        } else {
            v1_5 = v3_1.E();
        }
        v6_2.setRoomNameInfo(v1_5);
        v6_2.setDialogType(v3_1.y());
        v6_2.setMoto(1);
        v6_2.setUserWxId(v3_1.O());
        v6_2.setCusWxId(v3_1.M());
        java.util.ArrayList v1_12 = kotlin.collections.CollectionsKt.sortedWith(p28, new com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$buildSubmissionModel$lambda$13$$inlined$sortedBy$1());
        java.util.ArrayList v5_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_12, 10));
        java.util.ArrayList v1_13 = v1_12.iterator();
        while (v1_13.hasNext()) {
            long v9_6;
            String v7_1 = ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) v1_13.next());
            com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v8_1 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
            v8_1.setContent(this.l(v7_1.w(), v7_1.N()));
            v8_1.setType(v7_1.N());
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_1.P(), "1")) {
                v9_6 = "user";
            } else {
                v9_6 = "assistant";
            }
            long v9_15;
            v8_1.setRole(v9_6);
            v8_1.setSender(v7_1.P());
            long v9_9 = com.yunke.common.utils.e.L(v7_1.x());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_9, "timestrap3Day(msg.createTime)");
            v8_1.setTime(v9_9);
            v8_1.setIstoSend(v7_1.I());
            v8_1.setMessageId(v7_1.L());
            v8_1.setQuoteMsgId(v7_1.J());
            v8_1.setGroupMemberId(v7_1.C());
            if (v3_1.y() != 2) {
                v9_15 = "";
            } else {
                v9_15 = v7_1.D();
            }
            v8_1.setGroupMemberNickName(v9_15);
            if (kotlin.jvm.internal.Intrinsics.areEqual(v7_1.N(), "49")) {
                v8_1.setFileName(v7_1.A());
            }
            v8_1.setMsgCreateTime(String.valueOf(v7_1.x()));
            v5_6.add(v8_1);
        }
        v6_2.setUnreads(kotlin.collections.CollectionsKt.toMutableList(v5_6));
        v6_2.setChatRecords(new java.util.ArrayList());
        return v6_2;
    }

    private final java.util.Map i(java.util.Map p15)
    {
        java.util.LinkedHashMap v0_3 = p15.values().iterator();
        String v1_0 = 0;
        int v2_1 = 0;
        while (v0_3.hasNext()) {
            v2_1 += ((java.util.List) v0_3.next()).size();
        }
        java.util.LinkedHashMap v0_4 = this.a;
        StringBuilder v3_0 = p15.size();
        String v4_1 = new StringBuilder();
        v4_1.append("过滤未上传媒体消息: 待处理会话数=");
        v4_1.append(v3_0);
        v4_1.append(", 消息总数=");
        v4_1.append(v2_1);
        com.yunke.util.j.a(v0_4, v4_1.toString());
        java.util.LinkedHashMap v0_2 = new java.util.LinkedHashMap();
        String v15_2 = p15.entrySet().iterator();
        int v2_0 = 0;
        while (v15_2.hasNext()) {
            StringBuilder v3_13 = ((java.util.Map$Entry) v15_2.next());
            String v4_4 = ((String) v3_13.getKey());
            StringBuilder v3_15 = ((java.util.List) v3_13.getValue());
            java.util.ArrayList v5_2 = new java.util.ArrayList();
            StringBuilder v3_17 = v3_15.iterator();
            while (v3_17.hasNext()) {
                com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageQueue v7_9;
                String v6_3 = ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) v3_17.next());
                com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageQueue v7_8 = kotlin.text.StringsKt.toIntOrNull(v6_3.N());
                if (v7_8 == null) {
                    v7_9 = 1;
                } else {
                    v7_9 = v7_8.intValue();
                }
                if (((!com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageTypeSets.a.b().contains(Integer.valueOf(v7_9))) && (v7_9 != 49)) || ((v6_3.w().length() != 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(v6_3.P(), "0")))) {
                    v5_2.add(v6_3);
                } else {
                    com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageQueue v7_4 = this.a;
                    String v8_1 = v6_3.L();
                    String v9_0 = v6_3.N();
                    String v10 = v6_3.M();
                    String v11 = v6_3.P();
                    StringBuilder v12_1 = new StringBuilder();
                    v12_1.append("过滤丢弃未上传媒体消息: svrid=");
                    v12_1.append(v8_1);
                    v12_1.append(", type=");
                    v12_1.append(v9_0);
                    v12_1.append(", talker=");
                    v12_1.append(v10);
                    v12_1.append(", isSender=");
                    v12_1.append(v11);
                    com.yunke.util.j.a(v7_4, v12_1.toString());
                    this.f.i(v6_3.z());
                    this.f.g(v6_3.z());
                    v2_0++;
                }
            }
            if (!v5_2.isEmpty()) {
                v0_2.put(v4_4, v5_2);
            }
        }
        String v15_4 = v0_2.values().iterator();
        while (v15_4.hasNext()) {
            v1_0 += ((java.util.List) v15_4.next()).size();
        }
        String v15_5 = this.a;
        StringBuilder v3_8 = new StringBuilder();
        v3_8.append("过滤未上传媒体消息完成: 丢弃=");
        v3_8.append(v2_0);
        v3_8.append(", 剩余=");
        v3_8.append(v1_0);
        com.yunke.util.j.a(v15_5, v3_8.toString());
        return v0_2;
    }

    private final kotlin.Pair j()
    {
        kotlin.Pair v0_0 = System.currentTimeMillis();
        if ((this.g.length() <= 0) || ((v0_0 - this.i) >= 300000)) {
            String v2_3 = ((String) this.p("/sdcard/backup_wechat/0/com.tencent.mm_preferences.xml", "login_weixin_username", String));
            if (v2_3 == null) {
                v2_3 = "";
            }
            String v3_4 = ((String) this.p("/sdcard/backup_wechat/0/com.tencent.mm_preferences.xml", "last_login_nick_name", String));
            if (v3_4 == null) {
                v3_4 = "";
            }
            String v4_2 = this.a;
            String v6_2 = new StringBuilder();
            v6_2.append("WxPref 获取下来的数据: ");
            v6_2.append(v2_3);
            v6_2.append("----");
            v6_2.append(v3_4);
            com.yunke.util.j.c(v4_2, v6_2.toString());
            if ((v2_3.length() != 0) || (v3_4.length() != 0)) {
                if ((v2_3.length() > 0) || (v3_4.length() > 0)) {
                    this.g = v2_3;
                    this.h = v3_4;
                    this.i = v0_0;
                    com.yunke.common.utils.b0.s("key_wx_msg_upload_login_wxid", v2_3);
                    com.yunke.common.utils.b0.s("key_wx_msg_upload_login_nick", v3_4);
                }
                return kotlin.TuplesKt.to(v2_3, v3_4);
            } else {
                if ((this.g.length() <= 0) && (this.h.length() <= 0)) {
                    String v2_11 = com.yunke.common.utils.b0.h("key_wx_msg_upload_login_wxid", "");
                    String v3_5 = com.yunke.common.utils.b0.h("key_wx_msg_upload_login_nick", "");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_11, "spWxid");
                    if (v2_11.length() <= 0) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "spNick");
                        if (v3_5.length() <= 0) {
                            com.yunke.util.j.c(this.a, "WxPref 缓存与SP都为空，返回空");
                            return kotlin.TuplesKt.to(this.g, this.h);
                        }
                    }
                    this.g = v2_11;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "spNick");
                    this.h = v3_5;
                    this.i = v0_0;
                    kotlin.Pair v0_11 = this.a;
                    String v1_8 = new StringBuilder();
                    v1_8.append("WxPref 缓存空，SP兜底: ");
                    v1_8.append(v2_11);
                    v1_8.append("----");
                    v1_8.append(v3_5);
                    com.yunke.util.j.c(v0_11, v1_8.toString());
                    return kotlin.TuplesKt.to(v2_11, v3_5);
                } else {
                    kotlin.Pair v0_2 = this.a;
                    String v1_1 = this.g;
                    String v2_1 = this.h;
                    String v3_1 = new StringBuilder();
                    v3_1.append("WxPref 两个都为空，直接返回缓存数据: ");
                    v3_1.append(v1_1);
                    v3_1.append("----");
                    v3_1.append(v2_1);
                    com.yunke.util.j.c(v0_2, v3_1.toString());
                    return kotlin.TuplesKt.to(this.g, this.h);
                }
            }
        } else {
            return kotlin.TuplesKt.to(this.g, this.h);
        }
    }

    private final void k(java.util.Map p9, java.util.List p10, java.util.List p11, boolean p12)
    {
        if (p12 == null) {
            StringBuilder v11_3 = new java.util.LinkedHashMap();
            String v9_7 = p9.entrySet().iterator();
            while (v9_7.hasNext()) {
                String v12_16 = ((java.util.Map$Entry) v9_7.next());
                int v0_4 = ((String) v12_16.getKey());
                String v12_18 = ((java.util.List) v12_16.getValue());
                int v1_2 = new java.util.ArrayList();
                String v12_19 = v12_18.iterator();
                while (v12_19.hasNext()) {
                    int v2_7 = ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) v12_19.next());
                    v2_7.U((v2_7.K() + 1));
                    if (v2_7.K() < this.b) {
                        v1_2.add(v2_7);
                    } else {
                        com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageQueue v3_4 = this.a;
                        String v4_4 = v2_7.K();
                        String v5 = v2_7.L();
                        StringBuilder v6_1 = new StringBuilder();
                        v6_1.append("消息重试超限(");
                        v6_1.append(v4_4);
                        v6_1.append("次)，丢弃: svrid=");
                        v6_1.append(v5);
                        v6_1.append(", key=");
                        v6_1.append(v0_4);
                        com.yunke.util.j.c(v3_4, v6_1.toString());
                        this.f.g(v2_7.z());
                    }
                }
                if (!v1_2.isEmpty()) {
                    v11_3.put(v0_4, v1_2);
                }
            }
            if (!v11_3.isEmpty()) {
                this.f.h(v11_3);
            }
            String v9_5 = this.a;
            String v12_8 = v11_3.values().iterator();
            int v0_2 = 0;
            int v1_0 = 0;
            while (v12_8.hasNext()) {
                v1_0 += ((java.util.List) v12_8.next()).size();
            }
            String v10_5 = p10.size();
            StringBuilder v11_5 = v11_3.values().iterator();
            while (v11_5.hasNext()) {
                v0_2 += ((java.util.List) v11_5.next()).size();
            }
            String v10_6 = (v10_5 - v0_2);
            StringBuilder v11_7 = new StringBuilder();
            v11_7.append("批处理提交失败: 可重试=");
            v11_7.append(v1_0);
            v11_7.append(", 已丢弃=");
            v11_7.append(v10_6);
            com.yunke.util.j.a(v9_5, v11_7.toString());
            return;
        } else {
            String v9_2 = p10.iterator();
            while (v9_2.hasNext()) {
                this.f.g(((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) v9_2.next()).z());
            }
            String v9_3 = this.a;
            String v10_1 = p10.size();
            StringBuilder v11_2 = p11.size();
            String v12_3 = new StringBuilder();
            v12_3.append("批处理完成: 处理 ");
            v12_3.append(v10_1);
            v12_3.append(" 条消息, 提交 ");
            v12_3.append(v11_2);
            v12_3.append(" 个会话");
            com.yunke.util.j.a(v9_3, v12_3.toString());
            return;
        }
    }

    private final String l(String p3, String p4)
    {
        String v0_0 = p4.hashCode();
        if (v0_0 == -126906902) {
            if (p4.equals("1090519089")) {
                return "";
            }
        } else {
            String v0_1;
            if (v0_0 == 49) {
                v0_1 = "1";
            } else {
                if (v0_0 == 51) {
                    v0_1 = "3";
                } else {
                    if (v0_0 == 1633) {
                        v0_1 = "34";
                    } else {
                        if (v0_0 == 1663) {
                            if (p4.equals("43")) {
                                return "";
                            } else {
                                return p3;
                            }
                        } else {
                            if (v0_0 == 1667) {
                                if (p4.equals("47")) {
                                    return "";
                                }
                            } else {
                                if (v0_0 == 1669) {
                                    p4.equals("49");
                                    return p3;
                                } else {
                                    if (v0_0 == 1691) {
                                        v0_1 = "50";
                                    } else {
                                        if (v0_0 == 1726) {
                                            v0_1 = "64";
                                        } else {
                                            if (v0_0 == 1604) {
                                                v0_1 = "26";
                                            } else {
                                                if (v0_0 == 1605) {
                                                    v0_1 = "27";
                                                } else {
                                                    switch (v0_0) {
                                                        case 1598:
                                                            v0_1 = "20";
                                                        case 1599:
                                                            v0_1 = "21";
                                                            break;
                                                        case 1600:
                                                            v0_1 = "22";
                                                            break;
                                                        default:
                                                            return p3;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            p4.equals(v0_1);
            return p3;
        }
        return p3;
    }

    private final Object n(java.util.Map p10, java.util.List p11, kotlin.coroutines.Continuation p12)
    {
        String v0_2;
        if (!(p12 instanceof com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$processInternal$1)) {
            v0_2 = new com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$processInternal$1(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$processInternal$1) p12);
            com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageQueue v1_5 = ((com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$processInternal$1) p12).f;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$processInternal$1) p12).f = (v1_5 - -2147483648);
            }
        }
        String v11_2;
        String v0_4;
        String v10_6;
        String v2_1;
        StringBuilder v12_4 = v0_2.d;
        com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageQueue v1_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v12_4);
            v0_2.a = this;
            v0_2.b = p10;
            v0_2.c = p11;
            v0_2.f = 1;
            if (this.v(p11, v0_2) != v1_4) {
                v2_1 = this;
                v0_2.a = v2_1;
                v0_2.b = p10;
                v0_2.c = p11;
                v0_2.f = 2;
                if (v2_1.u(p11, v0_2) != v1_4) {
                    v11_2 = p10;
                    v10_6 = p11;
                    v0_4 = v2_1;
                } else {
                    return v1_4;
                }
            }
        } else {
            if (v2_0 == 1) {
                p11 = ((java.util.List) v0_2.c);
                p10 = ((java.util.Map) v0_2.b);
                v2_1 = ((com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_4);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v10_6 = ((java.util.List) v0_2.c);
                    v11_2 = ((java.util.Map) v0_2.b);
                    v0_4 = ((com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v12_4);
                }
            }
        }
        String v11_5 = v0_4.i(v11_2);
        StringBuilder v12_8 = new java.util.ArrayList();
        com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageQueue v1_6 = v0_4.j();
        String v2_5 = ((String) v1_6.component1());
        com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageQueue v1_8 = ((String) v1_6.component2());
        java.util.Iterator v3_3 = v11_5.entrySet().iterator();
        while (v3_3.hasNext()) {
            String v4_1 = ((java.util.Map$Entry) v3_3.next());
            String v5_1 = ((String) v4_1.getKey());
            try {
                v12_8.add(v0_4.h(((java.util.List) v4_1.getValue()), v2_5, v1_8));
            } catch (String v4_5) {
                String v6 = v0_4.a;
                String v4_6 = v4_5.getMessage();
                StringBuilder v7_1 = new StringBuilder();
                v7_1.append("处理会话异常: key=");
                v7_1.append(v5_1);
                v7_1.append(", ");
                v7_1.append(v4_6);
                com.yunke.util.j.c(v6, v7_1.toString());
            }
        }
        if (v12_8.isEmpty()) {
            String v11_6 = v10_6.iterator();
            while (v11_6.hasNext()) {
                v0_4.f.g(((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) v11_6.next()).z());
            }
            String v11_7 = v0_4.a;
            String v10_10 = v10_6.size();
            StringBuilder v12_11 = new StringBuilder();
            v12_11.append("批处理无有效模型，消息已标记: ");
            v12_11.append(v10_10);
            v12_11.append(" 条");
            com.yunke.util.j.a(v11_7, v12_11.toString());
        } else {
            v0_4.k(v11_5, kotlin.collections.CollectionsKt.flatten(v11_5.values()), v12_8, v0_4.e.a(v12_8));
        }
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic Object q(com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "/sdcard/backup_wechat/0/com.tencent.mm_preferences.xml";
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "path");
        kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(4, "T");
        return p0.p(p2, p1, Object);
    }

    private final java.util.Set r(org.xmlpull.v1.XmlPullParser p4)
    {
        java.util.LinkedHashSet v0_1 = new java.util.LinkedHashSet();
        int v1_4 = p4.getEventType();
        while (v1_4 != 1) {
            if (v1_4 == 2) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(p4.getName(), "string")) {
                    v0_1.add(p4.nextText());
                }
            } else {
                if ((v1_4 == 3) && (kotlin.jvm.internal.Intrinsics.areEqual(p4.getName(), "set"))) {
                    break;
                }
            }
            v1_4 = p4.next();
        }
        return v0_1;
    }

    private final kotlin.Pair s(String p11, String p12)
    {
        if ((p12 != null) && ((p12.length() != 0) && (kotlin.text.StringsKt.contains$default(p11, ":", 0, 2, 0)))) {
            kotlin.Pair v11_1 = kotlin.text.StringsKt.indexOf$default(p11, ":", 0, 0, 6, 0);
            if ((v11_1 > null) && (v11_1 < (p11.length() - 1))) {
                String v12_4 = p11.substring(0, v11_1);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_4, "this as java.lang.String…ing(startIndex, endIndex)");
                kotlin.Pair v11_3 = p11.substring((v11_1 + 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_3, "this as java.lang.String).substring(startIndex)");
                return kotlin.TuplesKt.to(v12_4, kotlin.text.StringsKt.trimStart(v11_3).toString());
            } else {
                return kotlin.TuplesKt.to("", p11);
            }
        } else {
            return kotlin.TuplesKt.to("", p11);
        }
    }

    private final Object u(java.util.List p10, kotlin.coroutines.Continuation p11)
    {
        java.util.Iterator v0_1 = new java.util.ArrayList();
        kotlin.Unit v10_4 = p10.iterator();
        while (v10_4.hasNext()) {
            kotlinx.coroutines.Deferred v1_11 = ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) v10_4.next());
            if (kotlin.jvm.internal.Intrinsics.areEqual(v1_11.N(), "49")) {
                if (v1_11.B().length() <= 0) {
                    kotlinx.coroutines.CoroutineScope v2_7 = this.a;
                    int v3_3 = v1_11.L();
                    int v4_1 = v1_11.M();
                    com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadAllFiles$2$1 v5_2 = v1_11.A();
                    int v6_2 = v1_11.w().length();
                    int v7_2 = new StringBuilder();
                    v7_2.append("文件消息无文件路径未进入上传，清空content: svrid=");
                    v7_2.append(v3_3);
                    v7_2.append(", talker=");
                    v7_2.append(v4_1);
                    v7_2.append(", fileName=");
                    v7_2.append(v5_2);
                    v7_2.append(", 原contentLen=");
                    v7_2.append(v6_2);
                    com.yunke.util.j.a(v2_7, v7_2.toString());
                    v1_11.Q("");
                } else {
                    v0_1.add(v1_11);
                }
            }
        }
        if (!v0_1.isEmpty()) {
            kotlin.Unit v10_1 = this.a;
            kotlinx.coroutines.Deferred v1_0 = v0_1.size();
            kotlinx.coroutines.CoroutineScope v2_1 = new StringBuilder();
            v2_1.append("并行上传文件: ");
            v2_1.append(v1_0);
            v2_1.append(" 个");
            com.yunke.util.j.a(v10_1, v2_1.toString());
            kotlin.Unit v10_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_1, 10));
            java.util.Iterator v0_2 = v0_1.iterator();
            while (v0_2.hasNext()) {
                v10_3.add(kotlinx.coroutines.BuildersKt.async$default(this.d, 0, 0, new com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadAllFiles$2$1(this, ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) v0_2.next()), 0), 3, 0));
            }
            kotlin.Unit v10_5 = kotlinx.coroutines.AwaitKt.awaitAll(v10_3, p11);
            if (v10_5 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return kotlin.Unit.INSTANCE;
            } else {
                return v10_5;
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private final Object v(java.util.List p12, kotlin.coroutines.Continuation p13)
    {
        java.util.Iterator v0_1 = new java.util.ArrayList();
        kotlin.Unit v12_4 = p12.iterator();
        while (v12_4.hasNext()) {
            String v2_6;
            kotlinx.coroutines.Deferred v1_11 = ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) v12_4.next());
            String v2_5 = kotlin.text.StringsKt.toIntOrNull(v1_11.N());
            if (v2_5 == null) {
                v2_6 = 1;
            } else {
                v2_6 = v2_5.intValue();
            }
            if (com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageTypeSets.a.b().contains(kotlin.coroutines.jvm.internal.Boxing.boxInt(v2_6))) {
                if ((v1_11.F().length() <= 0) && (v1_11.G().length() <= 0)) {
                    String v6_3;
                    String v2_13 = this.a;
                    String v3_10 = v1_11.L();
                    String v4_1 = v1_11.N();
                    String v5_2 = v1_11.M();
                    String v7_3 = "空";
                    if (v1_11.G().length() != 0) {
                        v6_3 = "有";
                    } else {
                        v6_3 = "空";
                    }
                    if (v1_11.F().length() != 0) {
                        String v7_1 = v1_11.F().length();
                        int v8_3 = new StringBuilder();
                        v8_3.append("有(");
                        v8_3.append(v7_1);
                        v8_3.append(")");
                        v7_3 = v8_3.toString();
                    }
                    int v8_5 = v1_11.w().length();
                    StringBuilder v9_2 = new StringBuilder();
                    v9_2.append("图片消息无图片数据未进入上传，清空content: svrid=");
                    v9_2.append(v3_10);
                    v9_2.append(", type=");
                    v9_2.append(v4_1);
                    v9_2.append(", talker=");
                    v9_2.append(v5_2);
                    v9_2.append(", imagePath=");
                    v9_2.append(v6_3);
                    v9_2.append(", imageBase=");
                    v9_2.append(v7_3);
                    v9_2.append(", 原contentLen=");
                    v9_2.append(v8_5);
                    com.yunke.util.j.a(v2_13, v9_2.toString());
                    v1_11.Q("");
                } else {
                    v0_1.add(v1_11);
                }
            }
        }
        if (!v0_1.isEmpty()) {
            kotlin.Unit v12_1 = this.a;
            kotlinx.coroutines.Deferred v1_0 = v0_1.size();
            String v2_1 = new StringBuilder();
            v2_1.append("并行上传图片: ");
            v2_1.append(v1_0);
            v2_1.append(" 张");
            com.yunke.util.j.a(v12_1, v2_1.toString());
            kotlin.Unit v12_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_1, 10));
            java.util.Iterator v0_2 = v0_1.iterator();
            while (v0_2.hasNext()) {
                v12_3.add(kotlinx.coroutines.BuildersKt.async$default(this.d, 0, 0, new com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadAllImages$2$1(this, ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) v0_2.next()), 0), 3, 0));
            }
            kotlin.Unit v12_5 = kotlinx.coroutines.AwaitKt.awaitAll(v12_3, p13);
            if (v12_5 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return kotlin.Unit.INSTANCE;
            } else {
                return v12_5;
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private final Object w(com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadFile$2(p4, this, 0), p5);
    }

    private final Object x(com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadImage$2(p4, this, 0), p5);
    }

    public final Object m(java.util.Map p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor v0_2;
        if (!(p6 instanceof com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$process$1)) {
            v0_2 = new com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$process$1(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$process$1) p6);
            String v1_2 = ((com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$process$1) p6).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$process$1) p6).e = (v1_2 - -2147483648);
            }
        }
        Exception v6_1 = v0_2.c;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageQueue v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            Exception v6_3 = kotlin.collections.CollectionsKt.flatten(p5.values());
            try {
                v0_2.a = this;
                v0_2.b = v6_3;
                v0_2.e = 1;
            } catch (java.util.Iterator v5_2) {
                Exception v6_4 = v5_2;
                java.util.Iterator v5_3 = v6_3;
                com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor v0_4 = this;
                java.util.Iterator v5_7 = v5_3.iterator();
            }
            if (this.n(p5, v6_3, v0_2) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v5_3 = ((java.util.List) v0_2.b);
                v0_4 = ((com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor) v0_2.a);
                try {
                    kotlin.ResultKt.throwOnFailure(v6_1);
                } catch (Exception v6_4) {
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final synthetic Object o(String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "path");
        kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(4, "T");
        return this.p(p4, p3, Object);
    }

    public final Object p(String p6, String p7, Class p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "path");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "type");
        Boolean v1_11 = new java.io.File(p6);
        if ((v1_11.exists()) && (v1_11.canRead())) {
            try {
                boolean v6_10 = android.util.Xml.newPullParser();
                java.io.FileInputStream v2_3 = new java.io.FileInputStream(v1_11);
            } catch (boolean v6_6) {
                String v8_7 = this.a;
                boolean v6_7 = v6_6.getMessage();
                int v0_6 = new StringBuilder();
                v0_6.append("WxPref 读取失败: key=");
                v0_6.append(p7);
                v0_6.append(", ");
                v0_6.append(v6_7);
                com.yunke.util.j.c(v8_7, v0_6.toString());
                return 0;
            }
            v6_10.setInput(v2_3, "UTF-8");
            Boolean v1_4 = v6_10.getEventType();
            while (v1_4 != 1) {
                if ((v1_4 != 2) || (!kotlin.jvm.internal.Intrinsics.areEqual(v6_10.getAttributeValue(0, "name"), p7))) {
                    v1_4 = v6_10.next();
                } else {
                    Boolean v1_1 = v6_10.getAttributeValue(0, "value");
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p8, String)) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p8, Boolean.TYPE)) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p8, Integer.TYPE)) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(p8, Long.TYPE)) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p8, Float.TYPE)) {
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p8, Double.TYPE)) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p8, java.util.Set)) {
                                                if (v1_1 == null) {
                                                    v1_1 = 0;
                                                }
                                                kotlin.io.CloseableKt.closeFinally(v2_3, 0);
                                                return v1_1;
                                            } else {
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_10, "parser");
                                                v1_1 = this.r(v6_10);
                                            }
                                        } else {
                                            if (v1_1 != null) {
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "value");
                                                v1_1 = kotlin.text.StringsKt.toDoubleOrNull(v1_1);
                                            }
                                        }
                                    } else {
                                        if (v1_1 != null) {
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "value");
                                            v1_1 = kotlin.text.StringsKt.toFloatOrNull(v1_1);
                                        }
                                    }
                                } else {
                                    if (v1_1 != null) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "value");
                                        v1_1 = kotlin.text.StringsKt.toLongOrNull(v1_1);
                                    }
                                }
                            } else {
                                if (v1_1 != null) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "value");
                                    v1_1 = kotlin.text.StringsKt.toIntOrNull(v1_1);
                                }
                            }
                        } else {
                            boolean v6_13;
                            if (v1_1 == null) {
                                v6_13 = 0;
                            } else {
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "value");
                                boolean v6_12 = kotlin.text.StringsKt.trim(v1_1).toString();
                                if (!v6_12) {
                                } else {
                                    v6_13 = v6_12.toLowerCase(java.util.Locale.ROOT);
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_13, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                }
                            }
                            if (v6_13) {
                                String v8_1 = v6_13.hashCode();
                                if (v8_1 == 48) {
                                    if (!v6_13.equals("0")) {
                                        v1_1 = 0;
                                    }
                                } else {
                                    if (v8_1 == 49) {
                                        if (!v6_13.equals("1")) {
                                        }
                                    } else {
                                        if (v8_1 == 3569038) {
                                            if (!v6_13.equals("true")) {
                                            }
                                        } else {
                                            if (v8_1 == 97196323) {
                                                if (!v6_13.equals("false")) {
                                                }
                                            } else {
                                            }
                                            v1_1 = Boolean.FALSE;
                                        }
                                    }
                                    v1_1 = Boolean.TRUE;
                                }
                            }
                        }
                    } else {
                        if (v1_1 == null) {
                            v1_1 = v6_10.nextText();
                        }
                    }
                }
            }
            kotlin.io.CloseableKt.closeFinally(v2_3, 0);
            return 0;
        } else {
            String v7_2 = this.a;
            String v8_9 = new StringBuilder();
            v8_9.append("WxPref 文件不存在或不可读: ");
            v8_9.append(p6);
            com.yunke.util.j.c(v7_2, v8_9.toString());
            return 0;
        }
    }

    public final com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage t(com.yunke.helper.ui.wxMessageReceiver.WxMessage p35)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "msg");
        if ((p35.N().length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(p35.N(), "weixin"))) {
            if (p35.Q().length() != 0) {
                boolean v1_34;
                boolean v1_33 = kotlin.text.StringsKt.toIntOrNull(p35.P());
                int v4_1 = 1;
                if (!v1_33) {
                    v1_34 = 1;
                } else {
                    v1_34 = v1_33.intValue();
                }
                String v5_1 = kotlin.jvm.internal.Intrinsics.areEqual(p35.X(), "1");
                long v7_3 = com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageTypeSets.a;
                if ((!v7_3.c().contains(Integer.valueOf(v1_34))) && ((v5_1 == null) || (v1_34 != 43))) {
                    String v2_1 = this.a;
                    int v4_3 = new StringBuilder();
                    v4_3.append("当前消息类型不支持，过滤---");
                    v4_3.append(v1_34);
                    com.yunke.util.j.a(v2_1, v4_3.toString());
                    return 0;
                } else {
                    if ((v5_1 != null) || (p35.B().length() != 0)) {
                        if ((v1_34 != 49) || ((p35.U()) && ((p35.E().length() != 0) && (new java.io.File(p35.E()).exists())))) {
                            boolean v3_7 = 0;
                        } else {
                            v3_7 = 1;
                        }
                        if (v3_7) {
                            String v8_7 = this.a;
                            String v9_3 = p35.M();
                            com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage v10_3 = p35.D();
                            String v11_2 = p35.E();
                            String v12_4 = new StringBuilder();
                            v12_4.append("文件跳过上传(未下载/路径为空/文件不存在): svrid=");
                            v12_4.append(v9_3);
                            v12_4.append(", fileName=");
                            v12_4.append(v10_3);
                            v12_4.append(", path=");
                            v12_4.append(v11_2);
                            com.yunke.util.j.a(v8_7, v12_4.toString());
                        }
                        boolean v1_5;
                        String v8_0 = p35.B();
                        String v9_1 = "";
                        if ((v5_1 == null) || ((v1_34 == 1) || (v7_3.d().contains(Integer.valueOf(v1_34))))) {
                            if (!v3_7) {
                                if ((!p35.T()) || (v5_1 != null)) {
                                    v1_5 = kotlin.TuplesKt.to("", v8_0);
                                } else {
                                    v1_5 = this.s(v8_0, p35.K());
                                }
                            } else {
                                v1_5 = kotlin.TuplesKt.to("", "");
                            }
                        } else {
                            v1_5 = kotlin.TuplesKt.to("", "");
                        }
                        long v7_2;
                        String v20_1 = ((String) v1_5.component1());
                        String v15_1 = ((String) v1_5.component2());
                        boolean v1_10 = kotlin.text.StringsKt.toLongOrNull(p35.C());
                        if (!v1_10) {
                            v7_2 = System.currentTimeMillis();
                        } else {
                            v7_2 = v1_10.longValue();
                        }
                        if ((p35.M().length() <= 0) || (kotlin.jvm.internal.Intrinsics.areEqual(p35.M(), "0"))) {
                            boolean v1_15 = p35.Q();
                            String v11_0 = p35.N();
                            String v12_1 = new StringBuilder();
                            v12_1.append(v1_15);
                            v12_1.append("_");
                            v12_1.append(v11_0);
                            v12_1.append("_");
                            v12_1.append(v7_2);
                            boolean v1_18 = v12_1.toString();
                        } else {
                            v1_18 = p35.M();
                        }
                        String v13_0;
                        String v31 = v1_18;
                        String v11_1 = p35.M();
                        String v12_2 = p35.Q();
                        if ((!p35.W()) || (p35.J() == null)) {
                            v13_0 = "";
                        } else {
                            v13_0 = p35.J().s();
                        }
                        String v18;
                        boolean v1_24 = p35.K();
                        if (v1_24) {
                            v18 = v1_24;
                        } else {
                            v18 = "";
                        }
                        String v19;
                        boolean v1_25 = p35.O();
                        if (v1_25) {
                            v19 = v1_25;
                        } else {
                            v19 = "";
                        }
                        String v22;
                        String v14 = p35.N();
                        String v21 = p35.P();
                        if (v5_1 == null) {
                            v22 = p35.F();
                        } else {
                            v22 = "";
                        }
                        String v23;
                        if (v5_1 == null) {
                            v23 = p35.G();
                        } else {
                            v23 = "";
                        }
                        String v24;
                        if (v5_1 == null) {
                            v24 = p35.I();
                        } else {
                            v24 = "";
                        }
                        if ((v5_1 == null) && (!v3_7)) {
                            v9_1 = p35.E();
                        }
                        String v25 = v9_1;
                        String v26 = p35.D();
                        if (p35.T()) {
                            v4_1 = 2;
                        }
                        if ((v5_1 != null) || ((!p35.S()) || (p35.R()))) {
                            String v29 = "0";
                        } else {
                            v29 = "1";
                        }
                        String v30;
                        if (v5_1 == null) {
                            v30 = "0";
                        } else {
                            v30 = "1";
                        }
                        return new com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage(v11_1, v12_2, v13_0, v14, v15_1, v7_2, v18, v19, v20_1, v21, v22, v23, v24, v25, v26, 0, v4_1, v29, v30, v31, 32768, 0);
                    } else {
                        return 0;
                    }
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }
}
