package com.yunke.rpa.business.newinteraction.producer.old;
public final class g {
    public final com.yunke.rpa.business.newinteraction.producer.old.f a;
    public final com.yunke.api.live.model.LiveInfo b;
    public final kotlin.c c;
    public final java.util.concurrent.atomic.AtomicBoolean d;

    public g(com.yunke.rpa.business.newinteraction.producer.old.f p2, com.yunke.api.live.model.LiveInfo p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "interactionProducer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "liveInfo");
        this.a = p2;
        this.b = p3;
        this.c = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, com.yunke.rpa.business.newinteraction.producer.old.OldRemoteServerProducer$roomInfoRepository$2.INSTANCE);
        this.d = new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    public final void a(com.yunke.rpa.model.TopPriorityInfo p32)
    {
        com.yunke.rpa.business.newinteraction.model.InteractionTask v1_0 = timber.log.Timber.a;
        Object[] v2_17 = new StringBuilder();
        v2_17.append("processRemoteTask: ");
        v2_17.append(p32);
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType v5_0 = new Object[0];
        v1_0.a(v2_17.toString(), v5_0);
        Object[] v2_3 = p32.getContents();
        if (v2_3 != null) {
            Object[] v2_7 = ((com.yunke.rpa.model.ReplyContents) kotlin.collections.CollectionsKt___CollectionsKt.d0(v2_3));
            if (v2_7 != null) {
                int v7_1 = v2_7.getContent();
                if (v7_1.length() != 0) {
                    com.yunke.rpa.business.newinteraction.model.RPAInteractionType v5_7 = p32.getReplyType();
                    com.yunke.rpa.business.newinteraction.model.AudioData v6_13 = v2_7.getType();
                    long v8_9 = new StringBuilder();
                    v8_9.append("processRemoteTask: replyType=");
                    v8_9.append(v5_7);
                    v8_9.append(", contentType=");
                    v8_9.append(v6_13);
                    v8_9.append(", content=");
                    v8_9.append(v7_1);
                    com.yunke.rpa.business.newinteraction.model.AudioData v6_22 = new Object[0];
                    v1_0.a(v8_9.toString(), v6_22);
                    com.yunke.rpa.business.newinteraction.model.RPAInteractionType v5_18 = p32.getReplyType();
                    if ((v5_18 == null) || (v5_18.intValue() != 1)) {
                        if ((v5_18 == null) || (v5_18.intValue() != 2)) {
                            if ((v5_18 == null) || (v5_18.intValue() != 3)) {
                                if ((v5_18 == null) || (v5_18.intValue() != 4)) {
                                    if ((v5_18 != null) && (v5_18.intValue() == 5)) {
                                        Object[] v2_23 = v2_7.getType();
                                        if ((v2_23 == null) || (v2_23.intValue() != 1)) {
                                            if ((v2_23 != null) && (v2_23.intValue() == 2)) {
                                                long v8_16 = i.c.a(v7_1);
                                                if (v8_16 != 0) {
                                                    com.yunke.rpa.business.newinteraction.model.InteractionTask v1_19 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.USER_ACTION, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.NONE, 0, (System.currentTimeMillis() + ((long) 120000)), 0, 0, new com.yunke.rpa.business.newinteraction.model.AudioData(v7_1, v8_16, p32.getId(), 0, 8, 0), 105, 0);
                                                    com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v0_29 = this.a;
                                                    v0_29.getClass();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_19, "interactionTask");
                                                    v0_29.c.offer(v1_19);
                                                } else {
                                                    com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v0_32 = new StringBuilder();
                                                    v0_32.append("时长获取失败，可能文件不存在：");
                                                    v0_32.append(v7_1);
                                                    Object[] v2_26 = new Object[0];
                                                    v1_0.r(v0_32.toString(), v2_26);
                                                    return;
                                                }
                                            }
                                        } else {
                                            com.yunke.rpa.business.newinteraction.model.InteractionTask v1_17 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.USER_ACTION, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.NONE, 0, (System.currentTimeMillis() + ((long) 120000)), 0, 0, new com.yunke.rpa.business.newinteraction.model.CommentData(v7_1, p32.getNickName(), p32.getId(), 0, 0, 0, 56, 0), 105, 0);
                                            com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v0_27 = this.a;
                                            v0_27.getClass();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_17, "interactionTask");
                                            v0_27.b.offer(v1_17);
                                            return;
                                        }
                                    }
                                } else {
                                    Object[] v2_19 = v2_7.getType();
                                    if ((v2_19 == null) || (v2_19.intValue() != 1)) {
                                        if ((v2_19 != null) && (v2_19.intValue() == 2)) {
                                            long v8_13 = i.c.a(v7_1);
                                            if (v8_13 != 0) {
                                                com.yunke.rpa.business.newinteraction.model.InteractionTask v1_14 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.TIMED_INTERACT, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.TIMED_INTERACT_BY_USER_SET, 0, (System.currentTimeMillis() + ((long) 120000)), 0, 0, new com.yunke.rpa.business.newinteraction.model.AudioData(v7_1, v8_13, p32.getId(), 0, 8, 0), 73, 0);
                                                com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v0_22 = this.a;
                                                v0_22.getClass();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_14, "interactionTask");
                                                v0_22.c.offer(v1_14);
                                                return;
                                            } else {
                                                com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v0_25 = new StringBuilder();
                                                v0_25.append("时长获取失败，可能文件不存在：");
                                                v0_25.append(v7_1);
                                                Object[] v2_22 = new Object[0];
                                                v1_0.r(v0_25.toString(), v2_22);
                                                return;
                                            }
                                        }
                                    } else {
                                        com.yunke.rpa.business.newinteraction.model.InteractionTask v1_12 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.TIMED_INTERACT, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.TIMED_INTERACT_BY_USER_SET, 0, (System.currentTimeMillis() + ((long) 120000)), 0, 0, new com.yunke.rpa.business.newinteraction.model.CommentData(v7_1, p32.getNickName(), p32.getId(), 0, 0, 0, 24, 0), 73, 0);
                                        com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v0_20 = this.a;
                                        v0_20.getClass();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_12, "interactionTask");
                                        v0_20.b.offer(v1_12);
                                        return;
                                    }
                                }
                            } else {
                                Object[] v2_13 = v2_7.getType();
                                if ((v2_13 == null) || (v2_13.intValue() != 1)) {
                                    if ((v2_13 != null) && (v2_13.intValue() == 2)) {
                                        long v8_7 = i.c.a(v7_1);
                                        if (v8_7 != 0) {
                                            com.yunke.rpa.business.newinteraction.model.InteractionTask v16_6 = new com.yunke.rpa.business.newinteraction.model.AudioData;
                                            v16_6(v7_1, v8_7, p32.getId(), 0, 8, 0);
                                            com.yunke.rpa.business.newinteraction.model.AudioData v6_17 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.COMMENT, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.COMMENT_NOT_MATCH, 0, (System.currentTimeMillis() + ((long) 180000)), 0, 0, v16_6, 105, 0);
                                            com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v0_15 = this.a;
                                            v0_15.getClass();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v6_17, "interactionTask");
                                            v0_15.c.offer(v6_17);
                                            return;
                                        } else {
                                            com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v0_18 = new StringBuilder();
                                            v0_18.append("时长获取失败，可能文件不存在：");
                                            v0_18.append(v7_1);
                                            Object[] v2_18 = new Object[0];
                                            v1_0.r(v0_18.toString(), v2_18);
                                            return;
                                        }
                                    }
                                } else {
                                    com.yunke.rpa.business.newinteraction.model.InteractionTask v1_8 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.COMMENT, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.COMMENT_NOT_MATCH, 0, (System.currentTimeMillis() + ((long) 180000)), 0, 0, new com.yunke.rpa.business.newinteraction.model.CommentData(v7_1, p32.getNickName(), p32.getId(), 0, 0, 0, 56, 0), 105, 0);
                                    com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v0_13 = this.a;
                                    v0_13.getClass();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_8, "interactionTask");
                                    v0_13.b.offer(v1_8);
                                    return;
                                }
                            }
                        } else {
                            Object[] v2_5 = v2_7.getType();
                            if ((v2_5 == null) || (v2_5.intValue() != 1)) {
                                if ((v2_5 != null) && (v2_5.intValue() == 2)) {
                                    long v8_4 = i.c.a(v7_1);
                                    if (v8_4 != 0) {
                                        com.yunke.rpa.business.newinteraction.model.InteractionTask v16_3 = new com.yunke.rpa.business.newinteraction.model.AudioData;
                                        v16_3(v7_1, v8_4, p32.getId(), 0, 8, 0);
                                        com.yunke.rpa.business.newinteraction.model.AudioData v6_9 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.COMMENT, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.COMMENT_MATCH, 0, (System.currentTimeMillis() + ((long) 180000)), 0, 0, v16_3, 105, 0);
                                        com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v0_8 = this.a;
                                        v0_8.getClass();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v6_9, "interactionTask");
                                        v0_8.c.offer(v6_9);
                                        return;
                                    } else {
                                        com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v0_11 = new StringBuilder();
                                        v0_11.append("时长获取失败，可能文件不存在：");
                                        v0_11.append(v7_1);
                                        Object[] v2_12 = new Object[0];
                                        v1_0.r(v0_11.toString(), v2_12);
                                        return;
                                    }
                                }
                            } else {
                                com.yunke.rpa.business.newinteraction.model.InteractionTask v1_4 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.COMMENT, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.COMMENT_MATCH, 0, (System.currentTimeMillis() + ((long) 180000)), 0, 0, new com.yunke.rpa.business.newinteraction.model.CommentData(v7_1, p32.getNickName(), p32.getId(), 0, 0, 0, 56, 0), 105, 0);
                                com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v0_6 = this.a;
                                v0_6.getClass();
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_4, "interactionTask");
                                v0_6.b.offer(v1_4);
                                return;
                            }
                        }
                    } else {
                        Object[] v2_27 = v2_7.getType();
                        if ((v2_27 == null) || (v2_27.intValue() != 1)) {
                            if ((v2_27 != null) && (v2_27.intValue() == 2)) {
                                long v8_0 = i.c.a(v7_1);
                                if (v8_0 != 0) {
                                    com.yunke.rpa.business.newinteraction.model.InteractionTask v16_0 = new com.yunke.rpa.business.newinteraction.model.AudioData;
                                    v16_0(v7_1, v8_0, p32.getId(), 0, 8, 0);
                                    com.yunke.rpa.business.newinteraction.model.AudioData v6_3 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.MANUAL_REPLY, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.NONE, 0, (System.currentTimeMillis() + ((long) 180000)), 0, 0, v16_0, 105, 0);
                                    com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v0_1 = this.a;
                                    v0_1.getClass();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v6_3, "interactionTask");
                                    v0_1.c.offer(v6_3);
                                    return;
                                } else {
                                    com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v0_4 = new StringBuilder();
                                    v0_4.append("时长获取失败，可能文件不存在：");
                                    v0_4.append(v7_1);
                                    Object[] v2_4 = new Object[0];
                                    v1_0.r(v0_4.toString(), v2_4);
                                    return;
                                }
                                com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v0_35 = new Object[0];
                                v1_0.r("无回复内容", v0_35);
                                return;
                            }
                        } else {
                            com.yunke.rpa.business.newinteraction.model.InteractionTask v1_22 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.MANUAL_REPLY, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.NONE, 0, (System.currentTimeMillis() + ((long) 180000)), 0, 0, new com.yunke.rpa.business.newinteraction.model.CommentData(v7_1, p32.getNickName(), p32.getId(), 0, 0, 0, 56, 0), 105, 0);
                            com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v0_36 = this.a;
                            v0_36.getClass();
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_22, "interactionTask");
                            v0_36.b.offer(v1_22);
                            return;
                        }
                    }
                    return;
                } else {
                    com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v0_34 = new Object[0];
                    v1_0.r("无回复内容", v0_34);
                    return;
                }
            }
        }
        v0_35 = new Object[0];
        v1_0.r("无回复内容", v0_35);
        return;
    }
}
