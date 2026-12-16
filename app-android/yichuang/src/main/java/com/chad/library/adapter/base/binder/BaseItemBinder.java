package com.chad.library.adapter.base.binder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import l.b;
import l.d;
import l.m.a.a;
import l.m.b.f;

/* compiled from: BaseItemBinder.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class BaseItemBinder<T, VH extends BaseViewHolder> {
    public final b a;
    public final b b;

    public BaseItemBinder() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = d.a(lazyThreadSafetyMode, new a<ArrayList<Integer>>() { // from class: com.chad.library.adapter.base.binder.BaseItemBinder$clickViewIds$2
            public final ArrayList<Integer> invoke() {
                return new ArrayList<>();
            }
        });
        this.b = d.a(lazyThreadSafetyMode, new a<ArrayList<Integer>>() { // from class: com.chad.library.adapter.base.binder.BaseItemBinder$longClickViewIds$2
            public final ArrayList<Integer> invoke() {
                return new ArrayList<>();
            }
        });
    }

    public abstract void a(VH vh, T t);

    public void b(VH vh, T t, List<? extends Object> list) {
        f.f(vh, "holder");
        f.f(list, "payloads");
    }

    public final ArrayList<Integer> c() {
        return e();
    }

    public final ArrayList<Integer> d() {
        return f();
    }

    public final ArrayList<Integer> e() {
        return (ArrayList) this.a.getValue();
    }

    public final ArrayList<Integer> f() {
        return (ArrayList) this.b.getValue();
    }

    public void g(VH vh, View view, T t, int i) {
        f.f(vh, "holder");
        f.f(view, "view");
    }

    public boolean h(VH vh, View view, T t, int i) {
        f.f(vh, "holder");
        f.f(view, "view");
        return false;
    }

    public void i(VH vh, View view, T t, int i) {
        f.f(vh, "holder");
        f.f(view, "view");
    }

    public abstract VH j(ViewGroup viewGroup, int i);

    public boolean k(VH vh) {
        f.f(vh, "holder");
        return false;
    }

    public boolean l(VH vh, View view, T t, int i) {
        f.f(vh, "holder");
        f.f(view, "view");
        return false;
    }

    public void m(VH vh) {
        f.f(vh, "holder");
    }

    public void n(VH vh) {
        f.f(vh, "holder");
    }

    public final void o(Context context) {
    }
}
