package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity a;

    public AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p8)
    {
        android.content.Intent v8_1 = p8.getData();
        if (v8_1 != null) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyAdapter v0_9 = v8_1.getStringExtra("msgReplyConfigs");
            if (v0_9 != null) {
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyAdapter v1_19 = com.yunke.helper.script.Script.a.n();
                String v2_2 = com.yunke.util.GsonUtils.a.d(v0_9);
                String v3_4 = new StringBuilder();
                v3_4.append("configStr==");
                v3_4.append(v2_2);
                com.yunke.util.j.a(v1_19, v3_4.toString());
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyAdapter v0_4 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_9, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$3$1$type$1().getType()));
                if ((v0_4 != null) && (!v0_4.isEmpty())) {
                    this.a.k1(kotlin.collections.CollectionsKt.toMutableList(v0_4));
                }
            }
        }
        if (v8_1 != null) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyAdapter v0_8 = v8_1.getStringExtra("data");
            if (v0_8 != null) {
                com.yunke.util.j.a("getChooseId1", v0_8);
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyAdapter v1_11 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.d0(this.a);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "backStr");
                v1_11.f0(v0_8);
                if (!this.a.N0().isEmpty()) {
                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyAdapter v0_14 = this.a.N0();
                    String v2_9 = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_14, 10)), 16));
                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyAdapter v0_15 = v0_14.iterator();
                    while (v0_15.hasNext()) {
                        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyAdapter v1_3 = v0_15.next();
                        v2_9.put(((com.yunke.repository.model.MsgReplyConfigsEntity) v1_3).getPlatform(), v1_3);
                    }
                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyAdapter v0_17 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.a0(this.a);
                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyAdapter v1_18 = 0;
                    if (v0_17 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                        v0_17 = 0;
                    }
                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyAdapter v0_19 = v0_17.getData().iterator();
                    while (v0_19.hasNext()) {
                        com.yunke.repository.model.GetNumberChooseReplyModel v4_1 = ((com.yunke.repository.model.GetNumberChooseReplyModel) v0_19.next());
                        com.yunke.repository.model.MsgReplyConfigsEntity v5_3 = ((com.yunke.repository.model.MsgReplyConfigsEntity) v2_9.get(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.u.a(v4_1.getType())));
                        if (v5_3 != null) {
                            v4_1.setReplySetting(v5_3);
                        }
                    }
                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyAdapter v0_21 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.a0(this.a);
                    if (v0_21 != null) {
                        v1_18 = v0_21;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                    }
                    v1_18.notifyDataSetChanged();
                }
            }
        }
        if (v8_1 != null) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyAdapter v0_0 = v8_1.getIntExtra("time", 5);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.u0(this.a, v0_0);
            com.yunke.util.j.a("getChooseId2", String.valueOf(v0_0));
        }
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyAdapter v0_2 = this.a;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyAdapter v1_2 = 0;
        if (v8_1 != null) {
            v1_2 = v8_1.getBooleanExtra("isBlock", 0);
        }
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.t0(v0_2, v1_2);
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
