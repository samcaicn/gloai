package com.yunke.helper.ui.materialHome.viewModel;
public final class MaterialHomeViewModel$getGroupName$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.MaterialHomeViewModel a;

    MaterialHomeViewModel$getGroupName$1(com.yunke.helper.ui.materialHome.viewModel.MaterialHomeViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        super.onError(p3);
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("-----onError--");
        v0_2.append(v3_2);
        com.yunke.util.j.d(v0_2.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.j.d("-----onSuccess--");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        if ((p5 != null) && ((p5.getData() != null) && (((com.yunke.common.net.entity.MaterialGroupAllListEntity) p5.getData()).getList() != null))) {
            java.util.ArrayList v0_1 = new java.util.ArrayList();
            androidx.lifecycle.MutableLiveData v5_4 = ((com.yunke.common.net.entity.MaterialGroupAllListEntity) p5.getData()).getList().iterator();
            while (v5_4.hasNext()) {
                com.yunke.common.net.entity.MaterialGroupNameEntity v1_2 = ((com.yunke.common.net.entity.MaterialGroupNameEntity) v5_4.next());
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getName(), "商城素材")) {
                    v0_1.add(v1_2);
                }
            }
            this.a.e().setValue(v0_1);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
