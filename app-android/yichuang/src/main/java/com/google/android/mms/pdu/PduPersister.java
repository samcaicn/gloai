package com.google.android.mms.pdu;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.drm.DrmManagerClient;
import android.net.Uri;
import android.provider.Telephony;
import android.telephony.PhoneNumberUtils;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.android.internal.telephony.HbpcdLookup;
import com.android.internal.telephony.PhoneConstants;
import com.android.internal.vibrator.persistence.XmlConstants;
import com.google.android.mms.ContentType;
import com.google.android.mms.InvalidHeaderValueException;
import com.google.android.mms.MmsException;
import com.google.android.mms.util.PduCache;
import com.google.android.mms.util.PduCacheEntry;
import com.google.android.mms.util.SqliteWrapper;
import com.oplus.dynamicframerate.OplusDynamicFrameRateConfig;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class PduPersister {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final HashMap<Integer, Integer> CHARSET_COLUMN_INDEX_MAP;
    private static final HashMap<Integer, String> CHARSET_COLUMN_NAME_MAP;
    private static final boolean DEBUG = false;
    private static final HashMap<Integer, Integer> ENCODED_STRING_COLUMN_INDEX_MAP;
    private static final HashMap<Integer, String> ENCODED_STRING_COLUMN_NAME_MAP;
    private static final boolean LOCAL_LOGV = false;
    private static final HashMap<Integer, Integer> LONG_COLUMN_INDEX_MAP;
    private static final HashMap<Integer, String> LONG_COLUMN_NAME_MAP;
    private static final HashMap<Integer, Integer> OCTET_COLUMN_INDEX_MAP;
    private static final HashMap<Integer, String> OCTET_COLUMN_NAME_MAP;
    private static final int PART_COLUMN_CHARSET = 1;
    private static final int PART_COLUMN_CONTENT_DISPOSITION = 2;
    private static final int PART_COLUMN_CONTENT_ID = 3;
    private static final int PART_COLUMN_CONTENT_LOCATION = 4;
    private static final int PART_COLUMN_CONTENT_TYPE = 5;
    private static final int PART_COLUMN_FILENAME = 6;
    private static final int PART_COLUMN_ID = 0;
    private static final int PART_COLUMN_NAME = 7;
    private static final int PART_COLUMN_TEXT = 8;
    private static final PduCache PDU_CACHE_INSTANCE;
    private static final int PDU_COLUMN_CONTENT_CLASS = 11;
    private static final int PDU_COLUMN_CONTENT_LOCATION = 5;
    private static final int PDU_COLUMN_CONTENT_TYPE = 6;
    private static final int PDU_COLUMN_DATE = 21;
    private static final int PDU_COLUMN_DELIVERY_REPORT = 12;
    private static final int PDU_COLUMN_DELIVERY_TIME = 22;
    private static final int PDU_COLUMN_EXPIRY = 23;
    private static final int PDU_COLUMN_ID = 0;
    private static final int PDU_COLUMN_MESSAGE_BOX = 1;
    private static final int PDU_COLUMN_MESSAGE_CLASS = 7;
    private static final int PDU_COLUMN_MESSAGE_ID = 8;
    private static final int PDU_COLUMN_MESSAGE_SIZE = 24;
    private static final int PDU_COLUMN_MESSAGE_TYPE = 13;
    private static final int PDU_COLUMN_MMS_VERSION = 14;
    private static final int PDU_COLUMN_PRIORITY = 15;
    private static final int PDU_COLUMN_READ_REPORT = 16;
    private static final int PDU_COLUMN_READ_STATUS = 17;
    private static final int PDU_COLUMN_REPORT_ALLOWED = 18;
    private static final int PDU_COLUMN_RESPONSE_TEXT = 9;
    private static final int PDU_COLUMN_RETRIEVE_STATUS = 19;
    private static final int PDU_COLUMN_RETRIEVE_TEXT = 3;
    private static final int PDU_COLUMN_RETRIEVE_TEXT_CHARSET = 26;
    private static final int PDU_COLUMN_STATUS = 20;
    private static final int PDU_COLUMN_SUBJECT = 4;
    private static final int PDU_COLUMN_SUBJECT_CHARSET = 25;
    private static final int PDU_COLUMN_THREAD_ID = 2;
    private static final int PDU_COLUMN_TRANSACTION_ID = 10;
    private static final long PLACEHOLDER_THREAD_ID = Long.MAX_VALUE;
    public static final int PROC_STATUS_COMPLETED = 3;
    public static final int PROC_STATUS_PERMANENTLY_FAILURE = 2;
    public static final int PROC_STATUS_TRANSIENT_FAILURE = 1;
    private static final String TAG = "PduPersister";
    public static final String TEMPORARY_DRM_OBJECT_URI = "content://mms/9223372036854775807/part";
    private static final HashMap<Integer, Integer> TEXT_STRING_COLUMN_INDEX_MAP;
    private static final HashMap<Integer, String> TEXT_STRING_COLUMN_NAME_MAP;
    private static PduPersister sPersister;
    private final ContentResolver mContentResolver;
    private final Context mContext;
    private final DrmManagerClient mDrmManagerClient;
    private static final int[] ADDRESS_FIELDS = {129, 130, 137, 151};
    private static final String[] PDU_PROJECTION = {HbpcdLookup.ID, "msg_box", "thread_id", "retr_txt", "sub", "ct_l", "ct_t", "m_cls", "m_id", "resp_txt", "tr_id", "ct_cls", "d_rpt", "m_type", "v", "pri", "rr", "read_status", "rpt_a", "retr_st", "st", "date", "d_tm", "exp", "m_size", "sub_cs", "retr_txt_cs"};
    private static final String[] PART_PROJECTION = {HbpcdLookup.ID, "chset", "cd", "cid", "cl", "ct", "fn", XmlConstants.ATTRIBUTE_NAME, "text"};
    private static final HashMap<Uri, Integer> MESSAGE_BOX_MAP = new HashMap<>();

    static {
        MESSAGE_BOX_MAP.put(Telephony.Mms.Inbox.CONTENT_URI, 1);
        MESSAGE_BOX_MAP.put(Telephony.Mms.Sent.CONTENT_URI, 2);
        MESSAGE_BOX_MAP.put(Telephony.Mms.Draft.CONTENT_URI, 3);
        MESSAGE_BOX_MAP.put(Telephony.Mms.Outbox.CONTENT_URI, 4);
        CHARSET_COLUMN_INDEX_MAP = new HashMap<>();
        CHARSET_COLUMN_INDEX_MAP.put(150, 25);
        CHARSET_COLUMN_INDEX_MAP.put(154, 26);
        CHARSET_COLUMN_NAME_MAP = new HashMap<>();
        CHARSET_COLUMN_NAME_MAP.put(150, "sub_cs");
        CHARSET_COLUMN_NAME_MAP.put(154, "retr_txt_cs");
        ENCODED_STRING_COLUMN_INDEX_MAP = new HashMap<>();
        ENCODED_STRING_COLUMN_INDEX_MAP.put(154, 3);
        ENCODED_STRING_COLUMN_INDEX_MAP.put(150, 4);
        ENCODED_STRING_COLUMN_NAME_MAP = new HashMap<>();
        ENCODED_STRING_COLUMN_NAME_MAP.put(154, "retr_txt");
        ENCODED_STRING_COLUMN_NAME_MAP.put(150, "sub");
        TEXT_STRING_COLUMN_INDEX_MAP = new HashMap<>();
        TEXT_STRING_COLUMN_INDEX_MAP.put(131, 5);
        TEXT_STRING_COLUMN_INDEX_MAP.put(132, 6);
        TEXT_STRING_COLUMN_INDEX_MAP.put(138, 7);
        TEXT_STRING_COLUMN_INDEX_MAP.put(139, 8);
        TEXT_STRING_COLUMN_INDEX_MAP.put(147, 9);
        TEXT_STRING_COLUMN_INDEX_MAP.put(152, 10);
        TEXT_STRING_COLUMN_NAME_MAP = new HashMap<>();
        TEXT_STRING_COLUMN_NAME_MAP.put(131, "ct_l");
        TEXT_STRING_COLUMN_NAME_MAP.put(132, "ct_t");
        TEXT_STRING_COLUMN_NAME_MAP.put(138, "m_cls");
        TEXT_STRING_COLUMN_NAME_MAP.put(139, "m_id");
        TEXT_STRING_COLUMN_NAME_MAP.put(147, "resp_txt");
        TEXT_STRING_COLUMN_NAME_MAP.put(152, "tr_id");
        OCTET_COLUMN_INDEX_MAP = new HashMap<>();
        OCTET_COLUMN_INDEX_MAP.put(186, 11);
        OCTET_COLUMN_INDEX_MAP.put(134, 12);
        OCTET_COLUMN_INDEX_MAP.put(140, 13);
        OCTET_COLUMN_INDEX_MAP.put(141, 14);
        OCTET_COLUMN_INDEX_MAP.put(143, 15);
        OCTET_COLUMN_INDEX_MAP.put(144, 16);
        OCTET_COLUMN_INDEX_MAP.put(155, 17);
        OCTET_COLUMN_INDEX_MAP.put(145, 18);
        OCTET_COLUMN_INDEX_MAP.put(153, 19);
        OCTET_COLUMN_INDEX_MAP.put(149, 20);
        OCTET_COLUMN_NAME_MAP = new HashMap<>();
        OCTET_COLUMN_NAME_MAP.put(186, "ct_cls");
        OCTET_COLUMN_NAME_MAP.put(134, "d_rpt");
        OCTET_COLUMN_NAME_MAP.put(140, "m_type");
        OCTET_COLUMN_NAME_MAP.put(141, "v");
        OCTET_COLUMN_NAME_MAP.put(143, "pri");
        OCTET_COLUMN_NAME_MAP.put(144, "rr");
        OCTET_COLUMN_NAME_MAP.put(155, "read_status");
        OCTET_COLUMN_NAME_MAP.put(145, "rpt_a");
        OCTET_COLUMN_NAME_MAP.put(153, "retr_st");
        OCTET_COLUMN_NAME_MAP.put(149, "st");
        LONG_COLUMN_INDEX_MAP = new HashMap<>();
        LONG_COLUMN_INDEX_MAP.put(133, 21);
        LONG_COLUMN_INDEX_MAP.put(135, 22);
        LONG_COLUMN_INDEX_MAP.put(136, 23);
        LONG_COLUMN_INDEX_MAP.put(142, 24);
        LONG_COLUMN_NAME_MAP = new HashMap<>();
        LONG_COLUMN_NAME_MAP.put(133, "date");
        LONG_COLUMN_NAME_MAP.put(135, "d_tm");
        LONG_COLUMN_NAME_MAP.put(136, "exp");
        LONG_COLUMN_NAME_MAP.put(142, "m_size");
        PDU_CACHE_INSTANCE = PduCache.getInstance();
    }

    private PduPersister(Context context) {
        this.mContext = context;
        this.mContentResolver = context.getContentResolver();
        this.mDrmManagerClient = new DrmManagerClient(context);
    }

    public static PduPersister getPduPersister(Context context) {
        if (sPersister == null) {
            sPersister = new PduPersister(context);
        } else if (!context.equals(sPersister.mContext)) {
            sPersister.release();
            sPersister = new PduPersister(context);
        }
        return sPersister;
    }

    private void setEncodedStringValueToHeaders(Cursor c, int columnIndex, PduHeaders headers, int mapColumn) {
        String s = c.getString(columnIndex);
        if (s != null && s.length() > 0) {
            int charsetColumnIndex = CHARSET_COLUMN_INDEX_MAP.get(Integer.valueOf(mapColumn)).intValue();
            int charset = c.getInt(charsetColumnIndex);
            EncodedStringValue value = new EncodedStringValue(charset, getBytes(s));
            headers.setEncodedStringValue(value, mapColumn);
        }
    }

    private void setTextStringToHeaders(Cursor c, int columnIndex, PduHeaders headers, int mapColumn) {
        String s = c.getString(columnIndex);
        if (s != null) {
            headers.setTextString(getBytes(s), mapColumn);
        }
    }

    private void setOctetToHeaders(Cursor c, int columnIndex, PduHeaders headers, int mapColumn) throws InvalidHeaderValueException {
        if (!c.isNull(columnIndex)) {
            int b = c.getInt(columnIndex);
            headers.setOctet(b, mapColumn);
        }
    }

    private void setLongToHeaders(Cursor c, int columnIndex, PduHeaders headers, int mapColumn) {
        if (!c.isNull(columnIndex)) {
            long l = c.getLong(columnIndex);
            headers.setLongInteger(l, mapColumn);
        }
    }

    private Integer getIntegerFromPartColumn(Cursor c, int columnIndex) {
        if (!c.isNull(columnIndex)) {
            return Integer.valueOf(c.getInt(columnIndex));
        }
        return null;
    }

    private byte[] getByteArrayFromPartColumn(Cursor c, int columnIndex) {
        if (!c.isNull(columnIndex)) {
            return getBytes(c.getString(columnIndex));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x01a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[Catch: all -> 0x020d, SYNTHETIC, TryCatch #8 {all -> 0x020d, blocks: (B:9:0x0035, B:12:0x003d, B:13:0x0047, B:15:0x004d, B:17:0x005b, B:18:0x0062, B:20:0x006a, B:21:0x006d, B:23:0x0075, B:24:0x0078, B:26:0x0080, B:27:0x0083, B:29:0x008b, B:31:0x009b, B:32:0x009e, B:34:0x00ab, B:35:0x00ae, B:37:0x00e8, B:39:0x00ee, B:41:0x00f4, B:43:0x010a, B:45:0x0112, B:48:0x01b5, B:51:0x01c3, B:52:0x01d0, B:54:0x01ec, B:78:0x01a3, B:83:0x01aa, B:84:0x01ae, B:93:0x015d, B:97:0x0164, B:116:0x01f7, B:117:0x0204), top: B:8:0x0035, inners: #2, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.google.android.mms.pdu.PduPart[] loadParts(long r28) throws com.google.android.mms.MmsException {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.mms.pdu.PduPersister.loadParts(long):com.google.android.mms.pdu.PduPart[]");
    }

    private void loadAddress(long msgId, PduHeaders headers) {
        Cursor c = SqliteWrapper.query(this.mContext, this.mContentResolver, Uri.parse("content://mms/" + msgId + "/addr"), new String[]{"address", "charset", OplusDynamicFrameRateConfig.TypeItem.ATTR_TYPE}, null, null, null);
        if (c != null) {
            while (c.moveToNext()) {
                try {
                    String addr = c.getString(0);
                    if (!TextUtils.isEmpty(addr)) {
                        int addrType = c.getInt(2);
                        switch (addrType) {
                            case 129:
                            case 130:
                            case 151:
                                headers.appendEncodedStringValue(new EncodedStringValue(c.getInt(1), getBytes(addr)), addrType);
                                break;
                            case 137:
                                headers.setEncodedStringValue(new EncodedStringValue(c.getInt(1), getBytes(addr)), addrType);
                                break;
                            default:
                                Log.e(TAG, "Unknown address type: " + addrType);
                                break;
                        }
                    }
                } finally {
                    c.close();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0194 A[Catch: all -> 0x0253, TryCatch #1 {all -> 0x0253, blocks: (B:13:0x005d, B:44:0x0153, B:47:0x015c, B:53:0x0191, B:54:0x0194, B:55:0x020d, B:56:0x0227, B:57:0x0198, B:68:0x019f, B:69:0x01a6, B:70:0x01ad, B:71:0x01b4, B:72:0x01bb, B:73:0x01c2, B:74:0x01c9, B:75:0x01e5, B:76:0x01e6, B:78:0x0176, B:80:0x017c, B:82:0x0185, B:85:0x0228, B:86:0x0231, B:89:0x024e, B:90:0x0252, B:19:0x007b, B:21:0x0081, B:23:0x0087, B:24:0x009c, B:26:0x00a2, B:28:0x00c1, B:29:0x00cc, B:31:0x00d2, B:33:0x00f1, B:34:0x00fc, B:36:0x0102, B:38:0x0121, B:39:0x012c, B:41:0x0132, B:15:0x0232, B:16:0x024a), top: B:12:0x005d, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0198 A[Catch: all -> 0x0253, TryCatch #1 {all -> 0x0253, blocks: (B:13:0x005d, B:44:0x0153, B:47:0x015c, B:53:0x0191, B:54:0x0194, B:55:0x020d, B:56:0x0227, B:57:0x0198, B:68:0x019f, B:69:0x01a6, B:70:0x01ad, B:71:0x01b4, B:72:0x01bb, B:73:0x01c2, B:74:0x01c9, B:75:0x01e5, B:76:0x01e6, B:78:0x0176, B:80:0x017c, B:82:0x0185, B:85:0x0228, B:86:0x0231, B:89:0x024e, B:90:0x0252, B:19:0x007b, B:21:0x0081, B:23:0x0087, B:24:0x009c, B:26:0x00a2, B:28:0x00c1, B:29:0x00cc, B:31:0x00d2, B:33:0x00f1, B:34:0x00fc, B:36:0x0102, B:38:0x0121, B:39:0x012c, B:41:0x0132, B:15:0x0232, B:16:0x024a), top: B:12:0x005d, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x019f A[Catch: all -> 0x0253, TryCatch #1 {all -> 0x0253, blocks: (B:13:0x005d, B:44:0x0153, B:47:0x015c, B:53:0x0191, B:54:0x0194, B:55:0x020d, B:56:0x0227, B:57:0x0198, B:68:0x019f, B:69:0x01a6, B:70:0x01ad, B:71:0x01b4, B:72:0x01bb, B:73:0x01c2, B:74:0x01c9, B:75:0x01e5, B:76:0x01e6, B:78:0x0176, B:80:0x017c, B:82:0x0185, B:85:0x0228, B:86:0x0231, B:89:0x024e, B:90:0x0252, B:19:0x007b, B:21:0x0081, B:23:0x0087, B:24:0x009c, B:26:0x00a2, B:28:0x00c1, B:29:0x00cc, B:31:0x00d2, B:33:0x00f1, B:34:0x00fc, B:36:0x0102, B:38:0x0121, B:39:0x012c, B:41:0x0132, B:15:0x0232, B:16:0x024a), top: B:12:0x005d, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a6 A[Catch: all -> 0x0253, TryCatch #1 {all -> 0x0253, blocks: (B:13:0x005d, B:44:0x0153, B:47:0x015c, B:53:0x0191, B:54:0x0194, B:55:0x020d, B:56:0x0227, B:57:0x0198, B:68:0x019f, B:69:0x01a6, B:70:0x01ad, B:71:0x01b4, B:72:0x01bb, B:73:0x01c2, B:74:0x01c9, B:75:0x01e5, B:76:0x01e6, B:78:0x0176, B:80:0x017c, B:82:0x0185, B:85:0x0228, B:86:0x0231, B:89:0x024e, B:90:0x0252, B:19:0x007b, B:21:0x0081, B:23:0x0087, B:24:0x009c, B:26:0x00a2, B:28:0x00c1, B:29:0x00cc, B:31:0x00d2, B:33:0x00f1, B:34:0x00fc, B:36:0x0102, B:38:0x0121, B:39:0x012c, B:41:0x0132, B:15:0x0232, B:16:0x024a), top: B:12:0x005d, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ad A[Catch: all -> 0x0253, TryCatch #1 {all -> 0x0253, blocks: (B:13:0x005d, B:44:0x0153, B:47:0x015c, B:53:0x0191, B:54:0x0194, B:55:0x020d, B:56:0x0227, B:57:0x0198, B:68:0x019f, B:69:0x01a6, B:70:0x01ad, B:71:0x01b4, B:72:0x01bb, B:73:0x01c2, B:74:0x01c9, B:75:0x01e5, B:76:0x01e6, B:78:0x0176, B:80:0x017c, B:82:0x0185, B:85:0x0228, B:86:0x0231, B:89:0x024e, B:90:0x0252, B:19:0x007b, B:21:0x0081, B:23:0x0087, B:24:0x009c, B:26:0x00a2, B:28:0x00c1, B:29:0x00cc, B:31:0x00d2, B:33:0x00f1, B:34:0x00fc, B:36:0x0102, B:38:0x0121, B:39:0x012c, B:41:0x0132, B:15:0x0232, B:16:0x024a), top: B:12:0x005d, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b4 A[Catch: all -> 0x0253, TryCatch #1 {all -> 0x0253, blocks: (B:13:0x005d, B:44:0x0153, B:47:0x015c, B:53:0x0191, B:54:0x0194, B:55:0x020d, B:56:0x0227, B:57:0x0198, B:68:0x019f, B:69:0x01a6, B:70:0x01ad, B:71:0x01b4, B:72:0x01bb, B:73:0x01c2, B:74:0x01c9, B:75:0x01e5, B:76:0x01e6, B:78:0x0176, B:80:0x017c, B:82:0x0185, B:85:0x0228, B:86:0x0231, B:89:0x024e, B:90:0x0252, B:19:0x007b, B:21:0x0081, B:23:0x0087, B:24:0x009c, B:26:0x00a2, B:28:0x00c1, B:29:0x00cc, B:31:0x00d2, B:33:0x00f1, B:34:0x00fc, B:36:0x0102, B:38:0x0121, B:39:0x012c, B:41:0x0132, B:15:0x0232, B:16:0x024a), top: B:12:0x005d, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01bb A[Catch: all -> 0x0253, TryCatch #1 {all -> 0x0253, blocks: (B:13:0x005d, B:44:0x0153, B:47:0x015c, B:53:0x0191, B:54:0x0194, B:55:0x020d, B:56:0x0227, B:57:0x0198, B:68:0x019f, B:69:0x01a6, B:70:0x01ad, B:71:0x01b4, B:72:0x01bb, B:73:0x01c2, B:74:0x01c9, B:75:0x01e5, B:76:0x01e6, B:78:0x0176, B:80:0x017c, B:82:0x0185, B:85:0x0228, B:86:0x0231, B:89:0x024e, B:90:0x0252, B:19:0x007b, B:21:0x0081, B:23:0x0087, B:24:0x009c, B:26:0x00a2, B:28:0x00c1, B:29:0x00cc, B:31:0x00d2, B:33:0x00f1, B:34:0x00fc, B:36:0x0102, B:38:0x0121, B:39:0x012c, B:41:0x0132, B:15:0x0232, B:16:0x024a), top: B:12:0x005d, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c2 A[Catch: all -> 0x0253, TryCatch #1 {all -> 0x0253, blocks: (B:13:0x005d, B:44:0x0153, B:47:0x015c, B:53:0x0191, B:54:0x0194, B:55:0x020d, B:56:0x0227, B:57:0x0198, B:68:0x019f, B:69:0x01a6, B:70:0x01ad, B:71:0x01b4, B:72:0x01bb, B:73:0x01c2, B:74:0x01c9, B:75:0x01e5, B:76:0x01e6, B:78:0x0176, B:80:0x017c, B:82:0x0185, B:85:0x0228, B:86:0x0231, B:89:0x024e, B:90:0x0252, B:19:0x007b, B:21:0x0081, B:23:0x0087, B:24:0x009c, B:26:0x00a2, B:28:0x00c1, B:29:0x00cc, B:31:0x00d2, B:33:0x00f1, B:34:0x00fc, B:36:0x0102, B:38:0x0121, B:39:0x012c, B:41:0x0132, B:15:0x0232, B:16:0x024a), top: B:12:0x005d, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c9 A[Catch: all -> 0x0253, TryCatch #1 {all -> 0x0253, blocks: (B:13:0x005d, B:44:0x0153, B:47:0x015c, B:53:0x0191, B:54:0x0194, B:55:0x020d, B:56:0x0227, B:57:0x0198, B:68:0x019f, B:69:0x01a6, B:70:0x01ad, B:71:0x01b4, B:72:0x01bb, B:73:0x01c2, B:74:0x01c9, B:75:0x01e5, B:76:0x01e6, B:78:0x0176, B:80:0x017c, B:82:0x0185, B:85:0x0228, B:86:0x0231, B:89:0x024e, B:90:0x0252, B:19:0x007b, B:21:0x0081, B:23:0x0087, B:24:0x009c, B:26:0x00a2, B:28:0x00c1, B:29:0x00cc, B:31:0x00d2, B:33:0x00f1, B:34:0x00fc, B:36:0x0102, B:38:0x0121, B:39:0x012c, B:41:0x0132, B:15:0x0232, B:16:0x024a), top: B:12:0x005d, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e6 A[Catch: all -> 0x0253, TRY_LEAVE, TryCatch #1 {all -> 0x0253, blocks: (B:13:0x005d, B:44:0x0153, B:47:0x015c, B:53:0x0191, B:54:0x0194, B:55:0x020d, B:56:0x0227, B:57:0x0198, B:68:0x019f, B:69:0x01a6, B:70:0x01ad, B:71:0x01b4, B:72:0x01bb, B:73:0x01c2, B:74:0x01c9, B:75:0x01e5, B:76:0x01e6, B:78:0x0176, B:80:0x017c, B:82:0x0185, B:85:0x0228, B:86:0x0231, B:89:0x024e, B:90:0x0252, B:19:0x007b, B:21:0x0081, B:23:0x0087, B:24:0x009c, B:26:0x00a2, B:28:0x00c1, B:29:0x00cc, B:31:0x00d2, B:33:0x00f1, B:34:0x00fc, B:36:0x0102, B:38:0x0121, B:39:0x012c, B:41:0x0132, B:15:0x0232, B:16:0x024a), top: B:12:0x005d, inners: #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.mms.pdu.GenericPdu load(android.net.Uri r19) throws com.google.android.mms.MmsException {
        /*
            Method dump skipped, instructions count: 690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.mms.pdu.PduPersister.load(android.net.Uri):com.google.android.mms.pdu.GenericPdu");
    }

    private void persistAddress(long msgId, int type, EncodedStringValue[] array) {
        ContentValues values = new ContentValues(3);
        for (EncodedStringValue addr : array) {
            values.clear();
            values.put("address", toIsoString(addr.getTextString()));
            values.put("charset", Integer.valueOf(addr.getCharacterSet()));
            values.put(OplusDynamicFrameRateConfig.TypeItem.ATTR_TYPE, Integer.valueOf(type));
            Uri uri = Uri.parse("content://mms/" + msgId + "/addr");
            SqliteWrapper.insert(this.mContext, this.mContentResolver, uri, values);
        }
    }

    private static String getPartContentType(PduPart part) {
        if (part.getContentType() == null) {
            return null;
        }
        return toIsoString(part.getContentType());
    }

    public Uri persistPart(PduPart part, long msgId, HashMap<Uri, InputStream> preOpenedFiles) throws MmsException {
        Uri uri = Uri.parse("content://mms/" + msgId + "/part");
        ContentValues values = new ContentValues(8);
        int charset = part.getCharset();
        if (charset != 0) {
            values.put("chset", Integer.valueOf(charset));
        }
        String contentType = getPartContentType(part);
        if (contentType != null) {
            if (ContentType.IMAGE_JPG.equals(contentType)) {
                contentType = ContentType.IMAGE_JPEG;
            }
            values.put("ct", contentType);
            if (ContentType.APP_SMIL.equals(contentType)) {
                values.put("seq", (Integer) (-1));
            }
            if (part.getFilename() != null) {
                String fileName = new String(part.getFilename());
                values.put("fn", fileName);
            }
            if (part.getName() != null) {
                String name = new String(part.getName());
                values.put(XmlConstants.ATTRIBUTE_NAME, name);
            }
            if (part.getContentDisposition() != null) {
                Object value = toIsoString(part.getContentDisposition());
                values.put("cd", (String) value);
            }
            if (part.getContentId() != null) {
                Object value2 = toIsoString(part.getContentId());
                values.put("cid", (String) value2);
            }
            if (part.getContentLocation() != null) {
                Object value3 = toIsoString(part.getContentLocation());
                values.put("cl", (String) value3);
            }
            Uri res = SqliteWrapper.insert(this.mContext, this.mContentResolver, uri, values);
            if (res == null) {
                throw new MmsException("Failed to persist part, return null.");
            }
            persistData(part, res, contentType, preOpenedFiles);
            part.setDataUri(res);
            return res;
        }
        throw new MmsException("MIME type of the part must be set.");
    }

    /*  JADX ERROR: Types fix failed
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:183)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:242)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:221)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
        */
    /* JADX WARN: Failed to apply debug info
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnoreUnknown(TypeUpdate.java:74)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:137)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:133)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.searchAndApplyVarDebugInfo(DebugInfoApplyVisitor.java:75)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.lambda$applyDebugInfo$0(DebugInfoApplyVisitor.java:68)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:68)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.visit(DebugInfoApplyVisitor.java:55)
     */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x036d: MOVE (r11 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY] A[D('dataUri' android.net.Uri)]), block:B:224:0x036c */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0373: MOVE (r11 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY] A[D('dataUri' android.net.Uri)]), block:B:222:0x0373 */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0379: MOVE (r11 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY] A[D('dataUri' android.net.Uri)]), block:B:220:0x0379 */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x036f: MOVE (r8 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY] A[D('os' java.io.OutputStream)]), block:B:224:0x036c */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x0375: MOVE (r8 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY] A[D('os' java.io.OutputStream)]), block:B:222:0x0373 */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x037b: MOVE (r8 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY] A[D('os' java.io.OutputStream)]), block:B:220:0x0379 */
    private void persistData(com.google.android.mms.pdu.PduPart r24, android.net.Uri r25, java.lang.String r26, java.util.HashMap<android.net.Uri, java.io.InputStream> r27) throws com.google.android.mms.MmsException {
        /*
            Method dump skipped, instructions count: 1052
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.mms.pdu.PduPersister.persistData(com.google.android.mms.pdu.PduPart, android.net.Uri, java.lang.String, java.util.HashMap):void");
    }

    private void updateAddress(long msgId, int type, EncodedStringValue[] array) {
        SqliteWrapper.delete(this.mContext, this.mContentResolver, Uri.parse("content://mms/" + msgId + "/addr"), "type=" + type, null);
        persistAddress(msgId, type, array);
    }

    public void updateHeaders(Uri uri, SendReq sendReq) {
        int i;
        int i2;
        EncodedStringValue[] array;
        PduHeaders headers;
        EncodedStringValue[] array2;
        synchronized (PDU_CACHE_INSTANCE) {
            if (PDU_CACHE_INSTANCE.isUpdating(uri)) {
                try {
                    PDU_CACHE_INSTANCE.wait();
                } catch (InterruptedException e) {
                    Log.e(TAG, "updateHeaders: ", e);
                }
            }
        }
        PDU_CACHE_INSTANCE.purge(uri);
        ContentValues values = new ContentValues(10);
        byte[] contentType = sendReq.getContentType();
        if (contentType != null) {
            values.put("ct_t", toIsoString(contentType));
        }
        long date = sendReq.getDate();
        if (date != -1) {
            values.put("date", Long.valueOf(date));
        }
        int deliveryReport = sendReq.getDeliveryReport();
        if (deliveryReport != 0) {
            values.put("d_rpt", Integer.valueOf(deliveryReport));
        }
        long expiry = sendReq.getExpiry();
        if (expiry != -1) {
            values.put("exp", Long.valueOf(expiry));
        }
        byte[] msgClass = sendReq.getMessageClass();
        if (msgClass != null) {
            values.put("m_cls", toIsoString(msgClass));
        }
        int priority = sendReq.getPriority();
        if (priority != 0) {
            values.put("pri", Integer.valueOf(priority));
        }
        int readReport = sendReq.getReadReport();
        if (readReport != 0) {
            values.put("rr", Integer.valueOf(readReport));
        }
        byte[] transId = sendReq.getTransactionId();
        if (transId != null) {
            values.put("tr_id", toIsoString(transId));
        }
        EncodedStringValue subject = sendReq.getSubject();
        if (subject != null) {
            values.put("sub", toIsoString(subject.getTextString()));
            values.put("sub_cs", Integer.valueOf(subject.getCharacterSet()));
        } else {
            values.put("sub", "");
        }
        long messageSize = sendReq.getMessageSize();
        if (messageSize > 0) {
            values.put("m_size", Long.valueOf(messageSize));
        }
        PduHeaders headers2 = sendReq.getPduHeaders();
        HashSet<String> recipients = new HashSet<>();
        int[] iArr = ADDRESS_FIELDS;
        int length = iArr.length;
        int i3 = 0;
        while (i3 < length) {
            int addrType = iArr[i3];
            EncodedStringValue[] array3 = null;
            int[] iArr2 = iArr;
            if (addrType == 137) {
                EncodedStringValue v = headers2.getEncodedStringValue(addrType);
                if (v == null) {
                    i = length;
                    i2 = 0;
                } else {
                    i = length;
                    i2 = 0;
                    EncodedStringValue[] array4 = {v};
                    array3 = array4;
                }
                array = array3;
            } else {
                i = length;
                i2 = 0;
                EncodedStringValue[] array5 = headers2.getEncodedStringValues(addrType);
                array = array5;
            }
            if (array != null) {
                headers = headers2;
                long msgId = ContentUris.parseId(uri);
                updateAddress(msgId, addrType, array);
                if (addrType == 151) {
                    int length2 = array.length;
                    int addrType2 = i2;
                    while (addrType2 < length2) {
                        EncodedStringValue v2 = array[addrType2];
                        if (v2 == null) {
                            array2 = array;
                        } else {
                            array2 = array;
                            recipients.add(v2.getString());
                        }
                        addrType2++;
                        array = array2;
                    }
                }
            } else {
                headers = headers2;
            }
            i3++;
            headers2 = headers;
            iArr = iArr2;
            length = i;
        }
        if (!recipients.isEmpty()) {
            long threadId = Telephony.Threads.getOrCreateThreadId(this.mContext, recipients);
            values.put("thread_id", Long.valueOf(threadId));
        }
        SqliteWrapper.update(this.mContext, this.mContentResolver, uri, values, null, null);
    }

    private void updatePart(Uri uri, PduPart part, HashMap<Uri, InputStream> preOpenedFiles) throws MmsException {
        ContentValues values = new ContentValues(7);
        int charset = part.getCharset();
        if (charset != 0) {
            values.put("chset", Integer.valueOf(charset));
        }
        if (part.getContentType() != null) {
            String contentType = toIsoString(part.getContentType());
            values.put("ct", contentType);
            if (part.getFilename() != null) {
                String fileName = new String(part.getFilename());
                values.put("fn", fileName);
            }
            if (part.getName() != null) {
                String name = new String(part.getName());
                values.put(XmlConstants.ATTRIBUTE_NAME, name);
            }
            Object value = null;
            if (part.getContentDisposition() != null) {
                value = toIsoString(part.getContentDisposition());
                values.put("cd", (String) value);
            }
            if (part.getContentId() != null) {
                value = toIsoString(part.getContentId());
                values.put("cid", (String) value);
            }
            if (part.getContentLocation() != null) {
                Object value2 = toIsoString(part.getContentLocation());
                values.put("cl", (String) value2);
            }
            SqliteWrapper.update(this.mContext, this.mContentResolver, uri, values, null, null);
            if (part.getData() != null || !uri.equals(part.getDataUri())) {
                persistData(part, uri, contentType, preOpenedFiles);
                return;
            }
            return;
        }
        throw new MmsException("MIME type of the part must be set.");
    }

    public void updateParts(Uri uri, PduBody body, HashMap<Uri, InputStream> preOpenedFiles) throws MmsException {
        try {
            synchronized (PDU_CACHE_INSTANCE) {
                if (PDU_CACHE_INSTANCE.isUpdating(uri)) {
                    try {
                        PDU_CACHE_INSTANCE.wait();
                    } catch (InterruptedException e) {
                        Log.e(TAG, "updateParts: ", e);
                    }
                    PduCacheEntry cacheEntry = PDU_CACHE_INSTANCE.get(uri);
                    if (cacheEntry != null) {
                        ((MultimediaMessagePdu) cacheEntry.getPdu()).setBody(body);
                    }
                }
                PDU_CACHE_INSTANCE.setUpdating(uri, true);
            }
            ArrayList<PduPart> toBeCreated = new ArrayList<>();
            HashMap<Uri, PduPart> toBeUpdated = new HashMap<>();
            int partsNum = body.getPartsNum();
            StringBuilder filter = new StringBuilder().append('(');
            for (int i = 0; i < partsNum; i++) {
                PduPart part = body.getPart(i);
                Uri partUri = part.getDataUri();
                if (partUri != null && !TextUtils.isEmpty(partUri.getAuthority()) && partUri.getAuthority().startsWith(PhoneConstants.APN_TYPE_MMS)) {
                    toBeUpdated.put(partUri, part);
                    if (filter.length() > 1) {
                        filter.append(" AND ");
                    }
                    filter.append(HbpcdLookup.ID);
                    filter.append("!=");
                    DatabaseUtils.appendEscapedSQLString(filter, partUri.getLastPathSegment());
                }
                toBeCreated.add(part);
            }
            filter.append(')');
            long msgId = ContentUris.parseId(uri);
            SqliteWrapper.delete(this.mContext, this.mContentResolver, Uri.parse(Telephony.Mms.CONTENT_URI + "/" + msgId + "/part"), filter.length() > 2 ? filter.toString() : null, null);
            Iterator<PduPart> it = toBeCreated.iterator();
            while (it.hasNext()) {
                persistPart(it.next(), msgId, preOpenedFiles);
            }
            for (Map.Entry<Uri, PduPart> e2 : toBeUpdated.entrySet()) {
                updatePart(e2.getKey(), e2.getValue(), preOpenedFiles);
            }
            synchronized (PDU_CACHE_INSTANCE) {
                PDU_CACHE_INSTANCE.setUpdating(uri, false);
                PDU_CACHE_INSTANCE.notifyAll();
            }
        } catch (Throwable th) {
            synchronized (PDU_CACHE_INSTANCE) {
                PDU_CACHE_INSTANCE.setUpdating(uri, false);
                PDU_CACHE_INSTANCE.notifyAll();
                throw th;
            }
        }
    }

    public Uri persist(GenericPdu pdu, Uri uri, boolean createThreadId, boolean groupMmsEnabled, HashMap<Uri, InputStream> preOpenedFiles) throws MmsException {
        long msgId;
        int messageSize;
        int i;
        int i2;
        long placeholderId;
        Uri uri2;
        Uri res;
        long msgId2;
        int[] iArr;
        int i3;
        if (uri == null) {
            throw new MmsException("Uri may not be null.");
        }
        try {
            long msgId3 = ContentUris.parseId(uri);
            msgId = msgId3;
        } catch (NumberFormatException e) {
            msgId = -1;
        }
        boolean existingUri = msgId != -1;
        if (!existingUri && MESSAGE_BOX_MAP.get(uri) == null) {
            throw new MmsException("Bad destination, must be one of content://mms/inbox, content://mms/sent, content://mms/drafts, content://mms/outbox, content://mms/temp.");
        }
        synchronized (PDU_CACHE_INSTANCE) {
            try {
                try {
                    if (PDU_CACHE_INSTANCE.isUpdating(uri)) {
                        try {
                            PDU_CACHE_INSTANCE.wait();
                        } catch (InterruptedException e2) {
                            Log.e(TAG, "persist1: ", e2);
                        }
                    }
                    PDU_CACHE_INSTANCE.purge(uri);
                    PduHeaders header = pdu.getPduHeaders();
                    ContentValues values = new ContentValues();
                    Set<Map.Entry<Integer, String>> set = ENCODED_STRING_COLUMN_NAME_MAP.entrySet();
                    for (Map.Entry<Integer, String> e3 : set) {
                        int field = e3.getKey().intValue();
                        EncodedStringValue encodedString = header.getEncodedStringValue(field);
                        if (encodedString != null) {
                            String charsetColumn = CHARSET_COLUMN_NAME_MAP.get(Integer.valueOf(field));
                            values.put(e3.getValue(), toIsoString(encodedString.getTextString()));
                            values.put(charsetColumn, Integer.valueOf(encodedString.getCharacterSet()));
                        }
                    }
                    Set<Map.Entry<Integer, String>> set2 = TEXT_STRING_COLUMN_NAME_MAP.entrySet();
                    for (Map.Entry<Integer, String> e4 : set2) {
                        byte[] text = header.getTextString(e4.getKey().intValue());
                        if (text != null) {
                            values.put(e4.getValue(), toIsoString(text));
                        }
                    }
                    Set<Map.Entry<Integer, String>> set3 = OCTET_COLUMN_NAME_MAP.entrySet();
                    for (Map.Entry<Integer, String> e5 : set3) {
                        int b = header.getOctet(e5.getKey().intValue());
                        if (b != 0) {
                            values.put(e5.getValue(), Integer.valueOf(b));
                        }
                    }
                    Set<Map.Entry<Integer, String>> set4 = LONG_COLUMN_NAME_MAP.entrySet();
                    for (Map.Entry<Integer, String> e6 : set4) {
                        long l = header.getLongInteger(e6.getKey().intValue());
                        if (l != -1) {
                            values.put(e6.getValue(), Long.valueOf(l));
                        }
                    }
                    HashMap<Integer, EncodedStringValue[]> addressMap = new HashMap<>(ADDRESS_FIELDS.length);
                    int[] iArr2 = ADDRESS_FIELDS;
                    int length = iArr2.length;
                    int i4 = 0;
                    while (i4 < length) {
                        int addrType = iArr2[i4];
                        EncodedStringValue[] array = null;
                        if (addrType == 137) {
                            EncodedStringValue v = header.getEncodedStringValue(addrType);
                            if (v == null) {
                                iArr = iArr2;
                                i3 = length;
                            } else {
                                iArr = iArr2;
                                i3 = length;
                                array = new EncodedStringValue[]{v};
                            }
                        } else {
                            iArr = iArr2;
                            i3 = length;
                            array = header.getEncodedStringValues(addrType);
                        }
                        addressMap.put(Integer.valueOf(addrType), array);
                        i4++;
                        iArr2 = iArr;
                        length = i3;
                    }
                    HashSet<String> recipients = new HashSet<>();
                    int msgType = pdu.getMessageType();
                    if (msgType == 130 || msgType == 132 || msgType == 128) {
                        switch (msgType) {
                            case 128:
                                loadRecipients(151, recipients, addressMap, false);
                                break;
                            case 130:
                            case 132:
                                loadRecipients(137, recipients, addressMap, false);
                                if (groupMmsEnabled) {
                                    loadRecipients(151, recipients, addressMap, true);
                                    loadRecipients(130, recipients, addressMap, true);
                                    break;
                                }
                                break;
                        }
                        long threadId = 0;
                        if (createThreadId && !recipients.isEmpty()) {
                            threadId = Telephony.Threads.getOrCreateThreadId(this.mContext, recipients);
                        }
                        values.put("thread_id", Long.valueOf(threadId));
                    }
                    long placeholderId2 = System.currentTimeMillis();
                    int i5 = 1;
                    int messageSize2 = 0;
                    if (!(pdu instanceof MultimediaMessagePdu)) {
                        messageSize = 0;
                        i = 1;
                    } else {
                        PduBody body = ((MultimediaMessagePdu) pdu).getBody();
                        if (body == null) {
                            messageSize = 0;
                            i = 1;
                        } else {
                            int partsNum = body.getPartsNum();
                            if (partsNum > 2) {
                                i5 = 0;
                            }
                            int i6 = 0;
                            while (i6 < partsNum) {
                                PduPart part = body.getPart(i6);
                                int messageSize3 = messageSize2 + part.getDataLength();
                                persistPart(part, placeholderId2, preOpenedFiles);
                                int partsNum2 = partsNum;
                                String contentType = getPartContentType(part);
                                if (contentType != null && !ContentType.APP_SMIL.equals(contentType) && !ContentType.TEXT_PLAIN.equals(contentType)) {
                                    i5 = 0;
                                }
                                i6++;
                                messageSize2 = messageSize3;
                                partsNum = partsNum2;
                            }
                            messageSize = messageSize2;
                            i = i5;
                        }
                    }
                    values.put("text_only", Integer.valueOf(i));
                    if (values.getAsInteger("m_size") == null) {
                        values.put("m_size", Integer.valueOf(messageSize));
                    }
                    if (!existingUri) {
                        i2 = 0;
                        placeholderId = placeholderId2;
                        uri2 = uri;
                        res = SqliteWrapper.insert(this.mContext, this.mContentResolver, uri2, values);
                        if (res == null) {
                            throw new MmsException("persist() failed: return null.");
                        }
                        msgId2 = ContentUris.parseId(res);
                    } else {
                        i2 = 0;
                        placeholderId = placeholderId2;
                        SqliteWrapper.update(this.mContext, this.mContentResolver, uri, values, null, null);
                        uri2 = uri;
                        res = uri;
                        msgId2 = msgId;
                    }
                    ContentValues values2 = new ContentValues(1);
                    values2.put("mid", Long.valueOf(msgId2));
                    SqliteWrapper.update(this.mContext, this.mContentResolver, Uri.parse("content://mms/" + placeholderId + "/part"), values2, null, null);
                    if (!existingUri) {
                        res = Uri.parse(uri2 + "/" + msgId2);
                    }
                    int[] iArr3 = ADDRESS_FIELDS;
                    int length2 = iArr3.length;
                    int i7 = i2;
                    while (i7 < length2) {
                        int addrType2 = iArr3[i7];
                        int[] iArr4 = iArr3;
                        EncodedStringValue[] array2 = addressMap.get(Integer.valueOf(addrType2));
                        if (array2 != null) {
                            persistAddress(msgId2, addrType2, array2);
                        }
                        i7++;
                        iArr3 = iArr4;
                    }
                    return res;
                } catch (Throwable th) {
                    th = th;
                    while (true) {
                        try {
                            break;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    private void loadRecipients(int addressType, HashSet<String> recipients, HashMap<Integer, EncodedStringValue[]> addressMap, boolean excludeMyNumber) {
        EncodedStringValue[] array = addressMap.get(Integer.valueOf(addressType));
        if (array == null) {
            return;
        }
        if (excludeMyNumber && array.length == 1) {
            return;
        }
        SubscriptionManager subscriptionManager = SubscriptionManager.from(this.mContext);
        Set<String> myPhoneNumbers = new HashSet<>();
        if (excludeMyNumber) {
            for (SubscriptionInfo subInfo : subscriptionManager.getActiveSubscriptionInfoList()) {
                String myNumber = ((TelephonyManager) this.mContext.getSystemService(TelephonyManager.class)).createForSubscriptionId(subInfo.getSubscriptionId()).getLine1Number();
                if (myNumber != null) {
                    myPhoneNumbers.add(myNumber);
                }
            }
        }
        for (EncodedStringValue v : array) {
            if (v != null) {
                String number = v.getString();
                if (excludeMyNumber) {
                    Iterator<String> it = myPhoneNumbers.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (!PhoneNumberUtils.compare(number, it.next()) && !recipients.contains(number)) {
                            recipients.add(number);
                            break;
                        }
                    }
                } else if (!recipients.contains(number)) {
                    recipients.add(number);
                }
            }
        }
    }

    public Uri move(Uri from, Uri to) throws MmsException {
        long msgId = ContentUris.parseId(from);
        if (msgId == -1) {
            throw new MmsException("Error! ID of the message: -1.");
        }
        Integer msgBox = MESSAGE_BOX_MAP.get(to);
        if (msgBox == null) {
            throw new MmsException("Bad destination, must be one of content://mms/inbox, content://mms/sent, content://mms/drafts, content://mms/outbox, content://mms/temp.");
        }
        ContentValues values = new ContentValues(1);
        values.put("msg_box", msgBox);
        SqliteWrapper.update(this.mContext, this.mContentResolver, from, values, null, null);
        return ContentUris.withAppendedId(to, msgId);
    }

    public static String toIsoString(byte[] bytes) {
        try {
            return new String(bytes, CharacterSets.MIMENAME_ISO_8859_1);
        } catch (UnsupportedEncodingException e) {
            Log.e(TAG, "ISO_8859_1 must be supported!", e);
            return "";
        }
    }

    public static byte[] getBytes(String data) {
        try {
            return data.getBytes(CharacterSets.MIMENAME_ISO_8859_1);
        } catch (UnsupportedEncodingException e) {
            Log.e(TAG, "ISO_8859_1 must be supported!", e);
            return new byte[0];
        }
    }

    public void release() {
        Uri uri = Uri.parse(TEMPORARY_DRM_OBJECT_URI);
        SqliteWrapper.delete(this.mContext, this.mContentResolver, uri, null, null);
        this.mDrmManagerClient.release();
    }

    public Cursor getPendingMessages(long dueTime) {
        Uri.Builder uriBuilder = Telephony.MmsSms.PendingMessages.CONTENT_URI.buildUpon();
        uriBuilder.appendQueryParameter("protocol", PhoneConstants.APN_TYPE_MMS);
        String[] selectionArgs = {String.valueOf(10), String.valueOf(dueTime)};
        return SqliteWrapper.query(this.mContext, this.mContentResolver, uriBuilder.build(), null, "err_type < ? AND due_time <= ?", selectionArgs, "due_time");
    }
}
