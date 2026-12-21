package com.android.internal.telephony.metrics;

import androidx.annotation.Nullable;
import android.net.NetworkCapabilities;
import android.os.SystemClock;
import android.telephony.ServiceState;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.data.DataCallResponse;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneFactory;
import com.android.internal.telephony.ServiceStateTracker;
import com.android.internal.telephony.data.DataNetwork;
import com.android.internal.telephony.nano.PersistAtomsProto;
import com.android.internal.telephony.satellite.SatelliteController;
import com.android.internal.telephony.subscription.SubscriptionInfoInternal;
import com.android.internal.telephony.subscription.SubscriptionManagerService;
import com.android.telephony.Rlog;
import java.util.Arrays;
import java.util.Random;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class DataCallSessionStats {
    private static final Random RANDOM = new Random();
    public static final int SIZE_LIMIT_HANDOVER_FAILURES = 15;
    private static final String TAG = "DataCallSessionStats";

    @Nullable
    private PersistAtomsProto.DataCallSession mDataCallSession;
    private final Phone mPhone;
    private long mStartTime;
    private final PersistAtomsStorage mAtomsStorage = PhoneFactory.getMetricsCollector().getAtomsStorage();
    private final DefaultNetworkMonitor mDefaultNetworkMonitor = PhoneFactory.getMetricsCollector().getDefaultNetworkMonitor();
    private final SatelliteController mSatelliteController = SatelliteController.getInstance();

    public DataCallSessionStats(Phone phone) {
        this.mPhone = phone;
    }

    private boolean isSystemDefaultNetworkMobile() {
        NetworkCapabilities networkCapabilities = this.mDefaultNetworkMonitor.getNetworkCapabilities();
        return networkCapabilities != null && networkCapabilities.hasTransport(0);
    }

    public synchronized void onSetupDataCall(int i, boolean z) {
        this.mDataCallSession = getDefaultProto(i, z);
        this.mStartTime = getTimeMillis();
        PhoneFactory.getMetricsCollector().registerOngoingDataCallStat(this);
    }

    public synchronized void onSetupDataCallResponse(@Nullable DataCallResponse dataCallResponse, int i, int i2, int i3, int i4) {
        PersistAtomsProto.DataCallSession dataCallSession = this.mDataCallSession;
        boolean z = false;
        if (dataCallSession == null) {
            loge("onSetupDataCallResponse: no DataCallSession atom has been initiated.", new Object[0]);
            return;
        }
        if (i != 0) {
            dataCallSession.ratAtEnd = i;
            dataCallSession.bandAtEnd = i == 18 ? 0 : ServiceStateStats.getBand(this.mPhone);
            PersistAtomsProto.DataCallSession dataCallSession2 = this.mDataCallSession;
            if (i == 18 && isSystemDefaultNetworkMobile()) {
                z = true;
            }
            dataCallSession2.isIwlanCrossSim = z;
        }
        PersistAtomsProto.DataCallSession dataCallSession3 = this.mDataCallSession;
        if (dataCallSession3.apnTypeBitmask == 0) {
            dataCallSession3.apnTypeBitmask = i2;
        }
        dataCallSession3.ipType = i3;
        dataCallSession3.failureCause = i4;
        if (dataCallResponse != null) {
            dataCallSession3.suggestedRetryMillis = (int) Math.min(dataCallResponse.getRetryDurationMillis(), 2147483647L);
            if (i4 != 0) {
                this.mDataCallSession.setupFailed = true;
                endDataCallSession();
            }
        }
    }

    public synchronized void setDeactivateDataCallReason(@DataNetwork.TearDownReason int i) {
        PersistAtomsProto.DataCallSession dataCallSession = this.mDataCallSession;
        if (dataCallSession == null) {
            loge("setDeactivateDataCallReason: no DataCallSession atom has been initiated.", new Object[0]);
        } else {
            dataCallSession.deactivateReason = i + 4;
        }
    }

    public synchronized void onDataCallDisconnected(int i) {
        PersistAtomsProto.DataCallSession dataCallSession = this.mDataCallSession;
        if (dataCallSession == null) {
            logi("onDataCallDisconnected: no DataCallSession atom has been initiated.", new Object[0]);
            return;
        }
        dataCallSession.failureCause = i;
        dataCallSession.durationMinutes = convertMillisToMinutes(getTimeMillis() - this.mStartTime);
        endDataCallSession();
    }

    public synchronized void onHandoverFailure(int i, int i2, int i3) {
        PersistAtomsProto.DataCallSession dataCallSession = this.mDataCallSession;
        if (dataCallSession != null) {
            int[] iArr = dataCallSession.handoverFailureCauses;
            if (iArr.length < 15) {
                int[] iArr2 = dataCallSession.handoverFailureRat;
                int i4 = i2 | (i3 << 16);
                for (int i5 = 0; i5 < iArr.length; i5++) {
                    if (iArr[i5] == i && iArr2[i5] == i4) {
                        return;
                    }
                }
                this.mDataCallSession.handoverFailureCauses = Arrays.copyOf(iArr, iArr.length + 1);
                PersistAtomsProto.DataCallSession dataCallSession2 = this.mDataCallSession;
                dataCallSession2.handoverFailureCauses[iArr.length] = i;
                dataCallSession2.handoverFailureRat = Arrays.copyOf(iArr2, iArr2.length + 1);
                this.mDataCallSession.handoverFailureRat[iArr2.length] = i4;
            }
        }
    }

    public synchronized void onDrsOrRatChanged(int i) {
        try {
            PersistAtomsProto.DataCallSession dataCallSession = this.mDataCallSession;
            if (dataCallSession != null && i != 0) {
                int i2 = 0;
                if (dataCallSession.ratAtEnd != i) {
                    dataCallSession.ratSwitchCount++;
                    dataCallSession.ratAtEnd = i;
                    dataCallSession.isIwlanCrossSim = i == 18 && isSystemDefaultNetworkMobile();
                }
                PersistAtomsProto.DataCallSession dataCallSession2 = this.mDataCallSession;
                if (i != 18) {
                    i2 = ServiceStateStats.getBand(this.mPhone);
                }
                dataCallSession2.bandAtEnd = i2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void onUnmeteredUpdate(int i) {
        this.mAtomsStorage.addUnmeteredNetworks(this.mPhone.getPhoneId(), this.mPhone.getCarrierId(), TelephonyManager.getBitMaskForNetworkType(i));
    }

    public synchronized void conclude() {
        PersistAtomsProto.DataCallSession dataCallSession = this.mDataCallSession;
        if (dataCallSession != null) {
            PersistAtomsProto.DataCallSession copyOf = copyOf(dataCallSession);
            long timeMillis = getTimeMillis();
            copyOf.durationMinutes = convertMillisToMinutes(timeMillis - this.mStartTime);
            this.mStartTime = timeMillis;
            PersistAtomsProto.DataCallSession dataCallSession2 = this.mDataCallSession;
            dataCallSession2.ratSwitchCount = 0L;
            dataCallSession2.handoverFailureCauses = new int[0];
            dataCallSession2.handoverFailureRat = new int[0];
            this.mAtomsStorage.addDataCallSession(copyOf);
        }
    }

    private void endDataCallSession() {
        this.mDataCallSession.oosAtEnd = getIsOos();
        this.mDataCallSession.ongoing = false;
        SubscriptionInfo subscriptionInfo = SubscriptionManagerService.getInstance().getSubscriptionInfo(this.mPhone.getSubId());
        if (this.mPhone.getSubId() != SubscriptionManager.getDefaultDataSubscriptionId() && (this.mDataCallSession.apnTypeBitmask & 17) == 17 && subscriptionInfo != null && !subscriptionInfo.isOpportunistic()) {
            this.mDataCallSession.isNonDds = true;
        }
        PhoneFactory.getMetricsCollector().unregisterOngoingDataCallStat(this);
        this.mAtomsStorage.addDataCallSession(this.mDataCallSession);
        this.mDataCallSession = null;
    }

    private static long convertMillisToMinutes(long j) {
        return Math.round(j / 60000.0d);
    }

    private static PersistAtomsProto.DataCallSession copyOf(PersistAtomsProto.DataCallSession dataCallSession) {
        PersistAtomsProto.DataCallSession dataCallSession2 = new PersistAtomsProto.DataCallSession();
        dataCallSession2.dimension = dataCallSession.dimension;
        dataCallSession2.isMultiSim = dataCallSession.isMultiSim;
        dataCallSession2.isEsim = dataCallSession.isEsim;
        dataCallSession2.apnTypeBitmask = dataCallSession.apnTypeBitmask;
        dataCallSession2.carrierId = dataCallSession.carrierId;
        dataCallSession2.isRoaming = dataCallSession.isRoaming;
        dataCallSession2.ratAtEnd = dataCallSession.ratAtEnd;
        dataCallSession2.oosAtEnd = dataCallSession.oosAtEnd;
        dataCallSession2.ratSwitchCount = dataCallSession.ratSwitchCount;
        dataCallSession2.isOpportunistic = dataCallSession.isOpportunistic;
        dataCallSession2.ipType = dataCallSession.ipType;
        dataCallSession2.setupFailed = dataCallSession.setupFailed;
        dataCallSession2.failureCause = dataCallSession.failureCause;
        dataCallSession2.suggestedRetryMillis = dataCallSession.suggestedRetryMillis;
        dataCallSession2.deactivateReason = dataCallSession.deactivateReason;
        dataCallSession2.durationMinutes = dataCallSession.durationMinutes;
        dataCallSession2.ongoing = dataCallSession.ongoing;
        dataCallSession2.bandAtEnd = dataCallSession.bandAtEnd;
        int[] iArr = dataCallSession.handoverFailureCauses;
        dataCallSession2.handoverFailureCauses = Arrays.copyOf(iArr, iArr.length);
        int[] iArr2 = dataCallSession.handoverFailureRat;
        dataCallSession2.handoverFailureRat = Arrays.copyOf(iArr2, iArr2.length);
        dataCallSession2.isNonDds = dataCallSession.isNonDds;
        dataCallSession2.isIwlanCrossSim = dataCallSession.isIwlanCrossSim;
        dataCallSession2.isNtn = dataCallSession.isNtn;
        dataCallSession2.isSatelliteTransport = dataCallSession.isSatelliteTransport;
        dataCallSession2.isProvisioningProfile = dataCallSession.isProvisioningProfile;
        return dataCallSession2;
    }

    private PersistAtomsProto.DataCallSession getDefaultProto(int i, boolean z) {
        PersistAtomsProto.DataCallSession dataCallSession = new PersistAtomsProto.DataCallSession();
        dataCallSession.dimension = RANDOM.nextInt();
        dataCallSession.isMultiSim = SimSlotState.isMultiSim();
        dataCallSession.isEsim = SimSlotState.isEsim(this.mPhone.getPhoneId());
        dataCallSession.apnTypeBitmask = i;
        dataCallSession.carrierId = this.mPhone.getCarrierId();
        dataCallSession.isRoaming = getIsRoaming();
        dataCallSession.oosAtEnd = false;
        dataCallSession.ratSwitchCount = 0L;
        dataCallSession.isOpportunistic = getIsOpportunistic();
        dataCallSession.ipType = 0;
        dataCallSession.setupFailed = false;
        dataCallSession.failureCause = 0;
        dataCallSession.suggestedRetryMillis = 0;
        dataCallSession.deactivateReason = 0;
        dataCallSession.durationMinutes = 0L;
        dataCallSession.ongoing = true;
        dataCallSession.handoverFailureCauses = new int[0];
        dataCallSession.handoverFailureRat = new int[0];
        dataCallSession.isNonDds = false;
        dataCallSession.isIwlanCrossSim = false;
        SatelliteController satelliteController = this.mSatelliteController;
        dataCallSession.isNtn = satelliteController != null ? satelliteController.isInSatelliteModeForCarrierRoaming(this.mPhone) : false;
        dataCallSession.isSatelliteTransport = z;
        dataCallSession.isProvisioningProfile = getIsProvisioningProfile();
        return dataCallSession;
    }

    private boolean getIsRoaming() {
        ServiceStateTracker serviceStateTracker = this.mPhone.getServiceStateTracker();
        return ServiceStateStats.isNetworkRoaming(serviceStateTracker != null ? serviceStateTracker.getServiceState() : null, 2);
    }

    private boolean getIsOpportunistic() {
        SubscriptionInfoInternal subscriptionInfoInternal = SubscriptionManagerService.getInstance().getSubscriptionInfoInternal(this.mPhone.getSubId());
        return subscriptionInfoInternal != null && subscriptionInfoInternal.isOpportunistic();
    }

    private boolean getIsProvisioningProfile() {
        try {
            return SubscriptionManagerService.getInstance().getSubscriptionInfoInternal(this.mPhone.getSubId()).getProfileClass() == 1;
        } catch (Exception e) {
            this.loge("getIsProvisioningProfile: " + e.getMessage(), new Object[0]);
            return false;
        }
    }

    private boolean getIsOos() {
        ServiceStateTracker serviceStateTracker = this.mPhone.getServiceStateTracker();
        ServiceState serviceState = serviceStateTracker != null ? serviceStateTracker.getServiceState() : null;
        return serviceState != null && serviceState.getDataRegistrationState() == 1;
    }

    private void logi(String str, Object... objArr) {
        Rlog.i(TAG, "[" + this.mPhone.getPhoneId() + "]" + String.format(str, objArr));
    }

    private void loge(String str, Object... objArr) {
        Rlog.e(TAG, "[" + this.mPhone.getPhoneId() + "]" + String.format(str, objArr));
    }

    @VisibleForTesting
    protected long getTimeMillis() {
        return SystemClock.elapsedRealtime();
    }
}
