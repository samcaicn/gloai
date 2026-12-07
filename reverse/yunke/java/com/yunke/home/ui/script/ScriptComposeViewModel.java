package com.yunke.home.ui.script;
public final class ScriptComposeViewModel extends androidx.lifecycle.ViewModel {
    public static final com.yunke.home.ui.script.ScriptComposeViewModel$Companion Companion;
    public final kotlin.c a;
    public final kotlin.c b;
    public final com.yunke.home.data.HomeRepository c;
    public Long d;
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
    public final java.util.List o;
    public final java.util.List p;

    static ScriptComposeViewModel()
    {
        com.yunke.home.ui.script.ScriptComposeViewModel.Companion = new com.yunke.home.ui.script.ScriptComposeViewModel$Companion(0);
        return;
    }

    public ScriptComposeViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.script.ScriptComposeViewModel$scriptDao$2.INSTANCE);
        this.b = kotlin.d.a(com.yunke.home.ui.script.ScriptComposeViewModel$roomScriptGoodsDao$2.INSTANCE);
        this.c = new com.yunke.home.data.HomeRepository();
        java.util.ArrayList v0_3 = new androidx.lifecycle.MutableLiveData(kotlin.collections.o.j());
        this.e = v0_3;
        this.f = v0_3;
        java.util.ArrayList v0_5 = new androidx.lifecycle.MutableLiveData(Integer.valueOf(-1));
        this.g = v0_5;
        this.h = v0_5;
        java.util.ArrayList v0_7 = new androidx.lifecycle.MutableLiveData(kotlin.collections.o.j());
        this.i = v0_7;
        this.j = v0_7;
        Boolean v1_4 = Boolean.FALSE;
        java.util.ArrayList v0_10 = new androidx.lifecycle.MutableLiveData(v1_4);
        this.k = v0_10;
        this.l = v0_10;
        java.util.ArrayList v0_12 = new androidx.lifecycle.MutableLiveData(v1_4);
        this.m = v0_12;
        this.n = v0_12;
        this.o = new java.util.ArrayList();
        this.p = new java.util.ArrayList();
        return;
    }

    public static final synthetic void a(com.yunke.home.ui.script.ScriptComposeViewModel p0)
    {
        p0.q();
        return;
    }

    public static final synthetic java.util.List b(com.yunke.home.ui.script.ScriptComposeViewModel p0)
    {
        return p0.p;
    }

    public static final synthetic java.util.List c(com.yunke.home.ui.script.ScriptComposeViewModel p0)
    {
        return p0.o;
    }

    public static final synthetic com.yunke.home.data.HomeRepository d(com.yunke.home.ui.script.ScriptComposeViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.api.home.model.RoomScriptGoodsDao e(com.yunke.home.ui.script.ScriptComposeViewModel p0)
    {
        return p0.s();
    }

    public static final synthetic Long f(com.yunke.home.ui.script.ScriptComposeViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.api.home.model.ScriptDao g(com.yunke.home.ui.script.ScriptComposeViewModel p0)
    {
        return p0.t();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData h(com.yunke.home.ui.script.ScriptComposeViewModel p0)
    {
        return p0.i;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData i(com.yunke.home.ui.script.ScriptComposeViewModel p0)
    {
        return p0.k;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData j(com.yunke.home.ui.script.ScriptComposeViewModel p0)
    {
        return p0.m;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData k(com.yunke.home.ui.script.ScriptComposeViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData l(com.yunke.home.ui.script.ScriptComposeViewModel p0)
    {
        return p0.g;
    }

    public static final synthetic void m(com.yunke.home.ui.script.ScriptComposeViewModel p0, long p1)
    {
        p0.z(p1);
        return;
    }

    public static final synthetic long n(com.yunke.home.ui.script.ScriptComposeViewModel p2)
    {
        return p2.F();
    }

    public final void A(int p8, int p9)
    {
        if ((p8 >= null) && ((p8 < this.o.size()) && ((p9 >= null) && (p9 < this.o.size())))) {
            if (p8 != p9) {
                Object vtmp3 = this.o.remove(p8);
                if (p8 < p9) {
                    p9--;
                }
                androidx.lifecycle.MutableLiveData v8_3;
                this.o.add(p9, ((com.yunke.home.model.response.GoodsBean) vtmp3));
                androidx.lifecycle.MutableLiveData v8_2 = this.v();
                if (v8_2 == null) {
                    v8_3 = 0;
                } else {
                    v8_3 = Long.valueOf(v8_2.getId());
                }
                androidx.lifecycle.MutableLiveData v8_4;
                kotlinx.coroutines.m0 v1_1 = 0;
                if (v8_3 == null) {
                    v8_4 = 0;
                } else {
                    int v2_0 = v8_3.longValue();
                    androidx.lifecycle.MutableLiveData v8_6 = this.o.iterator();
                    com.yunke.home.ui.script.ScriptComposeViewModel$moveGoods$1 v4_0 = 0;
                    while (v8_6.hasNext()) {
                        if (((com.yunke.home.model.response.GoodsBean) v8_6.next()).getId() != v2_0) {
                            v4_0++;
                        }
                        v8_4 = Integer.valueOf(v4_0);
                    }
                    v4_0 = -1;
                }
                int v2_1;
                if (v8_4 == null) {
                    v2_1 = 0;
                } else {
                    v2_1 = v8_4.intValue();
                }
                if (v2_1 >= 0) {
                    v1_1 = 1;
                }
                if (v1_1 == null) {
                    v8_4 = 0;
                }
                if (v8_4 != null) {
                    p9 = v8_4.intValue();
                }
                this.e.setValue(kotlin.collections.CollectionsKt___CollectionsKt.F0(this.o));
                this.g.setValue(Integer.valueOf(p9));
                kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.script.ScriptComposeViewModel$moveGoods$1(this, 0), 3, 0);
            } else {
                return;
            }
        }
        return;
    }

    public final void B(int p8)
    {
        if ((p8 >= 0) && (p8 < this.o.size())) {
            kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.script.ScriptComposeViewModel$removeGoodsAt$1(this, p8, ((com.yunke.home.model.response.GoodsBean) this.o.remove(p8)), 0), 3, 0);
        }
        return;
    }

    public final void C(long p9, long p11)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.script.ScriptComposeViewModel$removeScript$1(this, p9, p11, 0), 3, 0);
        return;
    }

    public final void D(Long p1)
    {
        this.d = p1;
        this.y();
        return;
    }

    public final void E(int p3)
    {
        if ((p3 >= null) && (p3 <= kotlin.collections.o.l(this.o))) {
            long v0_8 = ((Integer) this.g.getValue());
            if ((v0_8 == 0) || (v0_8.intValue() != p3)) {
                this.g.setValue(Integer.valueOf(p3));
                this.z(((com.yunke.home.model.response.GoodsBean) this.o.get(p3)).getId());
            } else {
                return;
            }
        }
        return;
    }

    public final long F()
    {
        Long v2_1 = this.d;
        if (v2_1 == null) {
            return 0;
        } else {
            return v2_1.longValue();
        }
    }

    public final void G(long p9, long p11, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "newContent");
        if (!kotlin.text.StringsKt__StringsKt.W(p13)) {
            kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.script.ScriptComposeViewModel$updateScript$1(this, p11, p13, p9, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void o(com.yunke.home.model.response.GoodsBean p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "goods");
        int v0_1 = this.o;
        if ((v0_1 == 0) || (!v0_1.isEmpty())) {
            int v0_3 = v0_1.iterator();
            while (v0_3.hasNext()) {
                if (((com.yunke.home.model.response.GoodsBean) v0_3.next()).getId() == p9.getId()) {
                    return;
                }
            }
        }
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.script.ScriptComposeViewModel$addGoods$2(this, p9, 0), 3, 0);
        return;
    }

    public final void p(long p9, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "content");
        if (!kotlin.text.StringsKt__StringsKt.W(p11)) {
            kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.script.ScriptComposeViewModel$addScript$1(this, p9, p11, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void q()
    {
        this.p.clear();
        this.i.setValue(kotlin.collections.o.j());
        this.k.setValue(Boolean.FALSE);
        return;
    }

    public final androidx.lifecycle.LiveData r()
    {
        return this.j;
    }

    public final com.yunke.api.home.model.RoomScriptGoodsDao s()
    {
        return ((com.yunke.api.home.model.RoomScriptGoodsDao) this.b.getValue());
    }

    public final com.yunke.api.home.model.ScriptDao t()
    {
        return ((com.yunke.api.home.model.ScriptDao) this.a.getValue());
    }

    public final androidx.lifecycle.LiveData u()
    {
        return this.f;
    }

    public final com.yunke.home.model.response.GoodsBean v()
    {
        java.util.List v0_2 = ((java.util.List) this.e.getValue());
        if (v0_2 != null) {
            com.yunke.home.model.response.GoodsBean v1_2 = ((Integer) this.g.getValue());
            if (v1_2 == null) {
                v1_2 = Integer.valueOf(-1);
            }
            return ((com.yunke.home.model.response.GoodsBean) kotlin.collections.CollectionsKt___CollectionsKt.e0(v0_2, v1_2.intValue()));
        } else {
            return 0;
        }
    }

    public final androidx.lifecycle.LiveData w()
    {
        return this.h;
    }

    public final void x()
    {
        com.yunke.home.model.response.GoodsBean v0 = this.v();
        if (v0 != null) {
            kotlinx.coroutines.m0 v2_1 = Boolean.TRUE;
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(this.m.getValue(), v2_1)) && (kotlin.jvm.internal.Intrinsics.areEqual(this.k.getValue(), v2_1))) {
                kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.script.ScriptComposeViewModel$loadMoreScripts$1(this, v0, 0), 3, 0);
                return;
            }
        }
        return;
    }

    public final void y()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.script.ScriptComposeViewModel$loadSavedGoods$1(this, 0), 3, 0);
        return;
    }

    public final void z(long p7)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.script.ScriptComposeViewModel$loadScriptsForGoods$1(this, p7, 0), 3, 0);
        return;
    }
}
