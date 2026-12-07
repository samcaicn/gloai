package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AutomaticFriendVerificationViewModel$getFineTuneWelcomeSetting$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel this$0;

    AutomaticFriendVerificationViewModel$getFineTuneWelcomeSetting$1(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p1)
    {
        super.onError(p1);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p25)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "body");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p25.getCode(), "10000")) {
            return;
        } else {
            this.this$0.getGetSettingLiveData().setValue(p25.getData());
            com.yunke.common.net.AutoMaticFriendVerificationModel v2_3 = com.yunke.common.utils.b0.h("key_auto_friend_verification_setting_new", "");
            if (!android.text.TextUtils.isEmpty(v2_3)) {
                com.yunke.common.net.AutoMaticFriendVerificationModel v2_4 = new com.google.gson.Gson().fromJson(v2_3, com.yunke.common.net.AutoMaticFriendVerificationModel);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "Gson().fromJson(json, Au…icationModel::class.java)");
                com.yunke.common.net.AutoMaticFriendVerificationModel v2_5 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v2_4);
                v2_5.setContents(((com.yunke.common.net.AutoMaticFriendVerificationModel) p25.getData()).getContents());
                v2_5.setId(((com.yunke.common.net.AutoMaticFriendVerificationModel) p25.getData()).getId());
                v2_5.setVariables(((com.yunke.common.net.AutoMaticFriendVerificationModel) p25.getData()).getVariables());
                v2_5.setWecoms(((com.yunke.common.net.AutoMaticFriendVerificationModel) p25.getData()).getWecoms());
                v2_5.setSendCardToWecom(((com.yunke.common.net.AutoMaticFriendVerificationModel) p25.getData()).getSendCardToWecom());
                com.yunke.common.utils.b0.s("key_auto_friend_verification_setting_new", new com.google.gson.Gson().toJson(v2_5));
                return;
            } else {
                com.yunke.common.net.AutoMaticFriendVerificationModel v2_8 = new com.google.gson.Gson();
                java.util.List v4_17 = new com.yunke.common.net.AutoMaticFriendVerificationModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131071, 0);
                v4_17.setContents(((com.yunke.common.net.AutoMaticFriendVerificationModel) p25.getData()).getContents());
                v4_17.setVariables(((com.yunke.common.net.AutoMaticFriendVerificationModel) p25.getData()).getVariables());
                v4_17.setWecoms(((com.yunke.common.net.AutoMaticFriendVerificationModel) p25.getData()).getWecoms());
                v4_17.setId(((com.yunke.common.net.AutoMaticFriendVerificationModel) p25.getData()).getId());
                v4_17.setSendCardToWecom(((com.yunke.common.net.AutoMaticFriendVerificationModel) p25.getData()).getSendCardToWecom());
                com.yunke.common.utils.b0.s("key_auto_friend_verification_setting_new", v2_8.toJson(v4_17));
                return;
            }
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
