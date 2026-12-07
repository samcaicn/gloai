package com.yunke.home.ui.remotescript.cloud;
public final class LiveScriptCloudPickViewModel extends androidx.lifecycle.ViewModel {
    public final com.yunke.home.data.HomeRepository a;
    public final com.yunke.home.data.StudioRepository b;
    public Integer c;
    public final java.util.LinkedHashMap d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.LiveData f;
    public final androidx.lifecycle.MutableLiveData g;
    public final androidx.lifecycle.LiveData h;
    public final androidx.lifecycle.MutableLiveData i;
    public final androidx.lifecycle.LiveData j;
    public final androidx.lifecycle.MutableLiveData k;
    public final androidx.lifecycle.LiveData l;
    public final androidx.lifecycle.MutableLiveData m;
    public final androidx.lifecycle.LiveData n;

    public LiveScriptCloudPickViewModel()
    {
        this.a = new com.yunke.home.data.HomeRepository();
        this.b = new com.yunke.home.data.StudioRepository();
        this.d = new java.util.LinkedHashMap();
        androidx.lifecycle.MutableLiveData v0_2 = new androidx.lifecycle.MutableLiveData();
        this.e = v0_2;
        this.f = v0_2;
        androidx.lifecycle.MutableLiveData v0_4 = new androidx.lifecycle.MutableLiveData();
        this.g = v0_4;
        this.h = v0_4;
        androidx.lifecycle.MutableLiveData v0_6 = new androidx.lifecycle.MutableLiveData();
        this.i = v0_6;
        this.j = v0_6;
        androidx.lifecycle.MutableLiveData v0_9 = new androidx.lifecycle.MutableLiveData(kotlin.collections.k0.e());
        this.k = v0_9;
        this.l = v0_9;
        androidx.lifecycle.MutableLiveData v0_11 = new androidx.lifecycle.MutableLiveData();
        this.m = v0_11;
        this.n = v0_11;
        return;
    }

    public static final synthetic void a(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel p0)
    {
        p0.m();
        return;
    }

    public static final synthetic Object b(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel p0, int p1, kotlin.coroutines.c p2)
    {
        return p0.n(p1, p2);
    }

    public static final synthetic Integer c(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.home.data.HomeRepository d(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic java.util.LinkedHashMap e(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.home.data.StudioRepository f(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData g(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData h(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel p0)
    {
        return p0.m;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData i(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel p0)
    {
        return p0.i;
    }

    public static final synthetic void j(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel p0, Integer p1)
    {
        p0.v(p1);
        return;
    }

    private final Object n(int p12, kotlin.coroutines.c p13)
    {
        p.a v0_3;
        if (!(p13 instanceof com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel$fetchScriptsForCategory$1)) {
            v0_3 = new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel$fetchScriptsForCategory$1(this, p13);
        } else {
            v0_3 = ((com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel$fetchScriptsForCategory$1) p13);
            String v1_4 = ((com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel$fetchScriptsForCategory$1) p13).label;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel$fetchScriptsForCategory$1) p13).label = (v1_4 - -2147483648);
            }
        }
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel$fetchScriptsForCategory$1 v8 = v0_3;
        androidx.lifecycle.MutableLiveData v13_1 = v8.result;
        p.a v0_1 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = v8.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(v13_1);
                this.i.setValue(com.android.lib.base.data.a.a);
                String v1_3 = this.a;
                Integer v4 = d4.a.c(p12);
                v8.L$0 = this;
                v8.label = 1;
                v13_1 = com.yunke.home.data.HomeRepository.T(v1_3, 1, 50, v4, 0, 0, 0, v8, 56, 0);
                if (v13_1 != v0_1) {
                    p.a v12_2 = ((com.yunke.home.model.response.PageData) v13_1).getList();
                    if (v12_2 == null) {
                        v12_2 = kotlin.collections.o.j();
                    }
                    p.a v12_3;
                    androidx.lifecycle.MutableLiveData v13_4 = this.i;
                    if (!v12_2.isEmpty()) {
                        v12_3 = new p.a(v12_2);
                    } else {
                        v12_3 = new p.c();
                    }
                    v13_4.setValue(v12_3);
                } else {
                    return v0_1;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v11_1 = new IllegalStateException;
                    v11_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v11_1;
                } else {
                    this = ((com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel) v8.L$0);
                    kotlin.e.b(v13_1);
                }
            }
        } catch (p.a v0_7) {
            p.a v12_5 = v0_7;
            p.a v0_9 = new Object[0];
            timber.log.Timber.a.t(v12_5, "load script library failed", v0_9);
            this.i.setValue(new p.b(v12_5));
        }
        return kotlin.l.a;
    }

    private final void v(Integer p1)
    {
        this.c = p1;
        this.g.setValue(p1);
        return;
    }

    public final void k(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "roomId");
        if (!kotlin.text.StringsKt__StringsKt.W(p9)) {
            IllegalStateException v0_8 = this.d.values();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "<get-values>(...)");
            IllegalStateException v0_1 = kotlin.collections.CollectionsKt___CollectionsKt.F0(v0_8);
            if (!v0_1.isEmpty()) {
                kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel$confirmImport$1(v0_1, this, p9, 0), 3, 0);
                return;
            } else {
                this.m.setValue(new p.b(new IllegalStateException("请先选择剧本")));
                return;
            }
        } else {
            this.m.setValue(new p.b(new IllegalArgumentException("直播间信息异常")));
            return;
        }
    }

    public final void l()
    {
        this.m.setValue(0);
        return;
    }

    public final void m()
    {
        androidx.lifecycle.MutableLiveData v0 = this.k;
        java.util.Set v2_2 = this.d.keySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "<get-keys>(...)");
        v0.setValue(kotlin.collections.CollectionsKt___CollectionsKt.J0(v2_2));
        return;
    }

    public final androidx.lifecycle.LiveData o()
    {
        return this.f;
    }

    public final androidx.lifecycle.LiveData p()
    {
        return this.n;
    }

    public final androidx.lifecycle.LiveData q()
    {
        return this.j;
    }

    public final androidx.lifecycle.LiveData r()
    {
        return this.h;
    }

    public final androidx.lifecycle.LiveData s()
    {
        return this.l;
    }

    public final void t()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel$refreshAll$1(this, 0), 3, 0);
        return;
    }

    public final void u(int p8)
    {
        int v0_0 = this.c;
        if ((v0_0 == 0) || (v0_0.intValue() != p8)) {
            this.v(Integer.valueOf(p8));
            kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel$selectCategory$1(this, p8, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void w(com.yunke.home.model.response.ScriptLibrary p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        if (!this.d.containsKey(Long.valueOf(p4.getId()))) {
            this.d.put(Long.valueOf(p4.getId()), p4);
        } else {
            this.d.remove(Long.valueOf(p4.getId()));
        }
        this.m();
        return;
    }
}
