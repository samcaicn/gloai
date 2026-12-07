package com.yunke.home.ui.newai.model;
public final class NewAiModelChooseViewModel extends androidx.lifecycle.ViewModel {
    private final androidx.lifecycle.MutableLiveData modelList;
    private final com.yunke.home.data.NewAiRepository repository;

    public NewAiModelChooseViewModel()
    {
        this.repository = new com.yunke.home.data.NewAiRepository();
        this.modelList = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.NewAiRepository access$getRepository$p(com.yunke.home.ui.newai.model.NewAiModelChooseViewModel p0)
    {
        return p0.repository;
    }

    public static synthetic void loadModels$default(com.yunke.home.ui.newai.model.NewAiModelChooseViewModel p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = "agent";
        }
        p0.loadModels(p1);
        return;
    }

    public final androidx.lifecycle.MutableLiveData getModelList()
    {
        return this.modelList;
    }

    public final void loadModels(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "modelType");
        this.modelList.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.newai.model.NewAiModelChooseViewModel$loadModels$1(this, 0), 3, 0);
        return;
    }
}
