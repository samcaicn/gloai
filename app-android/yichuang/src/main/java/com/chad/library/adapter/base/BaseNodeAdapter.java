package com.chad.library.adapter.base;

import androidx.recyclerview.widget.DiffUtil;
import f.i.a.a.a.f.c.a;
import f.i.a.a.a.f.c.b;
import f.i.a.a.a.f.c.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import l.i.i;
import l.m.b.d;
import l.m.b.f;

/* compiled from: BaseNodeAdapter.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class BaseNodeAdapter extends BaseProviderMultiAdapter<b> {
    public final HashSet<Integer> b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BaseNodeAdapter() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chad.library.adapter.base.BaseNodeAdapter.<init>():void");
    }

    public /* synthetic */ BaseNodeAdapter(List list, int i, d dVar) {
        this((i & 1) != 0 ? null : list);
    }

    public static /* synthetic */ List k(BaseNodeAdapter baseNodeAdapter, Collection collection, Boolean bool, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                bool = null;
            }
            return baseNodeAdapter.j(collection, bool);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: flatData");
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void addData(int i, b bVar) {
        f.f(bVar, "data");
        addData(i, (Collection<? extends b>) i.c(new b[]{bVar}));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void addData(b bVar) {
        f.f(bVar, "data");
        addData((Collection<? extends b>) i.c(new b[]{bVar}));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public boolean isFixedViewType(int i) {
        return super.isFixedViewType(i) || this.b.contains(Integer.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<b> j(Collection<? extends b> collection, Boolean bool) {
        b a;
        ArrayList arrayList = new ArrayList();
        for (b bVar : collection) {
            arrayList.add(bVar);
            if (bVar instanceof a) {
                if (f.a(bool, Boolean.TRUE) || ((a) bVar).b()) {
                    List<b> a2 = bVar.a();
                    if (!(a2 == null || a2.isEmpty())) {
                        arrayList.addAll(j(a2, bool));
                    }
                }
                if (bool != null) {
                    ((a) bVar).c(bool.booleanValue());
                }
            } else {
                List<b> a3 = bVar.a();
                if (!(a3 == null || a3.isEmpty())) {
                    arrayList.addAll(j(a3, bool));
                }
            }
            if ((bVar instanceof c) && (a = ((c) bVar).a()) != null) {
                arrayList.add(a);
            }
        }
        return arrayList;
    }

    public final int l(int i) {
        if (i >= getData().size()) {
            return 0;
        }
        b bVar = getData().get(i);
        List<b> a = bVar.a();
        if (a == null || a.isEmpty()) {
            return 0;
        }
        if (bVar instanceof a) {
            if (!((a) bVar).b()) {
                return 0;
            }
            List<b> a2 = bVar.a();
            if (a2 != null) {
                List k = k(this, a2, null, 2, null);
                getData().removeAll(k);
                return k.size();
            }
            f.k();
            throw null;
        }
        List<b> a3 = bVar.a();
        if (a3 != null) {
            List k2 = k(this, a3, null, 2, null);
            getData().removeAll(k2);
            return k2.size();
        }
        f.k();
        throw null;
    }

    public final int m(int i) {
        if (i >= getData().size()) {
            return 0;
        }
        int l = l(i);
        getData().remove(i);
        int i2 = l + 1;
        Object obj = (b) getData().get(i);
        if (!(obj instanceof c) || ((c) obj).a() == null) {
            return i2;
        }
        getData().remove(i);
        return i2 + 1;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void setData(int i, b bVar) {
        f.f(bVar, "data");
        int m = m(i);
        List k = k(this, i.c(new b[]{bVar}), null, 2, null);
        getData().addAll(i, k);
        if (m == k.size()) {
            notifyItemRangeChanged(i + getHeaderLayoutCount(), m);
        } else {
            notifyItemRangeRemoved(getHeaderLayoutCount() + i, m);
            notifyItemRangeInserted(i + getHeaderLayoutCount(), k.size());
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void removeAt(int i) {
        notifyItemRangeRemoved(i + getHeaderLayoutCount(), m(i));
        compatibilityDataSizeChanged(0);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void setDiffNewData(List<b> list) {
        if (hasEmptyView()) {
            setNewInstance(list);
            return;
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        super.setDiffNewData(k(this, list, null, 2, null));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void setList(Collection<? extends b> collection) {
        if (collection == null) {
            collection = new ArrayList<>();
        }
        super.setList(k(this, collection, null, 2, null));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void setNewInstance(List<b> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        super.setNewInstance(k(this, list, null, 2, null));
    }

    public BaseNodeAdapter(List<b> list) {
        super(null);
        this.b = new HashSet<>();
        if (list == null || list.isEmpty()) {
            return;
        }
        getData().addAll(k(this, list, null, 2, null));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void addData(int i, Collection<? extends b> collection) {
        f.f(collection, "newData");
        super.addData(i, (Collection) k(this, collection, null, 2, null));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void setDiffNewData(DiffUtil.DiffResult diffResult, List<b> list) {
        f.f(diffResult, "diffResult");
        f.f(list, "list");
        if (hasEmptyView()) {
            setNewInstance(list);
        } else {
            super.setDiffNewData(diffResult, k(this, list, null, 2, null));
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void addData(Collection<? extends b> collection) {
        f.f(collection, "newData");
        super.addData((Collection) k(this, collection, null, 2, null));
    }
}
