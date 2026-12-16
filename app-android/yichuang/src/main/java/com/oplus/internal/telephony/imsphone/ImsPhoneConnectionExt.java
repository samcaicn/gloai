package com.oplus.internal.telephony.imsphone;

import com.android.internal.telephony.Connection;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ImsPhoneConnectionExt {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class ListenerExtBase extends Connection.ListenerBase {
        public void onConferenceParticipantsInvited(boolean isSuccess) {
        }

        public void onConferenceConnectionsConfigured(ArrayList<Connection> radioConnections) {
        }

        public void onAddressDisplayChanged() {
        }

        public void onTextCapabilityChanged(int localCapability, int remoteCapability, int localTextStatus, int realRemoteTextCapability) {
        }

        public void onRedialEcc(boolean isNeedUserConfirm) {
        }
    }
}
