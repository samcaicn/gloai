package com.yunke.helper.ui.function.fragment;
public final class FunctionSettingGroupRemarkFragment$onClick$1 implements com.yunke.helper.dialog.AiDefaultDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment a;

    FunctionSettingGroupRemarkFragment$onClick$1(com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        return;
    }

    public void b()
    {
        try {
            kotlin.Unit v0_2;
            kotlin.Unit v0_1 = com.yunke.helper.ui.function.FunctionUiHelper.a.g("key_group_announcement_setting");
        } catch (Exception) {
            com.yunke.common.util.a.b(this.a.requireContext(), "数据异常，请重新设置");
            return;
        }
        if (v0_1 == null) {
            v0_2 = 0;
        } else {
            String v1_1 = this.a;
            androidx.fragment.app.FragmentActivity v2 = v1_1.requireActivity();
            String v3 = v0_1.getMessage();
            if (v3 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "operationCacheEntity.message ?: \"\"");
            } else {
                v3 = "";
            }
            java.util.List v5_1 = v0_1.getLabelType();
            if (v5_1 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "operationCacheEntity.labelType?:\"0\"");
            } else {
                v5_1 = "0";
            }
            int v7_0;
            int v6_1 = v0_1.getSplit();
            if (v6_1 != 0) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "operationCacheEntity.split?:\"\"");
                v7_0 = v6_1;
            } else {
                v7_0 = "";
            }
            int v6_4;
            String v4_3 = kotlin.text.StringsKt.split$default(v7_0, new String[] {","}), 0, 0, 6, 0);
            int v6_2 = v0_1.getAddStartIndex();
            int v7_1 = 0;
            if (v6_2 == 0) {
                v6_4 = 0;
            } else {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "addStartIndex");
                int v6_3 = kotlin.text.StringsKt.toIntOrNull(v6_2);
                if (v6_3 == 0) {
                } else {
                    v6_4 = v6_3.intValue();
                }
            }
            int v8_2 = v0_1.getAddCount();
            if (v8_2 != 0) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "addCount");
                int v8_3 = kotlin.text.StringsKt.toIntOrNull(v8_2);
                if (v8_3 != 0) {
                    v7_1 = v8_3.intValue();
                }
            }
            int v8_6;
            int v8_4 = v0_1.getIntervalTime();
            if (v8_4 == 0) {
                v8_6 = 3;
            } else {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "intervalTime");
                int v8_5 = kotlin.text.StringsKt.toIntOrNull(v8_4);
                if (v8_5 == 0) {
                } else {
                    v8_6 = v8_5.intValue();
                }
            }
            if (com.yunke.helper.task.m4.C3(v2, v3, v5_1, v4_3, v6_4, v7_1, 1, v8_6, v0_1.getmSendList())) {
                v1_1.requireActivity().finish();
            }
            v0_2 = kotlin.Unit.INSTANCE;
        }
        if (v0_2 != null) {
            return;
        } else {
            com.yunke.common.util.a.b(this.a.requireContext(), "数据异常");
            return;
        }
    }
}
