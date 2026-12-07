package com.yunke.helper.ui;
 class VoiceSendFriendActivity$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.VoiceSendFriendActivity a;

    VoiceSendFriendActivity$1(com.yunke.helper.ui.VoiceSendFriendActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        String v3_3 = ((com.yunke.common.net.entity.FileEntity) p3.getData()).getFilePath();
        if (!android.text.TextUtils.isEmpty(v3_3)) {
            com.yunke.helper.ui.VoiceSendFriendActivity v0_1 = this.a;
            com.yunke.helper.ui.VoiceSendFriendActivity.Z(v0_1, v3_3, com.yunke.helper.ui.VoiceSendFriendActivity.T(v0_1));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
