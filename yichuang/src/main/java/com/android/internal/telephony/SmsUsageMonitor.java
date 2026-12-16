package com.android.internal.telephony;

import android.R;
import android.app.role.RoleManager;
import android.compat.annotation.UnsupportedAppUsage;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.XmlResourceParser;
import android.database.ContentObserver;
import android.os.Binder;
import android.os.Handler;
import android.os.UserHandle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.AtomicFile;
import com.android.internal.telephony.util.XmlUtils;
import com.android.telephony.Rlog;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class SmsUsageMonitor {
    public static final int PREMIUM_SMS_PERMISSION_ALWAYS_ALLOW = 3;
    public static final int PREMIUM_SMS_PERMISSION_ASK_USER = 1;
    public static final int PREMIUM_SMS_PERMISSION_NEVER_ALLOW = 2;
    public static final int PREMIUM_SMS_PERMISSION_UNKNOWN = 0;
    private final AtomicBoolean mCheckEnabled;
    private final int mCheckPeriod;
    private final Context mContext;
    private String mCurrentCountry;
    private ShortCodePatternMatcher mCurrentPatternMatcher;
    private final int mMaxAllowed;
    private final File mPatternFile;
    private long mPatternFileLastModified;
    private int mPatternFileVersion;
    private AtomicFile mPolicyFile;
    private final HashMap<String, Integer> mPremiumSmsPolicy;
    private RoleManager mRoleManager;
    private final SettingsObserverHandler mSettingsObserverHandler;
    private final HashMap<String, ArrayList<Long>> mSmsStamp = new HashMap<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public interface SmsAuthorizationCallback {
        void onAuthorizationResult(boolean z);
    }

    public static int mergeShortCodeCategories(int i, int i2) {
        return i > i2 ? i : i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class ShortCodePatternMatcher {
        private final Pattern mFreeShortCodePattern;
        private final Pattern mPremiumShortCodePattern;
        private final Pattern mShortCodePattern;
        private final Pattern mStandardShortCodePattern;

        ShortCodePatternMatcher(String str, String str2, String str3, String str4) {
            this.mShortCodePattern = str != null ? Pattern.compile(str) : null;
            this.mPremiumShortCodePattern = str2 != null ? Pattern.compile(str2) : null;
            this.mFreeShortCodePattern = str3 != null ? Pattern.compile(str3) : null;
            this.mStandardShortCodePattern = str4 != null ? Pattern.compile(str4) : null;
        }

        int getNumberCategory(String str) {
            Pattern pattern = this.mFreeShortCodePattern;
            if (pattern != null && pattern.matcher(str).matches()) {
                return 1;
            }
            Pattern pattern2 = this.mStandardShortCodePattern;
            if (pattern2 != null && pattern2.matcher(str).matches()) {
                return 2;
            }
            Pattern pattern3 = this.mPremiumShortCodePattern;
            if (pattern3 != null && pattern3.matcher(str).matches()) {
                return 4;
            }
            Pattern pattern4 = this.mShortCodePattern;
            return (pattern4 == null || !pattern4.matcher(str).matches()) ? 0 : 3;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private static class SettingsObserver extends ContentObserver {
        private final Context mContext;
        private final AtomicBoolean mEnabled;

        SettingsObserver(Handler handler, Context context, AtomicBoolean atomicBoolean) {
            super(handler);
            this.mContext = context;
            this.mEnabled = atomicBoolean;
            onChange(false);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            this.mEnabled.set(Settings.Global.getInt(this.mContext.getContentResolver(), "sms_short_code_confirmation", 1) != 0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private static class SettingsObserverHandler extends Handler {
        SettingsObserverHandler(Context context, AtomicBoolean atomicBoolean) {
            context.getContentResolver().registerContentObserver(Settings.Global.getUriFor("sms_short_code_confirmation"), false, new SettingsObserver(this, context, atomicBoolean));
        }
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public SmsUsageMonitor(Context context) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.mCheckEnabled = atomicBoolean;
        this.mPatternFile = new File("/data/misc/sms/codes");
        this.mPatternFileLastModified = 0L;
        this.mPatternFileVersion = -1;
        this.mPremiumSmsPolicy = new HashMap<>();
        this.mContext = context;
        ContentResolver contentResolver = context.getContentResolver();
        this.mRoleManager = (RoleManager) context.getSystemService("role");
        this.mMaxAllowed = Settings.Global.getInt(contentResolver, "sms_outgoing_check_max_count", 30);
        this.mCheckPeriod = Settings.Global.getInt(contentResolver, "sms_outgoing_check_interval_ms", ServiceStateTracker.DEFAULT_GPRS_CHECK_PERIOD_MILLIS);
        this.mSettingsObserverHandler = new SettingsObserverHandler(context, atomicBoolean);
        loadPremiumSmsPolicyDb();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
    
        if (r2 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003a, code lost:
    
        if (r2 == null) goto L26;
     */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0022: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:29:0x0022 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.android.internal.telephony.SmsUsageMonitor.ShortCodePatternMatcher getPatternMatcherFromFile(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "SmsUsageMonitor"
            r1 = 0
            java.io.FileReader r2 = new java.io.FileReader     // Catch: java.lang.Throwable -> L26 org.xmlpull.v1.XmlPullParserException -> L28 java.io.FileNotFoundException -> L2b
            java.io.File r3 = r5.mPatternFile     // Catch: java.lang.Throwable -> L26 org.xmlpull.v1.XmlPullParserException -> L28 java.io.FileNotFoundException -> L2b
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L26 org.xmlpull.v1.XmlPullParserException -> L28 java.io.FileNotFoundException -> L2b
            org.xmlpull.v1.XmlPullParser r3 = android.util.Xml.newPullParser()     // Catch: java.lang.Throwable -> L21 org.xmlpull.v1.XmlPullParserException -> L24 java.io.FileNotFoundException -> L40
            r3.setInput(r2)     // Catch: java.lang.Throwable -> L21 org.xmlpull.v1.XmlPullParserException -> L24 java.io.FileNotFoundException -> L40
            com.android.internal.telephony.SmsUsageMonitor$ShortCodePatternMatcher r6 = r5.getPatternMatcherFromXmlParser(r3, r6)     // Catch: java.lang.Throwable -> L21 org.xmlpull.v1.XmlPullParserException -> L24 java.io.FileNotFoundException -> L40
            java.io.File r0 = r5.mPatternFile
            long r0 = r0.lastModified()
            r5.mPatternFileLastModified = r0
            r2.close()     // Catch: java.io.IOException -> L20
        L20:
            return r6
        L21:
            r6 = move-exception
            r1 = r2
            goto L51
        L24:
            r6 = move-exception
            goto L2d
        L26:
            r6 = move-exception
            goto L51
        L28:
            r6 = move-exception
            r2 = r1
            goto L2d
        L2b:
            r2 = r1
            goto L40
        L2d:
            java.lang.String r3 = "XML parser exception reading short code pattern file"
            com.android.telephony.Rlog.e(r0, r3, r6)     // Catch: java.lang.Throwable -> L21
            java.io.File r6 = r5.mPatternFile
            long r3 = r6.lastModified()
            r5.mPatternFileLastModified = r3
            if (r2 == 0) goto L50
        L3c:
            r2.close()     // Catch: java.io.IOException -> L50
            goto L50
        L40:
            java.lang.String r6 = "Short Code Pattern File not found"
            com.android.telephony.Rlog.e(r0, r6)     // Catch: java.lang.Throwable -> L21
            java.io.File r6 = r5.mPatternFile
            long r3 = r6.lastModified()
            r5.mPatternFileLastModified = r3
            if (r2 == 0) goto L50
            goto L3c
        L50:
            return r1
        L51:
            java.io.File r0 = r5.mPatternFile
            long r2 = r0.lastModified()
            r5.mPatternFileLastModified = r2
            if (r1 == 0) goto L5e
            r1.close()     // Catch: java.io.IOException -> L5e
        L5e:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.SmsUsageMonitor.getPatternMatcherFromFile(java.lang.String):com.android.internal.telephony.SmsUsageMonitor$ShortCodePatternMatcher");
    }

    private ShortCodePatternMatcher getPatternMatcherFromResource(String str) {
        XmlResourceParser xmlResourceParser = null;
        try {
            xmlResourceParser = this.mContext.getResources().getXml(R.xml.storage_list);
            return getPatternMatcherFromXmlParser(xmlResourceParser, str);
        } finally {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
        }
    }

    private ShortCodePatternMatcher getPatternMatcherFromXmlParser(XmlPullParser xmlPullParser, String str) {
        try {
            XmlUtils.beginDocument(xmlPullParser, "shortcodes");
            while (true) {
                XmlUtils.nextElement(xmlPullParser);
                String name = xmlPullParser.getName();
                if (name == null) {
                    Rlog.e("SmsUsageMonitor", "Parsing pattern data found null");
                    break;
                }
                if (name.equals("shortcode")) {
                    if (str.equals(xmlPullParser.getAttributeValue(null, "country"))) {
                        return new ShortCodePatternMatcher(xmlPullParser.getAttributeValue(null, "pattern"), xmlPullParser.getAttributeValue(null, "premium"), xmlPullParser.getAttributeValue(null, "free"), xmlPullParser.getAttributeValue(null, "standard"));
                    }
                } else {
                    Rlog.e("SmsUsageMonitor", "Error: skipping unknown XML tag " + name);
                }
            }
        } catch (IOException e) {
            Rlog.e("SmsUsageMonitor", "I/O exception reading short code patterns", e);
        } catch (XmlPullParserException e2) {
            Rlog.e("SmsUsageMonitor", "XML parser exception reading short code patterns", e2);
        }
        return null;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public boolean check(String str, int i) {
        if (((IOplusSmsManager) OplusTelephonyFactory.getInstance().getFeature(IOplusSmsManager.DEFAULT, new Object[0])).oemCheck(str, this.mContext)) {
            return true;
        }
        synchronized (this.mSmsStamp) {
            try {
                removeExpiredTimestamps();
                ArrayList<Long> arrayList = this.mSmsStamp.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.mSmsStamp.put(str, arrayList);
                }
                if (this.mRoleManager.getRoleHolders("android.app.role.SMS").contains(str)) {
                    return true;
                }
                return isUnderLimit(arrayList, i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int checkDestination(String str, String str2) {
        String str3;
        synchronized (this.mSettingsObserverHandler) {
            try {
                if (((TelephonyManager) this.mContext.getSystemService(TelephonyManager.class)).isEmergencyNumber(str)) {
                    return 0;
                }
                if (!this.mCheckEnabled.get()) {
                    return 0;
                }
                if (str2 != null && ((str3 = this.mCurrentCountry) == null || !str2.equals(str3) || this.mPatternFile.lastModified() != this.mPatternFileLastModified)) {
                    if (this.mPatternFile.exists()) {
                        this.mCurrentPatternMatcher = getPatternMatcherFromFile(str2);
                        this.mPatternFileVersion = getPatternFileVersionFromFile();
                    } else {
                        this.mCurrentPatternMatcher = getPatternMatcherFromResource(str2);
                        this.mPatternFileVersion = -1;
                    }
                    this.mCurrentCountry = str2;
                }
                ShortCodePatternMatcher shortCodePatternMatcher = this.mCurrentPatternMatcher;
                if (shortCodePatternMatcher != null) {
                    return shortCodePatternMatcher.getNumberCategory(str);
                }
                Rlog.e("SmsUsageMonitor", "No patterns for \"" + str2 + "\": using generic short code rule");
                return str.length() <= 5 ? 3 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e9, code lost:
    
        if (r1 == null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d2, code lost:
    
        if (r1 == null) goto L69;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void loadPremiumSmsPolicyDb() {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.SmsUsageMonitor.loadPremiumSmsPolicyDb():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writePremiumSmsPolicyDb() {
        FileOutputStream fileOutputStream;
        IOException e;
        synchronized (this.mPremiumSmsPolicy) {
            try {
                try {
                    fileOutputStream = this.mPolicyFile.startWrite();
                    try {
                        FastXmlSerializer fastXmlSerializer = new FastXmlSerializer();
                        fastXmlSerializer.setOutput(fileOutputStream, StandardCharsets.UTF_8.name());
                        fastXmlSerializer.startDocument(null, Boolean.TRUE);
                        fastXmlSerializer.startTag(null, "premium-sms-policy");
                        for (Map.Entry<String, Integer> entry : this.mPremiumSmsPolicy.entrySet()) {
                            fastXmlSerializer.startTag(null, "package");
                            fastXmlSerializer.attribute(null, "name", entry.getKey());
                            fastXmlSerializer.attribute(null, "sms-policy", entry.getValue().toString());
                            fastXmlSerializer.endTag(null, "package");
                        }
                        fastXmlSerializer.endTag(null, "premium-sms-policy");
                        fastXmlSerializer.endDocument();
                        this.mPolicyFile.finishWrite(fileOutputStream);
                    } catch (IOException e2) {
                        e = e2;
                        Rlog.e("SmsUsageMonitor", "Unable to write premium SMS policy database", e);
                        if (fileOutputStream != null) {
                            this.mPolicyFile.failWrite(fileOutputStream);
                        }
                    }
                } catch (IOException e3) {
                    fileOutputStream = null;
                    e = e3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int getPremiumSmsPermission(String str) {
        checkCallerIsSystemOrPhoneOrSameApp(str);
        synchronized (this.mPremiumSmsPolicy) {
            try {
                Integer num = this.mPremiumSmsPolicy.get(str);
                if (num == null) {
                    return 0;
                }
                return num.intValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setPremiumSmsPermission(String str, int i) {
        checkCallerIsSystemOrPhoneApp();
        if (i < 1 || i > 3) {
            throw new IllegalArgumentException("invalid SMS permission type " + i);
        }
        synchronized (this.mPremiumSmsPolicy) {
            this.mPremiumSmsPolicy.put(str, Integer.valueOf(i));
        }
        new Thread(new Runnable() { // from class: com.android.internal.telephony.SmsUsageMonitor.1
            @Override // java.lang.Runnable
            public void run() {
                SmsUsageMonitor.this.writePremiumSmsPolicyDb();
            }
        }).start();
    }

    public void authorizeOutgoingSms(PackageInfo packageInfo, String str, String str2, SmsAuthorizationCallback smsAuthorizationCallback, Handler handler) {
        smsAuthorizationCallback.onAuthorizationResult(true);
    }

    public boolean isSmsAuthorizationEnabled() {
        return this.mContext.getResources().getBoolean(17891887);
    }

    private void checkCallerIsSystemOrPhoneOrSameApp(String str) {
        int callingUid = Binder.getCallingUid();
        int appId = UserHandle.getAppId(callingUid);
        if (appId == 1000 || appId == 1001 || callingUid == 0) {
            return;
        }
        String str2 = "Calling uid " + callingUid + " gave package " + str + " which is either unknown or owned by another uid";
        try {
            if (UserHandle.getAppId(this.mContext.getPackageManager().getApplicationInfoAsUser(str, 0, UserHandle.getUserHandleForUid(callingUid)).uid) == UserHandle.getAppId(callingUid)) {
            } else {
                throw new SecurityException(str2);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            throw new SecurityException(str2);
        }
    }

    private static void checkCallerIsSystemOrPhoneApp() {
        int callingUid = Binder.getCallingUid();
        int appId = UserHandle.getAppId(callingUid);
        if (appId == 1000 || appId == 1001 || callingUid == 0) {
            return;
        }
        throw new SecurityException("Disallowed call for uid " + callingUid);
    }

    private void removeExpiredTimestamps() {
        long currentTimeMillis = System.currentTimeMillis() - this.mCheckPeriod;
        synchronized (this.mSmsStamp) {
            try {
                Iterator<Map.Entry<String, ArrayList<Long>>> it = this.mSmsStamp.entrySet().iterator();
                while (it.hasNext()) {
                    ArrayList<Long> value = it.next().getValue();
                    if (!value.isEmpty() && value.get(value.size() - 1).longValue() >= currentTimeMillis) {
                    }
                    it.remove();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean isUnderLimit(ArrayList<Long> arrayList, int i) {
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        Long valueOf = Long.valueOf(currentTimeMillis);
        long j = currentTimeMillis - this.mCheckPeriod;
        while (true) {
            if (arrayList.isEmpty() || arrayList.get(0).longValue() >= j) {
                break;
            }
            arrayList.remove(0);
        }
        if (arrayList.size() + i > this.mMaxAllowed) {
            return false;
        }
        for (i2 = 0; i2 < i; i2++) {
            arrayList.add(valueOf);
        }
        return true;
    }

    private int getPatternFileVersionFromFile() {
        BufferedReader bufferedReader;
        String readLine;
        File file = new File("/data/misc/sms/metadata/version");
        if (!file.exists()) {
            return -1;
        }
        BufferedReader bufferedReader2 = null;
        try {
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader(file));
                } catch (IOException e) {
                    Rlog.e("SmsUsageMonitor", "File reader exception closing short code pattern file version reader", e);
                    return -1;
                }
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            readLine = bufferedReader.readLine();
        } catch (IOException e3) {
            e = e3;
            bufferedReader2 = bufferedReader;
            Rlog.e("SmsUsageMonitor", "File reader exception reading short code pattern file version", e);
            if (bufferedReader2 == null) {
                return -1;
            }
            bufferedReader2.close();
            return -1;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException e4) {
                    Rlog.e("SmsUsageMonitor", "File reader exception closing short code pattern file version reader", e4);
                }
            }
            throw th;
        }
        if (readLine != null) {
            int parseInt = Integer.parseInt(readLine);
            try {
                bufferedReader.close();
            } catch (IOException e5) {
                Rlog.e("SmsUsageMonitor", "File reader exception closing short code pattern file version reader", e5);
            }
            return parseInt;
        }
        bufferedReader.close();
        return -1;
    }

    public int getShortCodeXmlFileVersion() {
        return this.mPatternFileVersion;
    }
}
