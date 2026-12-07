package com.yunke.aioutbound.view.knowledge;
public final class CompanyKnowledgeViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;

    public CompanyKnowledgeViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static void b(com.yunke.aioutbound.view.knowledge.CompanyKnowledgeViewModel p6)
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(p6), kotlinx.coroutines.Dispatchers.getIO(), 0, new hj0(1, p6, 0), 2, 0);
        return;
    }

    public final void loadData(android.content.Context p1)
    {
        p1.getClass();
        super.loadData(p1);
        com.yunke.aioutbound.view.knowledge.CompanyKnowledgeViewModel.b(this);
        return;
    }

    public final void loadMoreData()
    {
        super.loadMoreData();
        com.yunke.aioutbound.view.knowledge.CompanyKnowledgeViewModel.b(this);
        return;
    }
}
