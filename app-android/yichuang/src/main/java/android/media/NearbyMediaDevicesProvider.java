package android.media;

import android.annotation.SystemApi;
import java.util.List;
import java.util.function.Consumer;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public interface NearbyMediaDevicesProvider {
    void registerNearbyDevicesCallback(Consumer<List<NearbyDevice>> consumer);

    void unregisterNearbyDevicesCallback(Consumer<List<NearbyDevice>> consumer);
}
