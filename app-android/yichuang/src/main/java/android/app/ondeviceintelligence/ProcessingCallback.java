package android.app.ondeviceintelligence;

import android.annotation.SystemApi;
import android.os.Bundle;
import java.util.function.Consumer;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface ProcessingCallback {
    void onError(OnDeviceIntelligenceException onDeviceIntelligenceException);

    void onResult(Bundle bundle);

    default void onDataAugmentRequest(Bundle processedContent, Consumer<Bundle> contentConsumer) {
        contentConsumer.accept(Bundle.EMPTY);
    }
}
