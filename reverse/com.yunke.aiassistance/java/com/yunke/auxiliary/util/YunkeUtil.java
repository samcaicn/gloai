package com.yunke.auxiliary.util;
public final class YunkeUtil {
    public static final com.yunke.auxiliary.util.YunkeUtil INSTANCE = None;
    private static final android.net.Uri PROVIDER_URI = None;
    private static final android.net.Uri PROVIDER_URI_AI_CALL = None;
    private static final String TAG = "";
    private static String imei = "";
    private static final String pakeName = "com.yunke.enterprisep";

    static YunkeUtil()
    {
        com.yunke.auxiliary.util.YunkeUtil.INSTANCE = new com.yunke.auxiliary.util.YunkeUtil();
        com.yunke.auxiliary.util.YunkeUtil.TAG = "YunkeUtil";
        com.yunke.auxiliary.util.YunkeUtil.imei = "";
        android.net.Uri v0_7 = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "parse(...)");
        com.yunke.auxiliary.util.YunkeUtil.PROVIDER_URI = v0_7;
        android.net.Uri v0_3 = android.net.Uri.parse("content://com.yunke.aioutbound.provider.AIOutProvider");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "parse(...)");
        com.yunke.auxiliary.util.YunkeUtil.PROVIDER_URI_AI_CALL = v0_3;
        return;
    }

    private YunkeUtil()
    {
        return;
    }

    public static final void endCall(android.content.Context p5)
    {
        try {
            android.net.Uri v1_0 = com.yunke.auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "TAG");
            com.yunke.auxiliary.util.LogUtil.i(v1_0, "endCall()");
        } catch (android.content.ContentResolver v5_4) {
            v5_4.printStackTrace();
            android.net.Uri v1_1 = com.yunke.auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "TAG");
            com.yunke.auxiliary.util.LogUtil.e(v1_1, new StringBuilder("endCall() 异常 > ").append(v5_4).toString());
            return;
        }
        if (p5 == null) {
            return;
        } else {
            android.content.ContentResolver v5_3 = p5.getContentResolver();
            if (v5_3 == null) {
                return;
            } else {
                v5_3.call(com.yunke.auxiliary.util.YunkeUtil.PROVIDER_URI, "endCall", 0, new android.os.Bundle());
                return;
            }
        }
    }

    private final boolean isHidePhone()
    {
        String v0_7 = this.getPhoneConfig(com.yunke.auxiliary.AuxiliaryUtil.getContext());
        if (((CharSequence) v0_7).length() != 0) {
            try {
                if (new org.json.JSONObject(v0_7).optInt("hide_phone", 0) != 1) {
                    return 0;
                } else {
                    return 1;
                }
            } catch (String v0_3) {
                String v1_2 = com.yunke.auxiliary.util.YunkeUtil.TAG;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "TAG");
                com.yunke.auxiliary.util.LogUtil.w(v1_2, new StringBuilder("isHidePhone 解析失败: ").append(v0_3.getMessage()).toString());
                return 1;
            }
        } else {
            return 1;
        }
    }

    public static synthetic void startLanTu$default(com.yunke.auxiliary.util.YunkeUtil p0, android.content.Context p1, String p2, String p3, int p4, Object p5)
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
            android.net.Uri v1_0 = com.yunke.auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "TAG");
            com.yunke.auxiliary.util.LogUtil.e(v1_0, "answerCall()");
        } catch (android.content.ContentResolver v6_4) {
            v6_4.printStackTrace();
            android.net.Uri v1_1 = com.yunke.auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "TAG");
            com.yunke.auxiliary.util.LogUtil.e(v1_1, new StringBuilder("answerCall()  异常 > ").append(v6_4).toString());
            return;
        }
        if (p6 == null) {
            return;
        } else {
            android.content.ContentResolver v6_3 = p6.getContentResolver();
            if (v6_3 == null) {
                return;
            } else {
                v6_3.call(com.yunke.auxiliary.util.YunkeUtil.PROVIDER_URI, "answerCall", 0, new android.os.Bundle());
                return;
            }
        }
    }

    public final boolean getAICallSwitch(android.content.Context p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        try {
            int v7_2;
            int v7_1 = p7.getContentResolver().call(com.yunke.auxiliary.util.YunkeUtil.PROVIDER_URI_AI_CALL, "getAICallSwitch", 0, 0);
        } catch (int v7_3) {
            String v1_1 = com.yunke.auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "TAG");
            com.yunke.auxiliary.util.LogUtil.e(v1_1, new StringBuilder("getAICallSwitch() 异常 > ").append(v7_3).toString());
            return 0;
        }
        if (v7_1 == 0) {
            v7_2 = 0;
        } else {
            v7_2 = v7_1.getBoolean("isOpen");
        }
        String v3_2 = com.yunke.auxiliary.util.YunkeUtil.TAG;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "TAG");
        com.yunke.auxiliary.util.LogUtil.w(v3_2, new StringBuilder("getAICallSwitch is ").append(v7_2).toString());
        return v7_2;
    }

    public final String getIMEI(android.content.Context p4, int p5)
    {
        try {
            if (((CharSequence) com.yunke.auxiliary.util.YunkeUtil.imei).length() <= 0) {
                android.os.Bundle v0_7 = new android.os.Bundle();
                v0_7.putInt("slot_id", p5);
                android.os.Bundle v5_1 = 0;
                if (p4 != null) {
                    String v4_1 = p4.getContentResolver();
                    if (v4_1 != null) {
                        v5_1 = v4_1.call(com.yunke.auxiliary.util.YunkeUtil.PROVIDER_URI, "getIMEI", 0, v0_7);
                    }
                }
                if (v5_1 != null) {
                    com.yunke.auxiliary.util.YunkeUtil.imei = String.valueOf(v5_1.getString("imei"));
                }
            } else {
                return com.yunke.auxiliary.util.YunkeUtil.imei;
            }
        } catch (String v4_6) {
            android.os.Bundle v5_2 = com.yunke.auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "TAG");
            com.yunke.auxiliary.util.LogUtil.e(v5_2, new StringBuilder("getIMEI caught > ").append(v4_6).toString());
        }
        return com.yunke.auxiliary.util.YunkeUtil.imei;
    }

    public final String getPhoneConfig(android.content.Context p4)
    {
        android.os.Bundle v0 = 0;
        if (p4 != null) {
            String v4_4 = p4.getContentResolver();
            if (v4_4 != null) {
                v0 = v4_4.call(com.yunke.auxiliary.util.YunkeUtil.PROVIDER_URI, "getPhoneConfig", 0, 0);
            }
        }
        if (v0 != null) {
            String v4_2 = v0.getString("config");
            if (v4_2 != null) {
                return v4_2;
            }
        }
        return "";
    }

    public final String getUnMaskPhoneNumber(android.content.Context p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "phoneNumber");
        try {
            android.os.Bundle v4_1 = new android.os.Bundle();
            String v5 = com.yunke.auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5, "TAG");
            com.yunke.auxiliary.util.LogUtil.i(v5, new StringBuilder("phoneNumber=").append(p10).toString());
            v4_1.putString("phoneNumber", p10);
            kotlin.Unit v9_1 = p9.getContentResolver();
            StringBuilder v2_3 = 0;
        } catch (kotlin.Unit v9_5) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v9_5));
            kotlin.Unit v9_7 = com.yunke.auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_7, "TAG");
            com.yunke.auxiliary.util.LogUtil.e(v9_7, new StringBuilder("phoneNumber333=").append(p10).toString());
            return p10;
        }
        if (v9_1 != null) {
            v2_3 = v9_1.call(com.yunke.auxiliary.util.YunkeUtil.PROVIDER_URI, "getUnMaskPhoneNumber", 0, v4_1);
        }
        if (v2_3 == null) {
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            v9_7 = com.yunke.auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_7, "TAG");
            com.yunke.auxiliary.util.LogUtil.e(v9_7, new StringBuilder("phoneNumber333=").append(p10).toString());
            return p10;
        } else {
            kotlin.Unit v9_4 = String.valueOf(v2_3.getString("phoneNumber"));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5, "TAG");
            com.yunke.auxiliary.util.LogUtil.i(v5, new StringBuilder("phone=").append(v9_4).toString());
            return v9_4;
        }
    }

    public final void grantRuntimePermissionKeepAlive(android.content.Context p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        try {
            android.os.Bundle v1_3 = new android.os.Bundle();
            android.os.Bundle v2_2 = com.yunke.auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "TAG");
            com.yunke.auxiliary.util.LogUtil.i(v2_2, "grantRuntimePermissionKeepAlive");
            v1_3.putString("packageName", p5.getPackageName());
            Object v5_1 = p5.getContentResolver();
            android.os.Bundle v2_1 = 0;
        } catch (Object v5_2) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_2));
            return;
        }
        if (v5_1 != null) {
            v2_1 = v5_1.call(com.yunke.auxiliary.util.YunkeUtil.PROVIDER_URI, "grantRuntimePermissionKeepAlive", 0, v1_3);
        }
        kotlin.Result.constructor-impl(v2_1);
        return;
    }

    public final String hidePhoneNumberSafe(String p7)
    {
        if ((p7 != null) && (this.isHidePhone())) {
            if (this.isNumericTrimmed(p7)) {
                if (p7.length() < 11) {
                    if (p7.length() > 7) {
                        StringBuilder v0_2 = p7.substring(0, 3);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "substring(...)");
                        String v7_1 = p7.substring((p7.length() - 4));
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "substring(...)");
                        return new StringBuilder().append(v0_2).append("****").append(v7_1).toString();
                    }
                } else {
                    StringBuilder v0_5 = p7.substring(0, 3);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "substring(...)");
                    String v7_4 = p7.substring((p7.length() - 4));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "substring(...)");
                    return new StringBuilder().append(v0_5).append("****").append(v7_4).toString();
                }
            }
        } else {
            if (p7 == null) {
                p7 = "";
            }
        }
        return p7;
    }

    public final boolean isEnableAIAuxiliary()
    {
        String v0_7 = this.getPhoneConfig(com.yunke.auxiliary.AuxiliaryUtil.getContext());
        if (((CharSequence) v0_7).length() != 0) {
            try {
                if (new org.json.JSONObject(v0_7).optInt("ai_aid", 0) != 1) {
                    return 0;
                } else {
                    return 1;
                }
            } catch (String v0_3) {
                String v1_3 = com.yunke.auxiliary.util.YunkeUtil.TAG;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "TAG");
                com.yunke.auxiliary.util.LogUtil.w(v1_3, new StringBuilder("isEnableAIAuxiliary 解析失败: ").append(v0_3.getMessage()).toString());
                return 0;
            }
        } else {
            String v0_8 = com.yunke.auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "TAG");
            com.yunke.auxiliary.util.LogUtil.w(v0_8, "isEnableAIAuxiliary null");
            return 0;
        }
    }

    public final boolean isNumericTrimmed(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "input");
        int v4_5 = ((CharSequence) kotlin.text.StringsKt.trim(((CharSequence) p4)).toString());
        if (v4_5.length() > 0) {
            int v0_1 = 0;
            while (v0_1 < v4_5.length()) {
                if (Character.isDigit(v4_5.charAt(v0_1))) {
                    v0_1++;
                }
            }
            return 1;
        }
        return 0;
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
        if ((p6 != null) && (((CharSequence) p6).length() > 0)) {
            android.content.Intent v0_5 = new android.content.Intent();
            if (!(p5 instanceof android.app.Activity)) {
                v0_5.setFlags(268435456);
            }
            v0_5.setComponent(new android.content.ComponentName("com.yunke.enterprisep", "com.yunke.enterprisep.module_phone.activity.PContactsDetailsActivity"));
            v0_5.putExtra("number", p6);
            p5.startActivity(v0_5);
        }
        return;
    }

    public final void jumpToPCreateContactsActivity(android.content.Context p5, String p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        android.content.Intent v0_2 = new android.content.Intent();
        if (!(p5 instanceof android.app.Activity)) {
            v0_2.setFlags(268435456);
        }
        v0_2.setComponent(new android.content.ComponentName("com.yunke.enterprisep", "com.yunke.enterprisep.module_phone.activity.PCreateContactsActivity"));
        v0_2.putExtra("type", p7);
        v0_2.putExtra("number", p6);
        p5.startActivity(v0_2);
        return;
    }

    public final void setPopWindowShow(android.content.Context p7, boolean p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        try {
            StringBuilder v2_4 = new android.os.Bundle();
            v2_4.putBoolean("dontPopWindow", (p8 ^ 1));
            String v7_1 = p7.getContentResolver();
        } catch (String v7_2) {
            v7_2.printStackTrace();
            String v8_1 = com.yunke.auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "TAG");
            com.yunke.auxiliary.util.LogUtil.e(v8_1, new StringBuilder("setPopWindowShow()  异常 > ").append(v7_2).toString());
            return;
        }
        if (v7_1 != null) {
            v7_1.call(com.yunke.auxiliary.util.YunkeUtil.PROVIDER_URI, "setPopWindow", 0, v2_4);
        }
        String v7_5 = com.yunke.auxiliary.util.YunkeUtil.TAG;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_5, "TAG");
        com.yunke.auxiliary.util.LogUtil.w(v7_5, new StringBuilder("setPopWindowShow is ").append(p8).toString());
        return;
    }

    public final void startLanTu(android.content.Context p6, String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        try {
            String v2_1 = com.yunke.auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "TAG");
            com.yunke.auxiliary.util.LogUtil.w(v2_1, new StringBuilder("跳转到岚图：phone=").append(p7).append(" url=").append(p8).toString());
            android.content.Intent v1_5 = new android.content.Intent();
        } catch (String v6_1) {
            int v7_6 = com.yunke.auxiliary.util.YunkeUtil.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_6, "TAG");
            com.yunke.auxiliary.util.LogUtil.w(v7_6, new StringBuilder("跳转到岚图   异常： ").append(v6_1).toString());
            v6_1.printStackTrace();
            return;
        }
        if ((p8 == null) || (((CharSequence) p8).length() <= 0)) {
            v1_5.setComponent(new android.content.ComponentName("com.yunke.dialer", "com.android.dialer.DialtactsActivity"));
            v1_5.putExtra("number", p7);
        } else {
            v1_5.putExtra("url", p8);
            v1_5.setComponent(new android.content.ComponentName("com.yunke.enterprisep", "com.yunke.enterprisep.module_phone.activity.CommonH5Activtiy"));
        }
        if (!(p6 instanceof android.app.Activity)) {
            v1_5.setFlags(335544320);
        }
        p6.startActivity(v1_5);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "TAG");
        com.yunke.auxiliary.util.LogUtil.w(v2_1, "跳转到岚图   成功");
        return;
    }
}
