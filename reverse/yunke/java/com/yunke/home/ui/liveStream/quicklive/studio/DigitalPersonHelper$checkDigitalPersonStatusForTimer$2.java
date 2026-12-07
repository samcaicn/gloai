package com.yunke.home.ui.liveStream.quicklive.studio;
final class DigitalPersonHelper$checkDigitalPersonStatusForTimer$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.studio.model.DigitalPersonComponent $digitalPersonComponent;
    final synthetic j4.a $onProceed;
    final synthetic int $roomId;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.a this$0;

    public DigitalPersonHelper$checkDigitalPersonStatusForTimer$2(com.yunke.home.ui.liveStream.quicklive.studio.a p1, int p2, com.yunke.api.studio.model.DigitalPersonComponent p3, j4.a p4, kotlin.coroutines.c p5)
    {
        this.$roomId = p2;
        this.$digitalPersonComponent = p3;
        this.$onProceed = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.DigitalPersonHelper$checkDigitalPersonStatusForTimer$2(0, this.$roomId, this.$digitalPersonComponent, this.$onProceed, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.DigitalPersonHelper$checkDigitalPersonStatusForTimer$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        int v0_0 = kotlin.coroutines.intrinsics.a.e();
        StringBuilder v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p5);
                com.yunke.api.studio.model.DigitalPersonComponent v5_9 = com.yunke.home.ui.liveStream.quicklive.studio.a.c(0);
                StringBuilder v1_4 = this.$roomId;
                this.label = 1;
                p5 = v5_9.f(v1_4, this);
                if (p5 != v0_0) {
                    com.yunke.home.ui.liveStream.quicklive.studio.a.b(0).invoke();
                    com.yunke.api.studio.model.DigitalPersonComponent v5_3 = ((com.yunke.home.model.response.DigitalStreamInfoData) p5).getPush_status();
                    if ((v5_3 == null) || (v5_3 == 1)) {
                        this.$onProceed.invoke();
                    } else {
                        if (v5_3 == 3) {
                            com.yunke.home.ui.liveStream.quicklive.studio.a.f(0, this.$digitalPersonComponent, this.$onProceed);
                        } else {
                            com.yunke.home.ui.liveStream.quicklive.studio.a.f(0, this.$digitalPersonComponent, this.$onProceed);
                        }
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    j4.a v4_1 = new IllegalStateException;
                    v4_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_1;
                } else {
                    kotlin.e.b(p5);
                }
            }
        } catch (j4.a v4_5) {
            com.yunke.home.ui.liveStream.quicklive.studio.a.b(0).invoke();
            int v0_4 = new Object[0];
            timber.log.Timber.a.f(v4_5, "获取数字人状态失败", v0_4);
            int v0_5 = com.yunke.home.ui.liveStream.quicklive.studio.a.a(0);
            j4.a v4_6 = v4_5.getMessage();
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("获取数字人状态失败: ");
            v1_3.append(v4_6);
            com.android.lib.base.utils.l.a.d(v0_5, v1_3.toString());
        }
        return kotlin.l.a;
    }
}
