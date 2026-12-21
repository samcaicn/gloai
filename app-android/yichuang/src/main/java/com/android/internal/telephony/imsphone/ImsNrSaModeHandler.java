package com.android.internal.telephony.imsphone;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.os.AsyncResult;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PersistableBundle;
import android.telephony.CarrierConfigManager;
import android.util.Log;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.Call;
import com.android.internal.telephony.IOplusGsmCdmaCallTracker;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.IntPredicate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class ImsNrSaModeHandler extends Handler {
    public static final String MMTEL_FEATURE_TAG = "+g.3gpp.icsi-ref=\"urn%3Aurn-7%3A3gpp-service.ims.icsi.mmtel\"";
    public static final String TAG = "ImsNrSaModeHandler";
    private final CarrierConfigManager.CarrierConfigChangeListener mCarrierConfigChangeListener;

    @Nullable
    private CarrierConfigManager mCarrierConfigManager;
    private boolean mIsInImsCall;
    private boolean mIsNrSaDisabledForWfc;
    private boolean mIsNrSaSupported;
    private boolean mIsVowifiRegistered;

    @CarrierConfigManager.Ims.NrSaDisablePolicy
    private int mNrSaDisablePolicy;

    @NonNull
    private final ImsPhone mPhone;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$setNrSaDisablePolicy$1(int i) {
        return i == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(int i, int i2, int i3, int i4) {
        setNrSaDisablePolicy(i2);
    }

    public ImsNrSaModeHandler(@NonNull ImsPhone imsPhone, Looper looper) {
        super(looper);
        this.mCarrierConfigChangeListener = new CarrierConfigManager.CarrierConfigChangeListener() { // from class: com.android.internal.telephony.imsphone.ImsNrSaModeHandler$$ExternalSyntheticLambda0
            @Override // android.telephony.CarrierConfigManager.CarrierConfigChangeListener
            public final void onCarrierConfigChanged(int i, int i2, int i3, int i4) {
                ImsNrSaModeHandler.this.lambda$new$0(i, i2, i3, i4);
            }
        };
        this.mPhone = imsPhone;
        this.mCarrierConfigManager = (CarrierConfigManager) imsPhone.getContext().getSystemService("carrier_config");
        registerForCarrierConfigChanges();
    }

    public void tearDown() {
        unregisterForCarrierConfigChanges();
        unregisterForPreciseCallStateChanges();
        if (isNrSaDisabledForWfc()) {
            setNrSaMode(true);
        }
    }

    public void onImsRegistered(int i, @NonNull Set<String> set) {
        if (this.mNrSaDisablePolicy == 0) {
            return;
        }
        Log.d(TAG, "onImsRegistered: ImsRegistrationTech = " + i);
        if (isVowifiRegistered() && i != 1) {
            setVowifiRegStatus(false);
        } else if (isVowifiRegistered() || i != 1 || !set.contains(MMTEL_FEATURE_TAG)) {
            return;
        } else {
            setVowifiRegStatus(true);
        }
        int i2 = this.mNrSaDisablePolicy;
        if (i2 == 3) {
            setNrSaMode(!isVowifiRegistered());
            return;
        }
        if ((i2 == 1 || i2 == 2) && isImsCallOngoing()) {
            if (this.mNrSaDisablePolicy == 2) {
                requestIsVonrEnabled(!isVowifiRegistered());
            } else {
                setNrSaMode(!isVowifiRegistered());
            }
        }
    }

    public void onImsUnregistered(int i) {
        if (this.mNrSaDisablePolicy != 0 && i == 1 && isVowifiRegistered()) {
            Log.d(TAG, "onImsUnregistered : ImsRegistrationTech = " + i);
            setVowifiRegStatus(false);
            int i2 = this.mNrSaDisablePolicy;
            if (i2 == 3) {
                setNrSaMode(true);
                return;
            }
            if ((i2 == 1 || i2 == 2) && isImsCallOngoing()) {
                if (this.mNrSaDisablePolicy == 2) {
                    requestIsVonrEnabled(true);
                } else {
                    setNrSaMode(true);
                }
            }
        }
    }

    public void onPreciseCallStateChanged() {
        boolean z;
        Log.d(TAG, "onPreciseCallStateChanged :  foreground state = " + this.mPhone.getForegroundCall().getState() + ", background state = " + this.mPhone.getBackgroundCall().getState());
        if (isImsCallJustEstablished()) {
            setImsCallStatus(true);
        } else {
            z = false;
            if (isImsCallJustTerminated()) {
                setImsCallStatus(false);
            }
            if (isVowifiRegistered() || !z) {
            }
            if (this.mNrSaDisablePolicy == 2) {
                requestIsVonrEnabled(!isImsCallOngoing());
                return;
            } else {
                setNrSaMode(!isImsCallOngoing());
                return;
            }
        }
        z = true;
        if (isVowifiRegistered()) {
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        switch (message.what) {
            case 101:
                onPreciseCallStateChanged();
                return;
            case 102:
                Log.d(TAG, "request isVoNrEnabled");
                this.mPhone.getDefaultPhone().mCi.isVoNrEnabled(obtainMessage(IOplusGsmCdmaCallTracker.EVENT_ACCEPT_COMPLETE, message.obj), null);
                return;
            case IOplusGsmCdmaCallTracker.EVENT_ACCEPT_COMPLETE /* 103 */:
                AsyncResult asyncResult = (AsyncResult) message.obj;
                Object obj = asyncResult.result;
                if (obj != null) {
                    boolean booleanValue = ((Boolean) obj).booleanValue();
                    Log.d(TAG, "result isVoNrEnabled = " + booleanValue);
                    if (booleanValue) {
                        return;
                    }
                    setNrSaMode(((Boolean) asyncResult.userObj).booleanValue());
                    return;
                }
                return;
            default:
                return;
        }
    }

    private void registerForPreciseCallStateChanges() {
        this.mPhone.registerForPreciseCallStateChanged(this, 101, null);
    }

    private void unregisterForPreciseCallStateChanges() {
        this.mPhone.unregisterForPreciseCallStateChanged(this);
    }

    private void registerForCarrierConfigChanges() {
        CarrierConfigManager carrierConfigManager = this.mCarrierConfigManager;
        if (carrierConfigManager != null) {
            carrierConfigManager.registerCarrierConfigChangeListener(new Executor() { // from class: com.android.internal.telephony.imsphone.ImsNrSaModeHandler$$ExternalSyntheticLambda2
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    ImsNrSaModeHandler.this.post(runnable);
                }
            }, this.mCarrierConfigChangeListener);
        }
    }

    private void unregisterForCarrierConfigChanges() {
        CarrierConfigManager carrierConfigManager = this.mCarrierConfigManager;
        if (carrierConfigManager != null) {
            carrierConfigManager.unregisterCarrierConfigChangeListener(this.mCarrierConfigChangeListener);
        }
    }

    private void setNrSaDisablePolicy(int i) {
        CarrierConfigManager carrierConfigManager;
        if (this.mPhone.getSubId() != i || (carrierConfigManager = this.mCarrierConfigManager) == null) {
            return;
        }
        PersistableBundle configForSubId = carrierConfigManager.getConfigForSubId(this.mPhone.getSubId(), "ims.sa_disable_policy_int", "carrier_nr_availabilities_int_array");
        this.mNrSaDisablePolicy = configForSubId.getInt("ims.sa_disable_policy_int");
        int[] intArray = configForSubId.getIntArray("carrier_nr_availabilities_int_array");
        this.mIsNrSaSupported = intArray != null && Arrays.stream(intArray).anyMatch(new IntPredicate() { // from class: com.android.internal.telephony.imsphone.ImsNrSaModeHandler$$ExternalSyntheticLambda1
            @Override // java.util.function.IntPredicate
            public final boolean test(int i2) {
                boolean lambda$setNrSaDisablePolicy$1;
                lambda$setNrSaDisablePolicy$1 = ImsNrSaModeHandler.lambda$setNrSaDisablePolicy$1(i2);
                return lambda$setNrSaDisablePolicy$1;
            }
        });
        Log.d(TAG, "setNrSaDisablePolicy : NrSaDisablePolicy = " + this.mNrSaDisablePolicy + ", IsNrSaSupported = " + this.mIsNrSaSupported);
        int i2 = this.mNrSaDisablePolicy;
        if (i2 == 2 || i2 == 1) {
            registerForPreciseCallStateChanges();
        } else {
            unregisterForPreciseCallStateChanges();
        }
    }

    private void requestIsVonrEnabled(boolean z) {
        obtainMessage(102, Boolean.valueOf(z)).sendToTarget();
    }

    private void setNrSaMode(boolean z) {
        if (this.mIsNrSaSupported) {
            this.mPhone.getDefaultPhone().setN1ModeEnabled(z, null);
            Log.i(TAG, "setNrSaMode : " + z);
            setNrSaDisabledForWfc(z ^ true);
        }
    }

    @VisibleForTesting
    public void setVowifiRegStatus(boolean z) {
        Log.d(TAG, "setVowifiRegStatus : " + z);
        this.mIsVowifiRegistered = z;
    }

    @VisibleForTesting
    public void setImsCallStatus(boolean z) {
        Log.d(TAG, "setImsCallStatus : " + z);
        this.mIsInImsCall = z;
    }

    @VisibleForTesting
    public boolean isVowifiRegistered() {
        return this.mIsVowifiRegistered;
    }

    @VisibleForTesting
    public boolean isImsCallOngoing() {
        return this.mIsInImsCall;
    }

    @VisibleForTesting
    public boolean isNrSaDisabledForWfc() {
        return this.mIsNrSaDisabledForWfc;
    }

    @VisibleForTesting
    public void setNrSaDisabledForWfc(boolean z) {
        this.mIsNrSaDisabledForWfc = z;
    }

    private boolean isImsCallJustEstablished() {
        if (isImsCallOngoing()) {
            return false;
        }
        Call.State state = this.mPhone.getForegroundCall().getState();
        Call.State state2 = Call.State.ACTIVE;
        if (state != state2 && this.mPhone.getBackgroundCall().getState() != state2) {
            return false;
        }
        Log.d(TAG, "isImsCallJustEstablished");
        return true;
    }

    private boolean isImsCallJustTerminated() {
        if (!isImsCallOngoing() || this.mPhone.getForegroundCall().getState().isAlive() || this.mPhone.getBackgroundCall().getState().isAlive()) {
            return false;
        }
        Log.d(TAG, "isImsCallJustTerminated");
        return true;
    }
}
