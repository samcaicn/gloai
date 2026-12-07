package com.yunke.live.interaction;
public final class EnhancedUserActionReplyHandler {
    public static final com.yunke.live.interaction.EnhancedUserActionReplyHandler$Companion Companion;
    public static final java.util.Map G;
    public final java.util.List A;
    public final java.util.List B;
    public final java.util.List C;
    public final java.util.List D;
    public final java.util.List E;
    public final java.util.List F;
    public final com.yunke.api.live.model.LiveInfo a;
    public final j4.l b;
    public final j4.l c;
    public final j4.a d;
    public final com.yunke.live.interaction.LiveMetricsTracker e;
    public final com.yunke.rpa.business.newinteraction.producer.d f;
    public final kotlinx.coroutines.m0 g;
    public final java.util.concurrent.ConcurrentLinkedQueue h;
    public final java.util.concurrent.ConcurrentLinkedQueue i;
    public final java.util.concurrent.ConcurrentLinkedQueue j;
    public final java.util.concurrent.atomic.AtomicInteger k;
    public final java.util.concurrent.atomic.AtomicInteger l;
    public final java.util.concurrent.atomic.AtomicInteger m;
    public final java.util.concurrent.atomic.AtomicInteger n;
    public kotlinx.coroutines.u1 o;
    public kotlinx.coroutines.u1 p;
    public kotlinx.coroutines.u1 q;
    public kotlinx.coroutines.u1 r;
    public final kotlinx.coroutines.channels.h s;
    public final kotlinx.coroutines.channels.h t;
    public final kotlinx.coroutines.channels.h u;
    public final android.content.res.Resources v;
    public final String w;
    public final java.util.List x;
    public final java.util.List y;
    public final java.util.List z;

