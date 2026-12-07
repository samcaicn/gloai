package com.yunke.common;
public class b {
    public static final String a = "WeiXiaoZhu";
    public static final String b = "weixiaozhu";
    public static final String c = "money_material";

    public b()
    {
        return;
    }

    public static String a()
    {
        return "weixiaozhu";
    }

    public static String b()
    {
        return "WeiXiaoZhu";
    }

    public static boolean c(com.yunke.common.net.entity.DomainEntity p1)
    {
        if (p1.getIsPrivate() != 1) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean d(com.yunke.common.net.entity.DomainEntity p2)
    {
        if ((p2.getIsPrivate() != 1) || (p2.getYkSlave() != 1)) {
            return 0;
        } else {
            return 1;
        }
    }
}
