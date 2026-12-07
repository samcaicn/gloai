package com.yunke.common.util;
public class a {

    public a()
    {
        return;
    }

    public static void a(android.content.Context p3, String p4)
    {
        int v0_2 = android.view.LayoutInflater.from(p3).inflate(com.yunke.common.R$layout.item_view_toast, 0);
        ((android.widget.TextView) v0_2.findViewById(com.yunke.common.R$id.tv_message)).setText(p4);
        android.widget.Toast v4_2 = new android.widget.Toast(p3);
        v4_2.setDuration(1);
        v4_2.setView(v0_2);
        v4_2.setGravity(1, 0, 100);
        v4_2.show();
        return;
    }

    public static void b(android.content.Context p3, String p4)
    {
        try {
            int v0_2 = android.view.LayoutInflater.from(p3).inflate(com.yunke.common.R$layout.item_view_toast, 0);
            ((android.widget.TextView) v0_2.findViewById(com.yunke.common.R$id.tv_message)).setText(p4);
            android.widget.Toast v4_2 = new android.widget.Toast(p3);
            v4_2.setDuration(0);
            v4_2.setView(v0_2);
            v4_2.setGravity(1, 0, 100);
            v4_2.show();
        } catch (Exception) {
        }
        return;
    }

    public static void c(android.content.Context p3, String p4)
    {
        try {
            int v0_2 = android.view.LayoutInflater.from(p3).inflate(com.yunke.common.R$layout.item_view_toast, 0);
            ((android.widget.TextView) v0_2.findViewById(com.yunke.common.R$id.tv_message)).setText(p4);
            android.widget.Toast v4_2 = new android.widget.Toast(p3);
            v4_2.setDuration(0);
            v4_2.setView(v0_2);
            v4_2.setGravity(80, 0, 100);
            v4_2.show();
        } catch (Exception) {
        }
        return;
    }
}
