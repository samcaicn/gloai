package android.net.connectivity.org.chromium.base.jank_tracker;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.net.connectivity.org.chromium.base.ContextUtils;
import android.net.connectivity.org.chromium.base.TimeUtils;
import android.net.connectivity.org.chromium.base.TraceEvent;
import android.view.Display;
import android.view.FrameMetrics;
import android.view.Window;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class FrameMetricsListener implements Window.OnFrameMetricsAvailableListener {
    private final FrameMetricsStore mFrameMetricsStore;
    private long mVsyncInterval;
    private DisplayListenerBackend mBackend = new DisplayListenerBackend();
    private AtomicBoolean mIsRecording = new AtomicBoolean(false);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    private class DisplayListenerBackend implements DisplayManager.DisplayListener {
        private DisplayListenerBackend() {
        }

        public void startListening() {
            Context appCtx = ContextUtils.getApplicationContext();
            DisplayManager displayManager = (DisplayManager) appCtx.getSystemService("display");
            displayManager.registerDisplayListener(this, null);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int sdkDisplayId) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int sdkDisplayId) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int sdkDisplayId) {
            FrameMetricsListener.this.maybeUpdateRefreshRate();
        }
    }

    public FrameMetricsListener(FrameMetricsStore frameMetricsStore) {
        this.mFrameMetricsStore = frameMetricsStore;
        this.mBackend.startListening();
        maybeUpdateRefreshRate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeUpdateRefreshRate() {
        Context appCtx = ContextUtils.getApplicationContext();
        DisplayManager displayManager = (DisplayManager) appCtx.getSystemService("display");
        Display display = displayManager.getDisplay(0);
        if (display == null) {
            return;
        }
        float refreshRate = display.getRefreshRate();
        this.mVsyncInterval = TimeUtils.NANOSECONDS_PER_MILLISECOND / refreshRate;
        TraceEvent.instant("FrameMetricsListener.maybeUpdateRefreshRate", Long.toString(this.mVsyncInterval));
    }

    public void setIsListenerRecording(boolean isRecording) {
        this.mIsRecording.set(isRecording);
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int dropCountSinceLastInvocation) {
        if (!this.mIsRecording.get()) {
            return;
        }
        long frameTotalDurationNs = frameMetrics.getMetric(8);
        long frame_start_vsync_ts = frameMetrics.getMetric(11);
        TraceEvent e = TraceEvent.scoped("onFrameMetricsAvailable", Long.toString(frameTotalDurationNs));
        try {
            long deadlineNs = frameMetrics.getMetric(13);
            int missedVsyncs = 0;
            if (frameTotalDurationNs >= deadlineNs) {
                long frameDeadlineDeltaUs = (frameTotalDurationNs - deadlineNs) / 1000;
                missedVsyncs = (int) ((this.mVsyncInterval + frameDeadlineDeltaUs) / this.mVsyncInterval);
            }
            this.mFrameMetricsStore.addFrameMeasurement(frameTotalDurationNs, missedVsyncs, frame_start_vsync_ts);
            if (e != null) {
                e.close();
            }
        } finally {
        }
    }
}
