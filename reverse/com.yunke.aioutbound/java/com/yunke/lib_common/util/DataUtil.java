package com.yunke.lib_common.util;
public final class DataUtil {
    public static final com.yunke.lib_common.util.DataUtil INSTANCE;

    static DataUtil()
    {
        com.yunke.lib_common.util.DataUtil.INSTANCE = new com.yunke.lib_common.util.DataUtil();
        return;
    }

    private DataUtil()
    {
        return;
    }

    public final double ceilWithBigDecimal(double p1)
    {
        double v0_0 = new java.math.BigDecimal;
        v0_0(p1);
        return v0_0.setScale(1, java.math.RoundingMode.CEILING).doubleValue();
    }
}
