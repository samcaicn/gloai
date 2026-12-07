package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final class HostingEmployeeEditViewModel extends androidx.lifecycle.ViewModel {
    private static final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$Companion n = None;
    public static final int o = 0;
    private static final String p = "10000";
    private static final String q = "200";
    private static final String r = "201";
    private static final String s = "豆包pro_32k";
    private final com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository a;
    private final kotlinx.coroutines.flow.MutableStateFlow b;
    private final kotlinx.coroutines.flow.StateFlow c;
    private final kotlinx.coroutines.channels.Channel d;
    private final kotlinx.coroutines.flow.Flow e;
    private String f;
    private String g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private com.yunke.repository.model.AgentDetailEntity l;
    private boolean m;

    static HostingEmployeeEditViewModel()
    {
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.n = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$Companion(0);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.o = 8;
        return;
    }

    public HostingEmployeeEditViewModel()
    {
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v0_1 = ;
v0_1.a = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository();
        int v1_1 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16383, 0));
        v0_1.b = v1_1;
        v0_1.c = kotlinx.coroutines.flow.FlowKt.asStateFlow(v1_1);
        int v1_5 = kotlinx.coroutines.channels.ChannelKt.Channel$default(-2, 0, 0, 6, 0);
        v0_1.d = v1_5;
        v0_1.e = kotlinx.coroutines.flow.FlowKt.receiveAsFlow(v1_5);
        v0_1.f = "";
        v0_1.g = "2";
        v0_1.h = 1;
        v0_1.k = 1;
        return;
    }

    private final Object H(kotlin.coroutines.Continuation p40)
    {
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v2_1;
        if (!(p40 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$saveType5$1)) {
            v2_1 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$saveType5$1(this, p40);
        } else {
            v2_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$saveType5$1) p40);
            com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v3_16 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$saveType5$1) p40).d;
            if ((v3_16 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$saveType5$1) p40).d = (v3_16 - -2147483648);
            }
        }
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v2_4;
        int v16_2;
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$saveType5$1 v9 = v2_1;
        java.util.Map v1_13 = v9.b;
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v3_2 = v9.d;
        com.yunke.repository.model.CreateAgentBodyModel v12_1 = "更新智能体失败";
        if (v3_2 == null) {
            kotlin.ResultKt.throwOnFailure(v1_13);
            java.util.Map v1_36 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) this.b.getValue());
            com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v3_3 = v1_36.t();
            String v7_2 = new java.util.ArrayList();
            com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v3_9 = v3_3.iterator();
            while (v3_9.hasNext()) {
                com.yunke.repository.model.UpdateAgentBodyModel v8_4 = v3_9.next();
                if (((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) v8_4).n().length() > 0) {
                    v7_2.add(v8_4);
                }
            }
            com.yunke.repository.model.UpdateAgentBodyModel v8_3 = 10;
            com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v3_14 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v7_2, 10));
            String v7_3 = v7_2.iterator();
            while(true) {
                String v15 = "";
                if (!v7_3.hasNext()) {
                    break;
                }
                String v14_1 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) v7_3.next());
                int v40_1 = v8_3;
                com.yunke.repository.model.UpdateAgentBodyModel v8_2 = new com.yunke.repository.model.DocumentCreateModel(0, 0, 0, 0, 0, 31, 0);
                v8_2.setUrl(v14_1.n());
                v8_2.setTitle(v14_1.o());
                String v13_14 = kotlin.text.StringsKt.substringAfterLast(v14_1.o(), 46, "").toLowerCase(java.util.Locale.ROOT);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_14, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                v8_2.setContent_type(v13_14);
                v8_2.setTo_vector(1);
                v3_14.add(v8_2);
                v8_3 = v40_1;
            }
            int v40_2 = v8_3;
            v16_2 = 0;
            String v7_5 = new java.util.ArrayList();
            com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v3_15 = v3_14.iterator();
            while (v3_15.hasNext()) {
                com.yunke.repository.model.UpdateAgentBodyModel v8_1 = v3_15.next();
                if (((com.yunke.repository.model.DocumentCreateModel) v8_1).getContent_type().length() > 0) {
                    v7_5.add(v8_1);
                }
            }
            com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v3_17 = com.yunke.common.i.d();
            com.yunke.repository.model.UpdateAgentBodyModel v8_8 = com.yunke.helper.jq.JQAiUtils.a.b();
            if (!kotlin.text.StringsKt.isBlank(v8_8)) {
                if (!this.j) {
                    String v4_4 = new com.yunke.repository.model.UpdateAgentBodyModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 262143, 0);
                    v4_4.setBusiness_id(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel.G.a());
                    v4_4.setName(kotlin.text.StringsKt.trim(v1_36.w()).toString());
                    v4_4.setPrompt(v1_36.r());
                    v4_4.setModel_id(v1_36.v().g());
                    v4_4.setUser_id(v3_17.getUserId());
                    java.util.Map v1_4 = v3_17.getName();
                    if (v1_4 != null) {
                        v15 = v1_4;
                    } else {
                        v1_4 = v3_17.getPhone();
                        if (v1_4 != null) {
                        }
                    }
                    java.util.Map v1_11;
                    v4_4.setUser_name(v15);
                    v4_4.setType(kotlin.coroutines.jvm.internal.Boxing.boxInt(2));
                    v4_4.setSource(v3_17.getUserId());
                    java.util.Map v1_7 = this.l;
                    if (v1_7 == null) {
                        v1_11 = 0;
                    } else {
                        java.util.Map v1_8 = v1_7.getDatasets();
                        if (v1_8 == null) {
                        } else {
                            java.util.Map v1_10 = ((com.yunke.repository.model.AgentDatasetInfo) kotlin.collections.CollectionsKt.firstOrNull(v1_8));
                            if (v1_10 == null) {
                            } else {
                                v1_11 = v1_10.getId();
                            }
                        }
                    }
                    if ((v1_11 != null) && (!kotlin.text.StringsKt.isBlank(v1_11))) {
                        v4_4.setDataset_documents(kotlin.collections.MapsKt.mutableMapOf(new kotlin.Pair[] {kotlin.TuplesKt.to(v1_11, kotlin.collections.CollectionsKt.toMutableList(v7_5))})));
                    }
                    com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v3_1 = this.a;
                    java.util.List v6_5 = this.f;
                    String v7_0 = v3_17.getUserId();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_0, "user.userId");
                    v9.d = 2;
                    v1_13 = v3_1.F(v8_8, v6_5, 2, v7_0, v4_4, v9);
                    if (v1_13 != v2_2) {
                        java.util.Map v1_44 = ((com.yunke.entity.DataEntity) v1_13);
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_44.getCode(), "200")) {
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v2_11 = v1_44.getCode();
                            java.util.Map v1_45 = v1_44.getMessage();
                            com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v3_12 = new StringBuilder();
                            v3_12.append("更新智能体失败：code=");
                            v3_12.append(v2_11);
                            v3_12.append(" msg=");
                            v3_12.append(v1_45);
                            com.yunke.util.j.c("HostingEmployeeEdit", v3_12.toString());
                            throw new IllegalStateException("更新智能体失败");
                        }
                        return v16_2;
                    }
                } else {
                    com.yunke.repository.model.CreateAgentBodyModel v12_0 = new com.yunke.repository.model.CreateAgentBodyModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 262143, 0);
                    v12_0.setBusiness_id(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel.G.a());
                    v12_0.setName(kotlin.text.StringsKt.trim(v1_36.w()).toString());
                    v12_0.setPrompt(v1_36.r());
                    v12_0.setModel_id(v1_36.v().g());
                    v12_0.setStatus(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
                    v12_0.setCreate_knowledge_base(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
                    v12_0.setTemperature(kotlin.coroutines.jvm.internal.Boxing.boxFloat(1060320051));
                    v12_0.setSource(v3_17.getUserId());
                    v12_0.setType(kotlin.coroutines.jvm.internal.Boxing.boxInt(2));
                    v12_0.setUser_id(v3_17.getUserId());
                    java.util.Map v1_27 = v3_17.getName();
                    if (v1_27 != null) {
                        v15 = v1_27;
                    } else {
                        v1_27 = v3_17.getPhone();
                        if (v1_27 != null) {
                        }
                    }
                    v12_0.setUser_name(v15);
                    v12_0.setMax_length(kotlin.coroutines.jvm.internal.Boxing.boxInt(v40_2));
                    if (!v7_5.isEmpty()) {
                        v12_0.setDocuments(kotlin.collections.CollectionsKt.toMutableList(v7_5));
                    }
                    java.util.Map v1_31 = this.a;
                    v9.a = this;
                    v9.d = 1;
                    v1_13 = v1_31.f(v8_8, v12_0, v9);
                    if (v1_13 != v2_2) {
                        v2_4 = this;
                        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v3_6;
                        java.util.Map v1_37 = ((com.yunke.entity.DataEntity) v1_13);
                        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v3_5 = ((com.yunke.repository.model.AgentDetailEntity) v1_37.getData());
                        if (v3_5 == null) {
                            v3_6 = v16_2;
                        } else {
                            v3_6 = v3_5.getId();
                        }
                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_37.getCode(), "201")) || ((v3_6 == null) || (v3_6.length() == 0))) {
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v2_7 = v1_37.getCode();
                            java.util.Map v1_38 = v1_37.getMessage();
                            com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v3_8 = new StringBuilder();
                            v3_8.append("创建智能体失败：code=");
                            v3_8.append(v2_7);
                            v3_8.append(" msg=");
                            v3_8.append(v1_38);
                            com.yunke.util.j.c("HostingEmployeeEdit", v3_8.toString());
                            throw new IllegalStateException("创建智能体失败");
                        } else {
                            v2_4.f = v3_6;
                        }
                        return v16_2;
                    }
                }
                return v2_2;
            } else {
                if (this.j) {
                    v12_1 = "创建智能体失败";
                }
                throw new IllegalStateException(v12_1);
            }
        } else {
            if (v3_2 == 1) {
                v2_4 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel) v9.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                v16_2 = 0;
            } else {
                if (v3_2 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v1_13);
                    v16_2 = 0;
                }
            }
        }
        return v16_2;
    }

    private final Object I(kotlin.coroutines.Continuation p29)
    {
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v2_13;
        Object v1_9 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) this.b.getValue());
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v2_14 = v1_9.t();
        Object v4_0 = 0;
        if ((v2_14 == null) || (!v2_14.isEmpty())) {
            com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v2_10 = v2_14.iterator();
            while (v2_10.hasNext()) {
                if (((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) v2_10.next()).p().length() > 0) {
                    v2_13 = 0;
                }
            }
            if (v1_9.t().isEmpty()) {
            } else {
                v2_13 = 1;
            }
        }
        int v5_10 = new com.yunke.repository.model.EnterpriseAiContentModel(0, 0, 0, 7, 0);
        v5_10.setName(kotlin.text.StringsKt.trim(v1_9.w()).toString());
        v5_10.setPhone(kotlin.text.StringsKt.trim(v1_9.x()).toString());
        v5_10.setCareer(kotlin.text.StringsKt.trim(v1_9.q()).toString());
        com.yunke.repository.model.GetEnterpriseDetailsModel v7_2 = new com.yunke.repository.model.GetEnterpriseDetailsModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 262143, 0);
        v7_2.setRobot_id(this.f);
        v7_2.setCreated_type(1);
        com.yunke.common.net.request.hosting.CreateRobotBody v3_8 = com.yunke.common.i.d().getUserId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "getUser().userId");
        v7_2.setUser_id(v3_8);
        v7_2.setName(kotlin.text.StringsKt.trim(v1_9.w()).toString());
        v7_2.setRelation_library_type(v2_13);
        v7_2.setAlert(v1_9.r());
        if (v1_9.v().f()) {
            v4_0 = Integer.parseInt(v1_9.v().g());
        }
        v7_2.setModel(v4_0);
        v7_2.setCustom_form(com.yunke.util.GsonUtils.a.d(v5_10));
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v2_8 = com.yunke.common.i.d().getUserCompanyId();
        if (v2_8 == null) {
            v2_8 = "";
        }
        v7_2.setCompany_code(v2_8);
        v7_2.setIcon("");
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v2_9 = this.a;
        Object v1_1 = v1_9.t();
        com.yunke.common.net.request.hosting.CreateRobotBody v3_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_1, 10));
        Object v1_2 = v1_1.iterator();
        while (v1_2.hasNext()) {
            v3_2.add(((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) v1_2.next()).n());
        }
        Object v1_4 = new java.util.ArrayList();
        com.yunke.common.net.request.hosting.CreateRobotBody v3_3 = v3_2.iterator();
        while (v3_3.hasNext()) {
            Object v4_5 = v3_3.next();
            if (((String) v4_5).length() > 0) {
                v1_4.add(v4_5);
            }
        }
        return v2_9.g(new com.yunke.common.net.request.hosting.CreateRobotBody(v7_2, kotlin.collections.CollectionsKt.toMutableList(v1_4)), p29);
    }

    private final void J(String p7)
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$sendToast$1(this, p7, 0), 3, 0);
        return;
    }

    public static final synthetic String a(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel p0, String p1, String p2)
    {
        return p0.p(p1, p2);
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository b(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic String c(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel p0)
    {
        return p0.g;
    }

    public static final synthetic kotlinx.coroutines.channels.Channel d(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow e(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic Object f(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel p0, kotlin.coroutines.Continuation p1)
    {
        return p0.u(p1);
    }

    public static final synthetic Object g(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel p0, kotlin.coroutines.Continuation p1)
    {
        return p0.x(p1);
    }

    public static final synthetic void h(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel p0, String p1, kotlin.jvm.functions.Function1 p2)
    {
        p0.y(p1, p2);
        return;
    }

    public static final synthetic Object i(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel p0, kotlin.coroutines.Continuation p1)
    {
        return p0.H(p1);
    }

    public static final synthetic Object j(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel p0, kotlin.coroutines.Continuation p1)
    {
        return p0.I(p1);
    }

    private final void k()
    {
        if ((!this.j) && ((!kotlin.jvm.internal.Intrinsics.areEqual(this.g, "5")) || ((this.i) || ((!this.h) || (!this.k))))) {
            int v17 = 0;
        } else {
            v17 = 1;
        }
        boolean v1_3 = this.b;
        do {
            int v13;
            int v6_0 = v1_3.getValue();
            if ((kotlin.jvm.internal.Intrinsics.areEqual(this.g, "5")) || (!this.h)) {
                v13 = 0;
            } else {
                v13 = 1;
            }
            int v15;
            int v7_3 = this.i;
            if ((v7_3 != 0) || (!this.h)) {
                v15 = 0;
            } else {
                v15 = 1;
            }
        } while(!v1_3.compareAndSet(v6_0, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v6_0), 0, 0, 0, 0, 0, 0, 0, v13, (v7_3 ^ 1), v15, (v7_3 ^ 1), v17, 0, 0, 12415, 0)));
        return;
    }

    private final String p(String p2, String p3)
    {
        if (!kotlin.text.StringsKt.isBlank(p2)) {
            return p2;
        } else {
            return p3;
        }
    }

    private final Object u(kotlin.coroutines.Continuation p28)
    {
        boolean v2_1;
        if (!(p28 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$loadAgentDetail$1)) {
            v2_1 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$loadAgentDetail$1(this, p28);
        } else {
            v2_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$loadAgentDetail$1) p28);
            int v3_6 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$loadAgentDetail$1) p28).d;
            if ((v3_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$loadAgentDetail$1) p28).d = (v3_6 - -2147483648);
            }
        }
        boolean v2_6;
        com.yunke.repository.model.DocumentEntity v8_0 = v2_1;
        kotlin.Unit v1_1 = v8_0.b;
        boolean v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v3_1 = v8_0.d;
        if (v3_1 == 0) {
            String v6_0;
            kotlin.ResultKt.throwOnFailure(v1_1);
            kotlin.Unit v1_4 = this.h;
            if (v1_4 == null) {
                v6_0 = 1;
            } else {
                v6_0 = 2;
            }
            boolean v7_2;
            if (v1_4 == null) {
                v7_2 = 0;
            } else {
                v7_2 = com.yunke.common.i.d().getUserId();
            }
            int v3_3 = this.a;
            kotlin.Unit v1_8 = com.yunke.helper.jq.JQAiUtils.a.b();
            String v5_10 = this.f;
            v8_0.a = this;
            v8_0.d = 1;
            v1_1 = v3_3.i(v1_8, v5_10, v6_0, v7_2, v8_0);
            if (v1_1 != v2_3) {
                v2_6 = this;
            } else {
                return v2_3;
            }
        } else {
            if (v3_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_6 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
            }
        }
        kotlin.Unit v1_11 = ((com.yunke.entity.DataEntity) v1_1);
        int v3_5 = ((com.yunke.repository.model.AgentDetailEntity) v1_11.getData());
        if (v3_5 != 0) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_11.getCode(), "200")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_11.getCode(), "10000"))) {
                v3_5 = 0;
            }
            if (v3_5 != 0) {
                v2_6.l = v3_5;
                kotlin.Unit v1_14 = v3_5.getDatasets();
                if (v1_14 == null) {
                    v1_14 = kotlin.collections.CollectionsKt.emptyList();
                }
                java.util.ArrayList v4_1 = new java.util.ArrayList();
                kotlin.Unit v1_15 = v1_14.iterator();
                while (v1_15.hasNext()) {
                    String v5_8 = ((com.yunke.repository.model.AgentDatasetInfo) v1_15.next()).getDocuments();
                    if (v5_8 == null) {
                        v5_8 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    boolean v7_1 = new java.util.ArrayList();
                    String v5_9 = v5_8.iterator();
                    while (v5_9.hasNext()) {
                        int v11_2;
                        com.yunke.repository.model.DocumentEntity v8_3 = ((com.yunke.repository.model.DocumentEntity) v5_9.next());
                        String v10_0 = v8_3.getId();
                        if ((v10_0 != null) && (v10_0.length() != 0)) {
                            String v12_1;
                            String v10_2 = v8_3.getTitle();
                            if (v10_2 != null) {
                                v12_1 = v10_2;
                            } else {
                                v12_1 = "";
                            }
                            v11_2 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel(v12_1, v8_3.getId(), v8_3.getId(), 0, 0, 0, 0, 0, 248, 0);
                        } else {
                            v11_2 = 0;
                        }
                        if (v11_2 != 0) {
                            v7_1.add(v11_2);
                        }
                    }
                    kotlin.collections.CollectionsKt.addAll(v4_1, v7_1);
                }
                kotlin.Unit v1_16 = v2_6.b;
                while(true) {
                    boolean v2_9 = v1_16.getValue();
                    String v10_4 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v2_9);
                    String v5_0 = v3_5.getName();
                    if (kotlin.text.StringsKt.isBlank(v5_0)) {
                        v5_0 = v10_4.w();
                    }
                    String v12_0 = v5_0;
                    String v5_1 = v3_5.getPrompt();
                    if (v5_1 == null) {
                        v5_1 = v10_4.r();
                    }
                    String v5_3;
                    int v15_0 = v5_1;
                    String v5_2 = v3_5.getModel();
                    if (v5_2 == null) {
                        v5_3 = v3_5.getModel_id();
                    } else {
                        v5_3 = v5_2.getId();
                        if (v5_3 == null) {
                        }
                    }
                    int v18_0;
                    int v17_0 = v5_3;
                    String v5_4 = v3_5.getModel();
                    if (v5_4 == null) {
                        v18_0 = "";
                    } else {
                        String v5_5 = v5_4.getModel_name();
                        if (v5_5 != null) {
                            v18_0 = v5_5;
                        }
                    }
                    java.util.ArrayList v16_2 = v4_1;
                    if (v1_16.compareAndSet(v2_9, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(v10_4, 0, v12_0, 0, 0, v15_0, v16_2, new com.yunke.helper.ui.newMain.aiHosting.model.HostingModelUiModel(v17_0, v18_0, 0, 4, 0), 0, 0, 0, 0, 0, 0, 0, 16269, 0))) {
                        break;
                    }
                    v4_1 = v16_2;
                }
                return kotlin.Unit.INSTANCE;
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void v()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$loadCreateDefaults$1(this, 0), 3, 0);
        return;
    }

    private final void w()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$loadDetail$1(this, 0), 3, 0);
        return;
    }

    private final Object x(kotlin.coroutines.Continuation p27)
    {
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v2_1;
        if (!(p27 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$loadRobotConfig$1)) {
            v2_1 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$loadRobotConfig$1(this, p27);
        } else {
            v2_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$loadRobotConfig$1) p27);
            boolean v3_6 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$loadRobotConfig$1) p27).d;
            if ((v3_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$loadRobotConfig$1) p27).d = (v3_6 - -2147483648);
            }
        }
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v2_9;
        boolean v1_1 = v2_1.b;
        boolean v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_1 = v2_1.d;
        if (v4_1 == null) {
            int v7_7;
            kotlin.ResultKt.throwOnFailure(v1_1);
            boolean v1_8 = this.a;
            String v4_3 = this.f;
            int v7_6 = kotlin.text.StringsKt.toIntOrNull(this.g);
            if (v7_6 == 0) {
                v7_7 = 2;
            } else {
                v7_7 = v7_6.intValue();
            }
            v2_1.a = this;
            v2_1.d = 1;
            v1_1 = v1_8.u(v4_3, v7_7, v2_1);
            if (v1_1 != v3_2) {
                v2_9 = this;
            } else {
                return v3_2;
            }
        } else {
            if (v4_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_9 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
            }
        }
        boolean v1_13 = ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) v1_1);
        v2_9.k = v1_13.isModify();
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v2_13 = v2_9.k();
        boolean v3_4 = v1_13.getRobotInfo();
        if (!v3_4) {
            boolean v1_14 = v1_13.getYxzRobotInfo();
            if (v1_14) {
                boolean v3_5 = v1_14.getDatasets();
                if (!v3_5) {
                    v3_5 = kotlin.collections.CollectionsKt.emptyList();
                }
                String v11_2 = new java.util.ArrayList();
                boolean v3_7 = v3_5.iterator();
                while (v3_7.hasNext()) {
                    String v12_2;
                    com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v5_1 = ((com.yunke.repository.model.YxzSubAccountInfo) v3_7.next());
                    if (!kotlin.text.StringsKt.isBlank(v5_1.getId())) {
                        v12_2 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel(v5_1.getName(), v5_1.getId(), 0, 0, 0, 0, 0, 0, 252, 0);
                    } else {
                        v12_2 = 0;
                    }
                    if (v12_2 != null) {
                        v11_2.add(v12_2);
                    }
                }
                com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v2_14 = v2_13.b;
                do {
                    boolean v3_8 = v2_14.getValue();
                    com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v5_6 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v3_8);
                    String v4_6 = v1_14.getPrompt();
                    if (v4_6 == null) {
                        v4_6 = v5_6.r();
                    }
                    String v4_8;
                    int v10_1 = v4_6;
                    String v4_7 = v1_14.getModel();
                    if (v4_7 == null) {
                        v4_8 = v1_14.getModel_id();
                    } else {
                        v4_8 = v4_7.getId();
                        if (v4_8 == null) {
                        }
                    }
                    String v6_6;
                    String v6_5 = v1_14.getModel();
                    int v7_0 = "";
                    if (v6_5 == null) {
                        v6_6 = "";
                    } else {
                        v6_6 = v6_5.getModel_name();
                        if (v6_6 == null) {
                        }
                    }
                    int v8_9 = v1_14.getModel();
                    if (v8_9 != 0) {
                        int v8_0 = v8_9.getModel_logo();
                        if (v8_0 != 0) {
                            v7_0 = v8_0;
                        }
                    }
                } while(!v2_14.compareAndSet(v3_8, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(v5_6, 0, 0, 0, 0, v10_1, v11_2, new com.yunke.helper.ui.newMain.aiHosting.model.HostingModelUiModel(v4_8, v6_6, v7_0), 0, 0, 0, 0, 0, 0, 0, 16271, 0)));
            }
        } else {
            int v7_3;
            boolean v1_2 = v3_4.getCustom_form();
            if (!v1_2) {
                v7_3 = 0;
            } else {
                if (kotlin.text.StringsKt.isBlank(v1_2)) {
                    v1_2 = 0;
                }
                if (!v1_2) {
                } else {
                    v7_3 = ((com.yunke.repository.model.EnterpriseAiContentModel) com.yunke.util.GsonUtils.a.a(v1_2, com.yunke.repository.model.EnterpriseAiContentModel));
                }
            }
            boolean v1_5 = v3_4.getFile_relation();
            int v14_3 = new java.util.ArrayList();
            boolean v1_6 = v1_5.iterator();
            while (v1_6.hasNext()) {
                com.yunke.helper.ui.newMain.aiHosting.model.HostingModelUiModel v15_5;
                int v8_7 = ((java.util.List) v1_6.next());
                if (v8_7.size() == 2) {
                    v15_5 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel(((String) v8_7.get(1)), ((String) v8_7.get(0)), 0, 0, 0, 0, 0, 0, 252, 0);
                } else {
                    v15_5 = 0;
                }
                if (v15_5 != null) {
                    v14_3.add(v15_5);
                }
            }
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v5_2 = v2_13.b;
            do {
                boolean v1_7 = v5_2.getValue();
                int v8_5 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v1_7);
                com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v2_2 = v3_4.getAlert();
                if (v2_2 == null) {
                    v2_2 = v8_5.r();
                }
                com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v2_3;
                int v13_2 = v2_2;
                if (v7_3 == 0) {
                    v2_3 = v8_5.q();
                } else {
                    v2_3 = v7_3.getCareer();
                    if (v2_3 == null) {
                    }
                }
                String v11_0 = v2_3;
                com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v2_4;
                if (v7_3 == 0) {
                    v2_4 = v8_5.x();
                } else {
                    v2_4 = v7_3.getPhone();
                    if (v2_4 == null) {
                    }
                }
            } while(!v5_2.compareAndSet(v1_7, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(v8_5, 0, 0, v11_0, v2_4, v13_2, v14_3, new com.yunke.helper.ui.newMain.aiHosting.model.HostingModelUiModel(String.valueOf(v3_4.getModel()), v3_4.getModel_name(), v3_4.getModel_logo()), 0, 0, 0, 0, 0, 0, 0, 16259, 0)));
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void y(String p21, kotlin.jvm.functions.Function1 p22)
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.b;
        do {
            boolean v2_0 = v1.getValue();
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v3_2 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v2_0);
            int v4_2 = v3_2.t();
            java.util.ArrayList v9_0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v4_2, 10));
            int v4_0 = v4_2.iterator();
            if (!v4_0.hasNext()) {
                kotlin.jvm.functions.Function1 v6 = p22;
            } else {
                com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel v5_4 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) v4_0.next());
                if (kotlin.jvm.internal.Intrinsics.areEqual(v5_4.o(), p21)) {
                    v5_4 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) p22.invoke(v5_4));
                }
                v9_0.add(v5_4);
                while (v4_0.hasNext()) {
                }
            }
        } while(!v1.compareAndSet(v2_0, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(v3_2, 0, 0, 0, 0, 0, v9_0, 0, 0, 0, 0, 0, 0, 0, 0, 16351, 0)));
        return;
    }

    public final void A(String p22)
    {
        String v6 = p22;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "text");
        kotlinx.coroutines.flow.MutableStateFlow v1_0 = this.b;
        while(true) {
            int v2_1 = v1_0.getValue();
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v0_2 = v1_0;
            if (v0_2.compareAndSet(v2_1, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v2_1), 0, 0, 0, 0, v6, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16367, 0))) {
                break;
            }
            v6 = p22;
            v1_0 = v0_2;
        }
        return;
    }

    public final void B(String p32, String p33)
    {
        String v2 = p32;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "fileName");
        String v6 = p33;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "path");
        kotlinx.coroutines.flow.MutableStateFlow v12 = this.b;
        while(true) {
            Object v13 = v12.getValue();
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v14_1 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v13);
            if (v12.compareAndSet(v13, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(v14_1, 0, 0, 0, 0, 0, kotlin.collections.CollectionsKt.plus(v14_1.t(), new com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel(v2, 0, 0, 0, v6, 0, 0, 0, 238, 0)), 0, 0, 0, 0, 0, 0, 0, 0, 16351, 0))) {
                break;
            }
            v2 = p32;
            v6 = p33;
        }
        return;
    }

    public final void C(String p24, String p25, String p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "icon");
        kotlinx.coroutines.flow.MutableStateFlow v4 = this.b;
        do {
            boolean v5_0 = v4.getValue();
        } while(!v4.compareAndSet(v5_0, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v5_0), 0, 0, 0, 0, 0, 0, new com.yunke.helper.ui.newMain.aiHosting.model.HostingModelUiModel(p24, p25, p26), 0, 0, 0, 0, 0, 0, 0, 16319, 0)));
        return;
    }

    public final boolean D()
    {
        return this.h;
    }

    public final void E(com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "file");
        kotlinx.coroutines.flow.MutableStateFlow v2 = this.b;
        do {
            boolean v3_1 = v2.getValue();
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v4_2 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v3_1);
            int v5_0 = v4_2.t();
            java.util.ArrayList v10_1 = new java.util.ArrayList();
            int v5_1 = v5_0.iterator();
            if (!v5_1.hasNext()) {
            } else {
                int v6_2 = v5_1.next();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) v6_2), p22)) {
                    v10_1.add(v6_2);
                    while (v5_1.hasNext()) {
                    }
                }
            }
        } while(!v2.compareAndSet(v3_1, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(v4_2, 0, 0, 0, 0, 0, v10_1, 0, 0, 0, 0, 0, 0, 0, 0, 16351, 0)));
        return;
    }

    public final String F()
    {
        return this.g;
    }

    public final void G()
    {
        String v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) this.b.getValue());
        if ((v0_2.s()) && (!v0_2.y())) {
            kotlinx.coroutines.CoroutineScope v1_2 = kotlin.text.StringsKt.trim(v0_2.w()).toString();
            int v2_0 = v0_2.r();
            int v3_1 = kotlin.jvm.internal.Intrinsics.areEqual(this.g, "5");
            if (v1_2.length() != 0) {
                if (v2_0.length() != 0) {
                    if ((v3_1 == 0) || (v0_2.v().f())) {
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$save$1(this, v3_1, 0), 3, 0);
                    } else {
                        this.J("请选择AI模型");
                        return;
                    }
                } else {
                    this.J("请设置描述");
                    return;
                }
            } else {
                this.J("请设置名称");
                return;
            }
        }
        return;
    }

    public final void K(boolean p21)
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.b;
        do {
            boolean v2_1 = v1.getValue();
        } while(!v1.compareAndSet(v2_1, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v2_1), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p21, 8191, 0)));
        return;
    }

    public final void L(String p22)
    {
        String v4 = p22;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "value");
        kotlinx.coroutines.flow.MutableStateFlow v1_0 = this.b;
        while(true) {
            int v2_1 = v1_0.getValue();
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v0_2 = v1_0;
            if (v0_2.compareAndSet(v2_1, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v2_1), 0, 0, v4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16379, 0))) {
                break;
            }
            v4 = p22;
            v1_0 = v0_2;
        }
        return;
    }

    public final void M(String p22)
    {
        String v6 = p22;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "value");
        kotlinx.coroutines.flow.MutableStateFlow v1_0 = this.b;
        while(true) {
            int v2_1 = v1_0.getValue();
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v0_2 = v1_0;
            if (v0_2.compareAndSet(v2_1, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v2_1), 0, 0, 0, 0, v6, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16367, 0))) {
                break;
            }
            v6 = p22;
            v1_0 = v0_2;
        }
        return;
    }

    public final void N(String p22)
    {
        String v3 = p22;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "value");
        kotlinx.coroutines.flow.MutableStateFlow v1_0 = this.b;
        while(true) {
            int v2_1 = v1_0.getValue();
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v0_2 = v1_0;
            if (v0_2.compareAndSet(v2_1, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v2_1), 0, v3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16381, 0))) {
                break;
            }
            v3 = p22;
            v1_0 = v0_2;
        }
        return;
    }

    public final void O(String p22)
    {
        String v5 = p22;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "value");
        kotlinx.coroutines.flow.MutableStateFlow v1_0 = this.b;
        while(true) {
            int v2_1 = v1_0.getValue();
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v0_2 = v1_0;
            if (v0_2.compareAndSet(v2_1, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v2_1), 0, 0, 0, v5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16375, 0))) {
                break;
            }
            v5 = p22;
            v1_0 = v0_2;
        }
        return;
    }

    public final void l(boolean p9)
    {
        int v0_6 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) this.b.getValue()).t();
        int v1 = 1;
        if (!p9) {
            if ((v0_6 == 0) || (!v0_6.isEmpty())) {
                int v0_1 = v0_6.iterator();
                while (v0_1.hasNext()) {
                    if (((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) v0_1.next()).p().length() > 0) {
                    }
                }
                v1 = 0;
            }
        } else {
            if ((v0_6 == 0) || (!v0_6.isEmpty())) {
                int v0_4 = v0_6.iterator();
                while (v0_4.hasNext()) {
                    if (((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) v0_4.next()).n().length() > 0) {
                    }
                }
            }
        }
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$chooseKnowledgeSource$1(v1, this, p9, 0), 3, 0);
        return;
    }

    public final String m()
    {
        java.util.ArrayList v1_6 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) this.b.getValue()).t();
        java.util.Iterator v2_0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_6, 10));
        java.util.ArrayList v1_1 = v1_6.iterator();
        while (v1_1.hasNext()) {
            v2_0.add(((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) v1_1.next()).n());
        }
        java.util.ArrayList v1_3 = new java.util.ArrayList();
        java.util.Iterator v2_1 = v2_0.iterator();
        while (v2_1.hasNext()) {
            Object v3_3 = v2_1.next();
            if (((String) v3_3).length() > 0) {
                v1_3.add(v3_3);
            }
        }
        return com.yunke.util.GsonUtils.a.d(v1_3);
    }

    public final String n(com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "file");
        String v3_4 = p3.k();
        if (kotlin.text.StringsKt.isBlank(v3_4)) {
            String v3_5 = this.l;
            if (v3_5 != null) {
                String v3_1 = v3_5.getDatasets();
                if (v3_1 != null) {
                    String v3_3 = ((com.yunke.repository.model.AgentDatasetInfo) kotlin.collections.CollectionsKt.firstOrNull(v3_1));
                    if (v3_3 != null) {
                        v3_4 = v3_3.getId();
                        if ((v3_4 != null) && (!kotlin.text.StringsKt.isBlank(v3_4))) {
                            int v0_2 = 0;
                        } else {
                            v0_2 = 1;
                        }
                        if (v0_2 != 0) {
                            return 0;
                        } else {
                            return v3_4;
                        }
                    }
                }
            }
            v3_4 = 0;
        }
    }

    public final String o()
    {
        if (!this.i) {
            if ((this.h) && (this.k)) {
                return "当前暂不支持编辑";
            } else {
                return "当前数智员工由企业管理员设置，不支持修改";
            }
        } else {
            return "当前数智员工不支持修改";
        }
    }

    public final kotlinx.coroutines.flow.Flow q()
    {
        return this.e;
    }

    public final kotlinx.coroutines.flow.StateFlow r()
    {
        return this.c;
    }

    public final void s(String p24, String p25, String p26, boolean p27, boolean p28, boolean p29)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "robotName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "robotType");
        if (!this.m) {
            kotlinx.coroutines.flow.MutableStateFlow v3_3;
            this.m = 1;
            this.f = p24;
            if (!kotlin.text.StringsKt.isBlank(p26)) {
                v3_3 = p26;
            } else {
                v3_3 = "2";
            }
            this.g = v3_3;
            this.h = p27;
            this.i = p28;
            this.j = p29;
            void v0_1 = this.k();
            kotlinx.coroutines.flow.MutableStateFlow v3_6 = v0_1.b;
            do {
                String v8;
                boolean v5_0 = v3_6.getValue();
                if (!p29) {
                    v8 = p25;
                } else {
                    v8 = "";
                }
            } while(!v3_6.compareAndSet(v5_0, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v5_0), 0, v8, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16381, 0)));
            if (!p29) {
                if (!kotlin.text.StringsKt.isBlank(p24)) {
                    v0_1.w();
                }
            } else {
                v0_1.v();
                return;
            }
        }
        return;
    }

    public final boolean t()
    {
        return this.j;
    }

    public final void z(java.util.List p22)
    {
        java.util.List v7 = p22;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "files");
        kotlinx.coroutines.flow.MutableStateFlow v1_0 = this.b;
        while(true) {
            int v2_1 = v1_0.getValue();
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v0_2 = v1_0;
            if (v0_2.compareAndSet(v2_1, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v2_1), 0, 0, 0, 0, 0, v7, 0, 0, 0, 0, 0, 0, 0, 0, 16351, 0))) {
                break;
            }
            v7 = p22;
            v1_0 = v0_2;
        }
        return;
    }
}
