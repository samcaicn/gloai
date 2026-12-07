package com.yunke.helper.ui.tree.viewModel;
public final class TaskTreeHierarchicalViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int f = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private final androidx.lifecycle.MutableLiveData b;
    private final androidx.lifecycle.MutableLiveData c;
    private final java.util.HashMap d;
    private final java.util.Set e;

    static TaskTreeHierarchicalViewModel()
    {
        return;
    }

    public TaskTreeHierarchicalViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        Boolean v0_4 = new androidx.lifecycle.MutableLiveData();
        this.b = v0_4;
        androidx.lifecycle.MutableLiveData v1_1 = new androidx.lifecycle.MutableLiveData();
        this.c = v1_1;
        java.util.HashMap v2_1 = new java.util.HashMap();
        this.d = v2_1;
        this.e = new java.util.LinkedHashSet();
        v0_4.setValue(v2_1);
        v1_1.setValue(Boolean.FALSE);
        return;
    }

    public final void a()
    {
        this.e.clear();
        this.d.clear();
        this.b.setValue(this.d);
        androidx.lifecycle.MutableLiveData v0_1 = ((java.util.List) this.a.getValue());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.iterator();
            while (v0_2.hasNext()) {
                ((com.yunke.common.net.entity.WxzTreeEntity) v0_2.next()).setChecked(0);
            }
        }
        androidx.lifecycle.MutableLiveData v0_3 = this.a;
        v0_3.setValue(v0_3.getValue());
        return;
    }

    public final void b()
    {
        java.util.Iterator v0_2 = ((java.util.List) this.a.getValue());
        if (v0_2 != null) {
            java.util.Iterator v0_3 = v0_2.iterator();
            while (v0_3.hasNext()) {
                com.yunke.common.net.entity.WxzTreeEntity v1_1 = ((com.yunke.common.net.entity.WxzTreeEntity) v0_3.next());
                if ((!v1_1.isDept()) && (this.e.contains(v1_1.getId()))) {
                    this.o(0, v1_1);
                }
            }
        }
        return;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return this.a;
    }

    public final int d()
    {
        java.util.Iterator v0_3 = ((java.util.List) this.a.getValue());
        int v1 = 0;
        if (v0_3 != null) {
            if (!v0_3.isEmpty()) {
                java.util.Iterator v0_1 = v0_3.iterator();
                while (v0_1.hasNext()) {
                    boolean v2_2 = ((com.yunke.common.net.entity.WxzTreeEntity) v0_1.next());
                    if ((!v2_2.isDept()) && (this.e.contains(v2_2.getId()))) {
                        v1++;
                        if (v1 < 0) {
                            kotlin.collections.CollectionsKt.throwCountOverflow();
                        }
                    }
                }
            } else {
                return 0;
            }
        }
        return v1;
    }

    public final int e()
    {
        java.util.Iterator v0_3 = ((java.util.List) this.a.getValue());
        int v1 = 0;
        if (v0_3 != null) {
            if (!v0_3.isEmpty()) {
                java.util.Iterator v0_1 = v0_3.iterator();
                while (v0_1.hasNext()) {
                    if (!((com.yunke.common.net.entity.WxzTreeEntity) v0_1.next()).isDept()) {
                        v1++;
                        if (v1 < 0) {
                            kotlin.collections.CollectionsKt.throwCountOverflow();
                        }
                    }
                }
            } else {
                return 0;
            }
        }
        return v1;
    }

    public final int f()
    {
        return this.e.size();
    }

    public final androidx.lifecycle.MutableLiveData g()
    {
        return this.b;
    }

    public final java.util.List h()
    {
        java.util.List v0_1 = this.d.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "selectedMap.values");
        return kotlin.collections.CollectionsKt.toList(v0_1);
    }

    public final boolean i()
    {
        int v0_0 = this.e();
        int v1 = this.d();
        if ((v0_0 <= 0) || (v0_0 != v1)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final androidx.lifecycle.MutableLiveData j()
    {
        return this.c;
    }

    public final boolean k(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        return this.e.contains(p2);
    }

    public final void l()
    {
        java.util.Iterator v0_2 = ((java.util.List) this.a.getValue());
        if (v0_2 != null) {
            java.util.Iterator v0_3 = v0_2.iterator();
            while (v0_3.hasNext()) {
                com.yunke.common.net.entity.WxzTreeEntity v1_1 = ((com.yunke.common.net.entity.WxzTreeEntity) v0_3.next());
                if (!v1_1.isDept()) {
                    this.o(1, v1_1);
                }
            }
        }
        return;
    }

    public final void m(java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "data");
        androidx.lifecycle.MutableLiveData v0_1 = p5.iterator();
        while (v0_1.hasNext()) {
            com.yunke.common.net.entity.WxzTreeEntity v1_1 = ((com.yunke.common.net.entity.WxzTreeEntity) v0_1.next());
            v1_1.setChecked(this.e.contains(v1_1.getId()));
        }
        this.a.setValue(p5);
        return;
    }

    public final void n(boolean p2)
    {
        this.c.setValue(Boolean.valueOf(p2));
        return;
    }

    public final void o(boolean p3, com.yunke.common.net.entity.WxzTreeEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "entity");
        if (p3 == null) {
            this.e.remove(p4.getId());
            this.d.remove(p4.getId());
        } else {
            if (!this.e.contains(p4.getId())) {
                androidx.lifecycle.MutableLiveData v3_3 = this.e;
                java.util.HashMap v0_2 = p4.getId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "entity.id");
                v3_3.add(v0_2);
                androidx.lifecycle.MutableLiveData v3_5 = new com.yunke.common.net.entity.WxzTreeEntity();
                v3_5.setId(p4.getId());
                v3_5.setPid(p4.getPid());
                v3_5.setName(p4.getName());
                v3_5.setDept(p4.isDept());
                v3_5.setHeadUrl(p4.getHeadUrl());
                v3_5.setRelatedId(p4.getRelatedId());
                v3_5.setChecked(1);
                java.util.HashMap v0_10 = this.d;
                java.util.HashMap v4_1 = p4.getId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "entity.id");
                v0_10.put(v4_1, v3_5);
            }
        }
        this.b.setValue(this.d);
        return;
    }

    public final void p(boolean p3, com.yunke.common.net.entity.WxzTreeEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "entity");
        if (p3 == null) {
            this.e.remove(p4.getId());
            this.d.remove(p4.getId());
            return;
        } else {
            if (!this.e.contains(p4.getId())) {
                com.yunke.common.net.entity.WxzTreeEntity v3_3 = this.e;
                java.util.HashMap v0_2 = p4.getId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "entity.id");
                v3_3.add(v0_2);
                com.yunke.common.net.entity.WxzTreeEntity v3_5 = new com.yunke.common.net.entity.WxzTreeEntity();
                v3_5.setId(p4.getId());
                v3_5.setPid(p4.getPid());
                v3_5.setName(p4.getName());
                v3_5.setDept(p4.isDept());
                v3_5.setHeadUrl(p4.getHeadUrl());
                v3_5.setRelatedId(p4.getRelatedId());
                v3_5.setChecked(1);
                java.util.HashMap v0_10 = this.d;
                String v4_1 = p4.getId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "entity.id");
                v0_10.put(v4_1, v3_5);
            }
            return;
        }
    }
}
