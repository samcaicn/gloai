package com.yunke.rpa.business.interaction.msgparser;
public final class f extends com.yunke.rpa.business.interaction.msgparser.a {
    public final String c;
    public final java.util.ArrayList d;

    public f(long p2, com.yunke.rpa.data.d p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "livingDataRepository");
        super(p2, p4);
        super.c = p5;
        super.d = new java.util.ArrayList();
        return;
    }

    public final Object a(okio.ByteString p24, kotlin.coroutines.jvm.internal.ContinuationImpl p25)
    {
        Object v2_1;
        String v1_0 = this;
        if (!(p25 instanceof com.yunke.rpa.business.interaction.msgparser.KSWssMessageParser$parse$1)) {
            v2_1 = new com.yunke.rpa.business.interaction.msgparser.KSWssMessageParser$parse$1(this, p25);
        } else {
            v2_1 = ((com.yunke.rpa.business.interaction.msgparser.KSWssMessageParser$parse$1) p25);
            com.yunke.rpa.model.db.BarrageEntity v3_4 = ((com.yunke.rpa.business.interaction.msgparser.KSWssMessageParser$parse$1) p25).label;
            if ((v3_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.msgparser.KSWssMessageParser$parse$1) p25).label = (v3_4 - -2147483648);
            }
        }
        boolean v0_4;
        com.yunke.rpa.model.db.BarrageEntity v3_2;
        boolean v0_1 = v2_1.result;
        com.yunke.rpa.model.db.BarrageEntity v3_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.data.d v4_16 = v2_1.label;
        if (v4_16 == null) {
            kotlin.e.b(v0_1);
            try {
                boolean v0_9 = AiobsBarrageIdea.Platform.Kwai.Webview.Protobuf.Kwai$Kuaishou$SocketMessage.parseFrom(p24.toByteArray());
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_9);
                com.yunke.rpa.data.d v4_17 = timber.log.Timber.a;
                kotlin.jvm.internal.Ref$ObjectRef v6_0 = v0_9.getPayloadType();
                com.yunke.rpa.model.db.BarrageEntity v7_5 = new StringBuilder();
                v7_5.append("PayloadType:");
                v7_5.append(v6_0);
                long v8_3 = new Object[0];
                v4_17.a(v7_5.toString(), v8_3);
            } catch (boolean v0_10) {
                timber.log.Timber.a.s(v0_10);
                return this.d;
            }
            if (v0_9.getPayloadType() == AiobsBarrageIdea.Platform.Kwai.Webview.Protobuf.Kwai$Kuaishou$PayloadType.SC_FEED_PUSH) {
                kotlin.jvm.internal.Ref$ObjectRef v6_4 = new kotlin.jvm.internal.Ref$ObjectRef();
                try {
                    boolean v0_13 = AiobsBarrageIdea.Platform.Kwai.Webview.Protobuf.Kwai$Kuaishou$SCWebFeedPush.parseFrom(v0_9.getPayload());
                    v6_4.element = v0_13;
                } catch (boolean v0_15) {
                    timber.log.Timber.a.s(v0_15);
                    return this.d;
                }
                if (v0_13.hasCommentFeeds()) {
                    v0_4 = kotlin.jvm.internal.Intrinsics.areEqual(((AiobsBarrageIdea.Platform.Kwai.Webview.Protobuf.Kwai$Kuaishou$SCWebFeedPush) v6_4.element).getCommentFeeds().getUser().getPrincipalId(), this.c);
                    long v8_10 = ((AiobsBarrageIdea.Platform.Kwai.Webview.Protobuf.Kwai$Kuaishou$SCWebFeedPush) v6_4.element).getCommentFeeds().getUser().getUserName();
                    String v9_3 = ((AiobsBarrageIdea.Platform.Kwai.Webview.Protobuf.Kwai$Kuaishou$SCWebFeedPush) v6_4.element).getCommentFeeds().getContent();
                    long v10_2 = new StringBuilder();
                    v10_2.append("弹幕 昵称=");
                    v10_2.append(v8_10);
                    v10_2.append(",内容=");
                    v10_2.append(v9_3);
                    v10_2.append(", msgType = ");
                    v10_2.append(v0_4);
                    com.yunke.rpa.model.db.BarrageEntity v7_0 = new Object[0];
                    v4_17.a(v10_2.toString(), v7_0);
                    com.yunke.base.utils.g.b(new com.yunke.rpa.business.interaction.msgparser.KSWssMessageParser$parse$2(v6_4));
                    long v10_0 = this.a;
                    String v12 = ((AiobsBarrageIdea.Platform.Kwai.Webview.Protobuf.Kwai$Kuaishou$SCWebFeedPush) v6_4.element).getCommentFeeds().getUser().getUserName();
                    com.yunke.rpa.data.d v4_10 = ((AiobsBarrageIdea.Platform.Kwai.Webview.Protobuf.Kwai$Kuaishou$SCWebFeedPush) v6_4.element).getCommentFeeds().getUser().getPrincipalId();
                    if (v4_10.length() == 0) {
                        v4_10 = java.util.UUID.randomUUID().toString();
                    }
                    String v13 = v4_10;
                    String v15 = ((AiobsBarrageIdea.Platform.Kwai.Webview.Protobuf.Kwai$Kuaishou$SCWebFeedPush) v6_4.element).getCommentFeeds().getContent();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v12);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v15);
                    com.yunke.rpa.model.db.BarrageEntity v7_3 = new com.yunke.rpa.model.db.BarrageEntity(0, v10_0, v12, v13, 0, v15, 0, 0, 0, d4.a.c(v0_4), 0, 1473, 0);
                    com.yunke.rpa.data.d v4_15 = this.b;
                    v2_1.L$0 = this;
                    v2_1.L$1 = v7_3;
                    v2_1.I$0 = v0_4;
                    v2_1.label = 1;
                    if (v4_15.d(v7_3, v2_1) != v3_1) {
                        v3_2 = v7_3;
                        if (v0_4 != 1) {
                            return kotlin.collections.o.o(new Object[] {v3_2}));
                        } else {
                            return v1_0.d;
                        }
                    } else {
                        return v3_1;
                    }
                }
            }
            return this.d;
        } else {
            if (v4_16 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                String v1_2 = v2_1.I$0;
                v3_2 = ((com.yunke.rpa.model.db.BarrageEntity) v2_1.L$1);
                Object v2_4 = ((com.yunke.rpa.business.interaction.msgparser.f) v2_1.L$0);
                kotlin.e.b(v0_1);
                v0_4 = v1_2;
                v1_0 = v2_4;
            }
        }
    }
}
