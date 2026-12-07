package com.yunke.auxiliary.util;
public class SPUtils {
    public static final String FILE_NAME = "ai_assistance_sp";
    private static final java.util.Map spCache;

    static SPUtils()
    {
        com.yunke.auxiliary.util.SPUtils.spCache = new java.util.concurrent.ConcurrentHashMap();
        return;
    }

    public SPUtils()
    {
        return;
    }

    public static void clear()
    {
        com.yunke.auxiliary.util.SPUtils.clearSpFile("ai_assistance_sp");
        return;
    }

    private static void clearSpFile(String p0)
    {
        try {
            Exception v0_2 = com.yunke.auxiliary.util.SPUtils.getSharedPreferences(p0).edit();
            v0_2.clear();
            v0_2.apply();
            return;
        } catch (Exception v0_3) {
            v0_3.printStackTrace();
            return;
        }
    }

    public static Object get(String p1, Object p2)
    {
        return com.yunke.auxiliary.util.SPUtils.getSpObject("ai_assistance_sp", p1, p2);
    }

    private static android.content.SharedPreferences getSharedPreferences(String p4)
    {
        java.util.Map v0 = com.yunke.auxiliary.util.SPUtils.spCache;
        android.content.SharedPreferences v1_3 = ((android.content.SharedPreferences) v0.get(p4));
        if (v1_3 != null) {
            return v1_3;
        } else {
            try {
                android.content.SharedPreferences v1_1 = ((android.content.SharedPreferences) v0.get(p4));
            } catch (Throwable v4_1) {
                throw v4_1;
            }
            if (v1_1 == null) {
                v1_1 = com.yunke.auxiliary.AuxiliaryUtil.getContext().getSharedPreferences(p4, 0);
                v0.put(p4, v1_1);
            }
            return v1_1;
        }
    }

    private static Object getSpObject(String p2, String p3, Object p4)
    {
        if (p3 != null) {
            try {
                java.util.Set v2_2 = com.yunke.auxiliary.util.SPUtils.getSharedPreferences(p2);
            } catch (java.util.Set v2_12) {
                v2_12.printStackTrace();
            }
            if (p4 != null) {
                if (!(p4 instanceof String)) {
                    if (!(p4 instanceof Integer)) {
                        if (!(p4 instanceof Boolean)) {
                            if (!(p4 instanceof Float)) {
                                if (!(p4 instanceof Long)) {
                                    if ((p4 instanceof java.util.Set)) {
                                        return v2_2.getStringSet(p3, ((java.util.Set) p4));
                                    }
                                } else {
                                    return Long.valueOf(v2_2.getLong(p3, ((Long) p4).longValue()));
                                }
                            } else {
                                return Float.valueOf(v2_2.getFloat(p3, ((Float) p4).floatValue()));
                            }
                        } else {
                            return Boolean.valueOf(v2_2.getBoolean(p3, ((Boolean) p4).booleanValue()));
                        }
                    } else {
                        return Integer.valueOf(v2_2.getInt(p3, ((Integer) p4).intValue()));
                    }
                } else {
                    return v2_2.getString(p3, ((String) p4));
                }
            }
        }
        return p4;
    }

    public static void put(String p1, Object p2)
    {
        com.yunke.auxiliary.util.SPUtils.putSharePrefrences("ai_assistance_sp", p1, p2);
        return;
    }

    private static void putSharePrefrences(String p2, String p3, Object p4)
    {
        if ((p4 != null) && (p3 != null)) {
            try {
                Exception v2_3 = com.yunke.auxiliary.util.SPUtils.getSharedPreferences(p2).edit();
            } catch (Exception v2_2) {
                v2_2.printStackTrace();
            }
            if (!(p4 instanceof String)) {
                if (!(p4 instanceof Integer)) {
                    if (!(p4 instanceof Boolean)) {
                        if (!(p4 instanceof Float)) {
                            if (!(p4 instanceof Long)) {
                                if (!(p4 instanceof java.util.Set)) {
                                    v2_3.putString(p3, p4.toString());
                                } else {
                                    v2_3.putStringSet(p3, ((java.util.Set) p4));
                                }
                            } else {
                                v2_3.putLong(p3, ((Long) p4).longValue());
                            }
                        } else {
                            v2_3.putFloat(p3, ((Float) p4).floatValue());
                        }
                    } else {
                        v2_3.putBoolean(p3, ((Boolean) p4).booleanValue());
                    }
                } else {
                    v2_3.putInt(p3, ((Integer) p4).intValue());
                }
            } else {
                v2_3.putString(p3, ((String) p4));
            }
            v2_3.apply();
            return;
        }
        return;
    }

    public static void remove(String p1)
    {
        com.yunke.auxiliary.util.SPUtils.removeSpKey("ai_assistance_sp", p1);
        return;
    }

    private static void removeSpKey(String p0, String p1)
    {
        try {
            Exception v0_2 = com.yunke.auxiliary.util.SPUtils.getSharedPreferences(p0).edit();
            v0_2.remove(p1);
            v0_2.apply();
            return;
        } catch (Exception v0_3) {
            v0_3.printStackTrace();
            return;
        }
    }
}
