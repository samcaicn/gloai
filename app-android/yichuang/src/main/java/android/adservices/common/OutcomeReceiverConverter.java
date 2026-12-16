package android.adservices.common;

import android.os.OutcomeReceiver;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class OutcomeReceiverConverter {
    private OutcomeReceiverConverter() {
    }

    public static <R, E extends Throwable> AdServicesOutcomeReceiver<R, E> toAdServicesOutcomeReceiver(final OutcomeReceiver<R, E> outcomeReceiver) {
        if (outcomeReceiver == null) {
            return null;
        }
        return (AdServicesOutcomeReceiver<R, E>) new AdServicesOutcomeReceiver<R, E>() { // from class: android.adservices.common.OutcomeReceiverConverter.1
            @Override // android.adservices.common.AdServicesOutcomeReceiver
            public void onResult(R result) {
                outcomeReceiver.onResult(result);
            }

            /* JADX WARN: Incorrect types in method signature: (TE;)V */
            @Override // android.adservices.common.AdServicesOutcomeReceiver
            public void onError(Throwable th) {
                outcomeReceiver.onError(th);
            }
        };
    }
}
