package com.yunke.rpa.business.newinteraction.producer.old;
final class OldInteractionProducer$processNewMessage$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $hbxUseInteractionType;
    final synthetic java.util.List $msgList;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.producer.old.f this$0;

    public OldInteractionProducer$processNewMessage$1(com.yunke.rpa.business.newinteraction.producer.old.f p1, java.util.List p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$msgList = p2;
        this.$hbxUseInteractionType = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$processNewMessage$1(this.this$0, this.$msgList, this.$hbxUseInteractionType, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$processNewMessage$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p21)
    {
        int v8_1;
        Object v9_39;
        Object v9_27;
        int v7_1;
        Object v9_35;
        Object v9_3;
        int v2_0;
        Object v9_15;
        Object v6_6;
        int v5_0;
        Object v6_18;
        String v1_0 = kotlin.coroutines.intrinsics.a.e();
        switch (this.label) {
            case 0:
                kotlin.e.b(p21);
                int v2_2 = this.this$0;
                if (v2_2.l == null) {
                    v5_0 = 0;
                } else {
                    v5_0 = 1;
                }
                int v7_8 = this.$hbxUseInteractionType;
                v6_18 = this.$msgList.iterator();
                v8_1 = v2_2;
                v2_0 = v7_8;
                v7_1 = v6_18;
                while (v7_1.hasNext()) {
                    v6_6 = v7_1.next();
                    if (!(v6_6 instanceof com.yunke.rpa.model.db.BarrageEntity)) {
                        if (!(v6_6 instanceof com.yunke.rpa.model.db.AudienceEntity)) {
                            if (!(v6_6 instanceof com.yunke.rpa.model.db.LikeEntity)) {
                                if ((v6_6 instanceof com.yunke.rpa.model.db.FollowEntity)) {
                                    com.yunke.live.interaction.LiveMetricsTracker.k(v8_1.m, 0, 1, 0);
                                    if (!v8_1.f()) {
                                        kotlinx.coroutines.m0 v14_11 = ((com.yunke.rpa.model.db.FollowEntity) v6_6);
                                        if (!com.yunke.api.home.e.a.G(v14_11.getNickname())) {
                                            if (v2_0 == 0) {
                                                Object v6_0;
                                                if (v5_0 == 0) {
                                                    v6_0 = 0;
                                                } else {
                                                    v6_0 = 1;
                                                }
                                                this.L$0 = v8_1;
                                                this.L$1 = v7_1;
                                                this.L$2 = 0;
                                                this.I$0 = v5_0;
                                                this.I$1 = v2_0;
                                                this.label = 7;
                                                if (com.yunke.rpa.business.newinteraction.producer.old.f.d(v8_1, v14_11, v6_0, this) == v1_0) {
                                                }
                                            } else {
                                                if (v2_0 == 1) {
                                                    Object v6_2 = v8_1.l;
                                                    if (v6_2 != null) {
                                                        v6_2.e(v14_11);
                                                    }
                                                } else {
                                                    if (v2_0 == 2) {
                                                        Object v9_2;
                                                        if (v5_0 == 0) {
                                                            v9_2 = 0;
                                                        } else {
                                                            v9_2 = 1;
                                                        }
                                                        this.L$0 = v8_1;
                                                        this.L$1 = v7_1;
                                                        this.L$2 = v6_6;
                                                        this.I$0 = v5_0;
                                                        this.I$1 = v2_0;
                                                        this.label = 8;
                                                        v9_3 = com.yunke.rpa.business.newinteraction.producer.old.f.d(v8_1, v14_11, v9_2, this);
                                                        if (v9_3 != v1_0) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            Object v9_7 = v14_11.getNickname();
                                            StringBuilder v11_1 = new StringBuilder();
                                            v11_1.append("忽略名单拦截: ");
                                            v11_1.append(v9_7);
                                            v11_1.append(" ");
                                            int v10_1 = new Object[0];
                                            timber.log.Timber.a.a(v11_1.toString(), v10_1);
                                        }
                                    } else {
                                        return kotlin.l.a;
                                    }
                                }
                            } else {
                                com.yunke.live.interaction.LiveMetricsTracker.m(v8_1.m, 0, 1, 0);
                                if (!v8_1.f()) {
                                    kotlinx.coroutines.m0 v14_1 = ((com.yunke.rpa.model.db.LikeEntity) v6_6);
                                    if (!com.yunke.api.home.e.a.G(v14_1.getNickname())) {
                                        if (v2_0 == 0) {
                                            Object v6_5;
                                            if (v5_0 == 0) {
                                                v6_5 = 0;
                                            } else {
                                                v6_5 = 1;
                                            }
                                            this.L$0 = v8_1;
                                            this.L$1 = v7_1;
                                            this.L$2 = 0;
                                            this.I$0 = v5_0;
                                            this.I$1 = v2_0;
                                            this.label = 5;
                                            if (com.yunke.rpa.business.newinteraction.producer.old.f.e(v8_1, v14_1, v6_5, this) == v1_0) {
                                            }
                                        } else {
                                            if (v2_0 == 1) {
                                                Object v6_8 = v8_1.l;
                                                if (v6_8 != null) {
                                                    v6_8.f(v14_1);
                                                }
                                            } else {
                                                if (v2_0 == 2) {
                                                    Object v9_14;
                                                    if (v5_0 == 0) {
                                                        v9_14 = 0;
                                                    } else {
                                                        v9_14 = 1;
                                                    }
                                                    this.L$0 = v8_1;
                                                    this.L$1 = v7_1;
                                                    this.L$2 = v6_6;
                                                    this.I$0 = v5_0;
                                                    this.I$1 = v2_0;
                                                    this.label = 6;
                                                    v9_15 = com.yunke.rpa.business.newinteraction.producer.old.f.e(v8_1, v14_1, v9_14, this);
                                                    if (v9_15 != v1_0) {
                                                        if (!((Boolean) v9_15).booleanValue()) {
                                                            Object v9_18 = v8_1.l;
                                                            if (v9_18 != null) {
                                                                v9_18.f(((com.yunke.rpa.model.db.LikeEntity) v6_6));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        Object v9_19 = v14_1.getNickname();
                                        StringBuilder v11_3 = new StringBuilder();
                                        v11_3.append("忽略名单拦截: ");
                                        v11_3.append(v9_19);
                                        v11_3.append(" ");
                                        int v10_3 = new Object[0];
                                        timber.log.Timber.a.a(v11_3.toString(), v10_3);
                                    }
                                } else {
                                    return kotlin.l.a;
                                }
                            }
                        } else {
                            com.yunke.live.interaction.LiveMetricsTracker.f(v8_1.m, 0, 1, 0);
                            if (!v8_1.f()) {
                                kotlinx.coroutines.m0 v14_3 = ((com.yunke.rpa.model.db.AudienceEntity) v6_6);
                                if (!com.yunke.api.home.e.a.G(v14_3.getNickname())) {
                                    if (v2_0 == 0) {
                                        Object v6_11;
                                        if (v5_0 == 0) {
                                            v6_11 = 0;
                                        } else {
                                            v6_11 = 1;
                                        }
                                        this.L$0 = v8_1;
                                        this.L$1 = v7_1;
                                        this.L$2 = 0;
                                        this.I$0 = v5_0;
                                        this.I$1 = v2_0;
                                        this.label = 3;
                                        if (com.yunke.rpa.business.newinteraction.producer.old.f.b(v8_1, v14_3, v6_11, this) == v1_0) {
                                        }
                                    } else {
                                        if (v2_0 == 1) {
                                            Object v6_13 = v8_1.l;
                                            if (v6_13 != null) {
                                                v6_13.c(v14_3);
                                            }
                                        } else {
                                            if (v2_0 == 2) {
                                                Object v9_26;
                                                if (v5_0 == 0) {
                                                    v9_26 = 0;
                                                } else {
                                                    v9_26 = 1;
                                                }
                                                this.L$0 = v8_1;
                                                this.L$1 = v7_1;
                                                this.L$2 = v6_6;
                                                this.I$0 = v5_0;
                                                this.I$1 = v2_0;
                                                this.label = 4;
                                                v9_27 = com.yunke.rpa.business.newinteraction.producer.old.f.b(v8_1, v14_3, v9_26, this);
                                                if (v9_27 != v1_0) {
                                                    if (!((Boolean) v9_27).booleanValue()) {
                                                        Object v9_30 = v8_1.l;
                                                        if (v9_30 != null) {
                                                            v9_30.c(((com.yunke.rpa.model.db.AudienceEntity) v6_6));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    Object v9_31 = v14_3.getNickname();
                                    StringBuilder v11_5 = new StringBuilder();
                                    v11_5.append("忽略名单拦截: ");
                                    v11_5.append(v9_31);
                                    v11_5.append(" ");
                                    int v10_5 = new Object[0];
                                    timber.log.Timber.a.a(v11_5.toString(), v10_5);
                                }
                            } else {
                                return kotlin.l.a;
                            }
                        }
                    } else {
                        Object v9_34 = ((com.yunke.rpa.model.db.BarrageEntity) v6_6);
                        kotlinx.coroutines.m0 v14_4 = v9_34.getMsgType();
                        if ((v14_4 == null) || (v14_4.intValue() != 1)) {
                            com.yunke.live.YKLiveService.Companion.getInstance().isInterceptDanmu(v9_34.getMsg());
                            kotlinx.coroutines.m0 v14_8 = com.yunke.api.home.e.a;
                            if (!v14_8.G(v9_34.getNickname())) {
                                if (!v14_8.F(v9_34.getMsg())) {
                                    com.yunke.live.interaction.LiveMetricsTracker.h(v8_1.m, 0, 1, 0);
                                    if (!v8_1.f()) {
                                        int v10_10 = v8_1.i;
                                        if (v10_10 != 0) {
                                            kotlinx.coroutines.u1 v12_0 = v10_10.f;
                                            if (v12_0 != null) {
                                                kotlinx.coroutines.u1$a.b(v12_0, 0, 1, 0);
                                            }
                                            v10_10.f = 0;
                                            if (v10_10.c.isAIWarmupOpen()) {
                                                kotlinx.coroutines.u1 v12_3 = v10_10.f;
                                                if (v12_3 != null) {
                                                    kotlinx.coroutines.u1$a.b(v12_3, 0, 1, 0);
                                                }
                                                v10_10.f = 0;
                                                v10_10.f = kotlinx.coroutines.g.b(v10_10.e, 0, 0, new com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$startTimerToWarmup$1(v10_10, 0), 3, 0);
                                            }
                                        }
                                        if (v2_0 == 0) {
                                            int v10_11;
                                            if (v5_0 == 0) {
                                                v10_11 = 0;
                                            } else {
                                                v10_11 = 1;
                                            }
                                            this.L$0 = v8_1;
                                            this.L$1 = v7_1;
                                            this.L$2 = v6_6;
                                            this.I$0 = v5_0;
                                            this.I$1 = v2_0;
                                            this.label = 1;
                                            v9_35 = com.yunke.rpa.business.newinteraction.producer.old.f.c(v8_1, v9_34, v10_11, this);
                                            if (v9_35 == v1_0) {
                                            }
                                        } else {
                                            if (v2_0 == 1) {
                                                Object v6_19 = v8_1.l;
                                                if (v6_19 != null) {
                                                    v6_19.d(v9_34);
                                                }
                                            } else {
                                                if (v2_0 == 2) {
                                                    int v10_12;
                                                    if (v5_0 == 0) {
                                                        v10_12 = 0;
                                                    } else {
                                                        v10_12 = 1;
                                                    }
                                                    this.L$0 = v8_1;
                                                    this.L$1 = v7_1;
                                                    this.L$2 = v6_6;
                                                    this.I$0 = v5_0;
                                                    this.I$1 = v2_0;
                                                    this.label = 2;
                                                    v9_39 = com.yunke.rpa.business.newinteraction.producer.old.f.c(v8_1, v9_34, v10_12, this);
                                                    if (v9_39 != v1_0) {
                                                        if (!((Boolean) v9_39).booleanValue()) {
                                                            Object v9_42 = v8_1.l;
                                                            if (v9_42 == null) {
                                                                Object v9_43 = v8_1.i;
                                                                if (v9_43 != null) {
                                                                    v9_43.d(((com.yunke.rpa.model.db.BarrageEntity) v6_6));
                                                                }
                                                            } else {
                                                                v9_42.d(((com.yunke.rpa.model.db.BarrageEntity) v6_6));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        return kotlin.l.a;
                                    }
                                } else {
                                    int v10_13 = v9_34.getNickname();
                                    Object v9_44 = v9_34.getMsg();
                                    StringBuilder v11_7 = new StringBuilder();
                                    v11_7.append("屏蔽词拦截: ");
                                    v11_7.append(v10_13);
                                    v11_7.append(" ");
                                    v11_7.append(v9_44);
                                    int v10_14 = new Object[0];
                                    timber.log.Timber.a.a(v11_7.toString(), v10_14);
                                }
                            } else {
                                StringBuilder v11_8 = v9_34.getNickname();
                                Object v9_46 = v9_34.getMsg();
                                String v13_2 = new StringBuilder();
                                v13_2.append("忽略名单拦截: ");
                                v13_2.append(v11_8);
                                v13_2.append(" ");
                                v13_2.append(v9_46);
                                int v10_15 = new Object[0];
                                timber.log.Timber.a.a(v13_2.toString(), v10_15);
                            }
                        }
                    }
                    return v1_0;
                }
                return kotlin.l.a;
            case 1:
                v2_0 = this.I$1;
                v5_0 = this.I$0;
                v6_6 = this.L$2;
                v7_1 = ((java.util.Iterator) this.L$1);
                v8_1 = ((com.yunke.rpa.business.newinteraction.producer.old.f) this.L$0);
                kotlin.e.b(p21);
                v9_35 = p21;
                if (((Boolean) v9_35).booleanValue()) {
                } else {
                    Object v9_38 = v8_1.i;
                    if (v9_38 == null) {
                    } else {
                        v9_38.d(((com.yunke.rpa.model.db.BarrageEntity) v6_6));
                    }
                }
                break;
            case 2:
                v2_0 = this.I$1;
                v5_0 = this.I$0;
                v6_6 = this.L$2;
                v7_1 = ((java.util.Iterator) this.L$1);
                v8_1 = ((com.yunke.rpa.business.newinteraction.producer.old.f) this.L$0);
                kotlin.e.b(p21);
                v9_39 = p21;
                break;
            case 3:
            case 5:
            case 7:
                v2_0 = this.I$1;
                v5_0 = this.I$0;
                v6_18 = ((java.util.Iterator) this.L$1);
                int v7_5 = ((com.yunke.rpa.business.newinteraction.producer.old.f) this.L$0);
                kotlin.e.b(p21);
                v8_1 = v7_5;
                break;
            case 4:
                v2_0 = this.I$1;
                v5_0 = this.I$0;
                v6_6 = this.L$2;
                v7_1 = ((java.util.Iterator) this.L$1);
                v8_1 = ((com.yunke.rpa.business.newinteraction.producer.old.f) this.L$0);
                kotlin.e.b(p21);
                v9_27 = p21;
                break;
            case 6:
                v2_0 = this.I$1;
                v5_0 = this.I$0;
                v6_6 = this.L$2;
                v7_1 = ((java.util.Iterator) this.L$1);
                v8_1 = ((com.yunke.rpa.business.newinteraction.producer.old.f) this.L$0);
                kotlin.e.b(p21);
                v9_15 = p21;
                break;
            case 8:
                v2_0 = this.I$1;
                v5_0 = this.I$0;
                v6_6 = this.L$2;
                v7_1 = ((java.util.Iterator) this.L$1);
                v8_1 = ((com.yunke.rpa.business.newinteraction.producer.old.f) this.L$0);
                kotlin.e.b(p21);
                v9_3 = p21;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (((Boolean) v9_3).booleanValue()) {
        } else {
            Object v9_6 = v8_1.l;
            if (v9_6 == null) {
            } else {
                v9_6.e(((com.yunke.rpa.model.db.FollowEntity) v6_6));
            }
        }
    }
}
