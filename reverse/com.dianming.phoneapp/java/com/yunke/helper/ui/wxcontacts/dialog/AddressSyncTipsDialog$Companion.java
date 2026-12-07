package com.yunke.helper.ui.wxcontacts.dialog;
public final class AddressSyncTipsDialog$Companion {

    private AddressSyncTipsDialog$Companion()
    {
        return;
    }

    public synthetic AddressSyncTipsDialog$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic com.yunke.helper.ui.wxcontacts.dialog.AddressSyncTipsDialog b(com.yunke.helper.ui.wxcontacts.dialog.AddressSyncTipsDialog$Companion p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.a(p1);
    }

    public final com.yunke.helper.ui.wxcontacts.dialog.AddressSyncTipsDialog a(int p4)
    {
        com.yunke.helper.ui.wxcontacts.dialog.AddressSyncTipsDialog v0_1 = new com.yunke.helper.ui.wxcontacts.dialog.AddressSyncTipsDialog();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putInt("count", p4);
        v0_1.setArguments(v1_1);
        v0_1.setCancelable(0);
        return v0_1;
    }
}
