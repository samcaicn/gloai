package com.bytedance.android.livehostapi.platform;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.platform.base.IBaseHostPerformanceMonitor;
import com.bytedance.android.livehostapi.platform.depend.BlockMonitorCallback;
import com.bytedance.android.livehostapi.platform.depend.FpsMonitorCallback;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostPerformanceMonitor extends IService, IBaseHostPerformanceMonitor {
    Map<String, String> getCacheInfo();

    Map<String, Double> getCpuRate();

    double getGpuUsage();

    Map<String, Long> getMemory();

    float getTemperature();

    void init();

    void initGpuMonitor();

    void removeFpsTracer(String str);

    void startBlockTracer(String str);

    void startFpsTracer();

    void startFpsTracer(String str);

    void startGpuMonitor();

    void stopBlockTracer(String str, BlockMonitorCallback blockMonitorCallback);

    void stopFpsTracer(FpsMonitorCallback fpsMonitorCallback);

    void stopFpsTracer(String str, FpsMonitorCallback fpsMonitorCallback, BlockMonitorCallback blockMonitorCallback);

    void stopGpuMonitor();
}
