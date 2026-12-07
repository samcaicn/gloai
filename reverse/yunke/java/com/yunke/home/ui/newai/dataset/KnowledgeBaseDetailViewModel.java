package com.yunke.home.ui.newai.dataset;
public final class KnowledgeBaseDetailViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;

    public KnowledgeBaseDetailViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel$mRepository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.NewAiRepository a(com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel p0)
    {
        return p0.h();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel p0)
    {
        return p0.b;
    }

    private final com.yunke.home.data.NewAiRepository h()
    {
        return ((com.yunke.home.data.NewAiRepository) this.a.getValue());
    }

    public final void e(com.yunke.home.model.response.Document p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "document");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "datasetId");
        this.d.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel$deleteDocument$1(this, p9, p10, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData f()
    {
        return this.d;
    }

    public final androidx.lifecycle.LiveData g()
    {
        return this.b;
    }

    public final void i(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "datasetId");
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel$refreshDocumentList$1(this, p9, 0), 3, 0);
        return;
    }
}
