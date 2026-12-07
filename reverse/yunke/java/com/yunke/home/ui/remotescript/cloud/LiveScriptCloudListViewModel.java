package com.yunke.home.ui.remotescript.cloud;
public final class LiveScriptCloudListViewModel extends androidx.lifecycle.ViewModel {
    public final com.yunke.home.data.HomeRepository a;
    public Integer b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.LiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.LiveData f;
    public final androidx.lifecycle.MutableLiveData g;
    public final androidx.lifecycle.LiveData h;
    public final androidx.lifecycle.MutableLiveData i;
    public final androidx.lifecycle.LiveData j;
    public final androidx.lifecycle.MutableLiveData k;
    public final androidx.lifecycle.LiveData l;

    public LiveScriptCloudListViewModel()
    {
        this.a = new com.yunke.home.data.HomeRepository();
        androidx.lifecycle.MutableLiveData v0_9 = new androidx.lifecycle.MutableLiveData();
        this.c = v0_9;
        this.d = v0_9;
        androidx.lifecycle.MutableLiveData v0_11 = new androidx.lifecycle.MutableLiveData();
        this.e = v0_11;
        this.f = v0_11;
        androidx.lifecycle.MutableLiveData v0_2 = new androidx.lifecycle.MutableLiveData();
        this.g = v0_2;
        this.h = v0_2;
        androidx.lifecycle.MutableLiveData v0_4 = new androidx.lifecycle.MutableLiveData();
        this.i = v0_4;
        this.j = v0_4;
        androidx.lifecycle.MutableLiveData v0_7 = new androidx.lifecycle.MutableLiveData();
        this.k = v0_7;
        this.l = v0_7;
        return;
    }

    public static final synthetic Object a(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel p0, int p1, kotlin.coroutines.c p2)
    {
        return p0.l(p1, p2);
    }

    public static final synthetic Integer b(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.home.data.HomeRepository c(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData e(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel p0)
    {
        return p0.k;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData f(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel p0)
    {
        return p0.i;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData g(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel p0)
    {
        return p0.g;
    }

    public static final synthetic void h(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel p0, Integer p1)
    {
        p0.w(p1);
        return;
    }

    public static synthetic void s(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel p0, Integer p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.r(p1);
        return;
    }

    public static synthetic void u(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel p0, int p1, String p2, String p3, Long p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        p0.t(p1, p2, p3, p4);
        return;
    }

    public final void i()
    {
        this.k.setValue(0);
        return;
    }

    public final void j()
    {
        this.i.setValue(0);
        return;
    }

    public final void k(long p13)
    {
        kotlinx.coroutines.m0 v0_0 = this.b;
        if (v0_0 != null) {
            int v5 = v0_0.intValue();
            this.k.setValue(com.android.lib.base.data.a.a);
            kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel$deleteScript$1(this, p13, v5, 0), 3, 0);
        }
        return;
    }

    public final Object l(int p12, kotlin.coroutines.c p13)
    {
        p.a v0_3;
        if (!(p13 instanceof com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel$fetchScriptsForCategory$1)) {
            v0_3 = new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel$fetchScriptsForCategory$1(this, p13);
        } else {
            v0_3 = ((com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel$fetchScriptsForCategory$1) p13);
            String v1_4 = ((com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel$fetchScriptsForCategory$1) p13).label;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel$fetchScriptsForCategory$1) p13).label = (v1_4 - -2147483648);
            }
        }
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel$fetchScriptsForCategory$1 v8 = v0_3;
        androidx.lifecycle.MutableLiveData v13_1 = v8.result;
        p.a v0_1 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = v8.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(v13_1);
                this.g.setValue(com.android.lib.base.data.a.a);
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
                    androidx.lifecycle.MutableLiveData v13_4 = this.g;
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
                    this = ((com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel) v8.L$0);
                    kotlin.e.b(v13_1);
                }
            }
        } catch (p.a v0_7) {
            p.a v12_5 = v0_7;
            p.a v0_9 = new Object[0];
            timber.log.Timber.a.t(v12_5, "load script library failed", v0_9);
            this.g.setValue(new p.b(v12_5));
        }
        return kotlin.l.a;
    }

    public final androidx.lifecycle.LiveData m()
    {
        return this.d;
    }

    public final androidx.lifecycle.LiveData n()
    {
        return this.l;
    }

    public final androidx.lifecycle.LiveData o()
    {
        return this.j;
    }

    public final androidx.lifecycle.LiveData p()
    {
        return this.h;
    }

    public final androidx.lifecycle.LiveData q()
    {
        return this.f;
    }

    public final void r(Integer p7)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel$refreshAll$1(this, p7, 0), 3, 0);
        return;
    }

    public final void t(int p11, String p12, String p13, Long p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "content");
        String v2 = kotlin.text.StringsKt__StringsKt.T0(p12).toString();
        String v3 = kotlin.text.StringsKt__StringsKt.T0(p13).toString();
        if (v2.length() != 0) {
            if (v3.length() != 0) {
                this.i.setValue(com.android.lib.base.data.a.a);
                kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel$saveScriptToCategory$1(this, v2, v3, p11, p14, 0), 3, 0);
                return;
            } else {
                this.i.setValue(new p.b(new IllegalArgumentException("剧本内容为空")));
                return;
            }
        } else {
            this.i.setValue(new p.b(new IllegalArgumentException("请输入剧本标题")));
            return;
        }
    }

    public final void v(int p8)
    {
        int v0_0 = this.b;
        if ((v0_0 == 0) || (v0_0.intValue() != p8)) {
            this.w(Integer.valueOf(p8));
            kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel$selectCategory$1(this, p8, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void w(Integer p1)
    {
        this.b = p1;
        this.e.setValue(p1);
        return;
    }
}
