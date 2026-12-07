package com.yunke.home.ui.newai.dataset;
public final class DocumentOptionBottomSheetFragment$Companion {

    private DocumentOptionBottomSheetFragment$Companion()
    {
        return;
    }

    public synthetic DocumentOptionBottomSheetFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.home.ui.newai.dataset.DocumentOptionBottomSheetFragment newInstance(com.yunke.home.model.response.Document p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "doc");
        com.yunke.home.ui.newai.dataset.DocumentOptionBottomSheetFragment v2_1 = new com.yunke.home.ui.newai.dataset.DocumentOptionBottomSheetFragment;
        v2_1();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putParcelable("document", p3);
        v2_1.setArguments(v0_1);
        return v2_1;
    }
}
