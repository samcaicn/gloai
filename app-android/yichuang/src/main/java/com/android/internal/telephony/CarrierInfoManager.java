package com.android.internal.telephony;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteConstraintException;
import android.os.UserHandle;
import android.provider.Telephony;
import android.telephony.ImsiEncryptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.android.internal.telephony.flags.Flags;
import com.android.internal.telephony.metrics.TelephonyMetrics;
import java.util.Date;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class CarrierInfoManager {
    private long mLastAccessResetCarrierKey = 0;

    /* JADX WARN: Code restructure failed: missing block: B:90:0x01e9, code lost:
    
        if (r11 == null) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01ec, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01d1, code lost:
    
        r11.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01cf, code lost:
    
        if (r11 == null) goto L98;
     */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00a3: MOVE (r9 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:98:0x00a3 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x016a A[Catch: all -> 0x00a2, Exception -> 0x00a6, IllegalArgumentException -> 0x00a9, TRY_LEAVE, TryCatch #0 {all -> 0x00a2, blocks: (B:57:0x005b, B:59:0x0064, B:61:0x006a, B:62:0x007e, B:64:0x0084, B:72:0x009a, B:78:0x0090, B:80:0x00ac, B:81:0x00af, B:84:0x00be, B:87:0x00ba, B:9:0x00c6, B:11:0x00dc, B:16:0x00e7, B:18:0x00f3, B:23:0x0100, B:27:0x010b, B:29:0x0111, B:33:0x011c, B:35:0x0128, B:40:0x014c, B:42:0x0164, B:44:0x016a, B:48:0x0184, B:54:0x0159, B:94:0x01bb, B:89:0x01d5), top: B:4:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0184 A[Catch: all -> 0x00a2, Exception -> 0x00a6, IllegalArgumentException -> 0x00a9, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00a2, blocks: (B:57:0x005b, B:59:0x0064, B:61:0x006a, B:62:0x007e, B:64:0x0084, B:72:0x009a, B:78:0x0090, B:80:0x00ac, B:81:0x00af, B:84:0x00be, B:87:0x00ba, B:9:0x00c6, B:11:0x00dc, B:16:0x00e7, B:18:0x00f3, B:23:0x0100, B:27:0x010b, B:29:0x0111, B:33:0x011c, B:35:0x0128, B:40:0x014c, B:42:0x0164, B:44:0x016a, B:48:0x0184, B:54:0x0159, B:94:0x01bb, B:89:0x01d5), top: B:4:0x0035 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.telephony.ImsiEncryptionInfo getCarrierInfoForImsiEncryption(int r17, android.content.Context r18, java.lang.String r19, int r20, boolean r21, int r22) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.CarrierInfoManager.getCarrierInfoForImsiEncryption(int, android.content.Context, java.lang.String, int, boolean, int):android.telephony.ImsiEncryptionInfo");
    }

    private static ImsiEncryptionInfo getImsiEncryptionInfo(Cursor cursor, String str, String str2, int i, int i2) {
        try {
            return new ImsiEncryptionInfo(str, str2, i, cursor.getString(2), cursor.getBlob(0), new Date(cursor.getLong(1)), i2);
        } catch (Exception e) {
            Log.e("CarrierInfoManager", "Exception = " + e.getMessage());
            return null;
        }
    }

    public static void updateOrInsertCarrierKey(ImsiEncryptionInfo imsiEncryptionInfo, Context context, int i) {
        byte[] encoded = imsiEncryptionInfo.getPublicKey().getEncoded();
        ContentResolver contentResolver = context.getContentResolver();
        TelephonyMetrics telephonyMetrics = TelephonyMetrics.getInstance();
        ContentValues contentValues = new ContentValues();
        contentValues.put("mcc", imsiEncryptionInfo.getMcc());
        contentValues.put("mnc", imsiEncryptionInfo.getMnc());
        contentValues.put("carrier_id", Integer.valueOf(imsiEncryptionInfo.getCarrierId()));
        contentValues.put("key_type", Integer.valueOf(imsiEncryptionInfo.getKeyType()));
        contentValues.put("key_identifier", imsiEncryptionInfo.getKeyIdentifier());
        contentValues.put("public_key", encoded);
        contentValues.put("expiration_time", Long.valueOf(imsiEncryptionInfo.getExpirationTime().getTime()));
        boolean z = false;
        try {
            try {
                Log.i("CarrierInfoManager", "Inserting imsiEncryptionInfo into db");
                contentResolver.insert(Telephony.CarrierColumns.CONTENT_URI, contentValues);
            } catch (SQLiteConstraintException unused) {
                Log.i("CarrierInfoManager", "Insert failed, updating imsiEncryptionInfo into db");
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("public_key", encoded);
                contentValues2.put("expiration_time", Long.valueOf(imsiEncryptionInfo.getExpirationTime().getTime()));
                contentValues2.put("key_identifier", imsiEncryptionInfo.getKeyIdentifier());
                try {
                    if (contentResolver.update(Telephony.CarrierColumns.CONTENT_URI, contentValues2, "mcc=? and mnc=? and key_type=? and carrier_id=?", new String[]{imsiEncryptionInfo.getMcc(), imsiEncryptionInfo.getMnc(), String.valueOf(imsiEncryptionInfo.getKeyType()), String.valueOf(imsiEncryptionInfo.getCarrierId())}) == 0) {
                        Log.d("CarrierInfoManager", "Error updating values:" + imsiEncryptionInfo);
                    } else {
                        z = true;
                    }
                } catch (Exception e) {
                    Log.d("CarrierInfoManager", "Error updating values:" + imsiEncryptionInfo + e);
                }
                telephonyMetrics.writeCarrierKeyEvent(i, imsiEncryptionInfo.getKeyType(), z);
            } catch (Exception e2) {
                Log.d("CarrierInfoManager", "Error inserting/updating values:" + imsiEncryptionInfo + e2);
                telephonyMetrics.writeCarrierKeyEvent(i, imsiEncryptionInfo.getKeyType(), z);
            }
        } finally {
            telephonyMetrics.writeCarrierKeyEvent(i, imsiEncryptionInfo.getKeyType(), true);
        }
    }

    public static void setCarrierInfoForImsiEncryption(ImsiEncryptionInfo imsiEncryptionInfo, Context context, int i) {
        Log.i("CarrierInfoManager", "inserting carrier key: " + imsiEncryptionInfo);
        updateOrInsertCarrierKey(imsiEncryptionInfo, context, i);
    }

    public void resetCarrierKeysForImsiEncryption(Context context, int i) {
        Log.i("CarrierInfoManager", "resetting carrier key");
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.mLastAccessResetCarrierKey < 43200000) {
            Log.i("CarrierInfoManager", "resetCarrierKeysForImsiEncryption: Access rate exceeded");
            return;
        }
        this.mLastAccessResetCarrierKey = currentTimeMillis;
        int subscriptionId = SubscriptionManager.getSubscriptionId(i);
        if (!SubscriptionManager.isValidSubscriptionId(subscriptionId)) {
            Log.e("CarrierInfoManager", "Could not reset carrier keys, subscription for mPhoneId=" + i);
            return;
        }
        TelephonyManager createForSubscriptionId = ((TelephonyManager) context.getSystemService(TelephonyManager.class)).createForSubscriptionId(subscriptionId);
        int simCarrierId = createForSubscriptionId.getSimCarrierId();
        if (Flags.imsiKeyRetryDownloadOnPhoneUnlock()) {
            deleteCarrierInfoForImsiEncryption(context, subscriptionId, simCarrierId, createForSubscriptionId.getSimOperator());
        } else {
            deleteCarrierInfoForImsiEncryption(context, subscriptionId, simCarrierId);
        }
        Intent intent = new Intent("com.android.internal.telephony.ACTION_CARRIER_CERTIFICATE_DOWNLOAD");
        SubscriptionManager.putPhoneIdAndSubIdExtra(intent, i);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static void deleteCarrierInfoForImsiEncryption(Context context, int i, int i2) {
        deleteCarrierInfoForImsiEncryption(context, i, i2, null);
    }

    public static void deleteCarrierInfoForImsiEncryption(Context context, int i, int i2, String str) {
        Log.i("CarrierInfoManager", "deleting carrier key from db for subId=" + i);
        if (TextUtils.isEmpty(str)) {
            str = ((TelephonyManager) context.getSystemService(TelephonyManager.class)).createForSubscriptionId(i).getSimOperator();
        }
        if (!TextUtils.isEmpty(str)) {
            String substring = str.substring(0, 3);
            String substring2 = str.substring(3);
            String valueOf = String.valueOf(i2);
            try {
                Log.i("CarrierInfoManager", "Deleting the number of entries = " + context.getContentResolver().delete(Telephony.CarrierColumns.CONTENT_URI, "mcc=? and mnc=? and carrier_id=?", new String[]{substring, substring2, valueOf}) + "   for carrierId = " + valueOf);
                return;
            } catch (Exception e) {
                Log.e("CarrierInfoManager", "Delete failed" + e);
                return;
            }
        }
        Log.e("CarrierInfoManager", "Invalid networkOperator: " + str);
    }

    public static void deleteAllCarrierKeysForImsiEncryption(Context context) {
        Log.i("CarrierInfoManager", "deleting ALL carrier keys from db");
        try {
            context.getContentResolver().delete(Telephony.CarrierColumns.CONTENT_URI, null, null);
        } catch (Exception e) {
            Log.e("CarrierInfoManager", "Delete failed" + e);
        }
    }
}
