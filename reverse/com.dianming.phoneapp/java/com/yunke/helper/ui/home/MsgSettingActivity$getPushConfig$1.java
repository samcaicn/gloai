package com.yunke.helper.ui.home;
public final class MsgSettingActivity$getPushConfig$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.MsgSettingActivity a;

    MsgSettingActivity$getPushConfig$1(com.yunke.helper.ui.home.MsgSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "body");
        if (p6.getData() != null) {
            com.yunke.helper.ui.databinding.ActivityMsgSettingBinding v0_1;
            com.yunke.helper.ui.databinding.ActivityMsgSettingBinding v0_9 = com.yunke.helper.ui.home.MsgSettingActivity.K(this.a);
            com.kyleduo.switchbutton.SwitchButton v1 = 0;
            if (v0_9 == null) {
                v0_1 = 0;
            } else {
                v0_1 = v0_9.switchBrowse;
            }
            int v2 = 0;
            if (v0_1 != null) {
                int v4_4;
                int v4_2 = ((com.yunke.common.net.entity.PushConfigEntity) p6.getData()).getBrowse();
                if ((v4_2 == 0) || (v4_2.intValue() != 1)) {
                    v4_4 = 0;
                } else {
                    v4_4 = 1;
                }
                v0_1.setChecked(v4_4);
            }
            com.yunke.helper.ui.databinding.ActivityMsgSettingBinding v0_5;
            com.yunke.helper.ui.databinding.ActivityMsgSettingBinding v0_3 = com.yunke.helper.ui.home.MsgSettingActivity.K(this.a);
            if (v0_3 == null) {
                v0_5 = 0;
            } else {
                v0_5 = v0_3.switchTaskNew;
            }
            if (v0_5 != null) {
                int v4_9;
                int v4_7 = ((com.yunke.common.net.entity.PushConfigEntity) p6.getData()).getTaskNew();
                if ((v4_7 == 0) || (v4_7.intValue() != 1)) {
                    v4_9 = 0;
                } else {
                    v4_9 = 1;
                }
                v0_5.setChecked(v4_9);
            }
            com.yunke.helper.ui.databinding.ActivityMsgSettingBinding v0_7 = com.yunke.helper.ui.home.MsgSettingActivity.K(this.a);
            if (v0_7 != null) {
                v1 = v0_7.switchTaskReward;
            }
            if (v1 != null) {
                int v6_3 = ((com.yunke.common.net.entity.PushConfigEntity) p6.getData()).getTaskReward();
                if ((v6_3 != 0) && (v6_3.intValue() == 1)) {
                    v2 = 1;
                }
                v1.setChecked(v2);
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
