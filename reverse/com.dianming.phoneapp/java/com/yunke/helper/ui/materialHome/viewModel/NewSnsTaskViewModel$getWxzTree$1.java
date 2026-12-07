package com.yunke.helper.ui.materialHome.viewModel;
public final class NewSnsTaskViewModel$getWxzTree$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel a;

    NewSnsTaskViewModel$getWxzTree$1(com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p1)
    {
        super.onError(p1);
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p7)
    {
        if (p7 != null) {
            androidx.lifecycle.MediatorLiveData v7_2 = p7.getData();
            if (v7_2 != null) {
                if (v7_2.isEmpty()) {
                    v7_2 = 0;
                }
                if (v7_2 != null) {
                    com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v0_1 = this.a;
                    java.util.ArrayList v1_1 = new java.util.ArrayList();
                    java.util.ArrayList v2_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v7_2, 10));
                    androidx.lifecycle.MediatorLiveData v7_1 = v7_2.iterator();
                    while (v7_1.hasNext()) {
                        boolean v3_4 = ((com.yunke.common.net.entity.WxzTreeEntity) v7_1.next());
                        com.yunke.common.net.request.DoMansElementBody v4_1 = new com.yunke.common.net.request.DoMansElementBody();
                        v4_1.setId(v3_4.getId());
                        v4_1.setPid(v3_4.getPid());
                        v4_1.setName(v3_4.getName());
                        v4_1.setDept(v3_4.isDept());
                        v2_1.add(v4_1);
                    }
                    v1_1.addAll(v2_1);
                    v0_1.a().setValue(v1_1);
                }
            }
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
