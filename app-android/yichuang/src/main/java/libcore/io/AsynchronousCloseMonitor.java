package libcore.io;

import java.io.FileDescriptor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class AsynchronousCloseMonitor {
    public static native void signalBlockedThreads(FileDescriptor fileDescriptor);

    private AsynchronousCloseMonitor() {
    }
}
