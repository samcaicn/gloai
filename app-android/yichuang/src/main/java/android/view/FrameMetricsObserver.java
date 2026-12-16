package android.view;

import android.graphics.HardwareRendererObserver;
import android.os.Handler;
import android.view.Window;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class FrameMetricsObserver implements HardwareRendererObserver.OnFrameMetricsAvailableListener {
    private final FrameMetrics mFrameMetrics = new FrameMetrics();
    final Window.OnFrameMetricsAvailableListener mListener;
    private final HardwareRendererObserver mObserver;
    private final WeakReference<Window> mWindow;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FrameMetricsObserver(Window window, Handler handler, Window.OnFrameMetricsAvailableListener listener) {
        this.mWindow = new WeakReference<>(window);
        this.mListener = listener;
        this.mObserver = new HardwareRendererObserver(this, this.mFrameMetrics.mTimingData, handler, false);
    }

    public void onFrameMetricsAvailable(int dropCountSinceLastInvocation) {
        if (this.mWindow.get() != null) {
            this.mListener.onFrameMetricsAvailable(this.mWindow.get(), this.mFrameMetrics, dropCountSinceLastInvocation);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HardwareRendererObserver getRendererObserver() {
        return this.mObserver;
    }
}
