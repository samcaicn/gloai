package com.android.internal.telephony;

import com.android.internal.telephony.Call;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface ICallTrackerWrapper {
    default int getHandOverConnectionsSize() {
        return 0;
    }

    default void notifySrvccState(Call.SrvccState srvccState, ArrayList<Connection> arrayList) {
    }
}
