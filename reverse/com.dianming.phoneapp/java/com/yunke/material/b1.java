package com.yunke.material;
public class b1 {
    private final android.app.Activity a;
    private final androidx.appcompat.app.AlertDialog$Builder b;

    public b1(android.app.Activity p5)
    {
        this.a = p5;
        androidx.appcompat.app.AlertDialog$Builder v5_2 = new java.util.ArrayList();
        v5_2.add(com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC);
        v5_2.add(com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO);
        if (!com.yunke.common.net.PrivateDomainAddress.a.b()) {
            v5_2.add(com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK);
        }
        v5_2.add(com.yunke.common.net.entity.MaterialTypeEnum.TYPE_TEXT);
        String[] v0_4 = new String[v5_2.size()];
        androidx.appcompat.app.AlertDialog$Builder v1_0 = 0;
        while (v1_0 < v5_2.size()) {
            v0_4[v1_0] = ((com.yunke.common.net.entity.MaterialTypeEnum) v5_2.get(v1_0)).getTypeName();
            v1_0++;
        }
        this.b = new androidx.appcompat.app.AlertDialog$Builder(this.a, com.yunke.helper.material.R$style.Theme_AppCompat_Light_Dialog_Alert).setTitle("新建素材").setItems(v0_4, new com.yunke.material.b1$a(this, v5_2));
        return;
    }

    static bridge synthetic void a(com.yunke.material.b1 p0, int p1)
    {
        p0.c(p1);
        return;
    }

    private void c(int p3)
    {
        com.yunke.material.PublishMaterialActivity.x0(this.a, p3, 0);
        return;
    }

    private void d(int p2, String p3)
    {
        com.yunke.material.PublishMaterialActivity.x0(this.a, p2, p3);
        return;
    }

    protected int b(int p3)
    {
        return ((int) android.util.TypedValue.applyDimension(1, ((float) p3), this.a.getResources().getDisplayMetrics()));
    }

    public void e()
    {
        this.b.show();
        return;
    }
}
