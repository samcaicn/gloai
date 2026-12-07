package com.yunke.aioutbound.view.task.create.preciseclue;
public final class DistrictSelectAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final boolean a;
    public final java.util.LinkedHashSet b;

    public DistrictSelectAdapter()
    {
        this(0, 1, 0);
        return;
    }

    public DistrictSelectAdapter(boolean p1)
    {
        this.a = p1;
        this.b = new java.util.LinkedHashSet();
        return;
    }

    public synthetic DistrictSelectAdapter(boolean p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static final boolean f(com.yunke.aioutbound.view.task.create.preciseclue.DistrictSelectAdapter p6)
    {
        java.util.Set v0_3 = ((Iterable) p6.getList());
        boolean v1_2 = new java.util.ArrayList();
        java.util.Set v0_5 = v0_3.iterator();
        while (v0_5.hasNext()) {
            int v2_2 = v0_5.next();
            if ((v2_2 instanceof z51)) {
                v1_2.add(v2_2);
            }
        }
        java.util.Set v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_2));
        int v2_1 = v1_2.size();
        int v4 = 0;
        while (v4 < v2_1) {
            String v5_0 = v1_2.get(v4);
            v4++;
            v0_2.add(((z51) v5_0).a.a);
        }
        java.util.Set v0_4 = kotlin.collections.CollectionsKt.toSet(v0_2);
        if ((v0_4.isEmpty()) || (!p6.b.containsAll(v0_4))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.aioutbound.databinding.ItemDistrictSelectBinding v3_1 = com.yunke.aioutbound.databinding.ItemDistrictSelectBinding.inflate(this.getLayoutInflater(p3), p3, 0);
        v3_1.getClass();
        return new com.yunke.aioutbound.view.task.create.preciseclue.DistrictSelectAdapter$ViewHolder(this, v3_1);
    }
}
