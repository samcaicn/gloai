package com.yunke.helper.ui.materialHome;
final class MaterialLabelSettingActivity$initLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity a;

    MaterialLabelSettingActivity$initLiveData$3(com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.MaterialGroupNameEntity p7)
    {
        if (p7 != null) {
            java.util.Iterator v0_3 = com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.K(this.a);
            com.yunke.helper.ui.materialHome.adapter.MaterialLabelSettingAdapter v1 = 0;
            if (v0_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_3 = 0;
            }
            java.util.Iterator v0_2 = v0_3.getData().iterator();
            while (v0_2.hasNext()) {
                com.yunke.common.net.entity.MaterialGroupNameEntity v3_2 = ((com.yunke.common.net.entity.MaterialGroupNameEntity) v0_2.next());
                if (kotlin.jvm.internal.Intrinsics.areEqual(v3_2.getId(), p7.getId())) {
                    v3_2.setName(p7.getName());
                }
            }
            com.yunke.helper.ui.materialHome.adapter.MaterialLabelSettingAdapter v7_2 = com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.K(this.a);
            if (v7_2 != null) {
                v1 = v7_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v1.notifyDataSetChanged();
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.MaterialGroupNameEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
