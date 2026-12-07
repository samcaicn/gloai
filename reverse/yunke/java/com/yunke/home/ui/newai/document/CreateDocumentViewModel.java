package com.yunke.home.ui.newai.document;
public final class CreateDocumentViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;

    public CreateDocumentViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.newai.document.CreateDocumentViewModel$mRepository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.NewAiRepository a(com.yunke.home.ui.newai.document.CreateDocumentViewModel p0)
    {
        return p0.e();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.newai.document.CreateDocumentViewModel p0)
    {
        return p0.b;
    }

    private final com.yunke.home.data.NewAiRepository e()
    {
        return ((com.yunke.home.data.NewAiRepository) this.a.getValue());
    }

    public final void c(String p10, String p11, java.util.List p12, String p13, boolean p14, String p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "datasetId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "tags");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "contentType");
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.newai.document.CreateDocumentViewModel$createDocument$1(this, p10, p11, p12, p13, p14, p15, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData d()
    {
        return this.b;
    }
}
