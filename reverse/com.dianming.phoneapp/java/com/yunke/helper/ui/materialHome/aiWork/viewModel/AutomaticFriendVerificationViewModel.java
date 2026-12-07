package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AutomaticFriendVerificationViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int $stable = 8;
    private final com.yunke.helper.utils.MutableLiveDataStatus getSettingLiveData;
    private final com.yunke.helper.utils.MutableLiveDataStatus historyLiveData;
    private int pageNum;
    private int pageSize;
    private androidx.lifecycle.MutableLiveData tjNumberLiveData;
    private final com.yunke.helper.utils.MutableLiveDataStatus updateLiveData;
    private androidx.lifecycle.MutableLiveData vipInfo;

    static AutomaticFriendVerificationViewModel()
    {
        return;
    }

    public AutomaticFriendVerificationViewModel()
    {
        this.vipInfo = new androidx.lifecycle.MutableLiveData();
        this.tjNumberLiveData = new androidx.lifecycle.MutableLiveData();
        this.historyLiveData = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.updateLiveData = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.getSettingLiveData = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.pageNum = 1;
        this.pageSize = 10;
        return;
    }

    public static synthetic void getHistoryList$default(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.getHistoryList(p1);
        return;
    }

    public final void getFineTuneWelcomeSetting()
    {
        com.yunke.common.net.d.witchNewWxz().getFineTuneWelcomeSetting().enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel$getFineTuneWelcomeSetting$1(this));
        return;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus getGetSettingLiveData()
    {
        return this.getSettingLiveData;
    }

    public final void getHistoryList(boolean p3)
    {
        if (p3 == null) {
            this.pageNum = (this.pageNum + 1);
        } else {
            this.pageNum = 1;
        }
        com.yunke.common.net.d.witchNewWxz().getWelcomeLog(new com.yunke.common.net.request.PagingBody().pageSize(this.pageSize).pageNum(this.pageNum)).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel$getHistoryList$1(this));
        return;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus getHistoryLiveData()
    {
        return this.historyLiveData;
    }

    public final int getPageNum()
    {
        return this.pageNum;
    }

    public final int getPageSize()
    {
        return this.pageSize;
    }

    public final androidx.lifecycle.MutableLiveData getTjNumberLiveData()
    {
        return this.tjNumberLiveData;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus getUpdateLiveData()
    {
        return this.updateLiveData;
    }

    public final androidx.lifecycle.MutableLiveData getVipInfo()
    {
        return this.vipInfo;
    }

    public final void getVipInfo()
    {
        com.yunke.common.net.entity.VipInfoEntity v0_5 = com.yunke.common.utils.b0.h("key_vip_info", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            this.vipInfo.setValue(((com.yunke.common.net.entity.VipInfoEntity) com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.common.net.entity.VipInfoEntity)));
            return;
        } else {
            com.yunke.common.net.d.with().m0().enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel$getVipInfo$1(this));
            return;
        }
    }

    public final void postUpdateOrCreateFineTune(com.yunke.common.net.entity.FriendVerificationAssTemplateModel p3, com.yunke.common.net.AutoMaticFriendVerificationModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "settingModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "saveModel");
        com.yunke.common.net.d.witchNewWxz().postUpdateOrCreateFineTune(p3).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel$postUpdateOrCreateFineTune$1(p4, p3, this));
        return;
    }

    public final void setPageNum(int p1)
    {
        this.pageNum = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.pageSize = p1;
        return;
    }

    public final void setTjNumberLiveData(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.tjNumberLiveData = p2;
        return;
    }

    public final void setVipInfo(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.vipInfo = p2;
        return;
    }
}
