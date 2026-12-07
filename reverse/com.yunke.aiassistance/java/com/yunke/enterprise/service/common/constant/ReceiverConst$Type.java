package com.yunke.enterprise.service.common.constant;
public final enum class ReceiverConst$Type extends java.lang.Enum {
    private static final synthetic com.yunke.enterprise.service.common.constant.ReceiverConst$Type[] $VALUES;
    public static final enum com.yunke.enterprise.service.common.constant.ReceiverConst$Type Battery;
    public static final enum com.yunke.enterprise.service.common.constant.ReceiverConst$Type PackageChange;
    public static final enum com.yunke.enterprise.service.common.constant.ReceiverConst$Type UserPresent;

    private static synthetic com.yunke.enterprise.service.common.constant.ReceiverConst$Type[] $values()
    {
        return new com.yunke.enterprise.service.common.constant.ReceiverConst$Type[] {com.yunke.enterprise.service.common.constant.ReceiverConst$Type.Battery, com.yunke.enterprise.service.common.constant.ReceiverConst$Type.PackageChange, com.yunke.enterprise.service.common.constant.ReceiverConst$Type.UserPresent});
    }

    static ReceiverConst$Type()
    {
        com.yunke.enterprise.service.common.constant.ReceiverConst$Type.Battery = new com.yunke.enterprise.service.common.constant.ReceiverConst$Type("Battery", 0);
        com.yunke.enterprise.service.common.constant.ReceiverConst$Type.PackageChange = new com.yunke.enterprise.service.common.constant.ReceiverConst$Type("PackageChange", 1);
        com.yunke.enterprise.service.common.constant.ReceiverConst$Type.UserPresent = new com.yunke.enterprise.service.common.constant.ReceiverConst$Type("UserPresent", 2);
        com.yunke.enterprise.service.common.constant.ReceiverConst$Type.$VALUES = com.yunke.enterprise.service.common.constant.ReceiverConst$Type.$values();
        return;
    }

    private ReceiverConst$Type(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static com.yunke.enterprise.service.common.constant.ReceiverConst$Type valueOf(String p1)
    {
        return ((com.yunke.enterprise.service.common.constant.ReceiverConst$Type) Enum.valueOf(com.yunke.enterprise.service.common.constant.ReceiverConst$Type, p1));
    }

    public static com.yunke.enterprise.service.common.constant.ReceiverConst$Type[] values()
    {
        return ((com.yunke.enterprise.service.common.constant.ReceiverConst$Type[]) com.yunke.enterprise.service.common.constant.ReceiverConst$Type.$VALUES.clone());
    }
}
