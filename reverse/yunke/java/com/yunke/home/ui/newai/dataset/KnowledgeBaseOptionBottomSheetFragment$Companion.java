package com.yunke.home.ui.newai.dataset;
public final class KnowledgeBaseOptionBottomSheetFragment$Companion {

    private KnowledgeBaseOptionBottomSheetFragment$Companion()
    {
        return;
    }

    public synthetic KnowledgeBaseOptionBottomSheetFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.home.ui.newai.dataset.KnowledgeBaseOptionBottomSheetFragment newInstance(com.yunke.home.model.response.Dataset p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "dataset");
        com.yunke.home.ui.newai.dataset.KnowledgeBaseOptionBottomSheetFragment v0_1 = new com.yunke.home.ui.newai.dataset.KnowledgeBaseOptionBottomSheetFragment();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putParcelable("dataset", p3);
        v1_1.putInt("position", p4);
        v0_1.setArguments(v1_1);
        return v0_1;
    }
}
