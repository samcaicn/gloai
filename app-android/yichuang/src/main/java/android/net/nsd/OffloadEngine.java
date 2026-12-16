package android.net.nsd;

import android.annotation.SystemApi;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public interface OffloadEngine {
    public static final int OFFLOAD_CAPABILITY_BYPASS_MULTICAST_LOCK = 1;
    public static final int OFFLOAD_TYPE_FILTER_QUERIES = 2;
    public static final int OFFLOAD_TYPE_FILTER_REPLIES = 4;
    public static final int OFFLOAD_TYPE_REPLY = 1;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface OffloadCapability {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface OffloadType {
    }

    void onOffloadServiceRemoved(OffloadServiceInfo offloadServiceInfo);

    void onOffloadServiceUpdated(OffloadServiceInfo offloadServiceInfo);
}
