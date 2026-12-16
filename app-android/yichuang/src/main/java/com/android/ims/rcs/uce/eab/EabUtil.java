package com.android.ims.rcs.uce.eab;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Log;
import com.android.ims.rcs.uce.eab.EabProvider;
import com.android.ims.rcs.uce.util.UceUtils;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_27_039.dex */
public class EabUtil {
    private static final String LOG_TAG = UceUtils.getLogPrefix() + "EabUtil";

    public static String getContactFromEab(Context context, String contact) {
        StringBuilder result = new StringBuilder();
        try {
            Cursor cursor = context.getContentResolver().query(EabProvider.CONTACT_URI, new String[]{EabProvider.ContactColumns.PHONE_NUMBER, EabProvider.ContactColumns.RAW_CONTACT_ID, EabProvider.ContactColumns.CONTACT_ID, EabProvider.ContactColumns.DATA_ID}, "phone_number=?", new String[]{contact}, null);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        result.append(cursor.getString(cursor.getColumnIndex(EabProvider.ContactColumns.PHONE_NUMBER)));
                        result.append(",");
                        result.append(cursor.getString(cursor.getColumnIndex(EabProvider.ContactColumns.RAW_CONTACT_ID)));
                        result.append(",");
                        result.append(cursor.getString(cursor.getColumnIndex(EabProvider.ContactColumns.CONTACT_ID)));
                        result.append(",");
                        result.append(cursor.getString(cursor.getColumnIndex(EabProvider.ContactColumns.DATA_ID)));
                    }
                } finally {
                }
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (Exception e) {
            Log.w(LOG_TAG, "getEabContactId exception " + e);
        }
        Log.d(LOG_TAG, "getContactFromEab() result: " + ((Object) result));
        return result.toString();
    }

    public static String getCapabilityFromEab(Context context, String contact) {
        StringBuilder result = new StringBuilder();
        try {
            Cursor cursor = context.getContentResolver().query(EabProvider.ALL_DATA_URI, new String[]{EabProvider.ContactColumns.PHONE_NUMBER, "_id", EabProvider.PresenceTupleColumns.REQUEST_TIMESTAMP, "_id", EabProvider.OptionsColumns.REQUEST_TIMESTAMP}, "phone_number=?", new String[]{contact}, null);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        result.append(cursor.getString(cursor.getColumnIndex(EabProvider.ContactColumns.PHONE_NUMBER)));
                        result.append(",");
                        result.append(cursor.getString(cursor.getColumnIndex("_id")));
                        result.append(",");
                        result.append(cursor.getString(cursor.getColumnIndex(EabProvider.PresenceTupleColumns.REQUEST_TIMESTAMP)));
                        result.append(",");
                        result.append(cursor.getString(cursor.getColumnIndex("_id")));
                        result.append(",");
                        result.append(cursor.getString(cursor.getColumnIndex(EabProvider.OptionsColumns.REQUEST_TIMESTAMP)));
                    }
                } finally {
                }
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (Exception e) {
            Log.w(LOG_TAG, "getCapability exception " + e);
        }
        Log.d(LOG_TAG, "getCapabilityFromEab() result: " + ((Object) result));
        return result.toString();
    }

    public static int removeContactFromEab(int subId, String contacts, Context context) {
        List<String> contactList;
        if (TextUtils.isEmpty(contacts) || (contactList = (List) Arrays.stream(contacts.split(",")).collect(Collectors.toList())) == null || contactList.isEmpty()) {
            return -1;
        }
        int count = 0;
        for (String contact : contactList) {
            int contactId = getEabContactId(contact, context);
            if (contactId != -1) {
                int commonId = getEabCommonId(contactId, context);
                count += removeContactCapabilities(contactId, commonId, context);
            }
        }
        return count;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0054, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (r2 == null) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int getEabContactId(java.lang.String r10, android.content.Context r11) {
        /*
            java.lang.String r0 = "_id"
            r1 = -1
            r2 = 0
            java.lang.String r3 = com.android.ims.rcs.uce.eab.EabControllerImpl.formatNumber(r11, r10)
            android.content.ContentResolver r4 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            android.net.Uri r5 = com.android.ims.rcs.uce.eab.EabProvider.CONTACT_URI     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            java.lang.String[] r6 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            java.lang.String r7 = "phone_number=?"
            java.lang.String[] r8 = new java.lang.String[]{r3}     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            r9 = 0
            android.database.Cursor r4 = r4.query(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            r2 = r4
            if (r2 == 0) goto L2f
            boolean r4 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            if (r4 == 0) goto L2f
            int r0 = r2.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            int r0 = r2.getInt(r0)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            r1 = r0
        L2f:
            if (r2 == 0) goto L54
        L31:
            r2.close()
            goto L54
        L35:
            r0 = move-exception
            goto L55
        L37:
            r0 = move-exception
            java.lang.String r4 = com.android.ims.rcs.uce.eab.EabUtil.LOG_TAG     // Catch: java.lang.Throwable -> L35
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L35
            r5.<init>()     // Catch: java.lang.Throwable -> L35
            java.lang.String r6 = "getEabContactId exception "
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L35
            java.lang.StringBuilder r5 = r5.append(r0)     // Catch: java.lang.Throwable -> L35
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L35
            android.util.Log.w(r4, r5)     // Catch: java.lang.Throwable -> L35
            if (r2 == 0) goto L54
            goto L31
        L54:
            return r1
        L55:
            if (r2 == 0) goto L5a
            r2.close()
        L5a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ims.rcs.uce.eab.EabUtil.getEabContactId(java.lang.String, android.content.Context):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0054, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (r2 == null) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int getEabCommonId(int r9, android.content.Context r10) {
        /*
            java.lang.String r0 = "_id"
            r1 = -1
            r2 = 0
            android.content.ContentResolver r3 = r10.getContentResolver()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            android.net.Uri r4 = com.android.ims.rcs.uce.eab.EabProvider.COMMON_URI     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            java.lang.String[] r5 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            java.lang.String r6 = "eab_contact_id=?"
            java.lang.String r7 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            java.lang.String[] r7 = new java.lang.String[]{r7}     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            r8 = 0
            android.database.Cursor r3 = r3.query(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            r2 = r3
            if (r2 == 0) goto L2f
            boolean r3 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            if (r3 == 0) goto L2f
            int r0 = r2.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            int r0 = r2.getInt(r0)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            r1 = r0
        L2f:
            if (r2 == 0) goto L54
        L31:
            r2.close()
            goto L54
        L35:
            r0 = move-exception
            goto L55
        L37:
            r0 = move-exception
            java.lang.String r3 = com.android.ims.rcs.uce.eab.EabUtil.LOG_TAG     // Catch: java.lang.Throwable -> L35
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L35
            r4.<init>()     // Catch: java.lang.Throwable -> L35
            java.lang.String r5 = "getEabCommonId exception "
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L35
            java.lang.StringBuilder r4 = r4.append(r0)     // Catch: java.lang.Throwable -> L35
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L35
            android.util.Log.w(r3, r4)     // Catch: java.lang.Throwable -> L35
            if (r2 == 0) goto L54
            goto L31
        L54:
            return r1
        L55:
            if (r2 == 0) goto L5a
            r2.close()
        L5a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ims.rcs.uce.eab.EabUtil.getEabCommonId(int, android.content.Context):int");
    }

    private static int removeContactCapabilities(int contactId, int commonId, Context context) {
        int count = context.getContentResolver().delete(EabProvider.PRESENCE_URI, "eab_common_id=?", new String[]{String.valueOf(commonId)});
        context.getContentResolver().delete(EabProvider.OPTIONS_URI, "eab_common_id=?", new String[]{String.valueOf(commonId)});
        context.getContentResolver().delete(EabProvider.COMMON_URI, "eab_contact_id=?", new String[]{String.valueOf(contactId)});
        context.getContentResolver().delete(EabProvider.CONTACT_URI, "_id=?", new String[]{String.valueOf(contactId)});
        return count;
    }
}
