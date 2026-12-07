package com.yunke.lib_common.util;
public final class PhoneUtil {
    public static final com.yunke.lib_common.util.PhoneUtil INSTANCE;
    private static final String TAG;

    static PhoneUtil()
    {
        com.yunke.lib_common.util.PhoneUtil.INSTANCE = new com.yunke.lib_common.util.PhoneUtil();
        com.yunke.lib_common.util.PhoneUtil.TAG = "PhoneUtil";
        return;
    }

    private PhoneUtil()
    {
        return;
    }

    public static synthetic java.util.List callLogNumberCandidates$default(com.yunke.lib_common.util.PhoneUtil p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.callLogNumberCandidates(p1, p2);
    }

    private final boolean isPhoneLike(String p4)
    {
        if (p4.length() != 0) {
            if (kotlin.text.StringsKt.Y(p4, "+")) {
                p4 = kotlin.text.StringsKt.r(p4);
            }
            if (p4.length() != 0) {
                int v3_2 = 0;
                while (v3_2 < p4.length()) {
                    char v1_1 = p4.charAt(v3_2);
                    if ((Character.isDigit(v1_1)) || ((v1_1 == 32) || (v1_1 == 45))) {
                        v3_2++;
                    }
                }
                return 1;
            }
        }
        return 0;
    }

    public final java.util.List callLogNumberCandidates(String p3, String p4)
    {
        java.util.ArrayList v3_1;
        java.util.Iterator v2_0 = 0;
        if (p3 == null) {
            v3_1 = 0;
        } else {
            v3_1 = kotlin.text.StringsKt.trim(p3).toString();
        }
        int v0_0 = "";
        if (v3_1 == null) {
            v3_1 = "";
        }
        Object v4_1;
        if (p4 == null) {
            v4_1 = 0;
        } else {
            v4_1 = kotlin.text.StringsKt.trim(p4).toString();
        }
        if (v4_1 != null) {
            v0_0 = v4_1;
        }
        if (v0_0.length() == 0) {
            v0_0 = com.yunke.lib_common.util.PhoneUtil.INSTANCE.mainNumber(v3_1);
        }
        if ((v3_1.length() != 0) || (v0_0.length() != 0)) {
            if ((v3_1.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v3_1, v0_0))) {
                Object v4_10;
                if (!kotlin.text.StringsKt.u(v3_1, "#")) {
                    v4_10 = v3_1;
                } else {
                    v4_10 = kotlin.text.StringsKt.dropLast(v3_1, 1);
                }
                if (!kotlin.text.StringsKt.u(v3_1, "#")) {
                    v3_1 = v3_1.concat("#");
                }
                java.util.Iterator v2_6 = ((Iterable) kotlin.collections.CollectionsKt.distinct(((Iterable) kotlin.collections.CollectionsKt.listOf(new String[] {v3_1, v4_10, v0_0})))));
                java.util.ArrayList v3_4 = new java.util.ArrayList();
                java.util.Iterator v2_7 = v2_6.iterator();
                while (v2_7.hasNext()) {
                    Object v4_13 = v2_7.next();
                    if (((String) v4_13).length() > 0) {
                        v3_4.add(v4_13);
                    }
                }
                return v3_4;
            } else {
                if (v0_0.length() > 0) {
                    v2_0 = v0_0;
                }
                return kotlin.collections.CollectionsKt.listOfNotNull(v2_0);
            }
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public final String fullDialNumber(String p2, String p3)
    {
        String v2_1;
        String v1_0 = 0;
        if (p2 == null) {
            v2_1 = 0;
        } else {
            v2_1 = kotlin.text.StringsKt.trim(p2).toString();
        }
        String v0 = "";
        if (v2_1 == null) {
            v2_1 = "";
        }
        if (p3) {
            v1_0 = kotlin.text.StringsKt.trim(p3).toString();
        }
        if (v1_0 != null) {
            v0 = v1_0;
        }
        if (v2_1.length() != 0) {
            if (v0.length() != 0) {
                if ((!kotlin.text.StringsKt.Y(v0, ",")) && (!kotlin.text.StringsKt.Y(v0, ";"))) {
                    return ec4.c(v2_1, ",", v0);
                } else {
                    return v2_1.concat(v0);
                }
            } else {
                return v2_1;
            }
        } else {
            return v0;
        }
    }

    public final java.util.Map getSimInfo()
    {
        this = new java.util.HashMap;
        this();
        try {
            java.util.Iterator v0_5 = android.telephony.SubscriptionManager.from(com.yunke.lib_common.BaseApplication.getContext()).getActiveSubscriptionInfoList();
        } catch (java.util.Iterator v0_1) {
            Integer v1_2 = com.yunke.lib_common.util.PhoneUtil.TAG;
            v1_2.getClass();
            ec4.n("获取 sim 卡信息失败", v0_1.getMessage(), v1_2);
            return this;
        }
        if ((v0_5 != null) && (v0_5.size() > 0)) {
            java.util.Iterator v0_0 = v0_5.iterator();
            while (v0_0.hasNext()) {
                Integer v1_4 = ((android.telephony.SubscriptionInfo) v0_0.next());
                this.put(Integer.valueOf(v1_4.getSubscriptionId()), Integer.valueOf(v1_4.getSimSlotIndex()));
            }
        }
        return this;
    }

