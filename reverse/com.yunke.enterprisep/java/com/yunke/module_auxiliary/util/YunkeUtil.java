package com.yunke.module_auxiliary.util;
public final class YunkeUtil {
    public static final com.yunke.module_auxiliary.util.YunkeUtil INSTANCE = None;
    private static final android.net.Uri PROVIDER_URI = None;
    private static final String TAG = "";
    private static String imei = "";
    private static final String pakeName = "com.yunke.enterprisep";
    private static com.yunke.module_auxiliary.bean.PhoneConfig phoneConfig;

    public static YunkeUtil()
    {
        com.yunke.module_auxiliary.util.YunkeUtil.INSTANCE = new com.yunke.module_auxiliary.util.YunkeUtil();
        com.yunke.module_auxiliary.util.YunkeUtil.TAG = "YunkeUtil";
        com.yunke.module_auxiliary.util.YunkeUtil.imei = "";
        android.net.Uri v0_5 = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "parse(...)");
        com.yunke.module_auxiliary.util.YunkeUtil.PROVIDER_URI = v0_5;
        return;
    }

    private YunkeUtil()
    {
        return;
    }

    public static final void endCall(android.content.Context p5)
    {
        try {
            android.net.Uri v1_0 = com.yunke.module_auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "TAG");
            com.yunke.module_auxiliary.util.LogUtil.i(v1_0, "endCall()");
        } catch (android.content.ContentResolver v5_3) {
            v5_3.printStackTrace();
            android.net.Uri v1_1 = com.yunke.module_auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "TAG");
            StringBuilder v0_2 = new StringBuilder("endCall() 异常 > ");
            v0_2.append(v5_3);
            com.yunke.module_auxiliary.util.LogUtil.e(v1_1, v0_2.toString());
            return;
        }
        if (p5 == null) {
            return;
        } else {
            android.content.ContentResolver v5_2 = p5.getContentResolver();
            if (v5_2 == null) {
                return;
            } else {
                v5_2.call(com.yunke.module_auxiliary.util.YunkeUtil.PROVIDER_URI, "endCall", 0, new android.os.Bundle());
                return;
            }
        }
    }

    private final boolean isHidePhone()
    {
        int v0_0 = com.yunke.module_auxiliary.util.YunkeUtil.phoneConfig;
        int v1 = 0;
        if (v0_0 == 0) {
            String v3_0;
            int v0_10 = this.getPhoneConfig(com.yunke.module_auxiliary.AuxiliaryUtil.getContext());
            if (v0_10.length() <= 0) {
                v3_0 = 0;
            } else {
                v3_0 = 1;
            }
            if (v3_0 == null) {
                return 1;
            } else {
                String v3_5;
                com.yunke.module_auxiliary.util.YunkeUtil.phoneConfig = ((com.yunke.module_auxiliary.bean.PhoneConfig) new com.google.gson.Gson().fromJson(v0_10, com.yunke.module_auxiliary.bean.PhoneConfig));
                int v0_3 = com.yunke.module_auxiliary.util.YunkeUtil.TAG;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "TAG");
                String v3_4 = com.yunke.module_auxiliary.util.YunkeUtil.phoneConfig;
                if (v3_4 == null) {
                    v3_5 = 0;
                } else {
                    v3_5 = v3_4.getHide_phone();
                }
                StringBuilder v4_2 = new StringBuilder("是否隐藏手机号  hide_phone=");
                v4_2.append(v3_5);
                com.yunke.module_auxiliary.util.LogUtil.w(v0_3, v4_2.toString());
                int v0_4 = com.yunke.module_auxiliary.util.YunkeUtil.phoneConfig;
                if (v0_4 != 0) {
                    int v0_5 = v0_4.getHide_phone();
                    if ((v0_5 != 0) && (v0_5.intValue() == 1)) {
                        v1 = 1;
                    }
                }
                return v1;
            }
        } else {
            if (v0_0 != 0) {
                int v0_7 = v0_0.getHide_phone();
                if ((v0_7 != 0) && (v0_7.intValue() == 1)) {
                    v1 = 1;
                }
            }
            return v1;
        }
    }

    public static synthetic void startLanTu$default(com.yunke.module_auxiliary.util.YunkeUtil p0, android.content.Context p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.startLanTu(p1, p2, p3);
        return;
    }

    public final void answerCall(android.content.Context p6)
    {
        try {
            android.net.Uri v1_0 = com.yunke.module_auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "TAG");
            com.yunke.module_auxiliary.util.LogUtil.e(v1_0, "answerCall()");
        } catch (android.content.ContentResolver v6_3) {
            v6_3.printStackTrace();
            android.net.Uri v1_1 = com.yunke.module_auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "TAG");
            StringBuilder v0_2 = new StringBuilder("answerCall()  异常 > ");
            v0_2.append(v6_3);
            com.yunke.module_auxiliary.util.LogUtil.e(v1_1, v0_2.toString());
            return;
        }
        if (p6 == null) {
            return;
        } else {
            android.content.ContentResolver v6_2 = p6.getContentResolver();
            if (v6_2 == null) {
                return;
            } else {
                v6_2.call(com.yunke.module_auxiliary.util.YunkeUtil.PROVIDER_URI, "answerCall", 0, new android.os.Bundle());
                return;
            }
        }
    }

    public final String getIMEI(android.content.Context p4, int p5)
    {
        try {
            android.os.Bundle v0_5;
            if (com.yunke.module_auxiliary.util.YunkeUtil.imei.length() <= 0) {
                v0_5 = 0;
                if (v0_5 == null) {
                    android.os.Bundle v0_7 = new android.os.Bundle();
                    v0_7.putInt("slot_id", p5);
                    android.os.Bundle v5_1 = 0;
                    if (p4 != null) {
                        String v4_1 = p4.getContentResolver();
                        if (v4_1 != null) {
                            v5_1 = v4_1.call(com.yunke.module_auxiliary.util.YunkeUtil.PROVIDER_URI, "getIMEI", 0, v0_7);
                        }
                    }
                    if (v5_1 != null) {
                        com.yunke.module_auxiliary.util.YunkeUtil.imei = String.valueOf(v5_1.getString("imei"));
                    }
                } else {
                    return com.yunke.module_auxiliary.util.YunkeUtil.imei;
                }
            } else {
                v0_5 = 1;
            }
        } catch (String v4_6) {
            android.os.Bundle v5_2 = com.yunke.module_auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "TAG");
            android.os.Bundle v0_4 = new StringBuilder("getIMEI caught > ");
            v0_4.append(v4_6);
            com.yunke.module_auxiliary.util.LogUtil.e(v5_2, v0_4.toString());
        }
        return com.yunke.module_auxiliary.util.YunkeUtil.imei;
    }

    public final String getPhoneConfig(android.content.Context p4)
    {
        android.os.Bundle v0 = 0;
        if (p4 != null) {
            String v4_3 = p4.getContentResolver();
            if (v4_3 != null) {
                v0 = v4_3.call(com.yunke.module_auxiliary.util.YunkeUtil.PROVIDER_URI, "getPhoneConfig", 0, 0);
            }
        }
        String v4_2;
        if (v0 == null) {
            v4_2 = "";
        } else {
            v4_2 = v0.getString("config");
            if (v4_2 == null) {
            }
        }
        return v4_2;
    }

    public final String getUnMaskPhoneNumber(android.content.Context p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "phoneNumber");
        try {
            android.os.Bundle v4_1 = new android.os.Bundle();
            String v5 = com.yunke.module_auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5, "TAG");
            android.net.Uri v6_1 = new StringBuilder("phoneNumber=");
            v6_1.append(p10);
            com.yunke.module_auxiliary.util.LogUtil.i(v5, v6_1.toString());
            v4_1.putString("phoneNumber", p10);
            kotlin.Unit v9_1 = p9.getContentResolver();
            android.os.Bundle v2_2 = 0;
        } catch (kotlin.Unit v9_5) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v9_5));
            kotlin.Unit v9_7 = com.yunke.module_auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_7, "TAG");
            String v0_2 = new StringBuilder("phoneNumber333=");
            v0_2.append(p10);
            com.yunke.module_auxiliary.util.LogUtil.e(v9_7, v0_2.toString());
            return p10;
        }
        if (v9_1 != null) {
            v2_2 = v9_1.call(com.yunke.module_auxiliary.util.YunkeUtil.PROVIDER_URI, "getUnMaskPhoneNumber", 0, v4_1);
        }
        if (v2_2 == null) {
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            v9_7 = com.yunke.module_auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_7, "TAG");
            v0_2 = new StringBuilder("phoneNumber333=");
            v0_2.append(p10);
            com.yunke.module_auxiliary.util.LogUtil.e(v9_7, v0_2.toString());
            return p10;
        } else {
            kotlin.Unit v9_4 = String.valueOf(v2_2.getString("phoneNumber"));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5, "TAG");
            com.yunke.module_auxiliary.util.LogUtil.i(v5, "phone=".concat(v9_4));
            return v9_4;
        }
    }

    public final String hidePhoneNumberSafe(String p7)
    {
        if ((p7 != null) && (this.isHidePhone())) {
            if (this.isNumericTrimmed(p7)) {
                if (p7.length() < 11) {
                    if (p7.length() > 7) {
                        String v0_2 = p7.substring(0, 3);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "substring(...)");
                        String v7_1 = p7.substring((p7.length() - 4));
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "substring(...)");
                        p7 = g.C(v0_2, "****", v7_1);
                    }
                } else {
                    String v0_3 = p7.substring(0, 3);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "substring(...)");
                    String v7_2 = p7.substring((p7.length() - 4));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "substring(...)");
                    p7 = g.C(v0_3, "****", v7_2);
                }
                return p7;
            } else {
                return p7;
            }
        } else {
            if (p7 == null) {
                p7 = "";
            }
            return p7;
        }
    }

    public final boolean isNumericTrimmed(String p5)
    {
        int v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "input");
        int v5_3 = kotlin.text.StringsKt.trim(p5).toString();
        int v1 = 1;
        if (v5_3.length() <= 0) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        if (v0_1 == 0) {
            v1 = 0;
        } else {
            int v0_2 = 0;
            while (v0_2 < v5_3.length()) {
                if (Character.isDigit(v5_3.charAt(v0_2))) {
                    v0_2++;
                } else {
                    int v5_1 = 0;
                }
                if (v5_1 == 0) {
                }
            }
            v5_1 = 1;
        }
        return v1;
    }

    public final void jumpToGenjindeCusActivity(android.content.Context p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        android.content.Intent v0_2 = new android.content.Intent();
        if (!(p5 instanceof android.app.Activity)) {
            v0_2.setFlags(268435456);
        }
        v0_2.setComponent(new android.content.ComponentName("com.yunke.enterprisep", "com.yunke.enterprisep.newitem.tongxunlu.genjin.GenjindeCusActivity"));
        p5.startActivity(v0_2);
        return;
    }

    public final void jumpToPContactsDetailsActivity(android.content.Context p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        String v0_1 = 0;
        if (p6 != null) {
            String v1_6;
            if (p6.length() <= 0) {
                v1_6 = 0;
            } else {
                v1_6 = 1;
            }
            if (v1_6 == 1) {
                v0_1 = 1;
            }
        }
        if (v0_1 != null) {
            String v0_3 = new android.content.Intent();
            if (!(p5 instanceof android.app.Activity)) {
                v0_3.setFlags(268435456);
            }
            v0_3.setComponent(new android.content.ComponentName("com.yunke.enterprisep", "com.yunke.enterprisep.module_phone.activity.PContactsDetailsActivity"));
            v0_3.putExtra("number", p6);
            p5.startActivity(v0_3);
        }
        return;
    }

    public final void jumpToPCreateContactsActivity(android.content.Context p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        android.content.Intent v0_2 = new android.content.Intent();
        if (!(p5 instanceof android.app.Activity)) {
            v0_2.setFlags(268435456);
        }
        v0_2.setComponent(new android.content.ComponentName("com.yunke.enterprisep", "com.yunke.enterprisep.module_phone.activity.PCreateContactsActivity"));
        p5.startActivity(v0_2);
        return;
    }

    public final void setPopWindowShow(android.content.Context p7, boolean p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        try {
            String v4_1;
            StringBuilder v2_4 = new android.os.Bundle();
        } catch (String v7_2) {
            v7_2.printStackTrace();
            String v8_1 = com.yunke.module_auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "TAG");
            StringBuilder v0_2 = new StringBuilder("setPopWindowShow()  异常 > ");
            v0_2.append(v7_2);
            com.yunke.module_auxiliary.util.LogUtil.e(v8_1, v0_2.toString());
            return;
        }
        if (p8 != null) {
            v4_1 = 0;
        } else {
            v4_1 = 1;
        }
        v2_4.putBoolean("dontPopWindow", v4_1);
        String v7_1 = p7.getContentResolver();
        if (v7_1 != null) {
            v7_1.call(com.yunke.module_auxiliary.util.YunkeUtil.PROVIDER_URI, "setPopWindow", 0, v2_4);
        }
        String v7_4 = com.yunke.module_auxiliary.util.YunkeUtil.TAG;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "TAG");
        StringBuilder v2_2 = new StringBuilder("setPopWindowShow is ");
        v2_2.append(p8);
        com.yunke.module_auxiliary.util.LogUtil.w(v7_4, v2_2.toString());
        return;
    }

    public final void startLanTu(android.content.Context p7, String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        try {
            String v2_1 = com.yunke.module_auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "TAG");
            int v3_4 = new StringBuilder("跳转到岚图：phone=");
            v3_4.append(p8);
            v3_4.append(" url=");
            v3_4.append(p9);
            com.yunke.module_auxiliary.util.LogUtil.w(v2_1, v3_4.toString());
            android.content.Intent v1_3 = new android.content.Intent();
            int v3_0 = 0;
        } catch (String v7_1) {
            int v8_6 = com.yunke.module_auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_6, "TAG");
            String v9_6 = new StringBuilder("跳转到岚图   异常： ");
            v9_6.append(v7_1);
            com.yunke.module_auxiliary.util.LogUtil.w(v8_6, v9_6.toString());
            v7_1.printStackTrace();
            return;
        }
        if (p9 != null) {
            String v4_1;
            if (p9.length() <= 0) {
                v4_1 = 0;
            } else {
                v4_1 = 1;
            }
            if (v4_1 == 1) {
                v3_0 = 1;
            }
        }
        if (v3_0 == 0) {
            v1_3.setComponent(new android.content.ComponentName("com.yunke.dialer", "com.android.dialer.DialtactsActivity"));
            v1_3.putExtra("number", p8);
        } else {
            v1_3.putExtra("url", p9);
            v1_3.setComponent(new android.content.ComponentName("com.yunke.enterprisep", "com.yunke.enterprisep.module_phone.activity.CommonH5Activtiy"));
        }
        if (!(p7 instanceof android.app.Activity)) {
            v1_3.setFlags(335544320);
        }
        p7.startActivity(v1_3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "TAG");
        com.yunke.module_auxiliary.util.LogUtil.w(v2_1, "跳转到岚图   成功");
        return;
    }

    public final void startLanTuClueDetail(android.content.Context p10, String p11)
    {
        StringBuilder v1_8;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "context");
        if ((p11 != null) && (p11.length() != 0)) {
            v1_8 = 0;
        } else {
            v1_8 = 1;
        }
        if (v1_8 == null) {
            try {
                StringBuilder v1_2 = new android.content.Intent();
                v1_2.setComponent(new android.content.ComponentName("com.voyah.saleassistant", "com.voyah.sales.MainActivity"));
                v1_2.putExtra("saleassistantData", new com.google.gson.Gson().toJson(new com.yunke.module_auxiliary.bean.SaleAssistantDataBean("c_clue_detail", new com.yunke.module_auxiliary.bean.ClueDetailBean(p11, "clue", "102501"))));
                v1_2.setFlags(335544320);
                p10.startActivity(v1_2);
                Exception v10_1 = com.yunke.module_auxiliary.util.YunkeUtil.TAG;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "TAG");
                StringBuilder v1_4 = new StringBuilder("startLanTuClueDetail 跳转成功 leadsId=");
                v1_4.append(p11);
                com.yunke.module_auxiliary.util.LogUtil.w(v10_1, v1_4.toString());
            } catch (Exception v10_2) {
                String v11_2 = com.yunke.module_auxiliary.util.YunkeUtil.TAG;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_2, "TAG");
                String v0_1 = v10_2.getMessage();
                StringBuilder v1_6 = new StringBuilder("startLanTuClueDetail 跳转异常：");
                v1_6.append(v0_1);
                com.yunke.module_auxiliary.util.LogUtil.w(v11_2, v1_6.toString());
                v10_2.printStackTrace();
            }
            return;
        } else {
            Exception v10_3 = com.yunke.module_auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_3, "TAG");
            com.yunke.module_auxiliary.util.LogUtil.w(v10_3, "startLanTuClueDetail leadsId 为空，不跳转");
            return;
        }
    }
}
