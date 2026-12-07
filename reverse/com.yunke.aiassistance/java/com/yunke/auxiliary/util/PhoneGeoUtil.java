package com.yunke.auxiliary.util;
public final class PhoneGeoUtil {
    public static final com.yunke.auxiliary.util.PhoneGeoUtil INSTANCE;

    static PhoneGeoUtil()
    {
        com.yunke.auxiliary.util.PhoneGeoUtil.INSTANCE = new com.yunke.auxiliary.util.PhoneGeoUtil();
        return;
    }

    private PhoneGeoUtil()
    {
        return;
    }

    private final boolean checkLandLine(String p2)
    {
        return java.util.regex.Pattern.matches("^(0\\d{2,3}[-]?)?\\d{7,8}$", ((CharSequence) p2));
    }

    private final boolean checkMobile(String p2)
    {
        return java.util.regex.Pattern.matches("(\\+\\d+)?1[3456789]\\d{9}$", ((CharSequence) p2));
    }

    public final void ensurePhoneDb(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.Unit v0_6 = new java.io.File(p8.getExternalCacheDir(), "phone.db");
        if (!v0_6.exists()) {
            try {
                kotlin.Unit v8_3 = ((java.io.Closeable) p8.getAssets().open("phone.db"));
                try {
                    Throwable v1_2 = ((java.io.InputStream) v8_3);
                    java.io.Closeable v2_2 = ((java.io.Closeable) new java.io.FileOutputStream(v0_6));
                    try {
                        kotlin.Unit v0_3 = ((java.io.FileOutputStream) v2_2);
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
                        kotlin.io.ByteStreamsKt.copyTo$default(v1_2, ((java.io.OutputStream) v0_3), 0, 2, 0);
                        v0_3.flush();
                    } catch (kotlin.Unit v0_4) {
                        try {
                            throw v0_4;
                        } catch (Throwable v1_3) {
                            kotlin.io.CloseableKt.closeFinally(v2_2, v0_4);
                            throw v1_3;
                        }
                    }
                    kotlin.io.CloseableKt.closeFinally(v2_2, 0);
                    kotlin.io.CloseableKt.closeFinally(v8_3, 0);
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    return;
                } catch (kotlin.Unit v0_5) {
                    try {
                        throw v0_5;
                    } catch (Throwable v1_5) {
                        kotlin.io.CloseableKt.closeFinally(v8_3, v0_5);
                        throw v1_5;
                    }
                }
            } catch (kotlin.Unit v8_5) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v8_5));
            }
        }
        return;
    }

    public final String formatNumber(String p13)
    {
        if ((((CharSequence) p13) != null) && (!kotlin.text.StringsKt.isBlank(((CharSequence) p13)))) {
            String v13_2 = kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.trim(((CharSequence) p13)).toString(), " ", "", 0, 4, 0), "-", "", 0, 4, 0);
            if ((kotlin.text.StringsKt.startsWith$default(v13_2, "+86", 0, 2, 0)) && (v13_2.length() > 11)) {
                v13_2 = kotlin.text.StringsKt.removePrefix(v13_2, ((CharSequence) "+86"));
            }
            if ((kotlin.text.StringsKt.startsWith$default(v13_2, "86", 0, 2, 0)) && (v13_2.length() > 11)) {
                v13_2 = kotlin.text.StringsKt.removePrefix(v13_2, ((CharSequence) "86"));
            }
            if (kotlin.text.StringsKt.startsWith$default(v13_2, "+", 0, 2, 0)) {
                v13_2 = kotlin.text.StringsKt.removePrefix(v13_2, ((CharSequence) "+"));
            }
            return v13_2;
        } else {
            return "";
        }
    }

    public final String getGeocodedLocationFor(android.content.Context p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        kotlin.Result$Companion v10_8 = this.formatNumber(p10);
        String v1 = "";
        if (((CharSequence) v10_8).length() != 0) {
            if ((this.checkMobile(v10_8)) && (v10_8.length() >= 7)) {
                Object v0_7 = new java.io.File(p9.getExternalCacheDir(), "phone.db");
                if (v0_7.exists()) {
                    kotlin.Unit v4_0 = 0;
                    try {
                        Object v0_9 = android.database.sqlite.SQLiteDatabase.openDatabase(v0_7.getAbsolutePath(), 0, 1);
                        try {
                            com.yunke.auxiliary.util.PhoneGeoUtil v3_8 = v10_8.substring(0, 7);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "substring(...)");
                            String v5_9 = new String[1];
                            v5_9[0] = v3_8;
                            com.yunke.auxiliary.util.PhoneGeoUtil v3_7 = v0_9.rawQuery("select province, city from phone where phone = ?", v5_9);
                        } catch (Throwable) {
                            v3_7 = 0;
                            try {
                                com.yunke.auxiliary.util.PhoneGeoUtil v3_0;
                                if (v3_7 == null) {
                                    v3_0 = 0;
                                    kotlin.Result.constructor-impl(v3_0);
                                } else {
                                    v3_7.close();
                                    v3_0 = kotlin.Unit.INSTANCE;
                                }
                            } catch (com.yunke.auxiliary.util.PhoneGeoUtil v3_1) {
                                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_1));
                            }
                            if (v0_9 != null) {
                                v0_9.close();
                                v4_0 = kotlin.Unit.INSTANCE;
                            }
                            kotlin.Result.constructor-impl(v4_0);
                        }
                        if (v3_7.moveToFirst()) {
                            String v5_5 = v3_7.getString(v3_7.getColumnIndex("province"));
                        }
                        try {
                            com.yunke.auxiliary.util.PhoneGeoUtil v3_9;
                            if (v3_7 == null) {
                                v3_9 = 0;
                                kotlin.Result.constructor-impl(v3_9);
                            } else {
                                v3_7.close();
                                v3_9 = kotlin.Unit.INSTANCE;
                            }
                        } catch (com.yunke.auxiliary.util.PhoneGeoUtil v3_10) {
                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_10));
                        }
                        if (v0_9 != null) {
                            v0_9.close();
                            v4_0 = kotlin.Unit.INSTANCE;
                        }
                        kotlin.Result.constructor-impl(v4_0);
                    } catch (Throwable) {
                        v0_9 = 0;
                        v3_7 = 0;
                    } catch (Object v0_2) {
                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_2));
                    }
                }
            }
            Object v0_4 = com.google.i18n.phonenumbers.geocoding.PhoneNumberOfflineGeocoder.getInstance();
            try {
                kotlin.Result$Companion v10_2 = com.google.i18n.phonenumbers.PhoneNumberUtil.getInstance().parse(((CharSequence) v10_8), "CN");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_2, "parse(...)");
                Object v9_5 = v0_4.getDescriptionForNumber(v10_2, p9.getResources().getConfiguration().getLocales().get(0));
                kotlin.Result$Companion v10_4 = ((CharSequence) v9_5);
            } catch (Throwable) {
                return v1;
            }
            if (v10_4 == null) {
                return v1;
            } else {
                if (!kotlin.text.StringsKt.isBlank(v10_4)) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v9_5, "null")) {
                        v1 = v9_5;
                        return v1;
                    } else {
                        return v1;
                    }
                } else {
                    return v1;
                }
            }
        } else {
            return "";
        }
    }
}
