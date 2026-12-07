package com.yunke.helper.ui.mine;
public final class WithdrawalActivity$taskMoney$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.mine.WithdrawalActivity a;

    WithdrawalActivity$taskMoney$1(com.yunke.helper.ui.mine.WithdrawalActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        super.onError(p3);
        com.yunke.common.utils.f.a();
        if ((p3.getData() != null) && (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.TaskWithdrawalEntity) p3.getData()).getErr_code_des()))) {
            String v3_3;
            String v0_3 = p3.getMessage();
            String v3_2 = ((com.yunke.common.net.entity.TaskWithdrawalEntity) p3.getData());
            if (v3_2 == null) {
                v3_3 = 0;
            } else {
                v3_3 = v3_2.getErr_code_des();
            }
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append(v0_3);
            v1_1.append("：");
            v1_1.append(v3_3);
            com.yunke.helper.util.f.a(v1_1.toString());
        }
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        com.yunke.common.utils.f.a();
        com.yunke.helper.util.f.a("网络异常");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        com.yunke.common.utils.f.a();
        com.yunke.helper.util.f.a("提现成功");
        org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.common.event.WithdrawalRefreshEvent(1));
        org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.common.event.RefreshMoneyEvent());
        this.a.finish();
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
