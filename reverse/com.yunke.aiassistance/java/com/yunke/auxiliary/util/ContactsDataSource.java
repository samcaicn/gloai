package com.yunke.auxiliary.util;
public final class ContactsDataSource {
    public static final com.yunke.auxiliary.util.ContactsDataSource INSTANCE;
    private static final String TAG;
    private static final String URI_CALL_ID;
    private static final String[] hwProjection;

    static ContactsDataSource()
    {
        com.yunke.auxiliary.util.ContactsDataSource.INSTANCE = new com.yunke.auxiliary.util.ContactsDataSource();
        com.yunke.auxiliary.util.ContactsDataSource.TAG = "ContactsDataSource";
        String v0_5 = new String[8];
        v0_5[0] = "_id";
        v0_5[1] = "type";
        v0_5[2] = "number";
        v0_5[3] = "date";
        v0_5[4] = "data_usage";
        v0_5[5] = "geocoded_location";
        v0_5[6] = "post_dial_digits";
        v0_5[7] = "subscription_id";
        com.yunke.auxiliary.util.ContactsDataSource.hwProjection = v0_5;
        com.yunke.auxiliary.util.ContactsDataSource.URI_CALL_ID = "com.yunke.enterprisep.contentprovider/pushcallid";
        return;
    }

    private ContactsDataSource()
    {
        return;
    }

    public static final synthetic Object access$getUnMaskPhoneNumber(com.yunke.auxiliary.util.ContactsDataSource p0, android.content.Context p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.getUnMaskPhoneNumber(p1, p2, p3);
    }

    private final Object getUnMaskPhoneNumber(android.content.Context p5, String p6, kotlin.coroutines.Continuation p7)
    {
        if (!kotlin.text.StringsKt.contains$default(((CharSequence) p6), ((CharSequence) "*"), 0, 2, 0)) {
            return p6;
        } else {
            return com.yunke.auxiliary.util.YunkeUtil.INSTANCE.getUnMaskPhoneNumber(p5, p6);
        }
    }

