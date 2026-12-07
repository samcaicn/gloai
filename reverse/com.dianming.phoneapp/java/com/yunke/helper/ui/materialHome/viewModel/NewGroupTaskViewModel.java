package com.yunke.helper.ui.materialHome.viewModel;
public final class NewGroupTaskViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int d = 8;
    private final androidx.lifecycle.MediatorLiveData a;
    private final androidx.lifecycle.MediatorLiveData b;
    private final kotlin.Lazy c;

    static NewGroupTaskViewModel()
    {
        return;
    }

    public NewGroupTaskViewModel()
    {
        this.a = new androidx.lifecycle.MediatorLiveData();
        this.b = new androidx.lifecycle.MediatorLiveData();
        this.c = kotlin.LazyKt.lazy(com.yunke.helper.ui.materialHome.viewModel.NewGroupTaskViewModel$userType$2.a);
        this.c().setValue(com.yunke.login.l0.C().userType);
        return;
    }

    public final java.util.ArrayList a(java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "list");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        if (!p6.isEmpty()) {
            java.util.ArrayList v1_0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p6, 10));
            java.util.Iterator v6_1 = p6.iterator();
            while (v6_1.hasNext()) {
                boolean v2_3 = ((com.yunke.common.net.entity.WxzTreeEntity) v6_1.next());
                com.yunke.common.net.request.DoMansElementBody v3_1 = new com.yunke.common.net.request.DoMansElementBody();
                v3_1.setId(v2_3.getId());
                v3_1.setPid(v2_3.getPid());
                v3_1.setName(v2_3.getName());
                v3_1.setDept(v2_3.isDept());
                v1_0.add(v3_1);
            }
            v0_2.addAll(v1_0);
            return v0_2;
        } else {
            return v0_2;
        }
    }

    public final androidx.lifecycle.MediatorLiveData b()
    {
        return this.b;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return ((androidx.lifecycle.MutableLiveData) this.c.getValue());
    }

    public final androidx.lifecycle.MediatorLiveData d()
    {
        return this.a;
    }

    public final boolean e()
    {
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(this.c().getValue(), "1")) && (!kotlin.jvm.internal.Intrinsics.areEqual(this.c().getValue(), "2"))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void f(com.yunke.common.net.request.TaskAddSnsNewsBody p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "snsNewsBody");
        com.yunke.common.net.d.D().b(p2).enqueue(new com.yunke.helper.ui.materialHome.viewModel.NewGroupTaskViewModel$newTask$1(this));
        return;
    }

    public final void getVipInfo()
    {
        com.yunke.common.net.entity.VipInfoEntity v0_5 = com.yunke.common.utils.b0.h("key_vip_info", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            com.yunke.common.net.entity.VipInfoEntity v0_2 = ((com.yunke.common.net.entity.VipInfoEntity) com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.common.net.entity.VipInfoEntity));
            androidx.lifecycle.MediatorLiveData v1_1 = this.a;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
            v1_1.setValue(v0_2);
            return;
        } else {
            com.yunke.common.net.d.with().m0().enqueue(new com.yunke.helper.ui.materialHome.viewModel.NewGroupTaskViewModel$getVipInfo$1(this));
            return;
        }
    }
}
