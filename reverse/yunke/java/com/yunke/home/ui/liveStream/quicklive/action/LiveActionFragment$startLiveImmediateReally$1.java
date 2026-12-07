package com.yunke.home.ui.liveStream.quicklive.action;
final class LiveActionFragment$startLiveImmediateReally$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment this$0;

    public LiveActionFragment$startLiveImmediateReally$1(com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$startLiveImmediateReally$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$startLiveImmediateReally$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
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
            if (!((com.yunke.home.databinding.FragmentLiveActionBinding) this.this$0.getVb()).btnCoverSwitch.isChecked()) {
                v3_10 = 0;
            } else {
                String v3_9 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.this$0.getVb()).etLiveTitle.getText();
                if (v3_9 == null) {
                } else {
                    v3_10 = v3_9.toString();
                }
            }
            String v1_5;
            if (!((com.yunke.home.databinding.FragmentLiveActionBinding) this.this$0.getVb()).btnCoverSwitch.isChecked()) {
                v1_5 = 0;
            } else {
                if (android.text.TextUtils.isEmpty(com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment.g0(this.this$0))) {
                    v1_5 = String.valueOf(com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment.h0(this.this$0));
                } else {
                    v1_5 = com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment.g0(this.this$0);
                }
            }
            this.this$0.G(v3_10, v1_5, 0);
            return kotlin.l.a;
        }
    }
}
