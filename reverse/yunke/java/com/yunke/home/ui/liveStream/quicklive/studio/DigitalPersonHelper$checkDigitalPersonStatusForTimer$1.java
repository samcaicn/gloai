package com.yunke.home.ui.liveStream.quicklive.studio;
final class DigitalPersonHelper$checkDigitalPersonStatusForTimer$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic j4.l $onProceed;
    final synthetic int $roomId;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.a this$0;

    public DigitalPersonHelper$checkDigitalPersonStatusForTimer$1(com.yunke.home.ui.liveStream.quicklive.studio.a p1, int p2, j4.l p3, kotlin.coroutines.c p4)
    {
        this.$roomId = p2;
        this.$onProceed = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.DigitalPersonHelper$checkDigitalPersonStatusForTimer$1(0, this.$roomId, this.$onProceed, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.DigitalPersonHelper$checkDigitalPersonStatusForTimer$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        int v0_0 = kotlin.coroutines.intrinsics.a.e();
        StringBuilder v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p6);
                Boolean v6_11 = com.yunke.home.ui.liveStream.quicklive.studio.a.c(0);
                StringBuilder v1_0 = this.$roomId;
                this.label = 1;
                p6 = v6_11.f(v1_0, this);
                if (p6 != v0_0) {
                    com.yunke.home.ui.liveStream.quicklive.studio.a.b(0).invoke();
                    Boolean v6_3 = ((com.yunke.home.model.response.DigitalStreamInfoData) p6).getPush_status();
                    if (v6_3 == null) {
                        this.$onProceed.invoke(d4.a.a(0));
                    } else {
                        if (v6_3 == 1) {
                            this.$onProceed.invoke(d4.a.a(1));
                        } else {
                            if (v6_3 == 3) {
                                this.$onProceed.invoke(d4.a.a(0));
                            } else {
                                this.$onProceed.invoke(d4.a.a(0));
                            }
                        }
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    j4.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (j4.l v5_6) {
            com.yunke.home.ui.liveStream.quicklive.studio.a.b(0).invoke();
            StringBuilder v1_2 = new Object[0];
            timber.log.Timber.a.f(v5_6, "获取数字人状态失败", v1_2);
            int v0_4 = com.yunke.home.ui.liveStream.quicklive.studio.a.a(0);
            j4.l v5_7 = v5_6.getMessage();
            StringBuilder v1_4 = new StringBuilder();
            v1_4.append("获取数字人状态失败: ");
            v1_4.append(v5_7);
            com.android.lib.base.utils.l.a.d(v0_4, v1_4.toString());
        }
        return kotlin.l.a;
    }
}
