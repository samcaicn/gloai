package com.yunke.helper.ui.function.fragment;
public final class FunctionSendFriendCardFragment$onClick$3 implements com.yunke.helper.dialog.AiDefaultDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment a;

    FunctionSendFriendCardFragment$onClick$3(com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment p1)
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
            androidx.fragment.app.FragmentActivity v1_11;
            androidx.fragment.app.FragmentActivity v1_14 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.t(this.a).e(com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.q(this.a));
            String v2_4 = 0;
            kotlin.Unit v3_0 = 0;
        } catch (Exception) {
            com.yunke.common.util.a.b(this.a.requireContext(), "数据异常，请重新设置");
            return;
        }
        if (v1_14 == null) {
            v1_11 = 0;
        } else {
            androidx.fragment.app.FragmentActivity v1_6 = v1_14.getTabText();
            if (v1_6 == null) {
            } else {
                v1_11 = Boolean.valueOf(kotlin.text.StringsKt.contains$default(v1_6, "好友", 0, 2, 0));
            }
        }
        com.yunke.common.net.entity.OperationCacheEntity v5_2;
        Boolean v4_1 = Boolean.TRUE;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_11, v4_1)) {
            v5_2 = "key_card_send_group_cache_setting";
        } else {
            v5_2 = "key_card_to_friend_cache";
        }
        com.yunke.common.net.entity.OperationCacheEntity v5_3 = com.yunke.helper.ui.function.FunctionUiHelper.a.g(v5_2);
        if (v5_3 != null) {
            String v10;
            kotlin.Unit v3_1 = this.a;
            String v6_1 = v5_3.getKey();
            if (v6_1 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "cacheEntity.key ?: \"\"");
                v10 = v6_1;
            } else {
                v10 = "";
            }
            if (v10.length() != 0) {
                String v6_3 = v5_3.getAddStartIndex();
                if (v6_3 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "addStartIndex");
                    String v6_4 = kotlin.text.StringsKt.toIntOrNull(v6_3);
                    if (v6_4 != null) {
                        v2_4 = v6_4.intValue();
                    }
                }
                String v2_8;
                String v15_1 = v2_4;
                String v2_5 = v5_3.getIntervalTime();
                if (v2_5 == null) {
                    v2_8 = 3;
                } else {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "intervalTime");
                    String v2_7 = kotlin.text.StringsKt.toIntOrNull(v2_5);
                    if (v2_7 == null) {
                    } else {
                        v2_8 = v2_7.intValue();
                    }
                }
                String v13_1 = v2_8;
                int v14_1;
                String v2_9 = v5_3.getMessage();
                if (v2_9 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_9, "cacheEntity.message ?: \"\"");
                    v14_1 = v2_9;
                } else {
                    v14_1 = "";
                }
                String v2_10 = v5_3.getLabelType();
                if (v2_10 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_10, "cacheEntity.labelType ?: \"0\"");
                } else {
                    v2_10 = "0";
                }
                String v12_1 = v2_10;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_11, v4_1)) {
                    String v11_1;
                    androidx.fragment.app.FragmentActivity v9_1 = v3_1.requireActivity();
                    androidx.fragment.app.FragmentActivity v1_16 = v5_3.getSplit();
                    if (v1_16 != null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_16, "cacheEntity.split ?: \"\"");
                        v11_1 = v1_16;
                    } else {
                        v11_1 = "";
                    }
                    if (com.yunke.helper.task.m4.J2(v9_1, v10, v11_1, v12_1, v13_1, v14_1, v15_1, v5_3.isFirstPhoto(), v5_3.getmSendList())) {
                        v3_1.requireActivity().finish();
                    }
                } else {
                    String v11_0;
                    androidx.fragment.app.FragmentActivity v9_0 = v3_1.requireActivity();
                    androidx.fragment.app.FragmentActivity v1_2 = v5_3.getSplit();
                    if (v1_2 != null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "cacheEntity.split ?: \"\"");
                        v11_0 = v1_2;
                    } else {
                        v11_0 = "";
                    }
                    if (com.yunke.helper.task.m4.H2(v9_0, v10, v11_0, v15_1, v12_1, v13_1, v14_1, v5_3.isFirstPhoto(), v5_3.getmSendList())) {
                        v3_1.requireActivity().finish();
                    }
                }
                v3_0 = kotlin.Unit.INSTANCE;
            } else {
                com.yunke.common.util.a.b(v3_1.requireContext(), "数据异常，名片为空");
                return;
            }
        }
        if (v3_0 != null) {
            return;
        } else {
            com.yunke.common.util.a.b(this.a.requireContext(), "数据异常");
            return;
        }
    }
}
