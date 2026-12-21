package com.android.internal.telephony.configupdate;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface ConfigProviderAdaptor {
    public static final String DOMAIN_SATELLITE = "satellite";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class Callback {
        public void onChanged(@Nullable ConfigParser configParser) {
        }
    }

    @Nullable
    ConfigParser getConfigParser(String str);

    void registerCallback(@NonNull Executor executor, @NonNull Callback callback);

    void unregisterCallback(@NonNull Callback callback);
}
