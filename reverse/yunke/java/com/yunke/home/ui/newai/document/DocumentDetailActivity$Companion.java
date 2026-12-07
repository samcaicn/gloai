package com.yunke.home.ui.newai.document;
public final class DocumentDetailActivity$Companion {

    private DocumentDetailActivity$Companion()
    {
        return;
    }

    public synthetic DocumentDetailActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final void start(android.content.Context p2, com.yunke.home.model.response.Document p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "document");
        android.content.Intent v1_2 = new android.content.Intent;
        v1_2(p2, com.yunke.home.ui.newai.document.DocumentDetailActivity);
        v1_2.putExtra("key_document", p3);
        p2.startActivity(v1_2);
        return;
    }
}
