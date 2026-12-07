package com.yunke.helper.ui.newMain.material;
public final class MaterialLibraryActivity$Companion {

    private MaterialLibraryActivity$Companion()
    {
        return;
    }

    public synthetic MaterialLibraryActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.newMain.material.MaterialLibraryActivity$Companion p0, android.content.Context p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.a(p1, p2);
        return;
    }

    public final void a(android.content.Context p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        p3.startActivity(new android.content.Intent(p3, com.yunke.helper.ui.newMain.material.MaterialLibraryActivity).putExtra("extra_chat_direct_send", p4));
        return;
    }
}
