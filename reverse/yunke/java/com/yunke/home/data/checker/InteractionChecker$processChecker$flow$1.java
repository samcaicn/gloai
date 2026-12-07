package com.yunke.home.data.checker;
final class InteractionChecker$processChecker$flow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.content.Context $context;
    final synthetic com.yunke.home.data.checker.a $request;
    int I$0;
    int I$1;
    private synthetic Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final synthetic com.yunke.home.data.checker.InteractionChecker this$0;

    public InteractionChecker$processChecker$flow$1(com.yunke.home.data.checker.a p1, com.yunke.home.data.checker.InteractionChecker p2, android.content.Context p3, kotlin.coroutines.c p4)
    {
        this.$request = p1;
        this.this$0 = p2;
        this.$context = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        com.yunke.home.data.checker.InteractionChecker$processChecker$flow$1 v0_1 = new com.yunke.home.data.checker.InteractionChecker$processChecker$flow$1(this.$request, this.this$0, this.$context, p5);
        v0_1.L$0 = p4;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.d) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.d p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.checker.InteractionChecker$processChecker$flow$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p24)
    {
        com.yunke.api.live.model.InteractionReplyDetail v12_1;
        int v2_5;
        int v10_2;
        com.yunke.home.model.vo.LiveCheckVO v16_0;
        Object v3_50;
        Object v7_15;
        int v10_3;
        com.yunke.home.data.checker.InteractionChecker v8_10;
        int v9_12;
        com.yunke.home.data.checker.InteractionChecker v13_1;
        com.yunke.home.data.checker.InteractionChecker v6_19;
        Object v7_17;
        Object v7_0;
        Object v3_55;
        Object v7_20;
        com.yunke.home.data.checker.InteractionChecker v6_5;
        int v2_12;
        Object v7_3;
        int v9_1;
        Object v3_39;
        com.yunke.home.data.checker.InteractionChecker v6_7;
        int v9_2;
        int v10_12;
        com.yunke.home.data.checker.InteractionChecker v8_0;
        Object v14_6;
        com.yunke.home.data.checker.InteractionChecker v8_6;
        com.yunke.home.data.checker.InteractionChecker v6_9;
        int v9_4;
        com.yunke.home.data.checker.InteractionChecker v8_1;
        Object v3_24;
        int v9_5;
        com.yunke.home.data.checker.InteractionChecker v6_11;
        int v9_6;
        com.yunke.home.data.checker.InteractionChecker v8_3;
        Object v3_44;
        Object v7_9;
        int v2_0;
        int v11_17;
        int v2_1;
        com.yunke.home.data.checker.InteractionChecker v8_4;
        com.yunke.home.data.checker.InteractionChecker v6_13;
        int v2_2;
        com.yunke.home.data.checker.InteractionChecker v8_5;
        int v2_3;
        int v10_0;
        Object v7_12;
        com.yunke.home.data.checker.InteractionChecker v6_15;
        int v2_4;
        int v10_1;
        String v1_0 = kotlin.coroutines.intrinsics.a.e();
        Object v3_46 = 1;
        int v4_0 = 0;
        switch (this.label) {
            case 0:
                kotlin.e.b(p24);
                v2_1 = ((kotlinx.coroutines.flow.d) this.L$0);
                com.yunke.home.data.checker.InteractionChecker v6_2 = this.$request.a().getInteractionNewRule();
                if (v6_2 == null) {
                    Object v3_2 = this.$request.a().getInteractionNewRule();
                    if (v3_2 == null) {
                        Object v3_8 = this.$request.a().getInteractionNewRule();
                        if (v3_8 == null) {
                            Object v3_14 = this.$request.a().getInteractionNewRule();
                            if (v3_14 == null) {
                                Object v3_20 = this.$request.a().getInteractionNewRule();
                                if (v3_20 == null) {
                                    Object v3_27 = this.$request.a().getInteractionNewRule();
                                    if (v3_27 == null) {
                                        Object v3_32 = com.yunke.home.model.vo.LiveCheckVO.Companion.success(this.this$0.c(), "互动话术准备就绪");
                                        this.L$0 = 0;
                                        this.L$1 = 0;
                                        this.L$2 = 0;
                                        this.L$3 = 0;
                                        this.L$4 = 0;
                                        this.L$5 = 0;
                                        this.L$6 = 0;
                                        this.label = 13;
                                        if (v2_1.emit(v3_32, this) != v1_0) {
                                            return kotlin.l.a;
                                        } else {
                                        }
                                    } else {
                                        Object v3_28 = v3_27.getBeforeCloseRule();
                                        if (v3_28 == null) {
                                        } else {
                                            Object v3_29 = v3_28.getReplyDetail();
                                            if (v3_29 == null) {
                                            } else {
                                                Object v3_30 = v3_29.getVoiceList();
                                                if (v3_30 == null) {
                                                } else {
                                                    v9_4 = v2_1;
                                                    v8_4 = this.this$0;
                                                    v2_0 = v3_30.size();
                                                    v7_3 = v3_30;
                                                    if (v4_0 >= v2_0) {
                                                        v2_1 = v9_4;
                                                    } else {
                                                        v6_7 = ((com.yunke.api.live.model.InteractionReplyDetail) v7_3.get(v4_0));
                                                        Object v3_34 = v6_7.getReply();
                                                        if ((v3_34 == null) || ((v3_34.length() == 0) || (!com.yunke.base.utils.u.a.a(v3_34)))) {
                                                            v4_0++;
                                                        } else {
                                                            this.L$0 = v9_4;
                                                            this.L$1 = v8_4;
                                                            this.L$2 = v7_3;
                                                            this.L$3 = v6_7;
                                                            this.L$4 = 0;
                                                            this.L$5 = 0;
                                                            this.L$6 = 0;
                                                            this.I$0 = v4_0;
                                                            this.I$1 = v2_0;
                                                            this.label = 11;
                                                            v3_24 = com.yunke.home.data.checker.InteractionChecker.h(v8_4, v3_34, this);
                                                            if (v3_24 != v1_0) {
                                                                Object v3_35 = ((String) v3_24);
                                                                if (v3_35 == null) {
                                                                    int v2_7 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v8_4.c(), "互动话术下载失败", 0, 4, 0);
                                                                    this.L$0 = 0;
                                                                    this.L$1 = 0;
                                                                    this.L$2 = 0;
                                                                    this.L$3 = 0;
                                                                    this.label = 12;
                                                                    if (v9_4.emit(v2_7, this) != v1_0) {
                                                                        return kotlin.l.a;
                                                                    } else {
                                                                    }
                                                                } else {
                                                                    v6_7.setReply(v3_35);
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    Object v3_21 = v3_20.getDurationRule();
                                    if (v3_21 == null) {
                                    } else {
                                        Object v3_22 = v3_21.getReplyDetail();
                                        if (v3_22 == null) {
                                        } else {
                                            Object v3_23 = v3_22.getVoiceList();
                                            if (v3_23 == null) {
                                            } else {
                                                v10_3 = v2_1;
                                                v8_6 = v3_23;
                                                v9_6 = this.this$0;
                                                v2_5 = v3_23.size();
                                                v6_15 = 0;
                                                if (v6_15 >= v2_5) {
                                                    v2_1 = v10_3;
                                                } else {
                                                    v7_9 = ((com.yunke.api.live.model.InteractionReplyDetail) v8_6.get(v6_15));
                                                    Object v3_38 = v7_9.getReply();
                                                    if ((v3_38 == null) || ((v3_38.length() == 0) || (!com.yunke.base.utils.u.a.a(v3_38)))) {
                                                        v6_15++;
                                                    } else {
                                                        this.L$0 = v10_3;
                                                        this.L$1 = v9_6;
                                                        this.L$2 = v8_6;
                                                        this.L$3 = v7_9;
                                                        this.L$4 = 0;
                                                        this.L$5 = 0;
                                                        this.L$6 = 0;
                                                        this.I$0 = v6_15;
                                                        this.I$1 = v2_5;
                                                        this.label = 9;
                                                        v3_39 = com.yunke.home.data.checker.InteractionChecker.h(v9_6, v3_38, this);
                                                        if (v3_39 != v1_0) {
                                                            Object v3_40 = ((String) v3_39);
                                                            if (v3_40 == null) {
                                                                int v2_8 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v9_6.c(), "互动话术下载失败", 0, 4, 0);
                                                                this.L$0 = 0;
                                                                this.L$1 = 0;
                                                                this.L$2 = 0;
                                                                this.L$3 = 0;
                                                                this.label = 10;
                                                                if (v10_3.emit(v2_8, this) != v1_0) {
                                                                    return kotlin.l.a;
                                                                } else {
                                                                }
                                                            } else {
                                                                v7_9.setReply(v3_40);
                                                            }
                                                        } else {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                Object v3_15 = v3_14.getEnterRule();
                                if (v3_15 == null) {
                                } else {
                                    Object v3_16 = v3_15.getReplyDetail();
                                    if (v3_16 == null) {
                                    } else {
                                        Object v3_17 = v3_16.getVoiceList();
                                        if (v3_17 == null) {
                                        } else {
                                            v10_2 = v2_1;
                                            v8_5 = v3_17;
                                            v9_5 = this.this$0;
                                            v2_4 = v3_17.size();
                                            v6_13 = 0;
                                            if (v6_13 >= v2_4) {
                                                v2_1 = v10_2;
                                            } else {
                                                v7_12 = ((com.yunke.api.live.model.InteractionReplyDetail) v8_5.get(v6_13));
                                                Object v3_43 = v7_12.getReply();
                                                if ((v3_43 == null) || ((v3_43.length() == 0) || (!com.yunke.base.utils.u.a.a(v3_43)))) {
                                                    do {
                                                        v6_13++;
                                                    } while((v3_43 == null) || ((v3_43.length() != 0) || (!com.yunke.base.utils.u.a.a(v3_43))));
                                                }
                                                this.L$0 = v10_2;
                                                this.L$1 = v9_5;
                                                this.L$2 = v8_5;
                                                this.L$3 = v7_12;
                                                this.L$4 = 0;
                                                this.L$5 = 0;
                                                this.L$6 = 0;
                                                this.I$0 = v6_13;
                                                this.I$1 = v2_4;
                                                this.label = 7;
                                                v3_44 = com.yunke.home.data.checker.InteractionChecker.h(v9_5, v3_43, this);
                                                if (v3_44 != v1_0) {
                                                    do {
                                                        Object v3_45 = ((String) v3_44);
                                                        if (v3_45 == null) {
                                                            int v2_9 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v9_5.c(), "互动话术下载失败", 0, 4, 0);
                                                            this.L$0 = 0;
                                                            this.L$1 = 0;
                                                            this.L$2 = 0;
                                                            this.L$3 = 0;
                                                            this.label = 8;
                                                            if (v10_2.emit(v2_9, this) != v1_0) {
                                                                return kotlin.l.a;
                                                            } else {
                                                            }
                                                        } else {
                                                            v7_12.setReply(v3_45);
                                                            break;
                                                        }
                                                    } while((v3_43 == null) || ((v3_43.length() == 0) || (!com.yunke.base.utils.u.a.a(v3_43))));
                                                } else {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            Object v3_9 = v3_8.getFollowRule();
                            if (v3_9 == null) {
                            } else {
                                Object v3_10 = v3_9.getReplyDetail();
                                if (v3_10 == null) {
                                } else {
                                    Object v3_11 = v3_10.getVoiceList();
                                    if (v3_11 == null) {
                                    } else {
                                        v10_1 = v2_1;
                                        v8_3 = v3_11;
                                        v9_2 = this.this$0;
                                        v2_3 = v3_11.size();
                                        v6_11 = 0;
                                        if (v6_11 >= v2_3) {
                                            v2_1 = v10_1;
                                        } else {
                                            v7_15 = ((com.yunke.api.live.model.InteractionReplyDetail) v8_3.get(v6_11));
                                            Object v3_49 = v7_15.getReply();
                                            if ((v3_49 == null) || ((v3_49.length() == 0) || (!com.yunke.base.utils.u.a.a(v3_49)))) {
                                                v6_11++;
                                            } else {
                                                this.L$0 = v10_1;
                                                this.L$1 = v9_2;
                                                this.L$2 = v8_3;
                                                this.L$3 = v7_15;
                                                this.L$4 = 0;
                                                this.L$5 = 0;
                                                this.L$6 = 0;
                                                this.I$0 = v6_11;
                                                this.I$1 = v2_3;
                                                this.label = 5;
                                                v3_50 = com.yunke.home.data.checker.InteractionChecker.h(v9_2, v3_49, this);
                                                if (v3_50 != v1_0) {
                                                    Object v3_51 = ((String) v3_50);
                                                    if (v3_51 == null) {
                                                        int v2_10 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v9_2.c(), "互动话术下载失败", 0, 4, 0);
                                                        this.L$0 = 0;
                                                        this.L$1 = 0;
                                                        this.L$2 = 0;
                                                        this.L$3 = 0;
                                                        this.label = 6;
                                                        if (v10_1.emit(v2_10, this) != v1_0) {
                                                            return kotlin.l.a;
                                                        } else {
                                                        }
                                                    } else {
                                                        v7_15.setReply(v3_51);
                                                    }
                                                } else {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        Object v3_3 = v3_2.getLikeRule();
                        if (v3_3 == null) {
                        } else {
                            Object v3_4 = v3_3.getReplyDetail();
                            if (v3_4 == null) {
                            } else {
                                Object v3_5 = v3_4.getVoiceList();
                                if (v3_5 == null) {
                                } else {
                                    v10_0 = v2_1;
                                    v8_1 = v3_5;
                                    v9_1 = this.this$0;
                                    v2_2 = v3_5.size();
                                    v6_9 = 0;
                                    if (v6_9 >= v2_2) {
                                        v2_1 = v10_0;
                                    } else {
                                        v7_17 = ((com.yunke.api.live.model.InteractionReplyDetail) v8_1.get(v6_9));
                                        Object v3_54 = v7_17.getReply();
                                        if ((v3_54 == null) || ((v3_54.length() == 0) || (!com.yunke.base.utils.u.a.a(v3_54)))) {
                                            v6_9++;
                                        } else {
                                            this.L$0 = v10_0;
                                            this.L$1 = v9_1;
                                            this.L$2 = v8_1;
                                            this.L$3 = v7_17;
                                            this.L$4 = 0;
                                            this.L$5 = 0;
                                            this.L$6 = 0;
                                            this.I$0 = v6_9;
                                            this.I$1 = v2_2;
                                            this.label = 3;
                                            v3_55 = com.yunke.home.data.checker.InteractionChecker.h(v9_1, v3_54, this);
                                            if (v3_55 != v1_0) {
                                                Object v3_56 = ((String) v3_55);
                                                if (v3_56 == null) {
                                                    int v2_11 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v9_1.c(), "互动话术下载失败", 0, 4, 0);
                                                    this.L$0 = 0;
                                                    this.L$1 = 0;
                                                    this.L$2 = 0;
                                                    this.L$3 = 0;
                                                    this.label = 4;
                                                    if (v10_0.emit(v2_11, this) != v1_0) {
                                                        return kotlin.l.a;
                                                    } else {
                                                    }
                                                } else {
                                                    v7_17.setReply(v3_56);
                                                }
                                            } else {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    com.yunke.home.data.checker.InteractionChecker v6_3 = v6_2.getDanmuRule();
                    if (v6_3 == null) {
                    } else {
                        com.yunke.home.data.checker.InteractionChecker v6_4 = v6_3.getInteractions();
                        if (v6_4 == null) {
                        } else {
                            v7_0 = this.this$0;
                            v8_0 = this.$context;
                            v6_5 = v6_4.iterator();
                            while (v6_5.hasNext()) {
                                v9_12 = ((com.yunke.api.live.model.InteractionActionDetail) v6_5.next()).getReplyDetail().getVoiceList();
                                if (v9_12 != 0) {
                                    v13_1 = v2_1;
                                    v12_1 = v7_0;
                                    v11_17 = v8_0;
                                    v2_12 = v9_12.size();
                                    v10_12 = v6_5;
                                    v6_19 = 0;
                                    if (v6_19 >= v2_12) {
                                        v6_5 = v10_12;
                                        v8_0 = v11_17;
                                        v7_0 = v12_1;
                                        v2_1 = v13_1;
                                    } else {
                                        v8_10 = ((com.yunke.api.live.model.InteractionReplyDetail) v9_12.get(v6_19));
                                        v7_20 = v8_10.getReply();
                                        if ((v7_20 == null) || ((v7_20.length() == 0) || ((!com.yunke.base.utils.u.a.a(v7_20)) || (v12_1.e(v7_20))))) {
                                            v16_0 = v3_46;
                                            v6_19++;
                                            v3_46 = v16_0;
                                        } else {
                                            this.L$0 = v13_1;
                                            this.L$1 = v12_1;
                                            this.L$2 = v11_17;
                                            this.L$3 = v10_12;
                                            this.L$4 = v9_12;
                                            this.L$5 = v8_10;
                                            this.L$6 = v7_20;
                                            this.I$0 = v6_19;
                                            this.I$1 = v2_12;
                                            this.label = v3_46;
                                            v14_6 = com.yunke.home.data.CheckerHelper.a.b(v7_20, this);
                                            if (v14_6 != v1_0) {
                                                if (!((Boolean) v14_6).booleanValue()) {
                                                    int v4_4 = new Object[0];
                                                    timber.log.Timber.a.a("下载失败", v4_4);
                                                    int v2_14 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v12_1.c(), "互动话术下载失败", 0, 4, 0);
                                                    this.L$0 = 0;
                                                    this.L$1 = 0;
                                                    this.L$2 = 0;
                                                    this.L$3 = 0;
                                                    this.L$4 = 0;
                                                    this.L$5 = 0;
                                                    this.L$6 = 0;
                                                    this.label = 2;
                                                    if (v13_1.emit(v2_14, this) != v1_0) {
                                                        return kotlin.l.a;
                                                    } else {
                                                    }
                                                } else {
                                                    int v15_2 = new StringBuilder();
                                                    v16_0 = v3_46;
                                                    v15_2.append("下载成功：");
                                                    v15_2.append(v7_20);
                                                    int v15_3 = new Object[0];
                                                    timber.log.Timber.a.a(v15_2.toString(), v15_3);
                                                    v8_10.setReply(com.yunke.base.utils.TaskFileDirUtil.a.a(v11_17, v7_20));
                                                }
                                            } else {
                                            }
                                        }
                                    }
                                } else {
                                }
                            }
                        }
                    }
                }
            case 1:
                v2_12 = this.I$1;
                v6_19 = this.I$0;
                v7_20 = ((String) this.L$6);
                v8_10 = ((com.yunke.api.live.model.InteractionReplyDetail) this.L$5);
                v9_12 = ((java.util.List) this.L$4);
                v10_12 = ((java.util.Iterator) this.L$3);
                v11_17 = ((android.content.Context) this.L$2);
                v12_1 = ((com.yunke.home.data.checker.InteractionChecker) this.L$1);
                v13_1 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p24);
                v14_6 = p24;
                break;
            case 2:
                kotlin.e.b(p24);
                return kotlin.l.a;
            case 3:
                v2_2 = this.I$1;
                v6_9 = this.I$0;
                v7_17 = ((com.yunke.api.live.model.InteractionReplyDetail) this.L$3);
                v8_1 = ((java.util.List) this.L$2);
                v9_1 = ((com.yunke.home.data.checker.InteractionChecker) this.L$1);
                v10_0 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p24);
                v3_55 = p24;
                break;
            case 4:
                kotlin.e.b(p24);
                return kotlin.l.a;
            case 5:
                v2_3 = this.I$1;
                v6_11 = this.I$0;
                v7_15 = ((com.yunke.api.live.model.InteractionReplyDetail) this.L$3);
                v8_3 = ((java.util.List) this.L$2);
                v9_2 = ((com.yunke.home.data.checker.InteractionChecker) this.L$1);
                v10_1 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p24);
                v3_50 = p24;
                break;
            case 6:
                kotlin.e.b(p24);
                return kotlin.l.a;
            case 7:
                v2_4 = this.I$1;
                v6_13 = this.I$0;
                v7_12 = ((com.yunke.api.live.model.InteractionReplyDetail) this.L$3);
                v8_5 = ((java.util.List) this.L$2);
                v9_5 = ((com.yunke.home.data.checker.InteractionChecker) this.L$1);
                v10_2 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p24);
                v3_44 = p24;
                break;
            case 8:
                kotlin.e.b(p24);
                return kotlin.l.a;
            case 9:
                v2_5 = this.I$1;
                v6_15 = this.I$0;
                v7_9 = ((com.yunke.api.live.model.InteractionReplyDetail) this.L$3);
                v8_6 = ((java.util.List) this.L$2);
                v9_6 = ((com.yunke.home.data.checker.InteractionChecker) this.L$1);
                v10_3 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p24);
                v3_39 = p24;
                break;
            case 10:
                kotlin.e.b(p24);
                return kotlin.l.a;
            case 11:
                v2_0 = this.I$1;
                v4_0 = this.I$0;
                v6_7 = ((com.yunke.api.live.model.InteractionReplyDetail) this.L$3);
                v7_3 = ((java.util.List) this.L$2);
                v8_4 = ((com.yunke.home.data.checker.InteractionChecker) this.L$1);
                v9_4 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p24);
                v3_24 = p24;
                break;
            case 12:
                kotlin.e.b(p24);
                return kotlin.l.a;
            case 13:
                kotlin.e.b(p24);
                return kotlin.l.a;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_0;
    }
}
