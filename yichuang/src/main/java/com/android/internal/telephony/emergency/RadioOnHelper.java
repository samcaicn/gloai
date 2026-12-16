package com.android.internal.telephony.emergency;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.UserHandle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.android.internal.telephony.CallWaitingController;
import com.android.internal.telephony.IIntegerConsumer;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneFactory;
import com.android.internal.telephony.ServiceStateTracker;
import com.android.internal.telephony.emergency.RadioOnStateListener;
import com.android.internal.telephony.satellite.SatelliteController;
import com.android.telephony.Rlog;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class RadioOnHelper implements RadioOnStateListener.Callback {
    private RadioOnStateListener.Callback mCallback;
    private final Context mContext;
    private List<RadioOnStateListener> mInProgressListeners = new ArrayList(2);
    private boolean mIsRadioReady;
    private List<RadioOnStateListener> mListeners;

    public RadioOnHelper(Context context) {
        this.mContext = context;
    }

    private void setupListeners() {
        if (this.mListeners == null) {
            this.mListeners = new ArrayList(2);
        }
        int activeModemCount = TelephonyManager.from(this.mContext).getActiveModemCount();
        while (this.mListeners.size() < activeModemCount) {
            this.mListeners.add(new RadioOnStateListener());
        }
        while (this.mListeners.size() > activeModemCount) {
            this.mListeners.get(r1.size() - 1).cleanup();
            this.mListeners.remove(r1.size() - 1);
        }
    }

    public void triggerRadioOnAndListen(RadioOnStateListener.Callback callback, boolean z, Phone phone, boolean z2, int i) {
        setupListeners();
        this.mCallback = callback;
        this.mInProgressListeners.clear();
        this.mIsRadioReady = false;
        boolean z3 = true;
        if (Build.isMtkPlatform()) {
            for (int i2 = 0; i2 < TelephonyManager.from(this.mContext).getActiveModemCount(); i2++) {
                Phone phone2 = PhoneFactory.getPhone(i2);
                if (phone2 != null) {
                    int i3 = phone2 == phone ? i : 0;
                    this.mInProgressListeners.add(this.mListeners.get(i2));
                    boolean z4 = Settings.Global.getInt(this.mContext.getContentResolver(), "airplane_mode_on", 0) > 0 && phone2.isRadioOn();
                    ServiceStateTracker serviceStateTracker = phone2.getServiceStateTracker();
                    if (serviceStateTracker != null && serviceStateTracker.hasPendingRadioPowerOff()) {
                        z4 = true;
                    }
                    this.mListeners.get(i2).setWaitForRadioOffFirst(z4);
                    this.mListeners.get(i2).waitForRadioOn(phone2, this, z, z && phone2 == phone, i3);
                }
            }
        } else if (Build.isQcomPlatform()) {
            int phoneId = phone.getPhoneId();
            this.mInProgressListeners.add(this.mListeners.get(phoneId));
            Phone phone3 = PhoneFactory.getPhone(phoneId);
            if (phone3 == null) {
                return;
            }
            boolean z5 = Settings.Global.getInt(this.mContext.getContentResolver(), "airplane_mode_on", 0) > 0 && phone3.isRadioOn();
            ServiceStateTracker serviceStateTracker2 = phone3.getServiceStateTracker();
            if (serviceStateTracker2 == null || !serviceStateTracker2.hasPendingRadioPowerOff()) {
                z3 = z5;
            } else {
                Rlog.d("RadioOnStateListener", "triggerRadioOnAndListen, sst hasPendingRadioPowerOff");
            }
            this.mListeners.get(phoneId).setWaitForRadioOffFirst(z3);
            this.mListeners.get(phoneId).waitForRadioOn(phone, this, z, z, z ? i : 0);
        }
        powerOnRadio(z, phone, z2);
        if (SatelliteController.getInstance().isSatelliteEnabled()) {
            powerOffSatellite(phone);
        }
    }

    private void powerOnRadio(boolean z, Phone phone, boolean z2) {
        Phone[] phones = PhoneFactory.getPhones();
        int length = phones.length;
        for (int i = 0; i < length; i++) {
            Phone phone2 = phones[i];
            Rlog.d("RadioOnStateListener", "powerOnRadio, enabling Radio");
            if (z2) {
                phone2.setRadioPowerOnForTestEmergencyCall(phone2 == phone);
            } else {
                phone2.setRadioPower(true, z, phone2 == phone, false);
            }
        }
        if (Settings.Global.getInt(this.mContext.getContentResolver(), "airplane_mode_on", 0) > 0) {
            Rlog.d("RadioOnStateListener", "==> Turning off airplane mode for emergency call.");
            Settings.Global.putInt(this.mContext.getContentResolver(), "airplane_mode_on", 0);
            Intent intent = new Intent("android.intent.action.AIRPLANE_MODE");
            intent.putExtra(CallWaitingController.KEY_STATE, false);
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    private void powerOffSatellite(Phone phone) {
        SatelliteController.getInstance().requestSatelliteEnabled(phone.getSubId(), false, false, false, new IIntegerConsumer.Stub() { // from class: com.android.internal.telephony.emergency.RadioOnHelper.1
            public void accept(int i) {
            }
        });
    }

    @Override // com.android.internal.telephony.emergency.RadioOnStateListener.Callback
    public void onComplete(RadioOnStateListener radioOnStateListener, boolean z) {
        this.mIsRadioReady = z | this.mIsRadioReady;
        this.mInProgressListeners.remove(radioOnStateListener);
        if (this.mCallback == null || !this.mInProgressListeners.isEmpty()) {
            return;
        }
        this.mCallback.onComplete(null, this.mIsRadioReady);
    }

    @Override // com.android.internal.telephony.emergency.RadioOnStateListener.Callback
    public boolean isOkToCall(Phone phone, int i, boolean z) {
        RadioOnStateListener.Callback callback = this.mCallback;
        if (callback == null) {
            return false;
        }
        return callback.isOkToCall(phone, i, z);
    }

    @Override // com.android.internal.telephony.emergency.RadioOnStateListener.Callback
    public boolean onTimeout(Phone phone, int i, boolean z) {
        RadioOnStateListener.Callback callback = this.mCallback;
        if (callback == null) {
            return false;
        }
        return callback.onTimeout(phone, i, z);
    }
}
