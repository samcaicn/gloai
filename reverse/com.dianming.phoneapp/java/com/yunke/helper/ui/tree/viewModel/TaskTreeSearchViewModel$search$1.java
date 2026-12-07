package com.yunke.helper.ui.tree.viewModel;
public final class TaskTreeSearchViewModel$search$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.tree.viewModel.TaskTreeSearchViewModel a;

    TaskTreeSearchViewModel$search$1(com.yunke.helper.ui.tree.viewModel.TaskTreeSearchViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p1)
    {
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p6)
    {
        java.util.List v6_1;
        if (p6 == null) {
            v6_1 = 0;
        } else {
            v6_1 = p6.getData();
        }
        if (v6_1 == null) {
            v6_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        androidx.lifecycle.MutableLiveData v0_2 = this.a;
        java.util.Iterator v1 = v6_1.iterator();
        while (v1.hasNext()) {
            com.yunke.common.net.entity.WxzTreeEntity v2_2 = ((com.yunke.common.net.entity.WxzTreeEntity) v1.next());
            v2_2.setChecked(v0_2.c().contains(v2_2.getId()));
        }
        this.a.b().postValue(v6_1);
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
        com.yunke.common.util.a.b(com.yunke.helper.UiApp.mContext, "网络异常");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
