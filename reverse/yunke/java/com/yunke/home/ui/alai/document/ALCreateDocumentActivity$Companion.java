package com.yunke.home.ui.alai.document;
public final class ALCreateDocumentActivity$Companion {

    private ALCreateDocumentActivity$Companion()
    {
        return;
    }

    public synthetic ALCreateDocumentActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final void start(android.content.Context p2, com.yunke.home.model.response.Dataset p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "dataset");
        android.content.Intent v1_2 = new android.content.Intent;
        v1_2(p2, com.yunke.home.ui.alai.document.ALCreateDocumentActivity);
        v1_2.putExtra("key_dataset", p3);
        p2.startActivity(v1_2);
        return;
    }
}
