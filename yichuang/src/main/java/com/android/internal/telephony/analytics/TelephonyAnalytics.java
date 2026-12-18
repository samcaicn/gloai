package com.android.internal.telephony.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.DisconnectCause;
import android.telephony.ServiceState;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import com.android.internal.telephony.CallFailCause;
import com.android.internal.telephony.DisplayInfoController$$ExternalSyntheticLambda0;
import com.android.internal.telephony.IOplusGsmCdmaCallTracker;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.ServiceStateTracker;
import com.android.internal.telephony.analytics.TelephonyAnalytics;
import com.android.internal.telephony.nano.TelephonyProto;
import com.android.internal.telephony.uicc.IccRecords;
import com.android.internal.telephony.uicc.UiccCardApplication;
import com.android.internal.telephony.util.NetworkStackConstants;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class TelephonyAnalytics {
    protected static final int INVALID_SUB_ID = -1;
    private static final String TAG = "TelephonyAnalytics";
    protected CallAnalytics mCallAnalytics;
    protected CallAnalyticsProvider mCallAnalyticsProvider;
    protected Context mContext;
    protected Executor mExecutor;
    private ExecutorService mExecutorService;
    private final Handler mHandler;
    private final HandlerThread mHandlerThread;
    protected Phone mPhone;
    protected ServiceStateAnalytics mServiceStateAnalytics;
    protected ServiceStateAnalyticsProvider mServiceStateAnalyticsProvider;
    private final int mSlotIndex;
    protected SmsMmsAnalytics mSmsMmsAnalytics;
    protected SmsMmsAnalyticsProvider mSmsMmsAnalyticsProvider;
    protected int mSubId;
    protected SubscriptionManager mSubscriptionManager;
    protected final SubscriptionManager.OnSubscriptionsChangedListener mSubscriptionsChangeListener;
    protected TelephonyAnalyticsUtil mTelephonyAnalyticsUtil;

    public TelephonyAnalytics(Phone phone) {
        SubscriptionManager.OnSubscriptionsChangedListener onSubscriptionsChangedListener = new SubscriptionManager.OnSubscriptionsChangedListener() { // from class: com.android.internal.telephony.analytics.TelephonyAnalytics.1
            @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
            public void onSubscriptionsChanged() {
                int subId = TelephonyAnalytics.this.getSubId();
                TelephonyAnalytics telephonyAnalytics = TelephonyAnalytics.this;
                int i = telephonyAnalytics.mSubId;
                if (i == subId || subId == -1) {
                    return;
                }
                telephonyAnalytics.stopAnalytics(i);
                TelephonyAnalytics telephonyAnalytics2 = TelephonyAnalytics.this;
                telephonyAnalytics2.mSubId = subId;
                telephonyAnalytics2.startAnalytics(subId);
                Rlog.d(TelephonyAnalytics.TAG, "Started Listener, mSubId = " + TelephonyAnalytics.this.mSubId + "SlotId = " + TelephonyAnalytics.this.mSlotIndex);
            }
        };
        this.mSubscriptionsChangeListener = onSubscriptionsChangedListener;
        this.mPhone = phone;
        this.mContext = phone.getContext();
        this.mExecutor = new DisplayInfoController$$ExternalSyntheticLambda0();
        this.mSubscriptionManager = (SubscriptionManager) this.mContext.getSystemService(SubscriptionManager.class);
        int phoneId = this.mPhone.getPhoneId();
        this.mSlotIndex = phoneId;
        HandlerThread handlerThread = new HandlerThread(TelephonyAnalytics.class.getSimpleName());
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(handlerThread.getLooper());
        this.mExecutorService = Executors.newSingleThreadExecutor();
        this.mTelephonyAnalyticsUtil = TelephonyAnalyticsUtil.getInstance(this.mContext);
        initializeAnalyticsClasses();
        this.mCallAnalyticsProvider = new CallAnalyticsProvider(this.mTelephonyAnalyticsUtil, phoneId);
        this.mSmsMmsAnalyticsProvider = new SmsMmsAnalyticsProvider(this.mTelephonyAnalyticsUtil, phoneId);
        this.mServiceStateAnalyticsProvider = new ServiceStateAnalyticsProvider(this.mTelephonyAnalyticsUtil, phoneId);
        startAnalytics(this.mSubId);
        SubscriptionManager subscriptionManager = this.mSubscriptionManager;
        if (subscriptionManager != null) {
            subscriptionManager.addOnSubscriptionsChangedListener(this.mExecutor, onSubscriptionsChangedListener);
            Rlog.d(TAG, "stopped listener");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public int getSubId() {
        int i = -1;
        try {
            i = this.mSubscriptionManager.getActiveSubscriptionInfoForSimSlotIndex(this.mSlotIndex).getSubscriptionId();
            Rlog.d("TelephonyAnalyticsSubId", "SubId = " + i + "SlotIndex = " + this.mSlotIndex);
            return i;
        } catch (NullPointerException unused) {
            Rlog.e("TelephonyAnalyticsSubId", "Null Pointer Exception Caught");
            return i;
        }
    }

    private void initializeAnalyticsClasses() {
        this.mServiceStateAnalytics = new ServiceStateAnalytics(this.mExecutor);
        this.mSmsMmsAnalytics = new SmsMmsAnalytics();
        this.mCallAnalytics = new CallAnalytics();
    }

    protected void startAnalytics(int i) {
        if (i == -1) {
            Rlog.d("StartAnalytics", "Invalid SubId = -1");
        } else {
            this.mServiceStateAnalytics.registerMyListener(this.mContext, i);
        }
    }

    protected void stopAnalytics(int i) {
        ServiceStateAnalytics serviceStateAnalytics = this.mServiceStateAnalytics;
        if (serviceStateAnalytics != null) {
            serviceStateAnalytics.unregisterMyListener(i);
        }
    }

    public SmsMmsAnalytics getSmsMmsAnalytics() {
        return this.mSmsMmsAnalytics;
    }

    public CallAnalytics getCallAnalytics() {
        return this.mCallAnalytics;
    }

    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        printWriter.println("+    Telephony Analytics Report [2 months] [Slot ID = " + this.mSlotIndex + "]  +");
        printWriter.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        printWriter.println("Call Analytics Summary");
        Iterator<String> it = this.mCallAnalyticsProvider.aggregate().iterator();
        while (it.hasNext()) {
            printWriter.println("\t" + it.next());
        }
        printWriter.println("-----------------------------------------------");
        printWriter.println("SMS/MMS Analytics Summary");
        Iterator<String> it2 = this.mSmsMmsAnalyticsProvider.aggregate().iterator();
        while (it2.hasNext()) {
            printWriter.println("\t\t" + it2.next());
        }
        printWriter.println("-----------------------------------------------");
        this.mServiceStateAnalytics.recordCurrentStateBeforeDump();
        printWriter.println("Service State Analytics Summary ");
        Iterator<String> it3 = this.mServiceStateAnalyticsProvider.aggregate().iterator();
        while (it3.hasNext()) {
            printWriter.println("\t\t" + it3.next());
        }
        printWriter.println("-----------------------------------------------");
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class CallAnalytics {
        private static final String TAG = "CallAnalytics";
        private static final Map<Integer, String> sImsCodeMap;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
        private enum Status {
            SUCCESS("Success"),
            FAILURE("Failure");

            public String value;

            Status(String str) {
                this.value = str;
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
        private enum CallType {
            NORMAL_CALL("Normal Call"),
            SOS_CALL("SOS Call");

            public String value;

            CallType(String str) {
                this.value = str;
            }
        }

        public CallAnalytics() {
        }

        public void onCallTerminated(boolean z, boolean z2, int i, int i2, int i3) {
            String str;
            String disconnectCause;
            String str2;
            if (z) {
                str = CallType.SOS_CALL.value;
            } else {
                str = CallType.NORMAL_CALL.value;
            }
            String str3 = str;
            if (z2) {
                disconnectCause = sImsCodeMap.getOrDefault(Integer.valueOf(i3), "UNKNOWN_REJECT_CAUSE");
                if (disconnectCause.equals("UNKNOWN_REJECT_CAUSE")) {
                    Rlog.d(TAG, "UNKNOWN_REJECT_CAUSE: " + i3);
                }
                if (i3 == 501 || i3 == 510) {
                    str2 = Status.SUCCESS.value;
                } else {
                    str2 = Status.FAILURE.value;
                }
            } else {
                disconnectCause = DisconnectCause.toString(i3);
                if (i3 == 3 || i3 == 2) {
                    str2 = Status.SUCCESS.value;
                } else {
                    str2 = Status.FAILURE.value;
                }
            }
            sendDataToProvider(str3, str2, i2, i, TelephonyManager.getNetworkTypeName(i), i3, disconnectCause);
        }

        private void sendDataToProvider(final String str, final String str2, final int i, final int i2, final String str3, final int i3, final String str4) {
            TelephonyAnalytics.this.mExecutorService.execute(new Runnable() { // from class: com.android.internal.telephony.analytics.TelephonyAnalytics$CallAnalytics$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    TelephonyAnalytics.CallAnalytics.this.lambda$sendDataToProvider$0(str, str2, i, str3, str4, i3, i2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$sendDataToProvider$0(String str, String str2, int i, String str3, String str4, int i2, int i3) {
            TelephonyAnalytics.this.mCallAnalyticsProvider.insertDataToDb(str, str2, i, str3, str4);
            Rlog.d(TAG, new ArrayList(List.of(str, str2, str4, "(" + i2 + ")", str3, "(" + i3 + ")", Integer.toString(i))).toString());
        }

        static {
            HashMap hashMap = new HashMap();
            sImsCodeMap = hashMap;
            hashMap.put(0, "CODE_UNSPECIFIED");
            hashMap.put(101, "CODE_LOCAL_ILLEGAL_ARGUMENT");
            hashMap.put(102, "CODE_LOCAL_ILLEGAL_STATE");
            hashMap.put(Integer.valueOf(IOplusGsmCdmaCallTracker.EVENT_ACCEPT_COMPLETE), "CODE_LOCAL_INTERNAL_ERROR");
            hashMap.put(106, "CODE_LOCAL_IMS_SERVICE_DOWN");
            hashMap.put(107, "CODE_LOCAL_NO_PENDING_CALL");
            hashMap.put(108, "CODE_LOCAL_ENDED_BY_CONFERENCE_MERGE");
            hashMap.put(111, "CODE_LOCAL_POWER_OFF");
            hashMap.put(Integer.valueOf(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_APN_TYPE_CONFLICT), "CODE_LOCAL_LOW_BATTERY");
            hashMap.put(Integer.valueOf(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_EMM_ACCESS_BARRED_INFINITE_RETRY), "CODE_LOCAL_NETWORK_NO_SERVICE");
            hashMap.put(Integer.valueOf(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_AUTH_FAILURE_ON_EMERGENCY_CALL), "CODE_LOCAL_NETWORK_NO_LTE_COVERAGE");
            hashMap.put(Integer.valueOf(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_INVALID_DNS_ADDR), "CODE_LOCAL_NETWORK_ROAMING");
            hashMap.put(Integer.valueOf(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_INVALID_PCSCF_OR_DNS_ADDRESS), "CODE_LOCAL_NETWORK_IP_CHANGED");
            hashMap.put(131, "CODE_LOCAL_SERVICE_UNAVAILABLE");
            hashMap.put(Integer.valueOf(UiccCardApplication.AUTH_CONTEXT_GBA_BOOTSTRAP), "CODE_LOCAL_NOT_REGISTERED");
            hashMap.put(141, "CODE_LOCAL_CALL_EXCEEDED");
            hashMap.put(142, "CODE_LOCAL_CALL_BUSY");
            hashMap.put(143, "CODE_LOCAL_CALL_DECLINE");
            hashMap.put(144, "CODE_LOCAL_CALL_VCC_ON_PROGRESSING");
            hashMap.put(145, "CODE_LOCAL_CALL_RESOURCE_RESERVATION_FAILED");
            hashMap.put(146, "CODE_LOCAL_CALL_CS_RETRY_REQUIRED");
            hashMap.put(147, "CODE_LOCAL_CALL_VOLTE_RETRY_REQUIRED");
            hashMap.put(148, "CODE_LOCAL_CALL_TERMINATED");
            hashMap.put(149, "CODE_LOCAL_HO_NOT_FEASIBLE");
            hashMap.put(Integer.valueOf(IccRecords.EVENT_SET_SMSS_RECORD_DONE), "CODE_TIMEOUT_1XX_WAITING");
            hashMap.put(202, "CODE_TIMEOUT_NO_ANSWER");
            hashMap.put(203, "CODE_TIMEOUT_NO_ANSWER_CALL_UPDATE");
            hashMap.put(240, "CODE_CALL_BARRED");
            hashMap.put(Integer.valueOf(CallFailCause.FDN_BLOCKED), "CODE_FDN_BLOCKED");
            hashMap.put(Integer.valueOf(CallFailCause.IMEI_NOT_ACCEPTED), "CODE_IMEI_NOT_ACCEPTED");
            hashMap.put(Integer.valueOf(CallFailCause.DIAL_MODIFIED_TO_USSD), "CODE_DIAL_MODIFIED_TO_USSD");
            hashMap.put(Integer.valueOf(CallFailCause.DIAL_MODIFIED_TO_SS), "CODE_DIAL_MODIFIED_TO_SS");
            hashMap.put(Integer.valueOf(CallFailCause.DIAL_MODIFIED_TO_DIAL), "CODE_DIAL_MODIFIED_TO_DIAL");
            hashMap.put(Integer.valueOf(CallFailCause.RADIO_OFF), "CODE_DIAL_MODIFIED_TO_DIAL_VIDEO");
            hashMap.put(248, "CODE_DIAL_VIDEO_MODIFIED_TO_DIAL");
            hashMap.put(Integer.valueOf(CallFailCause.NO_VALID_SIM), "CODE_DIAL_VIDEO_MODIFIED_TO_DIAL_VIDEO");
            hashMap.put(Integer.valueOf(CallFailCause.RADIO_INTERNAL_ERROR), "CODE_DIAL_VIDEO_MODIFIED_TO_SS");
            hashMap.put(Integer.valueOf(CallFailCause.NETWORK_RESP_TIMEOUT), "CODE_DIAL_VIDEO_MODIFIED_TO_USSD");
            hashMap.put(321, "CODE_SIP_REDIRECTED");
            hashMap.put(331, "CODE_SIP_BAD_REQUEST");
            hashMap.put(332, "CODE_SIP_FORBIDDEN");
            hashMap.put(333, "CODE_SIP_NOT_FOUND");
            hashMap.put(334, "CODE_SIP_NOT_SUPPORTED");
            hashMap.put(335, "CODE_SIP_REQUEST_TIMEOUT");
            hashMap.put(336, "CODE_SIP_TEMPRARILY_UNAVAILABLE");
            hashMap.put(337, "CODE_SIP_BAD_ADDRESS");
            hashMap.put(338, "CODE_SIP_BUSY");
            hashMap.put(339, "CODE_SIP_REQUEST_CANCELLED");
            hashMap.put(340, "CODE_SIP_NOT_ACCEPTABLE");
            hashMap.put(341, "CODE_SIP_NOT_REACHABLE");
            hashMap.put(342, "CODE_SIP_CLIENT_ERROR");
            hashMap.put(343, "CODE_SIP_TRANSACTION_DOES_NOT_EXIST");
            hashMap.put(351, "CODE_SIP_SERVER_INTERNAL_ERROR");
            hashMap.put(352, "CODE_SIP_SERVICE_UNAVAILABLE");
            hashMap.put(353, "CODE_SIP_SERVER_TIMEOUT");
            hashMap.put(354, "CODE_SIP_SERVER_ERROR");
            hashMap.put(361, "CODE_SIP_USER_REJECTED");
            hashMap.put(362, "CODE_SIP_GLOBAL_ERROR");
            hashMap.put(363, "CODE_EMERGENCY_TEMP_FAILURE");
            hashMap.put(364, "CODE_EMERGENCY_PERM_FAILURE");
            hashMap.put(365, "CODE_SIP_USER_MARKED_UNWANTED");
            hashMap.put(366, "CODE_SIP_METHOD_NOT_ALLOWED");
            hashMap.put(367, "CODE_SIP_PROXY_AUTHENTICATION_REQUIRED");
            hashMap.put(368, "CODE_SIP_REQUEST_ENTITY_TOO_LARGE");
            hashMap.put(369, "CODE_SIP_REQUEST_URI_TOO_LARGE");
            hashMap.put(370, "CODE_SIP_EXTENSION_REQUIRED");
            hashMap.put(371, "CODE_SIP_INTERVAL_TOO_BRIEF");
            hashMap.put(372, "CODE_SIP_CALL_OR_TRANS_DOES_NOT_EXIST");
            hashMap.put(373, "CODE_SIP_LOOP_DETECTED");
            hashMap.put(374, "CODE_SIP_TOO_MANY_HOPS");
            hashMap.put(376, "CODE_SIP_AMBIGUOUS");
            hashMap.put(377, "CODE_SIP_REQUEST_PENDING");
            hashMap.put(378, "CODE_SIP_UNDECIPHERABLE");
            hashMap.put(401, "CODE_MEDIA_INIT_FAILED");
            hashMap.put(402, "CODE_MEDIA_NO_DATA");
            hashMap.put(403, "CODE_MEDIA_NOT_ACCEPTABLE");
            hashMap.put(404, "CODE_MEDIA_UNSPECIFIED");
            hashMap.put(501, "CODE_USER_TERMINATED");
            hashMap.put(502, "CODE_USER_NOANSWER");
            hashMap.put(503, "CODE_USER_IGNORE");
            hashMap.put(504, "CODE_USER_DECLINE");
            hashMap.put(505, "CODE_LOW_BATTERY");
            hashMap.put(506, "CODE_BLACKLISTED_CALL_ID");
            hashMap.put(510, "CODE_USER_TERMINATED_BY_REMOTE");
            hashMap.put(511, "CODE_USER_REJECTED_SESSION_MODIFICATION");
            hashMap.put(512, "CODE_USER_CANCELLED_SESSION_MODIFICATION");
            hashMap.put(1517, "CODE_SESSION_MODIFICATION_FAILED");
            hashMap.put(801, "CODE_UT_NOT_SUPPORTED");
            hashMap.put(802, "CODE_UT_SERVICE_UNAVAILABLE");
            hashMap.put(803, "CODE_UT_OPERATION_NOT_ALLOWED");
            hashMap.put(804, "CODE_UT_NETWORK_ERROR");
            hashMap.put(821, "CODE_UT_CB_PASSWORD_MISMATCH");
            hashMap.put(822, "CODE_UT_SS_MODIFIED_TO_DIAL");
            hashMap.put(823, "CODE_UT_SS_MODIFIED_TO_USSD");
            hashMap.put(824, "CODE_UT_SS_MODIFIED_TO_SS");
            hashMap.put(825, "CODE_UT_SS_MODIFIED_TO_DIAL_VIDEO");
            hashMap.put(901, "CODE_ECBM_NOT_SUPPORTED");
            hashMap.put(902, "CODE_MULTIENDPOINT_NOT_SUPPORTED");
            hashMap.put(1000, "CODE_REGISTRATION_ERROR");
            hashMap.put(1014, "CODE_ANSWERED_ELSEWHERE");
            hashMap.put(1015, "CODE_CALL_PULL_OUT_OF_SYNC");
            hashMap.put(1016, "CODE_CALL_END_CAUSE_CALL_PULL");
            hashMap.put(1100, "CODE_CALL_DROP_IWLAN_TO_LTE_UNAVAILABLE");
            hashMap.put(1017, "CODE_REJECTED_ELSEWHERE");
            hashMap.put(Integer.valueOf(CallFailCause.LOCAL_ILLEGAL_STATE), "CODE_SUPP_SVC_FAILED");
            hashMap.put(Integer.valueOf(CallFailCause.LOCAL_INTERNAL_ERROR), "CODE_SUPP_SVC_CANCELLED");
            hashMap.put(Integer.valueOf(CallFailCause.LOCAL_IMS_SERVICE_DOWN), "CODE_SUPP_SVC_REINVITE_COLLISION");
            hashMap.put(Integer.valueOf(CallFailCause.SIP_REDIRECTED), "CODE_IWLAN_DPD_FAILURE");
            hashMap.put(Integer.valueOf(CallFailCause.MEDIA_INIT_FAILED), "CODE_EPDG_TUNNEL_ESTABLISH_FAILURE");
            hashMap.put(Integer.valueOf(CallFailCause.MEDIA_NO_DATA), "CODE_EPDG_TUNNEL_REKEY_FAILURE");
            hashMap.put(Integer.valueOf(CallFailCause.MEDIA_NOT_ACCEPTABLE), "CODE_EPDG_TUNNEL_LOST_CONNECTION");
            hashMap.put(Integer.valueOf(CallFailCause.MEDIA_UNSPECIFIED), "CODE_MAXIMUM_NUMBER_OF_CALLS_REACHED");
            hashMap.put(1404, "CODE_REMOTE_CALL_DECLINE");
            hashMap.put(1405, "CODE_DATA_LIMIT_REACHED");
            hashMap.put(1406, "CODE_DATA_DISABLED");
            hashMap.put(1407, "CODE_WIFI_LOST");
            hashMap.put(1408, "CODE_IKEV2_AUTH_FAILURE");
            hashMap.put(1500, "CODE_RADIO_OFF");
            hashMap.put(Integer.valueOf(CallFailCause.USER_NOANSWER), "CODE_NO_VALID_SIM");
            hashMap.put(Integer.valueOf(CallFailCause.USER_IGNORE), "CODE_RADIO_INTERNAL_ERROR");
            hashMap.put(Integer.valueOf(CallFailCause.USER_DECLINE), "CODE_NETWORK_RESP_TIMEOUT");
            hashMap.put(Integer.valueOf(CallFailCause.LOW_BATTERY), "CODE_NETWORK_REJECT");
            hashMap.put(Integer.valueOf(CallFailCause.BLACKLISTED_CALL_ID), "CODE_RADIO_ACCESS_FAILURE");
            hashMap.put(1506, "CODE_RADIO_LINK_FAILURE");
            hashMap.put(1507, "CODE_RADIO_LINK_LOST");
            hashMap.put(1508, "CODE_RADIO_UPLINK_FAILURE");
            hashMap.put(1509, "CODE_RADIO_SETUP_FAILURE");
            hashMap.put(Integer.valueOf(CallFailCause.USER_TERMINATED_BY_REMOTE), "CODE_RADIO_RELEASE_NORMAL");
            hashMap.put(1511, "CODE_RADIO_RELEASE_ABNORMAL");
            hashMap.put(1512, "CODE_ACCESS_CLASS_BLOCKED");
            hashMap.put(1513, "CODE_NETWORK_DETACH");
            hashMap.put(1514, "CODE_SIP_ALTERNATE_EMERGENCY_CALL");
            hashMap.put(1515, "CODE_UNOBTAINABLE_NUMBER");
            hashMap.put(1516, "CODE_NO_CSFB_IN_CS_ROAM");
            hashMap.put(1600, "CODE_REJECT_UNKNOWN");
            hashMap.put(1601, "CODE_REJECT_ONGOING_CALL_WAITING_DISABLED");
            hashMap.put(1602, "CODE_REJECT_CALL_ON_OTHER_SUB");
            hashMap.put(1603, "CODE_REJECT_1X_COLLISION");
            hashMap.put(1604, "CODE_REJECT_SERVICE_NOT_REGISTERED");
            hashMap.put(1605, "CODE_REJECT_CALL_TYPE_NOT_ALLOWED");
            hashMap.put(1606, "CODE_REJECT_ONGOING_E911_CALL");
            hashMap.put(1607, "CODE_REJECT_ONGOING_CALL_SETUP");
            hashMap.put(1608, "CODE_REJECT_MAX_CALL_LIMIT_REACHED");
            hashMap.put(1609, "CODE_REJECT_UNSUPPORTED_SIP_HEADERS");
            hashMap.put(1610, "CODE_REJECT_UNSUPPORTED_SDP_HEADERS");
            hashMap.put(1611, "CODE_REJECT_ONGOING_CALL_TRANSFER");
            hashMap.put(1612, "CODE_REJECT_INTERNAL_ERROR");
            hashMap.put(1613, "CODE_REJECT_QOS_FAILURE");
            hashMap.put(1614, "CODE_REJECT_ONGOING_HANDOVER");
            hashMap.put(1615, "CODE_REJECT_VT_TTY_NOT_ALLOWED");
            hashMap.put(1616, "CODE_REJECT_ONGOING_CALL_UPGRADE");
            hashMap.put(1617, "CODE_REJECT_CONFERENCE_TTY_NOT_ALLOWED");
            hashMap.put(1618, "CODE_REJECT_ONGOING_CONFERENCE_CALL");
            hashMap.put(1619, "CODE_REJECT_VT_AVPF_NOT_ALLOWED");
            hashMap.put(1620, "CODE_REJECT_ONGOING_ENCRYPTED_CALL");
            hashMap.put(1621, "CODE_REJECT_ONGOING_CS_CALL");
            hashMap.put(1624, "CODE_NETWORK_CONGESTION");
            hashMap.put(3001, "CODE_RETRY_ON_IMS_WITHOUT_RTT");
            hashMap.put(Integer.valueOf(CallFailCause.OEM_CAUSE_1), "CODE_OEM_CAUSE_1");
            hashMap.put(Integer.valueOf(CallFailCause.OEM_CAUSE_2), "CODE_OEM_CAUSE_2");
            hashMap.put(Integer.valueOf(CallFailCause.OEM_CAUSE_3), "CODE_OEM_CAUSE_3");
            hashMap.put(Integer.valueOf(CallFailCause.OEM_CAUSE_4), "CODE_OEM_CAUSE_4");
            hashMap.put(Integer.valueOf(CallFailCause.OEM_CAUSE_5), "CODE_OEM_CAUSE_5");
            hashMap.put(Integer.valueOf(CallFailCause.OEM_CAUSE_6), "CODE_OEM_CAUSE_6");
            hashMap.put(Integer.valueOf(CallFailCause.OEM_CAUSE_7), "CODE_OEM_CAUSE_7");
            hashMap.put(Integer.valueOf(CallFailCause.OEM_CAUSE_8), "CODE_OEM_CAUSE_8");
            hashMap.put(Integer.valueOf(CallFailCause.OEM_CAUSE_9), "CODE_OEM_CAUSE_9");
            hashMap.put(Integer.valueOf(CallFailCause.OEM_CAUSE_10), "CODE_OEM_CAUSE_10");
            hashMap.put(Integer.valueOf(CallFailCause.OEM_CAUSE_11), "CODE_OEM_CAUSE_11");
            hashMap.put(Integer.valueOf(CallFailCause.OEM_CAUSE_12), "CODE_OEM_CAUSE_12");
            hashMap.put(Integer.valueOf(CallFailCause.OEM_CAUSE_13), "CODE_OEM_CAUSE_13");
            hashMap.put(Integer.valueOf(CallFailCause.OEM_CAUSE_14), "CODE_OEM_CAUSE_14");
            hashMap.put(Integer.valueOf(CallFailCause.OEM_CAUSE_15), "CODE_OEM_CAUSE_15");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class ServiceStateAnalytics extends TelephonyCallback implements TelephonyCallback.ServiceStateListener {
        private static final String TAG = ServiceStateAnalytics.class.getSimpleName();
        private final BroadcastReceiver mBroadcastReceiver;
        private final Executor mExecutor;
        private final AtomicReference<TimeStampedServiceState> mLastState = new AtomicReference<>(null);
        private TelephonyManager mTelephonyManager;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
        public enum DeviceStatus {
            APM,
            CELLULAR_OOS_WITH_IWLAN,
            NO_NETWORK_COVERAGE,
            SIM_ABSENT,
            IN_SERVICE
        }

        protected ServiceStateAnalytics(Executor executor) {
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.internal.telephony.analytics.TelephonyAnalytics.ServiceStateAnalytics.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    ServiceStateAnalytics.this.getTimeMillis();
                    if (intent.getAction().equals("android.telephony.action.SIM_CARD_STATE_CHANGED") && intent.getIntExtra("android.telephony.extra.SIM_STATE", 0) == 1) {
                        Rlog.d("AnkitSimAbsent", "Sim is Absent");
                        ServiceStateAnalytics.this.logSimAbsentState();
                    }
                }
            };
            this.mBroadcastReceiver = broadcastReceiver;
            this.mExecutor = executor;
            TelephonyAnalytics.this.mContext.registerReceiver(broadcastReceiver, new IntentFilter("android.telephony.action.SIM_CARD_STATE_CHANGED"));
        }

        @Override // android.telephony.TelephonyCallback.ServiceStateListener
        public void onServiceStateChanged(@NonNull ServiceState serviceState) {
            final int dataRegState = serviceState.getDataRegState();
            final int voiceRegState = serviceState.getVoiceRegState();
            final int rilVoiceRadioTechnology = serviceState.getRilVoiceRadioTechnology();
            final int rilDataRadioTechnology = serviceState.getRilDataRadioTechnology();
            TelephonyAnalytics.this.mExecutorService.execute(new Runnable() { // from class: com.android.internal.telephony.analytics.TelephonyAnalytics$ServiceStateAnalytics$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    TelephonyAnalytics.ServiceStateAnalytics.this.lambda$onServiceStateChanged$0(dataRegState, voiceRegState, rilVoiceRadioTechnology, rilDataRadioTechnology);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: logServiceState, reason: merged with bridge method [inline-methods] */
        public void lambda$onServiceStateChanged$0(int i, int i2, int i3, int i4) {
            long timeMillis = getTimeMillis();
            String rilRadioTechnologyToString = ServiceState.rilRadioTechnologyToString(i3);
            String rilRadioTechnologyToString2 = ServiceState.rilRadioTechnologyToString(i4);
            if (isAirplaneModeOn()) {
                if (i4 == 18 && i == 0) {
                    logOosWithIwlan(timeMillis);
                    return;
                } else {
                    logAirplaneModeServiceState(timeMillis);
                    return;
                }
            }
            if (i3 == 0 && i4 == 0) {
                logNoNetworkCoverage(timeMillis);
                return;
            }
            if (i3 != 0 && i4 == 0) {
                if (i2 == 0) {
                    logInServiceData(rilRadioTechnologyToString, timeMillis);
                    return;
                } else {
                    logNoNetworkCoverage(timeMillis);
                    return;
                }
            }
            if (i3 != 0) {
                if (i == 0 || i2 == 0) {
                    logInServiceData(rilRadioTechnologyToString, timeMillis);
                    return;
                } else {
                    logNoNetworkCoverage(timeMillis);
                    return;
                }
            }
            if (i != 0) {
                logNoNetworkCoverage(timeMillis);
            } else if (i4 == 18) {
                logOosWithIwlan(timeMillis);
            } else {
                logInServiceData(rilRadioTechnologyToString2, timeMillis);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void logSimAbsentState() {
            long timeMillis = getTimeMillis();
            setCurrentStateAndAddLastState(new TimeStampedServiceState(TelephonyAnalytics.this.mSlotIndex, "NA", DeviceStatus.SIM_ABSENT.name(), timeMillis), timeMillis);
        }

        private void logOosWithIwlan(long j) {
            setCurrentStateAndAddLastState(new TimeStampedServiceState(TelephonyAnalytics.this.mSlotIndex, "NA", DeviceStatus.CELLULAR_OOS_WITH_IWLAN.name(), j), j);
        }

        private void logAirplaneModeServiceState(long j) {
            setCurrentStateAndAddLastState(new TimeStampedServiceState(TelephonyAnalytics.this.mSlotIndex, "NA", DeviceStatus.APM.name(), j), j);
        }

        private void logNoNetworkCoverage(long j) {
            setCurrentStateAndAddLastState(new TimeStampedServiceState(TelephonyAnalytics.this.mSlotIndex, "NA", DeviceStatus.NO_NETWORK_COVERAGE.name(), j), j);
        }

        private void logInServiceData(String str, long j) {
            setCurrentStateAndAddLastState(new TimeStampedServiceState(TelephonyAnalytics.this.mSlotIndex, str, DeviceStatus.IN_SERVICE.name(), j), j);
        }

        private void setCurrentStateAndAddLastState(TimeStampedServiceState timeStampedServiceState, long j) {
            addData(this.mLastState.getAndSet(timeStampedServiceState), j);
        }

        private void addData(TimeStampedServiceState timeStampedServiceState, long j) {
            if (timeStampedServiceState != null && j - timeStampedServiceState.mTimestampStart >= 10000) {
                Rlog.d(TAG, "Last State = " + timeStampedServiceState.toString() + "End = " + j);
                TelephonyAnalytics.this.mServiceStateAnalyticsProvider.insertDataToDb(timeStampedServiceState, j);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void recordCurrentStateBeforeDump() {
            long timeMillis = getTimeMillis();
            Rlog.d("RecordingStateBDump", "Recording " + timeMillis);
            TimeStampedServiceState timeStampedServiceState = this.mLastState.get();
            this.mLastState.set(createCopyWithUpdatedTimestamp(timeStampedServiceState));
            addData(timeStampedServiceState, timeMillis);
        }

        private TimeStampedServiceState createCopyWithUpdatedTimestamp(TimeStampedServiceState timeStampedServiceState) {
            if (timeStampedServiceState == null) {
                return null;
            }
            return new TimeStampedServiceState(timeStampedServiceState.mSlotIndex, timeStampedServiceState.mRAT, timeStampedServiceState.mDeviceStatus, getTimeMillis());
        }

        private boolean isAirplaneModeOn() {
            return Settings.Global.getInt(TelephonyAnalytics.this.mContext.getContentResolver(), "airplane_mode_on", 0) != 0;
        }

        protected long getTimeMillis() {
            return SystemClock.elapsedRealtime();
        }

        void registerMyListener(Context context, int i) {
            try {
                TelephonyManager createForSubscriptionId = ((TelephonyManager) context.getSystemService(TelephonyManager.class)).createForSubscriptionId(i);
                this.mTelephonyManager = createForSubscriptionId;
                createForSubscriptionId.registerTelephonyCallback(this.mExecutor, this);
            } catch (NullPointerException e) {
                log("Null pointer exception caught " + e);
            }
        }

        void unregisterMyListener(int i) {
            this.mTelephonyManager.unregisterTelephonyCallback(this);
        }

        private void log(String str) {
            Rlog.d(ServiceStateAnalytics.class.getSimpleName(), str);
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
        public static class TimeStampedServiceState {
            protected final String mDeviceStatus;
            protected final String mRAT;
            protected final int mSlotIndex;
            protected final long mTimestampStart;

            public TimeStampedServiceState(int i, String str, String str2, long j) {
                this.mSlotIndex = i;
                this.mRAT = str;
                this.mDeviceStatus = str2;
                this.mTimestampStart = j;
            }

            public String toString() {
                return "SlotIndex = " + this.mSlotIndex + " RAT = " + this.mRAT + " DeviceStatus = " + this.mDeviceStatus + "TimeStampStart = " + this.mTimestampStart;
            }

            public int getSlotIndex() {
                return this.mSlotIndex;
            }

            public long getTimestampStart() {
                return this.mTimestampStart;
            }

            public String getDeviceStatus() {
                return this.mDeviceStatus;
            }

            public String getRAT() {
                return this.mRAT;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class SmsMmsAnalytics {
        private static final String TAG = "SmsMmsAnalytics";

        private static int getIncomingError(int i) {
            if (i == -1 || i == 1) {
                return 0;
            }
            if (i != 3) {
                return i != 4 ? 1 : 3;
            }
            return 2;
        }

        public SmsMmsAnalytics() {
        }

        public void onOutgoingSms(boolean z, int i) {
            Rlog.d(TAG, "Is Over Ims = " + z + " sendErrorCode = " + i + "SlotInfo =" + TelephonyAnalytics.this.mSlotIndex);
            logOutgoingSms(z, i);
        }

        public void onIncomingSmsSuccess(int i) {
            Rlog.d(TAG, " smsSource = " + i);
            logIncomingSms(i, "Success", "NA");
        }

        public void onDroppedIncomingMultipartSms() {
            sendDataToProvider("Failure", "SMS Incoming", ServiceState.rilRadioTechnologyToString(0), "INCOMING_SMS__ERROR__SMS_ERROR_GENERIC");
        }

        public void onIncomingSmsError(int i, int i2) {
            String incomingSmsErrorString = getIncomingSmsErrorString(i2);
            logIncomingSms(i, "Failure", incomingSmsErrorString);
            Rlog.d(TAG, " smsSource = " + i + "Result = " + i2 + "IncomingError = " + incomingSmsErrorString + "(" + getIncomingError(i2) + ")");
        }

        private void logOutgoingSms(boolean z, int i) {
            String str = i == 0 ? "Success" : "Failure";
            try {
                int rat = getRat(z);
                String networkTypeName = TelephonyManager.getNetworkTypeName(rat);
                String smsFailureReasonString = str.equals("Success") ? "NA" : getSmsFailureReasonString(i);
                Rlog.d(TAG, "SlotInfo = " + TelephonyAnalytics.this.mSlotIndex + " Type = SMS Outgoing Status = " + str + "RAT " + networkTypeName + " " + rat + "Failure Reason = " + smsFailureReasonString);
                sendDataToProvider(str, "SMS Outgoing", networkTypeName, smsFailureReasonString);
            } catch (Exception e) {
                Rlog.d(TAG, "Error in SmsLogs" + e);
            }
        }

        private void logIncomingSms(int i, String str, String str2) {
            try {
                int rat = getRat(i);
                String networkTypeName = TelephonyManager.getNetworkTypeName(rat);
                sendDataToProvider(str, "SMS Incoming", networkTypeName, str2);
                Rlog.d(TAG, "SlotInfo =" + TelephonyAnalytics.this.mSlotIndex + " Type = SMS Incoming Status = " + str + " RAT " + networkTypeName + " (" + rat + " ) Failure Reason = " + str2);
            } catch (Exception e) {
                Rlog.e(TAG, "Exception = " + e);
            }
        }

        private void sendDataToProvider(final String str, final String str2, final String str3, final String str4) {
            TelephonyAnalytics.this.mExecutorService.execute(new Runnable() { // from class: com.android.internal.telephony.analytics.TelephonyAnalytics$SmsMmsAnalytics$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    TelephonyAnalytics.SmsMmsAnalytics.this.lambda$sendDataToProvider$0(str, str2, str3, str4);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$sendDataToProvider$0(String str, String str2, String str3, String str4) {
            TelephonyAnalytics.this.mSmsMmsAnalyticsProvider.insertDataToDb(str, str2, str3, str4);
        }

        private static String getIncomingSmsErrorString(int i) {
            if (i == -1 || i == 1) {
                return "INCOMING_SMS__ERROR__SMS_SUCCESS";
            }
            if (i == 3) {
                return "INCOMING_SMS__ERROR__SMS_ERROR_NO_MEMORY";
            }
            if (i == 4) {
                return "INCOMING_SMS__ERROR__SMS_ERROR_NOT_SUPPORTED";
            }
            return "INCOMING_SMS__ERROR__SMS_ERROR_GENERIC";
        }

        @Nullable
        private ServiceState getServiceState() {
            Phone phone = TelephonyAnalytics.this.mPhone;
            if (phone.getPhoneType() == 5) {
                phone = TelephonyAnalytics.this.mPhone.getDefaultPhone();
            }
            ServiceStateTracker serviceStateTracker = phone.getServiceStateTracker();
            if (serviceStateTracker != null) {
                return serviceStateTracker.getServiceState();
            }
            return null;
        }

        private int getRat(int i) {
            if (i == 2) {
                return 0;
            }
            return getRat(i == 1);
        }

        private int getRat(boolean z) {
            if (z && TelephonyAnalytics.this.mPhone.getImsRegistrationTech() == 1) {
                return 18;
            }
            ServiceState serviceState = getServiceState();
            if (serviceState != null) {
                return serviceState.getVoiceNetworkType();
            }
            return 0;
        }

        private String getSmsFailureReasonString(int i) {
            switch (i) {
                case 0:
                    return "RESULT_ERROR_NONE";
                case 1:
                    return "RESULT_ERROR_GENERIC_FAILURE";
                case 2:
                    return "RESULT_ERROR_RADIO_OFF";
                case 3:
                    return "RESULT_ERROR_NULL_PDU";
                case 4:
                    return "RESULT_ERROR_NO_SERVICE";
                case 5:
                    return "RESULT_ERROR_LIMIT_EXCEEDED";
                case 6:
                    return "RESULT_ERROR_FDN_CHECK_FAILURE";
                case 7:
                    return "RESULT_ERROR_SHORT_CODE_NOT_ALLOWED";
                case 8:
                    return "RESULT_ERROR_SHORT_CODE_NEVER_ALLOWED";
                case 9:
                    return "RESULT_RADIO_NOT_AVAILABLE";
                case 10:
                    return "RESULT_NETWORK_REJECT";
                case 11:
                    return "RESULT_INVALID_ARGUMENTS";
                case 12:
                    return "RESULT_INVALID_STATE";
                case 13:
                    return "RESULT_NO_MEMORY";
                case 14:
                    return "RESULT_INVALID_SMS_FORMAT";
                case 15:
                    return "RESULT_SYSTEM_ERROR";
                case 16:
                    return "RESULT_MODEM_ERROR";
                case 17:
                    return "RESULT_NETWORK_ERROR";
                default:
                    switch (i) {
                        case 19:
                            return "RESULT_INVALID_SMSC_ADDRESS";
                        case 20:
                            return "RESULT_OPERATION_NOT_ALLOWED";
                        case 21:
                            return "RESULT_INTERNAL_ERROR";
                        case 22:
                            return "RESULT_NO_RESOURCES";
                        case 23:
                            return "RESULT_CANCELLED";
                        case 24:
                            return "RESULT_REQUEST_NOT_SUPPORTED";
                        case 25:
                            return "RESULT_NO_BLUETOOTH_SERVICE";
                        case 26:
                            return "RESULT_INVALID_BLUETOOTH_ADDRESS";
                        case 27:
                            return "RESULT_BLUETOOTH_DISCONNECTED";
                        case 28:
                            return "RESULT_UNEXPECTED_EVENT_STOP_SENDING";
                        case 29:
                            return "RESULT_SMS_BLOCKED_DURING_EMERGENCY";
                        case 30:
                            return "RESULT_SMS_SEND_RETRY_FAILED";
                        case 31:
                            return "RESULT_REMOTE_EXCEPTION";
                        case 32:
                            return "RESULT_NO_DEFAULT_SMS_APP";
                        case 33:
                            return "RESULT_USER_NOT_ALLOWED";
                        default:
                            switch (i) {
                                case 100:
                                    return "RESULT_RIL_RADIO_NOT_AVAILABLE";
                                case 101:
                                    return "RESULT_RIL_SMS_SEND_FAIL_RETRY";
                                case 102:
                                    return "RESULT_RIL_NETWORK_REJECT";
                                case IOplusGsmCdmaCallTracker.EVENT_ACCEPT_COMPLETE /* 103 */:
                                    return "RESULT_RIL_INVALID_STATE";
                                case 104:
                                    return "RESULT_RIL_INVALID_ARGUMENTS";
                                case 105:
                                    return "RESULT_RIL_NO_MEMORY";
                                case 106:
                                    return "RESULT_RIL_REQUEST_RATE_LIMITED";
                                case 107:
                                    return "RESULT_RIL_INVALID_SMS_FORMAT";
                                case 108:
                                    return "RESULT_RIL_SYSTEM_ERR";
                                case 109:
                                    return "RESULT_RIL_ENCODING_ERR";
                                case 110:
                                    return "RESULT_RIL_INVALID_SMSC_ADDRESS";
                                case 111:
                                    return "RESULT_RIL_MODEM_ERR";
                                case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_APN_TYPE_CONFLICT /* 112 */:
                                    return "RESULT_RIL_NETWORK_ERR";
                                case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_INVALID_PCSCF_ADDR /* 113 */:
                                    return "RESULT_RIL_INTERNAL_ERR";
                                case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_INTERNAL_CALL_PREEMPT_BY_HIGH_PRIO_APN /* 114 */:
                                    return "RESULT_RIL_REQUEST_NOT_SUPPORTED";
                                case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_EMM_ACCESS_BARRED /* 115 */:
                                    return "RESULT_RIL_INVALID_MODEM_STATE";
                                case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_EMERGENCY_IFACE_ONLY /* 116 */:
                                    return "RESULT_RIL_NETWORK_NOT_READY";
                                case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_IFACE_MISMATCH /* 117 */:
                                    return "RESULT_RIL_OPERATION_NOT_ALLOWED";
                                case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_COMPANION_IFACE_IN_USE /* 118 */:
                                    return "RESULT_RIL_NO_RESOURCES";
                                case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_IP_ADDRESS_MISMATCH /* 119 */:
                                    return "RESULT_RIL_CANCELLED";
                                case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_IFACE_AND_POL_FAMILY_MISMATCH /* 120 */:
                                    return "RESULT_RIL_SIM_ABSENT";
                                case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_EMM_ACCESS_BARRED_INFINITE_RETRY /* 121 */:
                                    return "RESULT_RIL_SIMULTANEOUS_SMS_AND_CALL_NOT_ALLOWED";
                                case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_AUTH_FAILURE_ON_EMERGENCY_CALL /* 122 */:
                                    return "RESULT_RIL_ACCESS_BARRED";
                                case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_INVALID_DNS_ADDR /* 123 */:
                                    return "RESULT_RIL_BLOCKED_DUE_TO_CALL";
                                case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_INVALID_PCSCF_OR_DNS_ADDRESS /* 124 */:
                                    return "RESULT_RIL_GENERIC_ERROR";
                                case 125:
                                    return "RESULT_RIL_INVALID_RESPONSE";
                                case 126:
                                    return "RESULT_RIL_SIM_PIN2";
                                case 127:
                                    return "RESULT_RIL_SIM_PUK2";
                                case 128:
                                    return "RESULT_RIL_SUBSCRIPTION_NOT_AVAILABLE";
                                case 129:
                                    return "RESULT_RIL_SIM_ERROR";
                                case 130:
                                    return "RESULT_RIL_INVALID_SIM_STATE";
                                case 131:
                                    return "RESULT_RIL_NO_SMS_TO_ACK";
                                case UiccCardApplication.AUTH_CONTEXT_GBA_BOOTSTRAP /* 132 */:
                                    return "RESULT_RIL_SIM_BUSY";
                                case 133:
                                    return "RESULT_RIL_SIM_FULL";
                                case 134:
                                    return "RESULT_RIL_NO_SUBSCRIPTION";
                                case NetworkStackConstants.ICMPV6_NEIGHBOR_SOLICITATION /* 135 */:
                                    return "RESULT_RIL_NO_NETWORK_FOUND";
                                case NetworkStackConstants.ICMPV6_NEIGHBOR_ADVERTISEMENT /* 136 */:
                                    return "RESULT_RIL_DEVICE_IN_USE";
                                case 137:
                                    return "RESULT_RIL_ABORTED";
                                default:
                                    return "NA";
                            }
                    }
            }
        }
    }
}
