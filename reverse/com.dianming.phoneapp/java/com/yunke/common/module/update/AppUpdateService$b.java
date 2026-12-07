package com.yunke.common.module.update;
 class AppUpdateService$b extends com.yunke.net.a {
    final synthetic com.yunke.common.module.update.AppUpdateService a;

    AppUpdateService$b(com.yunke.common.module.update.AppUpdateService p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.UpdateAppEntity p2)
    {
        com.yunke.common.module.update.AppUpdateService.e(this.a, p2);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.UpdateAppEntity) p1));
        return;
    }
}
