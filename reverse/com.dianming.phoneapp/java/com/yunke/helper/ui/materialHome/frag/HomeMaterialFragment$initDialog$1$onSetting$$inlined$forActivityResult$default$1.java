package com.yunke.helper.ui.materialHome.frag;
public final class HomeMaterialFragment$initDialog$1$onSetting$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment a;

    public HomeMaterialFragment$initDialog$1$onSetting$$inlined$forActivityResult$default$1(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p2)
    {
        p2.getData();
        com.yunke.util.LogUtils.a.c("----forActivityResult---");
        com.yunke.helper.dialog.HomeMaterialLabelDialog v2_3 = com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.s(this.a);
        if (v2_3 != null) {
            v2_3.n0();
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
