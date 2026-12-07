package com.yunke.home.ui.liveStream.checker;
public final class RemoteLiveCheckSuccessFragment$a extends android.os.CountDownTimer {
    public final synthetic com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment a;

    public RemoteLiveCheckSuccessFragment$a(com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment p5)
    {
        this.a = p5;
        super(5000, 1000);
        return;
    }

    public static synthetic void a(com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment p0)
    {
        com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment$a.g(p0);
        return;
    }

    public static synthetic void b(com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment p0)
    {
        com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment$a.e(p0);
        return;
    }

    public static synthetic void c(com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment p0)
    {
        com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment$a.f(p0);
        return;
    }

    public static synthetic void d(com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment p0)
    {
        com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment$a.h(p0);
        return;
    }

    public static final void e(com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.api.live.LiveService v0_3 = com.yunke.base.YKAppContext.Companion.getContext().getLiveService();
        int v1_1 = com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment.C(p2);
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
            v1_1 = 0;
        }
        v0_3.startLive(v1_1);
        androidx.fragment.app.FragmentActivity v2_1 = p2.getActivity();
        if (v2_1 != null) {
            v2_1.finish();
        }
        return;
    }

    public static final void f(com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment.E(p2).s();
        com.yunke.api.live.LiveService v0_4 = com.yunke.base.YKAppContext.Companion.getContext().getLiveService();
        int v1_0 = com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment.C(p2);
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
            v1_0 = 0;
        }
        v0_4.stopTask(v1_0);
        androidx.fragment.app.FragmentActivity v2_1 = p2.getActivity();
        if (v2_1 != null) {
            v2_1.finish();
        }
        return;
    }

    public static final void g(com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.api.live.LiveService v0_3 = com.yunke.base.YKAppContext.Companion.getContext().getLiveService();
        int v1_1 = com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment.C(p2);
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
            v1_1 = 0;
        }
        v0_3.startLive(v1_1);
        androidx.fragment.app.FragmentActivity v2_1 = p2.getActivity();
        if (v2_1 != null) {
            v2_1.finish();
        }
        return;
    }

    public static final void h(com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment.E(p2).s();
        com.yunke.api.live.LiveService v0_4 = com.yunke.base.YKAppContext.Companion.getContext().getLiveService();
        int v1_0 = com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment.C(p2);
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
            v1_0 = 0;
        }
        v0_4.stopTask(v1_0);
        androidx.fragment.app.FragmentActivity v2_1 = p2.getActivity();
        if (v2_1 != null) {
            v2_1.finish();
        }
        return;
    }

    public void onFinish()
    {
        String v0_7 = com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment.C(this.a);
        y1.a$a v1_6 = 0;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
            v0_7 = 0;
        }
        if (v0_7.getTaskInfo().getLivePlatform() != com.yunke.api.live.model.LivePlatform.CUSTOM) {
            String v0_6 = com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment.C(this.a);
            if (v0_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
                v0_6 = 0;
            }
            if ((v0_6.getTaskInfo().getLivePlatform() != com.yunke.api.live.model.LivePlatform.WX_VIDEO) || (com.yunke.api.home.h.a.a())) {
                String v0_14 = com.yunke.base.YKAppContext.Companion.getContext().getLiveService();
                com.yunke.home.ui.liveStream.checker.q v3_5 = com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment.C(this.a);
                if (v3_5 != null) {
                    v1_6 = v3_5;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
                }
                v0_14.startLive(v1_6);
                androidx.fragment.app.FragmentActivity v6_4 = this.a.getActivity();
                if (v6_4 != null) {
                    v6_4.finish();
                }
            } else {
                if (this.a.getLifecycle().getCurrentState().isAtLeast(androidx.lifecycle.Lifecycle$State.STARTED)) {
                    String v0_20 = this.a.getString(com.yunke.home.R$string.home_live_check_ready_and_open);
                    y1.a$a v1_10 = this.a.getString(com.yunke.home.R$string.home_live_check_kill_process_hint);
                    com.yunke.home.ui.liveStream.checker.r v2_12 = new StringBuilder();
                    v2_12.append(v0_20);
                    v2_12.append("\n");
                    v2_12.append(v1_10);
                    new y1.a$a(this.a.requireActivity()).j(Boolean.FALSE).a("提示", v2_12.toString(), new com.yunke.home.ui.liveStream.checker.q(this.a), new com.yunke.home.ui.liveStream.checker.r(this.a)).J();
                    return;
                }
            }
        } else {
            if (this.a.getLifecycle().getCurrentState().isAtLeast(androidx.lifecycle.Lifecycle$State.STARTED)) {
                String v0_2 = this.a.getString(com.yunke.home.R$string.home_live_check_ready_and_open);
                y1.a$a v1_2 = this.a.getString(com.yunke.home.R$string.home_live_check_kill_process_hint);
                com.yunke.home.ui.liveStream.checker.r v2_2 = new StringBuilder();
                v2_2.append(v0_2);
                v2_2.append("\n");
                v2_2.append(v1_2);
                new y1.a$a(this.a.requireActivity()).j(Boolean.FALSE).a("提示", v2_2.toString(), new com.yunke.home.ui.liveStream.checker.o(this.a), new com.yunke.home.ui.liveStream.checker.p(this.a)).J();
                return;
            }
        }
        return;
    }

    public void onTick(long p3)
    {
        androidx.appcompat.widget.AppCompatTextView v2_3 = com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment.D(this.a).tvTime;
        String v3_4 = ((p3 / ((long) 1000)) + 1);
        StringBuilder v0_0 = new StringBuilder();
        v0_0.append(v3_4);
        v0_0.append("s");
        v2_3.setText(v0_0.toString());
        return;
    }
}
