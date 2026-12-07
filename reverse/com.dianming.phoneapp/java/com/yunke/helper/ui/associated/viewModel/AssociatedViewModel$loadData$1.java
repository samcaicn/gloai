package com.yunke.helper.ui.associated.viewModel;
public final class AssociatedViewModel$loadData$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.associated.viewModel.AssociatedViewModel a;

    AssociatedViewModel$loadData$1(com.yunke.helper.ui.associated.viewModel.AssociatedViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        super.onError(p2);
        this.a.a().setError("加载异常");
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
        this.a.a().setError("网络异常");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p7)
    {
        if ((p7 == null) || ((p7.getData() == null) || (((com.yunke.entity.YunkePageListEntity) p7.getData()).getPage().size() <= 0))) {
            this.a.a().setValueState(new java.util.ArrayList());
            return;
        } else {
            java.util.ArrayList v0_5 = new java.util.ArrayList();
            com.yunke.helper.utils.MutableLiveDataStatus v7_6 = ((com.yunke.entity.YunkePageListEntity) p7.getData()).getPage().iterator();
            String v1_0 = "";
            while (v7_6.hasNext()) {
                com.yunke.common.net.entity.AssociatedFriendEntity v2_2 = ((com.yunke.common.net.entity.AssociatedFriendEntity) v7_6.next());
                String v3_1 = com.yunke.common.utils.e.G(v2_2.getCreateTime());
                if (!android.text.TextUtils.equals(v1_0, v3_1)) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "stringToString");
                    String v1_3 = new com.yunke.helper.entity.AssociatedMultiEntity();
                    v1_3.setType(0);
                    v1_3.setTitle(v3_1);
                    v0_5.add(v1_3);
                    v1_0 = v3_1;
                }
                com.yunke.helper.entity.AssociatedMultiEntity v4_3 = new com.yunke.helper.entity.AssociatedMultiEntity();
                v4_3.setType(1);
                v4_3.setData(v2_2);
                v4_3.setTitle(v3_1);
                v0_5.add(v4_3);
            }
            this.a.a().setValueState(v0_5);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
