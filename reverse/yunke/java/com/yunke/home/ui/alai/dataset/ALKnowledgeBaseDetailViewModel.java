package com.yunke.home.ui.alai.dataset;
public final class ALKnowledgeBaseDetailViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;

    public ALKnowledgeBaseDetailViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailViewModel$repository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.ALRepository a(com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailViewModel p0)
    {
        return p0.g();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailViewModel p0)
    {
        return p0.b;
    }

    private final com.yunke.home.data.ALRepository g()
    {
        return ((com.yunke.home.data.ALRepository) this.a.getValue());
    }

    public final void d(com.yunke.home.model.response.Document p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "document");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "datasetId");
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailViewModel$deleteDocument$1(this, p9, p10, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData e()
    {
        return this.c;
    }

    public final androidx.lifecycle.LiveData f()
    {
        return this.b;
    }

    public final void h(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "datasetId");
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailViewModel$refreshDocumentList$1(this, p9, 0), 3, 0);
        return;
    }
}
