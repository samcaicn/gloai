package com.yunke.helper.ui.function.fragment;
public final class FunctionClearNonFriendFragment$onClick$3 implements com.yunke.helper.dialog.AiDefaultDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment a;

    FunctionClearNonFriendFragment$onClick$3(com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment p1)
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
            boolean v3_1;
            androidx.fragment.app.FragmentActivity v0_11 = com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment.r(this.a).e(com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment.q(this.a));
            kotlin.Unit v1_5 = 0;
            String v2_0 = 0;
        } catch (Exception) {
            com.yunke.common.util.a.b(this.a.requireContext(), "数据异常，请重新设置");
            return;
        }
        if (v0_11 == null) {
            v3_1 = 0;
        } else {
            androidx.fragment.app.FragmentActivity v0_5 = v0_11.getTabText();
            if (v0_5 == null) {
            } else {
                v3_1 = 1;
                if (kotlin.text.StringsKt.contains$default(v0_5, "消息", 0, 2, 0) != 1) {
                } else {
                }
            }
        }
        androidx.fragment.app.FragmentActivity v0_8;
        if (!v3_1) {
            v0_8 = "key_quick_and_message_dead_powder_cache";
        } else {
            v0_8 = "key_message_detection_dead_powder_cache";
        }
        androidx.fragment.app.FragmentActivity v0_9 = com.yunke.helper.ui.function.FunctionUiHelper.a.g(v0_8);
        if (v0_9 != null) {
            kotlin.Unit v1_2 = this.a;
            androidx.fragment.app.FragmentActivity v4_2 = v0_9.getAddStartIndex();
            if (v4_2 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "addStartIndex");
                androidx.fragment.app.FragmentActivity v4_3 = kotlin.text.StringsKt.toIntOrNull(v4_2);
                if (v4_3 != null) {
                    v2_0 = v4_3.intValue();
                }
            }
            String v5_1 = v2_0;
            String v6_0 = v0_9.isFirstPhoto();
            String v2_1 = v0_9.getMessageType();
            if (v2_1 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "operationCacheEntity.messageType ?: \"0\"");
            } else {
                v2_1 = "0";
            }
            boolean v7_1 = v0_9.getSplit();
            boolean v8_0 = "";
            if (v7_1) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "operationCacheEntity.split ?: \"\"");
            } else {
                v7_1 = "";
            }
            String v9_1 = v0_9.getmSendList();
            if (!v3_1) {
                androidx.fragment.app.FragmentActivity v4_5 = v1_2.requireActivity();
                if (kotlin.jvm.internal.Intrinsics.areEqual("0", v2_1)) {
                    androidx.fragment.app.FragmentActivity v0_10 = v0_9.getMessage();
                    if (v0_10 != null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "operationCacheEntity.message ?: \"\"");
                        v8_0 = v0_10;
                    }
                }
                if (com.yunke.helper.task.m4.l3(v4_5, v5_1, v2_1, v6_0, v8_0, v7_1, v9_1)) {
                    v1_2.requireActivity().finish();
                }
            } else {
                String v5_2;
                boolean v8_1;
                androidx.fragment.app.FragmentActivity v4_6 = v1_2.requireActivity();
                androidx.fragment.app.FragmentActivity v0_14 = v0_9.getMessage();
                if (v0_14 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_14, "operationCacheEntity.message ?: \"\"");
                    v8_1 = v5_1;
                    v5_2 = v0_14;
                } else {
                    v8_1 = v5_1;
                    v5_2 = "";
                }
                if (com.yunke.helper.task.m4.a4(v4_6, v5_2, v6_0, v7_1, v8_1, v9_1)) {
                    v1_2.requireActivity().finish();
                }
            }
            v1_5 = kotlin.Unit.INSTANCE;
        }
        if (v1_5 != null) {
            return;
        } else {
            com.yunke.common.util.a.b(this.a.requireContext(), "数据异常");
            return;
        }
    }
}
