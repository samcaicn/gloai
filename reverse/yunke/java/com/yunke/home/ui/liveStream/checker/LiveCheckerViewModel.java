package com.yunke.home.ui.liveStream.checker;
public final class LiveCheckerViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final com.android.lib.base.utils.common.SingleLiveData b;
    public final com.android.lib.base.utils.common.SingleLiveData c;
    public final com.android.lib.base.utils.common.SingleLiveData d;

    public LiveCheckerViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel$homeRepository$2.INSTANCE);
        this.b = new com.android.lib.base.utils.common.SingleLiveData();
        this.c = new com.android.lib.base.utils.common.SingleLiveData();
        this.d = new com.android.lib.base.utils.common.SingleLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.checker.BaseChecker a(com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel p0, com.yunke.api.live.model.LiveInfo p1, boolean p2)
    {
        return p0.i(p1, p2);
    }

    public static final synthetic Object b(com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel p0, java.util.List p1, com.yunke.api.live.model.LiveInfo p2, kotlin.coroutines.c p3)
    {
        return p0.l(p1, p2, p3);
    }

    public static final synthetic com.yunke.home.data.HomeRepository c(com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel p0)
    {
        return p0.o();
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData d(com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData e(com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData f(com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic void g(com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel p0, com.yunke.api.live.model.LiveInfo p1)
    {
        p0.r(p1);
        return;
    }

    public static final synthetic void h(com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel p0, String p1, com.yunke.api.live.model.LivePlatform p2, String p3, int p4)
    {
        p0.t(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.home.data.checker.BaseChecker j(com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel p0, com.yunke.api.live.model.LiveInfo p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 1;
        }
        return p0.i(p1, p2);
    }

    private final com.yunke.home.data.HomeRepository o()
    {
        return ((com.yunke.home.data.HomeRepository) this.a.getValue());
    }

    public final com.yunke.home.data.checker.BaseChecker i(com.yunke.api.live.model.LiveInfo p7, boolean p8)
    {
        this = new com.yunke.home.data.checker.NetworkEnvChecker;
        this();
        com.yunke.home.data.checker.NewPasterChecker v0_22 = new com.yunke.home.data.checker.PhoneEnvChecker(p7);
        this.g(v0_22);
        com.yunke.home.data.checker.ScriptChecker v1_0 = new com.yunke.home.data.checker.RoomEnvChecker();
        v0_22.g(v1_0);
        if (p7.isLiveTask()) {
            com.yunke.home.data.checker.NewPasterChecker v0_6;
            if (!p7.getTaskInfo().isLiveStudio()) {
                if (p7.getTaskInfo().hasAudio()) {
                    com.yunke.home.data.checker.NewPasterChecker v0_19 = new com.yunke.home.data.checker.AudioChecker();
                    v1_0.g(v0_19);
                    v1_0 = v0_19;
                }
                if ((p7.getTaskInfo().isLiveVideo()) || ((p7.getTaskInfo().isLiveMix()) || (p7.getTaskInfo().isLiveGreen()))) {
                    v0_6 = new com.yunke.home.data.checker.VideoChecker();
                    v1_0.g(v0_6);
                    v1_0 = v0_6;
                }
            } else {
                com.yunke.home.data.checker.NewPasterChecker v0_29 = p7.getComponents().iterator();
                do {
                    Object v2_3;
                    Object v3 = 0;
                    if (!v0_29.hasNext()) {
                        v2_3 = 0;
                        break;
                    } else {
                        v2_3 = v0_29.next();
                        boolean v4_4 = ((com.yunke.api.studio.model.BaseComponent) v2_3);
                    }
                } while((!(v4_4 instanceof com.yunke.api.studio.model.AudioComponent)) && (!(v4_4 instanceof com.yunke.api.studio.model.BGMusicComponent)));
                if (v2_3 != null) {
                    com.yunke.home.data.checker.NewPasterChecker v0_31 = new com.yunke.home.data.checker.AudioChecker();
                    v1_0.g(v0_31);
                    v1_0 = v0_31;
                }
                com.yunke.home.data.checker.NewPasterChecker v0_33 = p7.getComponents().iterator();
                while (v0_33.hasNext()) {
                    Object v2_5 = v0_33.next();
                    boolean v4_7 = ((com.yunke.api.studio.model.BaseComponent) v2_5);
                    if (((v4_7 instanceof com.yunke.api.studio.model.VideoComponent)) || ((v4_7 instanceof com.yunke.api.studio.model.DigitalPersonComponent))) {
                    }
                    if (v2_5 != null) {
                        com.yunke.home.data.checker.NewPasterChecker v0_35 = new com.yunke.home.data.checker.NewVideoChecker();
                        v1_0.g(v0_35);
                        v1_0 = v0_35;
                    }
                    com.yunke.home.data.checker.NewPasterChecker v0_37 = p7.getComponents().iterator();
                    while (v0_37.hasNext()) {
                        Object v2_7 = v0_37.next();
                        if ((((com.yunke.api.studio.model.BaseComponent) v2_7) instanceof com.yunke.api.studio.model.ScriptComponent)) {
                        }
                        if (v2_7 != null) {
                            com.yunke.home.data.checker.NewPasterChecker v0_1 = new com.yunke.home.data.checker.ScriptChecker();
                            v1_0.g(v0_1);
                            v1_0 = v0_1;
                        }
                        com.yunke.home.data.checker.NewPasterChecker v0_3 = p7.getComponents().iterator();
                        while (v0_3.hasNext()) {
                            Object v2_1 = v0_3.next();
                            if ((((com.yunke.api.studio.model.BaseComponent) v2_1) instanceof com.yunke.api.studio.model.ImageComponent)) {
                                v3 = v2_1;
                                break;
                            }
                        }
                        if (v3 != null) {
                            v0_6 = new com.yunke.home.data.checker.NewPasterChecker();
                            v1_0.g(v0_6);
                        }
                    }
                    v2_7 = 0;
                }
                v2_5 = 0;
            }
            if (p7.getInteractionNewRule() != null) {
                com.yunke.home.data.checker.NewPasterChecker v0_9 = new com.yunke.home.data.checker.InteractionChecker();
                v1_0.g(v0_9);
                v1_0 = v0_9;
            }
            if (!p7.getTaskInfo().isLiveStudio()) {
                com.yunke.home.data.checker.NewPasterChecker v0_13 = new com.yunke.home.data.checker.PasterChecker();
                v1_0.g(v0_13);
                v1_0 = v0_13;
            }
        }
        if (p8 != null) {
            v1_0.g(new com.yunke.home.data.checker.FinalChecker(p7));
        }
        return this;
    }

    public final void k(java.util.List p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "liveCheckVOList");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel$checkAllSuccess$1(p8, this, 0), 3, 0);
        return;
    }

    public final Object l(java.util.List p3, com.yunke.api.live.model.LiveInfo p4, kotlin.coroutines.c p5)
    {
        kotlin.l v2_1 = kotlinx.coroutines.flow.e.f(kotlinx.coroutines.flow.e.z(kotlinx.coroutines.flow.e.E(p3), kotlinx.coroutines.x0.b()), new com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel$collectCheckerResult$2(0)).collect(new com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel$a(this, p4), p5);
        if (v2_1 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_1;
        }
    }

    public final androidx.lifecycle.LiveData m()
    {
        return this.b;
    }

    public final void n(com.yunke.api.live.model.LiveInfo p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "liveInfo");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel$getDefaultChecker$1(p8, this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData p()
    {
        return this.c;
    }

    public final androidx.lifecycle.LiveData q()
    {
        return this.d;
    }

    public final void r(com.yunke.api.live.model.LiveInfo p7)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel$processChecker$1(p7, this, 0), 3, 0);
        return;
    }

    public final void s()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel$restoreLiveState$1(0), 3, 0);
        return;
    }

    public final void t(String p8, com.yunke.api.live.model.LivePlatform p9, String p10, int p11)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel$uploadCheckError$1(this, p9, p8, p10, 0), 3, 0);
        return;
    }
}
