package com.yunke.home.ui.newai.document;
public final class CreateDocumentActivity$Companion {

    private CreateDocumentActivity$Companion()
    {
        return;
    }

    public synthetic CreateDocumentActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final void start(android.content.Context p2, com.yunke.home.model.response.Dataset p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "dataset");
        android.content.Intent v1_2 = new android.content.Intent;
        v1_2(p2, com.yunke.home.ui.newai.document.CreateDocumentActivity);
        v1_2.putExtra("key_dataset", p3);
        p2.startActivity(v1_2);
        return;
    }
}
