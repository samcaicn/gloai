package com.chad.library.adapter.base.provider;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import l.b;
import l.d;
import l.m.a.a;
import l.m.b.f;

/* compiled from: BaseItemProvider.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class BaseItemProvider<T> {
    public final b a;
    public final b b;

    public BaseItemProvider() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = d.a(lazyThreadSafetyMode, new a<ArrayList<Integer>>() { // from class: com.chad.library.adapter.base.provider.BaseItemProvider$clickViewIds$2
            public final ArrayList<Integer> invoke() {
                return new ArrayList<>();
            }
        });
        this.b = d.a(lazyThreadSafetyMode, new a<ArrayList<Integer>>() { // from class: com.chad.library.adapter.base.provider.BaseItemProvider$longClickViewIds$2
            public final ArrayList<Integer> invoke() {
                return new ArrayList<>();
            }
        });
    }

    public abstract void a(BaseViewHolder baseViewHolder, T t);

    public void b(BaseViewHolder baseViewHolder, T t, List<? extends Object> list) {
        f.f(baseViewHolder, "helper");
        f.f(list, "payloads");
    }

    public final ArrayList<Integer> c() {
        return e();
    }

    public final ArrayList<Integer> d() {
        return g();
    }

    public final ArrayList<Integer> e() {
        return (ArrayList) this.a.getValue();
    }

    @LayoutRes
    public abstract int f();

    public final ArrayList<Integer> g() {
        return (ArrayList) this.b.getValue();
    }

    public void h(BaseViewHolder baseViewHolder, View view, T t, int i) {
        f.f(baseViewHolder, "helper");
        f.f(view, "view");
    }

    public boolean i(BaseViewHolder baseViewHolder, View view, T t, int i) {
        f.f(baseViewHolder, "helper");
        f.f(view, "view");
        return false;
    }

    public void j(BaseViewHolder baseViewHolder, View view, T t, int i) {
        f.f(baseViewHolder, "helper");
        f.f(view, "view");
    }

    public BaseViewHolder k(ViewGroup viewGroup, int i) {
        f.f(viewGroup, "parent");
        return new BaseViewHolder(f.i.a.a.a.j.a.a(viewGroup, f()));
    }

    public boolean l(BaseViewHolder baseViewHolder, View view, T t, int i) {
        f.f(baseViewHolder, "helper");
        f.f(view, "view");
        return false;
    }

    public void m(BaseViewHolder baseViewHolder) {
        f.f(baseViewHolder, "holder");
    }

    public void n(BaseViewHolder baseViewHolder) {
        f.f(baseViewHolder, "holder");
    }

    public void o(BaseViewHolder baseViewHolder, int i) {
        f.f(baseViewHolder, "viewHolder");
    }

    public final void p(Context context) {
        f.f(context, "<set-?>");
    }
}
