package com.yunke.helper.ui.materialHome.aiWork;
final class AddAutoSendGroupActivity$initLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity a;

    AddAutoSendGroupActivity$initLiveData$3(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.db.table.AutoReplyGroupModel p10)
    {
        if (p10 != null) {
            com.yunke.util.LogUtils v0 = com.yunke.util.LogUtils.a;
            StringBuilder v1_28 = com.yunke.util.GsonUtils.a.d(p10);
            String v2_4 = new StringBuilder();
            v2_4.append("---it---");
            v2_4.append(v1_28);
            v0.c(v2_4.toString());
            StringBuilder v1_12 = com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.O(this.a);
            String v2_0 = 0;
            if (v1_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_12 = 0;
            }
            v1_12.editGroupName.setText(p10.getGroupName());
            int v5 = 1;
            if (!android.text.TextUtils.isEmpty(p10.getWechatLabel())) {
                StringBuilder v1_26 = com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.O(this.a);
                if (v1_26 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_26 = 0;
                }
                v1_26.labelRadio.setChecked(1);
                com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.a0(this.a, new java.util.ArrayList());
                StringBuilder v1_31 = com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.S(this.a);
                if (v1_31 != null) {
                    v1_31.addAll(new kotlin.text.Regex(",").split(p10.getWechatLabel(), 0));
                }
                com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.X(this.a);
            }
            StringBuilder v1_34 = com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.O(this.a);
            if (v1_34 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_34 = 0;
            }
            v1_34.tvStartTime.setText(com.yunke.common.utils.e.N(p10.getStartTime(), "HH:mm"));
            com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.Z(this.a, p10.getStartTime());
            com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.Y(this.a, p10.getEndTime());
            StringBuilder v1_39 = com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.O(this.a);
            if (v1_39 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_39 = 0;
            }
            v1_39.tvEndTime.setText(com.yunke.common.utils.e.N(p10.getEndTime(), "HH:mm"));
            StringBuilder v1_42 = com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.O(this.a);
            if (v1_42 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_42 = 0;
            }
            v1_42.switchSuffix.setChecked((android.text.TextUtils.isEmpty(p10.getSuffix()) ^ 1));
            if (!android.text.TextUtils.isEmpty(p10.getSuffix())) {
                StringBuilder v1_4 = com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.O(this.a);
                if (v1_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_4 = 0;
                }
                StringBuilder v1_5 = v1_4.editSuffix;
                int v6_2 = p10.getSuffix();
                if (v6_2 == 0) {
                    v6_2 = "";
                }
                v1_5.setText(v6_2);
            }
            StringBuilder v1_7 = com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.O(this.a);
            if (v1_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_7 = 0;
            }
            int v6_7;
            v1_7.switch3.setChecked(kotlin.jvm.internal.Intrinsics.areEqual(p10.getMessageSwitch(), Boolean.TRUE));
            StringBuilder v1_10 = this.a;
            int v6_5 = p10.getSendTime();
            if ((v6_5 == 0) || (v6_5.intValue() != 0)) {
                v6_7 = 0;
            } else {
                v6_7 = 1;
            }
            int v6_10;
            v1_10.d0(v6_7);
            StringBuilder v1_11 = this.a;
            int v6_8 = p10.getSendTime();
            if ((v6_8 == 0) || (v6_8.intValue() != 60)) {
                v6_10 = 0;
            } else {
                v6_10 = 1;
            }
            int v6_13;
            v1_11.e0(v6_10);
            StringBuilder v1_13 = this.a;
            int v6_11 = p10.getSendTime();
            if ((v6_11 == 0) || (v6_11.intValue() != 120)) {
                v6_13 = 0;
            } else {
                v6_13 = 1;
            }
            v1_13.f0(v6_13);
            StringBuilder v1_14 = this.a;
            int v6_14 = p10.getSendTime();
            if ((v6_14 == 0) || (v6_14.intValue() != 180)) {
                v5 = 0;
            }
            v1_14.g0(v5);
            StringBuilder v1_16 = com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.O(this.a);
            if (v1_16 != null) {
                v2_0 = v1_16;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2_0.clChooseType.i(p10.getSource(), 0);
            com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.b0(this.a, String.valueOf(p10.getPid()));
            String v10_4 = com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.T(this.a);
            StringBuilder v1_20 = new StringBuilder();
            v1_20.append("pid: ");
            v1_20.append(v10_4);
            v0.c(v1_20.toString());
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.db.table.AutoReplyGroupModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
