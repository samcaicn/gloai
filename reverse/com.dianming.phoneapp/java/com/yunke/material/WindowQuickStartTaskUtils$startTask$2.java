package com.yunke.material;
public final class WindowQuickStartTaskUtils$startTask$2 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic com.yunke.common.net.entity.material.MaterialEntity a;
    final synthetic android.app.Activity b;

    WindowQuickStartTaskUtils$startTask$2(com.yunke.common.net.entity.material.MaterialEntity p1, android.app.Activity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p3)
    {
        com.yunke.common.utils.f.a();
        com.yunke.helper.a0.n().p().e0();
        String v0_4 = new Object[0];
        com.blankj.utilcode.util.ToastUtils.W("下载失败请稍后重试！", v0_4);
        if (p3 == null) {
            p3 = "FFFFFFF-------";
        }
        com.yunke.util.j.c("wxz", p3);
        return;
    }

    public void b(java.util.ArrayList p3)
    {
        String v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "data");
        com.yunke.common.utils.f.a();
        android.app.Activity v3_4 = this.a.getType();
        if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.a.getType())) {
            v0_2 = this.a.getContent();
        } else {
            v0_2 = this.a.getLinkUrl();
        }
        if (com.yunke.helper.task.m4.f4(v3_4, v0_2)) {
            this.b.finish();
        }
        return;
    }
}
