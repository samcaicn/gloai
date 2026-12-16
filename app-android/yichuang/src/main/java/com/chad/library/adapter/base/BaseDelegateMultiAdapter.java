package com.chad.library.adapter.base;

import android.view.ViewGroup;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import f.i.a.a.a.d.a;
import java.util.List;
import l.m.b.d;
import l.m.b.f;

/* compiled from: BaseDelegateMultiAdapter.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class BaseDelegateMultiAdapter<T, VH extends BaseViewHolder> extends BaseQuickAdapter<T, VH> {
    public a<T> a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BaseDelegateMultiAdapter() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chad.library.adapter.base.BaseDelegateMultiAdapter.<init>():void");
    }

    public /* synthetic */ BaseDelegateMultiAdapter(List list, int i, d dVar) {
        this((i & 1) != 0 ? null : list);
    }

    public final a<T> a() {
        return this.a;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public int getDefItemViewType(int i) {
        a<T> a = a();
        if (a != null) {
            return a.a(getData(), i);
        }
        throw new IllegalStateException("Please use setMultiTypeDelegate first!".toString());
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public VH onCreateDefViewHolder(ViewGroup viewGroup, int i) {
        f.f(viewGroup, "parent");
        a<T> a = a();
        if (a == null) {
            throw new IllegalStateException("Please use setMultiTypeDelegate first!".toString());
        }
        a.b(i);
        throw null;
    }

    public BaseDelegateMultiAdapter(List<T> list) {
        super(0, list);
    }
}