    static EnhancedUserActionReplyHandler()
    {
        com.yunke.live.interaction.EnhancedUserActionReplyHandler.Companion = new com.yunke.live.interaction.EnhancedUserActionReplyHandler$Companion(0);
        com.yunke.live.interaction.EnhancedUserActionReplyHandler.G = kotlin.collections.e0.j(new kotlin.Pair[] {kotlin.f.a(com.yunke.live.interaction.PopularityLevel.COLD, Double.valueOf(4594572339843380019)), kotlin.f.a(com.yunke.live.interaction.PopularityLevel.LOW, Double.valueOf(4599075939470750515)), kotlin.f.a(com.yunke.live.interaction.PopularityLevel.MEDIUM, Double.valueOf(4602678819172646912)), kotlin.f.a(com.yunke.live.interaction.PopularityLevel.HIGH, Double.valueOf(4604930618986332160))}));
        return;
    }

    public EnhancedUserActionReplyHandler(com.yunke.api.live.model.LiveInfo p2, j4.l p3, j4.l p4, j4.a p5, com.yunke.live.interaction.LiveMetricsTracker p6, com.yunke.rpa.business.newinteraction.producer.d p7, kotlinx.coroutines.m0 p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onAddRpaTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onAddAudioTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "getRpaQueueSize");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "metricsTracker");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "scope");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = new java.util.concurrent.ConcurrentLinkedQueue();
        this.i = new java.util.concurrent.ConcurrentLinkedQueue();
        this.j = new java.util.concurrent.ConcurrentLinkedQueue();
        this.k = new java.util.concurrent.atomic.AtomicInteger(0);
        this.l = new java.util.concurrent.atomic.AtomicInteger(0);
        this.m = new java.util.concurrent.atomic.AtomicInteger(0);
        this.n = new java.util.concurrent.atomic.AtomicInteger(0);
        this.s = kotlinx.coroutines.channels.j.b(-1, 0, 0, 6, 0);
        this.t = kotlinx.coroutines.channels.j.b(-1, 0, 0, 6, 0);
        this.u = kotlinx.coroutines.channels.j.b(-1, 0, 0, 6, 0);
        java.util.List v2_21 = com.yunke.base.YKAppContext.Companion.getContext().getResources();
        this.v = v2_21;
        int v3_15 = v2_21.getString(com.yunke.live.R$string.reply_name_separator);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_15, "getString(...)");
        this.w = v3_15;
        int v3_17 = v2_21.getStringArray(com.yunke.live.R$array.reply_welcome_single);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_17, "getStringArray(...)");
        this.x = kotlin.collections.i.X(v3_17);
        int v3_20 = v2_21.getStringArray(com.yunke.live.R$array.reply_welcome_group);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_20, "getStringArray(...)");
        this.y = kotlin.collections.i.X(v3_20);
        int v3_23 = v2_21.getStringArray(com.yunke.live.R$array.reply_welcome_count);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_23, "getStringArray(...)");
        this.z = kotlin.collections.i.X(v3_23);
        int v3_26 = v2_21.getStringArray(com.yunke.live.R$array.reply_like_single);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_26, "getStringArray(...)");
        this.A = kotlin.collections.i.X(v3_26);
        int v3_29 = v2_21.getStringArray(com.yunke.live.R$array.reply_like_group);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_29, "getStringArray(...)");
        this.B = kotlin.collections.i.X(v3_29);
        int v3_3 = v2_21.getStringArray(com.yunke.live.R$array.reply_like_count);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "getStringArray(...)");
        this.C = kotlin.collections.i.X(v3_3);
        int v3_6 = v2_21.getStringArray(com.yunke.live.R$array.reply_follow_single);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "getStringArray(...)");
        this.D = kotlin.collections.i.X(v3_6);
        int v3_9 = v2_21.getStringArray(com.yunke.live.R$array.reply_follow_group);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_9, "getStringArray(...)");
        this.E = kotlin.collections.i.X(v3_9);
        java.util.List v2_1 = v2_21.getStringArray(com.yunke.live.R$array.reply_follow_count);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getStringArray(...)");
        this.F = kotlin.collections.i.X(v2_1);
        return;
    }

    public static final synthetic kotlinx.coroutines.channels.h a(com.yunke.live.interaction.EnhancedUserActionReplyHandler p0)
    {
        return p0.u;
    }

    public static final synthetic java.util.List b(com.yunke.live.interaction.EnhancedUserActionReplyHandler p0)
    {
        return p0.F;
    }

    public static final synthetic java.util.List c(com.yunke.live.interaction.EnhancedUserActionReplyHandler p0)
    {
        return p0.E;
    }

    public static final synthetic com.yunke.live.interaction.b d(com.yunke.live.interaction.EnhancedUserActionReplyHandler p0)
    {
        return p0.w();
    }

    public static final synthetic kotlinx.coroutines.channels.h e(com.yunke.live.interaction.EnhancedUserActionReplyHandler p0)
    {
        return p0.t;
    }

    public static final synthetic java.util.List f(com.yunke.live.interaction.EnhancedUserActionReplyHandler p0)
    {
        return p0.C;
    }

    public static final synthetic java.util.List g(com.yunke.live.interaction.EnhancedUserActionReplyHandler p0)
    {
        return p0.B;
    }

    public static final synthetic java.util.concurrent.ConcurrentLinkedQueue h(com.yunke.live.interaction.EnhancedUserActionReplyHandler p0)
    {
        return p0.h;
    }

    public static final synthetic java.util.concurrent.ConcurrentLinkedQueue i(com.yunke.live.interaction.EnhancedUserActionReplyHandler p0)
    {
        return p0.j;
    }

    public static final synthetic java.util.concurrent.ConcurrentLinkedQueue j(com.yunke.live.interaction.EnhancedUserActionReplyHandler p0)
    {
        return p0.i;
    }

    public static final synthetic kotlinx.coroutines.channels.h k(com.yunke.live.interaction.EnhancedUserActionReplyHandler p0)
    {
        return p0.s;
    }

    public static final synthetic java.util.List l(com.yunke.live.interaction.EnhancedUserActionReplyHandler p0)
    {
        return p0.z;
    }

    public static final synthetic java.util.List m(com.yunke.live.interaction.EnhancedUserActionReplyHandler p0)
    {
        return p0.y;
    }

    public static final synthetic void n(com.yunke.live.interaction.EnhancedUserActionReplyHandler p0)
    {
        p0.A();
        return;
    }

    public static final synthetic void o(com.yunke.live.interaction.EnhancedUserActionReplyHandler p0)
    {
        p0.B();
        return;
    }

    public static final synthetic void p(com.yunke.live.interaction.EnhancedUserActionReplyHandler p0)
    {
        p0.C();
        return;
    }

    public static final synthetic Object q(com.yunke.live.interaction.EnhancedUserActionReplyHandler p0, String p1, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType p2, kotlin.coroutines.c p3)
    {
        return p0.K(p1, p2, p3);
    }

    public static final synthetic Object r(com.yunke.live.interaction.EnhancedUserActionReplyHandler p0, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType p1, String p2, kotlin.coroutines.c p3)
    {
        return p0.M(p1, p2, p3);
    }

    public static final synthetic Object s(com.yunke.live.interaction.EnhancedUserActionReplyHandler p0, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType p1, String p2, kotlin.coroutines.c p3)
    {
        return p0.W(p1, p2, p3);
    }

    public static final synthetic Object t(com.yunke.live.interaction.EnhancedUserActionReplyHandler p0, String p1, kotlin.coroutines.c p2)
    {
        return p0.X(p1, p2);
    }

    public final void A()
    {
        StringBuilder v3_3 = new Object[0];
        timber.log.Timber.a.v("EnhancedUserActionReplyHandler").a("processPendingAudiences", v3_3);
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        while (!this.h.isEmpty()) {
            int v0_12 = ((com.yunke.rpa.model.db.AudienceEntity) this.h.poll());
            if (v0_12 != 0) {
                v5_1.add(v0_12);
            }
        }
        if (!v5_1.isEmpty()) {
            int v0_4 = this.v();
            int v1_1 = timber.log.Timber.a.v("EnhancedUserActionReplyHandler");
            StringBuilder v3_2 = new StringBuilder();
            v3_2.append("processPendingAudiences level:");
            v3_2.append(v0_4);
            Object[] v2_0 = new Object[0];
            v1_1.a(v3_2.toString(), v2_0);
            if (v5_1.size() > 3) {
                this.P(v5_1.size());
                return;
            } else {
                this.H(kotlin.collections.CollectionsKt___CollectionsKt.k0(v5_1, this.w, 0, 0, 0, 0, com.yunke.live.interaction.EnhancedUserActionReplyHandler$processPendingAudiences$names$1.INSTANCE, 30, 0));
                return;
            }
        } else {
            return;
        }
    }

    public final void B()
    {
        int v0_1 = new java.util.ArrayList();
        while (!this.j.isEmpty()) {
            String v1_8 = ((com.yunke.rpa.model.db.FollowEntity) this.j.poll());
            if (v1_8 != null) {
                v0_1.add(v1_8);
            }
        }
        if (!v0_1.isEmpty()) {
            String v1_0 = timber.log.Timber.a.v("EnhancedUserActionReplyHandler");
            int v2_1 = v0_1.size();
            int v3_1 = new StringBuilder();
            v3_1.append("processPendingFollows: ");
            v3_1.append(v2_1);
            int v4_1 = new Object[0];
            v1_0.a(v3_1.toString(), v4_1);
            if (v0_1.size() != 1) {
                if (v0_1.size() > 3) {
                    this.D(v0_1.size());
                    return;
                } else {
                    this.F(kotlin.collections.CollectionsKt___CollectionsKt.k0(v0_1, this.w, 0, 0, 0, 0, com.yunke.live.interaction.EnhancedUserActionReplyHandler$processPendingFollows$names$1.INSTANCE, 30, 0));
                    return;
                }
            } else {
                this.E(((com.yunke.rpa.model.db.FollowEntity) v0_1.get(0)).getNickname());
                return;
            }
        } else {
            return;
        }
    }

    public final void C()
    {
        int v0_1 = new java.util.ArrayList();
        while (!this.i.isEmpty()) {
            int v1_11 = ((com.yunke.rpa.model.db.LikeEntity) this.i.poll());
            if (v1_11 != 0) {
                v0_1.add(v1_11);
            }
        }
        if (!v0_1.isEmpty()) {
            int v1_0 = timber.log.Timber.a.v("EnhancedUserActionReplyHandler");
            long v2_1 = v0_1.size();
            long v3_1 = new StringBuilder();
            v3_1.append("processPendingLikes: ");
            v3_1.append(v2_1);
            int v9 = 0;
            long v3_2 = new Object[0];
            v1_0.a(v3_1.toString(), v3_2);
            if (v0_1.size() != 1) {
                long v10 = 0;
                if (v0_1.size() > 3) {
                    int v1_4 = v0_1.size();
                    while (v9 < v1_4) {
                        long v2_5 = v0_1.get(v9);
                        v9++;
                        v10 += ((com.yunke.rpa.model.db.LikeEntity) v2_5).getCount();
                    }
                    this.I(v0_1.size(), v10);
                    return;
                } else {
                    int v1_7 = kotlin.collections.CollectionsKt___CollectionsKt.k0(v0_1, this.w, 0, 0, 0, 0, com.yunke.live.interaction.EnhancedUserActionReplyHandler$processPendingLikes$names$1.INSTANCE, 30, 0);
                    long v2_9 = v0_1.size();
                    while (v9 < v2_9) {
                        long v3_4 = v0_1.get(v9);
                        v9++;
                        v10 += ((com.yunke.rpa.model.db.LikeEntity) v3_4).getCount();
                    }
                    this.G(v1_7, v10);
                    return;
                }
            } else {
                this.J(((com.yunke.rpa.model.db.LikeEntity) v0_1.get(0)).getNickname());
                return;
            }
        } else {
            return;
        }
    }

    public final void D(int p7)
    {
        kotlinx.coroutines.g.b(this.g, 0, 0, new com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendFollowCountThanks$1(this, p7, 0), 3, 0);
        return;
    }

    public final void E(String p7)
    {
        kotlinx.coroutines.g.b(this.g, 0, 0, new com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendFollowThanks$1(this, p7, 0), 3, 0);
        return;
    }

    public final void F(String p7)
    {
        kotlinx.coroutines.g.b(this.g, 0, 0, new com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendGroupFollowThanks$1(this, p7, 0), 3, 0);
        return;
    }

    public final void G(String p7, long p8)
    {
        kotlinx.coroutines.g.b(this.g, 0, 0, new com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendGroupLikeThanks$1(this, p7, 0), 3, 0);
        return;
    }

    public final void H(String p7)
    {
        kotlinx.coroutines.g.b(this.g, 0, 0, new com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendGroupWelcome$1(this, p7, 0), 3, 0);
        return;
    }

    public final void I(int p7, long p8)
    {
        kotlinx.coroutines.g.b(this.g, 0, 0, new com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendLikeCountThanks$1(this, p7, 0), 3, 0);
        return;
    }

    public final void J(String p7)
    {
        kotlinx.coroutines.g.b(this.g, 0, 0, new com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendLikeThanks$1(this, p7, 0), 3, 0);
        return;
    }

    public final Object K(String p9, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType p10, kotlin.coroutines.c p11)
    {
        com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendMultiInteraction$1 v0_2;
        if (!(p11 instanceof com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendMultiInteraction$1)) {
            v0_2 = new com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendMultiInteraction$1(this, p11);
        } else {
            v0_2 = ((com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendMultiInteraction$1) p11);
            Object v1_2 = ((com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendMultiInteraction$1) p11).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendMultiInteraction$1) p11).label = (v1_2 - -2147483648);
            }
        }
        kotlin.l v10_1;
        kotlin.l v8_6;
        Object v11_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int[] v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v11_1);
            if (((Number) this.d.invoke()).intValue() <= 10) {
                Object v11_11 = com.yunke.live.interaction.EnhancedUserActionReplyHandler$a.b[com.yunke.live.interaction.InteractionReplyDecider.a.a(this.a.getUserActionReplyVoiceRatio()).ordinal()];
                if (v11_11 == 1) {
                    v0_2.L$0 = 0;
                    v0_2.L$1 = 0;
                    v0_2.L$2 = 0;
                    v0_2.label = 2;
                    if (this.X(p9, v0_2) != v1_1) {
                        return kotlin.l.a;
                    } else {
                        return v1_1;
                    }
                } else {
                    if (v11_11 == 2) {
                        v0_2.L$0 = this;
                        v0_2.L$1 = p9;
                        v0_2.L$2 = p10;
                        v0_2.label = 3;
                        if (this.X(p9, v0_2) != v1_1) {
                            v10_1 = this;
                            v8_6 = p10;
                            v10_1.L(p9, v8_6, "");
                        }
                    } else {
                        if (v11_11 == 3) {
                            this.L(p9, p10, "");
                        }
                    }
                }
            } else {
                v0_2.L$0 = this;
                v0_2.L$1 = p9;
                v0_2.L$2 = p10;
                v0_2.label = 1;
                v11_1 = this.X(p9, v0_2);
                if (v11_1 != v1_1) {
                    if (!((Boolean) v11_1).booleanValue()) {
                    } else {
                        return kotlin.l.a;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p10 = ((com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType) v0_2.L$2);
                p9 = ((String) v0_2.L$1);
                this = ((com.yunke.live.interaction.EnhancedUserActionReplyHandler) v0_2.L$0);
                kotlin.e.b(v11_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.e.b(v11_1);
                    return kotlin.l.a;
                } else {
                    if (v2_0 != 3) {
                        kotlin.l v8_9 = new IllegalStateException;
                        v8_9("call to \'resume\' before \'invoke\' with coroutine");
                        throw v8_9;
                    } else {
                        v8_6 = ((com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType) v0_2.L$2);
                        p9 = ((String) v0_2.L$1);
                        v10_1 = ((com.yunke.live.interaction.EnhancedUserActionReplyHandler) v0_2.L$0);
                        kotlin.e.b(v11_1);
                    }
                }
            }
        }
        return kotlin.l.a;
    }

    public final void L(String p20, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType p21, String p22)
    {
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType v2_3;
        com.yunke.rpa.business.newinteraction.model.InteractionTask v1_0 = p20;
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType v2_10 = this.a.getTaskInfo().getLivePlatform();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v2_10, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v2_10, "livePlatform");
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType v2_1 = i.a.a[v2_10.ordinal()];
        if ((v2_1 == 1) || (v2_1 == 2)) {
            v2_3 = 49;
        } else {
            if ((v2_1 == 3) || (v2_1 == 5)) {
                v2_3 = 39;
            } else {
                v2_3 = 149;
            }
        }
        com.yunke.rpa.business.newinteraction.model.CommentData v4_0;
        if (p22 == null) {
            v4_0 = 0;
        } else {
            v4_0 = p22.length();
        }
        if (v4_0 > null) {
            v4_0 += 2;
        }
        String v5_1 = kotlin.ranges.a.d((v2_3 - v4_0), 0);
        if ((p20.length() + v4_0) > v2_3) {
            v1_0 = kotlin.text.v.d1(p20, v5_1);
        }
        String v5_2 = v1_0;
        com.yunke.rpa.business.newinteraction.model.InteractionTask v1_2 = timber.log.Timber.a.v("EnhancedUserActionReplyHandler");
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType v2_7 = new StringBuilder();
        v2_7.append("互动触发， 公屏回复： ");
        v2_7.append(v5_2);
        long v3_6 = new Object[0];
        v1_2.a(v2_7.toString(), v3_6);
        j4.l v0_1 = this.b;
        int v13_0 = (System.currentTimeMillis() + ((long) 60000));
        com.yunke.rpa.business.newinteraction.model.CommentData v16 = new com.yunke.rpa.business.newinteraction.model.CommentData;
        v16(v5_2, 0, 0, 0, 0, 0, 12, 0);
        v0_1.invoke(new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.USER_ACTION, p21, 0, v13_0, 0, 0, v16, 105, 0));
        return;
    }

    public final Object M(com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType p8, String p9, kotlin.coroutines.c p10)
    {
        com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendSingleInteraction$1 v0_2;
        if (!(p10 instanceof com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendSingleInteraction$1)) {
            v0_2 = new com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendSingleInteraction$1(this, p10);
        } else {
            v0_2 = ((com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendSingleInteraction$1) p10);
            Object v1_2 = ((com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendSingleInteraction$1) p10).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendSingleInteraction$1) p10).label = (v1_2 - -2147483648);
            }
        }
        kotlin.l v9_2;
        kotlin.l v7_6;
        Object v10_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int[] v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v10_1);
            if (((Number) this.d.invoke()).intValue() <= 10) {
                Object v10_11 = com.yunke.live.interaction.EnhancedUserActionReplyHandler$a.b[com.yunke.live.interaction.InteractionReplyDecider.a.a(this.a.getUserActionReplyVoiceRatio()).ordinal()];
                if (v10_11 == 1) {
                    v0_2.L$0 = 0;
                    v0_2.L$1 = 0;
                    v0_2.L$2 = 0;
                    v0_2.label = 2;
                    if (this.W(p8, p9, v0_2) != v1_1) {
                        return kotlin.l.a;
                    } else {
                        return v1_1;
                    }
                } else {
                    if (v10_11 == 2) {
                        v0_2.L$0 = this;
                        v0_2.L$1 = p8;
                        v0_2.L$2 = p9;
                        v0_2.label = 3;
                        if (this.W(p8, p9, v0_2) != v1_1) {
                            v9_2 = this;
                            v7_6 = p9;
                            v9_2.N(p8, v7_6);
                        }
                    } else {
                        if (v10_11 == 3) {
                            this.N(p8, p9);
                        }
                    }
                }
            } else {
                v0_2.L$0 = this;
                v0_2.L$1 = p8;
                v0_2.L$2 = p9;
                v0_2.label = 1;
                v10_1 = this.W(p8, p9, v0_2);
                if (v10_1 != v1_1) {
                    if (!((Boolean) v10_1).booleanValue()) {
                    } else {
                        return kotlin.l.a;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p9 = ((String) v0_2.L$2);
                p8 = ((com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType) v0_2.L$1);
                this = ((com.yunke.live.interaction.EnhancedUserActionReplyHandler) v0_2.L$0);
                kotlin.e.b(v10_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.e.b(v10_1);
                    return kotlin.l.a;
                } else {
                    if (v2_0 != 3) {
                        kotlin.l v7_9 = new IllegalStateException;
                        v7_9("call to \'resume\' before \'invoke\' with coroutine");
                        throw v7_9;
                    } else {
                        v7_6 = ((String) v0_2.L$2);
                        p8 = ((com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType) v0_2.L$1);
                        v9_2 = ((com.yunke.live.interaction.EnhancedUserActionReplyHandler) v0_2.L$0);
                        kotlin.e.b(v10_1);
                    }
                }
            }
        }
        return kotlin.l.a;
    }

    public final void N(com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType p2, String p3)
    {
        String v0_1 = this.u(p2, p3, 1);
        if (v0_1 != null) {
            this.L(v0_1, p2, p3);
            return;
        } else {
            return;
        }
    }

    public final void O(String p7)
    {
        kotlinx.coroutines.g.b(this.g, 0, 0, new com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendWelcome$1(this, p7, 0), 3, 0);
        return;
    }

    public final void P(int p7)
    {
        kotlinx.coroutines.g.b(this.g, 0, 0, new com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendWelcomeCount$1(this, p7, 0), 3, 0);
        return;
    }

    public final boolean Q()
    {
        long v2_1;
        int v4_0 = com.yunke.rpa.business.d.h;
        if (v4_0 == 0) {
            v2_1 = 0;
        } else {
            v2_1 = v4_0.c();
        }
        if ((v2_1 <= 0) || ((System.currentTimeMillis() - v2_1) >= 10000)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void R()
    {
        this.U();
        this.T();
        this.S();
        Object[] v0_2 = new Object[0];
        timber.log.Timber.a.v("EnhancedUserActionReplyHandler").a("开始自动互动处理", v0_2);
        return;
    }

    public final void S()
    {
        this.q = kotlinx.coroutines.g.b(this.g, 0, 0, new com.yunke.live.interaction.EnhancedUserActionReplyHandler$startFollowBroadcastScheduler$1(this, 0), 3, 0);
        return;
    }

    public final void T()
    {
        this.p = kotlinx.coroutines.g.b(this.g, 0, 0, new com.yunke.live.interaction.EnhancedUserActionReplyHandler$startLikeBroadcastScheduler$1(this, 0), 3, 0);
        return;
    }

    public final void U()
    {
        this.o = kotlinx.coroutines.g.b(this.g, 0, 0, new com.yunke.live.interaction.EnhancedUserActionReplyHandler$startWelcomeScheduler$1(this, 0), 3, 0);
        return;
    }

    public final void V()
    {
        Object[] v0_0 = this.o;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        this.o = 0;
        Object[] v0_8 = this.p;
        if (v0_8 != null) {
            kotlinx.coroutines.u1$a.b(v0_8, 0, 1, 0);
        }
        this.p = 0;
        Object[] v0_1 = this.q;
        if (v0_1 != null) {
            kotlinx.coroutines.u1$a.b(v0_1, 0, 1, 0);
        }
        this.q = 0;
        Object[] v0_2 = this.r;
        if (v0_2 != null) {
            kotlinx.coroutines.u1$a.b(v0_2, 0, 1, 0);
        }
        this.r = 0;
        kotlinx.coroutines.channels.r$a.a(this.s, 0, 1, 0);
        kotlinx.coroutines.channels.r$a.a(this.t, 0, 1, 0);
        kotlinx.coroutines.channels.r$a.a(this.u, 0, 1, 0);
        Object[] v0_7 = new Object[0];
        timber.log.Timber.a.v("EnhancedUserActionReplyHandler").a("停止自动互动处理", v0_7);
        return;
    }

    public final Object W(com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType p7, String p8, kotlin.coroutines.c p9)
    {
        com.yunke.live.interaction.EnhancedUserActionReplyHandler$trySendSingleVoiceInteraction$1 v0_2;
        if (!(p9 instanceof com.yunke.live.interaction.EnhancedUserActionReplyHandler$trySendSingleVoiceInteraction$1)) {
            v0_2 = new com.yunke.live.interaction.EnhancedUserActionReplyHandler$trySendSingleVoiceInteraction$1(this, p9);
        } else {
            v0_2 = ((com.yunke.live.interaction.EnhancedUserActionReplyHandler$trySendSingleVoiceInteraction$1) p9);
            Object v1_2 = ((com.yunke.live.interaction.EnhancedUserActionReplyHandler$trySendSingleVoiceInteraction$1) p9).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.interaction.EnhancedUserActionReplyHandler$trySendSingleVoiceInteraction$1) p9).label = (v1_2 - -2147483648);
            }
        }
        Boolean v6_10;
        String v9_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v9_1);
            Object[] v7_1 = this.u(p7, p8, 0);
            if (v7_1 != null) {
                Boolean v6_1 = this.f;
                if (v6_1 == null) {
                    Boolean v6_2 = com.yunke.rpa.business.d.h;
                    if ((v6_2 == null) || (v6_2.d() != 1)) {
                        return d4.a.a(0);
                    } else {
                        Boolean v6_5 = com.yunke.rpa.business.d.h;
                        if (v6_5 != null) {
                            v6_5.h(v7_1, "");
                        }
                        Object[] v7_2 = new Object[0];
                        timber.log.Timber.a.v("EnhancedUserActionReplyHandler").a("互动触发，互动口播：content", v7_2);
                        return d4.a.a(1);
                    }
                } else {
                    v0_2.L$0 = v7_1;
                    v0_2.label = 1;
                    if (v6_1.a(v7_1, v0_2) != v1_1) {
                        v6_10 = v7_1;
                    } else {
                        return v1_1;
                    }
                }
            } else {
                return d4.a.a(0);
            }
        } else {
            if (v2_0 != 1) {
                Boolean v6_12 = new IllegalStateException;
                v6_12("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_12;
            } else {
                v6_10 = ((String) v0_2.L$0);
                kotlin.e.b(v9_1);
            }
        }
        Object[] v7_5 = timber.log.Timber.a.v("EnhancedUserActionReplyHandler");
        String v8_4 = new StringBuilder();
        v8_4.append("互动触发， 数字人口播：");
        v8_4.append(v6_10);
        String v8_5 = new Object[0];
        v7_5.a(v8_4.toString(), v8_5);
        return d4.a.a(1);
    }

    public final Object X(String p7, kotlin.coroutines.c p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.live.interaction.EnhancedUserActionReplyHandler$trySendVoiceInteraction$1)) {
            v0_2 = new com.yunke.live.interaction.EnhancedUserActionReplyHandler$trySendVoiceInteraction$1(this, p8);
        } else {
            v0_2 = ((com.yunke.live.interaction.EnhancedUserActionReplyHandler$trySendVoiceInteraction$1) p8);
            Object v1_2 = ((com.yunke.live.interaction.EnhancedUserActionReplyHandler$trySendVoiceInteraction$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.interaction.EnhancedUserActionReplyHandler$trySendVoiceInteraction$1) p8).label = (v1_2 - -2147483648);
            }
        }
        Object[] v8_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v8_1);
            Boolean v6_1 = this.f;
            if (v6_1 == null) {
                Boolean v6_2 = com.yunke.rpa.business.d.h;
                if ((v6_2 == null) || (v6_2.d() != 1)) {
                    return d4.a.a(0);
                } else {
                    Boolean v6_5 = com.yunke.rpa.business.d.h;
                    if (v6_5 != null) {
                        v6_5.h(p7, "");
                    }
                    Boolean v6_7 = timber.log.Timber.a.v("EnhancedUserActionReplyHandler");
                    Object[] v8_4 = new StringBuilder();
                    v8_4.append("互动触发，互动口播：");
                    v8_4.append(p7);
                    Object[] v8_5 = new Object[0];
                    v6_7.a(v8_4.toString(), v8_5);
                    return d4.a.a(1);
                }
            } else {
                v0_2.L$0 = p7;
                v0_2.label = 1;
                if (v6_1.a(p7, v0_2) == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                Boolean v6_10 = new IllegalStateException;
                v6_10("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_10;
            } else {
                p7 = ((String) v0_2.L$0);
                kotlin.e.b(v8_1);
            }
        }
        Boolean v6_13 = timber.log.Timber.a.v("EnhancedUserActionReplyHandler");
        Object[] v8_7 = new StringBuilder();
        v8_7.append("互动触发， 数字人口播：");
        v8_7.append(p7);
        Object[] v8_8 = new Object[0];
        v6_13.a(v8_7.toString(), v8_8);
        return d4.a.a(1);
    }

    public final String u(com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType p7, String p8, boolean p9)
    {
        if (p9 != null) {
            StringBuilder v9_2 = new StringBuilder();
            v9_2.append("@");
            v9_2.append(p8);
            v9_2.append(" ");
            p8 = v9_2.toString();
        }
        kotlin.random.Random$Default v7_2 = com.yunke.live.interaction.EnhancedUserActionReplyHandler$a.c[p7.ordinal()];
        if (v7_2 == 1) {
            return kotlin.text.t.B(((String) kotlin.collections.CollectionsKt___CollectionsKt.s0(this.D, kotlin.random.Random.Default)), "{username}", p8, 0, 4, 0);
        } else {
            if (v7_2 == 2) {
                return kotlin.text.t.B(((String) kotlin.collections.CollectionsKt___CollectionsKt.s0(this.A, kotlin.random.Random.Default)), "{username}", p8, 0, 4, 0);
            } else {
                if (v7_2 == 3) {
                    return kotlin.text.t.B(((String) kotlin.collections.CollectionsKt___CollectionsKt.s0(this.x, kotlin.random.Random.Default)), "{username}", p8, 0, 4, 0);
                } else {
                    return 0;
                }
            }
        }
    }

    public final com.yunke.live.interaction.PopularityLevel v()
    {
        int v1 = 1;
        int v0_1 = ((com.yunke.live.interaction.MinuteMetrics) kotlin.collections.CollectionsKt___CollectionsKt.d0(this.e.c(1)));
        if (v0_1 == 0) {
            v0_1 = this.e.b();
        }
        com.yunke.live.interaction.PopularityLevel v11_7;
        long v2_0 = v0_1.a();
        if ((0 > v2_0) || (v2_0 >= 6)) {
            if ((6 > v2_0) || (v2_0 >= 21)) {
                if ((21 > v2_0) || (v2_0 >= 51)) {
                    v11_7 = 3;
                } else {
                    v11_7 = 2;
                }
            } else {
                v11_7 = 1;
            }
        } else {
            v11_7 = 0;
        }
        long v2_1 = v0_1.b();
        if ((0 > v2_1) || (v2_1 >= 3)) {
            if ((3 > v2_1) || (v2_1 >= 11)) {
                if ((11 > v2_1) || (v2_1 >= 31)) {
                    v1 = 3;
                } else {
                    v1 = 2;
                }
            }
        } else {
            v1 = 0;
        }
        com.yunke.live.interaction.PopularityLevel v11_8 = (v11_7 + v1);
        if ((v11_8 < null) || (v11_8 >= 2)) {
            if ((2 > v11_8) || (v11_8 >= 4)) {
                if (v11_8 != 4) {
                    return com.yunke.live.interaction.PopularityLevel.HIGH;
                } else {
                    return com.yunke.live.interaction.PopularityLevel.MEDIUM;
                }
            } else {
                return com.yunke.live.interaction.PopularityLevel.LOW;
            }
        } else {
            return com.yunke.live.interaction.PopularityLevel.COLD;
        }
    }

    public final com.yunke.live.interaction.b w()
    {
        kotlin.NoWhenBranchMatchedException v4_7 = com.yunke.live.interaction.EnhancedUserActionReplyHandler$a.a[this.v().ordinal()];
        if (v4_7 == 1) {
            kotlin.NoWhenBranchMatchedException v4_8 = new com.yunke.live.interaction.b;
            v4_8(3000, 3000, 3000, 1);
            return v4_8;
        } else {
            if (v4_7 == 2) {
                kotlin.NoWhenBranchMatchedException v4_2 = new com.yunke.live.interaction.b;
                v4_2(5000, 3000, 3000, 0);
                return v4_2;
            } else {
                if (v4_7 == 3) {
                    kotlin.NoWhenBranchMatchedException v4_3 = new com.yunke.live.interaction.b;
                    v4_3(8000, 5000, 5000, 0);
                    return v4_3;
                } else {
                    if (v4_7 != 4) {
                        kotlin.NoWhenBranchMatchedException v4_4 = new kotlin.NoWhenBranchMatchedException;
                        v4_4();
                        throw v4_4;
                    } else {
                        kotlin.NoWhenBranchMatchedException v4_5 = new com.yunke.live.interaction.b;
                        v4_5(30000, 10000, 10000, 0);
                        return v4_5;
                    }
                }
            }
        }
    }

    public final void x(com.yunke.rpa.model.db.AudienceEntity p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "entity");
        if (this.a.getInteractionNewRule() != null) {
            timber.log.Timber$b v0_11 = this.v();
            Object[] v1_3 = timber.log.Timber.a;
            int v3_0 = v1_3.v("EnhancedUserActionReplyHandler");
            int v4_1 = new StringBuilder();
            v4_1.append("onAudienceEnter level:");
            v4_1.append(v0_11);
            int v6_0 = new Object[0];
            v3_0.a(v4_1.toString(), v6_0);
            if (com.yunke.live.interaction.EnhancedUserActionReplyHandler$a.a[v0_11.ordinal()] != 1) {
                Object[] v1_0 = new Object[0];
                v1_3.v("EnhancedUserActionReplyHandler").a("onAudienceEnter: 加入队列合并处理", v1_0);
                this.h.offer(p12);
                kotlinx.coroutines.g.b(this.g, 0, 0, new com.yunke.live.interaction.EnhancedUserActionReplyHandler$onAudienceEnter$2(this, 0), 3, 0);
                return;
            } else {
                if (!this.Q()) {
                    Object[] v1_1 = new Object[0];
                    v1_3.v("EnhancedUserActionReplyHandler").a("onAudienceEnter COLD: 立即发送", v1_1);
                    this.O(p12.getNickname());
                    return;
                } else {
                    Object[] v1_2 = new Object[0];
                    v1_3.v("EnhancedUserActionReplyHandler").a("onAudienceEnter COLD: 距上次插播<10s，合并处理", v1_2);
                    this.h.offer(p12);
                    kotlinx.coroutines.g.b(this.g, 0, 0, new com.yunke.live.interaction.EnhancedUserActionReplyHandler$onAudienceEnter$1(this, 0), 3, 0);
                    return;
                }
            }
        } else {
            return;
        }
    }

    public final void y(com.yunke.rpa.model.db.FollowEntity p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "entity");
        if (this.a.getInteractionNewRule() != null) {
            java.util.concurrent.ConcurrentLinkedQueue v0_10 = this.v();
            Object[] v1_2 = timber.log.Timber.a;
            int v3_0 = v1_2.v("EnhancedUserActionReplyHandler");
            int v4_1 = new StringBuilder();
            v4_1.append("onFollow level:");
            v4_1.append(v0_10);
            int v6_0 = new Object[0];
            v3_0.a(v4_1.toString(), v6_0);
            java.util.concurrent.ConcurrentLinkedQueue v0_3 = com.yunke.live.interaction.EnhancedUserActionReplyHandler$a.a[v0_10.ordinal()];
            if (v0_3 == 1) {
                if (!this.Q()) {
                    this.E(p12.getNickname());
                    return;
                } else {
                    Object[] v1_0 = new Object[0];
                    v1_2.v("EnhancedUserActionReplyHandler").a("onFollow COLD: 距上次插播<10s，合并处理", v1_0);
                    this.j.offer(p12);
                    kotlinx.coroutines.g.b(this.g, 0, 0, new com.yunke.live.interaction.EnhancedUserActionReplyHandler$onFollow$1(this, 0), 3, 0);
                    return;
                }
            } else {
                if (v0_3 == 2) {
                    this.j.offer(p12);
                    kotlinx.coroutines.g.b(this.g, 0, 0, new com.yunke.live.interaction.EnhancedUserActionReplyHandler$onFollow$2(this, 0), 3, 0);
                    return;
                } else {
                    this.j.offer(p12);
                    kotlinx.coroutines.g.b(this.g, 0, 0, new com.yunke.live.interaction.EnhancedUserActionReplyHandler$onFollow$3(this, 0), 3, 0);
                    return;
                }
            }
        } else {
            return;
        }
    }

    public final void z(com.yunke.rpa.model.db.LikeEntity p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "entity");
        if (this.a.getInteractionNewRule() != null) {
            java.util.concurrent.ConcurrentLinkedQueue v0_7 = this.v();
            Object[] v1_1 = timber.log.Timber.a;
            com.yunke.live.interaction.PopularityLevel v3_0 = v1_1.v("EnhancedUserActionReplyHandler");
            int v4_1 = new StringBuilder();
            v4_1.append("onLike level:");
            v4_1.append(v0_7);
            int v6_0 = new Object[0];
            v3_0.a(v4_1.toString(), v6_0);
            if (v0_7 != com.yunke.live.interaction.PopularityLevel.COLD) {
                this.i.offer(p12);
                kotlinx.coroutines.g.b(this.g, 0, 0, new com.yunke.live.interaction.EnhancedUserActionReplyHandler$onLike$3(this, 0), 3, 0);
                return;
            } else {
                if (!this.Q()) {
                    this.J(p12.getNickname());
                    kotlinx.coroutines.g.b(this.g, 0, 0, new com.yunke.live.interaction.EnhancedUserActionReplyHandler$onLike$2(this, 0), 3, 0);
                    return;
                } else {
                    Object[] v1_0 = new Object[0];
                    v1_1.v("EnhancedUserActionReplyHandler").a("onLike COLD: 距上次插播<10s，合并处理", v1_0);
                    this.i.offer(p12);
                    kotlinx.coroutines.g.b(this.g, 0, 0, new com.yunke.live.interaction.EnhancedUserActionReplyHandler$onLike$1(this, 0), 3, 0);
                    return;
                }
            }
        } else {
            return;
        }
    }
}
