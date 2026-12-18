package com.android.internal.telephony.d2d;

import androidx.annotation.NonNull;
import android.telephony.ims.RtpHeaderExtension;
import android.telephony.ims.RtpHeaderExtensionType;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface RtpAdapter {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public interface Callback {
        void onRtpHeaderExtensionsReceived(Set<RtpHeaderExtension> set);
    }

    Set<RtpHeaderExtensionType> getAcceptedRtpHeaderExtensions();

    void sendRtpHeaderExtensions(@NonNull Set<RtpHeaderExtension> set);
}
