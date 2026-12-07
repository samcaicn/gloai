package com.yunke.helper.ui.function.fragment;
public final class FunctionMiniProgramFragment$onClick$3 implements com.yunke.helper.dialog.AiDefaultDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment a;

    FunctionMiniProgramFragment$onClick$3(com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment p1)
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
            androidx.fragment.app.FragmentActivity v0_3;
            androidx.fragment.app.FragmentActivity v0_6 = com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment.t(this.a).e(com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment.q(this.a));
        } catch (Exception) {
            com.yunke.common.util.a.b(this.a.requireContext(), "数据异常，请重新设置");
            return;
        }
        if (v0_6 == null) {
            v0_3 = "";
        } else {
            v0_3 = v0_6.getTabText();
            if (v0_3 == null) {
            }
        }
        com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v3_1;
        kotlin.Unit v4_0 = 0;
        int v5 = 0;
        androidx.fragment.app.FragmentActivity v0_4 = kotlin.text.StringsKt.contains$default(v0_3, "好友", 0, 2, 0);
        if (v0_4 == null) {
            v3_1 = "key_mini_send_group_cache_setting";
        } else {
            v3_1 = "key_mini_send_friend_cache_setting";
        }
        com.yunke.common.net.entity.OperationCacheEntity v2_2 = com.yunke.helper.ui.function.FunctionUiHelper.a.g(v3_1);
        if (v2_2 != null) {
            String v8;
            com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v3_2 = this.a;
            kotlin.Unit v4_1 = v2_2.getMessage();
            if (v4_1 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "operationCacheEntity.message?:\"\"");
                v8 = v4_1;
            } else {
                v8 = "";
            }
            int v9;
            kotlin.Unit v4_2 = v2_2.getAddStartIndex();
            if (v4_2 == null) {
                v9 = 0;
            } else {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "addStartIndex");
                kotlin.Unit v4_3 = kotlin.text.StringsKt.toIntOrNull(v4_2);
                if (v4_3 == null) {
                } else {
                    v9 = v4_3.intValue();
                }
            }
            String v10;
            kotlin.Unit v4_5 = v2_2.getSplit();
            if (v4_5 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "operationCacheEntity.split?:\"\"");
                v10 = v4_5;
            } else {
                v10 = "";
            }
            String v11;
            kotlin.Unit v4_6 = v2_2.getLabelType();
            if (v4_6 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "operationCacheEntity.labelType?:\"\"");
                v11 = v4_6;
            } else {
                v11 = "";
            }
            Integer v1_4 = v2_2.getIntervalTime();
            if (v1_4 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "intervalTime");
                Integer v1_5 = kotlin.text.StringsKt.toIntOrNull(v1_4);
                if (v1_5 != null) {
                    v5 = v1_5.intValue();
                }
            }
            int v12 = v5;
            if (v0_4 == null) {
                if (com.yunke.helper.task.m4.u4(v3_2.requireActivity(), v8, v9, v10, v11, v12, v2_2.getmSendList())) {
                    v3_2.requireActivity().finish();
                }
            } else {
                if (com.yunke.helper.task.m4.D3(v3_2.requireActivity(), v8, v9, v10, v11, v12, v2_2.getmSendList())) {
                    v3_2.requireActivity().finish();
                }
            }
            v4_0 = kotlin.Unit.INSTANCE;
        }
        if (v4_0 != null) {
            return;
        } else {
            com.yunke.common.util.a.b(this.a.requireContext(), "数据异常");
            return;
        }
    }
}
