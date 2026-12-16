package com.android.internal.telephony;

import android.content.Context;
import android.os.Binder;
import android.os.Message;
import android.os.PersistableBundle;
import android.os.RemoteException;
import android.telephony.CarrierConfigManager;
import android.telephony.SmsMessage;
import android.telephony.ims.ImsMmTelManager;
import android.telephony.ims.ImsReasonInfo;
import android.telephony.ims.RegistrationManager;
import android.telephony.ims.aidl.IImsSmsListener;
import android.telephony.ims.feature.MmTelFeature;
import com.android.ims.FeatureConnector;
import com.android.ims.ImsException;
import com.android.ims.ImsManager;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.GsmAlphabet;
import com.android.internal.telephony.ImsSmsDispatcher;
import com.android.internal.telephony.SMSDispatcher;
import com.android.internal.telephony.SmsDispatchersController;
import com.android.internal.telephony.SmsMessageBase;
import com.android.internal.telephony.analytics.TelephonyAnalytics;
import com.android.internal.telephony.metrics.TelephonyMetrics;
import com.android.internal.telephony.uicc.IccUtils;
import com.android.internal.telephony.util.SMSDispatcherUtil;
import com.android.telephony.Rlog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class ImsSmsDispatcher extends SMSDispatcher {
    public static final int MAX_SEND_RETRIES_OVER_IMS = 1;
    private ImsMmTelManager.CapabilityCallback mCapabilityCallback;
    private Runnable mConnectRunnable;
    private FeatureConnectorFactory mConnectorFactory;
    private IOplusImsSMSDispatcher mIOplusImsSMSDispatcher;
    private ImsManager mImsManager;
    private final FeatureConnector<ImsManager> mImsManagerConnector;
    private final IImsSmsListener mImsSmsListener;
    private volatile boolean mIsImsServiceUp;
    private volatile boolean mIsRegistered;
    private volatile boolean mIsSmsCapable;
    private final Object mLock;
    public List<Integer> mMemoryAvailableNotifierList;
    private TelephonyMetrics mMetrics;

    @VisibleForTesting
    public AtomicInteger mNextToken;
    private RegistrationManager.RegistrationCallback mRegistrationCallback;

    @VisibleForTesting
    public Map<Integer, SMSDispatcher.SmsTracker> mTrackers;

    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public interface FeatureConnectorFactory {
        FeatureConnector<ImsManager> create(Context context, int i, String str, FeatureConnector.Listener<ImsManager> listener, Executor executor);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.internal.telephony.SMSDispatcher
    public boolean shouldBlockSmsForEcbm() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.internal.telephony.ImsSmsDispatcher$4, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class AnonymousClass4 extends IImsSmsListener.Stub {
        AnonymousClass4() {
        }

        public void onMemoryAvailableResult(int i, int i2, int i3) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                ImsSmsDispatcher.this.logd("onMemoryAvailableResult token=" + i + " status=" + i2 + " networkReasonCode=" + i3);
                if (!ImsSmsDispatcher.this.mMemoryAvailableNotifierList.contains(Integer.valueOf(i))) {
                    ImsSmsDispatcher.this.loge("onMemoryAvailableResult Invalid token");
                    return;
                }
                ImsSmsDispatcher.this.mMemoryAvailableNotifierList.remove(Integer.valueOf(i));
                if (i2 == 3) {
                    ImsSmsDispatcher imsSmsDispatcher = ImsSmsDispatcher.this;
                    if (!imsSmsDispatcher.mRPSmmaRetried) {
                        imsSmsDispatcher.sendMessageDelayed(imsSmsDispatcher.obtainMessage(11), 2000L);
                        ImsSmsDispatcher.this.mRPSmmaRetried = true;
                    } else {
                        imsSmsDispatcher.mRPSmmaRetried = false;
                    }
                } else {
                    ImsSmsDispatcher.this.mRPSmmaRetried = false;
                }
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }

        public void onSendSmsResult(int i, int i2, int i3, int i4, int i5) {
            TelephonyAnalytics telephonyAnalytics;
            TelephonyAnalytics.SmsMmsAnalytics smsMmsAnalytics;
            int i6;
            int i7 = i3;
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                ImsSmsDispatcher.this.logd("onSendSmsResult token=" + i + " messageRef=" + i2 + " status=" + i7 + " reason=" + i4 + " networkReasonCode=" + i5);
                if (i7 != 1 && ImsSmsDispatcher.this.mIOplusImsSMSDispatcher != null) {
                    i7 = ImsSmsDispatcher.this.mIOplusImsSMSDispatcher.customizeStatusfollowReasonCode(i7, i5);
                }
                int i8 = i7;
                SMSDispatcher.SmsTracker smsTracker = ImsSmsDispatcher.this.mTrackers.get(Integer.valueOf(i));
                ImsSmsDispatcher.this.mMetrics.writeOnImsServiceSmsSolicitedResponse(ImsSmsDispatcher.this.mPhone.getPhoneId(), i8, i4, smsTracker != null ? smsTracker.mMessageId : 0L);
                try {
                    if (smsTracker == null) {
                        throw new IllegalArgumentException("Invalid token.");
                    }
                    smsTracker.mMessageRef = i2;
                    if (i8 == 1) {
                        if (smsTracker.mDeliveryIntent != null) {
                            ImsSmsDispatcher.this.mSmsDispatchersController.putDeliveryPendingTracker(smsTracker);
                        }
                        smsTracker.onSent(ImsSmsDispatcher.this.mContext);
                        ImsSmsDispatcher.this.mTrackers.remove(Integer.valueOf(i));
                        ImsSmsDispatcher.this.mPhone.notifySmsSent(smsTracker.mDestAddress);
                        ImsSmsDispatcher.this.mSmsDispatchersController.notifySmsSentToEmergencyStateTracker(smsTracker.mDestAddress, smsTracker.mMessageId, true, smsTracker.isSinglePartOrLastPart());
                        IOplusSMSDispatcher iOplusSMSDispatcher = ImsSmsDispatcher.this.mImplSMSDispatcher;
                        if (iOplusSMSDispatcher != null) {
                            iOplusSMSDispatcher.oemMoSmsCount(smsTracker);
                            ImsSmsDispatcher imsSmsDispatcher = ImsSmsDispatcher.this;
                            imsSmsDispatcher.mImplSMSDispatcher.sendSmsStatusToPolicy(imsSmsDispatcher.mPhone, "success");
                        }
                        ImsSmsDispatcher imsSmsDispatcher2 = ImsSmsDispatcher.this;
                        IOplusSMSDispatcher iOplusSMSDispatcher2 = imsSmsDispatcher2.mImplSMSDispatcher;
                        if (iOplusSMSDispatcher2 != null) {
                            iOplusSMSDispatcher2.recordMsMoSmsId(imsSmsDispatcher2.mPhone, true, 0, -1, "success");
                        }
                    } else if (i8 == 2) {
                        smsTracker.onFailed(ImsSmsDispatcher.this.mContext, i4, i5);
                        ImsSmsDispatcher.this.mTrackers.remove(Integer.valueOf(i));
                        ImsSmsDispatcher.this.notifySmsSentFailedToEmergencyStateTracker(smsTracker, true);
                        ImsSmsDispatcher imsSmsDispatcher3 = ImsSmsDispatcher.this;
                        IOplusSMSDispatcher iOplusSMSDispatcher3 = imsSmsDispatcher3.mImplSMSDispatcher;
                        if (iOplusSMSDispatcher3 != null) {
                            iOplusSMSDispatcher3.recordMsMoSmsId(imsSmsDispatcher3.mPhone, true, i4, i5, "failed");
                        }
                        ImsSmsDispatcher imsSmsDispatcher4 = ImsSmsDispatcher.this;
                        IOplusSMSDispatcher iOplusSMSDispatcher4 = imsSmsDispatcher4.mImplSMSDispatcher;
                        if (iOplusSMSDispatcher4 != null) {
                            iOplusSMSDispatcher4.sendSmsStatusToPolicy(imsSmsDispatcher4.mPhone, "fail");
                        }
                    } else if (i8 == 3) {
                        int maxRetryCountOverIms = ImsSmsDispatcher.this.getMaxRetryCountOverIms();
                        if (smsTracker.mRetryCount < ImsSmsDispatcher.this.getMaxSmsRetryCount()) {
                            if (maxRetryCountOverIms < ImsSmsDispatcher.this.getMaxSmsRetryCount() && (i6 = smsTracker.mRetryCount) >= maxRetryCountOverIms) {
                                smsTracker.mRetryCount = i6 + 1;
                                ImsSmsDispatcher.this.mTrackers.remove(Integer.valueOf(i));
                                ImsSmsDispatcher.this.fallbackToPstn(smsTracker);
                            } else {
                                smsTracker.mRetryCount++;
                                ImsSmsDispatcher imsSmsDispatcher5 = ImsSmsDispatcher.this;
                                imsSmsDispatcher5.sendMessageDelayed(imsSmsDispatcher5.obtainMessage(3, smsTracker), ImsSmsDispatcher.this.getSmsRetryDelayValue());
                            }
                        } else {
                            smsTracker.onFailed(ImsSmsDispatcher.this.mContext, i4, i5);
                            ImsSmsDispatcher.this.mTrackers.remove(Integer.valueOf(i));
                            ImsSmsDispatcher.this.notifySmsSentFailedToEmergencyStateTracker(smsTracker, true);
                        }
                    } else if (i8 == 4) {
                        if (ImsSmsDispatcher.this.mIOplusImsSMSDispatcher != null && ImsSmsDispatcher.this.mIOplusImsSMSDispatcher.isFallbackSmsNotAllowInRoaming()) {
                            smsTracker.onFailed(ImsSmsDispatcher.this.mContext, i4, i5);
                            ImsSmsDispatcher.this.mTrackers.remove(Integer.valueOf(i));
                        } else {
                            smsTracker.mRetryCount++;
                            ImsSmsDispatcher.this.mTrackers.remove(Integer.valueOf(i));
                            ImsSmsDispatcher.this.fallbackToPstn(smsTracker);
                        }
                    }
                    ImsSmsDispatcher.this.mPhone.getSmsStats().onOutgoingSms(true, "3gpp2".equals(ImsSmsDispatcher.this.getFormat()), i8 == 4, i4, i5, smsTracker.mMessageId, smsTracker.isFromDefaultSmsApplication(ImsSmsDispatcher.this.mContext), smsTracker.getInterval(), ImsSmsDispatcher.this.mTelephonyManager.isEmergencyNumber(smsTracker.mDestAddress));
                    Phone phone = ImsSmsDispatcher.this.mPhone;
                    if (phone != null && (telephonyAnalytics = phone.getTelephonyAnalytics()) != null && (smsMmsAnalytics = telephonyAnalytics.getSmsMmsAnalytics()) != null) {
                        smsMmsAnalytics.onOutgoingSms(true, i4);
                    }
                    Binder.restoreCallingIdentity(clearCallingIdentity);
                } catch (Throwable th) {
                    th = th;
                    Binder.restoreCallingIdentity(clearCallingIdentity);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        public void onSmsStatusReportReceived(int i, String str, byte[] bArr) throws RemoteException {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                ImsSmsDispatcher.this.logd("Status report received.");
                SmsMessage createFromPdu = SmsMessage.createFromPdu(bArr, str);
                if (createFromPdu == null || createFromPdu.mWrappedSmsMessage == null) {
                    throw new RemoteException("Status report received with a PDU that could not be parsed.");
                }
                ImsSmsDispatcher.this.mSmsDispatchersController.handleSmsStatusReport(str, bArr);
                try {
                    ImsSmsDispatcher.this.getImsManager().acknowledgeSmsReport(i, createFromPdu.mWrappedSmsMessage.mMessageRef, 1);
                } catch (ImsException e) {
                    ImsSmsDispatcher.this.loge("Failed to acknowledgeSmsReport(). Error: " + e.getMessage());
                }
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }

        public void onSmsReceived(final int i, String str, byte[] bArr) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                ImsSmsDispatcher.this.logd("SMS received.");
                final SmsMessage createFromPdu = SmsMessage.createFromPdu(bArr, str);
                ImsSmsDispatcher.this.mSmsDispatchersController.injectSmsPdu(createFromPdu, str, new SmsDispatchersController.SmsInjectionCallback() { // from class: com.android.internal.telephony.ImsSmsDispatcher$4$$ExternalSyntheticLambda0
                    @Override // com.android.internal.telephony.SmsDispatchersController.SmsInjectionCallback
                    public final void onSmsInjectedResult(int i2) {
                        ImsSmsDispatcher.AnonymousClass4.this.lambda$onSmsReceived$0(createFromPdu, i, i2);
                    }
                }, true, true, i);
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSmsReceived$0(SmsMessage smsMessage, int i, int i2) {
            ImsSmsDispatcher.this.logd("SMS handled result: " + i2);
            if (i2 != -1) {
                int i3 = 1;
                if (i2 != 1) {
                    i3 = 3;
                    if (i2 != 3) {
                        i3 = 4;
                        if (i2 != 4) {
                            i3 = 2;
                        }
                    }
                } else if (smsMessage != null) {
                    ImsSmsDispatcher.this.mSmsDispatchersController.notifySmsReceivedViaImsToEmergencyStateTracker(smsMessage.getOriginatingAddress());
                }
                if (smsMessage != null) {
                    try {
                        if (smsMessage.mWrappedSmsMessage != null) {
                            ImsSmsDispatcher.this.getImsManager().acknowledgeSms(i, smsMessage.mWrappedSmsMessage.mMessageRef, i3);
                        }
                    } catch (ImsException e) {
                        ImsSmsDispatcher.this.loge("Failed to acknowledgeSms(). Error: " + e.getMessage());
                        return;
                    }
                }
                ImsSmsDispatcher.this.logw("SMS Received with a PDU that could not be parsed.");
                ImsSmsDispatcher.this.getImsManager().acknowledgeSms(i, 0, i3);
            }
        }
    }

    @Override // com.android.internal.telephony.SMSDispatcher, android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 3) {
            logd("SMS retry..");
            sendSms((SMSDispatcher.SmsTracker) message.obj);
        } else if (i == 11) {
            logd("SMMA Notification retry..");
            onMemoryAvailable();
        } else {
            super.handleMessage(message);
        }
    }

    public ImsSmsDispatcher(Phone phone, SmsDispatchersController smsDispatchersController, FeatureConnectorFactory featureConnectorFactory) {
        super(phone, smsDispatchersController);
        this.mMemoryAvailableNotifierList = new ArrayList();
        this.mTrackers = new ConcurrentHashMap();
        this.mNextToken = new AtomicInteger();
        this.mLock = new Object();
        this.mMetrics = TelephonyMetrics.getInstance();
        this.mConnectRunnable = new Runnable() { // from class: com.android.internal.telephony.ImsSmsDispatcher.1
            @Override // java.lang.Runnable
            public void run() {
                ImsSmsDispatcher.this.mImsManagerConnector.connect();
            }
        };
        this.mRegistrationCallback = new RegistrationManager.RegistrationCallback() { // from class: com.android.internal.telephony.ImsSmsDispatcher.2
            @Override // android.telephony.ims.RegistrationManager.RegistrationCallback
            public void onRegistered(int i) {
                ImsSmsDispatcher.this.logd("onImsConnected imsRadioTech=" + i);
                synchronized (ImsSmsDispatcher.this.mLock) {
                    ImsSmsDispatcher.this.mIsRegistered = true;
                }
            }

            @Override // android.telephony.ims.RegistrationManager.RegistrationCallback
            public void onRegistering(int i) {
                ImsSmsDispatcher.this.logd("onImsProgressing imsRadioTech=" + i);
                synchronized (ImsSmsDispatcher.this.mLock) {
                    ImsSmsDispatcher.this.mIsRegistered = false;
                }
            }

            @Override // android.telephony.ims.RegistrationManager.RegistrationCallback
            public void onUnregistered(ImsReasonInfo imsReasonInfo) {
                ImsSmsDispatcher.this.logd("onImsDisconnected imsReasonInfo=" + imsReasonInfo);
                synchronized (ImsSmsDispatcher.this.mLock) {
                    ImsSmsDispatcher.this.mIsRegistered = false;
                }
            }
        };
        this.mCapabilityCallback = new ImsMmTelManager.CapabilityCallback() { // from class: com.android.internal.telephony.ImsSmsDispatcher.3
            @Override // android.telephony.ims.ImsMmTelManager.CapabilityCallback
            public void onCapabilitiesStatusChanged(MmTelFeature.MmTelCapabilities mmTelCapabilities) {
                synchronized (ImsSmsDispatcher.this.mLock) {
                    ImsSmsDispatcher.this.mIsSmsCapable = mmTelCapabilities.isCapable(8);
                }
            }
        };
        this.mImsSmsListener = new AnonymousClass4();
        this.mConnectorFactory = featureConnectorFactory;
        this.mImsManagerConnector = featureConnectorFactory.create(this.mContext, this.mPhone.getPhoneId(), "ImsSmsDispatcher", new FeatureConnector.Listener<ImsManager>() { // from class: com.android.internal.telephony.ImsSmsDispatcher.5
            public void connectionReady(ImsManager imsManager, int i) throws ImsException {
                ImsSmsDispatcher.this.logd("ImsManager: connection ready.");
                synchronized (ImsSmsDispatcher.this.mLock) {
                    ImsSmsDispatcher.this.mImsManager = imsManager;
                    ImsSmsDispatcher.this.setListeners();
                    ImsSmsDispatcher.this.mIsImsServiceUp = true;
                    ImsSmsDispatcher imsSmsDispatcher = ImsSmsDispatcher.this;
                    imsSmsDispatcher.mSmsDispatchersController.setImsManager(imsSmsDispatcher.mImsManager);
                }
            }

            public void connectionUnavailable(int i) {
                ImsSmsDispatcher.this.logd("ImsManager: connection unavailable, reason=" + i);
                if (i == 3) {
                    ImsSmsDispatcher.this.loge("connectionUnavailable: unexpected, received server error");
                    ImsSmsDispatcher imsSmsDispatcher = ImsSmsDispatcher.this;
                    imsSmsDispatcher.removeCallbacks(imsSmsDispatcher.mConnectRunnable);
                    ImsSmsDispatcher imsSmsDispatcher2 = ImsSmsDispatcher.this;
                    imsSmsDispatcher2.postDelayed(imsSmsDispatcher2.mConnectRunnable, 5000L);
                }
                synchronized (ImsSmsDispatcher.this.mLock) {
                    ImsSmsDispatcher.this.mImsManager = null;
                    ImsSmsDispatcher.this.mIsImsServiceUp = false;
                    ImsSmsDispatcher.this.mSmsDispatchersController.setImsManager(null);
                }
            }
        }, new ImsSmsDispatcher$$ExternalSyntheticLambda0(this));
        post(this.mConnectRunnable);
        this.mIOplusImsSMSDispatcher = (IOplusImsSMSDispatcher) OplusTelephonyFactory.getInstance().getFeature(IOplusImsSMSDispatcher.DEFAULT, this, this.mPhone);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setListeners() throws ImsException {
        getImsManager().addRegistrationCallback(this.mRegistrationCallback, new ImsSmsDispatcher$$ExternalSyntheticLambda0(this));
        getImsManager().addCapabilitiesCallback(this.mCapabilityCallback, new ImsSmsDispatcher$$ExternalSyntheticLambda0(this));
        getImsManager().setSmsListener(getSmsListener());
        getImsManager().onSmsReady();
    }

    private boolean isNrFullService() {
        return this.mPhone.getServiceState().getRilDataRadioTechnology() == 20 && this.mPhone.getServiceState().getDataRegistrationState() == 0;
    }

    private boolean isLteService() {
        return this.mPhone.getServiceState().getRilDataRadioTechnology() == 14 && this.mPhone.getServiceState().getDataRegistrationState() == 0;
    }

    private boolean isLimitedLteService() {
        return this.mPhone.getServiceState().getRilVoiceRadioTechnology() == 14 && this.mPhone.getServiceState().isEmergencyOnly();
    }

    private boolean allowEmergencySms() {
        return isLteService() || isLimitedLteService() || isNrFullService();
    }

    public boolean isEmergencySmsSupport(String str) {
        boolean z = false;
        if (!this.mTelephonyManager.isEmergencyNumber(str)) {
            logi(Rlog.pii("ImsSmsDispatcher", str) + " is not emergency number");
            return false;
        }
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            CarrierConfigManager carrierConfigManager = (CarrierConfigManager) this.mContext.getSystemService("carrier_config");
            if (carrierConfigManager == null) {
                loge("configManager is null");
                return false;
            }
            PersistableBundle configForSubId = carrierConfigManager.getConfigForSubId(getSubId());
            if (configForSubId == null) {
                loge("PersistableBundle is null");
                return false;
            }
            boolean z2 = configForSubId.getBoolean("support_emergency_sms_over_ims_bool");
            boolean allowEmergencySms = allowEmergencySms();
            logi("isEmergencySmsSupport emergencySmsCarrierSupport: " + z2 + " destAddr: " + Rlog.pii("ImsSmsDispatcher", str) + " mIsImsServiceUp: " + this.mIsImsServiceUp + " lteOrLimitedLteOrNr: " + allowEmergencySms);
            if (z2 && this.mIsImsServiceUp && allowEmergencySms) {
                z = true;
            }
            return z;
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public boolean isAvailable() {
        boolean z;
        synchronized (this.mLock) {
            try {
                logd("isAvailable: up=" + this.mIsImsServiceUp + ", reg= " + this.mIsRegistered + ", cap= " + this.mIsSmsCapable);
                z = this.mIsImsServiceUp && this.mIsRegistered && this.mIsSmsCapable;
            } finally {
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.internal.telephony.SMSDispatcher
    public String getFormat() {
        if (this.mLock == null) {
            return "unknown";
        }
        try {
            return getImsManager().getSmsFormat();
        } catch (ImsException e) {
            this.loge("Failed to get sms format. Error: " + e.getMessage());
            return "unknown";
        }
    }

    @Override // com.android.internal.telephony.SMSDispatcher
    public int getMaxSmsRetryCount() {
        PersistableBundle configForSubId;
        CarrierConfigManager carrierConfigManager = (CarrierConfigManager) this.mContext.getSystemService("carrier_config");
        int i = (carrierConfigManager == null || (configForSubId = carrierConfigManager.getConfigForSubId(getSubId())) == null) ? 1 : configForSubId.getInt("imssms.sms_max_retry_count_int");
        Rlog.d("ImsSmsDispatcher", "Retry Count: " + i);
        return i;
    }

    @VisibleForTesting
    public int getMaxRetryCountOverIms() {
        PersistableBundle configForSubId;
        CarrierConfigManager carrierConfigManager = (CarrierConfigManager) this.mContext.getSystemService("carrier_config");
        int i = (carrierConfigManager == null || (configForSubId = carrierConfigManager.getConfigForSubId(getSubId())) == null) ? 1 : configForSubId.getInt("imssms.sms_max_retry_over_ims_count_int");
        Rlog.d("ImsSmsDispatcher", "Retry Count Over Ims: " + i);
        return i;
    }

    @Override // com.android.internal.telephony.SMSDispatcher
    public int getSmsRetryDelayValue() {
        PersistableBundle configForSubId;
        CarrierConfigManager carrierConfigManager = (CarrierConfigManager) this.mContext.getSystemService("carrier_config");
        int i = (carrierConfigManager == null || (configForSubId = carrierConfigManager.getConfigForSubId(getSubId())) == null) ? 2000 : configForSubId.getInt("imssms.sms_over_ims_send_retry_delay_millis_int");
        Rlog.d("ImsSmsDispatcher", "Retry delay: " + i);
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.internal.telephony.SMSDispatcher
    public SmsMessageBase.SubmitPduBase getSubmitPdu(String str, String str2, String str3, boolean z, SmsHeader smsHeader, int i, int i2) {
        return SMSDispatcherUtil.getSubmitPdu(isCdmaMo(), str, str2, str3, z, smsHeader, i, i2);
    }

    @Override // com.android.internal.telephony.SMSDispatcher
    protected SmsMessageBase.SubmitPduBase getSubmitPdu(String str, String str2, int i, byte[] bArr, boolean z) {
        return SMSDispatcherUtil.getSubmitPdu(isCdmaMo(), str, str2, i, bArr, z);
    }

    @Override // com.android.internal.telephony.SMSDispatcher
    protected SmsMessageBase.SubmitPduBase getSubmitPdu(String str, String str2, String str3, boolean z, SmsHeader smsHeader, int i, int i2, int i3) {
        return SMSDispatcherUtil.getSubmitPdu(isCdmaMo(), str, str2, str3, z, smsHeader, i, i2, i3);
    }

    @Override // com.android.internal.telephony.SMSDispatcher
    protected SmsMessageBase.SubmitPduBase getSubmitPdu(String str, String str2, int i, byte[] bArr, boolean z, int i2) {
        return SMSDispatcherUtil.getSubmitPdu(isCdmaMo(), str, str2, i, bArr, z, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.internal.telephony.SMSDispatcher
    public GsmAlphabet.TextEncodingDetails calculateLength(CharSequence charSequence, boolean z) {
        return SMSDispatcherUtil.calculateLength(isCdmaMo(), charSequence, z);
    }

    public void onMemoryAvailable() {
        logd("onMemoryAvailable ");
        int incrementAndGet = this.mNextToken.incrementAndGet();
        try {
            logd("onMemoryAvailable: token = " + incrementAndGet);
            this.mMemoryAvailableNotifierList.add(Integer.valueOf(incrementAndGet));
            getImsManager().onMemoryAvailable(incrementAndGet);
        } catch (ImsException e) {
            loge("onMemoryAvailable failed: " + e.getMessage());
            if (this.mMemoryAvailableNotifierList.contains(Integer.valueOf(incrementAndGet))) {
                this.mMemoryAvailableNotifierList.remove(Integer.valueOf(incrementAndGet));
            }
        }
    }

    @Override // com.android.internal.telephony.SMSDispatcher
    public void sendSms(SMSDispatcher.SmsTracker smsTracker) {
        TelephonyAnalytics telephonyAnalytics;
        TelephonyAnalytics.SmsMmsAnalytics smsMmsAnalytics;
        logd("sendSms:  mRetryCount=" + smsTracker.mRetryCount + " mMessageRef=" + smsTracker.mMessageRef + " SS=" + this.mPhone.getServiceState().getState());
        smsTracker.mUsesImsServiceForIms = true;
        HashMap<String, Object> data = smsTracker.getData();
        byte[] bArr = (byte[]) data.get("pdu");
        byte[] bArr2 = (byte[]) data.get("smsc");
        boolean z = smsTracker.mRetryCount > 0;
        String format = getFormat();
        if ("3gpp".equals(format) && z) {
            byte b = bArr[0];
            if ((b & 1) == 1) {
                bArr[0] = (byte) (b | 4);
                bArr[1] = (byte) smsTracker.mMessageRef;
            }
        }
        int incrementAndGet = this.mNextToken.incrementAndGet();
        this.mTrackers.put(Integer.valueOf(incrementAndGet), smsTracker);
        try {
            getImsManager().sendSms(incrementAndGet, smsTracker.mMessageRef, format, bArr2 != null ? IccUtils.bytesToHexString(bArr2) : null, z, bArr);
            this.mMetrics.writeImsServiceSendSms(this.mPhone.getPhoneId(), format, 1, smsTracker.mMessageId);
        } catch (ImsException e) {
            loge("sendSms failed. Falling back to PSTN. Error: " + e.getMessage());
            this.mTrackers.remove(Integer.valueOf(incrementAndGet));
            fallbackToPstn(smsTracker);
            this.mMetrics.writeImsServiceSendSms(this.mPhone.getPhoneId(), format, 4, smsTracker.mMessageId);
            this.mPhone.getSmsStats().onOutgoingSms(true, "3gpp2".equals(format), true, 15, smsTracker.mMessageId, smsTracker.isFromDefaultSmsApplication(this.mContext), smsTracker.getInterval(), this.mTelephonyManager.isEmergencyNumber(smsTracker.mDestAddress));
            Phone phone = this.mPhone;
            if (phone == null || (telephonyAnalytics = phone.getTelephonyAnalytics()) == null || (smsMmsAnalytics = telephonyAnalytics.getSmsMmsAnalytics()) == null) {
                return;
            }
            smsMmsAnalytics.onOutgoingSms(true, 15);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ImsManager getImsManager() throws ImsException {
        ImsManager imsManager;
        synchronized (this.mLock) {
            try {
                imsManager = this.mImsManager;
                if (imsManager == null) {
                    throw new ImsException("ImsManager not up", 106);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return imsManager;
    }

    @VisibleForTesting
    public void fallbackToPstn(SMSDispatcher.SmsTracker smsTracker) {
        this.mSmsDispatchersController.sendRetrySms(smsTracker);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.internal.telephony.SMSDispatcher
    public boolean isCdmaMo() {
        return this.mSmsDispatchersController.isCdmaFormat(getFormat());
    }

    @VisibleForTesting
    public IImsSmsListener getSmsListener() {
        return this.mImsSmsListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logd(String str) {
        Rlog.d("ImsSmsDispatcher [" + getPhoneId(this.mPhone) + "]", str);
    }

    private void logi(String str) {
        Rlog.i("ImsSmsDispatcher [" + getPhoneId(this.mPhone) + "]", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logw(String str) {
        Rlog.w("ImsSmsDispatcher [" + getPhoneId(this.mPhone) + "]", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loge(String str) {
        Rlog.e("ImsSmsDispatcher [" + getPhoneId(this.mPhone) + "]", str);
    }

    private static String getPhoneId(Phone phone) {
        return phone != null ? Integer.toString(phone.getPhoneId()) : "?";
    }
}
