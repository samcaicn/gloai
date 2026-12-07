package com.yunke.helper.ui.mine;
public final class WithdrawalActivity$getMoney$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.mine.WithdrawalActivity a;

    WithdrawalActivity$getMoney$1(com.yunke.helper.ui.mine.WithdrawalActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        String v3_2;
        super.onError(p3);
        com.yunke.common.utils.f.a();
        if (p3 == null) {
            v3_2 = 0;
        } else {
            v3_2 = p3.getMessage();
        }
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("提现失败 ");
        v0_1.append(v3_2);
        com.yunke.helper.util.f.a(v0_1.toString());
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        com.yunke.common.utils.f.a();
        com.yunke.helper.util.f.a("提现成功");
        org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.common.event.WithdrawalRefreshEvent());
        this.a.finish();
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.common.utils.f.a();
        com.yunke.helper.util.f.a("网络异常");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
