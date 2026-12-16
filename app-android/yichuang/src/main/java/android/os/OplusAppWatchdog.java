package android.os;

import android.graphics.HardwareRenderer;
import android.util.Log;
import com.android.internal.util.CollectionUtils;
import com.oplus.android.internal.util.OplusFrameworkStatsLog;
import java.lang.Thread;
import java.util.HashSet;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusAppWatchdog {
    private static final int APP_ID = 20082;
    private static final String EVENT_ID = "render_thread_block_timeout";
    private static final String TAG = "OplusAppWatchdog";
    private static final int WATCHDOG_MONITOR_INTERVAL_MS = 1000;
    private static final int WATCHDOG_MONITOR_TIMEOUT_MS = 3000;
    private static volatile OplusAppWatchdog sInstance;
    private boolean mNeedMonitor;
    private Set<HardwareRenderer> mThreadRenders;
    private final Object mWatchdogLock = new Object();
    private Thread mWatchdogThread;

    public static OplusAppWatchdog getInstance() {
        if (sInstance == null) {
            synchronized (OplusAppWatchdog.class) {
                if (sInstance == null) {
                    sInstance = new OplusAppWatchdog();
                }
            }
        }
        return sInstance;
    }

    private OplusAppWatchdog() {
        this.mNeedMonitor = true;
        if (SystemProperties.getBoolean("persist.sys.assert.panic", false) || "1".equals(SystemProperties.get("persist.sys.agingtest", "0")) || SystemProperties.get("ro.build.version.ota", "").contains("PRE")) {
            this.mNeedMonitor = false;
            Log.d(TAG, "monitor disabled");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addRenderThreadMonitor(HardwareRenderer threadedRenderer) {
        if (!this.mNeedMonitor || threadedRenderer == null) {
            return;
        }
        synchronized (this.mWatchdogLock) {
            if (this.mThreadRenders == null) {
                this.mThreadRenders = new HashSet(2);
            }
            this.mThreadRenders.add(threadedRenderer);
            if (this.mWatchdogThread == null) {
                this.mWatchdogThread = new Thread(new Runnable() { // from class: android.os.OplusAppWatchdog$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        OplusAppWatchdog.this.run();
                    }
                }, TAG);
                this.mWatchdogThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: android.os.OplusAppWatchdog$$ExternalSyntheticLambda1
                    @Override // java.lang.Thread.UncaughtExceptionHandler
                    public final void uncaughtException(Thread thread, Throwable th) {
                        Log.e(OplusAppWatchdog.TAG, "unexpected error", th);
                    }
                });
                this.mWatchdogThread.start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void removeRenderThreadMonitor(HardwareRenderer threadedRenderer) {
        if (!this.mNeedMonitor || threadedRenderer == null) {
            return;
        }
        synchronized (this.mWatchdogLock) {
            if (!CollectionUtils.isEmpty(this.mThreadRenders)) {
                this.mThreadRenders.remove(threadedRenderer);
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:36:0x00a6
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    /* JADX INFO: Access modifiers changed from: private */
    public void run() {
        /*
            r18 = this;
            r8 = r18
            java.lang.String r0 = "OplusAppWatchdog"
            java.lang.String r1 = "thread started"
            android.util.Log.d(r0, r1)
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r1 = 10
            r0.setPriority(r1)
        L13:
            r1 = 0
            r2 = 0
            r4 = 0
            r6 = 0
            java.lang.Object r9 = r8.mWatchdogLock
            monitor-enter(r9)
            java.util.Set<android.graphics.HardwareRenderer> r0 = r8.mThreadRenders     // Catch: java.lang.Throwable -> La6
            boolean r0 = com.android.internal.util.CollectionUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> La6
            if (r0 != 0) goto L6a
            long r10 = android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Throwable -> La6
            r6 = r10
            java.util.Set<android.graphics.HardwareRenderer> r0 = r8.mThreadRenders     // Catch: java.lang.Throwable -> La6
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> La6
        L30:
            boolean r10 = r0.hasNext()     // Catch: java.lang.Throwable -> La6
            if (r10 == 0) goto L65
            java.lang.Object r10 = r0.next()     // Catch: java.lang.Throwable -> La6
            android.graphics.HardwareRenderer r10 = (android.graphics.HardwareRenderer) r10     // Catch: java.lang.Throwable -> La6
            long r11 = r10.getLatestDrawStartTime()     // Catch: java.lang.Throwable -> La6
            r2 = r11
            long r11 = r10.getLatestDestroyStartTime()     // Catch: java.lang.Throwable -> La6
            r4 = r11
            r11 = 0
            int r13 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            r14 = 3000(0xbb8, double:1.482E-320)
            if (r13 <= 0) goto L54
            long r16 = r6 - r2
            int r13 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r13 > 0) goto L5e
        L54:
            int r11 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r11 <= 0) goto L64
            long r11 = r6 - r4
            int r11 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r11 <= 0) goto L64
        L5e:
            r0 = 1
            r10 = r0
            r11 = r2
            r13 = r4
            r15 = r6
            goto L6e
        L64:
            goto L30
        L65:
            r10 = r1
            r11 = r2
            r13 = r4
            r15 = r6
            goto L6e
        L6a:
            r10 = r1
            r11 = r2
            r13 = r4
            r15 = r6
        L6e:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> La0
            if (r10 == 0) goto L79
            r1 = r18
            r2 = r11
            r4 = r13
            r6 = r15
            r1.reportEventAndExit(r2, r4, r6)
        L79:
            r0 = 1000(0x3e8, double:4.94E-321)
            java.lang.Thread.sleep(r0)     // Catch: java.lang.InterruptedException -> L7f
            goto L9e
        L7f:
            r0 = move-exception
            r1 = r0
            r0 = r1
            java.lang.String r1 = "OplusAppWatchdog"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "error happened"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = r0.getMessage()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            android.util.Log.e(r1, r2)
        L9e:
            goto L13
        La0:
            r0 = move-exception
            r1 = r10
            r2 = r11
            r4 = r13
            r6 = r15
            goto La7
        La6:
            r0 = move-exception
        La7:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> La6
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.os.OplusAppWatchdog.run():void");
    }

    private void reportEventAndExit(long latestDrawStartTime, long latestDestroyStartTime, long monitorTime) {
        long faultReportTime = SystemClock.uptimeMillis();
        OplusFrameworkStatsLog.write(101311, APP_ID, String.valueOf(APP_ID), EVENT_ID, System.currentTimeMillis(), latestDrawStartTime, latestDestroyStartTime, monitorTime, faultReportTime);
        int sleepTimeMills = SystemProperties.getInt("persist.sys.oplus.render.block.time", 500);
        Log.e(TAG, "render thread is blocked over 3000, latestDrawStartTime: " + latestDrawStartTime + ", latestDestroyStartTime: " + latestDestroyStartTime + ", monitorTime: " + monitorTime + ", faultReportTime: " + faultReportTime + ", sleepTimeMills: " + sleepTimeMills + ", eventId: 101311");
        if (sleepTimeMills > 0) {
            try {
                Thread.sleep(sleepTimeMills);
            } catch (InterruptedException e) {
                Log.e(TAG, "error happened" + e.getMessage());
            }
        }
        System.exit(10);
    }
}
