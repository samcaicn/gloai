package com.yunke.home.ui.liveStream.paster.chooseremote;
public final class ChooseRemotePasterViewModel extends androidx.lifecycle.ViewModel {
    public final com.android.lib.base.utils.common.SingleLiveData a;
    public final com.android.lib.base.utils.common.SingleLiveData b;
    public final kotlin.c c;
    public final kotlin.c d;

    public ChooseRemotePasterViewModel()
    {
        this.a = new com.android.lib.base.utils.common.SingleLiveData();
        this.b = new com.android.lib.base.utils.common.SingleLiveData();
        this.c = kotlin.d.a(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel$repository$2.INSTANCE);
        this.d = kotlin.d.a(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel$homeRepository$2.INSTANCE);
        return;
    }

    public static final synthetic Object a(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel p0, String p1, kotlin.coroutines.c p2)
    {
        return p0.i(p1, p2);
    }

    public static final synthetic com.yunke.home.data.PasterLayerConfigRepository b(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel p0)
    {
        return p0.j();
    }

    public static final synthetic Object c(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel p0, kotlin.coroutines.c p1)
    {
        return p0.k(p1);
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData d(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData e(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel p0)
    {
        return p0.b;
    }

    private final com.yunke.home.data.HomeRepository f()
    {
        return ((com.yunke.home.data.HomeRepository) this.d.getValue());
    }

    private final com.yunke.home.data.PasterLayerConfigRepository j()
    {
        return ((com.yunke.home.data.PasterLayerConfigRepository) this.c.getValue());
    }

    private final Object k(kotlin.coroutines.c p15)
    {
        com.yunke.home.model.response.VideoGroup v0_2;
        if (!(p15 instanceof com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel$getRootGroups$1)) {
            v0_2 = new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel$getRootGroups$1(this, p15);
        } else {
            v0_2 = ((com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel$getRootGroups$1) p15);
            com.yunke.home.model.vo.TreeGroupVO v1_2 = ((com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel$getRootGroups$1) p15).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel$getRootGroups$1) p15).label = (v1_2 - -2147483648);
            }
        }
        java.util.ArrayList v15_1 = v0_2.result;
        com.yunke.home.model.vo.TreeGroupVO v1_1 = kotlin.coroutines.intrinsics.a.e();
        String v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v15_1);
            java.util.Iterator v14_1 = this.f();
            v0_2.label = 1;
            v15_1 = v14_1.A("4", v0_2);
            if (v15_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                java.util.Iterator v14_2 = new IllegalStateException;
                v14_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v14_2;
            } else {
                kotlin.e.b(v15_1);
            }
        }
        java.util.Iterator v14_3 = ((com.yunke.home.model.response.PageData) v15_1).getList();
        if (v14_3 == null) {
            v14_3 = kotlin.collections.o.j();
        }
        java.util.ArrayList v15_6 = new java.util.ArrayList(kotlin.collections.p.t(v14_3, 10));
        java.util.Iterator v14_4 = v14_3.iterator();
        while (v14_4.hasNext()) {
            com.yunke.home.model.response.VideoGroup v0_7 = ((com.yunke.home.model.response.VideoGroup) v14_4.next());
            v15_6.add(new com.yunke.home.model.vo.TreeGroupVO(v0_7.getId(), v0_7.getName(), 1, 0, 1, 0, 0, 0, 0, 128, 0));
        }
        return v15_6;
    }

    public final void g(String p9)
    {
        this.a.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel$getPasterList$1(p9, this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData h()
    {
        return this.a;
    }

    public final Object i(String p20, kotlin.coroutines.c p21)
    {
        java.util.ArrayList v1_1;
        String v2_0;
        if (!(p21 instanceof com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel$getPastersByGroupId$1)) {
            v2_0 = this;
            v1_1 = new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel$getPastersByGroupId$1(this, p21);
        } else {
            v1_1 = ((com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel$getPastersByGroupId$1) p21);
            String v2_5 = ((com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel$getPastersByGroupId$1) p21).label;
            if ((v2_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel$getPastersByGroupId$1) p21).label = (v2_5 - -2147483648);
                v2_0 = this;
            }
        }
        java.util.Iterator v0_1 = v1_1.result;
        com.yunke.home.model.vo.ChoosePasterLibraryVO v3_0 = kotlin.coroutines.intrinsics.a.e();
        int v4_0 = v1_1.label;
        if (v4_0 == 0) {
            kotlin.e.b(v0_1);
            java.util.Iterator v0_2 = v2_0.f();
            v1_1.label = 1;
            v0_1 = v0_2.K(p20, 1, 10000, v1_1);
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
        java.util.Iterator v0_6 = ((com.yunke.home.model.response.PageData) v0_1).getList();
        if (v0_6 == null) {
            v0_6 = kotlin.collections.o.j();
        }
        java.util.ArrayList v1_5 = new java.util.ArrayList(kotlin.collections.p.t(v0_6, 10));
        java.util.Iterator v0_7 = v0_6.iterator();
        while (v0_7.hasNext()) {
            com.yunke.api.live.model.SceneConfig v5_2 = ((com.yunke.api.live.model.SceneConfig) v0_7.next());
            String v2_8 = v5_2.getId();
            int v9_0 = v5_2.getName();
            com.yunke.home.model.vo.ChoosePasterLibraryVO v14 = new com.yunke.home.model.vo.ChoosePasterLibraryVO;
            v14(0, v5_2, 0, 4, 0);
            v1_5.add(new com.yunke.home.model.vo.TreeGroupVO(v2_8, v9_0, 0, 0, 0, 0, v14, 0, 0, 128, 0));
        }
        return v1_5;
    }

    public final androidx.lifecycle.LiveData l()
    {
        return this.b;
    }

    public final void m(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "keyword");
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel$searchPaster$1(this, p9, 0), 3, 0);
        return;
    }
}
