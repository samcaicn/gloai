package com.android.internal.telephony.emergency;

import android.os.AsyncResult;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.telephony.CarrierConfigManager;
import android.telephony.ServiceState;
import android.telephony.satellite.ISatelliteModemStateCallback;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.IIntegerConsumer;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.SomeArgs;
import com.android.internal.telephony.satellite.SatelliteController;
import com.android.telephony.Rlog;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class RadioOnStateListener {
    public static final String KEY_DELAY_DIAL_FOR_ECC = "carrier_delay_dial_for_ecc";
    private static int MAX_NUM_RETRIES = 5;
    public static final int MSG_DELAY_CALLBACK_ON_COMPLETE = 9;
    public static final int MSG_IMS_CAPABILITY_CHANGED = 6;
    public static final int MSG_RADIO_OFF_OR_NOT_AVAILABLE = 5;

    @VisibleForTesting
    public static final int MSG_RADIO_ON = 4;

    @VisibleForTesting
    public static final int MSG_SATELLITE_ENABLED_CHANGED = 8;

    @VisibleForTesting
    public static final int MSG_SERVICE_STATE_CHANGED = 2;
    public static final int MSG_TIMEOUT_ONTIMEOUT_CALLBACK = 7;
    private static long TIME_BETWEEN_RETRIES_MILLIS = 5000;
    private static long TIME_BETWEEN_RETRIES_MILLIS_FOR_DELAY = 8000;
    private static long TIME_DELAY_DIAL_MILLIS = 7000;
    private Callback mCallback;
    private boolean mForEmergencyCall;
    private int mNumRetriesSoFar;
    private int mOnTimeoutCallbackInterval;
    private Phone mPhone;
    private SatelliteController mSatelliteController;
    private boolean mSelectedPhoneForEmergencyCall;
    private boolean mHaveDelayMessage = false;
    private boolean mIsSatelliteTrigger = false;
    private final Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.android.internal.telephony.emergency.RadioOnStateListener.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    SomeArgs someArgs = (SomeArgs) message.obj;
                    try {
                        RadioOnStateListener.this.startSequenceInternal((Phone) someArgs.arg1, (Callback) someArgs.arg2, ((Boolean) someArgs.arg3).booleanValue(), ((Boolean) someArgs.arg4).booleanValue(), someArgs.argi1);
                        return;
                    } finally {
                        someArgs.recycle();
                    }
                case 2:
                    RadioOnStateListener.this.onServiceStateChanged((ServiceState) ((AsyncResult) message.obj).result);
                    return;
                case 3:
                    RadioOnStateListener.this.onRetryTimeout();
                    return;
                case 4:
                    RadioOnStateListener.this.onRadioOn();
                    return;
                case 5:
                    RadioOnStateListener.this.registerForRadioOn();
                    if (RadioOnStateListener.this.mWaitForRadioOffFirst) {
                        Rlog.d("RadioOnStateListener", "MSG_RADIO_OFF_OR_NOT_AVAILABLE");
                        RadioOnStateListener.this.mWaitForRadioOffFirst = false;
                        RadioOnStateListener.this.mNumRetriesSoFar = 0;
                        return;
                    }
                    return;
                case 6:
                    RadioOnStateListener.this.onImsCapabilityChanged();
                    return;
                case 7:
                    RadioOnStateListener.this.onTimeoutCallbackTimeout();
                    return;
                case 8:
                    RadioOnStateListener.this.onSatelliteEnabledChanged();
                    return;
                case 9:
                    RadioOnStateListener.this.onRemoveDelayCallbackOnComplete();
                    return;
                default:
                    Rlog.w("RadioOnStateListener", String.format(Locale.getDefault(), "handleMessage: unexpected message: %d.", Integer.valueOf(message.what)));
                    return;
            }
        }
    };
    private final ISatelliteModemStateCallback mSatelliteCallback = new ISatelliteModemStateCallback.Stub() { // from class: com.android.internal.telephony.emergency.RadioOnStateListener.2
        public void onSatelliteModemStateChanged(int i) {
            RadioOnStateListener.this.mHandler.obtainMessage(8).sendToTarget();
        }
    };
    private boolean mWaitForRadioOffFirst = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public interface Callback {
        boolean isOkToCall(Phone phone, int i, boolean z);

        void onComplete(RadioOnStateListener radioOnStateListener, boolean z);

        boolean onTimeout(Phone phone, int i, boolean z);
    }

    public void waitForRadioOn(Phone phone, Callback callback, boolean z, boolean z2, int i) {
        Rlog.d("RadioOnStateListener", "waitForRadioOn: Phone " + phone.getPhoneId());
        if (this.mPhone != null) {
            return;
        }
        SomeArgs obtain = SomeArgs.obtain();
        obtain.arg1 = phone;
        obtain.arg2 = callback;
        obtain.arg3 = Boolean.valueOf(z);
        obtain.arg4 = Boolean.valueOf(z2);
        obtain.argi1 = i;
        this.mHandler.obtainMessage(1, obtain).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSequenceInternal(Phone phone, Callback callback, boolean z, boolean z2, int i) {
        Rlog.d("RadioOnStateListener", "startSequenceInternal: Phone " + phone.getPhoneId());
        this.mSatelliteController = SatelliteController.getInstance();
        cleanup();
        this.mPhone = phone;
        this.mCallback = callback;
        this.mForEmergencyCall = z;
        this.mSelectedPhoneForEmergencyCall = z2;
        this.mOnTimeoutCallbackInterval = i;
        if (judgeWhetherDelayCallback()) {
            Rlog.d("RadioOnStateListener", "startSequenceInternal: need delay callback");
            this.mHaveDelayMessage = true;
            Handler handler = this.mHandler;
            handler.sendMessageDelayed(handler.obtainMessage(9), TIME_DELAY_DIAL_MILLIS);
        }
        registerForServiceStateChanged();
        registerForRadioOff();
        if (this.mSatelliteController.isSatelliteEnabled()) {
            registerForSatelliteEnabledChanged();
        }
        startRetryTimer();
        registerForImsCapabilityChanged();
        startOnTimeoutCallbackTimer();
    }

    private boolean judgeWhetherDelayCallback() {
        return Build.isQcomPlatform() && ((CarrierConfigManager) this.mPhone.getContext().getSystemService("carrier_config")).getConfigForSubId(this.mPhone.getSubId()).getBoolean(KEY_DELAY_DIAL_FOR_ECC, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRemoveDelayCallbackOnComplete() {
        this.mHaveDelayMessage = false;
        Rlog.d("RadioOnStateListener", "onRemoveDelayCallbackOnComplete,set mHaveDelayMessage to false");
        if (this.mHandler.hasMessages(9)) {
            this.mHandler.removeMessages(9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onImsCapabilityChanged() {
        Phone phone = this.mPhone;
        if (phone == null) {
            return;
        }
        boolean isVoiceOverCellularImsEnabled = phone.isVoiceOverCellularImsEnabled();
        Rlog.d("RadioOnStateListener", String.format("onImsCapabilityChanged, capable = %s, Phone = %s", Boolean.valueOf(isVoiceOverCellularImsEnabled), Integer.valueOf(this.mPhone.getPhoneId())));
        if (this.mWaitForRadioOffFirst) {
            Rlog.i("RadioOnStateListener", "onImsCapabilityChanged: need to wait for radio off first.");
        } else {
            if (isOkToCall(this.mPhone.getServiceState().getState(), isVoiceOverCellularImsEnabled)) {
                Rlog.d("RadioOnStateListener", "onImsCapabilityChanged: ok to call!");
                onComplete(true);
                cleanup();
                return;
            }
            Rlog.d("RadioOnStateListener", "onImsCapabilityChanged: not ready to call yet, keep waiting.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onTimeoutCallbackTimeout() {
        Phone phone = this.mPhone;
        if (phone == null) {
            return;
        }
        if (onTimeout(phone.getServiceState().getState(), this.mPhone.isVoiceOverCellularImsEnabled())) {
            Rlog.d("RadioOnStateListener", "onTimeout: ok to call!");
            onComplete(true);
            cleanup();
        } else if (this.mNumRetriesSoFar > MAX_NUM_RETRIES) {
            Rlog.w("RadioOnStateListener", "onTimeout: Hit MAX_NUM_RETRIES; giving up.");
            cleanup();
        } else {
            Rlog.d("RadioOnStateListener", "onTimeout: not ready to call yet, keep waiting.");
            startOnTimeoutCallbackTimer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onServiceStateChanged(ServiceState serviceState) {
        Phone phone = this.mPhone;
        if (phone == null) {
            return;
        }
        Rlog.d("RadioOnStateListener", String.format("onServiceStateChanged(), new state = %s, Phone = %s", serviceState, Integer.valueOf(phone.getPhoneId())));
        if (this.mWaitForRadioOffFirst) {
            Rlog.i("RadioOnStateListener", "onServiceStateChanged: need to wait for radio off first.");
        } else {
            if (isOkToCall(serviceState.getState(), this.mPhone.isVoiceOverCellularImsEnabled())) {
                Rlog.d("RadioOnStateListener", "onServiceStateChanged: ok to call!");
                onComplete(true);
                cleanup();
                return;
            }
            Rlog.d("RadioOnStateListener", "onServiceStateChanged: not ready to call yet, keep waiting.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRadioOn() {
        Phone phone = this.mPhone;
        if (phone == null) {
            return;
        }
        ServiceState serviceState = phone.getServiceState();
        Rlog.d("RadioOnStateListener", String.format("onRadioOn, state = %s, Phone = %s", serviceState, Integer.valueOf(this.mPhone.getPhoneId())));
        if (isOkToCall(serviceState.getState(), this.mPhone.isVoiceOverCellularImsEnabled())) {
            onComplete(true);
            cleanup();
        } else {
            Rlog.d("RadioOnStateListener", "onRadioOn: not ready to call yet, keep waiting.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSatelliteEnabledChanged() {
        Phone phone = this.mPhone;
        if (phone == null) {
            return;
        }
        this.mIsSatelliteTrigger = true;
        if (isOkToCall(phone.getServiceState().getState(), this.mPhone.isVoiceOverCellularImsEnabled())) {
            onComplete(true);
            cleanup();
        } else {
            Rlog.d("RadioOnStateListener", "onSatelliteEnabledChanged: not ready to call yet, keep waiting.");
        }
        this.mIsSatelliteTrigger = false;
    }

    private boolean isOkToCall(int i, boolean z) {
        Callback callback = this.mCallback;
        boolean isOkToCall = callback == null ? false : callback.isOkToCall(this.mPhone, i, z);
        Rlog.d("RadioOnStateListener", "this is in isOkToCall isOkToCall=" + isOkToCall + "mHaveDelayMessage=" + this.mHaveDelayMessage + "mIsSatelliteTrigger=" + this.mIsSatelliteTrigger);
        if (this.mHaveDelayMessage && isOkToCall && !this.mIsSatelliteTrigger) {
            if (!this.mPhone.getServiceStateTracker().isImsRegistered()) {
                return false;
            }
            onRemoveDelayCallbackOnComplete();
        }
        return isOkToCall;
    }

    private boolean onTimeout(int i, boolean z) {
        Callback callback = this.mCallback;
        if (callback == null) {
            return false;
        }
        return callback.onTimeout(this.mPhone, i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRetryTimeout() {
        Phone phone = this.mPhone;
        if (phone == null) {
            return;
        }
        int state = phone.getServiceState().getState();
        Rlog.d("RadioOnStateListener", String.format(Locale.getDefault(), "onRetryTimeout():  phone state = %s, service state = %d, retries = %d.", this.mPhone.getState(), Integer.valueOf(state), Integer.valueOf(this.mNumRetriesSoFar)));
        if (this.mWaitForRadioOffFirst) {
            Rlog.i("RadioOnStateListener", "onRetryTimeout: need to wait for radio off first.");
            int i = this.mNumRetriesSoFar + 1;
            this.mNumRetriesSoFar = i;
            if (i > MAX_NUM_RETRIES) {
                Rlog.w("RadioOnStateListener", "Hit MAX_NUM_RETRIES in waiting for radio off first.");
                this.mWaitForRadioOffFirst = false;
                this.mNumRetriesSoFar = 0;
            } else {
                Rlog.w("RadioOnStateListener", "onRetryTimeout, startRetryTimer");
                startRetryTimer();
                return;
            }
        }
        if (isOkToCall(state, this.mPhone.isVoiceOverCellularImsEnabled())) {
            Rlog.d("RadioOnStateListener", "onRetryTimeout: Radio is on. Cleaning up.");
            onComplete(true);
            cleanup();
            return;
        }
        this.mNumRetriesSoFar++;
        Rlog.d("RadioOnStateListener", "mNumRetriesSoFar is now " + this.mNumRetriesSoFar);
        if (this.mNumRetriesSoFar <= MAX_NUM_RETRIES) {
            Rlog.d("RadioOnStateListener", "Trying (again) to turn the radio on and satellite modem off.");
            this.mPhone.setRadioPower(true, this.mForEmergencyCall, this.mSelectedPhoneForEmergencyCall, false);
            if (this.mSatelliteController.isSatelliteEnabled()) {
                this.mSatelliteController.requestSatelliteEnabled(this.mPhone.getSubId(), false, false, false, new IIntegerConsumer.Stub() { // from class: com.android.internal.telephony.emergency.RadioOnStateListener.3
                    public void accept(int i2) {
                        RadioOnStateListener.this.mHandler.obtainMessage(8).sendToTarget();
                    }
                });
            }
            startRetryTimer();
            return;
        }
        if (this.mHandler.hasMessages(7)) {
            Rlog.w("RadioOnStateListener", "Hit MAX_NUM_RETRIES; waiting onTimeout callback");
        } else {
            Rlog.w("RadioOnStateListener", "Hit MAX_NUM_RETRIES; giving up.");
            cleanup();
        }
    }

    public void cleanup() {
        Rlog.d("RadioOnStateListener", "cleanup()");
        onComplete(false);
        unregisterForServiceStateChanged();
        unregisterForRadioOff();
        unregisterForRadioOn();
        unregisterForSatelliteEnabledChanged();
        cancelRetryTimer();
        unregisterForImsCapabilityChanged();
        onRemoveDelayCallbackOnComplete();
        this.mPhone = null;
        this.mNumRetriesSoFar = 0;
        this.mOnTimeoutCallbackInterval = 0;
    }

    private void startRetryTimer() {
        cancelRetryTimer();
        if (this.mHaveDelayMessage) {
            this.mHandler.sendEmptyMessageDelayed(3, TIME_BETWEEN_RETRIES_MILLIS_FOR_DELAY);
        } else {
            this.mHandler.sendEmptyMessageDelayed(3, TIME_BETWEEN_RETRIES_MILLIS);
        }
    }

    private void cancelRetryTimer() {
        this.mHandler.removeMessages(3);
    }

    private void registerForServiceStateChanged() {
        unregisterForServiceStateChanged();
        this.mPhone.registerForServiceStateChanged(this.mHandler, 2, null);
    }

    private void unregisterForServiceStateChanged() {
        Phone phone = this.mPhone;
        if (phone != null) {
            phone.unregisterForServiceStateChanged(this.mHandler);
        }
        this.mHandler.removeMessages(2);
    }

    private void registerForRadioOff() {
        this.mPhone.mCi.registerForOffOrNotAvailable(this.mHandler, 5, null);
    }

    private void unregisterForRadioOff() {
        Phone phone = this.mPhone;
        if (phone != null) {
            phone.mCi.unregisterForOffOrNotAvailable(this.mHandler);
        }
        this.mHandler.removeMessages(5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerForRadioOn() {
        unregisterForRadioOff();
        this.mPhone.mCi.registerForOn(this.mHandler, 4, null);
    }

    private void unregisterForRadioOn() {
        Phone phone = this.mPhone;
        if (phone != null) {
            phone.mCi.unregisterForOn(this.mHandler);
        }
        this.mHandler.removeMessages(4);
    }

    private void registerForSatelliteEnabledChanged() {
        this.mSatelliteController.registerForSatelliteModemStateChanged(this.mPhone.getSubId(), this.mSatelliteCallback);
    }

    private void unregisterForSatelliteEnabledChanged() {
        Phone phone = this.mPhone;
        this.mSatelliteController.unregisterForModemStateChanged(phone != null ? phone.getSubId() : -1, this.mSatelliteCallback);
        this.mHandler.removeMessages(8);
    }

    private void registerForImsCapabilityChanged() {
        unregisterForImsCapabilityChanged();
        this.mPhone.getServiceStateTracker().registerForImsCapabilityChanged(this.mHandler, 6, null);
    }

    private void unregisterForImsCapabilityChanged() {
        Phone phone = this.mPhone;
        if (phone != null) {
            phone.getServiceStateTracker().unregisterForImsCapabilityChanged(this.mHandler);
        }
        this.mHandler.removeMessages(6);
    }

    private void startOnTimeoutCallbackTimer() {
        Rlog.d("RadioOnStateListener", "startOnTimeoutCallbackTimer: mOnTimeoutCallbackInterval=" + this.mOnTimeoutCallbackInterval);
        this.mHandler.removeMessages(7);
        int i = this.mOnTimeoutCallbackInterval;
        if (i > 0) {
            this.mHandler.sendEmptyMessageDelayed(7, i);
        }
    }

    private void onComplete(boolean z) {
        Callback callback = this.mCallback;
        if (callback != null) {
            this.mCallback = null;
            callback.onComplete(this, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setWaitForRadioOffFirst(boolean z) {
        this.mWaitForRadioOffFirst = z;
    }

    @VisibleForTesting
    public Handler getHandler() {
        return this.mHandler;
    }

    @VisibleForTesting
    public void setMaxNumRetries(int i) {
        MAX_NUM_RETRIES = i;
    }

    @VisibleForTesting
    public void setTimeBetweenRetriesMillis(long j) {
        TIME_BETWEEN_RETRIES_MILLIS = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        RadioOnStateListener radioOnStateListener = (RadioOnStateListener) obj;
        if (this.mNumRetriesSoFar != radioOnStateListener.mNumRetriesSoFar) {
            return false;
        }
        Callback callback = this.mCallback;
        if (callback == null ? radioOnStateListener.mCallback != null : !callback.equals(radioOnStateListener.mCallback)) {
            return false;
        }
        Phone phone = this.mPhone;
        return phone != null ? phone.equals(radioOnStateListener.mPhone) : radioOnStateListener.mPhone == null;
    }

    public int hashCode() {
        int i = (217 + this.mNumRetriesSoFar) * 31;
        Callback callback = this.mCallback;
        int hashCode = (i + (callback == null ? 0 : callback.hashCode())) * 31;
        Phone phone = this.mPhone;
        return hashCode + (phone != null ? phone.hashCode() : 0);
    }
}
