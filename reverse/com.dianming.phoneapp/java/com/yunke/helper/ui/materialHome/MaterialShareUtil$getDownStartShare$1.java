package com.yunke.helper.ui.materialHome;
public final class MaterialShareUtil$getDownStartShare$1 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic com.yunke.common.net.entity.material.MaterialEntity a;
    final synthetic int b;

    MaterialShareUtil$getDownStartShare$1(com.yunke.common.net.entity.material.MaterialEntity p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p1)
    {
        return;
    }

    public void b(java.util.ArrayList p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "data");
        int v0_4 = new java.util.ArrayList();
        com.yunke.common.net.entity.MaterialTypeEnum v3_3 = p3.iterator();
        while (v3_3.hasNext()) {
            v0_4.add(((com.yunke.common.net.entity.DownloadModel) v3_3.next()).getFilePath());
        }
        if (this.a.getType() != com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO.getType()) {
            com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC.getType();
            return;
        } else {
            return;
        }
    }
}