    public final Object getLastCallLog(android.content.Context p40, kotlin.coroutines.Continuation p41)
    {
        StringBuilder v2_2;
        if (!(p41 instanceof com.yunke.auxiliary.util.ContactsDataSource$getLastCallLog$1)) {
            v2_2 = new com.yunke.auxiliary.util.ContactsDataSource$getLastCallLog$1(this, p41);
        } else {
            v2_2 = ((com.yunke.auxiliary.util.ContactsDataSource$getLastCallLog$1) p41);
            if ((((com.yunke.auxiliary.util.ContactsDataSource$getLastCallLog$1) p41).label & -2147483648) == 0) {
            } else {
                ((com.yunke.auxiliary.util.ContactsDataSource$getLastCallLog$1) p41).label = (((com.yunke.auxiliary.util.ContactsDataSource$getLastCallLog$1) p41).label - -2147483648);
            }
        }
        com.yunke.auxiliary.http.bean.CallLogBean v4_0;
        StringBuilder v2_1;
        Object v0_11 = v2_2.result;
        com.yunke.auxiliary.http.bean.CallLogBean v4_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v5_3 = v2_2.label;
        try {
            if (v5_3 == null) {
                kotlin.ResultKt.throwOnFailure(v0_11);
                long v9_0 = android.provider.CallLog$Calls.CONTENT_URI.buildUpon().appendQueryParameter("limit", "1").appendQueryParameter("offset", "0").build();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_0, "build(...)");
                String v8_2 = p40.getContentResolver();
                StringBuilder v5_6 = v8_2.query(v9_0, com.yunke.auxiliary.util.ContactsDataSource.hwProjection, "_id  > \'0\'", 0, "_id desc");
                try {
                    if ((v8_2 == null) || ((v5_6 == null) || ((v5_6.getCount() <= 0) || (!v5_6.moveToNext())))) {
                        if (v5_6 != null) {
                            v5_6.close();
                        }
                    } else {
                        Object v0_31 = v5_6.getString(v5_6.getColumnIndex("_id"));
                        String v8_5 = v5_6.getString(v5_6.getColumnIndex("number"));
                        long v9_3 = v5_6.getLong(v5_6.getColumnIndex("date"));
                        com.yunke.auxiliary.http.bean.CallLogBean v11_0 = new com.yunke.auxiliary.http.bean.CallLogBean(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16777215, 0);
                        v11_0.set_id(v0_31);
                        v11_0.setDate(new StringBuilder().append(v9_3).toString());
                        v11_0.setDatelong(v9_3);
                        v11_0.setDatelong(v9_3);
                        if (v9_3 > 0) {
                            v11_0.setDateString(com.yunke.auxiliary.util.DateUtil.INSTANCE.formatTimeFromTimestamp(v9_3));
                        }
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v8_5);
                        v2_2.L$0 = v5_6;
                        v2_2.L$1 = v11_0;
                        v2_2.label = 1;
                        v0_11 = com.yunke.auxiliary.util.ContactsDataSource.INSTANCE.getUnMaskPhoneNumber(p40, v8_5, v2_2);
                        if (v0_11 != v4_3) {
                            v2_1 = v5_6;
                            v4_0 = v11_0;
                            v4_0.setNumber(((String) v0_11));
                            Object v0_17 = com.yunke.auxiliary.util.ContactsDataSource.TAG;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_17, "TAG");
                            com.yunke.auxiliary.util.LogUtil.i(v0_17, String.valueOf(v4_0));
                            if (v2_1 != null) {
                                v2_1.close();
                            }
                            return v4_0;
                        } else {
                            return v4_3;
                        }
                    }
                } catch (Object v0_9) {
                    v2_1 = v5_6;
                    com.yunke.auxiliary.http.bean.CallLogBean v4_2 = com.yunke.auxiliary.util.ContactsDataSource.TAG;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "TAG");
                    com.yunke.auxiliary.util.LogUtil.e(v4_2, new StringBuilder("onFailure   ").append(v0_9.getMessage()).toString());
                    if (v2_1 != null) {
                        v2_1.close();
                    }
                } catch (Object v0_8) {
                    v2_1 = v5_6;
                    if (v2_1 != null) {
                        v2_1.close();
                    }
                    throw v0_8;
                }
            } else {
                if (v5_3 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v4_0 = ((com.yunke.auxiliary.http.bean.CallLogBean) v2_2.L$1);
                    v2_1 = ((android.database.Cursor) v2_2.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_11);
                }
            }
        } catch (Object v0_9) {
        } catch (Object v0_8) {
        }
        return 0;
    }

    public final java.util.Map matchPCCallId(android.content.Context p19, String p20, long p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "context");
        String v6_1 = com.yunke.auxiliary.util.ContactsDataSource.TAG;
        com.elvishew.xlog.XLog$Log.d(v6_1, new StringBuilder("matchPCCallId number=").append(p20).append(" start=").append(p21).toString());
        java.util.Map v8_7 = ((java.util.Map) new java.util.HashMap());
        try {
            com.elvishew.xlog.XLog$Log.d(v6_1, new StringBuilder("matchPCCallId number=").append(p20).append(" start=").append(p21).toString());
            android.content.ContentResolver v10_1 = p19.getContentResolver();
            String[] v12 = new String[2];
            v12[0] = "CALL_ID";
            v12[1] = "CLUEID";
            String v15_1 = new String[3];
            v15_1[0] = p20;
            v15_1[1] = String.valueOf(p21);
            v15_1[2] = String.valueOf((p21 - 90000));
            String v1_7 = v10_1.query(android.net.Uri.parse(com.yunke.auxiliary.util.ContactsDataSource.URI_CALL_ID), v12, "PHONE=? and START_TIME < ? and START_TIME >= ?", v15_1, "START_TIME desc");
        } catch (String v0_2) {
            com.elvishew.xlog.XLog$Log.d(com.yunke.auxiliary.util.ContactsDataSource.TAG, new StringBuilder("matchPCCallId caught >  ").append(v0_2).toString(), ((Throwable) v0_2));
            com.elvishew.xlog.XLog$Log.d(com.yunke.auxiliary.util.ContactsDataSource.TAG, new StringBuilder("matchPCCallId callId >  ").append(v8_7).toString());
            return v8_7;
        }
        if ((v1_7 == null) || (!v1_7.moveToNext())) {
            com.elvishew.xlog.XLog$Log.d(com.yunke.auxiliary.util.ContactsDataSource.TAG, new StringBuilder("matchPCCallId callId >  ").append(v8_7).toString());
            return v8_7;
        } else {
            String v2_7 = v1_7.getString(v1_7.getColumnIndex("CALL_ID"));
            String v1_9 = v1_7.getString(v1_7.getColumnIndex("CLUEID"));
            v8_7.put("phone", p20);
            v8_7.put("callId", v2_7);
            v8_7.put("clueId", v1_9);
            com.elvishew.xlog.XLog$Log.d(v6_1, new StringBuilder("matchPCCallId callId=").append(v2_7).toString());
            com.elvishew.xlog.XLog$Log.d(com.yunke.auxiliary.util.ContactsDataSource.TAG, new StringBuilder("matchPCCallId callId >  ").append(v8_7).toString());
            return v8_7;
        }
    }
}
