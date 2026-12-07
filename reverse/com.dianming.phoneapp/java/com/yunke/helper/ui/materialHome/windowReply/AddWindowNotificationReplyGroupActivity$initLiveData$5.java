package com.yunke.helper.ui.materialHome.windowReply;
final class AddWindowNotificationReplyGroupActivity$initLiveData$5 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity a;

    AddWindowNotificationReplyGroupActivity$initLiveData$5(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.AutoReplyEntity p11)
    {
        if (p11 != null) {
            com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity v0 = this.a;
            String v1_13 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.P(v0);
            com.yunke.helper.ui.databinding.ActivityAddWindowNotificationReplyGroupBinding v3 = 0;
            if (v1_13 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_13 = 0;
            }
            String v1_27 = v1_13.editGroupName;
            String v4_1 = p11.getName();
            String v5_0 = "";
            if (v4_1 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "entity.name ?: \"\"");
            } else {
                v4_1 = "";
            }
            v1_27.setText(v4_1);
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p11.getName(), "默认应答")) && (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.T(v0).m().getValue(), Boolean.FALSE))) {
                String v1_15 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.P(v0);
                if (v1_15 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_15 = 0;
                }
                v1_15.titleBar.setRightIvResId(2131231359);
            }
            String v1_17 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.P(v0);
            if (v1_17 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_17 = 0;
            }
            v1_17.switchSuffix.setChecked((android.text.TextUtils.isEmpty(p11.getSuffix()) ^ 1));
            if (!android.text.TextUtils.isEmpty(p11.getSuffix())) {
                String v1_21 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.P(v0);
                if (v1_21 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_21 = 0;
                }
                String v1_22 = v1_21.editSuffix;
                String v4_20 = p11.getSuffix();
                if (v4_20 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_20, "entity.suffix ?: \"\"");
                    v5_0 = v4_20;
                }
                v1_22.setText(v5_0);
            }
            String v1_23 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.P(v0);
            if (v1_23 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_23 = 0;
            }
            v1_23.editStartIndexCount.setText(String.valueOf(p11.getIntervalTime()));
            String v1_25 = p11.getMsgs();
            if ((v1_25 != null) && (!v1_25.isEmpty())) {
                String v1_28 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.T(v0);
                String v4_23 = p11.getMsgs();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_23, "entity.msgs");
                String v1_29 = v1_28.o(v4_23);
                String v4_0 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.R(v0);
                if (v4_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                    v4_0 = 0;
                }
                v4_0.setNewInstance(kotlin.collections.CollectionsKt.toMutableList(v1_29));
                String v1_1 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.P(v0);
                if (v1_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_1 = 0;
                }
                v1_1.rv.setVisibility(0);
                String v1_3 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.P(v0);
                if (v1_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_3 = 0;
                }
                String v1_4 = v1_3.tvAddCount;
                String v4_3 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.R(v0);
                if (v4_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                    v4_3 = 0;
                }
                v1_4.setText(String.valueOf((5 - v4_3.getData().size())));
            }
            String v1_5 = com.yunke.util.LogUtils.a;
            String v4_8 = p11.getStartTime();
            String v5_1 = p11.getEndTime();
            String v6_1 = new StringBuilder();
            v6_1.append("--entity.startTime--");
            v6_1.append(v4_8);
            v6_1.append("--entity.endTime--");
            v6_1.append(v5_1);
            v1_5.c(v6_1.toString());
            String v4_11 = p11.getStartTime();
            String v5_2 = "0";
            if (v4_11 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_11, "entity.startTime ?: \"0\"");
            } else {
                v4_11 = "0";
            }
            long v7_1 = com.yunke.common.utils.e.F(v4_11, "HH:mm");
            android.widget.TextView v11_1 = p11.getEndTime();
            if (v11_1 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_1, "entity.endTime ?: \"0\"");
                v5_2 = v11_1;
            }
            String v4_13 = com.yunke.common.utils.e.F(v5_2, "HH:mm");
            android.widget.TextView v11_3 = new StringBuilder();
            v11_3.append("---startTime--");
            v11_3.append(v7_1);
            v11_3.append("---endTime--");
            v11_3.append(v4_13);
            v1_5.c(v11_3.toString());
            android.widget.TextView v11_5 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.P(v0);
            if (v11_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v11_5 = 0;
            }
            v11_5.tvStartTime.setText(com.yunke.common.utils.e.N(v7_1, "HH:mm"));
            android.widget.TextView v11_7 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.P(v0);
            if (v11_7 != null) {
                v3 = v11_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.tvEndTime.setText(com.yunke.common.utils.e.N(v4_13, "HH:mm"));
            com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.X(v0, v7_1);
            com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.W(v0, v4_13);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.AutoReplyEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
