package com.yunke.common.module.setting;
 class AppSettingActivity$c implements com.yunke.common.SelectUpdateAppDialog$c {
    final synthetic com.yunke.common.net.entity.UpdateAppEntity a;
    final synthetic String b;
    final synthetic com.yunke.common.module.setting.AppSettingActivity c;

    AppSettingActivity$c(com.yunke.common.module.setting.AppSettingActivity p1, com.yunke.common.net.entity.UpdateAppEntity p2, String p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void onUpdate()
    {
        com.yunke.common.utils.b0.s("json_update_cache", new com.google.gson.Gson().toJson(new com.yunke.common.net.entity.UpdateCacheEntity().url(((com.yunke.common.net.entity.UpdateEntity) this.a.getData()).getUrl()).desc(this.b)));
        if (com.yunke.common.utils.p.a(this.c, this.c, 1002)) {
            com.yunke.common.module.update.NewVersionApkDownloadService.h(this.c, ((com.yunke.common.net.entity.UpdateEntity) this.a.getData()).getUrl(), this.b);
        }
        return;
    }
}
