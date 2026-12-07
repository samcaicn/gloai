package com.yunke.helper.ui;
 class VoiceSendGroupActivity$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.VoiceSendGroupActivity a;

    VoiceSendGroupActivity$1(com.yunke.helper.ui.VoiceSendGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        String v3_3 = ((com.yunke.common.net.entity.FileEntity) p3.getData()).getFilePath();
        if (!android.text.TextUtils.isEmpty(v3_3)) {
            com.yunke.helper.ui.VoiceSendGroupActivity v0_1 = this.a;
            com.yunke.helper.ui.VoiceSendGroupActivity.Z(v0_1, v3_3, com.yunke.helper.ui.VoiceSendGroupActivity.T(v0_1));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
