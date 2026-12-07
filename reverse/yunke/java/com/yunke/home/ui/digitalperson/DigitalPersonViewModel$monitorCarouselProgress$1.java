package com.yunke.home.ui.digitalperson;
final class DigitalPersonViewModel$monitorCarouselProgress$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $intervalMs;
    final synthetic j4.l $onProgress;
    final synthetic com.yunke.home.model.response.HBScriptInfo $scriptInfo;
    int I$0;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.ui.digitalperson.DigitalPersonViewModel this$0;

    public DigitalPersonViewModel$monitorCarouselProgress$1(long p1, com.yunke.home.ui.digitalperson.DigitalPersonViewModel p3, com.yunke.home.model.response.HBScriptInfo p4, j4.l p5, kotlin.coroutines.c p6)
    {
        this.$intervalMs = p1;
        this.this$0 = p3;
        this.$scriptInfo = p4;
        this.$onProgress = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        com.yunke.home.ui.digitalperson.DigitalPersonViewModel$monitorCarouselProgress$1 v0_1 = new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$monitorCarouselProgress$1(this.$intervalMs, this.this$0, this.$scriptInfo, this.$onProgress, p9);
        v0_1.L$0 = p8;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.digitalperson.DigitalPersonViewModel$monitorCarouselProgress$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p17)
    {
        com.yunke.home.ui.digitalperson.CarouselProgress$Phase v8_1;
        String v0_16;
        com.yunke.home.ui.digitalperson.CarouselProgress v9_2;
        String v0_7;
        Object v2 = kotlin.coroutines.intrinsics.a.e();
        String v0_24 = this.label;
        try {
            if (v0_24 == null) {
                kotlin.e.b(p17);
                v8_1 = ((kotlinx.coroutines.m0) this.L$0);
                v0_7 = 1;
                if ((!kotlinx.coroutines.n0.e(v8_1)) || (v0_7 == null)) {
                    return kotlin.l.a;
                } else {
                    com.yunke.home.ui.digitalperson.CarouselProgress v9_1 = this.$intervalMs;
                    this.L$0 = v8_1;
                    this.I$0 = v0_7;
                    this.label = 1;
                    v9_2 = kotlinx.coroutines.DelayKt.b(v9_1, this);
                    if (v9_2 != v2) {
                        v9_2 = v8_1;
                        v8_1 = v0_7;
                        String v0_15 = com.yunke.home.ui.digitalperson.DigitalPersonViewModel.c(this.this$0);
                        com.yunke.home.ui.digitalperson.CarouselProgress v10_6 = ((long) this.$scriptInfo.getId());
                        this.L$0 = v9_2;
                        this.I$0 = v8_1;
                        this.label = 2;
                        v0_16 = v0_15.d(v10_6, this);
                        if (v0_16 == v2) {
                            return v2;
                        } else {
                            String v0_18 = ((com.yunke.home.model.response.HBScriptInfo) v0_16);
                            if (v0_18 == null) {
                                v0_7 = v8_1;
                            } else {
                                this.$scriptInfo.getExternal_room_info().setRoom_id(v0_18.getExternal_room_info().getRoom_id());
                                this.$scriptInfo.getExternal_room_info().setPush_status(v0_18.getExternal_room_info().getPush_status());
                                com.yunke.home.ui.digitalperson.CarouselProgress v10_14 = this.$scriptInfo.getCarousel();
                                if (v10_14 != null) {
                                    com.yunke.home.ui.digitalperson.CarouselProgress$Phase v11_12;
                                    com.yunke.home.ui.digitalperson.CarouselProgress$Phase v11_11 = v0_18.getCarousel();
                                    if (v11_11 == null) {
                                        v11_12 = 0;
                                    } else {
                                        v11_12 = v11_11.getState();
                                    }
                                    v10_14.setState(v11_12);
                                } else {
                                }
                                String v0_26;
                                String v0_25 = v0_18.getCarousel();
                                if (v0_25 == null) {
                                    v0_26 = 0;
                                } else {
                                    v0_26 = v0_25.getState();
                                }
                                com.yunke.home.ui.digitalperson.CarouselProgress v10_15;
                                if (v0_26 == null) {
                                    v10_15 = 0;
                                } else {
                                    v10_15 = v0_26.getTask_status();
                                }
                                com.yunke.home.ui.digitalperson.CarouselProgress$Phase v11_13;
                                if (v0_26 == null) {
                                    v11_13 = 0;
                                } else {
                                    v11_13 = v0_26.getGen_status();
                                }
                                String v12_1;
                                if (v0_26 == null) {
                                    v12_1 = 0;
                                } else {
                                    v12_1 = v0_26.getGen_progress();
                                }
                                if (v12_1 == null) {
                                    v12_1 = "";
                                }
                                int v14_2 = this.$scriptInfo.getExternal_room_info().getRoom_id();
                                StringBuilder v15_1 = new StringBuilder();
                                v15_1.append("monitorCarouselProgress: taskStatus=");
                                v15_1.append(v10_15);
                                v15_1.append(", genStatus=");
                                v15_1.append(v11_13);
                                v15_1.append(", genProgress=");
                                v15_1.append(v12_1);
                                v15_1.append(", roomId=");
                                v15_1.append(v14_2);
                                com.yunke.home.ui.digitalperson.CarouselProgress$Phase v11_0 = new Object[0];
                                timber.log.Timber.a.a(v15_1.toString(), v11_0);
                                String v0_4 = com.yunke.home.ui.digitalperson.DigitalPersonViewModel$monitorCarouselProgress$1$a.a[com.yunke.home.model.response.CarouselGenPolicy.INSTANCE.resolve(v0_26, this.$scriptInfo.getExternal_room_info().getRoom_id()).ordinal()];
                                if (v0_4 == 1) {
                                    this.$onProgress.invoke(new com.yunke.home.ui.digitalperson.CarouselProgress(com.yunke.home.ui.digitalperson.CarouselProgress$Phase.FAILED, v12_1, "脚本生成失败"));
                                } else {
                                    if (v0_4 == 2) {
                                        this.$onProgress.invoke(new com.yunke.home.ui.digitalperson.CarouselProgress(com.yunke.home.ui.digitalperson.CarouselProgress$Phase.ENTERED_MERGE, v12_1, "脚本生成完成，进入合成"));
                                    } else {
                                        if (v0_4 == 3) {
                                            String v0_9;
                                            if (v10_15 != null) {
                                                if (v10_15.intValue() != 2) {
                                                    String v0_11 = new StringBuilder();
                                                    v0_11.append("脚本生成中 ");
                                                    v0_11.append(v12_1);
                                                    v0_9 = v0_11.toString();
                                                } else {
                                                    v0_9 = "脚本生成完成，准备合成...";
                                                }
                                            } else {
                                            }
                                            this.$onProgress.invoke(new com.yunke.home.ui.digitalperson.CarouselProgress(com.yunke.home.ui.digitalperson.CarouselProgress$Phase.GENERATING, v12_1, v0_9));
                                        } else {
                                        }
                                        v8_1 = v9_2;
                                    }
                                }
                                v0_7 = 0;
                            }
                        }
                    }
                }
            } else {
                if (v0_24 == 1) {
                    v0_7 = this.I$0;
                    v8_1 = ((kotlinx.coroutines.m0) this.L$0);
                    kotlin.e.b(p17);
                } else {
                    if (v0_24 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v8_1 = this.I$0;
                        v9_2 = ((kotlinx.coroutines.m0) this.L$0);
                        kotlin.e.b(p17);
                        v0_16 = p17;
                    }
                }
            }
        } catch (String v0_13) {
        } catch (String v0_17) {
            timber.log.Timber.a.s(v0_17);
            v0_18 = 0;
        }
        j4.l v7_10 = this.$onProgress;
        String v0_19 = v0_13.getMessage();
        com.yunke.home.ui.digitalperson.CarouselProgress$Phase v11_6 = new StringBuilder();
        v11_6.append("网络请求失败: ");
        v11_6.append(v0_19);
        v7_10.invoke(new com.yunke.home.ui.digitalperson.CarouselProgress(com.yunke.home.ui.digitalperson.CarouselProgress$Phase.FAILED, "", v11_6.toString()));
        v0_7 = 0;
    }
}
