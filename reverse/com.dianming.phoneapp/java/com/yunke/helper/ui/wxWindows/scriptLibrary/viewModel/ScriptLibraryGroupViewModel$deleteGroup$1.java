package com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel;
public final class ScriptLibraryGroupViewModel$deleteGroup$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryGroupViewModel a;
    final synthetic int b;

    ScriptLibraryGroupViewModel$deleteGroup$1(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryGroupViewModel p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p1)
    {
        super.onError(p1);
        com.yunke.helper.util.f.a("删除失败");
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        this.a.b().setValue(Integer.valueOf(this.b));
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.helper.util.f.a("网络异常");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
