package com.yunke.module_auxiliary.util;
public final class ContactsDataSource {
    public static final com.yunke.module_auxiliary.util.ContactsDataSource INSTANCE;
    private static final String TAG;
    private static final String URI_CALL_ID;
    private static final String[] hwProjection;

    public static ContactsDataSource()
    {
        com.yunke.module_auxiliary.util.ContactsDataSource.INSTANCE = new com.yunke.module_auxiliary.util.ContactsDataSource();
        com.yunke.module_auxiliary.util.ContactsDataSource.TAG = "ContactsDataSource";
        String v3 = "number";
        String v5 = "data_usage";
        String v7 = "post_dial_digits";
        com.yunke.module_auxiliary.util.ContactsDataSource.hwProjection = new String[] {"_id", "subscription_id"});
        com.yunke.module_auxiliary.util.ContactsDataSource.URI_CALL_ID = "com.yunke.enterprisep.contentprovider/pushcallid";
        return;
    }

    private ContactsDataSource()
    {
        return;
    }

    public static final synthetic Object access$getUnMaskPhoneNumber(com.yunke.module_auxiliary.util.ContactsDataSource p0, android.content.Context p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.getUnMaskPhoneNumber(p1, p2, p3);
    }

    private final Object getUnMaskPhoneNumber(android.content.Context p1, String p2, kotlin.coroutines.Continuation p3)
    {
        if (!kotlin.text.StringsKt.o(p2, "*")) {
            return p2;
        } else {
            return com.yunke.module_auxiliary.util.YunkeUtil.INSTANCE.getUnMaskPhoneNumber(p1, p2);
        }
    }

    public final Object getLastCallLog(android.content.Context p44, kotlin.coroutines.Continuation p45)
    {
        String v2_1;
        if (!(p45 instanceof com.yunke.module_auxiliary.util.ContactsDataSource$getLastCallLog$1)) {
            v2_1 = new com.yunke.module_auxiliary.util.ContactsDataSource$getLastCallLog$1(this, p45);
        } else {
            v2_1 = ((com.yunke.module_auxiliary.util.ContactsDataSource$getLastCallLog$1) p45);
            com.yunke.module_auxiliary.util.ContactsDataSource v3_2 = ((com.yunke.module_auxiliary.util.ContactsDataSource$getLastCallLog$1) p45).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.module_auxiliary.util.ContactsDataSource$getLastCallLog$1) p45).label = (v3_2 - -2147483648);
            }
        }
        com.yunke.module_auxiliary.http.bean.CallLogBean v4_0;
        android.database.Cursor v5_0;
        Object v0_12 = v2_1.result;
        com.yunke.module_auxiliary.http.bean.CallLogBean v4_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        android.database.Cursor v5_5 = v2_1.label;
        try {
            if (v5_5 == null) {
                kotlin.ResultKt.throwOnFailure(v0_12);
                android.database.Cursor v5_10 = android.provider.CallLog$Calls.CONTENT_URI.buildUpon().appendQueryParameter("limit", "1").appendQueryParameter("offset", "0").build();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_10, "build(...)");
                android.content.ContentResolver v14 = p44.getContentResolver();
                android.database.Cursor v8_4 = v14.query(v5_10, com.yunke.module_auxiliary.util.ContactsDataSource.hwProjection, "_id  > \'0\'", 0, "_id desc");
                try {
                    if ((v8_4 == null) || ((v8_4.getCount() <= 0) || (!v8_4.moveToNext()))) {
                        if (v8_4 != null) {
                            v8_4.close();
                        }
                    } else {
                        String v9_7 = v8_4.getString(v8_4.getColumnIndex("_id"));
                        String v10_3 = v8_4.getString(v8_4.getColumnIndex("number"));
                        long v11_3 = v8_4.getLong(v8_4.getColumnIndex("date"));
                        com.yunke.module_auxiliary.http.bean.CallLogBean v13_1 = new com.yunke.module_auxiliary.http.bean.CallLogBean;
                        v13_1(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16777215, 0);
                        v13_1.set_id(v9_7);
                        com.yunke.module_auxiliary.util.ContactsDataSource v15_2 = new StringBuilder();
                        v15_2.append(v11_3);
                        v13_1.setDate(v15_2.toString());
                        v13_1.setDatelong(v11_3);
                        v13_1.setDatelong(v11_3);
                        if (v11_3 > 0) {
                            v13_1.setDateString(com.yunke.module_auxiliary.util.DateUtil.INSTANCE.formatTimeFromTimestamp(v11_3));
                        }
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v10_3);
                        v2_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p44);
                        v2_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable("_id  > \'0\'");
                        v2_1.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v5_10);
                        v2_1.L$3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v14);
                        v2_1.L$4 = v8_4;
                        v2_1.L$5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v8_4);
                        v2_1.L$6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v9_7);
                        v2_1.L$7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v10_3);
                        v2_1.L$8 = v13_1;
                        v2_1.I$0 = 0;
                        v2_1.J$0 = v11_3;
                        v2_1.label = 1;
                        v0_12 = com.yunke.module_auxiliary.util.ContactsDataSource.INSTANCE.getUnMaskPhoneNumber(p44, v10_3, v2_1);
                        if (v0_12 != v4_2) {
                            v5_0 = v8_4;
                            v4_0 = v13_1;
                            v4_0.setNumber(((String) v0_12));
                            Object v0_16 = com.yunke.module_auxiliary.util.ContactsDataSource.TAG;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_16, "TAG");
                            com.yunke.module_auxiliary.util.LogUtil.i(v0_16, String.valueOf(v4_0));
                            if (v5_0 != null) {
                                v5_0.close();
                            }
                            return v4_0;
                        } else {
                            return v4_2;
                        }
                    }
                } catch (Object v0_2) {
                    v5_0 = v8_4;
                    String v2_4 = com.yunke.module_auxiliary.util.ContactsDataSource.TAG;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "TAG");
                    Object v0_17 = v0_2.getMessage();
                    com.yunke.module_auxiliary.http.bean.CallLogBean v4_4 = new StringBuilder("onFailure   ");
                    v4_4.append(v0_17);
                    com.yunke.module_auxiliary.util.LogUtil.e(v2_4, v4_4.toString());
                    if (v5_0 != null) {
                        v5_0.close();
                    }
                } catch (Object v0_1) {
                    v5_0 = v8_4;
                    if (v5_0 != null) {
                        v5_0.close();
                    }
                    throw v0_1;
                }
            } else {
                if (v5_5 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v4_0 = ((com.yunke.module_auxiliary.http.bean.CallLogBean) v2_1.L$8);
                    android.database.Cursor v5 = ((String) v2_1.L$6);
                    v5_0 = ((android.database.Cursor) v2_1.L$4);
                    Object v7 = ((android.net.Uri) v2_1.L$2);
                    String v2 = ((android.content.Context) v2_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_12);
                }
            }
        } catch (Object v0_2) {
        } catch (Object v0_1) {
        }
        return 0;
    }

    public final java.util.Map matchPCCallId(android.content.Context p18, String p19, long p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "context");
        String v6_1 = com.yunke.module_auxiliary.util.ContactsDataSource.TAG;
        java.util.HashMap v8_0 = new StringBuilder("matchPCCallId number=");
        v8_0.append(p19);
        v8_0.append(" start=");
        v8_0.append(p20);
        com.elvishew.xlog.XLog$Log.d(v6_1, v8_0.toString());
        java.util.HashMap v8_3 = new java.util.HashMap();
        try {
            android.net.Uri v11_1 = new StringBuilder("matchPCCallId number=");
            v11_1.append(p19);
            v11_1.append(" start=");
            v11_1.append(p20);
            com.elvishew.xlog.XLog$Log.d(v6_1, v11_1.toString());
            android.content.ContentResolver v10_1 = p18.getContentResolver();
            android.net.Uri v11_2 = android.net.Uri.parse(com.yunke.module_auxiliary.util.ContactsDataSource.URI_CALL_ID);
            String[] v14 = new String[3];
            v14[0] = p19;
            v14[1] = String.valueOf(p20);
            v14[2] = String.valueOf((p20 - 90000));
            String v1_3 = v10_1.query(v11_2, new String[] {"CALL_ID", "CLUEID"}), "PHONE=? and START_TIME < ? and START_TIME >= ?", v14, "START_TIME desc");
        } catch (String v0_1) {
            String v2_3 = new StringBuilder("matchPCCallId caught >  ");
            v2_3.append(v0_1);
            com.elvishew.xlog.XLog$Log.d(com.yunke.module_auxiliary.util.ContactsDataSource.TAG, v2_3.toString(), v0_1);
            String v1_7 = new StringBuilder("matchPCCallId callId >  ");
            v1_7.append(v8_3);
            com.elvishew.xlog.XLog$Log.d(com.yunke.module_auxiliary.util.ContactsDataSource.TAG, v1_7.toString());
            return v8_3;
        }
        if ((v1_3 == null) || (!v1_3.moveToNext())) {
            v1_7 = new StringBuilder("matchPCCallId callId >  ");
            v1_7.append(v8_3);
            com.elvishew.xlog.XLog$Log.d(com.yunke.module_auxiliary.util.ContactsDataSource.TAG, v1_7.toString());
            return v8_3;
        } else {
            String v2_6 = v1_3.getString(v1_3.getColumnIndex("CALL_ID"));
            String v1_5 = v1_3.getString(v1_3.getColumnIndex("CLUEID"));
            v8_3.put("phone", p19);
            v8_3.put("callId", v2_6);
            v8_3.put("clueId", v1_5);
            String v0_5 = new StringBuilder("matchPCCallId callId=");
            v0_5.append(v2_6);
            com.elvishew.xlog.XLog$Log.d(v6_1, v0_5.toString());
            v1_7 = new StringBuilder("matchPCCallId callId >  ");
            v1_7.append(v8_3);
            com.elvishew.xlog.XLog$Log.d(com.yunke.module_auxiliary.util.ContactsDataSource.TAG, v1_7.toString());
            return v8_3;
        }
    }
}
