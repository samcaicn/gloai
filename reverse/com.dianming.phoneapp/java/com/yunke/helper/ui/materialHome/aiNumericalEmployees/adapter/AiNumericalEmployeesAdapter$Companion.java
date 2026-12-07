package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter;
public final class AiNumericalEmployeesAdapter$Companion {

    private AiNumericalEmployeesAdapter$Companion()
    {
        return;
    }

    public synthetic AiNumericalEmployeesAdapter$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final boolean a()
    {
        String v1_0 = "";
        boolean v0_8 = com.yunke.common.utils.b0.h("key_enterprise_vip", "");
        if (v0_8) {
            v1_0 = v0_8;
        }
        try {
            if (v1_0.length() <= 0) {
                return 0;
            } else {
                boolean v0_4 = new com.google.gson.Gson().fromJson(v1_0, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesAdapter$Companion$isStandardEnterprise$type$1().getType());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "Gson().fromJson(string, type)");
                return kotlin.jvm.internal.Intrinsics.areEqual(((java.util.HashMap) v0_4).get("config"), "standard");
            }
        } catch (Exception) {
            return 0;
        }
    }
}
