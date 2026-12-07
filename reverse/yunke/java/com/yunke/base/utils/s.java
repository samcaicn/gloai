package com.yunke.base.utils;
public final class s {
    public static final com.yunke.base.utils.s a;

    static s()
    {
        com.yunke.base.utils.s.a = new com.yunke.base.utils.s();
        return;
    }

    private s()
    {
        return;
    }

    public final void a(android.content.Context p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        int v2_3 = android.view.LayoutInflater.from(p3).inflate(com.yunke.base.R$layout.item_view_toast, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "inflate(...)");
        ((android.widget.TextView) v2_3.findViewById(com.yunke.base.R$id.tv_message)).setText(p4);
        android.widget.Toast v4_2 = new android.widget.Toast(p3);
        v4_2.setDuration(0);
        v4_2.setView(v2_3);
        v4_2.setGravity(1, 0, 100);
        v4_2.show();
        return;
    }
}
