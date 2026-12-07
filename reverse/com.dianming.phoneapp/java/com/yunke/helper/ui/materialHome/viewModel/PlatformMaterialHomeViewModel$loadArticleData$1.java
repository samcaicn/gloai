package com.yunke.helper.ui.materialHome.viewModel;
public final class PlatformMaterialHomeViewModel$loadArticleData$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.PlatformMaterialHomeViewModel a;

    PlatformMaterialHomeViewModel$loadArticleData$1(com.yunke.helper.ui.materialHome.viewModel.PlatformMaterialHomeViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        super.onError(p3);
        this.a.b().setError("加载异常");
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("-----loadArticleData-----onError--");
        v0_1.append(v3_2);
        com.yunke.util.j.d(v0_1.toString());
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
        this.a.b().setError("网络异常");
        com.yunke.util.j.d("-----loadArticleData-----onFailure--");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        if ((p3 == null) || ((p3.getData() == null) || (((com.yunke.common.net.entity.HomeMaterialEntity) p3.getData()).getPageList() == null))) {
            this.a.b().setError("加载异常");
            return;
        } else {
            com.yunke.helper.utils.MutableLiveDataStatus v0_2 = this.a.b();
            java.util.List v3_5 = ((com.yunke.common.net.entity.HomeMaterialEntity) p3.getData()).getPageList();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "body.data.pageList");
            v0_2.setValueState(v3_5);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
