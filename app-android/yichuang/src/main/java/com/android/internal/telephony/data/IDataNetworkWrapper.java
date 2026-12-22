package com.android.internal.telephony.data;

import android.net.LinkProperties;
import android.telephony.data.QosBearerSession;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IDataNetworkWrapper {
    default int getNetId() {
        return -1;
    }

    default int getPhoneId() {
        return -1;
    }

    default void oplusNotifyVoiceCallEvent() {
    }

    default void oplusRequestSetupData() {
    }

    default void oplusRequestTearDown(int i) {
    }

    default void oplusRequestUpdateLinkProperities(LinkProperties linkProperties) {
    }

    default void oplusRequestUpdateSuspendState() {
    }

    default void updateQosBearerSessions(List<QosBearerSession> list) {
    }
}
