package com.yunke.material;
public final class WindowQuickStartTaskUtils$startTask$1 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic com.yunke.common.net.entity.material.MaterialEntity a;
    final synthetic android.app.Activity b;

    WindowQuickStartTaskUtils$startTask$1(com.yunke.common.net.entity.material.MaterialEntity p1, android.app.Activity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p1)
    {
        return;
    }

    public void b(java.util.ArrayList p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "data");
        if (com.yunke.helper.task.m4.E4(this.a.getImagePath(), this.a.getTitle(), this.a.getRemark(), this.a.getLinkUrl())) {
            this.b.finish();
        }
        return;
    }
}
