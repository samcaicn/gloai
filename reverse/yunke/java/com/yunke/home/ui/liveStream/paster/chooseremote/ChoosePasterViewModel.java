package com.yunke.home.ui.liveStream.paster.chooseremote;
public final class ChoosePasterViewModel extends androidx.lifecycle.ViewModel {
    public com.yunke.api.live.model.PasterPlayMode a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;

    public ChoosePasterViewModel()
    {
        this.a = new com.yunke.api.live.model.PasterPlayMode(0, 0, 3, 0);
        androidx.lifecycle.MutableLiveData v0_3 = new androidx.lifecycle.MutableLiveData();
        this.b = v0_3;
        androidx.lifecycle.MutableLiveData v1_1 = new androidx.lifecycle.MutableLiveData();
        this.c = v1_1;
        Integer v4_1 = new java.util.ArrayList;
        v4_1();
        v0_3.setValue(v4_1);
        v1_1.setValue(Integer.valueOf(0));
        return;
    }

    private final void h()
    {
        this.c.setValue(Integer.valueOf(this.d().size()));
        return;
    }

    public final void a(com.yunke.home.model.vo.ChoosePasterLibraryVO p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "paster");
        java.util.ArrayList v0_3 = ((java.util.List) this.b.getValue());
        if (v0_3 == null) {
            v0_3 = new java.util.ArrayList();
        }
        if (!v0_3.isEmpty()) {
            java.util.Iterator v1_1 = v0_3.iterator();
            while (v1_1.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.model.vo.ChoosePasterLibraryVO) v1_1.next()).getData().getId(), p5.getData().getId())) {
                    return;
                }
            }
        }
        v0_3.add(p5);
        this.b.setValue(v0_3);
        this.h();
        return;
    }

    public final com.yunke.api.live.model.PasterPlayMode b()
    {
        return this.a;
    }

    public final androidx.lifecycle.LiveData c()
    {
        return this.c;
    }

    public final java.util.List d()
    {
        java.util.List v0_3 = ((java.util.List) this.b.getValue());
        if (v0_3 == null) {
            v0_3 = kotlin.collections.o.j();
        }
        return v0_3;
    }

    public final void e(java.util.List p7, com.yunke.api.live.model.PasterPlayMode p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "selectList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "pasterMode");
        java.util.ArrayList v0_3 = new java.util.ArrayList();
        java.util.Iterator v7_1 = p7.iterator();
        int v1 = 0;
        while (v7_1.hasNext()) {
            int v2_1 = (v1 + 1);
            v0_3.add(new com.yunke.home.model.vo.ChoosePasterLibraryVO(1, ((com.yunke.api.live.model.SceneConfig) v7_1.next()), v1));
            v1 = v2_1;
        }
        this.f(v0_3, p8);
        return;
    }

    public final void f(java.util.List p2, com.yunke.api.live.model.PasterPlayMode p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "selectList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "pasterMode");
        this.a = p3;
        this.b.setValue(kotlin.collections.CollectionsKt___CollectionsKt.H0(p2));
        this.h();
        return;
    }

    public final void g(com.yunke.home.model.vo.ChoosePasterLibraryVO p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "paster");
        java.util.ArrayList v0_3 = ((java.util.List) this.b.getValue());
        if (v0_3 == null) {
            v0_3 = new java.util.ArrayList();
        }
        kotlin.collections.t.D(v0_3, new com.yunke.home.ui.liveStream.paster.chooseremote.ChoosePasterViewModel$removePaster$1(p3));
        this.b.setValue(v0_3);
        this.h();
        return;
    }
}
