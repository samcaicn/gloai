package com.yunke.home.ui.liveStream.audio.cloud;
public final class CloudAudioChooseViewModel extends androidx.lifecycle.ViewModel {
    public boolean a;
    public java.util.List b;
    public final androidx.lifecycle.MutableLiveData c;

    public CloudAudioChooseViewModel()
    {
        this.a = 1;
        this.b = new java.util.ArrayList();
        this.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void a(com.yunke.home.model.response.AudioLibrary p2)
    {
        int v0_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "audioLibrary");
        int v0_4 = ((com.yunke.home.model.response.AudioLibrary) kotlin.collections.CollectionsKt___CollectionsKt.n0(this.b));
        if (v0_4 == 0) {
            v0_5 = 0;
        } else {
            v0_5 = v0_4.getOrder();
        }
        p2.setOrder((v0_5 + 1));
        this.b.add(p2);
        return;
    }

    public final void b(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        java.util.Iterator v2_1 = p2.iterator();
        while (v2_1.hasNext()) {
            this.a(((com.yunke.home.model.response.AudioLibrary) v2_1.next()));
        }
        return;
    }

    public final boolean c()
    {
        return this.a;
    }

    public final java.util.List d()
    {
        return this.b;
    }

    public final void e(java.util.List p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        this.b.clear();
        this.a = p3;
        androidx.lifecycle.MutableLiveData v2_2 = p2.iterator();
        while (v2_2.hasNext()) {
            this.a(((com.yunke.home.model.response.AudioLibrary) v2_2.next()));
        }
        this.c.setValue(this.b);
        return;
    }

    public final void f(java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "list");
        java.util.Iterator v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            this.b.remove(((com.yunke.home.model.response.AudioLibrary) v3_1.next()));
        }
        return;
    }

    public final void g(boolean p1)
    {
        this.a = p1;
        return;
    }

    public final void h(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }
}
