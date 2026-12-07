package com.yunke.material;
public class f1 {

    public f1()
    {
        return;
    }

    public static void a(android.content.Context p1, String p2)
    {
        android.widget.Toast.makeText(p1, p2, 0).show();
        return;
    }

    public static void b(String p2)
    {
        try {
            android.widget.Toast.makeText(com.yunke.material.f0.b().c().g(), p2, 0).show();
        } catch (Exception) {
        }
        return;
    }

    public static void c(String p2)
    {
        android.widget.Toast v2_1 = android.widget.Toast.makeText(com.yunke.material.f0.b().c().g(), p2, 0);
        v2_1.setGravity(17, 0, 0);
        v2_1.show();
        return;
    }
}
