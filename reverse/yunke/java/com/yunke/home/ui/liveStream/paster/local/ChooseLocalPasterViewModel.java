package com.yunke.home.ui.liveStream.paster.local;
public final class ChooseLocalPasterViewModel extends androidx.lifecycle.AndroidViewModel {
    public final androidx.lifecycle.MutableLiveData a;

    public ChooseLocalPasterViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        super.a = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData a(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic java.util.List b(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterViewModel p0, java.util.List p1)
    {
        return p0.f(p1);
    }

    public static synthetic void e(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterViewModel p0, int p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 20;
        }
        p0.d(p1, p2);
        return;
    }

    public static synthetic void h(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterViewModel p0, String p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 20;
        }
        p0.g(p1, p2, p3);
        return;
    }

    public final androidx.lifecycle.LiveData c()
    {
        return this.a;
    }

    public final void d(int p9, int p10)
    {
        this.a.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterViewModel$getVideoList$1(this, p10, p9, 0), 3, 0);
        return;
    }

    public final java.util.List f(java.util.List p11)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v11_1 = p11.iterator();
        while (v11_1.hasNext()) {
            com.yunke.home.model.db.table.PasterMaterialGroupEntity v1_0 = ((com.yunke.home.model.db.table.PasterMaterialGroupEntity) v11_1.next());
            java.util.Iterator v2_3 = com.yunke.home.model.db.MaterialDatabase.Companion.get(this.getApplication()).pasterMaterialDao().getVoiceMaterialByGroupId(v1_0.getId());
            java.util.ArrayList v6_1 = new java.util.ArrayList(kotlin.collections.p.t(v2_3, 10));
            java.util.Iterator v2_4 = v2_3.iterator();
            while (v2_4.hasNext()) {
                com.yunke.home.model.vo.ChoosePasterGroupVO v3_8 = ((com.yunke.home.model.db.table.PasterMaterialEntity) v2_4.next());
                v6_1.add(new com.yunke.api.live.model.PasterScene(v3_8.getFileName(), v3_8.getEndShowFilePath()));
            }
            v0_1.add(new com.yunke.home.model.vo.ChoosePasterGroupVO(0, v1_0.getGroupName(), v6_1, 0, 9, 0));
        }
        return v0_1;
    }

    public final void g(String p10, int p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "name");
        this.a.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterViewModel$searchVideoGroup$1(this, p10, p12, p11, 0), 3, 0);
        return;
    }
}
