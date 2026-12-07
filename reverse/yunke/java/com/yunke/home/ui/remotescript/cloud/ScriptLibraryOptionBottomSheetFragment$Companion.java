package com.yunke.home.ui.remotescript.cloud;
public final class ScriptLibraryOptionBottomSheetFragment$Companion {

    private ScriptLibraryOptionBottomSheetFragment$Companion()
    {
        return;
    }

    public synthetic ScriptLibraryOptionBottomSheetFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.home.ui.remotescript.cloud.ScriptLibraryOptionBottomSheetFragment newInstance(com.yunke.home.model.response.ScriptLibrary p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "script");
        com.yunke.home.ui.remotescript.cloud.ScriptLibraryOptionBottomSheetFragment v0_1 = new com.yunke.home.ui.remotescript.cloud.ScriptLibraryOptionBottomSheetFragment();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putParcelable("script", p3);
        v0_1.setArguments(v1_1);
        return v0_1;
    }
}
