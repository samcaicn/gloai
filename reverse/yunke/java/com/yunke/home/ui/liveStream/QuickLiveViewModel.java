package com.yunke.home.ui.liveStream;
public final class QuickLiveViewModel extends com.yunke.home.ui.liveStream.BaseLiveViewModel {
    public final androidx.lifecycle.MutableLiveData A;
    public final androidx.lifecycle.MutableLiveData B;
    public final androidx.lifecycle.MutableLiveData C;
    public final androidx.lifecycle.MutableLiveData D;
    public final androidx.lifecycle.MutableLiveData E;
    public com.yunke.home.model.vo.ShopCarRuleVO F;
    public String G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public final androidx.lifecycle.MutableLiveData M;
    public final com.android.lib.base.utils.common.SingleLiveData N;
    public boolean O;
    public int P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public final com.android.lib.base.utils.common.SingleLiveData U;
    public com.yunke.api.live.model.DurationUseType V;
    public com.yunke.api.live.model.AudioSourceType W;
    public java.util.HashMap X;
    public int Y;
    public com.yunke.home.model.response.DigitalStreamInfoData Z;
    public int a0;
    public final androidx.lifecycle.MutableLiveData b0;
    public final kotlin.c c0;
    public final kotlin.c d0;
    public final kotlin.c e0;
    public com.yunke.api.live.model.LivePlatform i;
    public com.yunke.api.live.model.LiveType j;
    public final kotlin.c k;
    public final kotlin.c l;
    public final com.yunke.home.data.l m;
    public final androidx.lifecycle.MutableLiveData n;
    public final androidx.lifecycle.MutableLiveData o;
    public final androidx.lifecycle.MutableLiveData p;
    public java.util.List q;
    public java.util.List r;
    public java.util.List s;
    public java.util.List t;
    public java.util.List u;
    public com.yunke.api.live.model.RatioType v;
    public java.util.List w;
    public com.yunke.api.live.model.PasterPlayMode x;
    public java.util.List y;
    public java.util.List z;

