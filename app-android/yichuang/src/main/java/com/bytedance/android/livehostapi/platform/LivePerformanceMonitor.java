package com.bytedance.android.livehostapi.platform;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livehostapi.platform.base.IBaseHostPerformanceMonitor;
import com.bytedance.android.livehostapi.platform.depend.BlockMonitorCallback;
import com.bytedance.android.livehostapi.platform.depend.FpsMonitorCallback;
import com.bytedance.apm.perf.PerfCollectUtils;
import com.bytedance.apm.perf.TemperatureDataManager;
import com.bytedance.apm.perf.entity.CpuInfo;
import com.bytedance.apm.perf.entity.MemoryInfo;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.graphics.GraphicsMonitor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LivePerformanceMonitor implements IHostPerformanceMonitor {
    private JSONObject mDropFrames;
    private double mFps;
    private FpsMonitorCallback mFpsMonitorCallback;
    private FpsTracer mFpsTracer = new FpsTracer("live_frs_tracer", true);
    private FpsTracer.IFPSCallBack mFpsCallBack = new FpsTracer.IFPSCallBack() { // from class: com.bytedance.android.livehostapi.platform.LivePerformanceMonitor.1
        public void fpsCallBack(double d) {
            LivePerformanceMonitor.this.mFps = d;
            LivePerformanceMonitor.this.tryCallbackFps();
        }
    };
    private FpsTracer.IDropFrameCallback mDropFrameCallback = new FpsTracer.IDropFrameCallback() { // from class: com.bytedance.android.livehostapi.platform.LivePerformanceMonitor.2
        public void dropFrame(JSONObject jSONObject) {
            LivePerformanceMonitor.this.mDropFrames = jSONObject;
            LivePerformanceMonitor.this.tryCallbackFps();
        }
    };
    private Map<String, FpsTracer> mFpsTracerMap = new ConcurrentHashMap();
    private Map<String, DelegateAllCallback> mDelegateAllCallbackMap = new ConcurrentHashMap();

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public Map<String, String> getCacheInfo() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public void startBlockTracer(String str) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public void init() {
        TemperatureDataManager.getInstance().registerTemperatureReceiver();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public Map<String, Double> getCpuRate() {
        HashMap hashMap = new HashMap();
        CpuInfo cpuRate = PerfCollectUtils.getCpuRate();
        if (cpuRate != null) {
            hashMap.put(IBaseHostPerformanceMonitor.CPU_RATE, Double.valueOf(cpuRate.cpuAppRate));
            hashMap.put(IBaseHostPerformanceMonitor.CPU_SPEED, Double.valueOf(cpuRate.cpuAppSpeed));
        }
        return hashMap;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public Map<String, Long> getMemory() {
        HashMap hashMap = new HashMap();
        MemoryInfo memory = PerfCollectUtils.getMemory((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        if (memory != null) {
            hashMap.put(IBaseHostPerformanceMonitor.MEM_JAVA_TOTAL, Long.valueOf(memory.javaTotalMemory));
            hashMap.put(IBaseHostPerformanceMonitor.MEM_JAVA_FREE, Long.valueOf(memory.javaFreeMemory));
            hashMap.put(IBaseHostPerformanceMonitor.MEM_JAVA_USED, Long.valueOf(memory.javaUsedMemory));
            hashMap.put(IBaseHostPerformanceMonitor.MEM_PSS_DALVIK, Long.valueOf(memory.pssDalvik));
            hashMap.put(IBaseHostPerformanceMonitor.MEM_PSS_NATIVE, Long.valueOf(memory.pssNative));
            hashMap.put(IBaseHostPerformanceMonitor.MEM_PSS_TOTAL, Long.valueOf(memory.pssTotal));
            hashMap.put(IBaseHostPerformanceMonitor.MEM_GRAPHICS, Long.valueOf(memory.graphics));
            hashMap.put(IBaseHostPerformanceMonitor.MEM_VMSIZE, Long.valueOf(memory.vmSize));
        }
        return hashMap;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public float getTemperature() {
        return TemperatureDataManager.getInstance().getTemperature();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public void startFpsTracer() {
        this.mFpsTracer.start();
        this.mFpsTracer.setIFPSCallBack(this.mFpsCallBack);
        this.mFpsTracer.setDropFrameCallback(this.mDropFrameCallback);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public void stopFpsTracer(FpsMonitorCallback fpsMonitorCallback) {
        this.mFpsMonitorCallback = (FpsMonitorCallback) ZeusTransformUtils.wrapperContextForParams(fpsMonitorCallback, FpsMonitorCallback.class, "com.byted.broadcast.lite");
        this.mFpsTracer.stop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryCallbackFps() {
        JSONObject jSONObject;
        FpsMonitorCallback fpsMonitorCallback = this.mFpsMonitorCallback;
        if (fpsMonitorCallback != null) {
            double d = this.mFps;
            if (d == 0.0d || (jSONObject = this.mDropFrames) == null) {
                return;
            }
            fpsMonitorCallback.onDataReady(d, jSONObject);
            this.mFpsMonitorCallback = null;
            this.mFps = 0.0d;
            this.mDropFrames = null;
        }
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public void stopBlockTracer(String str, BlockMonitorCallback blockMonitorCallback) {
        BlockMonitorCallback blockMonitorCallback2 = (BlockMonitorCallback) ZeusTransformUtils.wrapperContextForParams(blockMonitorCallback, BlockMonitorCallback.class, "com.byted.broadcast.lite");
        if (blockMonitorCallback2 != null) {
            blockMonitorCallback2.onDataReady(-1L, -1, -1L);
        }
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public void startFpsTracer(String str) {
        if (str == null || this.mFpsTracerMap.containsKey(str)) {
            return;
        }
        FpsTracer fpsTracer = new FpsTracer(str);
        DelegateAllCallback delegateAllCallback = new DelegateAllCallback();
        delegateAllCallback.setStartTime(SystemClock.elapsedRealtime());
        fpsTracer.setIBlockTimeCallBack(delegateAllCallback);
        fpsTracer.setDropFrameCallback(delegateAllCallback);
        fpsTracer.setIFPSCallBack(delegateAllCallback);
        this.mFpsTracerMap.put(str, fpsTracer);
        this.mDelegateAllCallbackMap.put(str, delegateAllCallback);
        fpsTracer.start();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public void stopFpsTracer(String str, FpsMonitorCallback fpsMonitorCallback, BlockMonitorCallback blockMonitorCallback) {
        FpsMonitorCallback fpsMonitorCallback2 = (FpsMonitorCallback) ZeusTransformUtils.wrapperContextForParams(fpsMonitorCallback, FpsMonitorCallback.class, "com.byted.broadcast.lite");
        BlockMonitorCallback blockMonitorCallback2 = (BlockMonitorCallback) ZeusTransformUtils.wrapperContextForParams(blockMonitorCallback, BlockMonitorCallback.class, "com.byted.broadcast.lite");
        FpsTracer fpsTracer = (FpsTracer) ZeusTransformUtils.preCheckCast(this.mFpsTracerMap.get(str), FpsTracer.class, "com.byted.broadcast.lite");
        DelegateAllCallback delegateAllCallback = (DelegateAllCallback) ZeusTransformUtils.preCheckCast(this.mDelegateAllCallbackMap.get(str), DelegateAllCallback.class, "com.byted.broadcast.lite");
        if (str != null && fpsTracer != null && delegateAllCallback != null) {
            delegateAllCallback.setStopTime(SystemClock.elapsedRealtime());
            delegateAllCallback.setFpsMonitorCallback(fpsMonitorCallback2);
            delegateAllCallback.setBlockMonitorCallback(blockMonitorCallback2);
            fpsTracer.stop();
            return;
        }
        if (fpsMonitorCallback2 != null) {
            fpsMonitorCallback2.onDataReady(-1.0d, null);
        }
        if (blockMonitorCallback2 != null) {
            blockMonitorCallback2.onDataReady(-1L, -1, -1L);
        }
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public void removeFpsTracer(String str) {
        this.mFpsTracerMap.remove(str);
        this.mDelegateAllCallbackMap.remove(str);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public void initGpuMonitor() {
        GraphicsMonitor.init();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public void startGpuMonitor() {
        GraphicsMonitor.start();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public double getGpuUsage() {
        return GraphicsMonitor.getByteGpu();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public void stopGpuMonitor() {
        GraphicsMonitor.stop();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class DelegateAllCallback implements FpsTracer.IBlockTimeCallBack, FpsTracer.IDropFrameCallback, FpsTracer.IFPSCallBack {
        private volatile BlockMonitorCallback mBlockMonitorCallback;
        private volatile JSONObject mDropFrames;
        private volatile double mFps;
        private volatile AtomicInteger mFpsCallbackCount = new AtomicInteger(0);
        private volatile FpsMonitorCallback mFpsMonitorCallback;
        private volatile long mStartTime;
        private volatile long mStopTime;

        public void setStartTime(long j) {
            this.mStartTime = j;
        }

        public void setStopTime(long j) {
            this.mStopTime = j;
        }

        public void setFpsMonitorCallback(FpsMonitorCallback fpsMonitorCallback) {
            this.mFpsMonitorCallback = (FpsMonitorCallback) ZeusTransformUtils.wrapperContextForParams(fpsMonitorCallback, FpsMonitorCallback.class, "com.byted.broadcast.lite");
        }

        public void setBlockMonitorCallback(BlockMonitorCallback blockMonitorCallback) {
            this.mBlockMonitorCallback = (BlockMonitorCallback) ZeusTransformUtils.wrapperContextForParams(blockMonitorCallback, BlockMonitorCallback.class, "com.byted.broadcast.lite");
        }

        public void blockTimeCallBack(long j, int i) {
            if (this.mBlockMonitorCallback != null) {
                this.mBlockMonitorCallback.onDataReady(j, i, this.mStopTime - this.mStartTime);
            }
        }

        public void dropFrame(JSONObject jSONObject) {
            this.mDropFrames = jSONObject;
            reportFpsInfo(this.mFpsCallbackCount.incrementAndGet());
        }

        public void fpsCallBack(double d) {
            this.mFps = d;
            reportFpsInfo(this.mFpsCallbackCount.incrementAndGet());
        }

        private void reportFpsInfo(int i) {
            if (i != 2 || this.mFpsMonitorCallback == null) {
                return;
            }
            this.mFpsMonitorCallback.onDataReady(this.mFps, this.mDropFrames);
        }
    }
}
