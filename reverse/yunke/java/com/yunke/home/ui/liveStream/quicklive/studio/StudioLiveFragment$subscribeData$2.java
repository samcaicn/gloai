package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioLiveFragment$subscribeData$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment this$0;

    public StudioLiveFragment$subscribeData$2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public static synthetic void a(j4.a p0)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$subscribeData$2.invoke$lambda$1(p0);
        return;
    }

    public static synthetic void b(j4.a p0)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$subscribeData$2.invoke$lambda$0(p0);
        return;
    }

    private static final void invoke$lambda$0(j4.a p0)
    {
        if (p0 != null) {
            p0.invoke();
        }
        return;
    }

    private static final void invoke$lambda$1(j4.a p0)
    {
        if (p0 != null) {
            p0.invoke();
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p8)
    {
        if (!(p8 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p8, com.android.lib.base.data.a.a)) {
                if (!(p8 instanceof p.a)) {
                    if ((p8 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.T0(this.this$0, 0);
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.U0(this.this$0, 0);
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.S0(this.this$0, 0);
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.V0(this.this$0, 0);
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.N0(this.this$0, 0);
                    }
                } else {
                    this.this$0.dismissLoadingDialog();
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.O0(this.this$0, ((String) ((p.a) p8).c()));
                    if (!com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.t0(this.this$0)) {
                        if (!com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.u0(this.this$0)) {
                            if (!com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.s0(this.this$0)) {
                                if (!com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.v0(this.this$0)) {
                                    android.content.Context v7_9 = this.this$0.requireContext();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_9, "requireContext(...)");
                                    com.android.lib.base.utils.l.a.d(v7_9, "保存成功");
                                    return;
                                } else {
                                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.V0(this.this$0, 0);
                                    com.android.lib.base.fragment.tools.b.c(this.this$0, 0, 1, 0);
                                    com.android.lib.base.utils.l v8_25 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.k0(this.this$0);
                                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.N0(this.this$0, 0);
                                    android.content.Context v7_11 = this.this$0.getView();
                                    if (v7_11 != null) {
                                        v7_11.post(new com.yunke.home.ui.liveStream.quicklive.studio.f0(v8_25));
                                        return;
                                    }
                                }
                            } else {
                                com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.S0(this.this$0, 0);
                                com.yunke.home.ui.liveStream.quicklive.studio.f0 v0_30 = this.this$0.N1();
                                android.content.Context v7_13 = this.this$0.requireContext();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_13, "requireContext(...)");
                                v0_30.launch(com.yunke.home.ui.remotescript.RoomLiveScriptActivity.Companion.createIntent(v7_13, ((String) ((p.a) p8).c())));
                                return;
                            }
                        } else {
                            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.U0(this.this$0, 0);
                            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.W(this.this$0, ((String) ((p.a) p8).c()));
                            return;
                        }
                    } else {
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.T0(this.this$0, 0);
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.X(this.this$0, ((String) ((p.a) p8).c()));
                        return;
                    }
                }
            } else {
                this.this$0.showLoadingDialog();
                return;
            }
        } else {
            this.this$0.dismissLoadingDialog();
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.T0(this.this$0, 0);
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.U0(this.this$0, 0);
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.S0(this.this$0, 0);
            String v5_0 = "保存失败";
            if (!com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.v0(this.this$0)) {
                android.content.Context v7_4 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "requireContext(...)");
                com.android.lib.base.utils.l v8_6 = ((p.b) p8).a().getMessage();
                if (v8_6 != null) {
                    v5_0 = v8_6;
                }
                com.android.lib.base.utils.l.a.d(v7_4, v5_0);
                return;
            } else {
                com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.V0(this.this$0, 0);
                android.content.Context v6_1 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "requireContext(...)");
                com.android.lib.base.utils.l v8_10 = ((p.b) p8).a().getMessage();
                if (v8_10 != null) {
                    v5_0 = v8_10;
                }
                com.android.lib.base.utils.l.a.d(v6_1, v5_0);
                com.android.lib.base.fragment.tools.b.c(this.this$0, 0, 1, 0);
                com.android.lib.base.utils.l v8_13 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.k0(this.this$0);
                com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.N0(this.this$0, 0);
                android.content.Context v7_6 = this.this$0.getView();
                if (v7_6 != null) {
                    v7_6.post(new com.yunke.home.ui.liveStream.quicklive.studio.e0(v8_13));
                    return;
                }
            }
        }
        return;
    }
}
