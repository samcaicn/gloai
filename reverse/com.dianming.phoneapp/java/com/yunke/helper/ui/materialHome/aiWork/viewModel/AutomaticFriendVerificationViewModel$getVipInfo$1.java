package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AutomaticFriendVerificationViewModel$getVipInfo$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel this$0;

    AutomaticFriendVerificationViewModel$getVipInfo$1(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        p4.getData();
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel v1 = this.this$0;
        com.yunke.common.utils.b0.s("key_vip_info", com.yunke.util.GsonUtils.a.d(p4.getData()));
        v1.getVipInfo().setValue(p4.getData());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
