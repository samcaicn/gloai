package com.yunke.home.ui.liveStream.quicklive.studio;
final class DigitalPersonHelper$handleDigitalPersonMergeProcess$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.studio.model.DigitalPersonComponent $digitalPersonComponent;
    final synthetic j4.a $onProceed;
    int I$0;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.a this$0;

    public DigitalPersonHelper$handleDigitalPersonMergeProcess$1(com.yunke.api.studio.model.DigitalPersonComponent p1, com.yunke.home.ui.liveStream.quicklive.studio.a p2, j4.a p3, kotlin.coroutines.c p4)
    {
        this.$digitalPersonComponent = p1;
        this.$onProceed = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.DigitalPersonHelper$handleDigitalPersonMergeProcess$1(this.$digitalPersonComponent, 0, this.$onProceed, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.DigitalPersonHelper$handleDigitalPersonMergeProcess$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        StringBuilder v1_2;
        com.yunke.home.ui.liveStream.quicklive.studio.DigitalPersonHelper$handleDigitalPersonMergeProcess$1$1 v0_0 = kotlin.coroutines.intrinsics.a.e();
        StringBuilder v1_6 = this.label;
        try {
            if (v1_6 == null) {
                kotlin.e.b(p11);
                v1_2 = this.$digitalPersonComponent.getScriptId();
                android.content.Context v11_7 = com.yunke.home.ui.liveStream.quicklive.studio.a.c(0);
                this.I$0 = v1_2;
                this.label = 1;
                p11 = v11_7.l(v1_2, this);
                if (p11 != v0_0) {
                    if (!((com.yunke.base.model.HttpResult10000) p11).isSuccess()) {
                        android.content.Context v11_9 = ((com.yunke.base.model.HttpResult10000) p11).getMessage();
                        Object[] v8_1 = new StringBuilder();
                        v8_1.append("关闭推流失败: ");
                        v8_1.append(v11_9);
                        Object[] v8_2 = new Object[0];
                        timber.log.Timber.a.r(v8_1.toString(), v8_2);
                    }
                    this.I$0 = v1_2;
                    this.label = 2;
                    if (kotlinx.coroutines.DelayKt.b(500, this) != v0_0) {
                        android.content.Context v11_13 = com.yunke.home.ui.liveStream.quicklive.studio.a.c(0);
                        this.label = 3;
                        p11 = v11_13.j(v1_2, 1, this);
                        if (p11 != v0_0) {
                            if (((com.yunke.base.model.HttpResult10000) p11).isSuccess()) {
                                android.content.Context v11_19;
                                android.content.Context v11_18 = ((com.yunke.home.model.response.HBRoomManageResponse) ((com.yunke.base.model.HttpResult10000) p11).getData()).getRoom_id();
                                if (v11_18 == null) {
                                    v11_19 = 0;
                                } else {
                                    v11_19 = v11_18.intValue();
                                }
                                if (v11_19 != null) {
                                    this.$digitalPersonComponent.setRoomId(v11_19);
                                    com.yunke.home.ui.liveStream.quicklive.studio.a.e(0, v11_19, new com.yunke.home.ui.liveStream.quicklive.studio.DigitalPersonHelper$handleDigitalPersonMergeProcess$1$1(this.$onProceed));
                                } else {
                                    com.yunke.home.ui.liveStream.quicklive.studio.a.b(0).invoke();
                                    com.android.lib.base.utils.l.a.d(com.yunke.home.ui.liveStream.quicklive.studio.a.a(0), "启动合成失败: 未获取到房间ID");
                                    return kotlin.l.a;
                                }
                            } else {
                                com.yunke.home.ui.liveStream.quicklive.studio.a.b(0).invoke();
                                com.yunke.home.ui.liveStream.quicklive.studio.DigitalPersonHelper$handleDigitalPersonMergeProcess$1$1 v0_1 = com.yunke.home.ui.liveStream.quicklive.studio.a.a(0);
                                android.content.Context v11_2 = ((com.yunke.base.model.HttpResult10000) p11).getMessage();
                                StringBuilder v1_1 = new StringBuilder();
                                v1_1.append("启动合成失败: ");
                                v1_1.append(v11_2);
                                com.android.lib.base.utils.l.a.d(v0_1, v1_1.toString());
                                return kotlin.l.a;
                            }
                        } else {
                            return v0_0;
                        }
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_6 == 1) {
                    v1_2 = this.I$0;
                    kotlin.e.b(p11);
                } else {
                    if (v1_6 == 2) {
                        v1_2 = this.I$0;
                        kotlin.e.b(p11);
                    } else {
                        if (v1_6 != 3) {
                            j4.a v10_6 = new IllegalStateException;
                            v10_6("call to \'resume\' before \'invoke\' with coroutine");
                            throw v10_6;
                        } else {
                            kotlin.e.b(p11);
                        }
                    }
                }
            }
        } catch (j4.a v10_2) {
            com.yunke.home.ui.liveStream.quicklive.studio.a.b(0).invoke();
            StringBuilder v1_3 = new Object[0];
            timber.log.Timber.a.f(v10_2, "处理数字人合流失败", v1_3);
            com.yunke.home.ui.liveStream.quicklive.studio.DigitalPersonHelper$handleDigitalPersonMergeProcess$1$1 v0_3 = com.yunke.home.ui.liveStream.quicklive.studio.a.a(0);
            j4.a v10_3 = v10_2.getMessage();
            StringBuilder v1_5 = new StringBuilder();
            v1_5.append("操作失败: ");
            v1_5.append(v10_3);
            com.android.lib.base.utils.l.a.d(v0_3, v1_5.toString());
        } catch (android.content.Context v11_12) {
            Object[] v8_3 = new Object[0];
            timber.log.Timber.a.t(v11_12, "关闭推流异常", v8_3);
        }
        return kotlin.l.a;
    }
}
