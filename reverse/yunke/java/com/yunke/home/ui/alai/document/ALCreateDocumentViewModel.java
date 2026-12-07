package com.yunke.home.ui.alai.document;
public final class ALCreateDocumentViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;

    public ALCreateDocumentViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.alai.document.ALCreateDocumentViewModel$repository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.ALRepository a(com.yunke.home.ui.alai.document.ALCreateDocumentViewModel p0)
    {
        return p0.e();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.alai.document.ALCreateDocumentViewModel p0)
    {
        return p0.b;
    }

    private final com.yunke.home.data.ALRepository e()
    {
        return ((com.yunke.home.data.ALRepository) this.a.getValue());
    }

    public final void c(String p11, String p12, String p13, String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "datasetId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "contentType");
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.alai.document.ALCreateDocumentViewModel$createDocument$1(this, p11, p12, p13, p14, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData d()
    {
        return this.b;
    }
}
