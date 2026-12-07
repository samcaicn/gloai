package com.yunke.home.ui.liveStream.quicklive.green;
final class LiveGreenStep3$startLiveImmediate$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 this$0;

    public LiveGreenStep3$startLiveImmediate$1(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$startLiveImmediate$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3$startLiveImmediate$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v2_1 = new IllegalStateException;
            v2_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_1;
        } else {
            String v3_10;
            kotlin.e.b(p3);
            String v0_1 = 0;
            if (!com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.h(this.this$0).layoutCoverAndSetting.btnCoverSwitch.isChecked()) {
                v3_10 = 0;
            } else {
                String v3_9 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.h(this.this$0).layoutCoverAndSetting.etLiveTitle.getText();
                if (v3_9 == null) {
                } else {
                    v3_10 = v3_9.toString();
                }
            }
            if (com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.h(this.this$0).layoutCoverAndSetting.btnCoverSwitch.isChecked()) {
                if (android.text.TextUtils.isEmpty(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.g(this.this$0))) {
                    v0_1 = String.valueOf(a3.a.a.b(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.i(this.this$0).R()));
                } else {
                    v0_1 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.g(this.this$0);
                }
            }
            com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.i(this.this$0).G(v3_10, v0_1, com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.i(this.this$0).k0().p());
            return kotlin.l.a;
        }
    }
}
