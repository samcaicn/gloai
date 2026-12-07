package com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel;
public final class ScriptLibraryFragmentViewModel$getScriptList$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryFragmentViewModel a;

    ScriptLibraryFragmentViewModel$getScriptList$1(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryFragmentViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p2)
    {
        super.onError(p2);
        this.a.f().setError("加载异常");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        this.a.f().setError("网络异常");
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p3)
    {
        if ((p3 == null) || ((p3.getData() == null) || (((com.yunke.entity.YunkePageListCountEntity) p3.getData()).getPageList() == null))) {
            com.yunke.util.LogUtils.a.c("----术库--null-----");
            this.a.f().setValue(new java.util.ArrayList());
            return;
        } else {
            if (this.a.c() != -4) {
                this.a.c();
            }
            java.util.ArrayList v0_9 = ((com.yunke.entity.YunkePageListCountEntity) p3.getData()).getPageList();
            if (v0_9.size() != ((com.yunke.entity.YunkePageListCountEntity) p3.getData()).getPageList().size()) {
                com.yunke.util.LogUtils.a.c("----部分项不满足条件");
            }
            this.a.f().setValue(new java.util.ArrayList(v0_9));
            com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryFragmentViewModel v3_11 = this.a;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "list");
            com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryFragmentViewModel.a(v3_11, v0_9);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
