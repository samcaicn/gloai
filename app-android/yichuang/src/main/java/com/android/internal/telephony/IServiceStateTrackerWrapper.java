package com.android.internal.telephony;

import android.telephony.CellIdentity;
import android.telephony.CellInfo;
import android.util.SparseArray;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IServiceStateTrackerWrapper {
    public static final int EVENT_UNSOL_CELL_INFO_LIST = 44;

    default SparseArray<RegistrantList> getAttachedRegistrants() {
        return null;
    }

    default boolean getDeviceShuttingDown() {
        return false;
    }

    default List<CellInfo> getLastCellInfoList() {
        return null;
    }

    default SparseArray<NetworkRegistrationManager> getNetworkRegistrationManagers() {
        return null;
    }

    default int getUnsolCellInfoListID() {
        return 44;
    }

    default boolean hasPendingRadioPowerOff() {
        return false;
    }

    default void updateOperatorNameForCellIdentity(CellIdentity cellIdentity) {
    }
}
