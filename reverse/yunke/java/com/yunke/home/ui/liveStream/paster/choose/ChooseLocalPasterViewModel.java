package com.yunke.home.ui.liveStream.paster.choose;
public final class ChooseLocalPasterViewModel extends androidx.lifecycle.ViewModel {
    public final com.android.lib.base.utils.common.SingleLiveData a;
    public final com.android.lib.base.utils.common.SingleLiveData b;
    public final kotlin.c c;

    public ChooseLocalPasterViewModel()
    {
        this.a = new com.android.lib.base.utils.common.SingleLiveData();
        this.b = new com.android.lib.base.utils.common.SingleLiveData();
        this.c = kotlin.d.a(com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterViewModel$repository$2.INSTANCE);
        return;
    }

    public static final synthetic Object a(com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterViewModel p0, long p1, kotlin.coroutines.c p3)
    {
        return p0.h(p1, p3);
    }

    public static final synthetic com.yunke.home.data.PasterLayerConfigRepository b(com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterViewModel p0)
    {
        return p0.i();
    }

    public static final synthetic Object c(com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterViewModel p0, kotlin.coroutines.c p1)
    {
        return p0.j(p1);
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData d(com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData e(com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterViewModel p0)
    {
        return p0.b;
    }

    public final void f(Long p9)
    {
        this.a.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterViewModel$getPasterList$1(p9, this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData g()
    {
        return this.a;
    }

    public final Object h(long p17, kotlin.coroutines.c p19)
    {
        java.util.ArrayList v1_1;
        long v2_0;
        if (!(p19 instanceof com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterViewModel$getPastersByGroupId$1)) {
            v2_0 = this;
            v1_1 = new com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterViewModel$getPastersByGroupId$1(this, p19);
        } else {
            v1_1 = ((com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterViewModel$getPastersByGroupId$1) p19);
            long v2_6 = ((com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterViewModel$getPastersByGroupId$1) p19).label;
            if ((v2_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterViewModel$getPastersByGroupId$1) p19).label = (v2_6 - -2147483648);
                v2_0 = this;
            }
        }
        java.util.Iterator v0_1 = v1_1.result;
        com.yunke.home.model.vo.TreeGroupVO v3_0 = kotlin.coroutines.intrinsics.a.e();
        String v4_0 = v1_1.label;
        if (v4_0 == null) {
            kotlin.e.b(v0_1);
            java.util.Iterator v0_2 = v2_0.i();
            v1_1.label = 1;
            v0_1 = v0_2.g(p17, v1_1);
            if (v0_1 == v3_0) {
                return v3_0;
            }
        } else {
            if (v4_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.e.b(v0_1);
            }
        }
        java.util.Iterator v0_5 = ((java.util.List) v0_1);
        java.util.ArrayList v1_5 = new java.util.ArrayList(kotlin.collections.p.t(v0_5, 10));
        java.util.Iterator v0_6 = v0_5.iterator();
        while (v0_6.hasNext()) {
            com.yunke.home.model.db.table.PasterLayerConfigEntity v11_1 = ((com.yunke.home.model.db.table.PasterLayerConfigEntity) v0_6.next());
            v1_5.add(new com.yunke.home.model.vo.TreeGroupVO(String.valueOf(v11_1.getId()), v11_1.getPasterName(), 0, 0, 0, 0, v11_1, 0, 0, 128, 0));
        }
        return v1_5;
    }

    public final com.yunke.home.data.PasterLayerConfigRepository i()
    {
        return ((com.yunke.home.data.PasterLayerConfigRepository) this.c.getValue());
    }

    public final Object j(kotlin.coroutines.c p19)
    {
        com.yunke.home.model.db.table.PasterLayerGroupEntity v2_0;
        java.util.ArrayList v1_1;
        if (!(p19 instanceof com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterViewModel$getRootGroups$1)) {
            v2_0 = this;
            v1_1 = new com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterViewModel$getRootGroups$1(this, p19);
        } else {
            v1_1 = ((com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterViewModel$getRootGroups$1) p19);
            com.yunke.home.model.db.table.PasterLayerGroupEntity v2_7 = ((com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterViewModel$getRootGroups$1) p19).label;
            if ((v2_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterViewModel$getRootGroups$1) p19).label = (v2_7 - -2147483648);
                v2_0 = this;
            }
        }
        java.util.Iterator v0_1 = v1_1.result;
        long v3_0 = kotlin.coroutines.intrinsics.a.e();
        int v4_0 = v1_1.label;
        if (v4_0 == 0) {
            kotlin.e.b(v0_1);
            java.util.Iterator v0_2 = v2_0.i();
            v1_1.label = 1;
            v0_1 = v0_2.e(v1_1);
            if (v0_1 == v3_0) {
                return v3_0;
            }
        } else {
            if (v4_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.e.b(v0_1);
            }
        }
        java.util.Iterator v0_5 = ((java.util.List) v0_1);
        java.util.ArrayList v1_5 = new java.util.ArrayList(kotlin.collections.p.t(v0_5, 10));
        java.util.Iterator v0_6 = v0_5.iterator();
        while (v0_6.hasNext()) {
            com.yunke.home.model.db.table.PasterLayerGroupEntity v2_6 = ((com.yunke.home.model.db.table.PasterLayerGroupEntity) v0_6.next());
            v1_5.add(new com.yunke.home.model.vo.TreeGroupVO(String.valueOf(v2_6.getId()), v2_6.getGroupName(), 1, 0, 1, 0, 0, 0, 0, 128, 0));
        }
        return v1_5;
    }

    public final androidx.lifecycle.LiveData k()
    {
        return this.b;
    }

    public final void l(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "keyword");
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterViewModel$searchPaster$1(this, p9, 0), 3, 0);
        return;
    }
}
