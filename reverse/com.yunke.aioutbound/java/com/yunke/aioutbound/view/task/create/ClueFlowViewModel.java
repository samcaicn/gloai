package com.yunke.aioutbound.view.task.create;
public final class ClueFlowViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final java.util.ArrayList b;

    public ClueFlowViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new java.util.ArrayList();
        return;
    }

    public static void b(String p4, java.util.List p5, java.util.List p6)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(((Iterable) p5)));
        java.util.Iterator v5_2 = ((Iterable) p5).iterator();
        while (v5_2.hasNext()) {
            java.util.List v1_1 = ((com.yunke.module_api.bean.PersonnelBean) v5_2.next());
            if (v1_1.isDept()) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_1.getId(), p4)) {
                    int v2_3 = v1_1.getMList();
                    if ((v2_3 != 0) && ((((java.util.Collection) v2_3).isEmpty() ^ 1) == 1)) {
                        java.util.List v1_3 = v1_1.getMList();
                        v1_3.getClass();
                        com.yunke.aioutbound.view.task.create.ClueFlowViewModel.b(p4, v1_3, p6);
                    }
                } else {
                    v1_1.setMList(p6);
                    v1_1.setUnfold(1);
                    return;
                }
            }
            v0_1.add(kotlin.Unit.INSTANCE);
        }
        return;
    }

    public final void loadData(android.content.Context p11)
    {
        p11.getClass();
        super.loadData(p11);
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new nh0(2, 0), new j0(this, 22), 0, 1, 0, 0, 0, 116, 0);
        return;
    }
}
