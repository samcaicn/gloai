package com.android.internal.telephony;

import android.compat.annotation.UnsupportedAppUsage;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.os.RemoteException;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyFrameworkInitializer;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.IIccPhoneBook;
import com.android.internal.telephony.uicc.AdnRecord;
import com.android.internal.telephony.uicc.IccConstants;
import com.android.telephony.Rlog;
import java.util.List;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class IccProvider extends ContentProvider {
    protected static final int ADN = 1;
    protected static final int ADN_SUB = 2;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private static final boolean DBG = true;
    protected static final int FDN = 3;
    protected static final int FDN_SUB = 4;
    protected static final int SDN = 5;
    protected static final int SDN_SUB = 6;

    @VisibleForTesting
    public static final String STR_ANRS = "anrs";
    public static final String STR_INDEX = "index";

    @VisibleForTesting
    public static final String STR_NEW_ANRS = "newAnrs";

    @VisibleForTesting
    public static final String STR_NEW_EMAILS = "newEmails";

    @VisibleForTesting
    public static final String STR_NEW_NUMBER = "newNumber";

    @VisibleForTesting
    public static final String STR_NEW_TAG = "newTag";
    public static final String STR_OP = "operator";

    @VisibleForTesting
    public static final String STR_PIN2 = "pin2";

    @VisibleForTesting
    public static final String STR_TAG = "tag";
    protected static final int UPB = 7;
    protected static final int UPB_SUB = 8;
    private static final UriMatcher URL_MATCHER;
    private SubscriptionManager mSubscriptionManager;

    @VisibleForTesting
    public static final String STR_NUMBER = "number";

    @VisibleForTesting
    public static final String STR_EMAILS = "emails";

    @UnsupportedAppUsage
    private static final String[] ADDRESS_BOOK_COLUMN_NAMES = {"_id", "name", STR_NUMBER, STR_EMAILS, "additionalNumber"};
    private IccProviderWrapper mWrapper = new IccProviderWrapper();
    private IOplusIccProvider mOplusIccProvider = (IOplusIccProvider) OplusTelephonyFactory.getInstance().getFeature(IOplusIccProvider.DEFAULT, this);
    private IOplusUiccManager mOplusUiccManager = (IOplusUiccManager) OplusTelephonyFactory.getInstance().getFeature(IOplusUiccManager.DEFAULT, new Object[0]);

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        URL_MATCHER = uriMatcher;
        uriMatcher.addURI("icc", "adn", 1);
        uriMatcher.addURI("icc", "adn/subId/#", 2);
        uriMatcher.addURI("icc", "fdn", 3);
        uriMatcher.addURI("icc", "fdn/subId/#", 4);
        uriMatcher.addURI("icc", "sdn", 5);
        uriMatcher.addURI("icc", "sdn/subId/#", 6);
        uriMatcher.addURI("icc", "pbr", 7);
        uriMatcher.addURI("icc", "pbr/subId/#", 8);
    }

    @UnsupportedAppUsage
    public IccProvider() {
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.mSubscriptionManager = SubscriptionManager.from(getContext());
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (this.mOplusUiccManager.isSimProtectContact(getContext(), getCallingPackage())) {
            return null;
        }
        log("query");
        Cursor query = this.mOplusIccProvider.query(uri, strArr, str, strArr2, str2, getContext());
        if (query != null) {
            return query;
        }
        int match = URL_MATCHER.match(uri);
        if (match != 9) {
            switch (match) {
                case 1:
                    return loadFromEf(28474, SubscriptionManager.getDefaultSubscriptionId());
                case 2:
                    return loadFromEf(28474, getRequestSubId(uri));
                case 3:
                    return loadFromEf(IccConstants.EF_FDN, SubscriptionManager.getDefaultSubscriptionId());
                case 4:
                    return loadFromEf(IccConstants.EF_FDN, getRequestSubId(uri));
                case 5:
                    return loadFromEf(IccConstants.EF_SDN, SubscriptionManager.getDefaultSubscriptionId());
                case 6:
                    return loadFromEf(IccConstants.EF_SDN, getRequestSubId(uri));
                default:
                    throw new IllegalArgumentException("Unknown URL " + uri);
            }
        }
        return loadAllSimContacts(28474);
    }

    private Cursor loadAllSimContacts(int i) {
        Cursor[] cursorArr;
        List activeSubscriptionInfoList = this.mSubscriptionManager.getActiveSubscriptionInfoList(false);
        if (activeSubscriptionInfoList == null || activeSubscriptionInfoList.size() == 0) {
            cursorArr = new Cursor[0];
        } else {
            int size = activeSubscriptionInfoList.size();
            cursorArr = new Cursor[size];
            for (int i2 = 0; i2 < size; i2++) {
                int subscriptionId = ((SubscriptionInfo) activeSubscriptionInfoList.get(i2)).getSubscriptionId();
                cursorArr[i2] = loadFromEf(i, subscriptionId);
                Rlog.i("IccProvider", "ADN Records loaded for Subscription ::" + subscriptionId);
            }
        }
        return new MergeCursor(cursorArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        int match = URL_MATCHER.match(uri);
        if (match != 9) {
            switch (match) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    return "vnd.android.cursor.dir/sim-contact";
                default:
                    throw new IllegalArgumentException("Unknown URL " + uri);
            }
        }
        return "vnd.android.cursor.dir/sim-contact";
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00d5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00d7  */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.net.Uri insert(android.net.Uri r18, android.content.ContentValues r19) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.IccProvider.insert(android.net.Uri, android.content.ContentValues):android.net.Uri");
    }

    private String normalizeValue(String str) {
        int length = str.length();
        if (length == 0) {
            log("len of input String is 0");
            return str;
        }
        if (str.charAt(0) != '\'') {
            return str;
        }
        int i = length - 1;
        return str.charAt(i) == '\'' ? str.substring(1, i) : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0186 A[EDGE_INSN: B:63:0x0186->B:64:0x0186 BREAK  A[LOOP:0: B:19:0x0088->B:25:0x00d3], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x020c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0199  */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int delete(android.net.Uri r23, java.lang.String r24, java.lang.String[] r25) {
        /*
            Method dump skipped, instructions count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.IccProvider.delete(android.net.Uri, java.lang.String, java.lang.String[]):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0089  */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int update(android.net.Uri r6, android.content.ContentValues r7, java.lang.String r8, java.lang.String[] r9) {
        /*
            r5 = this;
            com.android.internal.telephony.IOplusUiccManager r8 = r5.mOplusUiccManager
            android.content.Context r9 = r5.getContext()
            java.lang.String r0 = r5.getCallingPackage()
            boolean r8 = r8.isSimProtectContact(r9, r0)
            r9 = 0
            if (r8 == 0) goto L12
            return r9
        L12:
            java.lang.String r8 = "update"
            r5.log(r8)
            android.content.UriMatcher r8 = com.android.internal.telephony.IccProvider.URL_MATCHER
            int r8 = r8.match(r6)
            r0 = 28474(0x6f3a, float:3.99E-41)
            r1 = 1
            r2 = 0
            if (r8 == r1) goto L75
            r3 = 2
            if (r8 == r3) goto L70
            r0 = 3
            java.lang.String r3 = "pin2"
            r4 = 28475(0x6f3b, float:3.9902E-41)
            if (r8 == r0) goto L67
            r0 = 4
            if (r8 == r0) goto L5c
            r0 = 7
            r3 = 20272(0x4f30, float:2.8407E-41)
            if (r8 == r0) goto L57
            r0 = 8
            if (r8 != r0) goto L40
            int r8 = r5.getRequestSubId(r6)
        L3d:
            r0 = r3
        L3e:
            r3 = r2
            goto L7a
        L40:
            java.lang.UnsupportedOperationException r5 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "Cannot insert into URL: "
            r7.append(r8)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r5.<init>(r6)
            throw r5
        L57:
            int r8 = android.telephony.SubscriptionManager.getDefaultSubscriptionId()
            goto L3d
        L5c:
            int r8 = r5.getRequestSubId(r6)
            java.lang.String r0 = r7.getAsString(r3)
        L64:
            r3 = r0
            r0 = r4
            goto L7a
        L67:
            int r8 = android.telephony.SubscriptionManager.getDefaultSubscriptionId()
            java.lang.String r0 = r7.getAsString(r3)
            goto L64
        L70:
            int r8 = r5.getRequestSubId(r6)
            goto L3e
        L75:
            int r8 = android.telephony.SubscriptionManager.getDefaultSubscriptionId()
            goto L3e
        L7a:
            com.android.internal.telephony.IOplusIccProvider r4 = r5.mOplusIccProvider
            if (r4 == 0) goto L82
            android.content.ContentValues r7 = r4.updateValuesFromRecord(r7, r8, r0)
        L82:
            boolean r7 = r5.updateIccRecordInEf(r0, r7, r3, r8)
            if (r7 != 0) goto L89
            return r9
        L89:
            android.content.Context r5 = r5.getContext()
            android.content.ContentResolver r5 = r5.getContentResolver()
            r5.notifyChange(r6, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.IccProvider.update(android.net.Uri, android.content.ContentValues, java.lang.String, java.lang.String[]):int");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MatrixCursor loadFromEf(int i, int i2) {
        log("loadFromEf: efType=0x" + Integer.toHexString(i).toUpperCase(Locale.ROOT) + ", subscription=" + i2);
        List<AdnRecord> list = null;
        try {
            IIccPhoneBook asInterface = IIccPhoneBook.Stub.asInterface(TelephonyFrameworkInitializer.getTelephonyServiceManager().getIccPhoneBookServiceRegisterer().get());
            if (asInterface != null) {
                list = asInterface.getAdnRecordsInEfForSubscriber(i2, i);
            }
        } catch (RemoteException unused) {
        } catch (SecurityException e) {
            log(e.toString());
        }
        if (list != null) {
            int size = list.size();
            MatrixCursor matrixCursor = new MatrixCursor(ADDRESS_BOOK_COLUMN_NAMES, size);
            log("adnRecords.size=" + size);
            for (int i3 = 0; i3 < size; i3++) {
                loadRecord(list.get(i3), matrixCursor, i3);
            }
            return matrixCursor;
        }
        Rlog.w("IccProvider", "Cannot load ADN records");
        return new MatrixCursor(ADDRESS_BOOK_COLUMN_NAMES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean updateIccRecordInEf(int i, ContentValues contentValues, String str, int i2) {
        log("updateIccRecordInEf: efType=" + i + ", values: [ " + contentValues + "  ], subId:" + i2);
        boolean z = false;
        try {
            IIccPhoneBook asInterface = IIccPhoneBook.Stub.asInterface(TelephonyFrameworkInitializer.getTelephonyServiceManager().getIccPhoneBookServiceRegisterer().get());
            if (asInterface != null) {
                z = asInterface.updateAdnRecordsInEfBySearchForSubscriber(i2, i, contentValues, str);
            }
        } catch (RemoteException unused) {
        } catch (SecurityException e) {
            log(e.toString());
        }
        log("updateIccRecordInEf: " + z);
        return z;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private void loadRecord(AdnRecord adnRecord, MatrixCursor matrixCursor, int i) {
        if (this.mOplusIccProvider.loadRecord(adnRecord, matrixCursor, i) || adnRecord.isEmpty()) {
            return;
        }
        Object[] objArr = new Object[5];
        String alphaTag = adnRecord.getAlphaTag();
        String number = adnRecord.getNumber();
        log("loadRecord: " + alphaTag + ", " + Rlog.pii("IccProvider", number));
        objArr[0] = alphaTag;
        objArr[1] = number;
        String[] emails = adnRecord.getEmails();
        if (emails != null) {
            StringBuilder sb = new StringBuilder();
            for (String str : emails) {
                log("Adding email:" + Rlog.pii("IccProvider", str));
                sb.append(str);
                sb.append(",");
            }
            objArr[2] = sb.toString();
        }
        String[] additionalNumbers = adnRecord.getAdditionalNumbers();
        if (additionalNumbers != null) {
            StringBuilder sb2 = new StringBuilder();
            for (String str2 : additionalNumbers) {
                log("Adding anr:" + str2);
                sb2.append(str2);
                sb2.append(":");
            }
            objArr[3] = sb2.toString();
        }
        objArr[4] = Integer.valueOf(i);
        matrixCursor.addRow(objArr);
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private void log(String str) {
        Rlog.d("IccProvider", "[IccProvider] " + str);
    }

    private int getRequestSubId(Uri uri) {
        log("getRequestSubId url: " + uri);
        try {
            return Integer.parseInt(uri.getLastPathSegment());
        } catch (NumberFormatException unused) {
            throw new IllegalArgumentException("Unknown URL " + uri);
        }
    }

    public IIccProviderWrapper getWrapper() {
        return this.mWrapper;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class IccProviderWrapper implements IIccProviderWrapper {
        private IccProviderWrapper() {
        }

        @Override // com.android.internal.telephony.IIccProviderWrapper
        public boolean updateIccRecordInEf(int i, ContentValues contentValues, String str, int i2) {
            return IccProvider.this.updateIccRecordInEf(i, contentValues, str, i2);
        }

        @Override // com.android.internal.telephony.IIccProviderWrapper
        public MatrixCursor loadFromEf(int i, int i2) {
            return IccProvider.this.loadFromEf(i, i2);
        }
    }
}
