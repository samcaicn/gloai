package com.android.internal.telephony.imsphone;

import android.R;
import androidx.annotation.NonNull;
import android.app.ActivityManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.compat.annotation.UnsupportedAppUsage;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.AsyncResult;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.PersistableBundle;
import android.os.PowerManager;
import android.os.ResultReceiver;
import android.os.UserHandle;
import android.preference.PreferenceManager;
import android.telecom.Connection;
import android.telephony.AccessNetworkConstants;
import android.telephony.CallQuality;
import android.telephony.CarrierConfigManager;
import android.telephony.NetworkRegistrationInfo;
import android.telephony.NetworkScanRequest;
import android.telephony.PhoneNumberUtils;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.SubscriptionManager;
import android.telephony.UssdResponse;
import android.telephony.ims.ImsCallForwardInfo;
import android.telephony.ims.ImsReasonInfo;
import android.telephony.ims.ImsRegistrationAttributes;
import android.telephony.ims.ImsSsInfo;
import android.telephony.ims.MediaQualityStatus;
import android.telephony.ims.RegistrationManager;
import android.text.TextUtils;
import com.android.ims.ImsEcbmStateListener;
import com.android.ims.ImsException;
import com.android.ims.ImsManager;
import com.android.ims.ImsUtInterface;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.Call;
import com.android.internal.telephony.CallFailCause;
import com.android.internal.telephony.CallForwardInfo;
import com.android.internal.telephony.CallStateException;
import com.android.internal.telephony.CallTracker;
import com.android.internal.telephony.CarrierPrivilegesTracker;
import com.android.internal.telephony.CommandException;
import com.android.internal.telephony.CommandsInterface;
import com.android.internal.telephony.Connection;
import com.android.internal.telephony.EcbmHandler;
import com.android.internal.telephony.IOplusGsmCdmaPhone;
import com.android.internal.telephony.IOplusPhone;
import com.android.internal.telephony.IOplusUiccManager;
import com.android.internal.telephony.IccCard;
import com.android.internal.telephony.IccPhoneBookInterfaceManager;
import com.android.internal.telephony.IndentingPrintWriter;
import com.android.internal.telephony.LocalLog;
import com.android.internal.telephony.MmiCode;
import com.android.internal.telephony.OemConstant;
import com.android.internal.telephony.OperatorInfo;
import com.android.internal.telephony.OplusTelephonyFactory;
import com.android.internal.telephony.OplusTelephonyUtils;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.PhoneConstants;
import com.android.internal.telephony.PhoneInternalInterface;
import com.android.internal.telephony.PhoneNotifier;
import com.android.internal.telephony.RadioNVItems;
import com.android.internal.telephony.RegistrantList;
import com.android.internal.telephony.ServiceStateTracker;
import com.android.internal.telephony.TelephonyComponentFactory;
import com.android.internal.telephony.domainselection.DomainSelectionResolver;
import com.android.internal.telephony.emergency.EmergencyNumberTracker;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.gsm.SuppServiceNotification;
import com.android.internal.telephony.imsphone.ImsPhone;
import com.android.internal.telephony.imsphone.ImsRegistrationCallbackHelper;
import com.android.internal.telephony.metrics.ImsStats;
import com.android.internal.telephony.metrics.TelephonyMetrics;
import com.android.internal.telephony.metrics.VoiceCallSessionStats;
import com.android.internal.telephony.subscription.SubscriptionInfoInternal;
import com.android.internal.telephony.uicc.IccFileHandler;
import com.android.internal.telephony.uicc.IccRecords;
import com.android.internal.telephony.util.NotificationChannelController;
import com.android.internal.telephony.util.TelephonyUtils;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class ImsPhone extends ImsPhoneBase {

    @VisibleForTesting
    public static final int EVENT_SERVICE_STATE_CHANGED = 83;
    private static String FROM_DESC = "TELE_FWK_ImsPhone,";

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    ImsPhoneCallTracker mCT;
    private Uri[] mCurrentSubscriberUris;
    public Phone mDefaultPhone;
    ImsExternalCallTracker mExternalCallTracker;
    private int mImsDeregistrationTech;
    private ImsEcbmStateListener mImsEcbmStateListener;
    private final ImsManagerFactory mImsManagerFactory;
    private ImsRegistrationCallbackHelper mImsMmTelRegistrationHelper;
    ImsNrSaModeHandler mImsNrSaModeHandler;
    protected IOplusImsPhone mImsPhoneEx;
    private SharedPreferences mImsPhoneSharedPreferences;
    private IImsPhoneWrapper mImsPhoneWrapper;
    private int mImsRegistrationCapabilities;
    private volatile int mImsRegistrationState;
    private int mImsRegistrationSuggestedAction;
    private volatile int mImsRegistrationTech;
    private final RegistrantList mImsRegistrationUpdateRegistrants;
    private ImsStats mImsStats;
    private boolean mIsInImsEcm;
    private boolean mIsOutgoingImsVoiceAllowed;
    private String mLastDialString;
    private boolean mLastKnownRoamingState;
    private TelephonyMetrics mMetrics;
    private ImsRegistrationCallbackHelper.ImsRegistrationUpdate mMmTelRegistrationUpdate;
    private boolean mNotifiedRegisteredState;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private ArrayList<ImsPhoneMmiCode> mPendingMMIs;
    private final LocalLog mRegLocalLog;
    private BroadcastReceiver mResultReceiver;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private ServiceState mSS;
    private final RegistrantList mSilentRedialRegistrants;
    private RegistrantList mSsnRegistrants;
    private int mTransportType;
    private PowerManager.WakeLock mWakeLock;

    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public interface ImsManagerFactory {
        ImsManager create(Context context, int i);
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private int getActionFromCFAction(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 1;
        }
        if (i != 3) {
            return i != 4 ? -1 : 4;
        }
        return 3;
    }

    private int getCFReasonFromCondition(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        if (i == 4) {
            return 4;
        }
        if (i != 5) {
            return i != 6 ? 3 : 6;
        }
        return 5;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private int getConditionFromCFReason(int i) {
        switch (i) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            default:
                return -1;
        }
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private boolean isCfEnable(int i) {
        return i == 1 || i == 3;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private boolean isValidCommandInterfaceCFAction(int i) {
        return i == 0 || i == 1 || i == 3 || i == 4;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private boolean isValidCommandInterfaceCFReason(int i) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$extractPhoneNumberFromAssociatedUris$5(String str) {
        return str != null;
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ void activateCellBroadcastSms(int i, Message message) {
        super.activateCellBroadcastSms(i, message);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase
    public /* bridge */ /* synthetic */ boolean disableDataConnectivity() {
        return super.disableDataConnectivity();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ void disableLocationUpdates() {
        super.disableLocationUpdates();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase
    public /* bridge */ /* synthetic */ boolean enableDataConnectivity() {
        return super.enableDataConnectivity();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ void enableLocationUpdates() {
        super.enableLocationUpdates();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ void getAvailableNetworks(Message message) {
        super.getAvailableNetworks(message);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ void getCellBroadcastSmsConfig(Message message) {
        super.getCellBroadcastSmsConfig(message);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ int getDataActivityState() {
        return super.getDataActivityState();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ boolean getDataRoamingEnabled() {
        return super.getDataRoamingEnabled();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ String getDeviceId() {
        return super.getDeviceId();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ String getDeviceSvn() {
        return super.getDeviceSvn();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ String getEsn() {
        return super.getEsn();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ String getGroupIdLevel1() {
        return super.getGroupIdLevel1();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ String getGroupIdLevel2() {
        return super.getGroupIdLevel2();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ IccCard getIccCard() {
        return super.getIccCard();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ IccFileHandler getIccFileHandler() {
        return super.getIccFileHandler();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ IccPhoneBookInterfaceManager getIccPhoneBookInterfaceManager() {
        return super.getIccPhoneBookInterfaceManager();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ boolean getIccRecordsLoaded() {
        return super.getIccRecordsLoaded();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ String getIccSerialNumber() {
        return super.getIccSerialNumber();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ String getImei() {
        return super.getImei();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ int getImeiType() {
        return super.getImeiType();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ String getLine1AlphaTag() {
        return super.getLine1AlphaTag();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ String getMeid() {
        return super.getMeid();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ boolean getMessageWaitingIndicator() {
        return super.getMessageWaitingIndicator();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ int getPhoneType() {
        return super.getPhoneType();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ SignalStrength getSignalStrength() {
        return super.getSignalStrength();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ String getSubscriberId() {
        return super.getSubscriberId();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ int getTerminalBasedCallWaitingState(boolean z) {
        return super.getTerminalBasedCallWaitingState(z);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ String getVoiceMailAlphaTag() {
        return super.getVoiceMailAlphaTag();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ String getVoiceMailNumber() {
        return super.getVoiceMailNumber();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ boolean handlePinMmi(String str) {
        return super.handlePinMmi(str);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ boolean isDataAllowed() {
        return super.isDataAllowed();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ boolean isUserDataEnabled() {
        return super.isUserDataEnabled();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ void migrateFrom(Phone phone) {
        super.migrateFrom(phone);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ boolean needsOtaServiceProvisioning() {
        return super.needsOtaServiceProvisioning();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase
    public /* bridge */ /* synthetic */ void notifyDisconnect(Connection connection) {
        super.notifyDisconnect(connection);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase
    public /* bridge */ /* synthetic */ void notifyImsReason(ImsReasonInfo imsReasonInfo) {
        super.notifyImsReason(imsReasonInfo);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase
    public /* bridge */ /* synthetic */ void notifyPhoneStateChanged() {
        super.notifyPhoneStateChanged();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase
    public /* bridge */ /* synthetic */ void notifyPreciseCallStateChanged() {
        super.notifyPreciseCallStateChanged();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase
    public /* bridge */ /* synthetic */ void notifyPreciseCallStateToNotifier() {
        super.notifyPreciseCallStateToNotifier();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase
    public /* bridge */ /* synthetic */ void notifySuppServiceFailed(PhoneInternalInterface.SuppService suppService) {
        super.notifySuppServiceFailed(suppService);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase
    public /* bridge */ /* synthetic */ void onCallQualityChanged(CallQuality callQuality, int i) {
        super.onCallQualityChanged(callQuality, i);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase
    public /* bridge */ /* synthetic */ void onMediaQualityStatusChanged(MediaQualityStatus mediaQualityStatus) {
        super.onMediaQualityStatusChanged(mediaQualityStatus);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase
    public /* bridge */ /* synthetic */ void onTtyModeReceived(int i) {
        super.onTtyModeReceived(i);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ void registerForOnHoldTone(Handler handler, int i, Object obj) {
        super.registerForOnHoldTone(handler, i, obj);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ void registerForRingbackTone(Handler handler, int i, Object obj) {
        super.registerForRingbackTone(handler, i, obj);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ void registerForTtyModeReceived(Handler handler, int i, Object obj) {
        super.registerForTtyModeReceived(handler, i, obj);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ void selectNetworkManually(OperatorInfo operatorInfo, boolean z, Message message) {
        super.selectNetworkManually(operatorInfo, z, message);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ void setCellBroadcastSmsConfig(int[] iArr, Message message) {
        super.setCellBroadcastSmsConfig(iArr, message);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ void setDataRoamingEnabled(boolean z) {
        super.setDataRoamingEnabled(z);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ boolean setLine1Number(String str, String str2, Message message) {
        return super.setLine1Number(str, str2, message);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ void setNetworkSelectionModeAutomatic(Message message) {
        super.setNetworkSelectionModeAutomatic(message);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ void setRadioPower(boolean z) {
        super.setRadioPower(z);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ void setTerminalBasedCallWaitingSupported(boolean z) {
        super.setTerminalBasedCallWaitingSupported(z);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ void setVoiceMailNumber(String str, String str2, Message message) {
        super.setVoiceMailNumber(str, str2, message);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ void startNetworkScan(NetworkScanRequest networkScanRequest, Message message) {
        super.startNetworkScan(networkScanRequest, message);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase
    @VisibleForTesting
    public /* bridge */ /* synthetic */ void startOnHoldTone(Connection connection) {
        super.startOnHoldTone(connection);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ void startRingbackTone() {
        super.startRingbackTone();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ void stopNetworkScan(Message message) {
        super.stopNetworkScan(message);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ void stopRingbackTone() {
        super.stopRingbackTone();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ void unregisterForOnHoldTone(Handler handler) {
        super.unregisterForOnHoldTone(handler);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ void unregisterForRingbackTone(Handler handler) {
        super.unregisterForRingbackTone(handler);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public /* bridge */ /* synthetic */ void unregisterForTtyModeReceived(Handler handler) {
        super.unregisterForTtyModeReceived(handler);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public /* bridge */ /* synthetic */ void updateServiceLocation() {
        super.updateServiceLocation();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class ImsDialArgs extends PhoneInternalInterface.DialArgs {
        public final DeferDial deferDial;
        public final boolean isWpsCall;
        public final int retryCallFailCause;
        public final int retryCallFailNetworkType;
        public final Connection.RttTextStream rttTextStream;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
        public enum DeferDial {
            INVALID,
            ENABLE,
            DISABLE
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
        public static class Builder extends PhoneInternalInterface.DialArgs.Builder<Builder> {
            private Connection.RttTextStream mRttTextStream;
            private int mRetryCallFailCause = 0;
            private int mRetryCallFailNetworkType = 0;
            private boolean mIsWpsCall = false;
            private DeferDial mDeferDial = DeferDial.INVALID;

            public static Builder from(PhoneInternalInterface.DialArgs dialArgs) {
                if (dialArgs instanceof ImsDialArgs) {
                    ImsDialArgs imsDialArgs = (ImsDialArgs) dialArgs;
                    return new Builder().setUusInfo(dialArgs.uusInfo).setIsEmergency(dialArgs.isEmergency).setEccCategory(dialArgs.eccCategory).setVideoState(dialArgs.videoState).setIntentExtras(dialArgs.intentExtras).setRttTextStream(imsDialArgs.rttTextStream).setClirMode(dialArgs.clirMode).setRetryCallFailCause(imsDialArgs.retryCallFailCause).setRetryCallFailNetworkType(imsDialArgs.retryCallFailNetworkType).setIsWpsCall(imsDialArgs.isWpsCall).setDeferDial(imsDialArgs.deferDial);
                }
                return new Builder().setUusInfo(dialArgs.uusInfo).setIsEmergency(dialArgs.isEmergency).setVideoState(dialArgs.videoState).setClirMode(dialArgs.clirMode).setIntentExtras(dialArgs.intentExtras);
            }

            public Builder setRttTextStream(Connection.RttTextStream rttTextStream) {
                this.mRttTextStream = rttTextStream;
                return this;
            }

            public Builder setRetryCallFailCause(int i) {
                this.mRetryCallFailCause = i;
                return this;
            }

            public Builder setRetryCallFailNetworkType(int i) {
                this.mRetryCallFailNetworkType = i;
                return this;
            }

            public Builder setIsWpsCall(boolean z) {
                this.mIsWpsCall = z;
                return this;
            }

            public Builder setDeferDial(DeferDial deferDial) {
                this.mDeferDial = deferDial;
                return this;
            }

            @Override // com.android.internal.telephony.PhoneInternalInterface.DialArgs.Builder
            public ImsDialArgs build() {
                return new ImsDialArgs(this);
            }
        }

        private ImsDialArgs(Builder builder) {
            super(builder);
            this.rttTextStream = builder.mRttTextStream;
            this.retryCallFailCause = builder.mRetryCallFailCause;
            this.retryCallFailNetworkType = builder.mRetryCallFailNetworkType;
            this.isWpsCall = builder.mIsWpsCall;
            this.deferDial = builder.mDeferDial;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class ImsRegistrationRadioTechInfo extends Record {
        private final int imsRegistrationState;
        private final int imsRegistrationTech;
        private final int phoneId;

        public ImsRegistrationRadioTechInfo(int phoneId, int imsRegistrationTech, int imsRegistrationState) {
            this.phoneId = phoneId;
            this.imsRegistrationTech = imsRegistrationTech;
            this.imsRegistrationState = imsRegistrationState;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, ImsRegistrationRadioTechInfo.class, Object.class), ImsRegistrationRadioTechInfo.class, "phoneId;imsRegistrationTech;imsRegistrationState", "FIELD:Lcom/android/internal/telephony/imsphone/ImsPhone$ImsRegistrationRadioTechInfo;->phoneId:I", "FIELD:Lcom/android/internal/telephony/imsphone/ImsPhone$ImsRegistrationRadioTechInfo;->imsRegistrationTech:I", "FIELD:Lcom/android/internal/telephony/imsphone/ImsPhone$ImsRegistrationRadioTechInfo;->imsRegistrationState:I").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, ImsRegistrationRadioTechInfo.class), ImsRegistrationRadioTechInfo.class, "phoneId;imsRegistrationTech;imsRegistrationState", "FIELD:Lcom/android/internal/telephony/imsphone/ImsPhone$ImsRegistrationRadioTechInfo;->phoneId:I", "FIELD:Lcom/android/internal/telephony/imsphone/ImsPhone$ImsRegistrationRadioTechInfo;->imsRegistrationTech:I", "FIELD:Lcom/android/internal/telephony/imsphone/ImsPhone$ImsRegistrationRadioTechInfo;->imsRegistrationState:I").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        public int imsRegistrationState() {
            return this.imsRegistrationState;
        }

        public int imsRegistrationTech() {
            return this.imsRegistrationTech;
        }

        public int phoneId() {
            return this.phoneId;
        }

        @Override // java.lang.Record
        public final String toString() {
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, ImsRegistrationRadioTechInfo.class), ImsRegistrationRadioTechInfo.class, "phoneId;imsRegistrationTech;imsRegistrationState", "FIELD:Lcom/android/internal/telephony/imsphone/ImsPhone$ImsRegistrationRadioTechInfo;->phoneId:I", "FIELD:Lcom/android/internal/telephony/imsphone/ImsPhone$ImsRegistrationRadioTechInfo;->imsRegistrationTech:I", "FIELD:Lcom/android/internal/telephony/imsphone/ImsPhone$ImsRegistrationRadioTechInfo;->imsRegistrationState:I").dynamicInvoker().invoke(this) /* invoke-custom */;
        }
    }

    protected void setCurrentSubscriberUris(Uri[] uriArr) {
        this.mCurrentSubscriberUris = uriArr;
    }

    @Override // com.android.internal.telephony.Phone
    public Uri[] getCurrentSubscriberUris() {
        return this.mCurrentSubscriberUris;
    }

    public void setCallComposerStatus(int i) {
        this.mImsPhoneSharedPreferences.edit().putInt("userset_callcomposer_prefix" + getSubId(), i).commit();
    }

    public int getCallComposerStatus() {
        return this.mImsPhoneSharedPreferences.getInt("userset_callcomposer_prefix" + getSubId(), 0);
    }

    @Override // com.android.internal.telephony.Phone
    public int getEmergencyNumberDbVersion() {
        return getEmergencyNumberTracker().getEmergencyNumberDbVersion();
    }

    @Override // com.android.internal.telephony.Phone
    public EmergencyNumberTracker getEmergencyNumberTracker() {
        return this.mDefaultPhone.getEmergencyNumberTracker();
    }

    @Override // com.android.internal.telephony.Phone
    public ServiceStateTracker getServiceStateTracker() {
        return this.mDefaultPhone.getServiceStateTracker();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    protected static class Cf {
        public final boolean mIsCfu;
        public final Message mOnComplete;
        final int mServiceClass;
        public final String mSetCfNumber;

        @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
        public Cf(String str, boolean z, Message message, int i) {
            this.mSetCfNumber = str;
            this.mIsCfu = z;
            this.mOnComplete = message;
            this.mServiceClass = i;
        }
    }

    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class SS {
        int mCfAction;
        int mCfReason;
        int mClirMode;
        String mDialingNumber;
        boolean mEnable;
        String mFacility;
        boolean mLockState;

        @VisibleForTesting
        public Message mOnComplete;
        String mPassword;
        int mServiceClass;
        int mTimerSeconds;

        SS(Message message) {
            this.mOnComplete = message;
        }

        SS(int i, Message message) {
            this.mClirMode = i;
            this.mOnComplete = message;
        }

        SS(boolean z, int i, Message message) {
            this.mEnable = z;
            this.mServiceClass = i;
            this.mOnComplete = message;
        }

        SS(int i, int i2, Message message) {
            this.mCfReason = i;
            this.mServiceClass = i2;
            this.mOnComplete = message;
        }

        SS(int i, int i2, String str, int i3, int i4, Message message) {
            this.mCfAction = i;
            this.mCfReason = i2;
            this.mDialingNumber = str;
            this.mServiceClass = i3;
            this.mTimerSeconds = i4;
            this.mOnComplete = message;
        }

        SS(String str, String str2, int i, Message message) {
            this.mFacility = str;
            this.mPassword = str2;
            this.mServiceClass = i;
            this.mOnComplete = message;
        }

        SS(String str, boolean z, String str2, int i, Message message) {
            this.mFacility = str;
            this.mLockState = z;
            this.mPassword = str2;
            this.mServiceClass = i;
            this.mOnComplete = message;
        }
    }

    public ImsPhone(Context context, PhoneNotifier phoneNotifier, Phone phone, FeatureFlags featureFlags) {
        this(context, phoneNotifier, phone, new ImsManagerFactory() { // from class: com.android.internal.telephony.imsphone.ImsPhone$$ExternalSyntheticLambda0
            @Override // com.android.internal.telephony.imsphone.ImsPhone.ImsManagerFactory
            public final ImsManager create(Context context2, int i) {
                return ImsManager.getInstance(context2, i);
            }
        }, false, featureFlags);
    }

    @VisibleForTesting
    public ImsPhone(Context context, PhoneNotifier phoneNotifier, Phone phone, ImsManagerFactory imsManagerFactory, boolean z, FeatureFlags featureFlags) {
        super("ImsPhone", context, phoneNotifier, z, featureFlags);
        this.mPendingMMIs = new ArrayList<>();
        this.mSS = new ServiceState();
        this.mSilentRedialRegistrants = new RegistrantList();
        this.mImsRegistrationUpdateRegistrants = new RegistrantList();
        this.mRegLocalLog = new LocalLog(64);
        this.mLastKnownRoamingState = false;
        this.mIsOutgoingImsVoiceAllowed = false;
        this.mIsInImsEcm = false;
        this.mSsnRegistrants = new RegistrantList();
        this.mImsRegistrationTech = -1;
        this.mImsDeregistrationTech = -1;
        this.mTransportType = -1;
        this.mImsEcbmStateListener = new AnonymousClass1(this.mContext.getMainExecutor());
        this.mResultReceiver = new BroadcastReceiver() { // from class: com.android.internal.telephony.imsphone.ImsPhone.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (getResultCode() == -1) {
                    CharSequence charSequenceExtra = intent.getCharSequenceExtra(Phone.EXTRA_KEY_ALERT_TITLE);
                    CharSequence charSequenceExtra2 = intent.getCharSequenceExtra(Phone.EXTRA_KEY_ALERT_MESSAGE);
                    CharSequence charSequenceExtra3 = intent.getCharSequenceExtra(Phone.EXTRA_KEY_NOTIFICATION_MESSAGE);
                    Intent intent2 = new Intent("android.intent.action.MAIN");
                    intent2.setClassName("com.android.settings", "com.android.settings.Settings$WifiCallingSettingsActivity");
                    intent2.putExtra(Phone.EXTRA_KEY_ALERT_SHOW, true);
                    intent2.putExtra(Phone.EXTRA_KEY_ALERT_TITLE, charSequenceExtra);
                    intent2.putExtra(Phone.EXTRA_KEY_ALERT_MESSAGE, charSequenceExtra2);
                    ((NotificationManager) ((Phone) ImsPhone.this).mContext.getSystemService("notification")).notify("wifi_calling", 1, new Notification.Builder(((Phone) ImsPhone.this).mContext).setSmallIcon(R.drawable.stat_sys_warning).setContentTitle(charSequenceExtra).setContentText(charSequenceExtra3).setAutoCancel(true).setContentIntent(PendingIntent.getActivity(((Phone) ImsPhone.this).mContext, 0, intent2, 201326592)).setStyle(new Notification.BigTextStyle().bigText(charSequenceExtra3)).setChannelId(NotificationChannelController.CHANNEL_ID_WFC).build());
                }
            }
        };
        this.mMmTelRegistrationUpdate = new ImsRegistrationCallbackHelper.ImsRegistrationUpdate() { // from class: com.android.internal.telephony.imsphone.ImsPhone.3
            @Override // com.android.internal.telephony.imsphone.ImsRegistrationCallbackHelper.ImsRegistrationUpdate
            public void handleImsRegistered(@NonNull ImsRegistrationAttributes imsRegistrationAttributes) {
                AsyncResult asyncResult;
                int transportType = imsRegistrationAttributes.getTransportType();
                ImsPhone.this.logd("handleImsRegistered: onImsMmTelConnected imsTransportType=" + AccessNetworkConstants.transportTypeToString(transportType));
                ImsPhone.this.mRegLocalLog.log("handleImsRegistered: onImsMmTelConnected imsTransportType=" + AccessNetworkConstants.transportTypeToString(transportType));
                ImsPhone.this.setServiceState(0);
                ImsPhone.this.getDefaultPhone().setImsRegistrationState(true);
                ImsPhone.this.mMetrics.writeOnImsConnectionState(((Phone) ImsPhone.this).mPhoneId, 1, null);
                ImsPhone.this.mImsStats.onImsRegistered(imsRegistrationAttributes);
                ImsPhone.this.mImsNrSaModeHandler.onImsRegistered(imsRegistrationAttributes.getRegistrationTechnology(), imsRegistrationAttributes.getFeatureTags());
                ImsPhone.this.updateImsRegistrationInfo(2, imsRegistrationAttributes.getRegistrationTechnology(), 0, transportType);
                if (((Phone) ImsPhone.this).mFeatureFlags.changeMethodOfObtainingImsRegistrationRadioTech()) {
                    asyncResult = new AsyncResult((Object) null, new ImsRegistrationRadioTechInfo(((Phone) ImsPhone.this).mPhoneId, imsRegistrationAttributes.getRegistrationTechnology(), 2), (Throwable) null);
                } else {
                    asyncResult = new AsyncResult((Object) null, (Object) null, (Throwable) null);
                }
                ImsPhone.this.mImsRegistrationUpdateRegistrants.notifyRegistrants(asyncResult);
            }

            @Override // com.android.internal.telephony.imsphone.ImsRegistrationCallbackHelper.ImsRegistrationUpdate
            public void handleImsRegistering(int i) {
                AsyncResult asyncResult;
                ImsPhone.this.logd("handleImsRegistering: onImsMmTelProgressing imsRadioTech=" + AccessNetworkConstants.transportTypeToString(i));
                ImsPhone.this.mRegLocalLog.log("handleImsRegistering: onImsMmTelProgressing imsRadioTech=" + AccessNetworkConstants.transportTypeToString(i));
                ImsPhone.this.setServiceState(1);
                ImsPhone.this.getDefaultPhone().setImsRegistrationState(false);
                ImsPhone.this.mMetrics.writeOnImsConnectionState(((Phone) ImsPhone.this).mPhoneId, 2, null);
                ImsPhone.this.mImsStats.onImsRegistering(i);
                if (((Phone) ImsPhone.this).mFeatureFlags.changeMethodOfObtainingImsRegistrationRadioTech()) {
                    asyncResult = new AsyncResult((Object) null, new ImsRegistrationRadioTechInfo(((Phone) ImsPhone.this).mPhoneId, i, 1), (Throwable) null);
                } else {
                    asyncResult = new AsyncResult((Object) null, (Object) null, (Throwable) null);
                }
                ImsPhone.this.mImsRegistrationUpdateRegistrants.notifyRegistrants(asyncResult);
            }

            @Override // com.android.internal.telephony.imsphone.ImsRegistrationCallbackHelper.ImsRegistrationUpdate
            public void handleImsUnregistered(ImsReasonInfo imsReasonInfo, int i, int i2) {
                AsyncResult asyncResult;
                ImsPhone.this.logd("handleImsUnregistered: onImsMmTelDisconnected imsReasonInfo=" + imsReasonInfo + ", suggestedAction=" + i + ", disconnectedRadioTech=" + i2);
                LocalLog localLog = ImsPhone.this.mRegLocalLog;
                StringBuilder sb = new StringBuilder();
                sb.append("handleImsUnregistered: onImsMmTelDisconnected imsRadioTech=");
                sb.append(imsReasonInfo);
                localLog.log(sb.toString());
                int extraCode = imsReasonInfo.getExtraCode();
                if (extraCode == 4001 || extraCode == 4002) {
                    ImsPhone.this.mIsOutgoingImsVoiceAllowed = extraCode == 4001;
                    return;
                }
                ImsPhone.this.setServiceState(1);
                ImsPhone.this.processDisconnectReason(imsReasonInfo);
                ImsPhone.this.getDefaultPhone().setImsRegistrationState(false);
                ImsPhone.this.mMetrics.writeOnImsConnectionState(((Phone) ImsPhone.this).mPhoneId, 3, imsReasonInfo);
                ImsPhone.this.mImsStats.onImsUnregistered(imsReasonInfo);
                ImsPhone.this.mImsNrSaModeHandler.onImsUnregistered(i2);
                ImsPhone.this.mImsRegistrationTech = -1;
                if (imsReasonInfo.getCode() != 1000 || (i != 1 && i != 2 && (!((Phone) ImsPhone.this).mFeatureFlags.addRatRelatedSuggestedActionToImsRegistration() || (i != 3 && i != 4)))) {
                    i = 0;
                }
                ImsPhone.this.updateImsRegistrationInfo(0, i2, i, -1);
                if (((Phone) ImsPhone.this).mFeatureFlags.clearCachedImsPhoneNumberWhenDeviceLostImsRegistration()) {
                    ImsPhone.this.setCurrentSubscriberUris(null);
                    ImsPhone.this.clearPhoneNumberForSourceIms();
                }
                if (((Phone) ImsPhone.this).mFeatureFlags.changeMethodOfObtainingImsRegistrationRadioTech()) {
                    asyncResult = new AsyncResult((Object) null, new ImsRegistrationRadioTechInfo(((Phone) ImsPhone.this).mPhoneId, -1, 0), (Throwable) null);
                } else {
                    asyncResult = new AsyncResult((Object) null, (Object) null, (Throwable) null);
                }
                ImsPhone.this.mImsRegistrationUpdateRegistrants.notifyRegistrants(asyncResult);
            }

            @Override // com.android.internal.telephony.imsphone.ImsRegistrationCallbackHelper.ImsRegistrationUpdate
            public void handleImsSubscriberAssociatedUriChanged(Uri[] uriArr) {
                ImsPhone.this.logd("handleImsSubscriberAssociatedUriChanged" + uriArr);
                ImsPhone.this.setCurrentSubscriberUris(uriArr);
                ImsPhone.this.setPhoneNumberForSourceIms(uriArr);
            }
        };
        this.mImsPhoneWrapper = new ImsPhoneWrapper();
        this.mDefaultPhone = phone;
        this.mImsManagerFactory = imsManagerFactory;
        this.mImsPhoneSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        this.mImsStats = new ImsStats(this);
        this.mExternalCallTracker = TelephonyComponentFactory.getInstance().inject(ImsExternalCallTracker.class.getName()).makeImsExternalCallTracker(this);
        this.mImsNrSaModeHandler = TelephonyComponentFactory.getInstance().inject(ImsNrSaModeHandler.class.getName()).makeImsNrSaModeHandler(this);
        ImsPhoneCallTracker makeImsPhoneCallTracker = TelephonyComponentFactory.getInstance().inject(ImsPhoneCallTracker.class.getName()).makeImsPhoneCallTracker(this, featureFlags);
        this.mCT = makeImsPhoneCallTracker;
        makeImsPhoneCallTracker.registerPhoneStateListener(this.mExternalCallTracker);
        this.mExternalCallTracker.setCallPuller(this.mCT);
        this.mSS.setOutOfService(false);
        this.mPhoneId = this.mDefaultPhone.getPhoneId();
        this.mMetrics = TelephonyMetrics.getInstance();
        this.mImsMmTelRegistrationHelper = new ImsRegistrationCallbackHelper(this.mMmTelRegistrationUpdate, context.getMainExecutor());
        PowerManager.WakeLock newWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "ImsPhone");
        this.mWakeLock = newWakeLock;
        newWakeLock.setReferenceCounted(false);
        if (this.mDefaultPhone.getServiceStateTracker() != null && this.mDefaultPhone.getAccessNetworksManager() != null) {
            for (int i : this.mDefaultPhone.getAccessNetworksManager().getAvailableTransports()) {
                this.mDefaultPhone.getServiceStateTracker().registerForDataRegStateOrRatChanged(i, this, 82, null);
            }
        }
        setServiceState(1);
        this.mDefaultPhone.registerForServiceStateChanged(this, 83, null);
        this.mDefaultPhone.registerForVolteSilentRedial(this, 85, null);
        this.mImsPhoneEx = (IOplusImsPhone) OplusTelephonyFactory.getInstance().getFeature(IOplusImsPhone.DEFAULT, this);
    }

    @Override // com.android.internal.telephony.Phone
    public void dispose() {
        logd("dispose");
        this.mPendingMMIs.clear();
        this.mExternalCallTracker.tearDown();
        this.mImsNrSaModeHandler.tearDown();
        this.mCT.unregisterPhoneStateListener(this.mExternalCallTracker);
        this.mCT.unregisterForVoiceCallEnded(this);
        this.mCT.dispose();
        Phone phone = this.mDefaultPhone;
        if (phone != null && phone.getServiceStateTracker() != null) {
            for (int i : this.mDefaultPhone.getAccessNetworksManager().getAvailableTransports()) {
                this.mDefaultPhone.getServiceStateTracker().unregisterForDataRegStateOrRatChanged(i, this);
            }
            this.mDefaultPhone.unregisterForServiceStateChanged(this);
        }
        Phone phone2 = this.mDefaultPhone;
        if (phone2 != null) {
            phone2.unregisterForVolteSilentRedial(this);
        }
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public ServiceState getServiceState() {
        return new ServiceState(this.mSS);
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    @VisibleForTesting
    public void setServiceState(int i) {
        boolean z;
        synchronized (this) {
            z = this.mSS.getState() != i;
            this.mSS.setVoiceRegState(i);
        }
        updateDataServiceState();
        if (z && this.mDefaultPhone.getServiceStateTracker() != null) {
            this.mDefaultPhone.getServiceStateTracker().onImsServiceStateChanged();
        }
        IOplusImsPhone iOplusImsPhone = this.mImsPhoneEx;
        if (iOplusImsPhone != null) {
            iOplusImsPhone.updateIsEmergencyOnly();
        }
    }

    @Override // com.android.internal.telephony.Phone
    public CallTracker getCallTracker() {
        return this.mCT;
    }

    @Override // com.android.internal.telephony.Phone
    public void setVoiceCallForwardingFlag(int i, boolean z, String str) {
        IccRecords iccRecords = this.mDefaultPhone.getIccRecords();
        if (iccRecords != null) {
            setVoiceCallForwardingFlag(iccRecords, i, z, str);
        }
    }

    public ImsExternalCallTracker getExternalCallTracker() {
        return this.mExternalCallTracker;
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public List<? extends ImsPhoneMmiCode> getPendingMmiCodes() {
        return this.mPendingMMIs;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void acceptCall(int i) throws CallStateException {
        this.mCT.acceptCall(i);
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void rejectCall() throws CallStateException {
        this.mCT.rejectCall();
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void switchHoldingAndActive() throws CallStateException {
        throw new UnsupportedOperationException("Use hold() and unhold() instead.");
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public boolean canConference() {
        return this.mCT.canConference();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase
    public boolean canDial() {
        try {
            this.mCT.checkForDialIssues();
            return true;
        } catch (CallStateException unused) {
            return false;
        }
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void conference() {
        this.mCT.conference();
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void clearDisconnected() {
        this.mCT.clearDisconnected();
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public boolean canTransfer() {
        return this.mCT.canTransfer();
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void explicitCallTransfer() throws CallStateException {
        this.mCT.explicitCallTransfer();
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public ImsPhoneCall getForegroundCall() {
        return this.mCT.mForegroundCall;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public ImsPhoneCall getBackgroundCall() {
        return this.mCT.mBackgroundCall;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public ImsPhoneCall getRingingCall() {
        return this.mCT.mRingingCall;
    }

    @Override // com.android.internal.telephony.Phone
    public boolean isImsAvailable() {
        return this.mCT.isImsServiceReady();
    }

    @Override // com.android.internal.telephony.Phone
    public CarrierPrivilegesTracker getCarrierPrivilegesTracker() {
        return this.mDefaultPhone.getCarrierPrivilegesTracker();
    }

    public void holdActiveCall() throws CallStateException {
        this.mCT.holdActiveCall();
    }

    public void holdActiveCallOnly() throws CallStateException {
        this.mCT.holdActiveCallOnly();
    }

    public void unholdHeldCall() throws CallStateException {
        this.mCT.unholdHeldCall();
    }

    public void unholdHeldCall(ImsPhoneConnection imsPhoneConnection) throws CallStateException {
        this.mCT.unholdHeldCall(imsPhoneConnection);
    }

    private boolean handleCallDeflectionIncallSupplementaryService(String str) {
        if (str.length() > 1) {
            return false;
        }
        Call.State state = getRingingCall().getState();
        Call.State state2 = Call.State.IDLE;
        if (state != state2) {
            logd("MmiCode 0: rejectCall");
            try {
                this.mCT.rejectCall();
            } catch (CallStateException e) {
                Rlog.d("ImsPhone", "reject failed", e);
                notifySuppServiceFailed(PhoneInternalInterface.SuppService.REJECT);
            }
        } else if (getBackgroundCall().getState() != state2) {
            logd("MmiCode 0: hangupWaitingOrBackground");
            try {
                this.mCT.hangupAllConnections(getBackgroundCall());
            } catch (CallStateException e2) {
                Rlog.d("ImsPhone", "hangup failed", e2);
                notifySuppServiceFailed(PhoneInternalInterface.SuppService.HANGUP);
            }
        }
        return true;
    }

    private void sendUssdResponse(String str, CharSequence charSequence, int i, ResultReceiver resultReceiver) {
        UssdResponse ussdResponse = new UssdResponse(str, charSequence);
        Bundle bundle = new Bundle();
        bundle.putParcelable("USSD_RESPONSE", ussdResponse);
        resultReceiver.send(i, bundle);
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public boolean handleUssdRequest(String str, ResultReceiver resultReceiver) throws CallStateException {
        if (this.mPendingMMIs.size() > 0) {
            logi("handleUssdRequest: queue full: " + Rlog.pii("ImsPhone", str));
            sendUssdResponse(str, null, -1, resultReceiver);
            return true;
        }
        try {
            dialInternal(str, new ImsDialArgs.Builder().build(), resultReceiver);
        } catch (CallStateException e) {
            if (Phone.CS_FALLBACK.equals(e.getMessage())) {
                throw e;
            }
            Rlog.w("ImsPhone", "Could not execute USSD " + e);
            sendUssdResponse(str, null, -1, resultReceiver);
        } catch (Exception e2) {
            Rlog.w("ImsPhone", "Could not execute USSD " + e2);
            sendUssdResponse(str, null, -1, resultReceiver);
            return false;
        }
        return true;
    }

    private boolean handleCallWaitingIncallSupplementaryService(String str, ImsDialArgs.DeferDial deferDial) throws CallStateException {
        int length = str.length();
        if (length > 2) {
            return false;
        }
        ImsPhoneCall foregroundCall = getForegroundCall();
        try {
            if (length > 1) {
                logd("not support 1X SEND");
                notifySuppServiceFailed(PhoneInternalInterface.SuppService.HANGUP);
            } else {
                Call.State state = foregroundCall.getState();
                Call.State state2 = Call.State.IDLE;
                if (state != state2) {
                    logd("MmiCode 1: hangup foreground");
                    this.mCT.hangup(foregroundCall);
                }
                if (getRingingCall().getState() != state2) {
                    throwExceptionIfDialDeferred(deferDial);
                    this.mCT.acceptCall(0);
                } else if (getBackgroundCall().getState() == Call.State.HOLDING) {
                    throwExceptionIfDialDeferred(deferDial);
                    if (deferDial == ImsDialArgs.DeferDial.DISABLE) {
                        this.mCT.unholdHeldCall(getBackgroundCall().getFirstConnection());
                        return true;
                    }
                    this.mCT.unholdHeldCall();
                }
            }
        } catch (CallStateException e) {
            Rlog.d("ImsPhone", "hangup failed", e);
            if (e.getError() == 100) {
                throw e;
            }
            notifySuppServiceFailed(PhoneInternalInterface.SuppService.HANGUP);
        }
        return true;
    }

    private boolean handleCallHoldIncallSupplementaryService(String str, ImsDialArgs.DeferDial deferDial) throws CallStateException {
        int length = str.length();
        if (length > 2) {
            return false;
        }
        if (length > 1) {
            logd("separate not supported");
            notifySuppServiceFailed(PhoneInternalInterface.SuppService.SEPARATE);
        } else {
            try {
                Call.State state = getRingingCall().getState();
                Call.State state2 = Call.State.IDLE;
                if (state != state2) {
                    logd("MmiCode 2: accept ringing call");
                    throwExceptionIfDialDeferred(deferDial);
                    if (this.mFeatureFlags.answerAudioOnlyWhenAnsweringViaMmiCode()) {
                        this.mCT.acceptCall(0);
                    } else {
                        this.mCT.acceptCall(0);
                    }
                } else if (getBackgroundCall().getState() == Call.State.HOLDING) {
                    if (getForegroundCall().getState() != state2) {
                        logd("MmiCode 2: switch holding and active");
                        this.mCT.holdActiveCall();
                    } else {
                        logd("MmiCode 2: unhold held call");
                        throwExceptionIfDialDeferred(deferDial);
                        if (deferDial == ImsDialArgs.DeferDial.DISABLE) {
                            this.mCT.unholdHeldCall(getBackgroundCall().getFirstConnection());
                            return true;
                        }
                        this.mCT.unholdHeldCall();
                    }
                } else if (getForegroundCall().getState() != state2) {
                    logd("MmiCode 2: hold active call");
                    this.mCT.holdActiveCall();
                }
            } catch (CallStateException e) {
                Rlog.d("ImsPhone", "switch failed", e);
                if (e.getError() == 100) {
                    throw e;
                }
                notifySuppServiceFailed(PhoneInternalInterface.SuppService.SWITCH);
            }
        }
        return true;
    }

    private boolean handleMultipartyIncallSupplementaryService(String str) {
        if (str.length() > 1) {
            return false;
        }
        if (!getForegroundCall().getState().isAlive()) {
            return true;
        }
        logd("MmiCode 3: merge calls");
        conference();
        return true;
    }

    private boolean handleEctIncallSupplementaryService(String str) {
        if (str.length() != 1) {
            return false;
        }
        if (!getForegroundCall().getState().isAlive()) {
            return true;
        }
        logd("MmiCode 4: explicit call transfer");
        try {
            explicitCallTransfer();
        } catch (CallStateException e) {
            Rlog.d("ImsPhone", "explicit call transfer failed", e);
            notifySuppServiceFailed(PhoneInternalInterface.SuppService.TRANSFER);
        }
        return true;
    }

    private boolean handleCcbsIncallSupplementaryService(String str) {
        if (str.length() > 1) {
            return false;
        }
        logi("MmiCode 5: CCBS not supported!");
        notifySuppServiceFailed(PhoneInternalInterface.SuppService.UNKNOWN);
        return true;
    }

    public void notifySuppSvcNotification(SuppServiceNotification suppServiceNotification) {
        logd("notifySuppSvcNotification: suppSvc = " + suppServiceNotification);
        this.mSsnRegistrants.notifyRegistrants(new AsyncResult((Object) null, suppServiceNotification, (Throwable) null));
    }

    private boolean handleInCallMmiCommandsInternal(String str, ImsDialArgs.DeferDial deferDial) throws CallStateException {
        if (!isInCall() || TextUtils.isEmpty(str)) {
            return false;
        }
        if (this.mImsPhoneEx.handle1xInCallMmiCode(str, getForegroundCall())) {
            return true;
        }
        switch (str.charAt(0)) {
            case '0':
                return handleCallDeflectionIncallSupplementaryService(str);
            case '1':
                return handleCallWaitingIncallSupplementaryService(str, deferDial);
            case '2':
                return handleCallHoldIncallSupplementaryService(str, deferDial);
            case '3':
                return handleMultipartyIncallSupplementaryService(str);
            case '4':
                return handleEctIncallSupplementaryService(str);
            case '5':
                return handleCcbsIncallSupplementaryService(str);
            default:
                return false;
        }
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public boolean handleInCallMmiCommands(String str) {
        try {
            return handleInCallMmiCommandsInternal(str, ImsDialArgs.DeferDial.INVALID);
        } catch (CallStateException unused) {
            this.loge("Failed to process MMI.");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isInCall() {
        return getForegroundCall().getState().isAlive() || getBackgroundCall().getState().isAlive() || getRingingCall().getState().isAlive();
    }

    @Override // com.android.internal.telephony.Phone
    public boolean isInImsEcm() {
        return EcbmHandler.getInstance().isInImsEcm();
    }

    @Override // com.android.internal.telephony.Phone
    public boolean isInEcm() {
        return this.mDefaultPhone.isInEcm();
    }

    @Override // com.android.internal.telephony.Phone
    public void setIsInEcm(boolean z) {
        this.mIsInImsEcm = z;
        this.mDefaultPhone.setIsInEcm(z);
    }

    public void notifyNewRingingConnection(com.android.internal.telephony.Connection connection) {
        this.mDefaultPhone.notifyNewRingingConnectionP(connection);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void notifyUnknownConnection(com.android.internal.telephony.Connection connection) {
        this.mDefaultPhone.notifyUnknownConnectionP(connection);
    }

    @Override // com.android.internal.telephony.Phone
    public void notifyForVideoCapabilityChanged(boolean z) {
        this.mIsVideoCapable = z;
        this.mDefaultPhone.notifyForVideoCapabilityChanged(z);
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void setRadioPower(boolean z, boolean z2, boolean z3, boolean z4) {
        this.mDefaultPhone.setRadioPower(z, z2, z3, z4);
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public com.android.internal.telephony.Connection startConference(String[] strArr, PhoneInternalInterface.DialArgs dialArgs) throws CallStateException {
        return this.mCT.startConference(strArr, ImsDialArgs.Builder.from(dialArgs).build());
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public com.android.internal.telephony.Connection dial(String str, PhoneInternalInterface.DialArgs dialArgs, Consumer<Phone> consumer) throws CallStateException {
        consumer.accept(this);
        return dialInternal(str, dialArgs, null);
    }

    private com.android.internal.telephony.Connection dialInternal(String str, PhoneInternalInterface.DialArgs dialArgs, ResultReceiver resultReceiver) throws CallStateException {
        OplusTelephonyFactory.getInstance();
        if (((IOplusGsmCdmaPhone) OplusTelephonyFactory.getFeatureFromCache(this.mPhoneId, IOplusGsmCdmaPhone.DEFAULT)).handleCalloutControl(str)) {
            return null;
        }
        this.mLastDialString = str;
        boolean isUriNumber = PhoneNumberUtils.isUriNumber(str);
        String stripSeparators = !isUriNumber ? PhoneNumberUtils.stripSeparators(str) : str;
        ImsDialArgs.Builder from = ImsDialArgs.Builder.from(dialArgs);
        from.setClirMode(this.mCT.getClirMode());
        ImsDialArgs build = from.build();
        if (handleInCallMmiCommandsInternal(stripSeparators, build.deferDial)) {
            this.mImsPhoneEx.broadcastMoMtFailureEvent(this.mPhoneId, "MoFailureEvent", FROM_DESC + "dialInternal," + OemConstant.MO_FAIL_IS_INCALL_MMI);
            return null;
        }
        if (this.mDefaultPhone.getPhoneType() == 2) {
            return this.mCT.dial(str, build);
        }
        ImsPhoneMmiCode newFromDialString = !isUriNumber ? ImsPhoneMmiCode.newFromDialString(PhoneNumberUtils.extractNetworkPortionAlt(stripSeparators), this, resultReceiver) : null;
        UserHandle of = UserHandle.of(ActivityManager.getCurrentUser());
        logd("dialInternal: dialing w/ mmi '" + newFromDialString + "'...");
        if (newFromDialString == null) {
            return this.mCT.dial(str, build);
        }
        if (newFromDialString.isTemporaryModeCLIR()) {
            from.setClirMode(newFromDialString.getCLIRMode());
            this.mImsPhoneEx.broadcastMoMtFailureEvent(this.mPhoneId, "MoFailureEvent", FROM_DESC + "dialInternal," + OemConstant.MO_FAIL_IS_TEMP_CLIR);
            return this.mCT.dial(newFromDialString.getDialingNumber(), from.build());
        }
        if (!of.isSystem()) {
            loge("dialInternal: Supplementary service not allowed in non-primary mode");
            this.mImsPhoneEx.broadcastMoMtFailureEvent(this.mPhoneId, "MoFailureEvent", FROM_DESC + "dialInternal," + OemConstant.MO_FAIL_SS_NOT_ALLOWED_NONPRIMARY_MODE);
            throw new CallStateException("Supplementary service is not allowed for non-primary user");
        }
        if (!newFromDialString.isSupportedOverImsPhone()) {
            logi("dialInternal: USSD not supported by IMS; fallback to CS.");
            this.mImsPhoneEx.broadcastMoMtFailureEvent(this.mPhoneId, "MoFailureEvent", FROM_DESC + "dialInternal," + OemConstant.MO_FAIL_USSD_NOT_SUPPOERTED_BY_IMS);
            throw new CallStateException(Phone.CS_FALLBACK);
        }
        this.mPendingMMIs.add(newFromDialString);
        this.mMmiRegistrants.notifyRegistrants(new AsyncResult((Object) null, newFromDialString, (Throwable) null));
        try {
            newFromDialString.processCode();
        } catch (CallStateException e) {
            if (Phone.CS_FALLBACK.equals(e.getMessage())) {
                logi("dialInternal: fallback to GSM required.");
                this.mPendingMMIs.remove(newFromDialString);
                this.mImsPhoneEx.broadcastMoMtFailureEvent(this.mPhoneId, "MoFailureEvent", FROM_DESC + "dialInternal," + OemConstant.MO_FAIL_MMI_IMS_CS_FALLBACK);
                throw e;
            }
        }
        return null;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void sendDtmf(char c) {
        if (!PhoneNumberUtils.is12Key(c)) {
            loge("sendDtmf called with invalid character '" + c + "'");
            return;
        }
        if (this.mCT.getState() == PhoneConstants.State.OFFHOOK) {
            this.mCT.sendDtmf(c, null);
        }
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void startDtmf(char c) {
        if (!PhoneNumberUtils.is12Key(c) && (c < 'A' || c > 'D')) {
            loge("startDtmf called with invalid character '" + c + "'");
            return;
        }
        this.mCT.startDtmf(c);
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void stopDtmf() {
        this.mCT.stopDtmf();
    }

    public void notifyIncomingRing() {
        logd("notifyIncomingRing");
        sendMessage(obtainMessage(14, new AsyncResult((Object) null, (Object) null, (Throwable) null)));
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void setMute(boolean z) {
        this.mCT.setMute(z);
    }

    @Override // com.android.internal.telephony.Phone
    public void setTTYMode(int i, Message message) {
        this.mCT.setTtyMode(i);
    }

    @Override // com.android.internal.telephony.Phone
    public void setUiTTYMode(int i, Message message) {
        this.mCT.setUiTTYMode(i, message);
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public boolean getMute() {
        return this.mCT.getMute();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public PhoneConstants.State getState() {
        return this.mCT.getState();
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public void getOutgoingCallerIdDisplay(Message message) {
        logd("getCLIR");
        try {
            this.mCT.getUtInterface().queryCLIR(obtainMessage(81, new SS(message)));
        } catch (ImsException e) {
            sendErrorResponse(message, e);
        }
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public void setOutgoingCallerIdDisplay(int i, Message message) {
        logd("setCLIR action= " + i);
        try {
            this.mCT.getUtInterface().updateCLIR(i, obtainMessage(80, new SS(i, message)));
        } catch (ImsException e) {
            sendErrorResponse(message, e);
        }
    }

    @Override // com.android.internal.telephony.Phone
    public void queryCLIP(Message message) {
        Message obtainMessage = obtainMessage(86, new SS(message));
        try {
            Rlog.d("ImsPhone", "ut.queryCLIP");
            this.mCT.getUtInterface().queryCLIP(obtainMessage);
        } catch (ImsException e) {
            sendErrorResponse(message, e);
        }
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void getCallForwardingOption(int i, Message message) {
        getCallForwardingOption(i, 1, message);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone, com.android.internal.telephony.PhoneInternalInterface
    public void getCallForwardingOption(int i, int i2, Message message) {
        Rlog.d("ImsPhone", "getCallForwardingOption reason=" + i + "serviceclass =" + i2);
        if (!isValidCommandInterfaceCFReason(i)) {
            if (message != null) {
                sendErrorResponse(message);
                return;
            }
            return;
        }
        Rlog.d("ImsPhone", "requesting call forwarding query.");
        Message obtainMessage = obtainMessage(13, new SS(i, i2, message));
        try {
            ImsUtInterface utInterface = this.mCT.getUtInterface();
            if (OplusTelephonyUtils.isQcomPlatform()) {
                utInterface.queryCallForward(getConditionFromCFReason(i), (String) null, this.mImsPhoneEx.setCallForwardingServiceClass(i2), obtainMessage);
            } else {
                utInterface.queryCallForward(getConditionFromCFReason(i), (String) null, obtainMessage);
            }
        } catch (ImsException e) {
            sendErrorResponse(message, e);
        }
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public void setCallForwardingOption(int i, int i2, String str, int i3, Message message) {
        setCallForwardingOption(i, i2, str, 1, i3, message);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone, com.android.internal.telephony.PhoneInternalInterface
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void setCallForwardingOption(int i, int i2, String str, int i3, int i4, Message message) {
        logd("setCallForwardingOption action=" + i + ", reason=" + i2 + " serviceClass=" + i3);
        if (!isValidCommandInterfaceCFAction(i) || !isValidCommandInterfaceCFReason(i2)) {
            if (message != null) {
                sendErrorResponse(message);
            }
        } else {
            try {
                this.mCT.getUtInterface().updateCallForward(getActionFromCFAction(i), getConditionFromCFReason(i2), str, i3, this.mImsPhoneEx.setCallForwardingTimer(getDefaultPhone(), i2, i4), obtainMessage(12, new SS(i, i2, str, i3, i4, message)));
            } catch (ImsException e) {
                sendErrorResponse(message, e);
            }
        }
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void getCallWaiting(Message message) {
        logd("getCallWaiting");
        try {
            this.mCT.getUtInterface().queryCallWaiting(obtainMessage(79, new SS(message)));
        } catch (ImsException e) {
            sendErrorResponse(message, e);
        }
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void setCallWaiting(boolean z, Message message) {
        PersistableBundle configForSubId = ((CarrierConfigManager) getContext().getSystemService("carrier_config")).getConfigForSubId(getSubId());
        setCallWaiting(z, configForSubId != null ? configForSubId.getInt("call_waiting_service_class_int", 1) : 1, message);
    }

    @Override // com.android.internal.telephony.Phone
    public void setCallWaiting(boolean z, int i, Message message) {
        logd("setCallWaiting enable=" + z);
        try {
            this.mCT.getUtInterface().updateCallWaiting(z, i, obtainMessage(78, new SS(z, i, message)));
        } catch (ImsException e) {
            sendErrorResponse(message, e);
        }
    }

    private int getCBTypeFromFacility(String str) {
        if (CommandsInterface.CB_FACILITY_BAOC.equals(str)) {
            return 2;
        }
        if (CommandsInterface.CB_FACILITY_BAOIC.equals(str)) {
            return 3;
        }
        if (CommandsInterface.CB_FACILITY_BAOICxH.equals(str)) {
            return 4;
        }
        if (CommandsInterface.CB_FACILITY_BAIC.equals(str)) {
            return 1;
        }
        if (CommandsInterface.CB_FACILITY_BAICr.equals(str)) {
            return 5;
        }
        if (CommandsInterface.CB_FACILITY_BA_ALL.equals(str)) {
            return 7;
        }
        if (CommandsInterface.CB_FACILITY_BA_MO.equals(str)) {
            return 8;
        }
        if (CommandsInterface.CB_FACILITY_BA_MT.equals(str)) {
            return 9;
        }
        return (CommandsInterface.CB_FACILITY_BIC_ACR.equals(str) || CommandsInterface.CB_FACILITY_BA_ACR.equals(str)) ? 6 : 0;
    }

    public void getCallBarring(String str, Message message) {
        getCallBarring(str, message, 1);
    }

    public void getCallBarring(String str, Message message, int i) {
        getCallBarring(str, PhoneConfigurationManager.SSSS, message, i);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public void getCallBarring(String str, String str2, Message message, int i) {
        logd("getCallBarring facility=" + str + ", serviceClass = " + i);
        try {
            this.mCT.getUtInterface().queryCallBarring(getCBTypeFromFacility(str), obtainMessage(77, new SS(str, str2, i, message)), i);
        } catch (ImsException e) {
            sendErrorResponse(message, e);
        }
    }

    public void setCallBarring(String str, boolean z, String str2, Message message) {
        setCallBarring(str, z, str2, message, 1);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public void setCallBarring(String str, boolean z, String str2, Message message, int i) {
        logd("setCallBarring facility=" + str + ", lockState=" + z + ", serviceClass = " + i);
        try {
            this.mCT.getUtInterface().updateCallBarring(getCBTypeFromFacility(str), z ? 1 : 0, obtainMessage(76, new SS(str, z, str2, i, message)), (String[]) null, i, str2);
        } catch (ImsException e) {
            sendErrorResponse(message, e);
        }
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public void sendUssdResponse(String str) {
        logd("sendUssdResponse");
        ImsPhoneMmiCode newFromUssdUserInput = ImsPhoneMmiCode.newFromUssdUserInput(str, this);
        this.mPendingMMIs.add(newFromUssdUserInput);
        this.mMmiRegistrants.notifyRegistrants(new AsyncResult((Object) null, newFromUssdUserInput, (Throwable) null));
        newFromUssdUserInput.sendUssd(str);
    }

    public void sendUSSD(String str, Message message) {
        Rlog.d("ImsPhone", "sendUssd ussdString = " + str);
        this.mLastDialString = str;
        this.mCT.sendUSSD(str, message);
    }

    @Override // com.android.internal.telephony.Phone
    public void cancelUSSD(Message message) {
        this.mCT.cancelUSSD(message);
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private void sendErrorResponse(Message message) {
        logd("sendErrorResponse");
        if (message != null) {
            AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.GENERIC_FAILURE));
            message.sendToTarget();
        }
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    @VisibleForTesting
    public void sendErrorResponse(Message message, Throwable th) {
        logd("sendErrorResponse");
        if (message != null) {
            AsyncResult.forMessage(message, (Object) null, getCommandException(th));
            message.sendToTarget();
        }
    }

    private CommandException getCommandException(int i, String str) {
        logd("getCommandException code= " + i + ", errorString= " + str);
        CommandException.Error error = CommandException.Error.GENERIC_FAILURE;
        if (i != 241) {
            switch (i) {
                case 801:
                case 803:
                    error = CommandException.Error.REQUEST_NOT_SUPPORTED;
                    break;
                case 802:
                    error = CommandException.Error.RADIO_NOT_AVAILABLE;
                    break;
                default:
                    switch (i) {
                        case 821:
                            error = CommandException.Error.PASSWORD_INCORRECT;
                            break;
                        case 822:
                            error = CommandException.Error.SS_MODIFIED_TO_DIAL;
                            break;
                        case 823:
                            error = CommandException.Error.SS_MODIFIED_TO_USSD;
                            break;
                        case 824:
                            error = CommandException.Error.SS_MODIFIED_TO_SS;
                            break;
                        case 825:
                            error = CommandException.Error.SS_MODIFIED_TO_DIAL_VIDEO;
                            break;
                    }
            }
        } else {
            error = CommandException.Error.FDN_CHECK_FAILURE;
        }
        return new CommandException(error, str);
    }

    private CommandException getCommandException(Throwable th) {
        if (th instanceof ImsException) {
            return getCommandException(((ImsException) th).getCode(), th.getMessage());
        }
        logd("getCommandException generic failure");
        return new CommandException(CommandException.Error.GENERIC_FAILURE);
    }

    private void onNetworkInitiatedUssd(ImsPhoneMmiCode imsPhoneMmiCode) {
        logd("onNetworkInitiatedUssd");
        this.mMmiCompleteRegistrants.notifyRegistrants(new AsyncResult((Object) null, imsPhoneMmiCode, (Throwable) null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onIncomingUSSD(int i, String str) {
        ImsPhoneMmiCode imsPhoneMmiCode;
        logd("onIncomingUSSD ussdMode=" + i);
        int i2 = 0;
        boolean z = i == 1;
        boolean z2 = (i == 0 || i == 1) ? false : true;
        int size = this.mPendingMMIs.size();
        while (true) {
            if (i2 >= size) {
                imsPhoneMmiCode = null;
                break;
            } else {
                if (this.mPendingMMIs.get(i2).isPendingUSSD()) {
                    imsPhoneMmiCode = this.mPendingMMIs.get(i2);
                    break;
                }
                i2++;
            }
        }
        if (imsPhoneMmiCode != null) {
            if (z2) {
                imsPhoneMmiCode.onUssdFinishedError();
                return;
            } else {
                imsPhoneMmiCode.onUssdFinished(str, z);
                return;
            }
        }
        if (!z2 && !TextUtils.isEmpty(str)) {
            onNetworkInitiatedUssd(ImsPhoneMmiCode.newNetworkInitiatedUssd(str, z, this));
        } else if (z2) {
            ImsPhoneMmiCode.newNetworkInitiatedUssd(str, true, this).onUssdFinishedError();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onUssdComplete(ImsPhoneMmiCode imsPhoneMmiCode, @NonNull CommandException commandException) {
        if (commandException.getCommandError() == CommandException.Error.NO_NETWORK_FOUND && this.mPendingMMIs.contains(imsPhoneMmiCode)) {
            logi("onUssdComplete: migrating USSD from IMS to CS");
            try {
                this.mDefaultPhone.migrateUssdFrom(this, imsPhoneMmiCode.getDialString(), imsPhoneMmiCode.getUssdCallbackReceiver());
                this.mPendingMMIs.remove(imsPhoneMmiCode);
                return;
            } catch (UnsupportedOperationException unused) {
            }
        }
        onMMIDone(imsPhoneMmiCode);
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void onMMIDone(ImsPhoneMmiCode imsPhoneMmiCode) {
        logd("onMMIDone: mmi=" + imsPhoneMmiCode);
        if (this.mPendingMMIs.remove(imsPhoneMmiCode) || imsPhoneMmiCode.isUssdRequest() || imsPhoneMmiCode.isSsInfo()) {
            ResultReceiver ussdCallbackReceiver = imsPhoneMmiCode.getUssdCallbackReceiver();
            if (ussdCallbackReceiver != null) {
                sendUssdResponse(imsPhoneMmiCode.getDialString(), imsPhoneMmiCode.getMessage(), imsPhoneMmiCode.getState() == MmiCode.State.COMPLETE ? 100 : -1, ussdCallbackReceiver);
            } else {
                logv("onMMIDone: notifyRegistrants");
                this.mMmiCompleteRegistrants.notifyRegistrants(new AsyncResult((Object) null, imsPhoneMmiCode, (Throwable) null));
            }
        }
    }

    @Override // com.android.internal.telephony.Phone
    public ArrayList<com.android.internal.telephony.Connection> getHandoverConnection() {
        ArrayList<com.android.internal.telephony.Connection> arrayList = new ArrayList<>();
        arrayList.addAll(getForegroundCall().getConnections());
        arrayList.addAll(getBackgroundCall().getConnections());
        arrayList.addAll(getRingingCall().getConnections());
        if (arrayList.size() > 0) {
            return arrayList;
        }
        return null;
    }

    @Override // com.android.internal.telephony.Phone
    public void notifySrvccState(int i) {
        this.mCT.notifySrvccState(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void initiateSilentRedial() {
        initiateSilentRedial(false, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void initiateSilentRedial(final boolean z, final int i) {
        final AsyncResult asyncResult = new AsyncResult((Object) null, new Phone.SilentRedialParam(this.mLastDialString, CallFailCause.LOCAL_CALL_CS_RETRY_REQUIRED, new PhoneInternalInterface.DialArgs.Builder().setIsEmergency(z).setEccCategory(i).build()), (Throwable) null);
        this.mContext.getMainExecutor().execute(new Runnable() { // from class: com.android.internal.telephony.imsphone.ImsPhone$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                ImsPhone.this.lambda$initiateSilentRedial$0(z, i, asyncResult);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initiateSilentRedial$0(boolean z, int i, AsyncResult asyncResult) {
        logd("initiateSilentRedial: notifying registrants, isEmergency=" + z + ", eccCategory=" + i);
        this.mSilentRedialRegistrants.notifyRegistrants(asyncResult);
    }

    public void registerForImsRegistrationChanges(Handler handler, int i, Object obj) {
        this.mImsRegistrationUpdateRegistrants.addUnique(handler, i, obj);
    }

    public void unregisterForImsRegistrationChanges(Handler handler) {
        this.mImsRegistrationUpdateRegistrants.remove(handler);
    }

    @Override // com.android.internal.telephony.Phone
    public void registerForSilentRedial(Handler handler, int i, Object obj) {
        this.mSilentRedialRegistrants.addUnique(handler, i, obj);
    }

    @Override // com.android.internal.telephony.Phone
    public void unregisterForSilentRedial(Handler handler) {
        this.mSilentRedialRegistrants.remove(handler);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public void registerForSuppServiceNotification(Handler handler, int i, Object obj) {
        this.mSsnRegistrants.addUnique(handler, i, obj);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.PhoneInternalInterface
    public void unregisterForSuppServiceNotification(Handler handler) {
        this.mSsnRegistrants.remove(handler);
    }

    @Override // com.android.internal.telephony.Phone
    public int getSubId() {
        return this.mDefaultPhone.getSubId();
    }

    @Override // com.android.internal.telephony.Phone
    public int getPhoneId() {
        return this.mDefaultPhone.getPhoneId();
    }

    private CallForwardInfo getCallForwardInfo(ImsCallForwardInfo imsCallForwardInfo) {
        CallForwardInfo callForwardInfo = new CallForwardInfo();
        callForwardInfo.status = imsCallForwardInfo.getStatus();
        callForwardInfo.reason = getCFReasonFromCondition(imsCallForwardInfo.getCondition());
        callForwardInfo.toa = imsCallForwardInfo.getToA();
        callForwardInfo.number = imsCallForwardInfo.getNumber();
        callForwardInfo.timeSeconds = imsCallForwardInfo.getTimeSeconds();
        callForwardInfo.serviceClass = imsCallForwardInfo.getServiceClass();
        return callForwardInfo;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public String getLine1Number() {
        return this.mDefaultPhone.getLine1Number();
    }

    @Override // com.android.internal.telephony.Phone
    public String getSubscriberUriNumber() {
        String extractPhoneNumber;
        Uri[] uriArr = this.mCurrentSubscriberUris;
        if (uriArr == null || uriArr.length == 0) {
            logd("mCurrentSubscriberUris is null");
            return null;
        }
        for (Uri uri : uriArr) {
            if (uri != null && (extractPhoneNumber = extractPhoneNumber(uri)) != null) {
                return extractPhoneNumber;
            }
        }
        return null;
    }

    private String extractPhoneNumber(Uri uri) {
        String schemeSpecificPart = uri.getSchemeSpecificPart();
        if (schemeSpecificPart == null) {
            return null;
        }
        String[] split = schemeSpecificPart.split("[@;:]");
        if (split.length == 0) {
            logi("extractPhoneNumber(N) : no number in uri");
            return null;
        }
        return split[0];
    }

    public CallForwardInfo[] handleCfQueryResult(ImsCallForwardInfo[] imsCallForwardInfoArr) {
        ImsCallForwardInfo imsCallForwardInfo;
        int i;
        IOplusPhone iOplusPhone = (IOplusPhone) OplusTelephonyFactory.getFeatureFromCache(this.mPhoneId, IOplusPhone.DEFAULT);
        CallForwardInfo[] callForwardInfoArr = (imsCallForwardInfoArr == null || imsCallForwardInfoArr.length == 0) ? null : new CallForwardInfo[imsCallForwardInfoArr.length];
        if (imsCallForwardInfoArr == null || imsCallForwardInfoArr.length == 0) {
            setVoiceCallForwardingFlag(getIccRecords(), 1, false, null);
            iOplusPhone.setVideoCallForwardingFlag(false);
        } else {
            CarrierConfigManager carrierConfigManager = (CarrierConfigManager) getContext().getSystemService("carrier_config");
            PersistableBundle configForSubId = carrierConfigManager != null ? carrierConfigManager.getConfigForSubId(getSubId()) : null;
            boolean z = configForSubId != null ? configForSubId.getBoolean("config_oplus_show_video_call_forward") : false;
            int length = imsCallForwardInfoArr.length;
            boolean z2 = false;
            for (int i2 = 0; i2 < length; i2++) {
                if (imsCallForwardInfoArr[i2].getCondition() == 0) {
                    if (Build.isMtkPlatform()) {
                        ImsCallForwardInfo imsCallForwardInfo2 = imsCallForwardInfoArr[i2];
                        int i3 = imsCallForwardInfo2.mServiceClass;
                        if ((i3 & 512) != 0 || (i3 & 16) != 0 || (i3 & 32) != 0) {
                            if (!z2) {
                                if (imsCallForwardInfo2.getStatus() == 1) {
                                    iOplusPhone.setVideoCallForwardingFlag(true);
                                    z2 = true;
                                } else {
                                    iOplusPhone.setVideoCallForwardingFlag(false);
                                }
                            }
                            ImsCallForwardInfo imsCallForwardInfo3 = imsCallForwardInfoArr[i2];
                            int i4 = imsCallForwardInfo3.mServiceClass;
                            if (((i4 & 16) != 0 || (i4 & 32) != 0) && imsCallForwardInfo3.getStatus() == 1 && z) {
                                imsCallForwardInfoArr[i2].mServiceClass |= 512;
                            }
                            notifyCallForwardingIndicator();
                        }
                    }
                    if (Build.isQcomPlatform() && ((i = (imsCallForwardInfo = imsCallForwardInfoArr[i2]).mServiceClass) == 80 || i == 16)) {
                        iOplusPhone.setVideoCallForwardingFlag(imsCallForwardInfo.getStatus() == 1);
                    } else if ((imsCallForwardInfoArr[i2].mServiceClass & 1) != 0) {
                        setVoiceCallForwardingFlag(getIccRecords(), 1, imsCallForwardInfoArr[i2].getStatus() == 1, imsCallForwardInfoArr[i2].getNumber());
                    }
                    notifyCallForwardingIndicator();
                } else if (Build.isMtkPlatform()) {
                    ImsCallForwardInfo imsCallForwardInfo4 = imsCallForwardInfoArr[i2];
                    int i5 = imsCallForwardInfo4.mServiceClass;
                    if (((i5 & 16) != 0 || (i5 & 32) != 0) && imsCallForwardInfo4.getStatus() == 1 && z) {
                        imsCallForwardInfoArr[i2].mServiceClass |= 512;
                    }
                }
                callForwardInfoArr[i2] = getCallForwardInfo(imsCallForwardInfoArr[i2]);
            }
        }
        return callForwardInfoArr;
    }

    private int[] handleCbQueryResult(ImsSsInfo[] imsSsInfoArr) {
        int[] iArr = {0};
        if ((imsSsInfoArr[0].getStatus() & 1) == 1) {
            iArr[0] = 1;
        }
        if ((imsSsInfoArr[0].getStatus() & 512) == 512) {
            iArr[0] = iArr[0] | 512;
        }
        return iArr;
    }

    private int[] handleCwQueryResult(ImsSsInfo[] imsSsInfoArr) {
        int[] iArr = {0};
        if (imsSsInfoArr[0].getStatus() == 1) {
            iArr[0] = 1;
            iArr[1] = 1;
        }
        return iArr;
    }

    private void sendResponse(Message message, Object obj, Throwable th) {
        if (message != null) {
            AsyncResult.forMessage(message, obj, th != null ? getCommandException(th) : null);
            message.sendToTarget();
        }
    }

    private void updateDataServiceState() {
        if (this.mSS == null || this.mDefaultPhone.getServiceStateTracker() == null || this.mDefaultPhone.getServiceStateTracker().mSS == null) {
            return;
        }
        ServiceState serviceState = this.mDefaultPhone.getServiceStateTracker().mSS;
        this.mSS.setDataRegState(serviceState.getDataRegistrationState());
        Iterator it = serviceState.getNetworkRegistrationInfoListForDomain(2).iterator();
        while (it.hasNext()) {
            this.mSS.addNetworkRegistrationInfo((NetworkRegistrationInfo) it.next());
        }
        this.mSS.setIwlanPreferred(serviceState.isIwlanPreferred());
        logd("updateDataServiceState: defSs = " + serviceState + " imsSs = " + this.mSS);
    }

    boolean isCsRetryException(Throwable th) {
        return th != null && (th instanceof ImsException) && ((ImsException) th).getCode() == 146;
    }

    private Bundle setCsfbBundle(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(Phone.CS_FALLBACK_SS, z);
        return bundle;
    }

    private void sendResponseOrRetryOnCsfbSs(SS ss, int i, Throwable th, Object obj) {
        if (!isCsRetryException(th)) {
            sendResponse(ss.mOnComplete, obj, th);
            return;
        }
        Rlog.d("ImsPhone", "Try CSFB: " + i);
        ss.mOnComplete.setData(setCsfbBundle(true));
        if (i == 12) {
            this.mDefaultPhone.setCallForwardingOption(ss.mCfAction, ss.mCfReason, ss.mDialingNumber, ss.mServiceClass, ss.mTimerSeconds, ss.mOnComplete);
            return;
        }
        if (i == 13) {
            this.mDefaultPhone.getCallForwardingOption(ss.mCfReason, ss.mServiceClass, ss.mOnComplete);
            return;
        }
        if (i != 86) {
            switch (i) {
                case RadioNVItems.RIL_NV_LTE_SCAN_PRIORITY_41 /* 76 */:
                    this.mDefaultPhone.setCallBarring(ss.mFacility, ss.mLockState, ss.mPassword, ss.mOnComplete, ss.mServiceClass);
                    return;
                case RadioNVItems.RIL_NV_LTE_HIDDEN_BAND_PRIORITY_25 /* 77 */:
                    this.mDefaultPhone.getCallBarring(ss.mFacility, ss.mPassword, ss.mOnComplete, ss.mServiceClass);
                    return;
                case RadioNVItems.RIL_NV_LTE_HIDDEN_BAND_PRIORITY_26 /* 78 */:
                    this.mDefaultPhone.setCallWaiting(ss.mEnable, ss.mServiceClass, ss.mOnComplete);
                    return;
                case 79:
                    this.mDefaultPhone.getCallWaiting(ss.mOnComplete);
                    return;
                case RadioNVItems.RIL_NV_LTE_NEXT_SCAN /* 80 */:
                    this.mDefaultPhone.setOutgoingCallerIdDisplay(ss.mClirMode, ss.mOnComplete);
                    return;
                case 81:
                    this.mDefaultPhone.getOutgoingCallerIdDisplay(ss.mOnComplete);
                    return;
                default:
                    return;
            }
        }
        this.mDefaultPhone.queryCLIP(ss.mOnComplete);
    }

    @Override // com.android.internal.telephony.Phone, android.os.Handler
    public void handleMessage(Message message) {
        SS ss;
        int i;
        Object obj;
        AsyncResult asyncResult = (AsyncResult) message.obj;
        if (asyncResult != null) {
            Object obj2 = asyncResult.userObj;
            if (obj2 instanceof SS) {
                ss = (SS) obj2;
                logd("handleMessage what=" + message.what);
                i = message.what;
                if ((i != 12 || i == 13 || i == 78 || i == 79) && this.mImsPhoneEx.trySsCdmaCsPreferred(message)) {
                    sendResponseOrRetryOnCsfbSs(ss, message.what, new ImsException("Preferred CDMA dialing method", 146), null);
                }
                int i2 = message.what;
                if (i2 == 12) {
                    if (asyncResult.exception == null && ss != null && ss.mCfReason == 0 && !this.mImsPhoneEx.isVideoCallForwarding(ss.mServiceClass, isCfEnable(ss.mCfAction))) {
                        setVoiceCallForwardingFlag(getIccRecords(), 1, isCfEnable(ss.mCfAction), ss.mDialingNumber);
                    }
                    if (ss != null) {
                        sendResponseOrRetryOnCsfbSs(ss, message.what, asyncResult.exception, null);
                        return;
                    }
                    return;
                }
                if (i2 == 13) {
                    r2 = asyncResult.exception == null ? handleCfQueryResult((ImsCallForwardInfo[]) asyncResult.result) : null;
                    if (ss != null) {
                        sendResponseOrRetryOnCsfbSs(ss, message.what, asyncResult.exception, r2);
                        return;
                    }
                    return;
                }
                switch (i2) {
                    case RadioNVItems.RIL_NV_LTE_SCAN_PRIORITY_41 /* 76 */:
                    case RadioNVItems.RIL_NV_LTE_HIDDEN_BAND_PRIORITY_26 /* 78 */:
                        break;
                    case RadioNVItems.RIL_NV_LTE_HIDDEN_BAND_PRIORITY_25 /* 77 */:
                    case 79:
                        if (asyncResult.exception == null) {
                            if (i2 == 77) {
                                r2 = handleCbQueryResult((ImsSsInfo[]) asyncResult.result);
                            } else if (i2 == 79) {
                                r2 = handleCwQueryResult((ImsSsInfo[]) asyncResult.result);
                            }
                        }
                        if (ss != null) {
                            sendResponseOrRetryOnCsfbSs(ss, message.what, asyncResult.exception, r2);
                            return;
                        }
                        return;
                    case RadioNVItems.RIL_NV_LTE_NEXT_SCAN /* 80 */:
                        if (asyncResult.exception == null && ss != null) {
                            saveClirSetting(ss.mClirMode);
                            break;
                        }
                        break;
                    case 81:
                        ImsSsInfo imsSsInfo = (ImsSsInfo) asyncResult.result;
                        r2 = imsSsInfo != null ? imsSsInfo.getCompatArray(8) : null;
                        if (ss != null) {
                            sendResponseOrRetryOnCsfbSs(ss, message.what, asyncResult.exception, r2);
                            return;
                        }
                        return;
                    case RadioNVItems.RIL_NV_LTE_BSR_MAX_TIME /* 82 */:
                        logd("EVENT_DEFAULT_PHONE_DATA_STATE_CHANGED");
                        updateDataServiceState();
                        return;
                    case EVENT_SERVICE_STATE_CHANGED /* 83 */:
                        updateRoamingState((ServiceState) ((AsyncResult) message.obj).result);
                        return;
                    case 84:
                        logd("Voice call ended. Handle pending updateRoamingState.");
                        this.mCT.unregisterForVoiceCallEnded(this);
                        ServiceStateTracker serviceStateTracker = getDefaultPhone().getServiceStateTracker();
                        if (serviceStateTracker != null) {
                            updateRoamingState(serviceStateTracker.mSS);
                            return;
                        }
                        return;
                    case 85:
                        AsyncResult asyncResult2 = (AsyncResult) message.obj;
                        if (asyncResult2.exception != null || (obj = asyncResult2.result) == null) {
                            return;
                        }
                        Phone.SilentRedialParam silentRedialParam = (Phone.SilentRedialParam) obj;
                        try {
                            com.android.internal.telephony.Connection dial = dial(silentRedialParam.dialString, updateDialArgsForVolteSilentRedial(silentRedialParam.dialArgs, silentRedialParam.causeCode));
                            Rlog.d("ImsPhone", "Notify volte redial connection changed cn: " + dial);
                            Phone phone = this.mDefaultPhone;
                            if (phone != null) {
                                phone.notifyRedialConnectionChanged(dial);
                                return;
                            }
                            return;
                        } catch (CallStateException e) {
                            Rlog.e("ImsPhone", "volte silent redial failed: " + e);
                            Phone phone2 = this.mDefaultPhone;
                            if (phone2 != null) {
                                phone2.notifyRedialConnectionChanged(null);
                                return;
                            }
                            return;
                        }
                    case 86:
                        Throwable th = asyncResult.exception;
                        if (th == null) {
                            Object obj3 = asyncResult.result;
                            if (obj3 instanceof ImsSsInfo) {
                                r2 = (ImsSsInfo) obj3;
                            }
                        }
                        if (ss != null) {
                            sendResponseOrRetryOnCsfbSs(ss, i2, th, r2);
                            return;
                        }
                        return;
                    default:
                        super.handleMessage(message);
                        return;
                }
                if (ss != null) {
                    sendResponseOrRetryOnCsfbSs(ss, message.what, asyncResult.exception, null);
                    return;
                }
                return;
            }
        }
        ss = null;
        logd("handleMessage what=" + message.what);
        i = message.what;
        if (i != 12) {
        }
        sendResponseOrRetryOnCsfbSs(ss, message.what, new ImsException("Preferred CDMA dialing method", 146), null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.internal.telephony.imsphone.ImsPhone$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class AnonymousClass1 extends ImsEcbmStateListener {
        AnonymousClass1(Executor executor) {
            super(executor);
        }

        public void onECBMEntered(Executor executor) {
            ImsPhone.this.logd("onECBMEntered");
            TelephonyUtils.runWithCleanCallingIdentity(new Runnable() { // from class: com.android.internal.telephony.imsphone.ImsPhone$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ImsPhone.AnonymousClass1.this.lambda$onECBMEntered$0();
                }
            }, executor);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onECBMEntered$0() {
            ImsPhone.this.handleEnterEmergencyCallbackMode();
        }

        public void onECBMExited(Executor executor) {
            ImsPhone.this.logd("onECBMExited");
            TelephonyUtils.runWithCleanCallingIdentity(new Runnable() { // from class: com.android.internal.telephony.imsphone.ImsPhone$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ImsPhone.AnonymousClass1.this.lambda$onECBMExited$1();
                }
            }, executor);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onECBMExited$1() {
            ImsPhone.this.handleExitEmergencyCallbackMode();
        }
    }

    @VisibleForTesting
    public ImsEcbmStateListener getImsEcbmStateListener() {
        return EcbmHandler.getInstance().getImsEcbmStateListener(this.mPhoneId);
    }

    @Override // com.android.internal.telephony.Phone
    public boolean isInEmergencyCall() {
        return this.mCT.isInEmergencyCall();
    }

    @Override // com.android.internal.telephony.Phone
    public void exitEmergencyCallbackMode() {
        try {
            EcbmHandler.getInstance().exitEmergencyCallbackMode();
        } catch (Exception e) {
            loge("exitEmergencyCallbackMode: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void handleEnterEmergencyCallbackMode() {
        if (DomainSelectionResolver.getInstance().isDomainSelectionSupported()) {
            logd("DomainSelection enabled: ignore ECBM enter event.");
        } else {
            EcbmHandler.getInstance().handleEnterEmergencyCallbackMode(this.mPhoneId);
        }
    }

    @Override // com.android.internal.telephony.Phone
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    protected void handleExitEmergencyCallbackMode() {
        if (DomainSelectionResolver.getInstance().isDomainSelectionSupported()) {
            logd("DomainSelection enabled: ignore ECBM exit event.");
        } else {
            EcbmHandler.getInstance().handleExitEmergencyCallbackMode(this.mPhoneId);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void handleTimerInEmergencyCallbackMode(int i) {
        EcbmHandler.getInstance().handleTimerInEmergencyCallbackMode(i);
    }

    @Override // com.android.internal.telephony.Phone
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void setOnEcbModeExitResponse(Handler handler, int i, Object obj) {
        EcbmHandler.getInstance().setOnEcbModeExitResponse(handler, i, obj);
    }

    @Override // com.android.internal.telephony.Phone
    public void unsetOnEcbModeExitResponse(Handler handler) {
        EcbmHandler.getInstance().unsetOnEcbModeExitResponse(handler);
    }

    public void onFeatureCapabilityChanged() {
        this.mDefaultPhone.getServiceStateTracker().onImsCapabilityChanged();
    }

    @Override // com.android.internal.telephony.Phone
    public boolean isImsCapabilityAvailable(int i, int i2) throws ImsException {
        return this.mCT.isImsCapabilityAvailable(i, i2);
    }

    @Override // com.android.internal.telephony.Phone
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public boolean isVolteEnabled() {
        return isVoiceOverCellularImsEnabled();
    }

    @Override // com.android.internal.telephony.Phone
    public boolean isVoiceOverCellularImsEnabled() {
        return this.mCT.isVoiceOverCellularImsEnabled();
    }

    @Override // com.android.internal.telephony.Phone
    public boolean isWifiCallingEnabled() {
        return this.mCT.isVowifiEnabled();
    }

    @Override // com.android.internal.telephony.Phone
    public boolean isVideoEnabled() {
        return this.mCT.isVideoCallEnabled();
    }

    @Override // com.android.internal.telephony.Phone
    public int getImsRegistrationTech() {
        return this.mCT.getImsRegistrationTech();
    }

    @Override // com.android.internal.telephony.Phone
    public void getImsRegistrationTech(Consumer<Integer> consumer) {
        this.mCT.getImsRegistrationTech(consumer);
    }

    @Override // com.android.internal.telephony.Phone
    public void getImsRegistrationState(Consumer<Integer> consumer) {
        consumer.accept(Integer.valueOf(this.mImsMmTelRegistrationHelper.getImsRegistrationState()));
    }

    @Override // com.android.internal.telephony.Phone
    public Phone getDefaultPhone() {
        return this.mDefaultPhone;
    }

    @Override // com.android.internal.telephony.Phone
    public boolean isImsRegistered() {
        return this.mImsMmTelRegistrationHelper.isImsRegistered();
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void setImsRegistered(boolean z) {
        this.mImsMmTelRegistrationHelper.updateRegistrationState(z ? 2 : 0);
    }

    @Override // com.android.internal.telephony.Phone
    public void callEndCleanupHandOverCallIfAny() {
        this.mCT.callEndCleanupHandOverCallIfAny();
    }

    public void processDisconnectReason(ImsReasonInfo imsReasonInfo) {
        if (imsReasonInfo.mCode == 1000 && imsReasonInfo.mExtraMessage != null && this.mImsManagerFactory.create(this.mContext, this.mPhoneId).isWfcEnabledByUser()) {
            processWfcDisconnectForNotification(imsReasonInfo);
        }
    }

    private void processWfcDisconnectForNotification(ImsReasonInfo imsReasonInfo) {
        CarrierConfigManager carrierConfigManager = (CarrierConfigManager) this.mContext.getSystemService("carrier_config");
        if (carrierConfigManager == null) {
            loge("processDisconnectReason: CarrierConfigManager is not ready");
            return;
        }
        PersistableBundle configForSubId = carrierConfigManager.getConfigForSubId(getSubId());
        if (configForSubId == null) {
            loge("processDisconnectReason: no config for subId " + getSubId());
            return;
        }
        String[] stringArray = configForSubId.getStringArray("wfc_operator_error_codes_string_array");
        if (stringArray == null) {
            return;
        }
        String[] stringArray2 = this.mContext.getResources().getStringArray(17236245);
        String[] stringArray3 = this.mContext.getResources().getStringArray(17236246);
        for (int i = 0; i < stringArray.length; i++) {
            String[] split = stringArray[i].split("\\|");
            if (split.length != 2) {
                loge("Invalid carrier config: " + stringArray[i]);
            } else if (imsReasonInfo.mExtraMessage.startsWith(split[0])) {
                int length = split[0].length();
                if (!Character.isLetterOrDigit(split[0].charAt(length - 1)) || imsReasonInfo.mExtraMessage.length() <= length || !Character.isLetterOrDigit(imsReasonInfo.mExtraMessage.charAt(length))) {
                    CharSequence text = this.mContext.getText(17042030);
                    int parseInt = Integer.parseInt(split[1]);
                    if (parseInt >= 0 && parseInt < stringArray2.length && parseInt < stringArray3.length) {
                        String str = imsReasonInfo.mExtraMessage;
                        String format = !stringArray2[parseInt].isEmpty() ? String.format(stringArray2[parseInt], imsReasonInfo.mExtraMessage) : str;
                        if (!stringArray3[parseInt].isEmpty()) {
                            str = String.format(stringArray3[parseInt], imsReasonInfo.mExtraMessage);
                        }
                        Intent intent = new Intent("android.telephony.ims.action.WFC_IMS_REGISTRATION_ERROR");
                        intent.putExtra(Phone.EXTRA_KEY_ALERT_TITLE, text);
                        intent.putExtra(Phone.EXTRA_KEY_ALERT_MESSAGE, format);
                        intent.putExtra(Phone.EXTRA_KEY_NOTIFICATION_MESSAGE, str);
                        intent.putExtra("android:phone_id", getPhoneId());
                        this.mContext.sendOrderedBroadcast(intent, null, this.mResultReceiver, null, -1, null, null);
                        return;
                    }
                    loge("Invalid index: " + stringArray[i]);
                }
            } else {
                continue;
            }
        }
    }

    @Override // com.android.internal.telephony.Phone
    public boolean isOutgoingImsVoiceAllowed() {
        return this.mIsOutgoingImsVoiceAllowed;
    }

    @Override // com.android.internal.telephony.Phone
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public boolean isUtEnabled() {
        return this.mCT.isUtEnabled();
    }

    @Override // com.android.internal.telephony.Phone
    public void sendEmergencyCallStateChange(boolean z) {
        this.mDefaultPhone.sendEmergencyCallStateChange(z);
    }

    @Override // com.android.internal.telephony.Phone
    public void setBroadcastEmergencyCallStateChanges(boolean z) {
        this.mDefaultPhone.setBroadcastEmergencyCallStateChanges(z);
    }

    @Override // com.android.internal.telephony.imsphone.ImsPhoneBase, com.android.internal.telephony.Phone
    public void notifyCallForwardingIndicator() {
        this.mDefaultPhone.notifyCallForwardingIndicator();
    }

    @VisibleForTesting
    public PowerManager.WakeLock getWakeLock() {
        return this.mWakeLock;
    }

    private void updateRoamingState(ServiceState serviceState) {
        if (serviceState == null) {
            loge("updateRoamingState: null ServiceState!");
            return;
        }
        boolean roaming = serviceState.getRoaming();
        if (this.mLastKnownRoamingState == roaming) {
            return;
        }
        if (Build.isMtkPlatform()) {
            this.mLastKnownRoamingState = roaming;
        }
        if ((serviceState.getState() != 0 && serviceState.getDataRegistrationState() != 0) || !this.mDefaultPhone.isRadioOn()) {
            logi("updateRoamingState: we are not IN_SERVICE, ignoring roaming change.");
            return;
        }
        if (this.mCT.getState() == PhoneConstants.State.IDLE) {
            logd("updateRoamingState now: " + roaming);
            if (!this.mFeatureFlags.updateRoamingStateToSetWfcMode()) {
                this.mLastKnownRoamingState = roaming;
            }
            CarrierConfigManager carrierConfigManager = (CarrierConfigManager) getContext().getSystemService("carrier_config");
            if (carrierConfigManager == null || !CarrierConfigManager.isConfigForIdentifiedCarrier(carrierConfigManager.getConfigForSubId(getSubId()))) {
                return;
            }
            ImsManager create = this.mImsManagerFactory.create(this.mContext, this.mPhoneId);
            if (this.mImsPhoneEx.updateRoamingState(serviceState)) {
                return;
            }
            create.setWfcMode(create.getWfcMode(roaming), roaming);
            if (this.mFeatureFlags.updateRoamingStateToSetWfcMode()) {
                this.mLastKnownRoamingState = roaming;
                return;
            }
            return;
        }
        logd("updateRoamingState postponed: " + roaming);
        this.mCT.registerForVoiceCallEnded(this, 84, null);
    }

    public RegistrationManager.RegistrationCallback getImsMmTelRegistrationCallback() {
        return this.mImsMmTelRegistrationHelper.getCallback();
    }

    public void resetImsRegistrationState() {
        logd("resetImsRegistrationState");
        this.mImsMmTelRegistrationHelper.reset();
        if (SubscriptionManager.isValidSubscriptionId(getSubId())) {
            updateImsRegistrationInfo(0, -1, 0, -1);
        }
    }

    @VisibleForTesting
    public void clearPhoneNumberForSourceIms() {
        int subId = getSubId();
        if (SubscriptionManager.isValidSubscriptionId(subId)) {
            logd("clearPhoneNumberForSourceIms");
            this.mSubscriptionManagerService.setNumberFromIms(subId, new String(PhoneConfigurationManager.SSSS));
        }
    }

    @VisibleForTesting
    public void setPhoneNumberForSourceIms(Uri[] uriArr) {
        int subId = getSubId();
        if (SubscriptionManager.isValidSubscriptionId(subId)) {
            SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionManagerService.getSubscriptionInfoInternal(subId);
            if (subscriptionInfoInternal == null) {
                loge("trigger setPhoneNumberForSourceIms, but subInfo is null");
                return;
            }
            String countryIso = subscriptionInfoInternal.getCountryIso();
            String extractPhoneNumberFromAssociatedUris = extractPhoneNumberFromAssociatedUris(uriArr, true);
            if (extractPhoneNumberFromAssociatedUris != null) {
                extractPhoneNumberFromAssociatedUris = PhoneNumberUtils.formatNumberToE164(extractPhoneNumberFromAssociatedUris, countryIso);
                if (extractPhoneNumberFromAssociatedUris == null) {
                    loge("format to E164 failed");
                    return;
                }
                this.mSubscriptionManagerService.setNumberFromIms(subId, extractPhoneNumberFromAssociatedUris);
            } else if (isAllowNonGlobalNumberFormat()) {
                extractPhoneNumberFromAssociatedUris = extractPhoneNumberFromAssociatedUris(uriArr, false);
                if (extractPhoneNumberFromAssociatedUris == null) {
                    loge("extract phone number without '+' failed");
                    return;
                }
                this.mSubscriptionManagerService.setNumberFromIms(subId, extractPhoneNumberFromAssociatedUris);
            } else {
                logd("extract phone number failed");
            }
            IOplusUiccManager iOplusUiccManager = (IOplusUiccManager) OplusTelephonyFactory.getInstance().getFeature(IOplusUiccManager.DEFAULT, new Object[0]);
            if (iOplusUiccManager != null) {
                logd("force update number by ims number");
                iOplusUiccManager.updateImsNumberForSub(this.mContext, subId, extractPhoneNumberFromAssociatedUris);
                iOplusUiccManager.updateNumberForSubInfo(this.mContext, subId);
            }
        }
    }

    private static String extractPhoneNumberFromAssociatedUris(Uri[] uriArr, boolean z) {
        if (uriArr == null) {
            return null;
        }
        Stream map = Arrays.stream(uriArr).filter(new Predicate() { // from class: com.android.internal.telephony.imsphone.ImsPhone$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$extractPhoneNumberFromAssociatedUris$1;
                lambda$extractPhoneNumberFromAssociatedUris$1 = ImsPhone.lambda$extractPhoneNumberFromAssociatedUris$1((Uri) obj);
                return lambda$extractPhoneNumberFromAssociatedUris$1;
            }
        }).filter(new Predicate() { // from class: com.android.internal.telephony.imsphone.ImsPhone$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$extractPhoneNumberFromAssociatedUris$2;
                lambda$extractPhoneNumberFromAssociatedUris$2 = ImsPhone.lambda$extractPhoneNumberFromAssociatedUris$2((Uri) obj);
                return lambda$extractPhoneNumberFromAssociatedUris$2;
            }
        }).map(new Function() { // from class: com.android.internal.telephony.imsphone.ImsPhone$$ExternalSyntheticLambda3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Uri) obj).getSchemeSpecificPart();
            }
        });
        if (z) {
            return (String) map.filter(new Predicate() { // from class: com.android.internal.telephony.imsphone.ImsPhone$$ExternalSyntheticLambda4
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$extractPhoneNumberFromAssociatedUris$3;
                    lambda$extractPhoneNumberFromAssociatedUris$3 = ImsPhone.lambda$extractPhoneNumberFromAssociatedUris$3((String) obj);
                    return lambda$extractPhoneNumberFromAssociatedUris$3;
                }
            }).map(new Function() { // from class: com.android.internal.telephony.imsphone.ImsPhone$$ExternalSyntheticLambda5
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    String lambda$extractPhoneNumberFromAssociatedUris$4;
                    lambda$extractPhoneNumberFromAssociatedUris$4 = ImsPhone.lambda$extractPhoneNumberFromAssociatedUris$4((String) obj);
                    return lambda$extractPhoneNumberFromAssociatedUris$4;
                }
            }).findFirst().orElse(null);
        }
        return (String) map.filter(new Predicate() { // from class: com.android.internal.telephony.imsphone.ImsPhone$$ExternalSyntheticLambda6
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$extractPhoneNumberFromAssociatedUris$5;
                lambda$extractPhoneNumberFromAssociatedUris$5 = ImsPhone.lambda$extractPhoneNumberFromAssociatedUris$5((String) obj);
                return lambda$extractPhoneNumberFromAssociatedUris$5;
            }
        }).map(new Function() { // from class: com.android.internal.telephony.imsphone.ImsPhone$$ExternalSyntheticLambda7
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String lambda$extractPhoneNumberFromAssociatedUris$6;
                lambda$extractPhoneNumberFromAssociatedUris$6 = ImsPhone.lambda$extractPhoneNumberFromAssociatedUris$6((String) obj);
                return lambda$extractPhoneNumberFromAssociatedUris$6;
            }
        }).filter(new Predicate() { // from class: com.android.internal.telephony.imsphone.ImsPhone$$ExternalSyntheticLambda8
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean matches;
                matches = ((String) obj).matches("^[0-9]+$");
                return matches;
            }
        }).findFirst().orElse(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$extractPhoneNumberFromAssociatedUris$1(Uri uri) {
        return uri != null && uri.isOpaque();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$extractPhoneNumberFromAssociatedUris$2(Uri uri) {
        return "tel".equalsIgnoreCase(uri.getScheme()) || "sip".equalsIgnoreCase(uri.getScheme());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$extractPhoneNumberFromAssociatedUris$3(String str) {
        return str != null && str.startsWith("+");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$extractPhoneNumberFromAssociatedUris$4(String str) {
        return str.split("@")[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$extractPhoneNumberFromAssociatedUris$6(String str) {
        return str.split("@")[0];
    }

    @Override // com.android.internal.telephony.Phone
    public IccRecords getIccRecords() {
        return this.mDefaultPhone.getIccRecords();
    }

    public PhoneInternalInterface.DialArgs updateDialArgsForVolteSilentRedial(PhoneInternalInterface.DialArgs dialArgs, int i) {
        if (dialArgs != null) {
            ImsDialArgs.Builder from = ImsDialArgs.Builder.from(dialArgs);
            Bundle bundle = new Bundle(dialArgs.intentExtras);
            if (i == 3002) {
                bundle.putString("CallRadioTech", String.valueOf(18));
                logd("trigger VoWifi emergency call");
                from.setIntentExtras(bundle);
            } else if (i == 3001) {
                logd("trigger VoLte emergency call");
            }
            return from.build();
        }
        return new PhoneInternalInterface.DialArgs.Builder().build();
    }

    @Override // com.android.internal.telephony.Phone
    public VoiceCallSessionStats getVoiceCallSessionStats() {
        return this.mDefaultPhone.getVoiceCallSessionStats();
    }

    public ImsStats getImsStats() {
        return this.mImsStats;
    }

    public int getTransportType() {
        return this.mTransportType;
    }

    @VisibleForTesting
    public void setImsStats(ImsStats imsStats) {
        this.mImsStats = imsStats;
    }

    public boolean hasAliveCall() {
        Call.State state = getForegroundCall().getState();
        Call.State state2 = Call.State.IDLE;
        return (state == state2 && getBackgroundCall().getState() == state2) ? false : true;
    }

    public boolean getLastKnownRoamingState() {
        return this.mLastKnownRoamingState;
    }

    public void updateImsRegistrationInfo(int i) {
        if (this.mImsRegistrationState == 2) {
            if (this.mNotifiedRegisteredState && i == this.mImsRegistrationCapabilities) {
                return;
            }
            this.mImsRegistrationCapabilities = i;
            if (i == 0) {
                return;
            }
            this.mDefaultPhone.mCi.updateImsRegistrationInfo(this.mImsRegistrationState, this.mImsRegistrationTech, 0, i, null);
            this.mNotifiedRegisteredState = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateImsRegistrationInfo(int i, int i2, int i3, int i4) {
        int i5;
        if (i == this.mImsRegistrationState) {
            if (i == 2 && i2 == this.mImsRegistrationTech) {
                return;
            }
            if (i == 0 && i3 == 0 && this.mImsRegistrationSuggestedAction == 0 && i2 == this.mImsDeregistrationTech) {
                return;
            }
        }
        if (i == 0) {
            this.mDefaultPhone.mCi.updateImsRegistrationInfo(i, i2, i3, 0, null);
        } else if (this.mImsRegistrationState == 2 && (i5 = this.mImsRegistrationCapabilities) > 0) {
            this.mDefaultPhone.mCi.updateImsRegistrationInfo(i, i2, 0, i5, null);
            if (this.mImsRegistrationTech != i2) {
                logi("mImsRegistrationTech changed from " + this.mImsRegistrationTech + " to " + i2);
                this.mImsRegistrationTech = i2;
                this.mCT.updateFeatureCapabilityWhenImsRegTechChanged();
            }
            this.mTransportType = i4;
            this.mNotifiedRegisteredState = true;
            return;
        }
        this.mImsRegistrationState = i;
        this.mImsRegistrationTech = i2;
        this.mTransportType = i4;
        this.mImsRegistrationSuggestedAction = i3;
        if (i == 0) {
            this.mImsDeregistrationTech = i2;
        } else {
            this.mImsDeregistrationTech = -1;
        }
        this.mImsRegistrationCapabilities = 0;
        this.mNotifiedRegisteredState = false;
    }

    @Override // com.android.internal.telephony.Phone
    public void setTerminalBasedCallWaitingStatus(int i) {
        this.mCT.setTerminalBasedCallWaitingStatus(i);
    }

    @Override // com.android.internal.telephony.Phone
    public void triggerEpsFallback(int i, Message message) {
        this.mDefaultPhone.triggerEpsFallback(i, message);
    }

    @Override // com.android.internal.telephony.Phone
    public void startImsTraffic(int i, int i2, int i3, int i4, Message message) {
        this.mDefaultPhone.startImsTraffic(i, i2, i3, i4, message);
    }

    @Override // com.android.internal.telephony.Phone
    public void stopImsTraffic(int i, Message message) {
        this.mDefaultPhone.stopImsTraffic(i, message);
    }

    @Override // com.android.internal.telephony.Phone
    public void registerForConnectionSetupFailure(Handler handler, int i, Object obj) {
        this.mDefaultPhone.registerForConnectionSetupFailure(handler, i, obj);
    }

    @Override // com.android.internal.telephony.Phone
    public void unregisterForConnectionSetupFailure(Handler handler) {
        this.mDefaultPhone.unregisterForConnectionSetupFailure(handler);
    }

    @Override // com.android.internal.telephony.Phone
    public void triggerImsDeregistration(int i) {
        this.mCT.triggerImsDeregistration(i);
    }

    @Override // com.android.internal.telephony.Phone
    public void updateImsCallStatus(List<ImsCallInfo> list, Message message) {
        this.mDefaultPhone.updateImsCallStatus(list, message);
    }

    @Override // com.android.internal.telephony.Phone
    public void triggerNotifyAnbr(int i, int i2, int i3) {
        this.mCT.triggerNotifyAnbr(i, i2, i3);
    }

    public boolean canMakeWifiCall() {
        return isImsRegistered() && getImsRegistrationTech() == 1;
    }

    @Override // com.android.internal.telephony.Phone
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.println("ImsPhone extends:");
        super.dump(fileDescriptor, indentingPrintWriter, strArr);
        indentingPrintWriter.flush();
        indentingPrintWriter.println("ImsPhone:");
        indentingPrintWriter.println("  mDefaultPhone = " + this.mDefaultPhone);
        indentingPrintWriter.println("  mPendingMMIs = " + this.mPendingMMIs);
        indentingPrintWriter.println("  mPostDialHandler = " + this.mPostDialHandler);
        indentingPrintWriter.println("  mSS = " + this.mSS);
        indentingPrintWriter.println("  mWakeLock = " + this.mWakeLock);
        indentingPrintWriter.println("  mIsPhoneInEcmState = " + isInEcm());
        indentingPrintWriter.println("  mSilentRedialRegistrants = " + this.mSilentRedialRegistrants);
        indentingPrintWriter.println("  mImsMmTelRegistrationState = " + this.mImsMmTelRegistrationHelper.getImsRegistrationState());
        indentingPrintWriter.println("  mLastKnownRoamingState = " + this.mLastKnownRoamingState);
        indentingPrintWriter.println("  mSsnRegistrants = " + this.mSsnRegistrants);
        indentingPrintWriter.println(" Registration Log:");
        indentingPrintWriter.increaseIndent();
        this.mRegLocalLog.dump(indentingPrintWriter);
        indentingPrintWriter.decreaseIndent();
        indentingPrintWriter.flush();
    }

    private boolean isAllowNonGlobalNumberFormat() {
        CarrierConfigManager carrierConfigManager = (CarrierConfigManager) this.mContext.getSystemService("carrier_config");
        PersistableBundle configForSubId = carrierConfigManager != null ? carrierConfigManager.getConfigForSubId(getSubId(), "ims.allow_non_global_phone_number_format_bool") : null;
        if (configForSubId != null) {
            return configForSubId.getBoolean("ims.allow_non_global_phone_number_format_bool", false);
        }
        return false;
    }

    private void logi(String str) {
        Rlog.i("ImsPhone", "[" + this.mPhoneId + "] " + str);
    }

    private void logv(String str) {
        Rlog.v("ImsPhone", "[" + this.mPhoneId + "] " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logd(String str) {
        Rlog.d("ImsPhone", "[" + this.mPhoneId + "] " + str);
    }

    private void loge(String str) {
        Rlog.e("ImsPhone", "[" + this.mPhoneId + "] " + str);
    }

    private void throwExceptionIfDialDeferred(ImsDialArgs.DeferDial deferDial) throws CallStateException {
        if (deferDial == ImsDialArgs.DeferDial.ENABLE) {
            throw new CallStateException(100, "Cannot process MMI in DSDA");
        }
    }

    public int getImsRegistrationTechNoBinderCall() {
        if (this.mImsRegistrationState == 0 || this.mImsRegistrationState == 1) {
            return -1;
        }
        return this.mImsRegistrationTech;
    }

    public IImsPhoneWrapper getWrapper() {
        return this.mImsPhoneWrapper;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class ImsPhoneWrapper implements IImsPhoneWrapper {
        private ImsPhoneWrapper() {
        }

        @Override // com.android.internal.telephony.imsphone.IImsPhoneWrapper
        public ServiceState getCurrentServiceState() {
            return ImsPhone.this.mSS;
        }

        @Override // com.android.internal.telephony.imsphone.IImsPhoneWrapper
        public boolean isInCall() {
            return ImsPhone.this.isInCall();
        }
    }
}
