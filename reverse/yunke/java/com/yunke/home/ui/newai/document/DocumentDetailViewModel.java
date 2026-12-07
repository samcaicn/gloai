package com.yunke.home.ui.newai.document;
public final class DocumentDetailViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;

    public DocumentDetailViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.newai.document.DocumentDetailViewModel$mRepository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.NewAiRepository a(com.yunke.home.ui.newai.document.DocumentDetailViewModel p0)
    {
        return p0.d();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.newai.document.DocumentDetailViewModel p0)
    {
        return p0.b;
    }

    private final com.yunke.home.data.NewAiRepository d()
    {
        return ((com.yunke.home.data.NewAiRepository) this.a.getValue());
    }

    public final androidx.lifecycle.LiveData c()
    {
        return this.b;
    }

    public final void e(String p10, String p11, int p12, int p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "datasetId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "documentId");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.newai.document.DocumentDetailViewModel$loadMoreChunks$1(this, p10, p11, p13, p12, 0), 3, 0);
        return;
    }

    public final void f(String p10, String p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "datasetId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "documentId");
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.newai.document.DocumentDetailViewModel$refreshChunks$1(this, p10, p11, p12, 0), 3, 0);
        return;
    }
}
