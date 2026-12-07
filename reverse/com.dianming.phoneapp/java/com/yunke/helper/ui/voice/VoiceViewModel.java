package com.yunke.helper.ui.voice;
public final class VoiceViewModel extends androidx.lifecycle.ViewModel {
    public static final int i = 8;
    private final kotlinx.coroutines.flow.MutableStateFlow a;
    private final kotlinx.coroutines.flow.StateFlow b;
    private final kotlinx.coroutines.channels.Channel c;
    private final kotlinx.coroutines.flow.Flow d;
    private final java.util.Map e;
    private final java.util.Set f;
    private final int g;
    private android.content.Context h;

    static VoiceViewModel()
    {
        return;
    }

    public VoiceViewModel()
    {
        com.yunke.helper.ui.voice.VoiceTab v0_1 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.helper.ui.voice.VoiceViewModel$UiState(0, 0, 0, 0, 0, 31, 0));
        this.a = v0_1;
        this.b = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0_1);
        com.yunke.helper.ui.voice.VoiceTab v0_4 = kotlinx.coroutines.channels.ChannelKt.Channel$default(-2, 0, 0, 6, 0);
        this.c = v0_4;
        this.d = kotlinx.coroutines.flow.FlowKt.receiveAsFlow(v0_4);
        com.yunke.helper.ui.voice.VoiceTab v0_6 = com.yunke.helper.ui.voice.VoiceTab.b;
        int v1_2 = Integer.valueOf(1);
        com.yunke.helper.ui.voice.VoiceTab v4_0 = com.yunke.helper.ui.voice.VoiceTab.c;
        this.e = kotlin.collections.MapsKt.mutableMapOf(new kotlin.Pair[] {kotlin.TuplesKt.to(v0_6, v1_2), kotlin.TuplesKt.to(v4_0, v1_2)}));
        this.f = new java.util.LinkedHashSet();
        this.g = 10;
        com.yunke.helper.ui.voice.VoiceViewModel.A(this, v0_6, 0, 2, 0);
        com.yunke.helper.ui.voice.VoiceViewModel.A(this, v4_0, 0, 2, 0);
        return;
    }

    static synthetic void A(com.yunke.helper.ui.voice.VoiceViewModel p0, com.yunke.helper.ui.voice.VoiceTab p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.z(p1, p2);
        return;
    }

    private final void B(com.yunke.helper.ui.voice.VoiceTab p12)
    {
        int v0_0 = this.y(p12);
        if (((v0_0 instanceof com.yunke.helper.ui.voice.VoiceListState$Content)) && ((!((com.yunke.helper.ui.voice.VoiceListState$Content) v0_0).e()) && (!((com.yunke.helper.ui.voice.VoiceViewModel$UiState) this.a.getValue()).i()))) {
            int v0_6 = ((Integer) this.e.get(p12));
            if (v0_6 != 0) {
                int v0_7 = v0_6.intValue();
                int v1_1 = this.a;
                do {
                    boolean v2_0 = v1_1.getValue();
                } while(!v1_1.compareAndSet(v2_0, com.yunke.helper.ui.voice.VoiceViewModel$UiState.g(((com.yunke.helper.ui.voice.VoiceViewModel$UiState) v2_0), 0, 0, 0, 0, 1, 15, 0)));
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.voice.VoiceViewModel$loadMore$2(this, p12, v0_7, 0), 3, 0);
            }
        }
        return;
    }

    private final java.util.List C(java.util.List p5, String p6)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList(p5.size());
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            com.yunke.common.net.entity.VoiceEntity v1_1 = ((com.yunke.common.net.entity.VoiceEntity) v5_1.next());
            String v2 = v1_1.getVoiceTime();
            v0_1.add(com.yunke.helper.ui.voice.VoiceUiModel.k.a(v1_1, (kotlin.jvm.internal.Intrinsics.areEqual(v2, p6) ^ 1)));
            p6 = v2;
        }
        return v0_1;
    }

    static synthetic java.util.List D(com.yunke.helper.ui.voice.VoiceViewModel p0, java.util.List p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.C(p1, p2);
    }

    private final java.util.List H(java.util.List p18)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p18, 10));
        java.util.Iterator v1_2 = p18.iterator();
        String v2_2 = 0;
        while (v1_2.hasNext()) {
            com.yunke.helper.ui.voice.VoiceUiModel v4_1 = ((com.yunke.helper.ui.voice.VoiceUiModel) v1_2.next());
            int v8 = (kotlin.jvm.internal.Intrinsics.areEqual(v4_1.s(), v2_2) ^ 1);
            v2_2 = v4_1.s();
            if (v8 != v4_1.o()) {
                v4_1 = com.yunke.helper.ui.voice.VoiceUiModel.l(v4_1, 0, 0, 0, v8, 0, 0, 0, 0, 0, 0, 1015, 0);
            }
            v0_1.add(v4_1);
        }
        return v0_1;
    }

    private final void I(String p11)
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = this.a;
        do {
            boolean v1_0 = v0.getValue();
            com.yunke.helper.ui.voice.VoiceViewModel$UiState v2_1 = ((com.yunke.helper.ui.voice.VoiceViewModel$UiState) v1_0);
            com.yunke.helper.ui.voice.VoiceListState$Content v3_2 = com.yunke.helper.ui.voice.VoiceViewModelKt.access$mapItems(v2_1.j(), com.yunke.helper.ui.voice.VoiceViewModel$removeEverywhere$1$1.a);
            if ((v3_2 instanceof com.yunke.helper.ui.voice.VoiceListState$Content)) {
                com.yunke.helper.ui.voice.VoiceListState$Content v3_0 = ((com.yunke.helper.ui.voice.VoiceListState$Content) v3_2);
                com.yunke.helper.ui.voice.VoiceListState$Content v4_1 = v3_0.f();
                java.util.List v5_1 = new java.util.ArrayList();
                com.yunke.helper.ui.voice.VoiceListState$Content v4_2 = v4_1.iterator();
                while (v4_2.hasNext()) {
                    com.yunke.helper.ui.voice.VoiceListState$Content v6_6 = v4_2.next();
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.voice.VoiceUiModel) v6_6).q(), p11)) {
                        v5_1.add(v6_6);
                    }
                }
                v3_2 = new com.yunke.helper.ui.voice.VoiceListState$Content(this.H(v5_1), v3_0.e());
            }
            com.yunke.helper.ui.voice.VoiceListState$Content v4_5 = com.yunke.helper.ui.voice.VoiceViewModelKt.access$mapItems(v2_1.h(), com.yunke.helper.ui.voice.VoiceViewModel$removeEverywhere$1$3.a);
            if ((v4_5 instanceof com.yunke.helper.ui.voice.VoiceListState$Content)) {
                com.yunke.helper.ui.voice.VoiceListState$Content v4_6 = ((com.yunke.helper.ui.voice.VoiceListState$Content) v4_5);
                java.util.List v5_6 = v4_6.f();
                com.yunke.helper.ui.voice.VoiceListState$Content v6_2 = new java.util.ArrayList();
                java.util.List v5_7 = v5_6.iterator();
                while (v5_7.hasNext()) {
                    Object v7_2 = v5_7.next();
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.voice.VoiceUiModel) v7_2).q(), p11)) {
                        v6_2.add(v7_2);
                    }
                }
                v4_5 = new com.yunke.helper.ui.voice.VoiceListState$Content(this.H(v6_2), v4_6.e());
            }
        } while(!v0.compareAndSet(v1_0, com.yunke.helper.ui.voice.VoiceViewModel$UiState.g(v2_1, v3_2, v4_5, 0, 0, 0, 28, 0)));
        return;
    }

    private final void J(String p3)
    {
        this.N(com.yunke.helper.ui.voice.VoiceTab.c, new com.yunke.helper.ui.voice.VoiceViewModel$removeFromCollect$1(this, p3));
        return;
    }

    private final Object K(com.yunke.helper.ui.voice.VoiceUiModel p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.voice.VoiceViewModel$resolvePlayPath$2(p4, 0), p5);
    }

    private final void L(com.yunke.helper.ui.voice.VoiceUiModel p7, String p8)
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.voice.VoiceViewModel$saveRemark$1(p7, p8, this, 0), 3, 0);
        return;
    }

    private final void N(com.yunke.helper.ui.voice.VoiceTab p11, kotlin.jvm.functions.Function1 p12)
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = this.a;
        do {
            com.yunke.helper.ui.voice.VoiceViewModel$UiState v2_0;
            boolean v1_0 = v0.getValue();
            com.yunke.helper.ui.voice.VoiceViewModel$UiState v2_2 = ((com.yunke.helper.ui.voice.VoiceViewModel$UiState) v1_0);
            if (p11 != com.yunke.helper.ui.voice.VoiceTab.b) {
                v2_0 = com.yunke.helper.ui.voice.VoiceViewModel$UiState.g(v2_2, 0, ((com.yunke.helper.ui.voice.VoiceListState) p12.invoke(v2_2.h())), 0, 0, 0, 29, 0);
            } else {
                v2_0 = com.yunke.helper.ui.voice.VoiceViewModel$UiState.g(v2_2, ((com.yunke.helper.ui.voice.VoiceListState) p12.invoke(v2_2.j())), 0, 0, 0, 0, 30, 0);
            }
        } while(!v0.compareAndSet(v1_0, v2_0));
        return;
    }

    private final void O(com.yunke.helper.ui.voice.VoiceUiModel p7)
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.voice.VoiceViewModel$toText$1(p7, this, 0), 3, 0);
        return;
    }

    private final void P(com.yunke.helper.ui.voice.VoiceUiModel p8)
    {
        int v0_1;
        if (!p8.u()) {
            v0_1 = 2;
        } else {
            v0_1 = 1;
        }
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.voice.VoiceViewModel$toggleCollect$1(p8, v0_1, this, 0), 3, 0);
        return;
    }

    private final void R(String p11, kotlin.jvm.functions.Function1 p12)
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = this.a;
        do {
            boolean v1_0 = v0.getValue();
            com.yunke.helper.ui.voice.VoiceViewModel$UiState v2_2 = ((com.yunke.helper.ui.voice.VoiceViewModel$UiState) v1_0);
        } while(!v0.compareAndSet(v1_0, com.yunke.helper.ui.voice.VoiceViewModel$UiState.g(v2_2, com.yunke.helper.ui.voice.VoiceViewModelKt.access$mapItems(v2_2.j(), new com.yunke.helper.ui.voice.VoiceViewModel$updateItem$1$1(p11, p12)), com.yunke.helper.ui.voice.VoiceViewModelKt.access$mapItems(v2_2.h(), new com.yunke.helper.ui.voice.VoiceViewModel$updateItem$1$2(p11, p12)), 0, 0, 0, 28, 0)));
        return;
    }

    public static final synthetic void a(com.yunke.helper.ui.voice.VoiceViewModel p0, String p1)
    {
        p0.q(p1);
        return;
    }

    public static final synthetic Object b(com.yunke.helper.ui.voice.VoiceViewModel p0, com.yunke.helper.ui.voice.VoiceTab p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.s(p1, p2, p3);
    }

    public static final synthetic java.util.Set c(com.yunke.helper.ui.voice.VoiceViewModel p0)
    {
        return p0.f;
    }

    public static final synthetic java.util.Map d(com.yunke.helper.ui.voice.VoiceViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic int e(com.yunke.helper.ui.voice.VoiceViewModel p0)
    {
        return p0.g;
    }

    public static final synthetic kotlinx.coroutines.channels.Channel f(com.yunke.helper.ui.voice.VoiceViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow g(com.yunke.helper.ui.voice.VoiceViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic void h(com.yunke.helper.ui.voice.VoiceViewModel p0, com.yunke.helper.ui.voice.VoiceUiModel p1)
    {
        p0.w(p1);
        return;
    }

    public static final synthetic void i(com.yunke.helper.ui.voice.VoiceViewModel p0, com.yunke.helper.ui.voice.VoiceTab p1)
    {
        p0.x(p1);
        return;
    }

    public static final synthetic java.util.List j(com.yunke.helper.ui.voice.VoiceViewModel p0, java.util.List p1, String p2)
    {
        return p0.C(p1, p2);
    }

    public static final synthetic java.util.List k(com.yunke.helper.ui.voice.VoiceViewModel p0, java.util.List p1)
    {
        return p0.H(p1);
    }

    public static final synthetic void l(com.yunke.helper.ui.voice.VoiceViewModel p0, String p1)
    {
        p0.I(p1);
        return;
    }

    public static final synthetic void m(com.yunke.helper.ui.voice.VoiceViewModel p0, String p1)
    {
        p0.J(p1);
        return;
    }

    public static final synthetic Object n(com.yunke.helper.ui.voice.VoiceViewModel p0, com.yunke.helper.ui.voice.VoiceUiModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.K(p1, p2);
    }

    public static final synthetic void o(com.yunke.helper.ui.voice.VoiceViewModel p0, com.yunke.helper.ui.voice.VoiceTab p1, kotlin.jvm.functions.Function1 p2)
    {
        p0.N(p1, p2);
        return;
    }

    public static final synthetic void p(com.yunke.helper.ui.voice.VoiceViewModel p0, String p1, kotlin.jvm.functions.Function1 p2)
    {
        p0.R(p1, p2);
        return;
    }

    private final void q(String p10)
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.voice.VoiceViewModel$UiState) this.a.getValue()).k(), p10)) {
            kotlinx.coroutines.flow.MutableStateFlow v10_2 = this.a;
            do {
                boolean v0_1 = v10_2.getValue();
            } while(!v10_2.compareAndSet(v0_1, com.yunke.helper.ui.voice.VoiceViewModel$UiState.g(((com.yunke.helper.ui.voice.VoiceViewModel$UiState) v0_1), 0, 0, 0, 0, 0, 27, 0)));
        }
        return;
    }

    private final void r(com.yunke.helper.ui.voice.VoiceUiModel p7)
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.voice.VoiceViewModel$delete$1(p7, this, 0), 3, 0);
        return;
    }

    private final Object s(com.yunke.helper.ui.voice.VoiceTab p4, int p5, kotlin.coroutines.Continuation p6)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.voice.VoiceViewModel$fetch$2(p4, p5, this, 0), p6);
    }

    private final void w(com.yunke.helper.ui.voice.VoiceUiModel p3)
    {
        this.N(com.yunke.helper.ui.voice.VoiceTab.c, new com.yunke.helper.ui.voice.VoiceViewModel$insertCollectHead$1(this, p3));
        return;
    }

    private final void x(com.yunke.helper.ui.voice.VoiceTab p2)
    {
        this.N(p2, com.yunke.helper.ui.voice.VoiceViewModel$keepOrError$1.a);
        return;
    }

    private final com.yunke.helper.ui.voice.VoiceListState y(com.yunke.helper.ui.voice.VoiceTab p2)
    {
        if (p2 != com.yunke.helper.ui.voice.VoiceTab.b) {
            return ((com.yunke.helper.ui.voice.VoiceViewModel$UiState) this.a.getValue()).h();
        } else {
            return ((com.yunke.helper.ui.voice.VoiceViewModel$UiState) this.a.getValue()).j();
        }
    }

    private final void z(com.yunke.helper.ui.voice.VoiceTab p10, boolean p11)
    {
        if (p11 == 0) {
            int v11_1 = this.a;
            do {
                boolean v0_1 = v11_1.getValue();
            } while(!v11_1.compareAndSet(v0_1, com.yunke.helper.ui.voice.VoiceViewModel$UiState.g(((com.yunke.helper.ui.voice.VoiceViewModel$UiState) v0_1), 0, 0, 0, 1, 0, 23, 0)));
        }
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.voice.VoiceViewModel$loadFirst$2(this, p10, 0), 3, 0);
        return;
    }

    public final void E(com.yunke.helper.ui.voice.VoiceViewModel$Intent p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "intent");
        if (!(p9 instanceof com.yunke.helper.ui.voice.VoiceViewModel$Intent$Refresh)) {
            if (!(p9 instanceof com.yunke.helper.ui.voice.VoiceViewModel$Intent$LoadMore)) {
                if (!(p9 instanceof com.yunke.helper.ui.voice.VoiceViewModel$Intent$PlayClick)) {
                    if (!(p9 instanceof com.yunke.helper.ui.voice.VoiceViewModel$Intent$ToTextClick)) {
                        if (!(p9 instanceof com.yunke.helper.ui.voice.VoiceViewModel$Intent$SaveRemark)) {
                            if (!(p9 instanceof com.yunke.helper.ui.voice.VoiceViewModel$Intent$ToggleCollect)) {
                                if (!(p9 instanceof com.yunke.helper.ui.voice.VoiceViewModel$Intent$Delete)) {
                                    if (!(p9 instanceof com.yunke.helper.ui.voice.VoiceViewModel$Intent$ShareFriend)) {
                                        if ((p9 instanceof com.yunke.helper.ui.voice.VoiceViewModel$Intent$ShareGroup)) {
                                            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.voice.VoiceViewModel$onIntent$2(this, p9, 0), 3, 0);
                                        }
                                        return;
                                    } else {
                                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.voice.VoiceViewModel$onIntent$1(this, p9, 0), 3, 0);
                                        return;
                                    }
                                } else {
                                    this.r(((com.yunke.helper.ui.voice.VoiceViewModel$Intent$Delete) p9).d());
                                    return;
                                }
                            } else {
                                this.P(((com.yunke.helper.ui.voice.VoiceViewModel$Intent$ToggleCollect) p9).d());
                                return;
                            }
                        } else {
                            this.L(((com.yunke.helper.ui.voice.VoiceViewModel$Intent$SaveRemark) p9).e(), ((com.yunke.helper.ui.voice.VoiceViewModel$Intent$SaveRemark) p9).f());
                            return;
                        }
                    } else {
                        this.O(((com.yunke.helper.ui.voice.VoiceViewModel$Intent$ToTextClick) p9).e());
                        return;
                    }
                } else {
                    this.Q(((com.yunke.helper.ui.voice.VoiceViewModel$Intent$PlayClick) p9).f(), ((com.yunke.helper.ui.voice.VoiceViewModel$Intent$PlayClick) p9).e());
                    return;
                }
            } else {
                this.B(((com.yunke.helper.ui.voice.VoiceViewModel$Intent$LoadMore) p9).d());
                return;
            }
        } else {
            com.yunke.helper.ui.voice.VoiceViewModel.A(this, ((com.yunke.helper.ui.voice.VoiceViewModel$Intent$Refresh) p9).d(), 0, 2, 0);
            return;
        }
    }

    public final void F()
    {
        this.z(com.yunke.helper.ui.voice.VoiceTab.b, 1);
        this.z(com.yunke.helper.ui.voice.VoiceTab.c, 1);
        return;
    }

    public final void G()
    {
        com.yunke.helper.ui.voice.VoiceViewModel.A(this, com.yunke.helper.ui.voice.VoiceTab.b, 0, 2, 0);
        return;
    }

    public final void M(android.content.Context p1)
    {
        this.h = p1;
        return;
    }

    public final void Q(com.yunke.helper.ui.voice.VoiceTab p14, com.yunke.helper.ui.voice.VoiceUiModel p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "tab");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "item");
        int v4_0 = this.h;
        if (v4_0 != 0) {
            int v3_1 = com.yunke.common.utils.u.g();
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.voice.VoiceViewModel$UiState) this.a.getValue()).k(), p15.q())) {
                v3_1.r();
                v3_1.p(0);
                kotlinx.coroutines.CoroutineScope v14_7 = this.a;
                do {
                    com.yunke.helper.ui.voice.VoiceViewModel$togglePlay$3 v0_2 = v14_7.getValue();
                } while(!v14_7.compareAndSet(v0_2, com.yunke.helper.ui.voice.VoiceViewModel$UiState.g(((com.yunke.helper.ui.voice.VoiceViewModel$UiState) v0_2), 0, 0, p15.q(), 0, 0, 27, 0)));
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.voice.VoiceViewModel$togglePlay$3(this, p15, v3_1, v4_0, 0), 3, 0);
                return;
            } else {
                v3_1.r();
                kotlinx.coroutines.CoroutineScope v14_9 = this.a;
                do {
                    boolean v15_1 = v14_9.getValue();
                } while(!v14_9.compareAndSet(v15_1, com.yunke.helper.ui.voice.VoiceViewModel$UiState.g(((com.yunke.helper.ui.voice.VoiceViewModel$UiState) v15_1), 0, 0, 0, 0, 0, 27, 0)));
            }
        }
        return;
    }

    protected void onCleared()
    {
        com.yunke.common.utils.u.g().r();
        return;
    }

    public final android.content.Context t()
    {
        return this.h;
    }

    public final kotlinx.coroutines.flow.Flow u()
    {
        return this.d;
    }

    public final kotlinx.coroutines.flow.StateFlow v()
    {
        return this.b;
    }
}
