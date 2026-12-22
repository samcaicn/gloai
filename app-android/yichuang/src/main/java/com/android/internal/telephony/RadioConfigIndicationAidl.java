package com.android.internal.telephony;

import android.hardware.radio.config.IRadioConfigIndication;
import android.hardware.radio.config.SimSlotStatus;
import android.os.AsyncResult;
import android.os.Trace;
import com.android.internal.telephony.uicc.IccSlotStatus;
import com.android.telephony.Rlog;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class RadioConfigIndicationAidl extends IRadioConfigIndication.Stub {
    private final RadioConfig mRadioConfig;

    public int getInterfaceVersion() {
        return 3;
    }

    public RadioConfigIndicationAidl(RadioConfig radioConfig) {
        this.mRadioConfig = radioConfig;
    }

    public void simSlotsStatusChanged(int i, SimSlotStatus[] simSlotStatusArr) {
        ArrayList<IccSlotStatus> convertHalSlotStatus = RILUtils.convertHalSlotStatus(simSlotStatusArr);
        logd("UNSOL_SIM_SLOT_STATUS_CHANGED " + convertHalSlotStatus.toString());
        Registrant registrant = this.mRadioConfig.mSimSlotStatusRegistrant;
        if (registrant != null) {
            registrant.notifyRegistrant(new AsyncResult((Object) null, convertHalSlotStatus, (Throwable) null));
        }
    }

    public void onSimultaneousCallingSupportChanged(int[] iArr) {
        Object primitiveArrayToArrayList;
        if (iArr == null) {
            primitiveArrayToArrayList = Collections.emptyList();
        } else {
            primitiveArrayToArrayList = RILUtils.primitiveArrayToArrayList(iArr);
        }
        logd("onSimultaneousCallingSupportChanged: enabledLogicalSlots = " + primitiveArrayToArrayList);
        if (this.mRadioConfig.mSimultaneousCallingSupportStatusRegistrant != null) {
            logd("onSimultaneousCallingSupportChanged: notifying registrant");
            this.mRadioConfig.mSimultaneousCallingSupportStatusRegistrant.notifyRegistrant(new AsyncResult((Object) null, primitiveArrayToArrayList, (Throwable) null));
        }
    }

    private static void logd(String str) {
        Rlog.d("RadioConfigIndicationAidl", "[UNSL]< " + str);
        Trace.instantForTrack(2097152L, "RIL", str);
    }

    public String getInterfaceHash() {
        return "1e3dcfffc1e90fc886cf5a22ecaa94601b115710";
    }
}
