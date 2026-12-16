package com.tencent.liteav.audio.earmonitor;

import android.text.TextUtils;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;

@JNINamespace("liteav::audio")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public abstract class SystemAudioKit {
    private final long mNativeSystemAudioKit;

    public SystemAudioKit(long j) {
        this.mNativeSystemAudioKit = j;
    }

    @CalledByNative
    public static SystemAudioKit create(long j) {
        String manufacturer = LiteavSystemInfo.getManufacturer();
        if (TextUtils.isEmpty(manufacturer)) {
            return null;
        }
        String lowerCase = manufacturer.toLowerCase();
        lowerCase.hashCode();
        if (lowerCase.equals("huawei")) {
            return new a(j, ContextUtils.getApplicationContext());
        }
        if (lowerCase.equals("vivo")) {
            return new h(j, ContextUtils.getApplicationContext());
        }
        return null;
    }

    private static native void nativeNotifyEarMonitoringInitialized(long j, SystemAudioKit systemAudioKit, boolean z);

    private static native void nativeNotifySystemError(long j, SystemAudioKit systemAudioKit);

    @CalledByNative
    public abstract void initialize();

    public void notifyEarMonitoringInitialized(SystemAudioKit systemAudioKit, boolean z) {
        nativeNotifyEarMonitoringInitialized(this.mNativeSystemAudioKit, systemAudioKit, z);
    }

    public void notifySystemError(SystemAudioKit systemAudioKit) {
        nativeNotifySystemError(this.mNativeSystemAudioKit, systemAudioKit);
    }

    @CalledByNative
    public abstract void setEarMonitoringVolume(int i);

    @CalledByNative
    public abstract void startEarMonitoring();

    @CalledByNative
    public abstract void stopEarMonitoring();

    @CalledByNative
    public abstract void terminate();
}
