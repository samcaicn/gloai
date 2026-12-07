package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final class HostingEmployeeChooseViewModel extends androidx.lifecycle.ViewModel {
    private static final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$Companion n = None;
    public static final int o = 0;
    private static final String p = "10000";
    private static final String q = "10001";
    private final com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository a;
    private final kotlinx.coroutines.flow.MutableStateFlow b;
    private final kotlinx.coroutines.flow.StateFlow c;
    private final kotlinx.coroutines.channels.Channel d;
    private final kotlinx.coroutines.flow.Flow e;
    private final java.util.Map f;
    private String g;
    private String h;
    private String i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;

    static HostingEmployeeChooseViewModel()
    {
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.n = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$Companion(0);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.o = 8;
        return;
    }

    public HostingEmployeeChooseViewModel()
    {
        this.a = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository();
        int v0_1 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState(0, 0, 0, 0, 0, 0, 0, 0, 255, 0));
        this.b = v0_1;
        this.c = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0_1);
        int v0_5 = kotlinx.coroutines.channels.ChannelKt.Channel$default(-2, 0, 0, 6, 0);
        this.d = v0_5;
        this.e = kotlinx.coroutines.flow.FlowKt.receiveAsFlow(v0_5);
        this.f = new java.util.LinkedHashMap();
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = 1;
        return;
    }

    private final Object A(kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel v0_4;
        if (!(p11 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadSzygList$1)) {
            v0_4 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadSzygList$1(this, p11);
        } else {
            v0_4 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadSzygList$1) p11);
            Object v1_4 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadSzygList$1) p11).f;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadSzygList$1) p11).f = (v1_4 - -2147483648);
            }
        }
        Object v1_5;
        java.util.List v2_0;
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel v0_2;
        kotlin.Unit v11_1;
        kotlin.Unit v11_3 = v0_4.d;
        Object v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v2_1 = v0_4.f;
        if (v2_1 == null) {
            kotlin.Unit v11_9;
            kotlin.ResultKt.throwOnFailure(v11_3);
            if (!this.v()) {
                v11_9 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) this.b.getValue()).n();
            } else {
                v11_9 = com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab.d;
            }
            v2_0 = v11_9;
            kotlin.Unit v11_11 = com.yunke.helper.ui.materialHome.utils.AiNumericalEmployeesTwoUtils.a.a();
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel v6_6 = "";
            if (v11_11 == null) {
                com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab v4_2 = this.a;
                com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab v7_2 = com.yunke.common.i.d().getUserCompanyId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "getUser().userCompanyId");
                if (v2_0 == com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab.d) {
                    v6_6 = com.yunke.common.i.d().getUserId();
                }
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_6, "if (innerTab == HostingE….getUser().userId else \"\"");
                v0_4.a = this;
                v0_4.b = v2_0;
                v0_4.c = v11_11;
                v0_4.f = 2;
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel v0_5 = v4_2.m(v7_2, v6_6, v0_4);
                if (v0_5 != v1_3) {
                    v1_5 = v11_11;
                    v11_3 = v0_5;
                    v0_2 = this;
                    v11_1 = ((java.util.List) v11_3);
                    Object v1_2;
                    if (v1_5 == null) {
                        v1_2 = com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.c.c();
                    } else {
                        v1_2 = "5";
                    }
                    java.util.Map v3_0 = v0_2.f;
                    java.util.ArrayList v5_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v11_1, 10));
                    kotlin.Unit v11_2 = v11_1.iterator();
                    while (v11_2.hasNext()) {
                        v5_1.add(v0_2.H(((com.yunke.common.net.entity.EnterpriseEntity) v11_2.next()), com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.c, v2_0.c(), v1_2));
                    }
                    v3_0.put(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.c, v5_1);
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                java.util.Map v3_3 = this.a;
                com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab v7_4 = com.yunke.helper.jq.JQAiUtils.a.b();
                int v8_3 = v2_0.c();
                if (v2_0 == com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab.d) {
                    v6_6 = com.yunke.common.i.d().getUserId();
                }
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_6, "if (innerTab == HostingE….getUser().userId else \"\"");
                v0_4.a = this;
                v0_4.b = v2_0;
                v0_4.c = v11_11;
                v0_4.f = 1;
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel v0_6 = v3_3.l(v7_4, v8_3, v6_6, v0_4);
                if (v0_6 != v1_3) {
                    v1_5 = v11_11;
                    v11_3 = v0_6;
                    v0_2 = this;
                    v11_1 = ((java.util.List) v11_3);
                }
            }
            return v1_3;
        } else {
            if (v2_1 == 1) {
                v1_5 = v0_4.c;
                v2_0 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab) v0_4.b);
                v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v11_3);
            } else {
                if (v2_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v1_5 = v0_4.c;
                    v2_0 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab) v0_4.b);
                    v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel) v0_4.a);
                    kotlin.ResultKt.throwOnFailure(v11_3);
                }
            }
        }
    }

    private final com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab B(com.yunke.repository.model.GetChooseEnterpriseBodyModel p4, java.util.List p5)
    {
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab v4_3;
        Object v0 = 0;
        if (p4 == null) {
            v4_3 = 0;
        } else {
            v4_3 = p4.getRobotType();
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_3, "1")) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(v4_3, "3")) {
                com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab v4_2 = p5.iterator();
                while (v4_2.hasNext()) {
                    Object v5_2 = v4_2.next();
                    if (((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab) v5_2) == com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.e) {
                        v0 = v5_2;
                        break;
                    }
                }
                v0 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab) v0);
            }
        } else {
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab v4_4 = p5.iterator();
            while (v4_4.hasNext()) {
                Object v5_4 = v4_4.next();
                if (((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab) v5_4) == com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.d) {
                    v0 = v5_4;
                    break;
                }
            }
            v0 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab) v0);
        }
        if (v0 != null) {
            return v0;
        } else {
            return com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.c;
        }
    }

    private final void E(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab p7)
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$refreshTab$1(this, p7, 0), 3, 0);
        return;
    }

    private final com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel H(com.yunke.common.net.entity.EnterpriseEntity p9, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab p10, int p11, String p12)
    {
        String v1 = p9.getId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "id");
        String v2 = p9.getName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "name");
        String v10_0 = p9.getAlert();
        if (v10_0 == null) {
            v10_0 = "";
        }
        String v4 = p9.getIcon();
        if (v4 == null) {
            v4 = "";
        }
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p12, this.h)) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p9.getId(), this.g)) || (kotlin.text.StringsKt.isBlank(this.g)))) {
            int v9_5 = 0;
        } else {
            v9_5 = 1;
        }
        return new com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel(v1, v2, v10_0, v4, p12, p11, v9_5);
    }

    static synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel I(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p0, com.yunke.common.net.entity.EnterpriseEntity p1, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab p2, int p3, String p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p4 = p2.c();
        }
        return p0.H(p1, p2, p3, p4);
    }

    public static final synthetic String a(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p0)
    {
        return p0.g;
    }

    public static final synthetic boolean b(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p0)
    {
        return p0.l;
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository c(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic java.util.Map d(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p0)
    {
        return p0.f;
    }

    public static final synthetic kotlinx.coroutines.channels.Channel e(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow f(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic boolean g(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p0)
    {
        return p0.v();
    }

    public static final synthetic boolean h(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p0)
    {
        return p0.w();
    }

    public static final synthetic Object i(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p0, kotlin.coroutines.Continuation p1)
    {
        return p0.x(p1);
    }

    public static final synthetic Object j(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p0, kotlin.coroutines.Continuation p1)
    {
        return p0.z(p1);
    }

    public static final synthetic Object k(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p0, kotlin.coroutines.Continuation p1)
    {
        return p0.A(p1);
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab l(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p0, com.yunke.repository.model.GetChooseEnterpriseBodyModel p1, java.util.List p2)
    {
        return p0.B(p1, p2);
    }

    public static final synthetic void m(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p0, String p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void n(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p0, String p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void o(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p0, boolean p1)
    {
        p0.j = p1;
        return;
    }

    public static synthetic void u(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p0, String p1, String p2, String p3, boolean p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        p0.t(p1, p2, p3, p4);
        return;
    }

    private final boolean v()
    {
        int v0_2 = com.yunke.common.i.d().getUserCompanyId();
        if ((v0_2 != 0) && (v0_2.length() != 0)) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean w()
    {
        return com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesAdapter.Companion.a();
    }

    private final Object x(kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel v0_3;
        if (!(p11 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadAlList$1)) {
            v0_3 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadAlList$1(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadAlList$1) p11);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel v1_4 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadAlList$1) p11).f;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadAlList$1) p11).f = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel v0_4;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab v2_1;
        IllegalStateException v7;
        kotlin.Unit v11_1 = v0_3.d;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab v2_0 = v0_3.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            v2_1 = this.f;
            kotlin.Unit v11_2 = com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.e;
            int v4_0 = this.a;
            v0_3.a = this;
            v0_3.b = v2_1;
            v0_3.c = v11_2;
            v0_3.f = 1;
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel v0_2 = v4_0.j(v0_3);
            if (v0_2 != v1_1) {
                v7 = v11_2;
                v11_1 = v0_2;
                v0_4 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel v1_3 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab) v0_3.c);
                v2_1 = ((java.util.Map) v0_3.b);
                v0_4 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                v7 = v1_3;
            }
        }
        java.util.Map v8 = v2_1;
        kotlin.Unit v11_5 = ((Iterable) v11_1);
        java.util.ArrayList v9_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v11_5, 10));
        kotlin.Unit v11_6 = v11_5.iterator();
        while (v11_6.hasNext()) {
            v9_1.add(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.I(v0_4, ((com.yunke.common.net.entity.EnterpriseEntity) v11_6.next()), com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.e, 1, 0, 4, 0));
        }
        v8.put(v7, v9_1);
        return kotlin.Unit.INSTANCE;
    }

    private final void y()
    {
        int v0_0 = this.b;
        do {
            boolean v1_1 = v0_0.getValue();
        } while(!v0_0.compareAndSet(v1_1, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState.j(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) v1_1), 0, 0, 0, 0, 0, 1, 0, 0, 223, 0)));
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadAll$2(this, 0), 3, 0);
        return;
    }

    private final Object z(kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel v0_3;
        if (!(p11 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadOtherList$1)) {
            v0_3 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadOtherList$1(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadOtherList$1) p11);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel v1_4 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadOtherList$1) p11).f;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadOtherList$1) p11).f = (v1_4 - -2147483648);
            }
        }
        IllegalStateException v7;
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel v0_4;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab v2_1;
        kotlin.Unit v11_1 = v0_3.d;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab v2_0 = v0_3.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            v2_1 = this.f;
            kotlin.Unit v11_2 = com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.d;
            int v4_0 = this.a;
            v0_3.a = this;
            v0_3.b = v2_1;
            v0_3.c = v11_2;
            v0_3.f = 1;
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel v0_2 = v4_0.t(v0_3);
            if (v0_2 != v1_1) {
                v7 = v11_2;
                v11_1 = v0_2;
                v0_4 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel v1_3 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab) v0_3.c);
                v2_1 = ((java.util.Map) v0_3.b);
                v0_4 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                v7 = v1_3;
            }
        }
        java.util.Map v8 = v2_1;
        kotlin.Unit v11_5 = ((Iterable) v11_1);
        java.util.ArrayList v9_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v11_5, 10));
        kotlin.Unit v11_6 = v11_5.iterator();
        while (v11_6.hasNext()) {
            v9_1.add(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.I(v0_4, ((com.yunke.common.net.entity.EnterpriseEntity) v11_6.next()), com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.d, 1, 0, 4, 0));
        }
        v8.put(v7, v9_1);
        return kotlin.Unit.INSTANCE;
    }

    public final void C(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        if (!kotlin.text.StringsKt.isBlank(p2)) {
            this.i = p2;
        }
        return;
    }

    public final void D()
    {
        if (this.m) {
            this.E(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) this.b.getValue()).p());
            return;
        } else {
            this.m = 1;
            return;
        }
    }

    public final void F(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "tab");
        if (((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) this.b.getValue()).n() != p14) {
            kotlinx.coroutines.flow.MutableStateFlow v0_5 = this.b;
            while(true) {
                Object v1 = v0_5.getValue();
                if (v0_5.compareAndSet(v1, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState.j(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) v1), 0, 0, 0, p14, 0, 0, 0, 0, 247, 0))) {
                    break;
                }
            }
            this.E(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.c);
            return;
        } else {
            return;
        }
    }

    public final void G(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "tab");
        if (((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) this.b.getValue()).p() != p14) {
            kotlinx.coroutines.flow.MutableStateFlow v0_5 = this.b;
            while(true) {
                Object v1 = v0_5.getValue();
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState v2_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) v1);
                int v3_2 = ((java.util.List) this.f.get(p14));
                if (v3_2 == 0) {
                    v3_2 = kotlin.collections.CollectionsKt.emptyList();
                }
                if (v0_5.compareAndSet(v1, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState.j(v2_1, 0, p14, 0, 0, v3_2, 0, 0, 0, 237, 0))) {
                    break;
                }
            }
            this.E(p14);
            return;
        } else {
            return;
        }
    }

    public final kotlin.Triple p()
    {
        return new kotlin.Triple(this.g, this.i, this.h);
    }

    public final void q(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "model");
        if (this.j) {
            if (!((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) this.b.getValue()).m()) {
                kotlinx.coroutines.flow.MutableStateFlow v0_2 = this.b;
                do {
                    boolean v2_0 = v0_2.getValue();
                } while(!v0_2.compareAndSet(v2_0, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState.j(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) v2_0), 0, 0, 0, 0, 0, 0, 1, 0, 191, 0)));
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$enable$3(this, p15, 0), 3, 0);
                return;
            } else {
                return;
            }
        } else {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$enable$1(this, 0), 3, 0);
            return;
        }
    }

    public final kotlinx.coroutines.flow.Flow r()
    {
        return this.e;
    }

    public final kotlinx.coroutines.flow.StateFlow s()
    {
        return this.c;
    }

    public final void t(String p2, String p3, String p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "pendingRobotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "pendingRobotType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "pendingRobotName");
        if (!this.k) {
            this.k = 1;
            this.g = p2;
            this.h = p3;
            this.i = p4;
            this.l = p5;
            this.y();
            return;
        } else {
            return;
        }
    }
}
