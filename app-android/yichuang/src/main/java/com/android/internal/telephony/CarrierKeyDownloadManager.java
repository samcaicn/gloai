package com.android.internal.telephony;

import androidx.annotation.NonNull;
import android.app.AlarmManager;
import android.app.DownloadManager;
import android.app.KeyguardManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.PersistableBundle;
import android.os.UserManager;
import android.telephony.CarrierConfigManager;
import android.telephony.ImsiEncryptionInfo;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.flags.Flags;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class CarrierKeyDownloadManager extends Handler {
    private static final int[] CARRIER_KEY_TYPES = {1, 2};
    private final BroadcastReceiver mBroadcastReceiver;
    private ConnectivityManager mConnectivityManager;
    private final Context mContext;
    private DefaultNetworkCallback mDefaultNetworkCallback;

    @VisibleForTesting
    public long mDownloadId;
    public final DownloadManager mDownloadManager;
    private boolean mIsRequiredToHandleUnlock;
    private KeyguardManager mKeyguardManager;
    private final Phone mPhone;
    private final TelephonyManager mTelephonyManager;
    private String mURL;
    private UserManager mUserManager;

    @VisibleForTesting
    public int mKeyAvailability = 0;
    private boolean mAllowedOverMeteredNetwork = false;
    private boolean mDeleteOldKeyAfterDownload = false;

    @VisibleForTesting
    public String mMccMncForDownload = PhoneConfigurationManager.SSSS;
    public int mCarrierId = -1;
    private final BroadcastReceiver mUserUnlockedReceiver = new BroadcastReceiver() { // from class: com.android.internal.telephony.CarrierKeyDownloadManager.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.USER_UNLOCKED".equals(intent.getAction())) {
                Log.d("CarrierKeyDownloadManager", "Received UserUnlockedReceiver");
                CarrierKeyDownloadManager.this.handleAlarmOrConfigChange();
            }
        }
    };
    private final BroadcastReceiver mDownloadReceiver = new BroadcastReceiver() { // from class: com.android.internal.telephony.CarrierKeyDownloadManager.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.intent.action.DOWNLOAD_COMPLETE")) {
                CarrierKeyDownloadManager.this.logd("Download Complete");
                CarrierKeyDownloadManager carrierKeyDownloadManager = CarrierKeyDownloadManager.this;
                carrierKeyDownloadManager.sendMessage(carrierKeyDownloadManager.obtainMessage(1, Long.valueOf(intent.getLongExtra("extra_download_id", 0L))));
            }
        }
    };

    public static boolean isKeyEnabled(int i, int i2) {
        return ((i2 >> (i - 1)) & 1) == 1;
    }

    public CarrierKeyDownloadManager(Phone phone) {
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.internal.telephony.CarrierKeyDownloadManager.3
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                char c;
                String action = intent.getAction();
                int slotIndex = SubscriptionManager.getSlotIndex(CarrierKeyDownloadManager.this.mPhone.getSubId());
                int phoneId = CarrierKeyDownloadManager.this.mPhone.getPhoneId();
                int hashCode = action.hashCode();
                if (hashCode == -683987812) {
                    if (action.equals("com.android.internal.telephony.carrier_key_download_alarm")) {
                        c = 0;
                    }
                    c = 65535;
                } else if (hashCode != 833559602) {
                    if (hashCode == 1262386917 && action.equals("com.android.internal.telephony.ACTION_CARRIER_CERTIFICATE_DOWNLOAD")) {
                        c = 1;
                    }
                    c = 65535;
                } else {
                    if (action.equals("android.intent.action.USER_UNLOCKED")) {
                        c = 2;
                    }
                    c = 65535;
                }
                if (c == 0) {
                    if (intent.getIntExtra("android.telephony.extra.SLOT_INDEX", -1) == slotIndex) {
                        CarrierKeyDownloadManager.this.logd("Handling key renewal alarm: " + action);
                        if (Flags.imsiKeyRetryDownloadOnPhoneUnlock()) {
                            CarrierKeyDownloadManager.this.updateSimOperator();
                        }
                        CarrierKeyDownloadManager.this.sendEmptyMessage(0);
                        return;
                    }
                    return;
                }
                if (c == 1) {
                    if (phoneId == intent.getIntExtra("phone", -1)) {
                        CarrierKeyDownloadManager.this.logd("Handling reset intent: " + action);
                        CarrierKeyDownloadManager.this.sendEmptyMessage(0);
                        return;
                    }
                    return;
                }
                if (c != 2) {
                    return;
                }
                CarrierKeyDownloadManager carrierKeyDownloadManager = CarrierKeyDownloadManager.this;
                StringBuilder sb = new StringBuilder();
                sb.append("device fully unlocked, isRequiredToHandleUnlock = ");
                sb.append(CarrierKeyDownloadManager.this.mIsRequiredToHandleUnlock);
                sb.append(", slotIndex = ");
                sb.append(slotIndex);
                sb.append("  hasActiveDataNetwork = ");
                sb.append(CarrierKeyDownloadManager.this.mConnectivityManager.getActiveNetwork() != null);
                carrierKeyDownloadManager.logd(sb.toString());
                if (CarrierKeyDownloadManager.this.mIsRequiredToHandleUnlock) {
                    CarrierKeyDownloadManager.this.mIsRequiredToHandleUnlock = false;
                    CarrierKeyDownloadManager.this.sendEmptyMessage(3);
                }
            }
        };
        this.mBroadcastReceiver = broadcastReceiver;
        this.mPhone = phone;
        Context context = phone.getContext();
        this.mContext = context;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.android.internal.telephony.carrier_key_download_alarm");
        intentFilter.addAction("com.android.internal.telephony.ACTION_CARRIER_CERTIFICATE_DOWNLOAD");
        if (Flags.imsiKeyRetryDownloadOnPhoneUnlock()) {
            intentFilter.addAction("android.intent.action.USER_UNLOCKED");
        }
        context.registerReceiver(broadcastReceiver, intentFilter, null, phone);
        this.mDownloadManager = (DownloadManager) context.getSystemService("download");
        this.mTelephonyManager = ((TelephonyManager) context.getSystemService(TelephonyManager.class)).createForSubscriptionId(phone.getSubId());
        if (Flags.imsiKeyRetryDownloadOnPhoneUnlock()) {
            this.mKeyguardManager = (KeyguardManager) context.getSystemService(KeyguardManager.class);
        } else {
            this.mUserManager = (UserManager) context.getSystemService(UserManager.class);
        }
        ((CarrierConfigManager) context.getSystemService(CarrierConfigManager.class)).registerCarrierConfigChangeListener(new Executor() { // from class: com.android.internal.telephony.CarrierKeyDownloadManager$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                CarrierKeyDownloadManager.this.post(runnable);
            }
        }, new CarrierConfigManager.CarrierConfigChangeListener() { // from class: com.android.internal.telephony.CarrierKeyDownloadManager$$ExternalSyntheticLambda1
            @Override // android.telephony.CarrierConfigManager.CarrierConfigChangeListener
            public final void onCarrierConfigChanged(int i, int i2, int i3, int i4) {
                CarrierKeyDownloadManager.this.lambda$new$0(i, i2, i3, i4);
            }
        });
        this.mConnectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(int i, int i2, int i3, int i4) {
        if (Flags.imsiKeyRetryDownloadOnPhoneUnlock()) {
            logd("CarrierConfig changed slotIndex = " + i + " subId = " + i2 + " CarrierId = " + i3 + " phoneId = " + this.mPhone.getPhoneId());
            if (i == this.mPhone.getPhoneId()) {
                if (i3 > 0 || !TextUtils.isEmpty(this.mMccMncForDownload)) {
                    this.mCarrierId = i3;
                    updateSimOperator();
                    if (this.mKeyguardManager.isDeviceLocked()) {
                        logd("Device is Locked");
                        this.mIsRequiredToHandleUnlock = true;
                        return;
                    }
                    logd("Carrier Config changed: slotIndex=" + i);
                    sendEmptyMessage(0);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.mUserManager.isUserUnlocked() || i != this.mPhone.getPhoneId()) {
            Log.d("CarrierKeyDownloadManager", "User is locked");
            this.mContext.registerReceiver(this.mUserUnlockedReceiver, new IntentFilter("android.intent.action.USER_UNLOCKED"));
            return;
        }
        Log.d("CarrierKeyDownloadManager", "Carrier Config changed: slotIndex=" + i);
        handleAlarmOrConfigChange();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i == 1) {
                long longValue = ((Long) message.obj).longValue();
                String simOperator = Flags.imsiKeyRetryDownloadOnPhoneUnlock() ? this.mTelephonyManager.getSimOperator(this.mPhone.getSubId()) : getSimOperator();
                int simCarrierId = Flags.imsiKeyRetryDownloadOnPhoneUnlock() ? this.mTelephonyManager.getSimCarrierId() : getSimCarrierId();
                if (isValidDownload(simOperator, longValue, simCarrierId)) {
                    onDownloadComplete(longValue, simOperator, simCarrierId);
                    onPostDownloadProcessing();
                    return;
                }
                return;
            }
            if (i != 2 && i != 3) {
                return;
            }
        }
        handleAlarmOrConfigChange();
    }

    private void onPostDownloadProcessing() {
        resetRenewalAlarm();
        if (Flags.imsiKeyRetryDownloadOnPhoneUnlock()) {
            this.mDownloadId = -1L;
        } else {
            cleanupDownloadInfo();
        }
        this.mContext.unregisterReceiver(this.mDownloadReceiver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleAlarmOrConfigChange() {
        if (Flags.imsiKeyRetryDownloadOnPhoneUnlock()) {
            if (carrierUsesKeys()) {
                if (areCarrierKeysAbsentOrExpiring()) {
                    boolean z = false;
                    boolean z2 = this.mConnectivityManager.getActiveNetwork() != null;
                    if (z2 && downloadKey()) {
                        z = true;
                    }
                    int slotIndex = SubscriptionManager.getSlotIndex(this.mPhone.getSubId());
                    if (z) {
                        unregisterDefaultNetworkCb(slotIndex);
                    } else {
                        this.mIsRequiredToHandleUnlock = this.mKeyguardManager.isDeviceLocked();
                        loge("hasActiveDataConnection = " + z2 + "    isDeviceLocked = " + this.mIsRequiredToHandleUnlock);
                        if (!z2) {
                            registerDefaultNetworkCb(slotIndex);
                        }
                        resetRenewalAlarm();
                    }
                }
                logd("handleAlarmOrConfigChange :: areCarrierKeysAbsentOrExpiring returned false");
                return;
            }
            cleanupRenewalAlarms();
            if (!isOtherSlotHasCarrier()) {
                this.mPhone.deleteCarrierInfoForImsiEncryption(getSimCarrierId(), getSimOperator());
            }
            cleanupDownloadInfo();
            return;
        }
        if (carrierUsesKeys()) {
            if (!areCarrierKeysAbsentOrExpiring() || downloadKey()) {
                return;
            }
            resetRenewalAlarm();
            return;
        }
        cleanupRenewalAlarms();
        this.mPhone.deleteCarrierInfoForImsiEncryption(getSimCarrierId());
    }

    private boolean isOtherSlotHasCarrier() {
        List<SubscriptionInfo> activeSubscriptionInfoList = ((SubscriptionManager) this.mPhone.getContext().getSystemService(SubscriptionManager.class)).getActiveSubscriptionInfoList();
        StringBuilder sb = new StringBuilder();
        sb.append("handleAlarmOrConfigChange ActiveSubscriptionInfoList = ");
        sb.append(activeSubscriptionInfoList != null ? Integer.valueOf(activeSubscriptionInfoList.size()) : null);
        loge(sb.toString());
        for (SubscriptionInfo subscriptionInfo : activeSubscriptionInfoList) {
            if (this.mPhone.getSubId() != subscriptionInfo.getSubscriptionId() && subscriptionInfo.getCarrierId() == this.mPhone.getCarrierId()) {
                loge("handleAlarmOrConfigChange same operator sim in another slot");
                return true;
            }
        }
        return false;
    }

    private void cleanupDownloadInfo() {
        logd("Cleaning up download info");
        this.mDownloadId = -1L;
        if (Flags.imsiKeyRetryDownloadOnPhoneUnlock()) {
            this.mMccMncForDownload = PhoneConfigurationManager.SSSS;
        } else {
            this.mMccMncForDownload = null;
        }
        this.mCarrierId = -1;
    }

    private void cleanupRenewalAlarms() {
        logd("Cleaning up existing renewal alarms");
        int slotIndex = SubscriptionManager.getSlotIndex(this.mPhone.getSubId());
        Intent intent = new Intent("com.android.internal.telephony.carrier_key_download_alarm");
        intent.putExtra("android.telephony.extra.SLOT_INDEX", slotIndex);
        ((AlarmManager) this.mContext.getSystemService(AlarmManager.class)).cancel(PendingIntent.getBroadcast(this.mContext, 0, intent, 201326592));
    }

    @VisibleForTesting
    public long getExpirationDate() {
        ImsiEncryptionInfo carrierInfoForImsiEncryption;
        long j = Long.MAX_VALUE;
        for (int i : CARRIER_KEY_TYPES) {
            if (isKeyEnabled(i) && (carrierInfoForImsiEncryption = this.mPhone.getCarrierInfoForImsiEncryption(i, false)) != null && carrierInfoForImsiEncryption.getExpirationTime() != null && j > carrierInfoForImsiEncryption.getExpirationTime().getTime()) {
                j = carrierInfoForImsiEncryption.getExpirationTime().getTime();
            }
        }
        if (j == Long.MAX_VALUE || j < System.currentTimeMillis() + 604800000) {
            return System.currentTimeMillis() + 86400000;
        }
        return j - (new Random().nextInt(1209600000) + 604800000);
    }

    @VisibleForTesting
    public void resetRenewalAlarm() {
        cleanupRenewalAlarms();
        int slotIndex = SubscriptionManager.getSlotIndex(this.mPhone.getSubId());
        long expirationDate = getExpirationDate();
        logd("minExpirationDate: " + new Date(expirationDate));
        AlarmManager alarmManager = (AlarmManager) this.mContext.getSystemService("alarm");
        Intent intent = new Intent("com.android.internal.telephony.carrier_key_download_alarm");
        intent.putExtra("android.telephony.extra.SLOT_INDEX", slotIndex);
        alarmManager.set(0, expirationDate, PendingIntent.getBroadcast(this.mContext, 0, intent, 201326592));
        logd("setRenewalAlarm: action=" + intent.getAction() + " time=" + new Date(expirationDate));
    }

    public void updateSimOperator() {
        if (Flags.imsiKeyRetryDownloadOnPhoneUnlock()) {
            String operatorNumeric = this.mPhone.getOperatorNumeric();
            if (TextUtils.isEmpty(operatorNumeric) || operatorNumeric.equals(this.mMccMncForDownload)) {
                return;
            }
            this.mMccMncForDownload = operatorNumeric;
            logd("updateSimOperator, Initialized mMccMncForDownload = " + this.mMccMncForDownload);
        }
    }

    @VisibleForTesting
    public String getSimOperator() {
        if (Flags.imsiKeyRetryDownloadOnPhoneUnlock()) {
            updateSimOperator();
            return this.mMccMncForDownload;
        }
        return this.mTelephonyManager.getSimOperator(this.mPhone.getSubId());
    }

    @VisibleForTesting
    public int getSimCarrierId() {
        if (Flags.imsiKeyRetryDownloadOnPhoneUnlock()) {
            int i = this.mCarrierId;
            return i > 0 ? i : this.mPhone.getCarrierId();
        }
        return this.mTelephonyManager.getSimCarrierId();
    }

    @VisibleForTesting
    public boolean isValidDownload(String str, long j, int i) {
        if (j != this.mDownloadId) {
            loge("download ID=" + j + " for completed download does not match stored id=" + this.mDownloadId);
            return false;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(this.mMccMncForDownload) || !TextUtils.equals(str, this.mMccMncForDownload) || this.mCarrierId != i) {
            loge("currentMccMnc=" + str + " storedMccMnc =" + this.mMccMncForDownload + "currentCarrierId = " + i + "  storedCarrierId = " + this.mCarrierId);
            return false;
        }
        logd("Matched MccMnc =  " + str + ", carrierId = " + i + ", downloadId: " + j);
        return true;
    }

    private void onDownloadComplete(long j, String str, int i) {
        logd("onDownloadComplete: " + j);
        DownloadManager.Query query = new DownloadManager.Query();
        query.setFilterById(j);
        Cursor query2 = this.mDownloadManager.query(query);
        if (query2 == null) {
            return;
        }
        if (query2.moveToFirst()) {
            if (8 == query2.getInt(query2.getColumnIndex("status"))) {
                try {
                    try {
                        String convertToString = convertToString(this.mDownloadManager, j);
                        if (TextUtils.isEmpty(convertToString)) {
                            logd("fallback to no gzip");
                            convertToString = convertToStringNoGZip(this.mDownloadManager, j);
                        }
                        parseJsonAndPersistKey(convertToString, str, i);
                        this.mDownloadManager.remove(j);
                    } catch (Exception e) {
                        loge("Error in download:" + j + ". " + e);
                        this.mDownloadManager.remove(j);
                    }
                } catch (Throwable th) {
                    this.mDownloadManager.remove(j);
                    throw th;
                }
            }
            logd("Completed downloading keys");
        }
        query2.close();
    }

    private boolean carrierUsesKeys() {
        PersistableBundle persistableBundle;
        CarrierConfigManager carrierConfigManager = (CarrierConfigManager) this.mContext.getSystemService("carrier_config");
        if (carrierConfigManager == null) {
            return false;
        }
        try {
            persistableBundle = carrierConfigManager.getConfigForSubId(this.mPhone.getSubId(), "imsi_key_availability_int", "imsi_key_download_url_string", "allow_metered_network_for_cert_download_bool");
        } catch (RuntimeException unused) {
            loge("CarrierConfigLoader is not available.");
            persistableBundle = null;
        }
        if (persistableBundle != null && !persistableBundle.isEmpty()) {
            this.mKeyAvailability = persistableBundle.getInt("imsi_key_availability_int");
            this.mURL = persistableBundle.getString("imsi_key_download_url_string");
            this.mAllowedOverMeteredNetwork = persistableBundle.getBoolean("allow_metered_network_for_cert_download_bool");
            if (this.mKeyAvailability != 0 && !TextUtils.isEmpty(this.mURL)) {
                for (int i : CARRIER_KEY_TYPES) {
                    if (isKeyEnabled(i)) {
                        return true;
                    }
                }
                return false;
            }
            logd("Carrier not enabled or invalid values. mKeyAvailability=" + this.mKeyAvailability + " mURL=" + this.mURL);
        }
        return false;
    }

    private static String convertToStringNoGZip(DownloadManager downloadManager, long j) {
        StringBuilder sb = new StringBuilder();
        try {
            FileInputStream fileInputStream = new FileInputStream(downloadManager.openDownloadedFile(j).getFileDescriptor());
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, StandardCharsets.UTF_8));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        sb.append(readLine);
                        sb.append('\n');
                    } else {
                        fileInputStream.close();
                        return sb.toString();
                    }
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static String convertToString(DownloadManager downloadManager, long j) {
        try {
            FileInputStream fileInputStream = new FileInputStream(downloadManager.openDownloadedFile(j).getFileDescriptor());
            try {
                GZIPInputStream gZIPInputStream = new GZIPInputStream(fileInputStream);
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(gZIPInputStream, StandardCharsets.UTF_8));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine != null) {
                            sb.append(readLine);
                            sb.append('\n');
                        } else {
                            String sb2 = sb.toString();
                            gZIPInputStream.close();
                            fileInputStream.close();
                            return sb2;
                        }
                    }
                } finally {
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (ZipException e) {
            Log.d("CarrierKeyDownloadManager", "Stream is not gzipped e=" + e);
            return null;
        } catch (IOException e2) {
            Log.e("CarrierKeyDownloadManager", "Unexpected exception in convertToString e=" + e2);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009b A[Catch: Exception -> 0x0048, JSONException -> 0x004b, TryCatch #2 {JSONException -> 0x004b, Exception -> 0x0048, blocks: (B:9:0x001d, B:10:0x0033, B:12:0x0039, B:14:0x0043, B:15:0x0054, B:17:0x005a, B:20:0x0085, B:22:0x009b, B:24:0x00a1, B:25:0x00ad, B:26:0x00a8, B:27:0x00af, B:29:0x0068, B:31:0x0070, B:33:0x004e), top: B:8:0x001d }] */
    @com.android.internal.annotations.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void parseJsonAndPersistKey(java.lang.String r20, java.lang.String r21, int r22) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.CarrierKeyDownloadManager.parseJsonAndPersistKey(java.lang.String, java.lang.String, int):void");
    }

    @VisibleForTesting
    public boolean isKeyEnabled(int i) {
        return isKeyEnabled(i, this.mKeyAvailability);
    }

    @VisibleForTesting
    public boolean areCarrierKeysAbsentOrExpiring() {
        for (int i : CARRIER_KEY_TYPES) {
            if (isKeyEnabled(i)) {
                ImsiEncryptionInfo carrierInfoForImsiEncryption = this.mPhone.getCarrierInfoForImsiEncryption(i, false);
                if (carrierInfoForImsiEncryption == null) {
                    logd("Key not found for: " + i);
                    return true;
                }
                if (carrierInfoForImsiEncryption.getCarrierId() != -1) {
                    return carrierInfoForImsiEncryption.getExpirationTime().getTime() - System.currentTimeMillis() < 1814400000;
                }
                logd("carrier key is unknown carrier, so prefer to reDownload");
                this.mDeleteOldKeyAfterDownload = true;
                return true;
            }
        }
        return false;
    }

    private boolean downloadKey() {
        String simOperator;
        logd("starting download from: " + this.mURL);
        int i = -1;
        if (Flags.imsiKeyRetryDownloadOnPhoneUnlock()) {
            if (TextUtils.isEmpty(this.mMccMncForDownload) || this.mCarrierId == -1) {
                loge("mccmnc or carrierId is UnKnown");
                return false;
            }
            simOperator = null;
        } else {
            simOperator = getSimOperator();
            int simCarrierId = getSimCarrierId();
            if (!TextUtils.isEmpty(simOperator) || simCarrierId != -1) {
                Log.d("CarrierKeyDownloadManager", "downloading key for mccmnc : " + simOperator + ", carrierId : " + simCarrierId);
                i = simCarrierId;
            } else {
                Log.e("CarrierKeyDownloadManager", "mccmnc or carrierId is UnKnown");
                return false;
            }
        }
        try {
            this.mContext.registerReceiver(this.mDownloadReceiver, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"), null, this.mPhone, 2);
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(this.mURL));
            request.setAllowedOverMetered(this.mAllowedOverMeteredNetwork);
            request.setNotificationVisibility(2);
            request.addRequestHeader("Accept-Encoding", "gzip");
            long enqueue = this.mDownloadManager.enqueue(request);
            if (!Flags.imsiKeyRetryDownloadOnPhoneUnlock()) {
                this.mMccMncForDownload = simOperator;
                this.mCarrierId = i;
            }
            this.mDownloadId = enqueue;
            logd("saving values mccmnc: " + this.mMccMncForDownload + ", downloadId: " + enqueue + ", carrierId: " + this.mCarrierId);
            return true;
        } catch (Exception e) {
            loge("exception trying to download key from url: " + this.mURL + ",  Exception = " + e.getMessage());
            return false;
        }
    }

    @VisibleForTesting
    public static Pair<PublicKey, Long> getKeyInformation(byte[] bArr) throws Exception {
        X509Certificate x509Certificate = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr));
        return new Pair<>(x509Certificate.getPublicKey(), Long.valueOf(x509Certificate.getNotAfter().getTime()));
    }

    @VisibleForTesting
    public void savePublicKey(PublicKey publicKey, int i, String str, long j, String str2, String str3, int i2) {
        this.mPhone.setCarrierInfoForImsiEncryption(new ImsiEncryptionInfo(str2, str3, i, str, publicKey, new Date(j), i2));
    }

    @VisibleForTesting
    public static String cleanCertString(String str) {
        return str.substring(str.indexOf("-----BEGIN CERTIFICATE-----"), str.indexOf("-----END CERTIFICATE-----") + 25);
    }

    private void registerDefaultNetworkCb(int i) {
        logd("RegisterDefaultNetworkCb for slotId = " + i);
        if (this.mDefaultNetworkCallback != null || i == -1) {
            return;
        }
        DefaultNetworkCallback defaultNetworkCallback = new DefaultNetworkCallback(i);
        this.mDefaultNetworkCallback = defaultNetworkCallback;
        this.mConnectivityManager.registerDefaultNetworkCallback(defaultNetworkCallback, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unregisterDefaultNetworkCb(int i) {
        logd("unregisterDefaultNetworkCb for slotId = " + i);
        DefaultNetworkCallback defaultNetworkCallback = this.mDefaultNetworkCallback;
        if (defaultNetworkCallback != null) {
            this.mConnectivityManager.unregisterNetworkCallback(defaultNetworkCallback);
            this.mDefaultNetworkCallback = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public final class DefaultNetworkCallback extends ConnectivityManager.NetworkCallback {
        final int mSlotIndex;

        public DefaultNetworkCallback(int i) {
            this.mSlotIndex = i;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(@NonNull Network network) {
            CarrierKeyDownloadManager.this.logd("Data network connected, slotId = " + this.mSlotIndex);
            if (CarrierKeyDownloadManager.this.mConnectivityManager.getActiveNetwork() == null || SubscriptionManager.getSlotIndex(CarrierKeyDownloadManager.this.mPhone.getSubId()) != this.mSlotIndex) {
                return;
            }
            CarrierKeyDownloadManager.this.mIsRequiredToHandleUnlock = false;
            CarrierKeyDownloadManager.this.unregisterDefaultNetworkCb(this.mSlotIndex);
            CarrierKeyDownloadManager.this.sendEmptyMessage(2);
        }
    }

    private void loge(String str) {
        Log.e("CarrierKeyDownloadManager [" + this.mPhone.getPhoneId() + "]", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logd(String str) {
        Log.d("CarrierKeyDownloadManager [" + this.mPhone.getPhoneId() + "]", str);
    }
}
