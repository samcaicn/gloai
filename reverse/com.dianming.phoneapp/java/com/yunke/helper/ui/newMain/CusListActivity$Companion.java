package com.yunke.helper.ui.newMain;
public final class CusListActivity$Companion {

    private CusListActivity$Companion()
    {
        return;
    }

    public synthetic CusListActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final void a(android.content.Context p3, com.yunke.helper.ui.newMain.model.CusListType p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "type");
        p3.startActivity(new android.content.Intent(p3, com.yunke.helper.ui.newMain.CusListActivity).putExtra("cus_list_type", p4.name()));
        return;
    }
}
