package com.yunke.dispatcher.api.base;
public final enum class ReceiverConst$Type extends java.lang.Enum {
    private static final synthetic com.yunke.dispatcher.api.base.ReceiverConst$Type[] $VALUES;
    public static final enum com.yunke.dispatcher.api.base.ReceiverConst$Type Battery;
    public static final enum com.yunke.dispatcher.api.base.ReceiverConst$Type ConnectivityChange;
    public static final enum com.yunke.dispatcher.api.base.ReceiverConst$Type PackageChange;
    public static final enum com.yunke.dispatcher.api.base.ReceiverConst$Type ScreenOnOff;
    public static final enum com.yunke.dispatcher.api.base.ReceiverConst$Type ServiceReady;
    public static final enum com.yunke.dispatcher.api.base.ReceiverConst$Type UserPresent;

    private static synthetic com.yunke.dispatcher.api.base.ReceiverConst$Type[] $values()
    {
        com.yunke.dispatcher.api.base.ReceiverConst$Type v2 = com.yunke.dispatcher.api.base.ReceiverConst$Type.UserPresent;
        com.yunke.dispatcher.api.base.ReceiverConst$Type v4 = com.yunke.dispatcher.api.base.ReceiverConst$Type.ServiceReady;
        return new com.yunke.dispatcher.api.base.ReceiverConst$Type[] {com.yunke.dispatcher.api.base.ReceiverConst$Type.Battery, com.yunke.dispatcher.api.base.ReceiverConst$Type.ScreenOnOff});
    }

    static ReceiverConst$Type()
    {
        com.yunke.dispatcher.api.base.ReceiverConst$Type.Battery = new com.yunke.dispatcher.api.base.ReceiverConst$Type("Battery", 0);
        com.yunke.dispatcher.api.base.ReceiverConst$Type.PackageChange = new com.yunke.dispatcher.api.base.ReceiverConst$Type("PackageChange", 1);
        com.yunke.dispatcher.api.base.ReceiverConst$Type.UserPresent = new com.yunke.dispatcher.api.base.ReceiverConst$Type("UserPresent", 2);
        com.yunke.dispatcher.api.base.ReceiverConst$Type.ConnectivityChange = new com.yunke.dispatcher.api.base.ReceiverConst$Type("ConnectivityChange", 3);
        com.yunke.dispatcher.api.base.ReceiverConst$Type.ServiceReady = new com.yunke.dispatcher.api.base.ReceiverConst$Type("ServiceReady", 4);
        com.yunke.dispatcher.api.base.ReceiverConst$Type.ScreenOnOff = new com.yunke.dispatcher.api.base.ReceiverConst$Type("ScreenOnOff", 5);
        com.yunke.dispatcher.api.base.ReceiverConst$Type.$VALUES = com.yunke.dispatcher.api.base.ReceiverConst$Type.$values();
        return;
    }

    private ReceiverConst$Type(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static com.yunke.dispatcher.api.base.ReceiverConst$Type valueOf(String p1)
    {
        return ((com.yunke.dispatcher.api.base.ReceiverConst$Type) Enum.valueOf(com.yunke.dispatcher.api.base.ReceiverConst$Type, p1));
    }

    public static com.yunke.dispatcher.api.base.ReceiverConst$Type[] values()
    {
        return ((com.yunke.dispatcher.api.base.ReceiverConst$Type[]) com.yunke.dispatcher.api.base.ReceiverConst$Type.$VALUES.clone());
    }
}
