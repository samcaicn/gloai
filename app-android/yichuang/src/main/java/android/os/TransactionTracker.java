package android.os;

import android.util.Log;
import com.android.internal.util.FastPrintWriter;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public class TransactionTracker {
    private final boolean mTraceThread = "1".equals(SystemProperties.get("persist.sys.traceipc.thread", "0"));
    private Map<String, Long> mTraces;

    private void resetTraces() {
        synchronized (this) {
            this.mTraces = new HashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TransactionTracker() {
        resetTraces();
    }

    public void addTrace(Throwable tr) {
        String trace = Log.getStackTraceString(tr);
        if (this.mTraceThread) {
            trace = "Caller: " + Thread.currentThread().getName() + "\n" + trace;
        }
        synchronized (this) {
            if (this.mTraces.containsKey(trace)) {
                this.mTraces.put(trace, Long.valueOf(this.mTraces.get(trace).longValue() + 1));
            } else {
                this.mTraces.put(trace, 1L);
            }
        }
    }

    public void writeTracesToFile(ParcelFileDescriptor fd) {
        if (this.mTraces.isEmpty()) {
            return;
        }
        FastPrintWriter fastPrintWriter = new FastPrintWriter(new FileOutputStream(fd.getFileDescriptor()));
        synchronized (this) {
            for (String trace : this.mTraces.keySet()) {
                fastPrintWriter.println("Count: " + this.mTraces.get(trace));
                fastPrintWriter.println("Trace: " + trace);
                fastPrintWriter.println();
            }
        }
        fastPrintWriter.flush();
    }

    public void clearTraces() {
        resetTraces();
    }
}
