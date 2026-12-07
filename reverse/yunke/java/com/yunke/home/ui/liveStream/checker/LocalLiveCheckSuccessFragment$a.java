package com.yunke.home.ui.liveStream.checker;
public final class LocalLiveCheckSuccessFragment$a extends android.os.CountDownTimer {
    public final synthetic com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment a;

    public LocalLiveCheckSuccessFragment$a(com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment p5)
    {
        this.a = p5;
        super(5000, 1000);
        return;
    }

    public static synthetic void a(com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment p0)
    {
        com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment$a.h(p0);
        return;
    }

    public static synthetic void b(com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment p0)
    {
        com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment$a.f(p0);
        return;
    }

    public static synthetic void c(com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment p0)
    {
        com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment$a.e(p0);
        return;
    }

    public static synthetic void d(com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment p0)
    {
        com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment$a.g(p0);
        return;
    }

    public static final void e(com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.home.ui.liveStream.QuickLiveViewModel v0_1 = com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment.E(p2);
        int v1_0 = com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment.C(p2);
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
            v1_0 = 0;
        }
        v0_1.O0(v1_0);
        p2.dismiss();
        return;
    }

    public static final void f(com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment.E(p2).t0();
        com.yunke.api.live.LiveService v0_4 = com.yunke.base.YKAppContext.Companion.getContext().getLiveService();
        int v1_0 = com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment.C(p2);
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
            v1_0 = 0;
        }
        v0_4.stopTask(v1_0);
        p2.dismiss();
        return;
    }

    public static final void g(com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.home.ui.liveStream.QuickLiveViewModel v0_1 = com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment.E(p2);
        int v1_0 = com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment.C(p2);
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
            v1_0 = 0;
        }
        v0_1.O0(v1_0);
        p2.dismiss();
        return;
    }

    public static final void h(com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment.E(p2).t0();
        com.yunke.api.live.LiveService v0_4 = com.yunke.base.YKAppContext.Companion.getContext().getLiveService();
        int v1_0 = com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment.C(p2);
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
            v1_0 = 0;
        }
        v0_4.stopTask(v1_0);
        p2.dismiss();
        return;
    }

    public void onFinish()
    {
        if (this.a.getLifecycle().getCurrentState().isAtLeast(androidx.lifecycle.Lifecycle$State.STARTED)) {
            String v0_2 = com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment.C(this.a);
            com.yunke.home.ui.liveStream.checker.l v1_5 = 0;
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
                v0_2 = 0;
            }
            if (v0_2.getTaskInfo().getLivePlatform() != com.yunke.api.live.model.LivePlatform.CUSTOM) {
                String v0_7 = com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment.C(this.a);
                if (v0_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
                    v0_7 = 0;
                }
                if ((v0_7.getTaskInfo().getLivePlatform() != com.yunke.api.live.model.LivePlatform.WX_VIDEO) || (com.yunke.api.home.h.a.a())) {
                    String v0_14 = com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment.E(this.a);
                    com.yunke.home.ui.liveStream.checker.l v3_5 = com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment.C(this.a);
                    if (v3_5 != null) {
                        v1_5 = v3_5;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
                    }
                    v0_14.O0(v1_5);
                    this.a.dismiss();
                } else {
                    String v0_16 = this.a.getString(com.yunke.home.R$string.home_live_check_ready_and_open);
                    com.yunke.home.ui.liveStream.checker.l v1_9 = this.a.getString(com.yunke.home.R$string.home_live_check_kill_process_hint);
                    com.yunke.home.ui.liveStream.checker.m v2_11 = new StringBuilder();
                    v2_11.append(v0_16);
                    v2_11.append("\n");
                    v2_11.append(v1_9);
                    com.yunke.home.ui.liveStream.checker.m v2_14 = Boolean.FALSE;
                    new y1.a$a(this.a.requireActivity()).n(1).j(v2_14).i(v2_14).a("提示", v2_11.toString(), new com.yunke.home.ui.liveStream.checker.l(this.a), new com.yunke.home.ui.liveStream.checker.m(this.a)).J();
                    return;
                }
            } else {
                String v0_21 = this.a.getString(com.yunke.home.R$string.home_live_check_ready_and_open);
                com.yunke.home.ui.liveStream.checker.l v1_17 = this.a.getString(com.yunke.home.R$string.home_live_check_kill_process_hint);
                com.yunke.home.ui.liveStream.checker.m v2_1 = new StringBuilder();
                v2_1.append(v0_21);
                v2_1.append("\n");
                v2_1.append(v1_17);
                com.yunke.home.ui.liveStream.checker.m v2_4 = Boolean.FALSE;
                new y1.a$a(this.a.requireActivity()).j(v2_4).n(1).i(v2_4).a("提示", v2_1.toString(), new com.yunke.home.ui.liveStream.checker.j(this.a), new com.yunke.home.ui.liveStream.checker.k(this.a)).J();
                return;
            }
        }
        return;
    }

    public void onTick(long p3)
    {
        androidx.appcompat.widget.AppCompatTextView v2_3 = com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment.D(this.a).tvTime;
        String v3_4 = ((p3 / ((long) 1000)) + 1);
        StringBuilder v0_0 = new StringBuilder();
        v0_0.append(v3_4);
        v0_0.append("s");
        v2_3.setText(v0_0.toString());
        return;
    }
}
