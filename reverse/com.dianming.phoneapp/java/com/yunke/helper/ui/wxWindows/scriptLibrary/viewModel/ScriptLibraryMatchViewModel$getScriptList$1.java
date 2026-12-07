package com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel;
public final class ScriptLibraryMatchViewModel$getScriptList$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryMatchViewModel a;

    ScriptLibraryMatchViewModel$getScriptList$1(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryMatchViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p2)
    {
        super.onError(p2);
        this.a.i().setError("加载异常");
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
        this.a.i().setError("网络异常");
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p5)
    {
        kotlin.Unit v5_1;
        if (p5 == null) {
            v5_1 = 0;
        } else {
            kotlin.Unit v5_5 = ((com.yunke.entity.YunkePageListCountEntity) p5.getData());
            if (v5_5 == null) {
            } else {
                kotlin.Unit v5_6 = v5_5.getPageList();
                if (v5_6 == null) {
                } else {
                    com.yunke.helper.utils.MutableLiveDataStatus v0_3 = this.a;
                    String v1_0 = v5_6.iterator();
                    while (v1_0.hasNext()) {
                        ((com.yunke.common.net.entity.ScriptLibraryEntity) v1_0.next()).setWindow(1);
                    }
                    v0_3.i().setValue(v5_6);
                    v5_1 = kotlin.Unit.INSTANCE;
                }
            }
        }
        if (v5_1 == null) {
            kotlin.Unit v5_3 = this.a;
            com.yunke.util.LogUtils.a.c("----术库--null-----");
            v5_3.i().setError("数据为空");
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
