package android.net;

import android.annotation.SystemApi;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public abstract class QosCallback {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class QosCallbackRegistrationException extends RuntimeException {
    }

    public void onError(QosCallbackException exception) {
    }

    public void onQosSessionAvailable(QosSession session, QosSessionAttributes sessionAttributes) {
    }

    public void onQosSessionLost(QosSession session) {
    }
}
