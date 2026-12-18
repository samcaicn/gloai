package com.android.internal.telephony.uicc;

import android.R;
import androidx.annotation.Nullable;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.AsyncResult;
import android.os.Handler;
import android.os.Message;
import android.os.PersistableBundle;
import android.provider.Settings;
import android.security.keystore.KeyGenParameterSpec;
import android.telephony.CarrierConfigManager;
import android.telephony.TelephonyManager;
import android.util.Base64;
import android.util.SparseArray;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.AndroidUtilIndentingPrintWriter;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.PhoneFactory;
import com.android.internal.telephony.TelephonyStatsLog;
import com.android.internal.telephony.data.KeepaliveStatus;
import com.android.internal.telephony.nano.StoredPinProto;
import com.android.internal.telephony.protobuf.nano.MessageNano;
import com.android.internal.telephony.uicc.IccCardStatus;
import com.android.internal.util.ArrayUtils;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.security.KeyStore;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class PinStorage extends Handler {
    private final int mBootCount;
    private final BroadcastReceiver mBroadcastReceiver;
    private final Context mContext;
    private boolean mIsDeviceLocked;
    private boolean mIsDeviceSecure;
    private final KeyStore mKeyStore;
    private boolean mLastCommitResult = true;
    private SecretKey mLongTermSecretKey;
    private final SparseArray<byte[]> mRamStorage;
    private SecretKey mShortTermSecretKey;

    @VisibleForTesting
    public int mShortTermSecretKeyDurationMinutes;

    private static void logv(String str, Object... objArr) {
    }

    public PinStorage(Context context) {
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.internal.telephony.uicc.PinStorage.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                String action = intent.getAction();
                if ("android.telephony.action.SIM_CARD_STATE_CHANGED".equals(action) || "android.telephony.action.SIM_APPLICATION_STATE_CHANGED".equals(action)) {
                    int intExtra = intent.getIntExtra("phone", -1);
                    int intExtra2 = intent.getIntExtra("android.telephony.extra.SIM_STATE", 0);
                    if (PinStorage.this.validateSlotId(intExtra)) {
                        PinStorage pinStorage = PinStorage.this;
                        pinStorage.sendMessage(pinStorage.obtainMessage(1, intExtra, intExtra2));
                        return;
                    }
                    return;
                }
                if ("android.intent.action.USER_UNLOCKED".equals(action)) {
                    PinStorage pinStorage2 = PinStorage.this;
                    pinStorage2.sendMessage(pinStorage2.obtainMessage(4));
                }
            }
        };
        this.mBroadcastReceiver = broadcastReceiver;
        this.mContext = context;
        this.mBootCount = getBootCount();
        this.mKeyStore = initializeKeyStore();
        this.mShortTermSecretKeyDurationMinutes = 15;
        boolean isDeviceSecure = isDeviceSecure();
        this.mIsDeviceSecure = isDeviceSecure;
        this.mIsDeviceLocked = isDeviceSecure ? isDeviceLocked() : false;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.telephony.action.SIM_CARD_STATE_CHANGED");
        intentFilter.addAction("android.telephony.action.SIM_APPLICATION_STATE_CHANGED");
        intentFilter.addAction("android.intent.action.USER_UNLOCKED");
        context.registerReceiver(broadcastReceiver, intentFilter);
        CarrierConfigManager carrierConfigManager = (CarrierConfigManager) context.getSystemService(CarrierConfigManager.class);
        if (carrierConfigManager != null) {
            carrierConfigManager.registerCarrierConfigChangeListener(new Executor() { // from class: com.android.internal.telephony.uicc.PinStorage$$ExternalSyntheticLambda0
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    PinStorage.this.post(runnable);
                }
            }, new CarrierConfigManager.CarrierConfigChangeListener() { // from class: com.android.internal.telephony.uicc.PinStorage$$ExternalSyntheticLambda1
                @Override // android.telephony.CarrierConfigManager.CarrierConfigChangeListener
                public final void onCarrierConfigChanged(int i, int i2, int i3, int i4) {
                    PinStorage.this.lambda$new$0(i, i2, i3, i4);
                }
            });
        }
        this.mLongTermSecretKey = initializeSecretKey((!this.mIsDeviceSecure || this.mIsDeviceLocked) ? "PinStorage_longTerm_always_key" : "PinStorage_longTerm_ua_key", true);
        if (!this.mIsDeviceSecure || !this.mIsDeviceLocked) {
            this.mRamStorage = null;
            onDeviceReady();
        } else {
            logd("Device is locked - Postponing initialization", new Object[0]);
            this.mRamStorage = new SparseArray<>();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(int i, int i2, int i3, int i4) {
        onCarrierConfigurationChanged(i);
    }

    public synchronized void storePin(String str, int i) {
        String iccid = getIccid(i);
        if (validatePin(str) && validateIccid(iccid) && validateSlotId(i)) {
            if (!isCacheAllowed(i)) {
                logd("storePin[%d]: caching it not allowed", Integer.valueOf(i));
                return;
            }
            logd("storePin[%d]", Integer.valueOf(i));
            StoredPinProto.StoredPin storedPin = new StoredPinProto.StoredPin();
            storedPin.iccid = iccid;
            storedPin.pin = str;
            storedPin.slotId = i;
            storedPin.status = 1;
            savePinInformation(i, storedPin);
            return;
        }
        loge("storePin[%d] - Invalid PIN, slotId or ICCID", Integer.valueOf(i));
        clearPin(i);
    }

    public synchronized void clearPin(int i) {
        logd("clearPin[%d]", Integer.valueOf(i));
        if (validateSlotId(i)) {
            savePinInformation(i, null);
        }
    }

    public synchronized String getPin(int i, String str) {
        try {
            if (validateSlotId(i) && validateIccid(str)) {
                StoredPinProto.StoredPin loadPinInformation = loadPinInformation(i);
                if (loadPinInformation != null) {
                    if (!loadPinInformation.iccid.equals(str)) {
                        savePinInformation(i, null);
                        TelephonyStatsLog.write(336, 6, 1, PhoneConfigurationManager.SSSS);
                    } else if (loadPinInformation.status == 3) {
                        logd("getPin[%d] - Found PIN ready for verification", Integer.valueOf(i));
                        loadPinInformation.status = 1;
                        savePinInformation(i, loadPinInformation);
                        return loadPinInformation.pin;
                    }
                }
                return PhoneConfigurationManager.SSSS;
            }
            return PhoneConfigurationManager.SSSS;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0086 A[Catch: all -> 0x0010, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:10:0x0015, B:14:0x001d, B:16:0x0034, B:19:0x0042, B:21:0x004a, B:29:0x0074, B:32:0x007b, B:35:0x0086, B:36:0x00ab, B:40:0x009a, B:23:0x0053, B:25:0x006e, B:42:0x0056, B:44:0x005e), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized int prepareUnattendedReboot(android.os.WorkSource r11) {
        /*
            r10 = this;
            monitor-enter(r10)
            boolean r0 = r10.mIsDeviceLocked     // Catch: java.lang.Throwable -> L10
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L13
            java.lang.String r11 = "prepareUnattendedReboot - Device is locked"
            java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L10
            loge(r11, r0)     // Catch: java.lang.Throwable -> L10
            monitor-exit(r10)
            return r1
        L10:
            r11 = move-exception
            goto Lb0
        L13:
            r0 = 20000(0x4e20, float:2.8026E-41)
            boolean r0 = r10.startTimer(r0)     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L1d
            monitor-exit(r10)
            return r1
        L1d:
            int r0 = r10.getSlotCount()     // Catch: java.lang.Throwable -> L10
            android.util.SparseArray r3 = r10.loadPinInformation()     // Catch: java.lang.Throwable -> L10
            java.lang.String r4 = "PinStorage_shortTerm_key"
            r10.deleteSecretKey(r4)     // Catch: java.lang.Throwable -> L10
            r4 = 0
            r10.mShortTermSecretKey = r4     // Catch: java.lang.Throwable -> L10
            int r4 = r3.size()     // Catch: java.lang.Throwable -> L10
            r5 = 1
            if (r4 <= 0) goto L3c
            java.lang.String r4 = "PinStorage_shortTerm_key"
            javax.crypto.SecretKey r4 = r10.initializeSecretKey(r4, r5)     // Catch: java.lang.Throwable -> L10
            r10.mShortTermSecretKey = r4     // Catch: java.lang.Throwable -> L10
        L3c:
            r4 = r2
            r6 = r4
            r7 = r6
            r8 = r7
        L40:
            if (r4 >= r0) goto L71
            java.lang.Object r9 = r3.get(r4)     // Catch: java.lang.Throwable -> L10
            com.android.internal.telephony.nano.StoredPinProto$StoredPin r9 = (com.android.internal.telephony.nano.StoredPinProto.StoredPin) r9     // Catch: java.lang.Throwable -> L10
            if (r9 == 0) goto L56
            r9.status = r1     // Catch: java.lang.Throwable -> L10
            boolean r9 = r10.savePinInformation(r4, r9)     // Catch: java.lang.Throwable -> L10
            if (r9 != 0) goto L53
            goto L72
        L53:
            int r6 = r6 + 1
            goto L6e
        L56:
            com.android.internal.telephony.uicc.IccCardStatus$PinState r9 = com.android.internal.telephony.uicc.IccCardStatus.PinState.PINSTATE_ENABLED_VERIFIED     // Catch: java.lang.Throwable -> L10
            boolean r9 = r10.isPinState(r4, r9)     // Catch: java.lang.Throwable -> L10
            if (r9 == 0) goto L6e
            java.lang.String r7 = "Slot %d requires PIN and is not cached"
            java.lang.Integer r9 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L10
            java.lang.Object[] r9 = new java.lang.Object[]{r9}     // Catch: java.lang.Throwable -> L10
            loge(r7, r9)     // Catch: java.lang.Throwable -> L10
            int r8 = r8 + 1
            r7 = r5
        L6e:
            int r4 = r4 + 1
            goto L40
        L71:
            r1 = r7
        L72:
            if (r11 == 0) goto L80
            int r0 = r11.size()     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L7b
            goto L80
        L7b:
            java.lang.String r11 = r11.getPackageName(r2)     // Catch: java.lang.Throwable -> L10
            goto L82
        L80:
            java.lang.String r11 = ""
        L82:
            r0 = 336(0x150, float:4.71E-43)
            if (r1 != 0) goto L98
            java.lang.String r2 = "prepareUnattendedReboot - Stored %d PINs"
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L10
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.Throwable -> L10
            logd(r2, r3)     // Catch: java.lang.Throwable -> L10
            r2 = 4
            com.android.internal.telephony.TelephonyStatsLog.write(r0, r2, r6, r11)     // Catch: java.lang.Throwable -> L10
            goto Lab
        L98:
            if (r1 != r5) goto Lab
            java.lang.String r2 = "prepareUnattendedReboot - Required %d PINs after reboot"
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L10
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.Throwable -> L10
            logd(r2, r3)     // Catch: java.lang.Throwable -> L10
            r2 = 5
            com.android.internal.telephony.TelephonyStatsLog.write(r0, r2, r8, r11)     // Catch: java.lang.Throwable -> L10
        Lab:
            r10.saveNumberOfCachedPins(r6)     // Catch: java.lang.Throwable -> L10
            monitor-exit(r10)
            return r1
        Lb0:
            monitor-exit(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.uicc.PinStorage.prepareUnattendedReboot(android.os.WorkSource):int");
    }

    private synchronized void onUserUnlocked() {
        try {
            if (this.mIsDeviceLocked) {
                logd("onUserUnlocked - Device is unlocked", new Object[0]);
                SparseArray<StoredPinProto.StoredPin> loadPinInformation = loadPinInformation();
                cleanRamStorage();
                this.mIsDeviceLocked = false;
                this.mLongTermSecretKey = initializeSecretKey("PinStorage_longTerm_ua_key", true);
                for (int i = 0; i < loadPinInformation.size(); i++) {
                    savePinInformation(loadPinInformation.keyAt(i), loadPinInformation.valueAt(i));
                }
                onDeviceReady();
                verifyPendingPins();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void onDeviceReady() {
        logd("onDeviceReady", new Object[0]);
        this.mShortTermSecretKey = initializeSecretKey("PinStorage_shortTerm_key", false);
        int slotCount = getSlotCount();
        int i = 0;
        for (int i2 = 0; i2 < slotCount; i2++) {
            StoredPinProto.StoredPin loadPinInformation = loadPinInformation(i2);
            if (loadPinInformation != null) {
                if (loadPinInformation.status == 1) {
                    if (loadPinInformation.bootCount != this.mBootCount) {
                        logd("Boot count [%d] does not match - remove PIN", Integer.valueOf(i2));
                        savePinInformation(i2, null);
                    } else {
                        logd("Boot count [%d] matches - keep stored PIN", Integer.valueOf(i2));
                    }
                }
                if (loadPinInformation.status == 2) {
                    loadPinInformation.status = 3;
                    savePinInformation(i2, loadPinInformation);
                    i++;
                }
            }
        }
        if (i > 0) {
            startTimer(20000);
        }
        int saveNumberOfCachedPins = saveNumberOfCachedPins(0);
        if (saveNumberOfCachedPins > i) {
            TelephonyStatsLog.write(336, 7, saveNumberOfCachedPins - i, PhoneConfigurationManager.SSSS);
        }
    }

    private synchronized void onTimerExpiration() {
        try {
            logd("onTimerExpiration", new Object[0]);
            int slotCount = getSlotCount();
            int i = 0;
            for (int i2 = 0; i2 < slotCount; i2++) {
                StoredPinProto.StoredPin loadPinInformation = loadPinInformation(i2);
                if (loadPinInformation != null) {
                    int i3 = loadPinInformation.status;
                    if (i3 == 3) {
                        logd("onTimerExpiration - Discarding PIN in slot %d", Integer.valueOf(i2));
                        savePinInformation(i2, null);
                        i++;
                    } else if (i3 == 2) {
                        logd("onTimerExpiration - Moving PIN in slot %d back to AVAILABLE", Integer.valueOf(i2));
                        loadPinInformation.status = 1;
                        savePinInformation(i2, loadPinInformation);
                    }
                }
            }
            deleteSecretKey("PinStorage_shortTerm_key");
            this.mShortTermSecretKey = null;
            saveNumberOfCachedPins(0);
            if (i > 0) {
                TelephonyStatsLog.write(336, 3, i, PhoneConfigurationManager.SSSS);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void onSimStatusChange(int i, int i2) {
        try {
            logd("SIM card/application changed[%d]: %s", Integer.valueOf(i), TelephonyManager.simStateToString(i2));
            switch (i2) {
                case 1:
                case 2:
                    StoredPinProto.StoredPin loadPinInformation = loadPinInformation(i);
                    if (loadPinInformation != null && loadPinInformation.status != 3) {
                        savePinInformation(i, null);
                        break;
                    }
                    break;
                case 3:
                case 7:
                case 8:
                    clearPin(i);
                    break;
                case 4:
                case 5:
                case 9:
                case 10:
                    StoredPinProto.StoredPin loadPinInformation2 = loadPinInformation(i);
                    if (loadPinInformation2 != null && loadPinInformation2.status != 1) {
                        savePinInformation(i, null);
                        break;
                    }
                    break;
            }
        } finally {
        }
    }

    private void onCarrierConfigurationChanged(int i) {
        logv("onCarrierConfigChanged[%d]", Integer.valueOf(i));
        if (isCacheAllowed(i)) {
            return;
        }
        logd("onCarrierConfigChanged[%d] - PIN caching not allowed", Integer.valueOf(i));
        clearPin(i);
    }

    private void onSupplyPinComplete(int i, boolean z) {
        logd("onSupplyPinComplete[%d] - success: %s", Integer.valueOf(i), Boolean.valueOf(z));
        if (!z) {
            clearPin(i);
        }
        TelephonyStatsLog.write(336, z ? 1 : 2, 1, PhoneConfigurationManager.SSSS);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            onSimStatusChange(message.arg1, message.arg2);
            return;
        }
        if (i == 3) {
            onTimerExpiration();
            return;
        }
        if (i == 4) {
            onUserUnlocked();
        } else {
            if (i != 5) {
                return;
            }
            AsyncResult asyncResult = (AsyncResult) message.obj;
            onSupplyPinComplete(message.arg2, asyncResult != null && asyncResult.exception == null);
        }
    }

    private boolean isDeviceSecure() {
        KeyguardManager keyguardManager = (KeyguardManager) this.mContext.getSystemService(KeyguardManager.class);
        if (keyguardManager != null) {
            return keyguardManager.isDeviceSecure();
        }
        return false;
    }

    private boolean isDeviceLocked() {
        KeyguardManager keyguardManager = (KeyguardManager) this.mContext.getSystemService(KeyguardManager.class);
        return keyguardManager != null && keyguardManager.isDeviceSecure() && keyguardManager.isDeviceLocked();
    }

    private SparseArray<StoredPinProto.StoredPin> loadPinInformation() {
        SparseArray<StoredPinProto.StoredPin> sparseArray = new SparseArray<>();
        int slotCount = getSlotCount();
        for (int i = 0; i < slotCount; i++) {
            StoredPinProto.StoredPin loadPinInformation = loadPinInformation(i);
            if (loadPinInformation != null) {
                sparseArray.put(i, loadPinInformation);
            }
        }
        return sparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0043, code lost:
    
        if (r4 != null) goto L21;
     */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.android.internal.telephony.nano.StoredPinProto.StoredPin loadPinInformation(int r5) {
        /*
            r4 = this;
            boolean r0 = r4.mLastCommitResult
            r1 = 0
            if (r0 != 0) goto Le
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "Last commit failed - returning empty values"
            loge(r5, r4)
            return r1
        Le:
            boolean r0 = r4.mIsDeviceLocked
            if (r0 == 0) goto L2b
            android.util.SparseArray<byte[]> r0 = r4.mRamStorage
            if (r0 == 0) goto L46
            java.lang.Object r0 = r0.get(r5)
            if (r0 == 0) goto L46
            android.util.SparseArray<byte[]> r0 = r4.mRamStorage
            java.lang.Object r0 = r0.get(r5)
            byte[] r0 = (byte[]) r0
            javax.crypto.SecretKey r2 = r4.mLongTermSecretKey
            com.android.internal.telephony.nano.StoredPinProto$StoredPin r4 = r4.decryptStoredPin(r0, r2)
            goto L47
        L2b:
            java.lang.String r0 = "encrypted_pin_available_"
            javax.crypto.SecretKey r2 = r4.mLongTermSecretKey
            com.android.internal.telephony.nano.StoredPinProto$StoredPin r0 = r4.loadPinInformationFromDisk(r5, r0, r2)
            java.lang.String r2 = "encrypted_pin_reboot_"
            javax.crypto.SecretKey r3 = r4.mShortTermSecretKey
            com.android.internal.telephony.nano.StoredPinProto$StoredPin r4 = r4.loadPinInformationFromDisk(r5, r2, r3)
            if (r0 == 0) goto L41
            if (r4 != 0) goto L41
            r4 = r0
            goto L47
        L41:
            if (r0 != 0) goto L46
            if (r4 == 0) goto L46
            goto L47
        L46:
            r4 = r1
        L47:
            if (r4 == 0) goto L5f
            int r0 = r4.slotId
            if (r0 == r5) goto L5f
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r0}
            java.lang.String r0 = "Load PIN: slot ID does not match (%d != %d)"
            loge(r0, r4)
            goto L60
        L5f:
            r1 = r4
        L60:
            if (r1 == 0) goto L70
            java.lang.String r4 = r1.toString()
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r5 = "Load PIN: %s"
            logv(r5, r4)
            goto L7d
        L70:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r5 = "Load PIN for slot %d: null"
            logv(r5, r4)
        L7d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.uicc.PinStorage.loadPinInformation(int):com.android.internal.telephony.nano.StoredPinProto$StoredPin");
    }

    @Nullable
    private StoredPinProto.StoredPin loadPinInformationFromDisk(int i, String str, @Nullable SecretKey secretKey) {
        String string = this.mContext.getSharedPreferences("pinstorage_prefs", 0).getString(str + i, PhoneConfigurationManager.SSSS);
        if (string.isEmpty()) {
            return null;
        }
        try {
            return decryptStoredPin(Base64.decode(string, 0), secretKey);
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    private StoredPinProto.StoredPin decryptStoredPin(byte[] bArr, @Nullable SecretKey secretKey) {
        if (secretKey == null) {
            TelephonyStatsLog.write(336, 10, 1, PhoneConfigurationManager.SSSS);
            return null;
        }
        try {
            byte[] decrypt = decrypt(secretKey, bArr);
            if (decrypt.length > 0) {
                return StoredPinProto.StoredPin.parseFrom(decrypt);
            }
            return null;
        } catch (Exception e) {
            loge("cannot decrypt/parse PIN information", e);
            return null;
        }
    }

    private boolean savePinInformation(int i, @Nullable StoredPinProto.StoredPin storedPin) {
        boolean z;
        if (storedPin != null) {
            storedPin.bootCount = this.mBootCount;
        }
        if (this.mIsDeviceLocked) {
            return savePinInformationToRam(i, storedPin);
        }
        boolean z2 = false;
        SharedPreferences.Editor remove = this.mContext.getSharedPreferences("pinstorage_prefs", 0).edit().remove("encrypted_pin_available_" + i).remove("encrypted_pin_reboot_" + i);
        if (storedPin != null) {
            logd("Saving PIN for slot %d", Integer.valueOf(i));
            if (storedPin.status == 1) {
                z = savePinInformation(remove, i, storedPin, "encrypted_pin_available_", this.mLongTermSecretKey);
            } else {
                z = savePinInformation(remove, i, storedPin, "encrypted_pin_reboot_", this.mShortTermSecretKey);
            }
        } else {
            logv("Deleting PIN for slot %d (if existed)", Integer.valueOf(i));
            z = true;
        }
        if (remove.commit() && z) {
            z2 = true;
        }
        this.mLastCommitResult = z2;
        return z2;
    }

    private boolean savePinInformation(SharedPreferences.Editor editor, int i, StoredPinProto.StoredPin storedPin, String str, SecretKey secretKey) {
        if (secretKey == null) {
            return false;
        }
        if (i != storedPin.slotId) {
            loge("Save PIN: the slotId does not match (%d != %d)", Integer.valueOf(i), Integer.valueOf(storedPin.slotId));
            return false;
        }
        logv("Save PIN: %s", storedPin.toString());
        byte[] encrypt = encrypt(secretKey, MessageNano.toByteArray(storedPin));
        if (encrypt.length <= 0) {
            return false;
        }
        editor.putString(str + i, Base64.encodeToString(encrypt, 0));
        return true;
    }

    private boolean savePinInformationToRam(int i, @Nullable StoredPinProto.StoredPin storedPin) {
        byte[] encrypt;
        cleanRamStorage(i);
        if (storedPin == null) {
            return true;
        }
        if (storedPin.status != 1 || (encrypt = encrypt(this.mLongTermSecretKey, MessageNano.toByteArray(storedPin))) == null || encrypt.length <= 0) {
            return false;
        }
        logd("Saving PIN for slot %d in RAM", Integer.valueOf(i));
        this.mRamStorage.put(i, encrypt);
        return true;
    }

    private void cleanRamStorage() {
        int slotCount = getSlotCount();
        for (int i = 0; i < slotCount; i++) {
            cleanRamStorage(i);
        }
    }

    private void cleanRamStorage(int i) {
        SparseArray<byte[]> sparseArray = this.mRamStorage;
        if (sparseArray != null) {
            byte[] bArr = sparseArray.get(i);
            if (bArr != null) {
                Arrays.fill(bArr, (byte) 0);
            }
            this.mRamStorage.delete(i);
        }
    }

    private void verifyPendingPins() {
        int slotCount = getSlotCount();
        for (int i = 0; i < slotCount; i++) {
            if (isPinState(i, IccCardStatus.PinState.PINSTATE_ENABLED_NOT_VERIFIED)) {
                verifyPendingPin(i);
            }
        }
    }

    private void verifyPendingPin(int i) {
        String pin = getPin(i, getIccid(i));
        if (pin.isEmpty()) {
            return;
        }
        logd("Perform automatic verification of PIN in slot %d", Integer.valueOf(i));
        UiccProfile uiccProfileForPhone = UiccController.getInstance().getUiccProfileForPhone(i);
        if (uiccProfileForPhone != null) {
            Message obtainMessage = obtainMessage(5);
            obtainMessage.arg2 = i;
            uiccProfileForPhone.supplyPin(pin, obtainMessage);
            return;
        }
        logd("Perform automatic verification of PIN in slot %d not possible", Integer.valueOf(i));
    }

    private int getBootCount() {
        return Settings.Global.getInt(this.mContext.getContentResolver(), "boot_count", -1);
    }

    private int getSlotCount() {
        try {
            return PhoneFactory.getPhones().length;
        } catch (Exception unused) {
            return TelephonyManager.getDefault().getActiveModemCount();
        }
    }

    private int saveNumberOfCachedPins(int i) {
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences("pinstorage_prefs", 0);
        int i2 = sharedPreferences.getInt("stored_pins", 0);
        sharedPreferences.edit().putInt("stored_pins", i).commit();
        return i2;
    }

    private boolean startTimer(int i) {
        removeMessages(3);
        if (i > 0) {
            return sendEmptyMessageDelayed(3, i);
        }
        return true;
    }

    private String getIccid(int i) {
        Phone phone = PhoneFactory.getPhone(i);
        return phone != null ? phone.getFullIccSerialNumber() : PhoneConfigurationManager.SSSS;
    }

    private boolean validatePin(String str) {
        return str != null && str.length() >= 4 && str.length() <= 8;
    }

    private boolean validateIccid(String str) {
        return str != null && str.length() >= 12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean validateSlotId(int i) {
        return i >= 0 && i < getSlotCount();
    }

    private boolean isPinState(int i, IccCardStatus.PinState pinState) {
        UiccProfile uiccProfileForPhone = UiccController.getInstance().getUiccProfileForPhone(i);
        if (uiccProfileForPhone != null) {
            for (int i2 = 0; i2 < 3; i2++) {
                UiccCardApplication application = uiccProfileForPhone.getApplication(i2);
                if (application != null) {
                    return application.getPin1State() == pinState;
                }
            }
        }
        return false;
    }

    private boolean isCacheAllowed(int i) {
        return isCacheAllowedByDevice();
    }

    private boolean isCacheAllowedByDevice() {
        if (this.mContext.getResources().getBoolean(R.bool.config_awareSettingAvailable)) {
            return true;
        }
        logv("Pin caching disabled in resources", new Object[0]);
        return false;
    }

    private boolean isCacheAllowedByCarrier(int i) {
        CarrierConfigManager carrierConfigManager = (CarrierConfigManager) this.mContext.getSystemService(CarrierConfigManager.class);
        Phone phone = PhoneFactory.getPhone(i);
        PersistableBundle carrierConfigSubset = (carrierConfigManager == null || phone == null) ? null : CarrierConfigManager.getCarrierConfigSubset(this.mContext, phone.getSubId(), new String[]{"store_sim_pin_for_unattended_reboot_bool"});
        if (carrierConfigSubset == null || carrierConfigSubset.isEmpty()) {
            carrierConfigSubset = CarrierConfigManager.getDefaultConfig();
        }
        return carrierConfigSubset.getBoolean("store_sim_pin_for_unattended_reboot_bool", true);
    }

    @Nullable
    private static KeyStore initializeKeyStore() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            logv("KeyStore ready", new Object[0]);
            return keyStore;
        } catch (Exception e) {
            loge("Error loading KeyStore", e);
            return null;
        }
    }

    @Nullable
    private SecretKey initializeSecretKey(String str, boolean z) {
        if (this.mKeyStore == null) {
            return null;
        }
        SecretKey secretKey = getSecretKey(str);
        if (secretKey != null) {
            logd("KeyStore: alias %s exists", str);
            return secretKey;
        }
        if (z) {
            Date shortLivedKeyValidityEnd = "PinStorage_shortTerm_key".equals(str) ? getShortLivedKeyValidityEnd() : null;
            boolean z2 = !"PinStorage_longTerm_always_key".equals(str) && isDeviceSecure();
            logd("KeyStore: alias %s does not exist - Creating (exp=%s, auth=%s)", str, shortLivedKeyValidityEnd != null ? shortLivedKeyValidityEnd.toString() : PhoneConfigurationManager.SSSS, Boolean.valueOf(z2));
            return createSecretKey(str, shortLivedKeyValidityEnd, z2);
        }
        logd("KeyStore: alias %s does not exist - Nothing to do", str);
        return null;
    }

    @Nullable
    private SecretKey getSecretKey(String str) {
        try {
            KeyStore.SecretKeyEntry secretKeyEntry = (KeyStore.SecretKeyEntry) this.mKeyStore.getEntry(str, null);
            if (secretKeyEntry != null) {
                return secretKeyEntry.getSecretKey();
            }
        } catch (Exception e) {
            loge("Exception with getting the key " + str, e);
            this.deleteSecretKey(str);
        }
        return null;
    }

    @Nullable
    private SecretKey createSecretKey(String str, Date date, boolean z) {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            KeyGenParameterSpec.Builder encryptionPaddings = new KeyGenParameterSpec.Builder(str, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding");
            if (date != null) {
                encryptionPaddings = encryptionPaddings.setKeyValidityEnd(date);
            }
            if (z) {
                encryptionPaddings = encryptionPaddings.setUserAuthenticationRequired(true).setUserAuthenticationParameters(KeepaliveStatus.INVALID_HANDLE, 1);
            }
            keyGenerator.init(encryptionPaddings.build());
            return keyGenerator.generateKey();
        } catch (Exception e) {
            loge("Create key exception", e);
            return null;
        }
    }

    @Nullable
    private Date getShortLivedKeyValidityEnd() {
        if (this.mShortTermSecretKeyDurationMinutes <= 0) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.add(12, this.mShortTermSecretKeyDurationMinutes);
        return calendar.getTime();
    }

    private void deleteSecretKey(String str) {
        if (this.mKeyStore != null) {
            logd("Delete key: %s", str);
            try {
                this.mKeyStore.deleteEntry(str);
            } catch (Exception unused) {
                loge("Delete key exception", new Object[0]);
            }
        }
    }

    private byte[] encrypt(SecretKey secretKey, byte[] bArr) {
        if (secretKey == null) {
            loge("Encrypt: Secret key is null", new Object[0]);
            return new byte[0];
        }
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, secretKey);
            StoredPinProto.EncryptedPin encryptedPin = new StoredPinProto.EncryptedPin();
            encryptedPin.iv = cipher.getIV();
            encryptedPin.encryptedStoredPin = cipher.doFinal(bArr);
            return MessageNano.toByteArray(encryptedPin);
        } catch (Exception e) {
            loge("Encrypt exception", e);
            TelephonyStatsLog.write(336, 9, 1, PhoneConfigurationManager.SSSS);
            return new byte[0];
        }
    }

    private byte[] decrypt(SecretKey secretKey, byte[] bArr) {
        if (secretKey == null) {
            loge("Decrypt: Secret key is null", new Object[0]);
            return new byte[0];
        }
        try {
            StoredPinProto.EncryptedPin parseFrom = StoredPinProto.EncryptedPin.parseFrom(bArr);
            if (!ArrayUtils.isEmpty(parseFrom.encryptedStoredPin) && !ArrayUtils.isEmpty(parseFrom.iv)) {
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(2, secretKey, new GCMParameterSpec(128, parseFrom.iv));
                return cipher.doFinal(parseFrom.encryptedStoredPin);
            }
        } catch (Exception e) {
            loge("Decrypt exception", e);
            TelephonyStatsLog.write(336, 8, 1, PhoneConfigurationManager.SSSS);
        }
        return new byte[0];
    }

    private static void logd(String str, Object... objArr) {
        Rlog.d("PinStorage", String.format(str, objArr));
    }

    private static void loge(String str, Object... objArr) {
        Rlog.e("PinStorage", String.format(str, objArr));
    }

    private static void loge(String str, Throwable th) {
        Rlog.e("PinStorage", str, th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        AndroidUtilIndentingPrintWriter androidUtilIndentingPrintWriter = new AndroidUtilIndentingPrintWriter(printWriter, "  ");
        androidUtilIndentingPrintWriter.println("PinStorage:");
        androidUtilIndentingPrintWriter.increaseIndent();
        androidUtilIndentingPrintWriter.println("mIsDeviceSecure=" + this.mIsDeviceSecure);
        androidUtilIndentingPrintWriter.println("mIsDeviceLocked=" + this.mIsDeviceLocked);
        StringBuilder sb = new StringBuilder();
        sb.append("isLongTermSecretKey=");
        sb.append(this.mLongTermSecretKey != null);
        androidUtilIndentingPrintWriter.println(sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("isShortTermSecretKey=");
        sb2.append(this.mShortTermSecretKey != null);
        androidUtilIndentingPrintWriter.println(sb2.toString());
        androidUtilIndentingPrintWriter.println("isCacheAllowedByDevice=" + isCacheAllowedByDevice());
        int slotCount = getSlotCount();
        for (int i = 0; i < slotCount; i++) {
            androidUtilIndentingPrintWriter.println("isCacheAllowedByCarrier[" + i + "]=" + isCacheAllowedByCarrier(i));
        }
        androidUtilIndentingPrintWriter.decreaseIndent();
    }
}