    public final String hidePhoneNumberSafe(boolean p8, String p9)
    {
        if ((p9 != null) && ((p9.length() != 0) && (p8 != null))) {
            String v8_5 = kotlin.text.StringsKt.trim(p9).toString();
            if (this.isPhoneLike(v8_5)) {
                boolean v0_0 = kotlin.text.StringsKt.Y(v8_5, "+");
                String v1_1 = new StringBuilder();
                int v2_0 = v8_5.length();
                int v4 = 0;
                while (v4 < v2_0) {
                    char v5 = v8_5.charAt(v4);
                    if (Character.isDigit(v5)) {
                        v1_1.append(v5);
                    }
                    v4++;
                }
                String v8_1 = v1_1.toString();
                if (v8_1.length() > 7) {
                    String v8_3 = ec4.c(v8_1.substring(0, 3), "****", v8_1.substring((v8_1.length() - 4)));
                    if (!v0_0) {
                        return v8_3;
                    } else {
                        return "+".concat(v8_3);
                    }
                }
            }
            return p9;
        } else {
            if (p9 != null) {
                return p9;
            } else {
                return "";
            }
        }
    }

    public final boolean isNumericTrimmed(String p3)
    {
        p3.getClass();
        int v2_2 = kotlin.text.StringsKt.trim(p3).toString();
        if (v2_2.length() > 0) {
            int v3_1 = 0;
            while (v3_1 < v2_2.length()) {
                if (Character.isDigit(v2_2.charAt(v3_1))) {
                    v3_1++;
                }
            }
            return 1;
        }
        return 0;
    }

    public final String mainNumber(String p1)
    {
        return this.parseExtDial(p1).getMain();
    }

    public final String normalizePhone(String p4)
    {
        if ((p4 != 0) && (!kotlin.text.StringsKt.isBlank(p4))) {
            String v3_1 = this.mainNumber(new kotlin.text.Regex("[\\s\\-()]+").replace(p4, ""));
            if (kotlin.text.StringsKt.Y(v3_1, "+86")) {
                v3_1 = v3_1.substring(3);
            }
            while ((kotlin.text.StringsKt.Y(v3_1, "0")) && (v3_1.length() > 11)) {
                v3_1 = v3_1.substring(1);
            }
            if (kotlin.text.StringsKt.u(v3_1, "#")) {
                v3_1 = kotlin.text.StringsKt.dropLast(v3_1, 1);
            }
            if (v3_1.length() > 11) {
                int v4_10 = 0;
                while (v4_10 < v3_1.length()) {
                    if (Character.isDigit(v3_1.charAt(v4_10))) {
                        v4_10++;
                    }
                }
                v3_1 = kotlin.text.StringsKt.takeLast(v3_1, 11);
            }
            return v3_1;
        } else {
            return "";
        }
    }

    public final com.yunke.lib_common.util.PhoneUtil$DialParts parseExtDial(String p5)
    {
        com.yunke.lib_common.util.PhoneUtil$DialParts v5_1;
        if (p5 == null) {
            v5_1 = 0;
        } else {
            v5_1 = kotlin.text.StringsKt.trim(p5).toString();
        }
        if (v5_1 == null) {
            v5_1 = "";
        }
        if (v5_1.length() != 0) {
            com.yunke.lib_common.util.PhoneUtil$DialParts v0_1 = kotlin.text.StringsKt.y(v5_1, 44, 0, 6);
            if (v0_1 < null) {
                v0_1 = kotlin.text.StringsKt.y(v5_1, 59, 0, 6);
            }
            if (v0_1 >= null) {
                String v1_4 = kotlin.text.StringsKt.trim(v5_1.substring(0, v0_1)).toString();
                com.yunke.lib_common.util.PhoneUtil$DialParts v0_3 = v5_1.substring(v0_1);
                if (v1_4.length() != 0) {
                    com.yunke.lib_common.util.PhoneUtil$DialParts v4_1 = new com.yunke.lib_common.util.PhoneUtil$DialParts;
                    v4_1(v1_4, v0_3);
                    return v4_1;
                } else {
                    return new com.yunke.lib_common.util.PhoneUtil$DialParts(v5_1, 0, 2, 0);
                }
            } else {
                return new com.yunke.lib_common.util.PhoneUtil$DialParts(v5_1, 0, 2, 0);
            }
        } else {
            return new com.yunke.lib_common.util.PhoneUtil$DialParts("", 0, 2, 0);
        }
    }

    public final android.net.Uri toTelUri(String p2)
    {
        p2.getClass();
        android.net.Uri v1_1 = android.net.Uri.fromParts("tel", p2, 0);
        v1_1.getClass();
        return v1_1;
    }
}
