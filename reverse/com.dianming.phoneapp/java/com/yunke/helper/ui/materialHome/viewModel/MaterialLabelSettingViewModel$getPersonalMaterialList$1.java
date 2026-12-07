package com.yunke.helper.ui.materialHome.viewModel;
public final class MaterialLabelSettingViewModel$getPersonalMaterialList$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.MaterialLabelSettingViewModel a;

    MaterialLabelSettingViewModel$getPersonalMaterialList$1(com.yunke.helper.ui.materialHome.viewModel.MaterialLabelSettingViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p3)
    {
        if ((p3 != null) && (p3.getData() != null)) {
            androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.entity.YunkePageListCountEntity) p3.getData()).getPageList();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "body.data.pageList");
            if (!v0_6.isEmpty()) {
                this.a.e().setValue(((com.yunke.entity.YunkePageListCountEntity) p3.getData()).getPageList());
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
