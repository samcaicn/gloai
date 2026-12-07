package com.yunke.home.ui.interactionbank.comment;
public final class ShowCommentViewModel extends androidx.lifecycle.AndroidViewModel {
    public final int a;
    public final com.yunke.home.data.CommentMaterialRepository b;
    public final androidx.lifecycle.MutableLiveData c;

    public ShowCommentViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        super.a = 20;
        super.b = new com.yunke.home.data.CommentMaterialRepository();
        super.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.CommentMaterialRepository a(com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic int b(com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel p0)
    {
        return p0.c;
    }

    public final void d(int p7)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel$delete$1(this, p7, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData e()
    {
        return this.c;
    }

    public final void f(int p9)
    {
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel$getInteractionList$1(this, p9, 0), 3, 0);
        return;
    }

    public final void g(int p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel$rename$1(this, p8, p9, 0), 3, 0);
        return;
    }

    public final void h(String p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel$searchInteractionList$1(this, p9, p10, 0), 3, 0);
        return;
    }
}
