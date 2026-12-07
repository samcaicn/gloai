package com.yunke.home.ui.liveStream.video;
public final class ChooseViewModel extends androidx.lifecycle.ViewModel {
    public boolean a;
    public int b;
    public java.util.HashMap c;
    public java.util.List d;
    public final androidx.lifecycle.MutableLiveData e;

    public ChooseViewModel()
    {
        this.a = 1;
        this.d = new java.util.ArrayList();
        this.e = new androidx.lifecycle.MutableLiveData();
        return;
    }

    private final void h()
    {
        this.a = 1;
        return;
    }

    public final boolean a()
    {
        return this.a;
    }

    public final androidx.lifecycle.LiveData b()
    {
        return this.e;
    }

    public final java.util.HashMap c()
    {
        return this.c;
    }

    public final int d()
    {
        return this.b;
    }

    public final java.util.List e()
    {
        return this.d;
    }

    public final void f(java.util.List p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "list");
        this.d.clear();
        androidx.lifecycle.MutableLiveData v11_1 = p11.iterator();
        while (v11_1.hasNext()) {
            this.d.add(new com.yunke.home.model.vo.ChooseVideoLibraryVO(0, ((com.yunke.home.model.response.VideoLibrary) v11_1.next()), 0, 0, 0, 0, 61, 0));
        }
        this.e.setValue(this.d);
        return;
    }

    public final void g(java.util.List p10, int p11, java.util.HashMap p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "list");
        this.d.clear();
        this.c = p12;
        this.b = p11;
        androidx.lifecycle.MutableLiveData v10_2 = p10.iterator();
        while (v10_2.hasNext()) {
            this.d.add(new com.yunke.home.model.vo.ChooseVideoLibraryVO(0, ((com.yunke.home.model.response.VideoLibrary) v10_2.next()), 0, 0, 0, 0, 61, 0));
        }
        this.e.setValue(this.d);
        return;
    }

    public final void i(int p5, java.util.List p6, java.util.List p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "showList");
        String v0_1 = timber.log.Timber.a;
        String v1_7 = new StringBuilder();
        v1_7.append("playMode:");
        v1_7.append(p5);
        String v3_0 = new Object[0];
        v0_1.a(v1_7.toString(), v3_0);
        String v1_1 = new StringBuilder();
        v1_1.append("showList:");
        v1_1.append(p6);
        String v3_2 = new Object[0];
        v0_1.a(v1_1.toString(), v3_2);
        String v1_4 = new StringBuilder();
        v1_4.append("keywordVideoList:");
        v1_4.append(p7);
        Object[] v2_1 = new Object[0];
        v0_1.a(v1_4.toString(), v2_1);
        this.b = p5;
        if ((p5 == null) || (p5 == 1)) {
            this.d = kotlin.collections.CollectionsKt___CollectionsKt.H0(p6);
        } else {
            if (p5 == 2) {
                if ((p7 != null) && (!p7.isEmpty())) {
                    this.d.clear();
                    this.c = new java.util.HashMap();
                    java.util.Iterator v5_6 = p7.iterator();
                    while (v5_6.hasNext()) {
                        java.util.List v6_4 = ((com.yunke.home.model.vo.LocalVideoKeywordVO) v5_6.next());
                        this.d.add(v6_4.getVideoLibrary());
                        java.util.HashMap v7_2 = this.c;
                        if (v7_2 != null) {
                            v7_2.put(v6_4.getVideoLibrary().getVideo().getId(), v6_4.getKeywords());
                        }
                    }
                } else {
                    this.d.clear();
                    this.c = 0;
                }
            }
        }
        this.e.setValue(this.d);
        return;
    }

    public final void j(boolean p1)
    {
        this.a = p1;
        return;
    }

    public final void k(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.d = p2;
        return;
    }

    public final void l(com.yunke.home.model.vo.ChooseVideoLibraryVO p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "videoLibrary");
        this.h();
        if (p3 == null) {
            if ((((java.util.List) this.e.getValue()) != null) && (this.d.remove(p2))) {
                this.e.setValue(this.d);
            }
            return;
        } else {
            this.d.add(p2);
            this.e.setValue(this.d);
            return;
        }
    }
}
