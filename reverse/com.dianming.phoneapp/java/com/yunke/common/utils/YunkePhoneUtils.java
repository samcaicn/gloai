package com.yunke.common.utils;
public final class YunkePhoneUtils {
    public static final com.yunke.common.utils.YunkePhoneUtils a;

    static YunkePhoneUtils()
    {
        com.yunke.common.utils.YunkePhoneUtils.a = new com.yunke.common.utils.YunkePhoneUtils();
        return;
    }

    private YunkePhoneUtils()
    {
        return;
    }

    private final boolean a(android.content.Context p3)
    {
        int v0 = 0;
        try {
            int v3_2 = p3.getPackageManager().getPackageInfo("com.yunke.enterprisep.miui", 0);
        } catch (Exception) {
            v3_2 = 0;
        }
        if (v3_2 != 0) {
            v0 = 1;
        }
        return v0;
    }

    private final boolean b()
    {
        boolean v0_0 = android.os.Build.DISPLAY;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "systemBuildVersion");
        String v1_8 = java.util.Locale.getDefault();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "getDefault()");
        String v1_14 = v0_0.toLowerCase(v1_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_14, "this as java.lang.String).toLowerCase(locale)");
        if (!kotlin.text.StringsKt.contains$default(v1_14, "yunke", 0, 2, 0)) {
            String v1_2 = java.util.Locale.getDefault();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getDefault()");
            String v1_3 = v0_0.toLowerCase(v1_2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "this as java.lang.String).toLowerCase(locale)");
            if (!kotlin.text.StringsKt.contains$default(v1_3, "vipkid", 0, 2, 0)) {
                String v1_5 = java.util.Locale.getDefault();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "getDefault()");
                String v1_6 = v0_0.toLowerCase(v1_5);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "this as java.lang.String).toLowerCase(locale)");
                if (!kotlin.text.StringsKt.contains$default(v1_6, "tojoy", 0, 2, 0)) {
                    String v1_9 = java.util.Locale.getDefault();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "getDefault()");
                    String v1_10 = v0_0.toLowerCase(v1_9);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "this as java.lang.String).toLowerCase(locale)");
                    if (!kotlin.text.StringsKt.contains$default(v1_10, "tjoy", 0, 2, 0)) {
                        String v1_12 = java.util.Locale.getDefault();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_12, "getDefault()");
                        boolean v0_1 = v0_0.toLowerCase(v1_12);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "this as java.lang.String).toLowerCase(locale)");
                        if (!kotlin.text.StringsKt.contains$default(v0_1, "olympus", 0, 2, 0)) {
                            boolean v0_3 = android.os.Build.DEVICE;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "DEVICE");
                            java.util.Locale v8_4 = java.util.Locale.getDefault();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "getDefault()");
                            boolean v0_4 = v0_3.toLowerCase(v8_4);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "this as java.lang.String).toLowerCase(locale)");
                            if (!kotlin.text.StringsKt.contains$default(v0_4, "olympus", 0, 2, 0)) {
                                return 0;
                            } else {
                                return 1;
                            }
                        } else {
                            return 1;
                        }
                    } else {
                        return 1;
                    }
                } else {
                    return 1;
                }
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    private final String d(android.content.Context p9)
    {
        boolean v0_1 = com.yunke.util.b.e();
        if (android.text.TextUtils.isEmpty(v0_1)) {
            android.database.Cursor v9_1 = p9.getContentResolver().query(android.net.Uri.parse("content://com.android.dialer.deviceInfo/deviceInfo"), 0, 0, 0, 0);
            if ((v9_1 != null) && (v9_1.moveToNext())) {
                boolean v0_4 = v9_1.getString(v9_1.getColumnIndex("imei1"));
                boolean v2_2 = v9_1.getString(v9_1.getColumnIndex("imei2"));
                v9_1.getString(v9_1.getColumnIndex("meid"));
                if (!v0_4) {
                    if ((!v2_2) || (android.text.TextUtils.isEmpty(v2_2))) {
                        v0_4 = "";
                    } else {
                        v0_4 = v2_2;
                    }
                } else {
                    if (!v2_2) {
                        if (android.text.TextUtils.isEmpty(v0_4)) {
                        } else {
                        }
                    } else {
                        if (android.text.TextUtils.isEmpty(v2_2)) {
                            if (android.text.TextUtils.isEmpty(v0_4)) {
                            } else {
                            }
                        }
                        if (v0_4.compareTo(v2_2) >= 0) {
                        } else {
                        }
                    }
                }
                if (!android.text.TextUtils.isEmpty(v0_4)) {
                    v9_1.close();
                    return v0_4;
                }
            }
            if (v9_1 == null) {
                return "";
            } else {
                v9_1.close();
                return "";
            }
        } else {
            return v0_1;
        }
    }

    public final boolean c(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        if ((!this.b()) && (!this.a(p2))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void e(android.content.Context p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        if (android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.h("key_miui_imei", ""))) {
            android.content.Intent v0_1 = this.d(p6);
            String v3_1 = new StringBuilder();
            v3_1.append("-----getYunkeImei----");
            v3_1.append(v0_1);
            com.yunke.util.LogUtils.a.c(v3_1.toString());
            if (android.text.TextUtils.isEmpty(v0_1)) {
                android.content.Intent v0_5 = new android.content.Intent("com.yunke.imei.request");
                v0_5.setFlags(268435456);
                v0_5.setPackage("com.yunke.enterprisep.miui");
                p6.sendBroadcast(v0_5);
            } else {
                com.yunke.common.utils.b0.s("key_miui_imei", this.d(p6));
                return;
            }
        }
        return;
    }

    public final com.yunke.common.net.entity.APPUser f(android.content.Context p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "context");
        try {
            com.yunke.common.net.entity.APPUser v0_2 = new com.yunke.common.net.entity.APPUser();
            android.net.Uri v3 = android.net.Uri.parse("content://com.yunke.enterprisep.contentprovider/LOGIN_MODEL");
            android.content.ContentResolver v2 = p12.getContentResolver();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "context.contentResolver");
            int v6 = "COMPANY";
            String v8 = "PHONE";
            boolean v12_1 = v2.query(v3, new String[] {"ID", "HEAD_URL"}), 0, 0, 0);
        } catch (Exception) {
            return 0;
        }
        if (v12_1) {
            if (v12_1.moveToFirst()) {
                v0_2.setUserId(v12_1.getString(v12_1.getColumnIndex("ID")));
                v0_2.setToken(v12_1.getString(v12_1.getColumnIndex("TOKEN")));
                v0_2.setCompanyCode(v12_1.getString(v12_1.getColumnIndex("COMPANY")));
                v0_2.setName(v12_1.getString(v12_1.getColumnIndex("NAME")));
                v0_2.setPhone(v12_1.getString(v12_1.getColumnIndex("PHONE")));
                v0_2.setBindState(v12_1.getString(v12_1.getColumnIndex("BIND_STATE")));
                v0_2.setHeadUrl(v12_1.getString(v12_1.getColumnIndex("HEAD_URL")));
            }
            v12_1.close();
        }
        if ((android.text.TextUtils.isEmpty(v0_2.getUserId())) || (android.text.TextUtils.isEmpty(v0_2.getToken()))) {
            return 0;
        } else {
            return v0_2;
        }
    }
}
