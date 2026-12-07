package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioLiveFragment$loadSavedConfig$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment this$0;

    public StudioLiveFragment$loadSavedConfig$1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, java.util.List p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$loadSavedConfig$1.invoke$lambda$8(p0, p1);
        return;
    }

    private static final void invoke$lambda$8(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$otherComponents");
        if (p3.l != null) {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$loadSavedConfig$1$5$1 v0_2 = p3.J1(((com.yunke.home.databinding.FragmentStudioLiveBinding) p3.getVb()).displayView.getWidth());
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$loadSavedConfig$1$5$restoreLayers$1 v1_1 = new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$loadSavedConfig$1$5$restoreLayers$1(p3, p4);
            if ((p3.U1() == ((Number) v0_2.getFirst()).intValue()) && (p3.S1() == ((Number) v0_2.getSecond()).intValue())) {
                v1_1.invoke();
                return;
            } else {
                p3.T1().l0(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$loadSavedConfig$1$5$1(v1_1, p3));
            }
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.api.studio.model.StudioLiveConfig) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.api.studio.model.StudioLiveConfig p9)
    {
        int v1_26;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "config");
        int v1_25 = new StringBuilder();
        v1_25.append("loadSavedConfig:");
        v1_25.append(p9);
        com.yunke.api.studio.model.ScriptComponent v3_0 = new Object[0];
        timber.log.Timber.a.a(v1_25.toString(), v3_0);
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.R0(this.this$0, p9.getRoomType());
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.o1(this.this$0);
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.H0(this.this$0, p9.getCoverUrl());
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.L0(this.this$0, p9.getLiveTitle());
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v0_27 = this.this$0;
        com.yunke.api.studio.model.ScriptComponent v3_2 = 0;
        if (!p9.getCoverSwitchMigrated()) {
            int v1_23 = p9.isCoverEnabled();
            java.util.ArrayList v4_4 = Boolean.valueOf(v1_23);
            if (v1_23 == 0) {
                v4_4 = 0;
            }
            int v1_24;
            if (v4_4 == null) {
                v1_24 = 1;
            } else {
                v1_24 = v4_4.booleanValue();
            }
            v1_26 = Boolean.valueOf(v1_24);
        } else {
            v1_26 = Boolean.valueOf(p9.isCoverEnabled());
        }
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.G0(v0_27, v1_26);
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.E0(this.this$0, p9.getBackgroundPath());
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.m1(this.this$0, p9.getLiveRadio(), p9.getMicVolume(), 0);
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v0_31 = p9.getComponents().iterator();
        while (v0_31.hasNext()) {
            int v1_31 = v0_31.next();
            if ((((com.yunke.api.studio.model.BaseComponent) v1_31) instanceof com.yunke.api.studio.model.AudioComponent)) {
            }
            int v1_32;
            if (!(v1_31 instanceof com.yunke.api.studio.model.AudioComponent)) {
                v1_32 = 0;
            } else {
                v1_32 = ((com.yunke.api.studio.model.AudioComponent) v1_31);
            }
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v0_34 = p9.getComponents().iterator();
            while (v0_34.hasNext()) {
                boolean v2_11 = v0_34.next();
                if ((((com.yunke.api.studio.model.BaseComponent) v2_11) instanceof com.yunke.api.studio.model.BGMusicComponent)) {
                }
                boolean v2_12;
                if (!(v2_11 instanceof com.yunke.api.studio.model.BGMusicComponent)) {
                    v2_12 = 0;
                } else {
                    v2_12 = ((com.yunke.api.studio.model.BGMusicComponent) v2_11);
                }
                com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v0_37 = p9.getComponents().iterator();
                while (v0_37.hasNext()) {
                    java.util.ArrayList v4_1 = v0_37.next();
                    if ((((com.yunke.api.studio.model.BaseComponent) v4_1) instanceof com.yunke.api.studio.model.ScriptComponent)) {
                    }
                    if ((v4_1 instanceof com.yunke.api.studio.model.ScriptComponent)) {
                        v3_2 = ((com.yunke.api.studio.model.ScriptComponent) v4_1);
                    }
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v0_2 = p9.getComponents();
                    java.util.ArrayList v4_3 = new java.util.ArrayList();
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v0_3 = v0_2.iterator();
                    while (v0_3.hasNext()) {
                        com.yunke.home.ui.liveStream.quicklive.studio.view.AudioEngine v5_11 = v0_3.next();
                        boolean v6_2 = ((com.yunke.api.studio.model.BaseComponent) v5_11);
                        if ((!(v6_2 instanceof com.yunke.api.studio.model.AudioComponent)) && ((!(v6_2 instanceof com.yunke.api.studio.model.BGMusicComponent)) && (!(v6_2 instanceof com.yunke.api.studio.model.ScriptComponent)))) {
                            v4_3.add(v5_11);
                        }
                    }
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.F0(this.this$0, com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.Companion.fromSize(p9.getCanvasWidth(), p9.getCanvasHeight()));
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.l1(this.this$0);
                    if (v1_32 != 0) {
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v0_7 = this.this$0;
                        if (com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.Z(v0_7) == null) {
                            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.C0(v0_7, new com.yunke.home.ui.liveStream.quicklive.studio.view.AudioEngine(v0_7));
                            com.yunke.home.ui.liveStream.quicklive.studio.view.AudioEngine v5_9 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.Z(v0_7);
                            if (v5_9 != null) {
                                v5_9.p();
                            }
                        }
                        com.yunke.home.ui.liveStream.quicklive.studio.view.AudioEngine v5_10 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.Z(v0_7);
                        if (v5_10 != null) {
                            v5_10.u(v1_32);
                        }
                        v0_7.B3();
                    }
                    if (v2_12) {
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v0_8 = this.this$0;
                        if (com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.a0(v0_8) == null) {
                            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.D0(v0_8, new com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine(v0_8));
                            int v1_4 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.a0(v0_8);
                            if (v1_4 != 0) {
                                v1_4.p();
                            }
                        }
                        int v1_5 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.a0(v0_8);
                        if (v1_5 != 0) {
                            v1_5.u(v2_12);
                        }
                        v0_8.C3();
                    }
                    if (v3_2 != null) {
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v0_9 = this.this$0;
                        if (com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.p0(v0_9) == null) {
                            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.W0(v0_9, new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine(v0_9));
                            int v1_9 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.p0(v0_9);
                            if (v1_9 != 0) {
                                v1_9.t();
                            }
                        }
                        int v1_10 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.p0(v0_9);
                        if (v1_10 != 0) {
                            v1_10.z(v3_2);
                        }
                        v0_9.L3();
                    }
                    ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.this$0.getVb()).getRoot().post(new com.yunke.home.ui.liveStream.quicklive.studio.d0(this.this$0, v4_3));
                    this.this$0.b2().O(p9.getDurationByComponentId(), p9.getCustomDuration());
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v0_19 = p9.getShopCarRule();
                    if (v0_19 != null) {
                        int v1_13 = this.this$0;
                        v0_19.setLiveType(v1_13.W1());
                        v1_13.b2().R(v0_19);
                    }
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v0_20 = p9.getCommentReplayItems();
                    if (v0_20 != null) {
                        this.this$0.b2().N(v0_20, p9.isRemoteReply());
                    }
                    this.this$0.b2().o(p9.getInteractionReplyVoiceRatio());
                    this.this$0.b2().s(p9.getUserActionReplyVoiceRatio());
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.Y0(this.this$0, p9);
                    this.this$0.F3();
                    this.this$0.J3();
                    this.this$0.M3();
                    this.this$0.E3();
                    this.this$0.dismissLoadingDialog();
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.S(this.this$0);
                    return;
                }
                v4_1 = 0;
            }
            v2_11 = 0;
        }
        v1_31 = 0;
    }
}
