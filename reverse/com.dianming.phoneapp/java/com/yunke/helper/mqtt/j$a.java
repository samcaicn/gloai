package com.yunke.helper.mqtt;
public final enum class j$a extends java.lang.Enum {
    public static final enum com.yunke.helper.mqtt.j$a a;
    public static final enum com.yunke.helper.mqtt.j$a b;
    public static final enum com.yunke.helper.mqtt.j$a c;
    public static final enum com.yunke.helper.mqtt.j$a d;
    private static final synthetic com.yunke.helper.mqtt.j$a[] e;

    static j$a()
    {
        com.yunke.helper.mqtt.j$a.a = new com.yunke.helper.mqtt.j$a("None", 0);
        com.yunke.helper.mqtt.j$a.b = new com.yunke.helper.mqtt.j$a("Connecting", 1);
        com.yunke.helper.mqtt.j$a.c = new com.yunke.helper.mqtt.j$a("Ok", 2);
        com.yunke.helper.mqtt.j$a.d = new com.yunke.helper.mqtt.j$a("Failed", 3);
        com.yunke.helper.mqtt.j$a.e = com.yunke.helper.mqtt.j$a.a();
        return;
    }

    private j$a(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static synthetic com.yunke.helper.mqtt.j$a[] a()
    {
        return new com.yunke.helper.mqtt.j$a[] {com.yunke.helper.mqtt.j$a.a, com.yunke.helper.mqtt.j$a.b, com.yunke.helper.mqtt.j$a.c, com.yunke.helper.mqtt.j$a.d});
    }

    public static com.yunke.helper.mqtt.j$a valueOf(String p1)
    {
        return ((com.yunke.helper.mqtt.j$a) Enum.valueOf(com.yunke.helper.mqtt.j$a, p1));
    }

    public static com.yunke.helper.mqtt.j$a[] values()
    {
        return ((com.yunke.helper.mqtt.j$a[]) com.yunke.helper.mqtt.j$a.e.clone());
    }
}
