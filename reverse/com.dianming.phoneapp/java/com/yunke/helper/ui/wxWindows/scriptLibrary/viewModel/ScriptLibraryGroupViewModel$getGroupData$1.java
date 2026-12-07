package com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel;
public final class ScriptLibraryGroupViewModel$getGroupData$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryGroupViewModel a;

    ScriptLibraryGroupViewModel$getGroupData$1(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryGroupViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p2)
    {
        if ((p2 != null) && ((p2.getData() != null) && (((com.yunke.entity.YunkePageListCountEntity) p2.getData()).getPageList() != null))) {
            this.a.e().setValue(((com.yunke.entity.YunkePageListCountEntity) p2.getData()).getPageList());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
