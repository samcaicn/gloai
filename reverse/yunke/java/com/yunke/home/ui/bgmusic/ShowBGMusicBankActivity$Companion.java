package com.yunke.home.ui.bgmusic;
public final class ShowBGMusicBankActivity$Companion {

    private ShowBGMusicBankActivity$Companion()
    {
        return;
    }

    public synthetic ShowBGMusicBankActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic void to$default(com.yunke.home.ui.bgmusic.ShowBGMusicBankActivity$Companion p0, android.content.Context p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 1;
        }
        p0.to(p1, p2);
        return;
    }

    public final void to(android.content.Context p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1();
        v1_1.setClass(p2, com.yunke.home.ui.bgmusic.ShowBGMusicBankActivity);
        v1_1.putExtra("isRemote", p3);
        p2.startActivity(v1_1);
        return;
    }
}
