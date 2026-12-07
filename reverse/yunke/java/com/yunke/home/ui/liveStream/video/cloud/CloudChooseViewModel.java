package com.yunke.home.ui.liveStream.video.cloud;
public final class CloudChooseViewModel extends androidx.lifecycle.ViewModel {
    public int a;
    public java.util.HashMap b;
    public java.util.List c;
    public final androidx.lifecycle.MutableLiveData d;

    public CloudChooseViewModel()
    {
        this.c = new java.util.ArrayList();
        this.d = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final boolean a(java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "list");
        java.util.Iterator v3_1 = p3.iterator();
        int v0_1 = 0;
        while (v3_1.hasNext()) {
            if (this.b(((com.yunke.home.model.response.VideoLibrary) v3_1.next()))) {
                v0_1 = 1;
            }
        }
        return v0_1;
    }

    public final boolean b(com.yunke.home.model.response.VideoLibrary p3)
    {
        int v1_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "videoLibrary");
        boolean v0_2 = this.c.contains(p3);
        int v1_4 = ((com.yunke.home.model.response.VideoLibrary) kotlin.collections.CollectionsKt___CollectionsKt.n0(this.c));
        if (v1_4 == 0) {
            v1_0 = 0;
        } else {
            v1_0 = v1_4.getOrder();
        }
        p3.setOrder((v1_0 + 1));
        this.c.add(p3);
        return v0_2;
    }

    public final java.util.HashMap c()
    {
        return this.b;
    }

    public final int d()
    {
        return this.a;
    }

    public final java.util.List e()
    {
        return this.c;
    }

    public final void f(java.util.List p2, int p3, java.util.HashMap p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        this.c.clear();
        this.b = p4;
        this.a = p3;
        androidx.lifecycle.MutableLiveData v2_2 = p2.iterator();
        while (v2_2.hasNext()) {
            this.b(((com.yunke.home.model.response.VideoLibrary) v2_2.next()));
        }
        this.d.setValue(this.c);
        return;
    }

    public final void g(com.yunke.home.model.response.VideoLibrary p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "videoLibrary");
        this.c.remove(p2);
        return;
    }

    public final void h(int p5, java.util.List p6, java.util.List p7)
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
        this.a = p5;
        if ((p5 == null) || (p5 == 1)) {
            this.c = kotlin.collections.CollectionsKt___CollectionsKt.H0(p6);
            return;
        } else {
            if (p5 == 2) {
                if ((p7 != null) && (!p7.isEmpty())) {
                    this.c.clear();
                    this.b = new java.util.HashMap();
                    java.util.Iterator v5_6 = p7.iterator();
                    while (v5_6.hasNext()) {
                        java.util.List v6_4 = ((com.yunke.home.model.vo.VideoKeywordVO) v5_6.next());
                        this.c.add(v6_4.getVideoLibrary());
                        java.util.HashMap v7_2 = this.b;
                        if (v7_2 != null) {
                            v7_2.put(v6_4.getVideoLibrary().getId(), v6_4.getKeywords());
                        }
                    }
                } else {
                    this.c.clear();
                    this.b = 0;
                    return;
                }
            }
            return;
        }
    }
}
