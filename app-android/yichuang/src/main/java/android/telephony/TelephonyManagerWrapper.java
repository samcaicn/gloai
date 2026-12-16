package android.telephony;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import com.oplus.wrapper.internal.telephony.PhoneConstants;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class TelephonyManagerWrapper {
    public static final String ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED = "android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED";
    public static final String ACTION_SIM_APPLICATION_STATE_CHANGED = "android.telephony.action.SIM_APPLICATION_STATE_CHANGED";
    public static final String ACTION_SIM_CARD_STATE_CHANGED = "android.telephony.action.SIM_CARD_STATE_CHANGED";
    public static final String EXTRA_SIM_STATE = "android.telephony.extra.SIM_STATE";
    public static final long NETWORK_CLASS_BITMASK_2G = 32843;
    public static final long NETWORK_CLASS_BITMASK_3G = 93108;
    public static final long NETWORK_CLASS_BITMASK_4G = 397312;
    public static final long NETWORK_CLASS_BITMASK_5G = 524288;
    public static final long NETWORK_STANDARDS_FAMILY_BITMASK_3GPP2 = 10360;
    public static final int NETWORK_TYPE_LTE_CA = 19;
    public static final int RADIO_POWER_OFF = 0;
    public static final int RADIO_POWER_ON = 1;
    public static final int RADIO_POWER_UNAVAILABLE = 2;
    public static final int SIM_STATE_LOADED = 10;
    public static final int SIM_STATE_PRESENT = 11;
    private NonPublicTelephonyCallBack mCallBack;
    private TelphonyCallbackListener mCallbackListenerWrapper;
    private TelephonyManager mTelephonyManager;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface CallForwardingInfoCallback {
        public static final int RESULT_ERROR_FDN_CHECK_FAILURE = 2;
        public static final int RESULT_ERROR_NOT_SUPPORTED = 3;
        public static final int RESULT_ERROR_UNKNOWN = 1;
        public static final int RESULT_SUCCESS = 0;

        void onCallForwardingInfoAvailable(boolean z, int i, String str);

        void onError(int i);
    }

    public TelephonyManagerWrapper(TelephonyManager tm) {
        this.mTelephonyManager = tm;
    }

    public static TelephonyManager from(Context context) {
        return (TelephonyManager) context.getSystemService(PhoneConstants.PHONE_KEY);
    }

    public static ServiceState getServiceStateForSubscriber(TelephonyManager tm, int subId) {
        return tm.getServiceStateForSubscriber(subId);
    }

    public static long getBitMaskForNetworkType(int networkType) {
        return TelephonyManager.getBitMaskForNetworkType(networkType);
    }

    public static long getAllowedNetworkTypesBitmask(TelephonyManager tm) {
        return tm.getAllowedNetworkTypesBitmask();
    }

    public static boolean isImsRegistered(TelephonyManager tm) {
        return tm.isImsRegistered();
    }

    public static int getIntAtIndex(ContentResolver cr, String name, int index) throws Settings.SettingNotFoundException {
        return TelephonyManager.getIntAtIndex(cr, name, index);
    }

    public static void enableIms(TelephonyManager tm, int slotId) {
        tm.enableIms(slotId);
    }

    public static void disableIms(TelephonyManager tm, int slotId) {
        tm.disableIms(slotId);
    }

    public static int getRadioPowerState(TelephonyManager tm) {
        return tm.getRadioPowerState();
    }

    public static int getDataNetworkType(TelephonyManager tm, int subId) {
        return tm.getDataNetworkType(subId);
    }

    public static int getCurrentPhoneType(TelephonyManager tm, int subId) {
        return tm.getCurrentPhoneType(subId);
    }

    public void registerTelephonyCallback(int subId, Executor executor, TelphonyCallbackListener listener) {
        this.mCallBack = new NonPublicTelephonyCallBack();
        this.mCallbackListenerWrapper = listener;
        this.mTelephonyManager.createForSubscriptionId(subId).registerTelephonyCallback(executor, this.mCallBack);
    }

    public void unregisterTelephonyCallback(int subId, TelphonyCallbackListener listener) {
        if (this.mCallBack != null) {
            this.mTelephonyManager.createForSubscriptionId(subId).unregisterTelephonyCallback(this.mCallBack);
            this.mCallbackListenerWrapper = null;
        }
    }

    public void getCallForwarding(int subId, int callForwardingReason, Executor executor, final CallForwardingInfoCallback callback) {
        if (callback != null) {
            this.mTelephonyManager.createForSubscriptionId(subId).getCallForwarding(callForwardingReason, executor, new TelephonyManager.CallForwardingInfoCallback() { // from class: android.telephony.TelephonyManagerWrapper.1
                public void onCallForwardingInfoAvailable(CallForwardingInfo info) {
                    callback.onCallForwardingInfoAvailable(info.isEnabled(), info.getReason(), info.getNumber());
                }

                public void onError(int error) {
                    callback.onError(error);
                }
            });
            this.mCallbackListenerWrapper = null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface TelphonyCallbackListener {
        default void onDataEnabledChanged(boolean enabled, int reason) {
        }

        default void onAllowedNetworkTypesChanged(int reason, long allowedNetworkType) {
        }

        default void onRadioPowerStateChanged(int state) {
        }

        default void onSrvccStateChanged(int srvccState) {
        }

        default void onVoiceActivationStateChanged(int state) {
        }

        default void onPreciseCallStateChanged(PreciseCallStateWrapper callState) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private class NonPublicTelephonyCallBack extends TelephonyCallback implements TelephonyCallback.DataEnabledListener, TelephonyCallback.SrvccStateListener, TelephonyCallback.VoiceActivationStateListener, TelephonyCallback.RadioPowerStateListener, TelephonyCallback.AllowedNetworkTypesListener, TelephonyCallback.PreciseCallStateListener {
        private NonPublicTelephonyCallBack() {
        }

        public void onDataEnabledChanged(boolean enabled, int reason) {
            if (TelephonyManagerWrapper.this.mCallbackListenerWrapper != null) {
                TelephonyManagerWrapper.this.mCallbackListenerWrapper.onDataEnabledChanged(enabled, reason);
            }
        }

        public void onAllowedNetworkTypesChanged(int reason, long allowedNetworkType) {
            if (TelephonyManagerWrapper.this.mCallbackListenerWrapper != null) {
                TelephonyManagerWrapper.this.mCallbackListenerWrapper.onAllowedNetworkTypesChanged(reason, allowedNetworkType);
            }
        }

        public void onRadioPowerStateChanged(int state) {
            if (TelephonyManagerWrapper.this.mCallbackListenerWrapper != null) {
                TelephonyManagerWrapper.this.mCallbackListenerWrapper.onRadioPowerStateChanged(state);
            }
        }

        public void onSrvccStateChanged(int srvccState) {
            if (TelephonyManagerWrapper.this.mCallbackListenerWrapper != null) {
                TelephonyManagerWrapper.this.mCallbackListenerWrapper.onSrvccStateChanged(srvccState);
            }
        }

        public void onVoiceActivationStateChanged(int state) {
            if (TelephonyManagerWrapper.this.mCallbackListenerWrapper != null) {
                TelephonyManagerWrapper.this.mCallbackListenerWrapper.onVoiceActivationStateChanged(state);
            }
        }

        public void onPreciseCallStateChanged(PreciseCallState callState) {
            if (TelephonyManagerWrapper.this.mCallbackListenerWrapper != null) {
                TelephonyManagerWrapper.this.mCallbackListenerWrapper.onPreciseCallStateChanged(new PreciseCallStateWrapper(callState));
            }
        }
    }
}
