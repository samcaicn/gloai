package com.android.internal.telephony;

import androidx.annotation.NonNull;
import android.os.Handler;
import android.os.Message;
import android.os.PersistableBundle;
import android.telephony.AnomalyReporter;
import android.telephony.CarrierConfigManager;
import android.telephony.ServiceState;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import android.util.Pair;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;
import java.util.UUID;
import javax.sip.InvalidArgumentException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class DisplayInfoController extends Handler {
    private static final Set<Pair<Integer, Integer>> VALID_DISPLAY_INFO_SET = Set.of(Pair.create(13, 1), Pair.create(13, 2), Pair.create(13, 3), Pair.create(13, 5), Pair.create(20, 5));

    @NonNull
    private PersistableBundle mConfigs;

    @NonNull
    private final FeatureFlags mFeatureFlags;
    private final String mLogTag;

    @NonNull
    private final NetworkTypeController mNetworkTypeController;

    @NonNull
    private final Phone mPhone;

    @NonNull
    private ServiceState mServiceState;

    @NonNull
    private TelephonyDisplayInfo mTelephonyDisplayInfo;
    private final LocalLog mLocalLog = new LocalLog(128);

    @NonNull
    private final RegistrantList mTelephonyDisplayInfoChangedRegistrants = new RegistrantList();

    public DisplayInfoController(@NonNull Phone phone, @NonNull FeatureFlags featureFlags) {
        this.mPhone = phone;
        this.mFeatureFlags = featureFlags;
        this.mLogTag = "DIC-" + phone.getPhoneId();
        this.mServiceState = phone.getServiceStateTracker().getServiceState();
        this.mConfigs = new PersistableBundle();
        try {
            this.mConfigs = ((CarrierConfigManager) phone.getContext().getSystemService(CarrierConfigManager.class)).getConfigForSubId(phone.getSubId(), "show_roaming_indicator_bool");
        } catch (Exception unused) {
        }
        this.mPhone.getServiceStateTracker().registerForServiceStateChanged(this, 1, null);
        ((CarrierConfigManager) this.mPhone.getContext().getSystemService(CarrierConfigManager.class)).registerCarrierConfigChangeListener(new DisplayInfoController$$ExternalSyntheticLambda0(), new CarrierConfigManager.CarrierConfigChangeListener() { // from class: com.android.internal.telephony.DisplayInfoController$$ExternalSyntheticLambda1
            @Override // android.telephony.CarrierConfigManager.CarrierConfigChangeListener
            public final void onCarrierConfigChanged(int i, int i2, int i3, int i4) {
                DisplayInfoController.this.lambda$new$0(i, i2, i3, i4);
            }
        });
        this.mTelephonyDisplayInfo = new TelephonyDisplayInfo(0, 0, false);
        NetworkTypeController networkTypeController = new NetworkTypeController(phone, this, featureFlags);
        this.mNetworkTypeController = networkTypeController;
        networkTypeController.sendMessage(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(int i, int i2, int i3, int i4) {
        if (i == this.mPhone.getPhoneId()) {
            obtainMessage(2).sendToTarget();
        }
    }

    @NonNull
    public TelephonyDisplayInfo getTelephonyDisplayInfo() {
        return this.mTelephonyDisplayInfo;
    }

    public void updateTelephonyDisplayInfo() {
        TelephonyDisplayInfo telephonyDisplayInfo = new TelephonyDisplayInfo(this.mNetworkTypeController.getDataNetworkType(), this.mNetworkTypeController.getOverrideNetworkType(), isRoaming());
        IOplusNetworkManager iOplusNetworkManager = (IOplusNetworkManager) OplusTelephonyFactory.getInstance().getFeature(IOplusNetworkManager.DEFAULT, new Object[0]);
        TelephonyDisplayInfo oplusUpdateTelephonyDisplayInfo = iOplusNetworkManager.oplusUpdateTelephonyDisplayInfo(telephonyDisplayInfo, this, this.mNetworkTypeController, this.mPhone.getPhoneId());
        if (iOplusNetworkManager.isNeedNotifyDisplayinfo(this.mPhone.getPhoneId(), oplusUpdateTelephonyDisplayInfo) || !oplusUpdateTelephonyDisplayInfo.equals(this.mTelephonyDisplayInfo)) {
            logl("TelephonyDisplayInfo changed from " + this.mTelephonyDisplayInfo + " to " + oplusUpdateTelephonyDisplayInfo);
            validateDisplayInfo(oplusUpdateTelephonyDisplayInfo);
            this.mTelephonyDisplayInfo = oplusUpdateTelephonyDisplayInfo;
            this.mTelephonyDisplayInfoChangedRegistrants.notifyRegistrants();
            if (((IOplusServiceStateTracker) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusServiceStateTracker.DEFAULT)).isTurboSSAlive()) {
                return;
            }
            this.mPhone.notifyDisplayInfoChanged(this.mTelephonyDisplayInfo);
        }
    }

    private boolean isRoaming() {
        boolean roaming = this.mServiceState.getRoaming();
        if (!roaming || !this.mFeatureFlags.hideRoamingIcon() || this.mConfigs.getBoolean("show_roaming_indicator_bool")) {
            return roaming;
        }
        logl("Override roaming for display due to carrier configs.");
        return false;
    }

    private void validateDisplayInfo(@NonNull TelephonyDisplayInfo telephonyDisplayInfo) {
        try {
            if (telephonyDisplayInfo.getNetworkType() == 19) {
                throw new InvalidArgumentException("LTE_CA is not a valid network type.");
            }
            if (telephonyDisplayInfo.getNetworkType() < 0 && telephonyDisplayInfo.getNetworkType() > 20) {
                throw new InvalidArgumentException("Invalid network type " + telephonyDisplayInfo.getNetworkType());
            }
            if (telephonyDisplayInfo.getOverrideNetworkType() != 0 && !VALID_DISPLAY_INFO_SET.contains(Pair.create(Integer.valueOf(telephonyDisplayInfo.getNetworkType()), Integer.valueOf(telephonyDisplayInfo.getOverrideNetworkType())))) {
                throw new InvalidArgumentException("Invalid network type override " + TelephonyDisplayInfo.overrideNetworkTypeToString(telephonyDisplayInfo.getOverrideNetworkType()) + " for " + TelephonyManager.getNetworkTypeName(telephonyDisplayInfo.getNetworkType()));
            }
        } catch (InvalidArgumentException e) {
            logel(e.getMessage());
            AnomalyReporter.reportAnomaly(UUID.fromString("3aa92a2c-94ed-46a0-a744-d6b1dfec2a56"), e.getMessage(), this.mPhone.getCarrierId());
        }
    }

    public void registerForTelephonyDisplayInfoChanged(Handler handler, int i, Object obj) {
        this.mTelephonyDisplayInfoChangedRegistrants.add(new Registrant(handler, i, obj));
    }

    public void unregisterForTelephonyDisplayInfoChanged(Handler handler) {
        this.mTelephonyDisplayInfoChangedRegistrants.remove(handler);
    }

    @Override // android.os.Handler
    public void handleMessage(@NonNull Message message) {
        int i = message.what;
        if (i == 1) {
            this.mServiceState = this.mPhone.getServiceStateTracker().getServiceState();
            log("ServiceState updated, isRoaming=" + this.mServiceState.getRoaming());
            updateTelephonyDisplayInfo();
            return;
        }
        if (i != 2) {
            return;
        }
        this.mConfigs = ((CarrierConfigManager) this.mPhone.getContext().getSystemService(CarrierConfigManager.class)).getConfigForSubId(this.mPhone.getSubId(), "show_roaming_indicator_bool");
        log("Carrier configs updated: " + this.mConfigs);
        updateTelephonyDisplayInfo();
    }

    private void log(@NonNull String str) {
        Rlog.d(this.mLogTag, str);
    }

    private void loge(@NonNull String str) {
        Rlog.e(this.mLogTag, str);
    }

    private void logl(@NonNull String str) {
        log(str);
        this.mLocalLog.log(str);
    }

    private void logel(@NonNull String str) {
        loge(str);
        this.mLocalLog.log(str);
    }

    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        AndroidUtilIndentingPrintWriter androidUtilIndentingPrintWriter = new AndroidUtilIndentingPrintWriter(printWriter, "  ");
        androidUtilIndentingPrintWriter.println("DisplayInfoController:");
        androidUtilIndentingPrintWriter.println(" mPhone=" + this.mPhone.getPhoneName());
        androidUtilIndentingPrintWriter.println(" mTelephonyDisplayInfo=" + this.mTelephonyDisplayInfo.toString());
        androidUtilIndentingPrintWriter.flush();
        androidUtilIndentingPrintWriter.println("Local logs:");
        androidUtilIndentingPrintWriter.increaseIndent();
        this.mLocalLog.dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println(" ***************************************");
        this.mNetworkTypeController.dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
        androidUtilIndentingPrintWriter.flush();
    }
}
