package com.yunke.helper.ui.mine;
 class VipActiveActivity$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.mine.VipActiveActivity a;

    VipActiveActivity$2(com.yunke.helper.ui.mine.VipActiveActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        super.onError(p3);
        if ((!this.a.isDestroyed()) && (!this.a.isFinishing())) {
            new androidx.appcompat.app.AlertDialog$Builder(this.a).setMessage(p3.getMessage()).setPositiveButton("确定", 0).show();
        }
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.helper.event.RequestNewVipInfoEvent());
        if ((!this.a.isDestroyed()) && (!this.a.isFinishing())) {
            com.yunke.common.utils.t.b(this.a, "激活成功");
            this.a.finish();
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
