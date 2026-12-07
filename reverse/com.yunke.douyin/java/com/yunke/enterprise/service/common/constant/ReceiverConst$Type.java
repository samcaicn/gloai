package com.yunke.enterprise.service.common.constant;
public final enum class ReceiverConst$Type extends java.lang.Enum implements com.yunke.enterprise.service.common.constant.ReceiverConst$BaseType {
    private static final synthetic com.yunke.enterprise.service.common.constant.ReceiverConst$Type[] $VALUES;
    public static final enum com.yunke.enterprise.service.common.constant.ReceiverConst$Type Battery;
    public static final enum com.yunke.enterprise.service.common.constant.ReceiverConst$Type ConnectivityChange;
    public static final enum com.yunke.enterprise.service.common.constant.ReceiverConst$Type InputMethodEnabled;
    public static final enum com.yunke.enterprise.service.common.constant.ReceiverConst$Type InputMethodSettings;
    public static final enum com.yunke.enterprise.service.common.constant.ReceiverConst$Type PackageChange;
    public static final enum com.yunke.enterprise.service.common.constant.ReceiverConst$Type UserPresent;

    private static synthetic com.yunke.enterprise.service.common.constant.ReceiverConst$Type[] $values()
    {
        com.yunke.enterprise.service.common.constant.ReceiverConst$Type v2 = com.yunke.enterprise.service.common.constant.ReceiverConst$Type.UserPresent;
        com.yunke.enterprise.service.common.constant.ReceiverConst$Type v4 = com.yunke.enterprise.service.common.constant.ReceiverConst$Type.InputMethodSettings;
        return new com.yunke.enterprise.service.common.constant.ReceiverConst$Type[] {com.yunke.enterprise.service.common.constant.ReceiverConst$Type.Battery, com.yunke.enterprise.service.common.constant.ReceiverConst$Type.InputMethodEnabled});
    }

    static ReceiverConst$Type()
    {
        com.yunke.enterprise.service.common.constant.ReceiverConst$Type.Battery = new com.yunke.enterprise.service.common.constant.ReceiverConst$Type("Battery", 0);
        com.yunke.enterprise.service.common.constant.ReceiverConst$Type.PackageChange = new com.yunke.enterprise.service.common.constant.ReceiverConst$Type("PackageChange", 1);
        com.yunke.enterprise.service.common.constant.ReceiverConst$Type.UserPresent = new com.yunke.enterprise.service.common.constant.ReceiverConst$Type("UserPresent", 2);
        com.yunke.enterprise.service.common.constant.ReceiverConst$Type.ConnectivityChange = new com.yunke.enterprise.service.common.constant.ReceiverConst$Type("ConnectivityChange", 3);
        com.yunke.enterprise.service.common.constant.ReceiverConst$Type.InputMethodSettings = new com.yunke.enterprise.service.common.constant.ReceiverConst$Type("InputMethodSettings", 4);
        com.yunke.enterprise.service.common.constant.ReceiverConst$Type.InputMethodEnabled = new com.yunke.enterprise.service.common.constant.ReceiverConst$Type("InputMethodEnabled", 5);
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

    public int getTypeInt()
    {
        if ((this != com.yunke.enterprise.service.common.constant.ReceiverConst$Type.Battery) && ((this != com.yunke.enterprise.service.common.constant.ReceiverConst$Type.PackageChange) && ((this != com.yunke.enterprise.service.common.constant.ReceiverConst$Type.UserPresent) && (this != com.yunke.enterprise.service.common.constant.ReceiverConst$Type.ConnectivityChange)))) {
            if ((this != com.yunke.enterprise.service.common.constant.ReceiverConst$Type.InputMethodSettings) && (this != com.yunke.enterprise.service.common.constant.ReceiverConst$Type.InputMethodEnabled)) {
                return -1;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }
}
