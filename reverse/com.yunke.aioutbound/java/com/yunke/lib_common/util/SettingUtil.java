package com.yunke.lib_common.util;
public final class SettingUtil {
    public static final com.yunke.lib_common.util.SettingUtil INSTANCE;

    static SettingUtil()
    {
        com.yunke.lib_common.util.SettingUtil.INSTANCE = new com.yunke.lib_common.util.SettingUtil();
        return;
    }

    private SettingUtil()
    {
        return;
    }

    public final String floatFormat(float p2)
    {
        String v1_0 = new java.text.DecimalFormat;
        v1_0("#0.00");
        String v1_1 = v1_0.format(Float.valueOf(p2));
        v1_1.getClass();
        return v1_1;
    }

    public final float nonEmpty(Float p1)
    {
        if (p1 == null) {
            return 0;
        } else {
            return p1.floatValue();
        }
    }

    public final int nonEmpty(Integer p1)
    {
        if (p1 == null) {
            return 0;
        } else {
            return p1.intValue();
        }
    }

    public final long nonEmpty(Long p1)
    {
        if (p1 == null) {
            return 0;
        } else {
            return p1.longValue();
        }
    }

    public final Object nonEmpty(Object p1)
    {
        if (p1 != null) {
            return p1;
        } else {
            return "";
        }
    }

    public final String nonEmpty(String p1)
    {
        if (p1 != null) {
            return p1;
        } else {
            return "";
        }
    }

    public final float stringToFloat(String p1)
    {
        if (p1 != null) {
            try {
                return Float.parseFloat(p1);
            } catch (Exception v0_1) {
                v0_1.getMessage();
            }
        }
        return 0;
    }

    public final int stringToInt(String p1)
    {
        if (p1 == null) {
            return 0;
        } else {
            return Integer.parseInt(p1);
        }
    }
}
