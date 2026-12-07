package com.yunke.home.ui.liveStream.bgmusic;
public final class ChooseViewModel extends androidx.lifecycle.ViewModel {
    public boolean a;
    public java.util.List b;
    public final androidx.lifecycle.MutableLiveData c;

    public ChooseViewModel()
    {
        this.a = 1;
        this.b = new java.util.ArrayList();
        this.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    private final void e()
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
        return this.c;
    }

    public final java.util.List c()
    {
        return this.b;
    }

    public final void d(java.util.List p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "list");
        this.b.clear();
        androidx.lifecycle.MutableLiveData v11_1 = p11.iterator();
        while (v11_1.hasNext()) {
            this.b.add(new com.yunke.home.model.vo.ChooseAudioLibraryVO(0, ((com.yunke.home.model.response.AudioLibrary) v11_1.next()), 0, 0, 0, 0, 61, 0));
        }
        this.c.setValue(this.b);
        return;
    }

    public final void f(boolean p1)
    {
        this.a = p1;
        return;
    }

    public final void g(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public final void h(com.yunke.home.model.vo.ChooseAudioLibraryVO p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "videoLibrary");
        this.e();
        if (p3 == null) {
            if ((((java.util.List) this.c.getValue()) != null) && (this.b.remove(p2))) {
                this.c.setValue(this.b);
            }
            return;
        } else {
            this.b.add(p2);
            this.c.setValue(this.b);
            return;
        }
    }
}
