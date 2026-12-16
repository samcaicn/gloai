package android.telecom;

import android.os.Bundle;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface CallEventCallback {
    void onAvailableCallEndpointsChanged(List<CallEndpoint> list);

    void onCallEndpointChanged(CallEndpoint callEndpoint);

    void onCallStreamingFailed(int i);

    void onEvent(String str, Bundle bundle);

    void onMuteStateChanged(boolean z);

    default void onVideoStateChanged(int videoState) {
    }
}
