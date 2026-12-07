package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AutomaticFriendVerificationViewModel$postUpdateOrCreateFineTune$1 extends com.yunke.net.a {
    final synthetic com.yunke.common.net.AutoMaticFriendVerificationModel $saveModel;
    final synthetic com.yunke.common.net.entity.FriendVerificationAssTemplateModel $settingModel;
    final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel this$0;

    AutomaticFriendVerificationViewModel$postUpdateOrCreateFineTune$1(com.yunke.common.net.AutoMaticFriendVerificationModel p1, com.yunke.common.net.entity.FriendVerificationAssTemplateModel p2, com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel p3)
    {
        this.$saveModel = p1;
        this.$settingModel = p2;
        this.this$0 = p3;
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

    public void onSuccess(com.yunke.entity.DataEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        if (kotlin.jvm.internal.Intrinsics.areEqual(p3.getCode(), "10000")) {
            this.$saveModel.setId(((com.yunke.common.net.entity.FriendVerificationAssTemplateIdModel) p3.getData()).getId());
            this.$saveModel.setName(this.$settingModel.getName());
            this.$saveModel.setContents(this.$settingModel.getContents());
            this.$saveModel.setWecoms(this.$settingModel.getWecoms());
            this.$saveModel.setSendCardToWecom(this.$settingModel.getSendCardToWecom());
            com.yunke.common.utils.b0.s("key_auto_friend_verification_setting_new", new com.google.gson.Gson().toJson(this.$saveModel));
            String v3_11 = com.yunke.util.GsonUtils.a.d(this.$saveModel);
            String v0_15 = new StringBuilder();
            v0_15.append("postUpdateOrCreateFineTune=");
            v0_15.append(v3_11);
            com.yunke.util.j.a("自动验证好友，保存数据", v0_15.toString());
            this.this$0.getUpdateLiveData().setValue(this.$saveModel);
            com.yunke.util.j.a("自动验证好友，保存数据", "直接传递saveModel到updateLiveData");
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
