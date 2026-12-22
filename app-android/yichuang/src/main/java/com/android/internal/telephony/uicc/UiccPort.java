package com.android.internal.telephony.uicc;

import androidx.annotation.NonNull;
import android.content.Context;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.telephony.SubscriptionInfo;
import com.android.internal.annotations.GuardedBy;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.AndroidUtilIndentingPrintWriter;
import com.android.internal.telephony.CommandsInterface;
import com.android.internal.telephony.IccLogicalChannelRequest;
import com.android.internal.telephony.TelephonyComponentFactory;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.flags.FeatureFlagsImpl;
import com.android.internal.telephony.flags.Flags;
import com.android.internal.telephony.uicc.IccCardApplicationStatus;
import com.android.internal.telephony.uicc.IccCardStatus;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class UiccPort {
    protected static final boolean DBG = true;
    protected static final String LOG_TAG = "UiccPort";

    @NonNull
    private static FeatureFlags sFlags = new FeatureFlagsImpl();
    protected String mCardId;
    private CommandsInterface mCi;
    private Context mContext;
    private String mIccid;
    protected final Object mLock;

    @GuardedBy({"mOpenChannelRecords"})
    private final List<OpenLogicalChannelRecord> mOpenChannelRecords = new ArrayList();
    private final int mPhoneId;
    private int mPhysicalSlotIndex;
    private int mPortIdx;
    private UiccProfile mUiccProfile;

    public UiccPort(Context context, CommandsInterface commandsInterface, IccCardStatus iccCardStatus, int i, Object obj, UiccCard uiccCard) {
        log("Creating");
        this.mPhoneId = i;
        this.mLock = obj;
        update(context, commandsInterface, iccCardStatus, uiccCard);
    }

    public void update(Context context, CommandsInterface commandsInterface, IccCardStatus iccCardStatus, UiccCard uiccCard) {
        synchronized (this.mLock) {
            try {
                this.mContext = context;
                this.mCi = commandsInterface;
                this.mIccid = iccCardStatus.iccid;
                IccSlotPortMapping iccSlotPortMapping = iccCardStatus.mSlotPortMapping;
                this.mPortIdx = iccSlotPortMapping.mPortIndex;
                this.mPhysicalSlotIndex = iccSlotPortMapping.mPhysicalSlotIndex;
                UiccProfile uiccProfile = this.mUiccProfile;
                if (uiccProfile == null) {
                    this.mUiccProfile = TelephonyComponentFactory.getInstance().inject(UiccProfile.class.getName()).makeUiccProfile(this.mContext, this.mCi, iccCardStatus, this.mPhoneId, uiccCard, this.mLock, sFlags);
                } else {
                    uiccProfile.update(context, commandsInterface, iccCardStatus);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void dispose() {
        synchronized (this.mLock) {
            try {
                log("Disposing Port");
                UiccProfile uiccProfile = this.mUiccProfile;
                if (uiccProfile != null) {
                    uiccProfile.dispose();
                }
                this.mUiccProfile = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        cleanupOpenLogicalChannelRecordsIfNeeded();
    }

    protected void finalize() {
        log("UiccPort finalized");
        cleanupOpenLogicalChannelRecordsIfNeeded();
    }

    @Deprecated
    public boolean isApplicationOnIcc(IccCardApplicationStatus.AppType appType) {
        synchronized (this.mLock) {
            try {
                UiccProfile uiccProfile = this.mUiccProfile;
                if (uiccProfile == null) {
                    return false;
                }
                return uiccProfile.isApplicationOnIcc(appType);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Deprecated
    public IccCardStatus.PinState getUniversalPinState() {
        synchronized (this.mLock) {
            try {
                UiccProfile uiccProfile = this.mUiccProfile;
                if (uiccProfile != null) {
                    return uiccProfile.getUniversalPinState();
                }
                return IccCardStatus.PinState.PINSTATE_UNKNOWN;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Deprecated
    public UiccCardApplication getApplication(int i) {
        synchronized (this.mLock) {
            try {
                UiccProfile uiccProfile = this.mUiccProfile;
                if (uiccProfile == null) {
                    return null;
                }
                return uiccProfile.getApplication(i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Deprecated
    public UiccCardApplication getApplicationIndex(int i) {
        synchronized (this.mLock) {
            try {
                UiccProfile uiccProfile = this.mUiccProfile;
                if (uiccProfile == null) {
                    return null;
                }
                return uiccProfile.getApplicationIndex(i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Deprecated
    public UiccCardApplication getApplicationByType(int i) {
        synchronized (this.mLock) {
            try {
                UiccProfile uiccProfile = this.mUiccProfile;
                if (uiccProfile == null) {
                    return null;
                }
                return uiccProfile.getApplicationByType(i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Deprecated
    public boolean resetAppWithAid(String str, boolean z) {
        synchronized (this.mLock) {
            try {
                UiccProfile uiccProfile = this.mUiccProfile;
                if (uiccProfile == null) {
                    return false;
                }
                return uiccProfile.resetAppWithAid(str, z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Deprecated
    public void iccOpenLogicalChannel(String str, int i, Message message) {
        UiccProfile uiccProfile = this.mUiccProfile;
        if (uiccProfile != null) {
            uiccProfile.iccOpenLogicalChannel(str, i, message);
        } else {
            loge("iccOpenLogicalChannel Failed!");
        }
    }

    @Deprecated
    public void iccCloseLogicalChannel(int i, Message message) {
        UiccProfile uiccProfile = this.mUiccProfile;
        if (uiccProfile != null) {
            uiccProfile.iccCloseLogicalChannel(i, false, message);
        } else {
            loge("iccCloseLogicalChannel Failed!");
        }
    }

    @Deprecated
    public void iccTransmitApduLogicalChannel(int i, int i2, int i3, int i4, int i5, int i6, String str, Message message) {
        UiccProfile uiccProfile = this.mUiccProfile;
        if (uiccProfile != null) {
            uiccProfile.iccTransmitApduLogicalChannel(i, i2, i3, i4, i5, i6, str, false, message);
        } else {
            loge("iccTransmitApduLogicalChannel Failed!");
        }
    }

    @Deprecated
    public void iccTransmitApduBasicChannel(int i, int i2, int i3, int i4, int i5, String str, Message message) {
        UiccProfile uiccProfile = this.mUiccProfile;
        if (uiccProfile != null) {
            uiccProfile.iccTransmitApduBasicChannel(i, i2, i3, i4, i5, str, message);
        } else {
            loge("iccTransmitApduBasicChannel Failed!");
        }
    }

    @Deprecated
    public void iccExchangeSimIO(int i, int i2, int i3, int i4, int i5, String str, Message message) {
        UiccProfile uiccProfile = this.mUiccProfile;
        if (uiccProfile != null) {
            uiccProfile.iccExchangeSimIO(i, i2, i3, i4, i5, str, message);
        } else {
            loge("iccExchangeSimIO Failed!");
        }
    }

    @Deprecated
    public void sendEnvelopeWithStatus(String str, Message message) {
        UiccProfile uiccProfile = this.mUiccProfile;
        if (uiccProfile != null) {
            uiccProfile.sendEnvelopeWithStatus(str, message);
        } else {
            loge("sendEnvelopeWithStatus Failed!");
        }
    }

    @Deprecated
    public int getNumApplications() {
        UiccProfile uiccProfile = this.mUiccProfile;
        if (uiccProfile != null) {
            return uiccProfile.getNumApplications();
        }
        return 0;
    }

    public int getPhoneId() {
        return this.mPhoneId;
    }

    public int getPortIdx() {
        return this.mPortIdx;
    }

    public UiccProfile getUiccProfile() {
        return this.mUiccProfile;
    }

    @Deprecated
    public boolean setOperatorBrandOverride(String str) {
        UiccProfile uiccProfile = this.mUiccProfile;
        if (uiccProfile != null) {
            return uiccProfile.setOperatorBrandOverride(str);
        }
        return false;
    }

    @Deprecated
    public String getOperatorBrandOverride() {
        UiccProfile uiccProfile = this.mUiccProfile;
        if (uiccProfile != null) {
            return uiccProfile.getOperatorBrandOverride();
        }
        return null;
    }

    public String getIccId() {
        String str = this.mIccid;
        if (str != null) {
            return str;
        }
        UiccProfile uiccProfile = this.mUiccProfile;
        if (uiccProfile != null) {
            return uiccProfile.getIccId();
        }
        return null;
    }

    private void log(String str) {
        Rlog.d(LOG_TAG, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loge(String str) {
        Rlog.e(LOG_TAG, str);
    }

    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        AndroidUtilIndentingPrintWriter androidUtilIndentingPrintWriter = new AndroidUtilIndentingPrintWriter(printWriter, "  ");
        androidUtilIndentingPrintWriter.println("UiccPort:");
        androidUtilIndentingPrintWriter.increaseIndent();
        androidUtilIndentingPrintWriter.println("mPortIdx=" + this.mPortIdx);
        androidUtilIndentingPrintWriter.println("mCi=" + this.mCi);
        androidUtilIndentingPrintWriter.println("mIccid=" + SubscriptionInfo.getPrintableId(this.mIccid));
        androidUtilIndentingPrintWriter.println("mPhoneId=" + this.mPhoneId);
        androidUtilIndentingPrintWriter.println("mPhysicalSlotIndex=" + this.mPhysicalSlotIndex);
        synchronized (this.mOpenChannelRecords) {
            androidUtilIndentingPrintWriter.println("mOpenChannelRecords=" + this.mOpenChannelRecords);
        }
        androidUtilIndentingPrintWriter.println("mUiccProfile");
        UiccProfile uiccProfile = this.mUiccProfile;
        if (uiccProfile != null) {
            uiccProfile.dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
        }
    }

    public void onLogicalChannelOpened(@NonNull IccLogicalChannelRequest iccLogicalChannelRequest) {
        OpenLogicalChannelRecord openLogicalChannelRecord = new OpenLogicalChannelRecord(iccLogicalChannelRequest);
        try {
            synchronized (this.mOpenChannelRecords) {
                iccLogicalChannelRequest.binder.linkToDeath(openLogicalChannelRecord, 0);
                this.mOpenChannelRecords.add(openLogicalChannelRecord);
            }
            log("onLogicalChannelOpened: monitoring client " + openLogicalChannelRecord);
        } catch (RemoteException | NullPointerException unused) {
            loge("IccOpenLogicChannel client has died, clean up manually");
            openLogicalChannelRecord.binderDied();
        }
    }

    public void onLogicalChannelClosed(int i) {
        OpenLogicalChannelRecord openLogicalChannelRecord = getOpenLogicalChannelRecord(i);
        synchronized (this.mOpenChannelRecords) {
            if (openLogicalChannelRecord != null) {
                try {
                    IccLogicalChannelRequest iccLogicalChannelRequest = openLogicalChannelRecord.mRequest;
                    if (iccLogicalChannelRequest != null && iccLogicalChannelRequest.binder != null) {
                        log("onLogicalChannelClosed: stop monitoring client " + openLogicalChannelRecord);
                        openLogicalChannelRecord.mRequest.binder.unlinkToDeath(openLogicalChannelRecord, 0);
                        openLogicalChannelRecord.mRequest.binder = null;
                        this.mOpenChannelRecords.remove(openLogicalChannelRecord);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @VisibleForTesting
    public OpenLogicalChannelRecord getOpenLogicalChannelRecord(int i) {
        synchronized (this.mOpenChannelRecords) {
            try {
                for (OpenLogicalChannelRecord openLogicalChannelRecord : this.mOpenChannelRecords) {
                    IccLogicalChannelRequest iccLogicalChannelRequest = openLogicalChannelRecord.mRequest;
                    if (iccLogicalChannelRequest != null && iccLogicalChannelRequest.channel == i) {
                        return openLogicalChannelRecord;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void cleanupOpenLogicalChannelRecordsIfNeeded() {
        if (Flags.cleanupOpenLogicalChannelRecordOnDispose()) {
            synchronized (this.mOpenChannelRecords) {
                try {
                    for (OpenLogicalChannelRecord openLogicalChannelRecord : this.mOpenChannelRecords) {
                        log("Clean up " + openLogicalChannelRecord);
                        openLogicalChannelRecord.mRequest.binder.unlinkToDeath(openLogicalChannelRecord, 0);
                        openLogicalChannelRecord.mRequest.binder = null;
                    }
                    this.mOpenChannelRecords.clear();
                } finally {
                }
            }
        }
    }

    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class OpenLogicalChannelRecord implements IBinder.DeathRecipient {
        IccLogicalChannelRequest mRequest;

        OpenLogicalChannelRecord(IccLogicalChannelRequest iccLogicalChannelRequest) {
            this.mRequest = iccLogicalChannelRequest;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            UiccPort.this.loge("IccOpenLogicalChannelRecord: client died, close channel in record " + this);
            UiccPort.this.iccCloseLogicalChannel(this.mRequest.channel, null);
            UiccPort.this.onLogicalChannelClosed(this.mRequest.channel);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("OpenLogicalChannelRecord {");
            sb.append(" mRequest=" + this.mRequest);
            sb.append("}");
            return sb.toString();
        }
    }
}
