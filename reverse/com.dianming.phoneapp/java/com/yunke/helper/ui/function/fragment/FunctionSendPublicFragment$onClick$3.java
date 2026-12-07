package com.yunke.helper.ui.function.fragment;
public final class FunctionSendPublicFragment$onClick$3 implements com.yunke.helper.dialog.AiDefaultDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionSendPublicFragment a;

    FunctionSendPublicFragment$onClick$3(com.yunke.helper.ui.function.fragment.FunctionSendPublicFragment p1)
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
            androidx.fragment.app.FragmentActivity v0_8 = com.yunke.helper.ui.function.fragment.FunctionSendPublicFragment.t(this.a).e(com.yunke.helper.ui.function.fragment.FunctionSendPublicFragment.q(this.a));
            kotlin.Unit v1_4 = 0;
            int v2 = 0;
        } catch (Exception) {
            com.yunke.common.util.a.b(this.a.requireContext(), "数据异常，请重新设置");
            return;
        }
        if (v0_8 == null) {
            v0_3 = 0;
        } else {
            androidx.fragment.app.FragmentActivity v0_2 = v0_8.getTabText();
            if (v0_2 == null) {
            } else {
                v0_3 = Boolean.valueOf(kotlin.text.StringsKt.contains$default(v0_2, "好友", 0, 2, 0));
            }
        }
        com.yunke.common.net.entity.OperationCacheEntity v4_2;
        Boolean v3_1 = Boolean.TRUE;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, v3_1)) {
            v4_2 = "key_public_send_group_cache_setting";
        } else {
            v4_2 = "key_public_to_friend_cache";
        }
        com.yunke.common.net.entity.OperationCacheEntity v4_3 = com.yunke.helper.ui.function.FunctionUiHelper.a.g(v4_2);
        if (v4_3 != null) {
            int v8;
            kotlin.Unit v1_2 = this.a;
            Integer v5_1 = v4_3.getAddStartIndex();
            if (v5_1 == null) {
                v8 = 0;
            } else {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "addStartIndex");
                Integer v5_2 = kotlin.text.StringsKt.toIntOrNull(v5_1);
                if (v5_2 == null) {
                } else {
                    v8 = v5_2.intValue();
                }
            }
            Integer v5_4 = v4_3.getIntervalTime();
            if (v5_4 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "intervalTime");
                Integer v5_5 = kotlin.text.StringsKt.toIntOrNull(v5_4);
                if (v5_5 != null) {
                    v2 = v5_5.intValue();
                }
            }
            int v11 = v2;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, v3_1)) {
                if (com.yunke.helper.task.m4.F3(v1_2.requireActivity(), v4_3.getMessage(), v8, v4_3.getSplit(), v4_3.getLabelType(), v11, v4_3.getmSendList())) {
                    v1_2.requireActivity().finish();
                }
            } else {
                if (com.yunke.helper.task.m4.E3(v1_2.requireActivity(), v4_3.getMessage(), v8, v4_3.getSplit(), v4_3.getLabelType(), v11, v4_3.getmSendList())) {
                    v1_2.requireActivity().finish();
                }
            }
            v1_4 = kotlin.Unit.INSTANCE;
        }
        if (v1_4 != null) {
            return;
        } else {
            com.yunke.common.util.a.b(this.a.requireContext(), "数据异常");
            return;
        }
    }
}
