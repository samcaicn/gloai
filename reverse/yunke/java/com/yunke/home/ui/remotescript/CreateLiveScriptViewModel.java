package com.yunke.home.ui.remotescript;
public final class CreateLiveScriptViewModel extends androidx.lifecycle.ViewModel {
    public final String a;
    public final kotlin.c b;
    public final kotlin.c c;
    public kotlinx.coroutines.u1 d;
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
    public final androidx.lifecycle.MutableLiveData o;
    public final androidx.lifecycle.LiveData p;
    public final androidx.lifecycle.MutableLiveData q;
    public final androidx.lifecycle.LiveData r;
    public final androidx.lifecycle.MutableLiveData s;
    public final androidx.lifecycle.LiveData t;
    public final kotlin.c u;
    public final androidx.lifecycle.MutableLiveData v;

    public CreateLiveScriptViewModel(androidx.lifecycle.SavedStateHandle p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "handle");
        this.a = ((String) p4.get("room_id"));
        this.b = kotlin.d.a(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$roomApi$2.INSTANCE);
        this.c = kotlin.d.a(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$homeRepository$2.INSTANCE);
        Boolean v0_1 = Boolean.FALSE;
        androidx.lifecycle.MutableLiveData v4_5 = new androidx.lifecycle.MutableLiveData(v0_1);
        this.e = v4_5;
        this.f = v4_5;
        androidx.lifecycle.MutableLiveData v4_7 = new androidx.lifecycle.MutableLiveData("");
        this.g = v4_7;
        this.h = v4_7;
        androidx.lifecycle.MutableLiveData v4_9 = new androidx.lifecycle.MutableLiveData(0);
        this.i = v4_9;
        this.j = v4_9;
        androidx.lifecycle.MutableLiveData v4_11 = new androidx.lifecycle.MutableLiveData(v0_1);
        this.k = v4_11;
        this.l = v4_11;
        androidx.lifecycle.MutableLiveData v4_13 = new androidx.lifecycle.MutableLiveData(v0_1);
        this.m = v4_13;
        this.n = v4_13;
        androidx.lifecycle.MutableLiveData v4_15 = new androidx.lifecycle.MutableLiveData("");
        this.o = v4_15;
        this.p = v4_15;
        androidx.lifecycle.MutableLiveData v4_17 = new androidx.lifecycle.MutableLiveData(0);
        this.q = v4_17;
        this.r = v4_17;
        androidx.lifecycle.MutableLiveData v4_19 = new androidx.lifecycle.MutableLiveData(v0_1);
        this.s = v4_19;
        this.t = v4_19;
        this.u = kotlin.d.a(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$studioRepository$2.INSTANCE);
        this.v = new androidx.lifecycle.MutableLiveData();
        return;
    }

    private final com.yunke.home.data.StudioRepository A()
    {
        return ((com.yunke.home.data.StudioRepository) this.u.getValue());
    }

    public static final synthetic com.yunke.home.data.HomeRepository a(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel p0)
    {
        return p0.p();
    }

    public static final synthetic com.yunke.home.data.m b(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel p0)
    {
        return p0.u();
    }

    public static final synthetic com.yunke.home.data.StudioRepository c(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel p0)
    {
        return p0.A();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel p0)
    {
        return p0.i;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData e(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel p0)
    {
        return p0.k;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData f(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData g(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel p0)
    {
        return p0.g;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData h(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel p0)
    {
        return p0.q;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData i(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel p0)
    {
        return p0.s;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData j(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel p0)
    {
        return p0.m;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData k(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel p0)
    {
        return p0.o;
    }

    public static final synthetic void l(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel p0, kotlinx.coroutines.u1 p1)
    {
        p0.d = p1;
        return;
    }

    private final com.yunke.home.data.HomeRepository p()
    {
        return ((com.yunke.home.data.HomeRepository) this.c.getValue());
    }

    public final Object B(String p11, int p12, String p13, kotlin.coroutines.c p14)
    {
        Exception v0_2;
        if (!(p14 instanceof com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$insertGoods$1)) {
            v0_2 = new com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$insertGoods$1(this, p14);
        } else {
            v0_2 = ((com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$insertGoods$1) p14);
            Object v1_2 = ((com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$insertGoods$1) p14).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$insertGoods$1) p14).label = (v1_2 - -2147483648);
            }
        }
        Long v14_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        try {
            if (v2_0 == 0) {
                kotlin.e.b(v14_1);
                Long v14_2 = kotlinx.coroutines.x0.b();
                com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$insertGoods$2 v4_1 = new com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$insertGoods$2(this, p11, p12, p13, 0);
                v0_2.label = 1;
                v14_1 = kotlinx.coroutines.g.e(v14_2, v4_1, v0_2);
                if (v14_1 == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    int v10_1 = new IllegalStateException;
                    v10_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v10_1;
                } else {
                    kotlin.e.b(v14_1);
                }
            }
        } catch (Exception v0_3) {
            Object[] v12_2 = new Object[0];
            timber.log.Timber.a.t(v0_3, "insert goods failed", v12_2);
            return 0;
        }
        return ((Long) v14_1);
    }

    public final void C()
    {
        Boolean v1 = Boolean.FALSE;
        this.e.setValue(v1);
        this.i.setValue(0);
        this.g.setValue("");
        this.k.setValue(v1);
        return;
    }

    public final void D()
    {
        Boolean v1 = Boolean.FALSE;
        this.m.setValue(v1);
        this.q.setValue(0);
        this.o.setValue("");
        this.s.setValue(v1);
        return;
    }

    public final void E(String p11, Long p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "roomId");
        if (!(this.v.getValue() instanceof com.android.lib.base.data.a)) {
            if (p13 == null) {
                p13 = ((String) this.o.getValue());
                if (p13 == null) {
                    p13 = "";
                }
            }
            if (!kotlin.text.StringsKt__StringsKt.W(p13)) {
                this.v.setValue(com.android.lib.base.data.Resource.Companion.loading());
                kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$saveScript$1(this, p11, p13, p12, 0), 3, 0);
                return;
            }
        }
        return;
    }

    public final void F(int p11, String p12, Long p13, String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "title");
        if (!(this.v.getValue() instanceof com.android.lib.base.data.a)) {
            String v2 = kotlin.text.StringsKt__StringsKt.T0(p12).toString();
            if (p14 == null) {
                p14 = ((String) this.o.getValue());
                if (p14 == null) {
                    p14 = "";
                }
            }
            if (!kotlin.text.StringsKt__StringsKt.W(v2)) {
                if (!kotlin.text.StringsKt__StringsKt.W(p14)) {
                    this.v.setValue(com.android.lib.base.data.Resource.Companion.loading());
                    kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$saveScriptToCloud$1(this, v2, p14, p11, p13, 0), 3, 0);
                    return;
                }
            } else {
                this.v.setValue(com.android.lib.base.data.Resource.Companion.error(new IllegalArgumentException("请输入剧本标题")));
                return;
            }
        }
        return;
    }

    public final void m()
    {
        androidx.lifecycle.MutableLiveData v0_0 = this.d;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        this.d = 0;
        Boolean v1_1 = Boolean.FALSE;
        this.e.setValue(v1_1);
        this.m.setValue(v1_1);
        return;
    }

    public final void n(String p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "saleGoods");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "goodsExtra");
        int v1_1 = Boolean.TRUE;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.e.getValue(), v1_1)) {
            this.e.setValue(v1_1);
            this.i.setValue(0);
            this.g.setValue("");
            this.k.setValue(Boolean.FALSE);
            this.d = kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$generatePrompt$1(p10, p11, this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void o(int p10, String p11, String p12, String p13, String p14, String p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "prompt");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "style");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "rewriteProportion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "anchorFeature");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "audience");
        int v1_0 = Boolean.TRUE;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.m.getValue(), v1_0)) {
            this.m.setValue(v1_0);
            this.q.setValue(0);
            this.o.setValue("");
            this.s.setValue(Boolean.FALSE);
            this.d = kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$generateScript$1(p10, p11, p12, p13, p14, p15, this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final androidx.lifecycle.LiveData q()
    {
        return this.j;
    }

    public final androidx.lifecycle.LiveData r()
    {
        return this.l;
    }

    public final androidx.lifecycle.LiveData s()
    {
        return this.f;
    }

    public final androidx.lifecycle.LiveData t()
    {
        return this.h;
    }

    public final com.yunke.home.data.m u()
    {
        return ((com.yunke.home.data.m) this.b.getValue());
    }

    public final androidx.lifecycle.MutableLiveData v()
    {
        return this.v;
    }

    public final androidx.lifecycle.LiveData w()
    {
        return this.r;
    }

    public final androidx.lifecycle.LiveData x()
    {
        return this.t;
    }

    public final androidx.lifecycle.LiveData y()
    {
        return this.n;
    }

    public final androidx.lifecycle.LiveData z()
    {
        return this.p;
    }
}
