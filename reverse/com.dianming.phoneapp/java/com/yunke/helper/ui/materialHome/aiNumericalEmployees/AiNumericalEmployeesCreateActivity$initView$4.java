package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
final class AiNumericalEmployeesCreateActivity$initView$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity a;

    AiNumericalEmployeesCreateActivity$initView$4(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.AgentDetailEntity p9)
    {
        if (p9 != null) {
            if (!com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.f0(this.a)) {
                int v1_14 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.b0(this.a);
                String v2_0 = new StringBuilder();
                v2_0.append("开始回显agentDetail，robotType=");
                v2_0.append(v1_14);
                com.yunke.util.j.a("LogIntercepto---", v2_0.toString());
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.N(this.a, p9);
                int v1_4 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.i0(this.a);
                String v2_6 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.g0(this.a);
                String v3_7 = new StringBuilder();
                v3_7.append("isOnlyOne=");
                v3_7.append(v1_4);
                v3_7.append(", isModify=");
                v3_7.append(v2_6);
                com.yunke.util.j.a("LogIntercepto---", v3_7.toString());
                androidx.constraintlayout.widget.ConstraintLayout v9_4 = p9.getDatasets();
                if ((v9_4 != null) && (!v9_4.isEmpty())) {
                    com.yunke.util.j.a("LogIntercepto---", "可以编辑状态，从datasets中直接获取documents列表");
                    int v1_11 = new java.util.ArrayList();
                    androidx.constraintlayout.widget.ConstraintLayout v9_5 = v9_4.iterator();
                    while (v9_5.hasNext()) {
                        String v2_2 = ((com.yunke.repository.model.AgentDatasetInfo) v9_5.next());
                        if (v2_2 != null) {
                            String v2_3 = v2_2.getDocuments();
                            if ((v2_3 != null) && (!v2_3.isEmpty())) {
                                String v2_4 = v2_3.iterator();
                                while (v2_4.hasNext()) {
                                    String v3_4 = ((com.yunke.repository.model.DocumentEntity) v2_4.next());
                                    if ((v3_4 != null) && (!android.text.TextUtils.isEmpty(v3_4.getId()))) {
                                        com.yunke.common.net.entity.MaterialMsgsEntity v4_3 = new com.yunke.common.net.entity.MaterialMsgsEntity();
                                        boolean v5_0 = this.a;
                                        String v6_0 = v3_4.getTitle();
                                        String v7 = "";
                                        if (v6_0 == null) {
                                            v6_0 = "";
                                        }
                                        v4_3.setFileName(v6_0);
                                        v4_3.setFileId(v3_4.getUrl());
                                        String v6_2 = v3_4.getDescription();
                                        if (v6_2 != null) {
                                            v7 = v6_2;
                                        }
                                        v4_3.setDesc(v7);
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.b0(v5_0), "5")) {
                                            v4_3.setDocument_id(v3_4.getId());
                                        }
                                        v1_11.add(v4_3);
                                    }
                                }
                            }
                        }
                    }
                    String v3_8 = 0;
                    if (v1_11.isEmpty()) {
                        if (!com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.i0(this.a)) {
                            androidx.constraintlayout.widget.ConstraintLayout v9_10 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.T(this.a);
                            if (v9_10 != null) {
                                v3_8 = v9_10;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v3_8.clLearning.setVisibility(8);
                        }
                        com.yunke.util.j.a("LogIntercepto---", "datasets中的documents列表为空");
                    } else {
                        if (!com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.j0(this.a)) {
                            androidx.constraintlayout.widget.ConstraintLayout v9_16 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.T(this.a);
                            if (v9_16 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v9_16 = 0;
                            }
                            v9_16.clLearning.setVisibility(0);
                        }
                        androidx.constraintlayout.widget.ConstraintLayout v9_19 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.X(this.a);
                        if (v9_19 != null) {
                            v3_8 = v9_19;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                        }
                        v3_8.setNewInstance(v1_11);
                        androidx.constraintlayout.widget.ConstraintLayout v9_21 = v1_11.size();
                        int v1_16 = new StringBuilder();
                        v1_16.append("文档列表已从datasets中获取并展示到fileAdapter，数量=");
                        v1_16.append(v9_21);
                        com.yunke.util.j.a("LogIntercepto---", v1_16.toString());
                        return;
                    }
                }
                return;
            } else {
                com.yunke.util.j.a("LogIntercepto---", "isFromGetDetails=true，不进行回显");
                return;
            }
        } else {
            com.yunke.util.j.a("LogIntercepto---", "agentDetail为null，不进行回显");
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.AgentDetailEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
