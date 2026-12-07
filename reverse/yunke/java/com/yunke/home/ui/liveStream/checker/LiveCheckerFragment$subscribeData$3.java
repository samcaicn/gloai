package com.yunke.home.ui.liveStream.checker;
final class LiveCheckerFragment$subscribeData$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.checker.LiveCheckerFragment this$0;

    public LiveCheckerFragment$subscribeData$3(com.yunke.home.ui.liveStream.checker.LiveCheckerFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p13)
    {
        com.yunke.api.live.model.LiveInfo v3_1 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p13, com.android.lib.base.data.a.a)) {
            if (!(p13 instanceof p.a)) {
                if ((p13 instanceof p.b)) {
                    com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.H(this.this$0).s();
                    String v1_0 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
                    com.yunke.home.ui.liveStream.checker.LiveCheckerFragment v12_9 = Boolean.FALSE;
                    String v1_11 = 0;
                    new y1.a$a(this.this$0.requireContext()).i(v12_9).p(v12_9).h(0).n(1).o(v1_11).k(v1_11).j(v12_9).d(new com.yunke.home.ui.dialog.CommonDialog(v1_0, "错误", "图层初始化失败，请确保网络正常后，重启导播台", 0, 0, "立即重启导播台", 0, new com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$subscribeData$3$dialogView$1(this.this$0), 0, 336, 0)).J();
                }
                return;
            } else {
                if (!((Boolean) ((p.a) p13).c()).booleanValue()) {
                    com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.G(this.this$0).tvTitle.setText(this.this$0.getString(com.yunke.home.R$string.home_live_checker_title_error));
                    com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.G(this.this$0).tvWaitingTime.setText(this.this$0.getString(com.yunke.home.R$string.home_live_checker_waite_failed));
                    com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.G(this.this$0).layoutMain.setBackgroundTintList(android.content.res.ColorStateList.valueOf(this.this$0.getResources().getColor(com.yunke.home.R$color.color_white)));
                    com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.G(this.this$0).baseListLayout.setBackgroundTintList(android.content.res.ColorStateList.valueOf(this.this$0.getResources().getColor(com.yunke.home.R$color.color_f5)));
                    com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.G(this.this$0).ivImg.setImageResource(com.yunke.home.R$drawable.ic_live_checker_img_faile);
                    com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment v13_9 = com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.G(this.this$0).btnCancel;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_9, "btnCancel");
                    x.c.e(v13_9);
                    com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment v13_12 = com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.G(this.this$0).slBtnCancel;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_12, "slBtnCancel");
                    x.c.r(v13_12);
                    com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.H(this.this$0).s();
                    return;
                } else {
                    com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.G(this.this$0).tvTitle.setText(this.this$0.getString(com.yunke.home.R$string.home_live_checker_title));
                    com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.G(this.this$0).tvWaitingTime.setText(this.this$0.getString(com.yunke.home.R$string.home_live_checker_waite_success));
                    com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.G(this.this$0).layoutMain.setBackgroundTintList(0);
                    com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.G(this.this$0).baseListLayout.setBackgroundTintList(0);
                    com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.G(this.this$0).ivImg.setImageResource(com.yunke.home.R$drawable.ic_live_checker_img);
                    com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment v13_32 = com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.G(this.this$0).btnCancel;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_32, "btnCancel");
                    x.c.e(v13_32);
                    com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment v13_35 = com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.G(this.this$0).slBtnCancel;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_35, "slBtnCancel");
                    x.c.e(v13_35);
                    if (!(this.this$0.getActivity() instanceof com.yunke.home.ui.liveStream.checker.TimerLiveCheckerActivity)) {
                        com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment v13_40 = com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.F(this.this$0);
                        if (v13_40 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
                            v13_40 = 0;
                        }
                        if (!v13_40.getTaskInfo().isLiveStudio()) {
                            String v1_2 = com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.F(this.this$0);
                            if (v1_2 != null) {
                                v3_1 = v1_2;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
                            }
                            com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment.Companion.build(v3_1).show(this.this$0.getParentFragmentManager(), "LocalLiveCheckSuccessFragment");
                        } else {
                            String v1_5 = com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.F(this.this$0);
                            if (v1_5 != null) {
                                v3_1 = v1_5;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
                            }
                            com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment.Companion.build(v3_1).show(this.this$0.getParentFragmentManager(), "LocalLiveCheckSuccessForStudioFragment");
                        }
                    } else {
                        String v1_8 = com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.F(this.this$0);
                        if (v1_8 != null) {
                            v3_1 = v1_8;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
                        }
                        com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment.Companion.build(v3_1).show(this.this$0.getParentFragmentManager(), "RemoteLiveCheckSuccessFragment");
                    }
                    this.this$0.dismiss();
                    return;
                }
            }
        } else {
            com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.G(this.this$0).tvTitle.setText(this.this$0.getString(com.yunke.home.R$string.home_live_checker_title));
            com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.G(this.this$0).tvWaitingTime.setText(this.this$0.getString(com.yunke.home.R$string.home_live_checker_waiting, new Object[] {Integer.valueOf(5)})));
            com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.G(this.this$0).layoutMain.setBackgroundTintList(0);
            com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.G(this.this$0).baseListLayout.setBackgroundTintList(0);
            com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.G(this.this$0).ivImg.setImageResource(com.yunke.home.R$drawable.ic_live_checker_img);
            com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment v13_68 = com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.G(this.this$0).btnCancel;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_68, "btnCancel");
            x.c.r(v13_68);
            com.yunke.home.ui.liveStream.checker.LiveCheckerFragment v12_6 = com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.G(this.this$0).slBtnCancel;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_6, "slBtnCancel");
            x.c.e(v12_6);
            return;
        }
    }
}
