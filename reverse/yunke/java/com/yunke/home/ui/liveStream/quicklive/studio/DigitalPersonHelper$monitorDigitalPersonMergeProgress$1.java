package com.yunke.home.ui.liveStream.quicklive.studio;
final class DigitalPersonHelper$monitorDigitalPersonMergeProgress$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic j4.l $onCompleted;
    final synthetic int $roomId;
    int I$0;
    int I$1;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.a this$0;

    public DigitalPersonHelper$monitorDigitalPersonMergeProgress$1(com.yunke.home.ui.liveStream.quicklive.studio.a p1, int p2, j4.l p3, kotlin.coroutines.c p4)
    {
        this.$roomId = p2;
        this.$onCompleted = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.DigitalPersonHelper$monitorDigitalPersonMergeProgress$1(0, this.$roomId, this.$onCompleted, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.DigitalPersonHelper$monitorDigitalPersonMergeProgress$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        String v1_0;
        int v6;
        android.content.Context v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p12);
                v1_0 = 240;
                v6 = 0;
                if (v6 >= v1_0) {
                    com.yunke.home.ui.liveStream.quicklive.studio.a.b(0).invoke();
                    com.android.lib.base.utils.l.a.d(com.yunke.home.ui.liveStream.quicklive.studio.a.a(0), "合成超时，请稍后重试");
                    this.$onCompleted.invoke(d4.a.a(0));
                    return kotlin.l.a;
                } else {
                    this.I$0 = v6;
                    this.I$1 = v1_0;
                    this.label = 1;
                    if (kotlinx.coroutines.DelayKt.b(3000, this) != v0_0) {
                        j4.l v12_3 = com.yunke.home.ui.liveStream.quicklive.studio.a.c(0);
                        Boolean v7_1 = this.$roomId;
                        this.I$0 = v6;
                        this.I$1 = v1_0;
                        this.label = 2;
                        p12 = v12_3.f(v7_1, this);
                        if (p12 == v0_0) {
                        }
                    } else {
                    }
                }
            } else {
                if (v1_1 == 1) {
                    v1_0 = this.I$1;
                    v6 = this.I$0;
                    kotlin.e.b(p12);
                } else {
                    if (v1_1 != 2) {
                        kotlin.l v11_2 = new IllegalStateException;
                        v11_2("call to \'resume\' before \'invoke\' with coroutine");
                        throw v11_2;
                    } else {
                        v1_0 = this.I$1;
                        v6 = this.I$0;
                        kotlin.e.b(p12);
                        String v8_0 = ((com.yunke.home.model.response.DigitalStreamInfoData) p12).getPush_status();
                        StringBuilder v9_1 = new StringBuilder();
                        v9_1.append("合成状态: ");
                        v9_1.append(v8_0);
                        StringBuilder v9_2 = new Object[0];
                        timber.log.Timber.a.a(v9_1.toString(), v9_2);
                        Boolean v7_3 = ((com.yunke.home.model.response.DigitalStreamInfoData) p12).getPush_status();
                        if (v7_3 == null) {
                            v6++;
                        } else {
                            if (v7_3 == 1) {
                                com.yunke.home.ui.liveStream.quicklive.studio.a.b(0).invoke();
                                com.android.lib.base.utils.l.a.d(com.yunke.home.ui.liveStream.quicklive.studio.a.a(0), "数字人合成成功");
                                this.$onCompleted.invoke(d4.a.a(1));
                                return kotlin.l.a;
                            } else {
                                com.yunke.home.ui.liveStream.quicklive.studio.a.b(0).invoke();
                                String v8_3 = com.yunke.home.ui.liveStream.quicklive.studio.a.a(0);
                                j4.l v12_10 = com.yunke.home.model.response.StreamPushStatus.INSTANCE.getStatusDescription(((com.yunke.home.model.response.DigitalStreamInfoData) p12).getPush_status(), ((com.yunke.home.model.response.DigitalStreamInfoData) p12).getRoom_id());
                                StringBuilder v9_5 = new StringBuilder();
                                v9_5.append("合成异常，状态: ");
                                v9_5.append(v12_10);
                                com.android.lib.base.utils.l.a.d(v8_3, v9_5.toString());
                                this.$onCompleted.invoke(d4.a.a(0));
                                this = kotlin.l.a;
                                return this;
                            }
                        }
                    }
                }
            }
        } catch (j4.l v12_13) {
            StringBuilder v9_6 = new Object[0];
            timber.log.Timber.a.t(v12_13, "获取合成状态失败", v9_6);
            v6++;
        }
        return v0_0;
    }
}
