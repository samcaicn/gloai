package com.yunke.helper.ui.materialHome.frag;
public final class PlatformMaterialFragment$onDeleteDialog$1 implements com.yunke.helper.dialog.DeleteDialog$OnClickListener {
    final synthetic com.yunke.common.net.entity.MaterialPageListEntity a;
    final synthetic com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment b;

    PlatformMaterialFragment$onDeleteDialog$1(com.yunke.common.net.entity.MaterialPageListEntity p1, com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        if (this.a.getType() != 5) {
            com.yunke.common.net.d.witchNewWxz().C2(new com.yunke.common.net.request.IdBody().id(this.a.getId())).enqueue(new com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment$onDeleteDialog$1$onRightClick$1(this.b, this.a));
            return;
        } else {
            com.yunke.common.utils.b0.p("key_home_default_material", 1);
            int v0_5 = com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.p(this.b);
            if (v0_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_5 = 0;
            }
            v0_5.remove(this.a);
            return;
        }
    }

    public void b()
    {
        return;
    }
}
