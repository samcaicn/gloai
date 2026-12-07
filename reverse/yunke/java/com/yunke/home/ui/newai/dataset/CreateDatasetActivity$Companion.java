package com.yunke.home.ui.newai.dataset;
public final class CreateDatasetActivity$Companion {

    private CreateDatasetActivity$Companion()
    {
        return;
    }

    public synthetic CreateDatasetActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final void startCreate(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.home.ui.newai.dataset.CreateDatasetActivity);
        p2.startActivity(v1_1);
        return;
    }

    public final void startEdit(android.content.Context p2, com.yunke.home.model.response.Dataset p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "dataset");
        android.content.Intent v1_2 = new android.content.Intent;
        v1_2(p2, com.yunke.home.ui.newai.dataset.CreateDatasetActivity);
        v1_2.putExtra("key_dataset", p3);
        p2.startActivity(v1_2);
        return;
    }
}
