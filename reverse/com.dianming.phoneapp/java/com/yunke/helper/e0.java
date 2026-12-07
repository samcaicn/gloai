package com.yunke.helper;
public class e0 {
    private static com.bigkoo.pickerview.view.a a;
    private static final java.util.ArrayList b;

    static e0()
    {
        com.yunke.helper.e0.b = new java.util.ArrayList();
        return;
    }

    public e0()
    {
        return;
    }

    static bridge synthetic java.util.ArrayList a()
    {
        return com.yunke.helper.e0.b;
    }

    public static void b(android.content.Context p2, android.widget.TextView p3, String[] p4, String p5)
    {
        java.util.ArrayList v0 = com.yunke.helper.e0.b;
        v0.clear();
        v0.addAll(java.util.Arrays.asList(p4));
        com.bigkoo.pickerview.view.a v2_2 = new m.a(p2, new com.yunke.helper.e0$a(p3)).G(p5).a();
        com.yunke.helper.e0.a = v2_2;
        v2_2.G(v0);
        com.yunke.helper.e0.a.x();
        return;
    }
}
