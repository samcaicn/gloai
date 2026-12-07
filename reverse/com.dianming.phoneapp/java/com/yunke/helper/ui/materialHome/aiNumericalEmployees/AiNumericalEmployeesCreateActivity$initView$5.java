package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
final class AiNumericalEmployeesCreateActivity$initView$5 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity a;

    AiNumericalEmployeesCreateActivity$initView$5(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.DocumentsListEntity p11)
    {
        if (p11 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v11_10 = p11.getDocuments();
            String v3 = 0;
            if ((v11_10 != null) && (!v11_10.isEmpty())) {
                java.util.ArrayList v4_0 = v11_10.size();
                String v5_2 = new StringBuilder();
                v5_2.append("获取到文档列表，数量=");
                v5_2.append(v4_0);
                com.yunke.util.j.a("LogIntercepto---", v5_2.toString());
                java.util.ArrayList v4_3 = new java.util.ArrayList();
                androidx.constraintlayout.widget.ConstraintLayout v11_8 = v11_10.iterator();
                while (v11_8.hasNext()) {
                    String v5_5 = ((com.yunke.repository.model.DocumentEntity) v11_8.next());
                    if ((v5_5 != null) && (!android.text.TextUtils.isEmpty(v5_5.getId()))) {
                        com.yunke.common.net.entity.MaterialMsgsEntity v6_4 = new com.yunke.common.net.entity.MaterialMsgsEntity();
                        boolean v7_2 = this.a;
                        String v8_2 = v5_5.getTitle();
                        String v9 = "";
                        if (v8_2 == null) {
                            v8_2 = "";
                        }
                        v6_4.setFileName(v8_2);
                        v6_4.setFileId(v5_5.getId());
                        String v8_0 = v5_5.getDescription();
                        if (v8_0 != null) {
                            v9 = v8_0;
                        }
                        v6_4.setDesc(v9);
                        if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.b0(v7_2), "5")) {
                            v6_4.setDocument_id(v5_5.getId());
                        }
                        v4_3.add(v6_4);
                    }
                }
                if (v4_3.isEmpty()) {
                    com.yunke.util.j.a("LogIntercepto---", "转换后的文件列表为空");
                    if (!com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.i0(this.a)) {
                        androidx.constraintlayout.widget.ConstraintLayout v11_15 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.T(this.a);
                        if (v11_15 != null) {
                            v3 = v11_15;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v3.clLearning.setVisibility(8);
                        return;
                    }
                } else {
                    if (!com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.j0(this.a)) {
                        androidx.constraintlayout.widget.ConstraintLayout v11_20 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.T(this.a);
                        if (v11_20 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v11_20 = 0;
                        }
                        v11_20.clLearning.setVisibility(0);
                    }
                    androidx.constraintlayout.widget.ConstraintLayout v11_23 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.X(this.a);
                    if (v11_23 != null) {
                        v3 = v11_23;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                    }
                    v3.setNewInstance(v4_3);
                    androidx.constraintlayout.widget.ConstraintLayout v11_25 = v4_3.size();
                    StringBuilder v1_3 = new StringBuilder();
                    v1_3.append("文档列表已展示到fileAdapter，数量=");
                    v1_3.append(v11_25);
                    com.yunke.util.j.a("LogIntercepto---", v1_3.toString());
                    return;
                }
            } else {
                com.yunke.util.j.a("LogIntercepto---", "文档列表为空");
                if (!com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.i0(this.a)) {
                    androidx.constraintlayout.widget.ConstraintLayout v11_5 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.T(this.a);
                    if (v11_5 != null) {
                        v3 = v11_5;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v3.clLearning.setVisibility(8);
                }
            }
            return;
        } else {
            com.yunke.util.j.a("LogIntercepto---", "documentsListEntity为null");
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.DocumentsListEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