    public QuickLiveViewModel(androidx.lifecycle.SavedStateHandle p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "handle");
        kotlin.c v2_25 = p2.get("live_platform");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_25);
        this.i = ((com.yunke.api.live.model.LivePlatform) v2_25);
        this.j = com.yunke.api.live.model.LiveType.LIVE_VIDEO;
        this.k = kotlin.d.a(com.yunke.home.ui.liveStream.QuickLiveViewModel$homeRepository$2.INSTANCE);
        this.l = kotlin.d.a(com.yunke.home.ui.liveStream.QuickLiveViewModel$liveTaskRepository$2.INSTANCE);
        this.m = new com.yunke.home.data.l();
        this.n = new com.android.lib.base.utils.common.SingleLiveData();
        this.o = new com.android.lib.base.utils.common.SingleLiveData();
        this.p = new com.android.lib.base.utils.common.SingleLiveData();
        this.v = com.yunke.api.live.model.RatioType.RATIO_SOURCE;
        this.A = new androidx.lifecycle.MutableLiveData();
        this.B = new androidx.lifecycle.MutableLiveData();
        this.C = new androidx.lifecycle.MutableLiveData();
        this.D = new androidx.lifecycle.MutableLiveData();
        this.E = new androidx.lifecycle.MutableLiveData();
        this.L = 1;
        this.M = new androidx.lifecycle.MutableLiveData();
        this.N = new com.android.lib.base.utils.common.SingleLiveData();
        this.U = new com.android.lib.base.utils.common.SingleLiveData();
        this.V = com.yunke.api.live.model.DurationUseType.USE_BACK_VIDEO_DURATION;
        this.W = com.yunke.api.live.model.AudioSourceType.FRONT;
        this.a0 = 2;
        this.b0 = new androidx.lifecycle.MutableLiveData();
        this.c0 = kotlin.d.a(com.yunke.home.ui.liveStream.QuickLiveViewModel$greenLevel$2.INSTANCE);
        this.d0 = kotlin.d.a(com.yunke.home.ui.liveStream.QuickLiveViewModel$getGreenMin$2.INSTANCE);
        this.e0 = kotlin.d.a(com.yunke.home.ui.liveStream.QuickLiveViewModel$getGreenMax$2.INSTANCE);
        return;
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData A(com.yunke.home.ui.liveStream.QuickLiveViewModel p0)
    {
        return p0.N;
    }

    public static synthetic void E0(com.yunke.home.ui.liveStream.QuickLiveViewModel p6, java.util.List p7, boolean p8, boolean p9, com.yunke.home.model.response.DigitalStreamInfoData p10, int p11, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p8 = 0;
        }
        if ((p12 & 4) != 0) {
            p9 = 1;
        }
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        if ((p12 & 16) != 0) {
            p11 = 2;
        }
        p6.D0(p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic java.util.List J(com.yunke.home.ui.liveStream.QuickLiveViewModel p0, boolean p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.I(p1, p2);
    }

    private final com.yunke.home.data.HomeRepository W()
    {
        return ((com.yunke.home.data.HomeRepository) this.k.getValue());
    }

    public static final synthetic com.yunke.home.data.HomeRepository t(com.yunke.home.ui.liveStream.QuickLiveViewModel p0)
    {
        return p0.W();
    }

    public static final synthetic com.yunke.home.data.LiveTaskRepository u(com.yunke.home.ui.liveStream.QuickLiveViewModel p0)
    {
        return p0.Z();
    }

    public static final synthetic com.yunke.api.live.model.LiveType v(com.yunke.home.ui.liveStream.QuickLiveViewModel p0)
    {
        return p0.j;
    }

    public static final synthetic com.yunke.home.data.l w(com.yunke.home.ui.liveStream.QuickLiveViewModel p0)
    {
        return p0.m;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData x(com.yunke.home.ui.liveStream.QuickLiveViewModel p0)
    {
        return p0.o;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData y(com.yunke.home.ui.liveStream.QuickLiveViewModel p0)
    {
        return p0.n;
    }

    public static synthetic void y0(com.yunke.home.ui.liveStream.QuickLiveViewModel p1, java.util.List p2, boolean p3, boolean p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        p1.x0(p2, p3, p4);
        return;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData z(com.yunke.home.ui.liveStream.QuickLiveViewModel p0)
    {
        return p0.M;
    }

    public final void A0(java.util.List p3, com.yunke.api.live.model.PasterPlayMode p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "pasterSceneList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "pasterPlayMode");
        this.x = p4;
        this.w = p3;
        String v0_4 = new StringBuilder();
        v0_4.append("保存已选择的贴片：");
        v0_4.append(p3);
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.a(v0_4.toString(), v1_1);
        this.E.setValue(Integer.valueOf(p3.size()));
        return;
    }

    public final Object B(long p51, com.yunke.api.live.model.LivePlatform p53, com.yunke.api.live.model.LiveType p54, String p55, String p56, com.yunke.api.live.model.MixWindowParam p57, kotlin.coroutines.c p58)
    {
        boolean v2_9;
        com.yunke.api.live.model.LiveInfo v1_0 = this.m;
        com.yunke.home.model.db.table.PasterLayerConfigEntity v6_2 = this.t;
        Object v7_2 = this.u;
        int v8_5 = this.q;
        java.util.List v9_2 = this.r;
        int v10_1 = this.w;
        int v11_1 = this.x;
        String v3_13 = com.yunke.api.live.model.LiveType.LIVE_STUDIO;
        if (this.j != v3_13) {
            boolean v2_7 = ((Integer) this.N().getValue());
            if (!v2_7) {
                v2_7 = d4.a.c(0);
            }
            v2_9 = v2_7.intValue();
        } else {
            v2_9 = this.K;
        }
        String v3_8;
        if (this.j != v3_13) {
            v3_8 = this.V;
        } else {
            v3_8 = com.yunke.api.live.model.DurationUseType.CUSTOM;
        }
        com.yunke.api.live.model.MixWindowParam v15_1;
        if (!this.T) {
            v15_1 = com.yunke.api.live.model.GreenMattingType.NONE;
        } else {
            v15_1 = com.yunke.api.live.model.GreenMattingType.GREEN_MATTING;
        }
        com.yunke.api.live.model.LiveInfo v1_2 = v1_0.h(p51, p53, p54, v6_2, v7_2, v8_5, v9_2, v10_1, v11_1, p55, p56, v2_9, p57, this.W, v3_8, this.G, this.v, this.X, this.S, v15_1);
        if (v1_2 != null) {
            java.util.List v5_6;
            String v3_11 = new com.google.gson.Gson();
            java.util.List v5_3 = v1_2.getDuration();
            Object v7_3 = this.K;
            int v8_7 = new StringBuilder();
            v8_7.append("customDurationSecond:");
            v8_7.append(v5_3);
            v8_7.append("， customDuration：");
            v8_7.append(v7_3);
            com.yunke.home.model.db.table.PasterLayerConfigEntity v6_4 = new Object[0];
            timber.log.Timber.a.a(v8_7.toString(), v6_4);
            int v4_6 = this.y;
            if (v4_6 == 0) {
                v5_6 = this.m.r(this.z);
            } else {
                v5_6 = new java.util.ArrayList();
                int v4_7 = v4_6.iterator();
                while (v4_7.hasNext()) {
                    com.yunke.home.model.db.table.PasterLayerConfigEntity v6_1 = ((com.yunke.home.model.db.table.PasterLayerConfigEntity) v4_7.next());
                    try {
                        java.util.List v9_1 = ((java.util.List) v3_11.fromJson(v6_1.getConfigJson(), new com.yunke.home.ui.liveStream.QuickLiveViewModel$buildLiveInfo$2$list$1().getType()));
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v9_1);
                        int v8_4 = new com.yunke.api.live.model.LayerConfigScene(v9_1, v6_1.getCanvasWidth(), v6_1.getCanvasHeight(), 0, 8, 0);
                    } catch (Exception) {
                        v8_4 = 0;
                    }
                    if (v8_4 != 0) {
                        v5_6.add(v8_4);
                    }
                }
            }
            String v3_5;
            v1_2.setPasterLayerConfigs(v5_6);
            com.yunke.api.rpa.model.InteractionNewRule v28 = com.yunke.home.data.l.p(this.m, this.c(), this.j(), 0, 4, 0);
            String v27 = this.g();
            com.yunke.api.rpa.model.ShopCarRule v29 = this.m.g(this.F);
            boolean v2_1 = this.a0;
            String v3_2 = com.yunke.home.ui.liveStream.QuickLiveViewModel$a.c[p53.ordinal()];
            if (v3_2 == 1) {
                v3_5 = this.W().s().getPackageName();
            } else {
                if (v3_2 == 2) {
                    v3_5 = this.W().t().getPackageName();
                } else {
                    v3_5 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformPackage(p53);
                }
            }
            com.yunke.api.live.model.LiveInfo v1_1 = new com.yunke.api.live.model.LiveInfo(v1_2, 0, 0, v27, v28, v29, 0, 0, 0, 0, 0, 0, 0, v2_1, v3_5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16752578, 0);
            v1_1.setInteractionReplyVoiceRatio(this.d());
            v1_1.setUserActionReplyVoiceRatio(this.i());
            if (v1_1.getTaskInfo().isLiveAction()) {
                v1_1.setInteractionAudioPlayMode(this.L);
            }
            return v1_1;
        } else {
            return 0;
        }
    }

    public final void B0(java.util.List p3, com.yunke.api.live.model.PasterPlayMode p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "pasterSceneList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "pasterPlayMode");
        this.x = p4;
        this.z = p3;
        this.y = 0;
        String v0_1 = new StringBuilder();
        v0_1.append("保存云端贴片：");
        v0_1.append(p3);
        Object[] v1_2 = new Object[0];
        timber.log.Timber.a.a(v0_1.toString(), v1_2);
        this.E.setValue(Integer.valueOf(p3.size()));
        return;
    }

    public final androidx.lifecycle.LiveData C()
    {
        return this.p;
    }

    public final void C0(java.util.List p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "ttsInfoList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "audioLibraries");
        this.P = 2;
        this.t = p4;
        this.s = p3;
        this.C.setValue(Integer.valueOf(p3.size()));
        if ((this.V == com.yunke.api.live.model.DurationUseType.CUSTOM) && (this.C.getValue() == null)) {
            this.V = com.yunke.api.live.model.DurationUseType.USE_AUDIO_DURATION;
        }
        this.S0();
        Object[] v0_6 = new StringBuilder();
        v0_6.append("保存已选择的TTS音频：");
        v0_6.append(p3);
        Object[] v0_8 = new Object[0];
        timber.log.Timber.a.a(v0_6.toString(), v0_8);
        com.yunke.home.model.vo.ShopCarRuleVO v2_1 = this.F;
        if (v2_1 != null) {
            v2_1.clearMaterialType();
        }
        return;
    }

    public final androidx.lifecycle.LiveData D()
    {
        return this.o;
    }

    public final void D0(java.util.List p2, boolean p3, boolean p4, com.yunke.home.model.response.DigitalStreamInfoData p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "videoLibraries");
        if (p5 != null) {
            this.u0(p5);
            this.w0(p6);
        } else {
            this.w0(2);
            this.Z = 0;
        }
        if (p4 == null) {
            String v6_2 = new StringBuilder();
            v6_2.append("保存已选择的前景视频：");
            v6_2.append(p2);
            Object[] v5_1 = new Object[0];
            timber.log.Timber.a.a(v6_2.toString(), v5_1);
            this.R = p3;
            this.r = p2;
            this.B.setValue(Integer.valueOf(p2.size()));
            this.S0();
            com.yunke.home.model.vo.ShopCarRuleVO v1_1 = this.F;
            if (v1_1 != null) {
                v1_1.clearMaterialType();
            }
        } else {
            this.Q = p3;
            this.q = p2;
            timber.log.Timber$a v4_3 = new StringBuilder();
            v4_3.append("保存已选择的背景视频：");
            v4_3.append(p2);
            Object[] v5_2 = new Object[0];
            timber.log.Timber.a.a(v4_3.toString(), v5_2);
            this.A.setValue(Integer.valueOf(p2.size()));
            this.S0();
            com.yunke.home.model.vo.ShopCarRuleVO v1_2 = this.F;
            if (v1_2 != null) {
                v1_2.clearMaterialType();
                return;
            }
        }
        return;
    }

    public final androidx.lifecycle.LiveData E()
    {
        return this.n;
    }

    public final int F()
    {
        return this.P;
    }

    public final void F0(boolean p1)
    {
        this.T = p1;
        return;
    }

    public final com.yunke.api.live.model.AudioSourceType G()
    {
        return this.W;
    }

    public final void G0(int p1)
    {
        this.Y = p1;
        return;
    }

    public final java.util.List H()
    {
        return this.q;
    }

    public final void H0(int p1)
    {
        this.L = p1;
        return;
    }

    public final java.util.List I(boolean p1, boolean p2)
    {
        if (!p2) {
            if (!p1) {
                if (this.O) {
                    return kotlin.collections.o.j();
                } else {
                    java.util.List v0_1 = this.t;
                    if (v0_1 == null) {
                        v0_1 = kotlin.collections.o.j();
                    }
                    return v0_1;
                }
            } else {
                if (!this.O) {
                    return kotlin.collections.o.j();
                } else {
                    java.util.List v0_3 = this.t;
                    if (v0_3 == null) {
                        v0_3 = kotlin.collections.o.j();
                    }
                    return v0_3;
                }
            }
        } else {
            java.util.List v0_4 = this.u;
            if (v0_4 == null) {
                v0_4 = kotlin.collections.o.j();
            }
            return v0_4;
        }
    }

    public final void I0(java.util.HashMap p1)
    {
        this.X = p1;
        return;
    }

    public final void J0(com.yunke.api.live.model.LiveType p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveType");
        this.j = p2;
        switch (com.yunke.home.ui.liveStream.QuickLiveViewModel$a.a[p2.ordinal()]) {
            case 1:
            case 2:
                com.yunke.api.live.model.DurationUseType v2_12 = this.t;
                if ((v2_12 != null) && (!v2_12.isEmpty())) {
                    this.W = com.yunke.api.live.model.AudioSourceType.CUSTOM;
                } else {
                    this.W = com.yunke.api.live.model.AudioSourceType.BACK;
                }
                this.V = com.yunke.api.live.model.DurationUseType.USE_BACK_VIDEO_DURATION;
                return;
            case 3:
                this.W = com.yunke.api.live.model.AudioSourceType.CUSTOM;
                this.V = com.yunke.api.live.model.DurationUseType.CUSTOM;
                return;
            case 4:
            case 5:
                com.yunke.api.live.model.DurationUseType v2_5 = this.t;
                if ((v2_5 != null) && (!v2_5.isEmpty())) {
                    this.W = com.yunke.api.live.model.AudioSourceType.CUSTOM;
                } else {
                    this.W = com.yunke.api.live.model.AudioSourceType.BACK;
                }
                this.V = com.yunke.api.live.model.DurationUseType.USE_BACK_VIDEO_DURATION;
                return;
            case 6:
                com.yunke.api.live.model.DurationUseType v2_19 = this.t;
                if ((v2_19 != null) && (!v2_19.isEmpty())) {
                    this.W = com.yunke.api.live.model.AudioSourceType.CUSTOM;
                } else {
                    this.W = com.yunke.api.live.model.AudioSourceType.FRONT;
                }
                this.V = com.yunke.api.live.model.DurationUseType.USE_FRONT_VIDEO_DURATION;
                return;
            default:
                return;
        }
    }

    public final int K()
    {
        return this.Y;
    }

    public final void K0(boolean p1)
    {
        this.S = p1;
        return;
    }

    public final java.util.List L(boolean p1, boolean p2)
    {
        if (p2) {
            if (!p1) {
                if (this.Q) {
                    return kotlin.collections.o.j();
                } else {
                    java.util.List v0_1 = this.q;
                    if (v0_1 == null) {
                        v0_1 = kotlin.collections.o.j();
                    }
                    return v0_1;
                }
            } else {
                if (!this.Q) {
                    return kotlin.collections.o.j();
                } else {
                    java.util.List v0_3 = this.q;
                    if (v0_3 == null) {
                        v0_3 = kotlin.collections.o.j();
                    }
                    return v0_3;
                }
            }
        } else {
            if (!p1) {
                if (this.R) {
                    return kotlin.collections.o.j();
                } else {
                    java.util.List v0_5 = this.r;
                    if (v0_5 == null) {
                        v0_5 = kotlin.collections.o.j();
                    }
                    return v0_5;
                }
            } else {
                if (!this.R) {
                    return kotlin.collections.o.j();
                } else {
                    java.util.List v0_7 = this.r;
                    if (v0_7 == null) {
                        v0_7 = kotlin.collections.o.j();
                    }
                    return v0_7;
                }
            }
        }
    }

    public final void L0(com.yunke.api.live.model.RatioType p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.v = p2;
        return;
    }

    public final int M()
    {
        return this.K;
    }

    public final void M0(String p1)
    {
        this.G = p1;
        return;
    }

    public final androidx.lifecycle.LiveData N()
    {
        return this.U;
    }

    public final void N0(com.yunke.home.model.vo.ShopCarRuleVO p1)
    {
        this.F = p1;
        return;
    }

    public final com.yunke.api.live.model.DurationUseType O()
    {
        return this.V;
    }

    public final void O0(com.yunke.api.live.model.LiveInfo p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "liveInfo");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.QuickLiveViewModel$startLive$1(this, p8, 0), 3, 0);
        return;
    }

    public final java.util.List P()
    {
        return this.r;
    }

    public final void P0(String p8, String p9, com.yunke.api.live.model.MixWindowParam p10)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.QuickLiveViewModel$submitLocalImmediateTask2Server$1(this, p8, p9, p10, 0), 3, 0);
        return;
    }

    public final int Q()
    {
        return ((Number) this.e0.getValue()).intValue();
    }

    public final void Q0(com.yunke.api.live.model.LiveInfo p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "liveInfo");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.QuickLiveViewModel$submitLocalTimerTask2Server$1(this, p8, 0), 3, 0);
        return;
    }

    public final int R()
    {
        return ((Number) this.d0.getValue()).intValue();
    }

    public final void R0(com.yunke.api.live.model.AudioSourceType p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "audioSourceType");
        this.W = p2;
        return;
    }

    public final int S()
    {
        return ((Number) this.c0.getValue()).intValue();
    }

    public final void S0()
    {
        int v3_5;
        com.android.lib.base.utils.common.SingleLiveData v0_0 = this.t;
        if (v0_0 == null) {
            v3_5 = 0;
        } else {
            com.android.lib.base.utils.common.SingleLiveData v0_18 = v0_0.iterator();
            v3_5 = 0;
            while (v0_18.hasNext()) {
                v3_5 += ((int) (((com.yunke.home.model.response.AudioLibrary) v0_18.next()).getDuration() / ((long) 1000)));
            }
        }
        this.J = v3_5;
        this.I = 0;
        com.android.lib.base.utils.common.SingleLiveData v0_7 = this.r;
        if (v0_7 != null) {
            com.android.lib.base.utils.common.SingleLiveData v0_8 = v0_7.iterator();
            while (v0_8.hasNext()) {
                this.I = (this.I + ((int) (((com.yunke.home.model.response.VideoLibrary) v0_8.next()).getDuration() / ((long) 1000))));
            }
        }
        this.H = 0;
        com.android.lib.base.utils.common.SingleLiveData v0_9 = this.q;
        if (v0_9 != null) {
            com.android.lib.base.utils.common.SingleLiveData v0_10 = v0_9.iterator();
            while (v0_10.hasNext()) {
                this.H = (this.H + ((int) (((com.yunke.home.model.response.VideoLibrary) v0_10.next()).getDuration() / ((long) 1000))));
            }
        }
        com.android.lib.base.utils.common.SingleLiveData v0_11 = this.j;
        if (v0_11 != com.yunke.api.live.model.LiveType.LIVE_ACTION) {
            if (v0_11 != com.yunke.api.live.model.LiveType.LIVE_GREEN) {
                com.android.lib.base.utils.common.SingleLiveData v0_14 = com.yunke.home.ui.liveStream.QuickLiveViewModel$a.b[this.V.ordinal()];
                if (v0_14 == 1) {
                    this.U.setValue(Integer.valueOf(this.J));
                    return;
                } else {
                    if (v0_14 == 2) {
                        this.U.setValue(Integer.valueOf(this.K));
                        return;
                    } else {
                        if (v0_14 == 3) {
                            this.U.setValue(Integer.valueOf(this.H));
                            return;
                        } else {
                            if (v0_14 == 4) {
                                this.U.setValue(Integer.valueOf(this.I));
                                return;
                            }
                        }
                    }
                }
            } else {
                com.android.lib.base.utils.common.SingleLiveData v0_22 = com.yunke.home.ui.liveStream.QuickLiveViewModel$a.b[this.V.ordinal()];
                if (v0_22 == 1) {
                    this.U.setValue(Integer.valueOf(this.J));
                    return;
                } else {
                    if (v0_22 == 2) {
                        this.U.setValue(Integer.valueOf(this.K));
                        return;
                    } else {
                        if (v0_22 == 3) {
                            com.android.lib.base.utils.common.SingleLiveData v0_25 = this.G;
                            if ((v0_25 != null) && (v0_25.length() != 0)) {
                                this.V = com.yunke.api.live.model.DurationUseType.USE_FRONT_VIDEO_DURATION;
                                this.U.setValue(Integer.valueOf(this.I));
                                return;
                            } else {
                                this.U.setValue(Integer.valueOf(this.H));
                                return;
                            }
                        } else {
                            if (v0_22 == 4) {
                                this.U.setValue(Integer.valueOf(this.I));
                                return;
                            }
                        }
                    }
                }
            }
        } else {
            if (com.yunke.home.ui.liveStream.QuickLiveViewModel$a.b[this.V.ordinal()] == 1) {
                this.U.setValue(Integer.valueOf(this.J));
                return;
            }
        }
        return;
    }

    public final com.yunke.home.model.response.DigitalStreamInfoData T()
    {
        return this.Z;
    }

    public final int U()
    {
        return this.a0;
    }

    public final androidx.lifecycle.LiveData V()
    {
        return this.b0;
    }

    public final int X()
    {
        return this.L;
    }

    public final java.util.HashMap Y()
    {
        return this.X;
    }

    public final com.yunke.home.data.LiveTaskRepository Z()
    {
        return ((com.yunke.home.data.LiveTaskRepository) this.l.getValue());
    }

    public final com.yunke.api.live.model.LiveType a0()
    {
        return this.j;
    }

    public final com.yunke.home.model.vo.ShopCarRuleVO b0()
    {
        if (this.F == null) {
            this.F = new com.yunke.home.model.vo.ShopCarRuleVO(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, this.j, 1023, 0);
        }
        com.yunke.home.model.vo.ShopCarRuleVO v0_2;
        com.yunke.home.model.vo.ShopCarRuleVO v0_1 = this.F;
        java.util.ArrayList v1_1 = 0;
        if (v0_1 == null) {
            v0_2 = 0;
        } else {
            v0_2 = v0_1.getByBackMaterials();
        }
        if ((v0_2 == null) || (v0_2.isEmpty())) {
            com.yunke.home.model.vo.ShopCarRuleVO v0_4 = this.q;
            if (v0_4 != null) {
                Object v2_1 = new java.util.ArrayList();
                com.yunke.home.model.vo.ShopCarRuleVO v0_5 = v0_4.iterator();
                while (v0_5.hasNext()) {
                    v2_1.add(new com.yunke.home.model.vo.ShopCarProductVO(((com.yunke.home.model.response.VideoLibrary) v0_5.next()), 0, 0, 6, 0));
                }
                com.yunke.home.model.vo.ShopCarRuleVO v0_6 = this.F;
                if (v0_6 != null) {
                    v0_6.setByBackMaterials(v2_1);
                }
            }
        }
        com.yunke.home.model.vo.ShopCarRuleVO v0_8;
        com.yunke.home.model.vo.ShopCarRuleVO v0_7 = this.F;
        if (v0_7 == null) {
            v0_8 = 0;
        } else {
            v0_8 = v0_7.getByFrontMaterials();
        }
        if ((v0_8 == null) || (v0_8.isEmpty())) {
            com.yunke.home.model.vo.ShopCarRuleVO v0_10 = this.r;
            if (v0_10 != null) {
                Object v2_3 = new java.util.ArrayList();
                com.yunke.home.model.vo.ShopCarRuleVO v0_11 = v0_10.iterator();
                while (v0_11.hasNext()) {
                    v2_3.add(new com.yunke.home.model.vo.ShopCarProductVO(((com.yunke.home.model.response.VideoLibrary) v0_11.next()), 0, 0, 6, 0));
                }
                com.yunke.home.model.vo.ShopCarRuleVO v0_12 = this.F;
                if (v0_12 != null) {
                    v0_12.setByFrontMaterials(v2_3);
                }
            }
        }
        com.yunke.home.model.vo.ShopCarRuleVO v0_13 = this.F;
        if (v0_13 != null) {
            v1_1 = v0_13.getByAudioMaterials();
        }
        if ((v1_1 == null) || (v1_1.isEmpty())) {
            com.yunke.home.model.vo.ShopCarRuleVO v0_15 = this.t;
            if (v0_15 != null) {
                java.util.ArrayList v1_4 = new java.util.ArrayList();
                com.yunke.home.model.vo.ShopCarRuleVO v0_16 = v0_15.iterator();
                while (v0_16.hasNext()) {
                    v1_4.add(new com.yunke.home.model.vo.ShopCarProductVO(0, ((com.yunke.home.model.response.AudioLibrary) v0_16.next()), 0, 5, 0));
                }
                com.yunke.home.model.vo.ShopCarRuleVO v0_17 = this.F;
                if (v0_17 != null) {
                    v0_17.setByAudioMaterials(v1_4);
                }
            }
        }
        com.yunke.home.model.vo.ShopCarRuleVO v15_1 = this.F;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v15_1);
        return v15_1;
    }

    public final java.util.List c0()
    {
        return this.y;
    }

    public final java.util.List d0()
    {
        return this.z;
    }

    public final com.yunke.api.live.model.RatioType e0()
    {
        return this.v;
    }

    public com.yunke.api.live.model.LivePlatform f()
    {
        return this.i;
    }

    public final androidx.lifecycle.LiveData f0()
    {
        return this.C;
    }

    public final androidx.lifecycle.LiveData g0()
    {
        return this.D;
    }

    public final androidx.lifecycle.LiveData h0()
    {
        return this.E;
    }

    public final androidx.lifecycle.LiveData i0()
    {
        return this.B;
    }

    public final androidx.lifecycle.LiveData j0()
    {
        return this.A;
    }

    public final String k0()
    {
        return this.G;
    }

    public final java.util.List l0()
    {
        return this.s;
    }

    public final com.yunke.home.model.vo.ShopCarRuleVO m0()
    {
        return this.F;
    }

    public final int n0()
    {
        return this.J;
    }

    public final int o0()
    {
        return this.I;
    }

    public final int p0()
    {
        return this.H;
    }

    public final androidx.lifecycle.LiveData q0()
    {
        return this.N;
    }

    public final boolean r0()
    {
        return this.Q;
    }

    public final boolean s0()
    {
        return this.R;
    }

    public final void t0()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.QuickLiveViewModel$restoreLiveState$1(0), 3, 0);
        return;
    }

    public final void u0(com.yunke.home.model.response.DigitalStreamInfoData p1)
    {
        String v1_1;
        this.Z = p1;
        androidx.lifecycle.MutableLiveData v0_1 = this.p;
        if (p1 == null) {
            v1_1 = "";
        } else {
            v1_1 = p1.getPull_url();
            if (v1_1 == null) {
            }
        }
        v0_1.setValue(v1_1);
        return;
    }

    public final void v0(com.yunke.api.live.model.DurationUseType p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "durationUseType");
        this.V = p2;
        com.android.lib.base.utils.common.SingleLiveData v2_5 = com.yunke.home.ui.liveStream.QuickLiveViewModel$a.b[p2.ordinal()];
        if (v2_5 == 1) {
            this.U.setValue(Integer.valueOf(this.J));
            return;
        } else {
            if (v2_5 == 2) {
                this.K = p3;
                this.U.setValue(Integer.valueOf(p3));
                return;
            } else {
                if (v2_5 == 3) {
                    this.U.setValue(Integer.valueOf(this.H));
                    return;
                } else {
                    if (v2_5 == 4) {
                        this.U.setValue(Integer.valueOf(this.I));
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final void w0(int p3)
    {
        this.a0 = p3;
        this.b0.setValue(Integer.valueOf(p3));
        if (p3 == 1) {
            this.m(kotlin.collections.o.j(), 1);
        }
        return;
    }

    public final void x0(java.util.List p3, boolean p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "audioLibraries");
        this.O = p4;
        this.P = p4;
        this.s = 0;
        if (p5 != null) {
            String v0_1 = new StringBuilder();
            v0_1.append("保存已选择的背景音频：");
            v0_1.append(p3);
            com.yunke.api.live.model.DurationUseType v4_1 = new Object[0];
            timber.log.Timber.a.a(v0_1.toString(), v4_1);
            this.u = p3;
            this.D.setValue(Integer.valueOf(p3.size()));
            return;
        } else {
            this.t = p3;
            String v0_4 = new StringBuilder();
            v0_4.append("保存已选择的前景音频：");
            v0_4.append(p3);
            com.yunke.api.live.model.DurationUseType v4_2 = new Object[0];
            timber.log.Timber.a.a(v0_4.toString(), v4_2);
            if ((this.V == com.yunke.api.live.model.DurationUseType.CUSTOM) && (this.C.getValue() == null)) {
                this.V = com.yunke.api.live.model.DurationUseType.USE_AUDIO_DURATION;
            }
            this.S0();
            com.yunke.api.live.model.DurationUseType v4_8 = this.F;
            if (v4_8 != null) {
                v4_8.clearMaterialType();
            }
            this.C.setValue(Integer.valueOf(p3.size()));
            return;
        }
    }

    public final void z0(java.util.List p3, com.yunke.api.live.model.PasterPlayMode p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "pasterSceneList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "pasterPlayMode");
        this.x = p4;
        this.y = p3;
        this.z = 0;
        String v0_1 = new StringBuilder();
        v0_1.append("保存本地贴片：");
        v0_1.append(p3);
        Object[] v1_2 = new Object[0];
        timber.log.Timber.a.a(v0_1.toString(), v1_2);
        this.E.setValue(Integer.valueOf(p3.size()));
        return;
    }
}
