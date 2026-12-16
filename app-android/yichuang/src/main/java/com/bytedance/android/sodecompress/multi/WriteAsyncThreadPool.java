package com.bytedance.android.sodecompress.multi;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.multi.filewriter.MultiFileSplitWriter;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WriteAsyncThreadPool {
    private static final int DEFAULT_TIMEOUT = 10;
    private static final int MAX_THREAD_SIZE = 4;
    private static final TimeUnit DEFAULT_TIME_UNIT = TimeUnit.SECONDS;
    private static ExecutorService threadPool = PThreadExecutorsUtils.newFixedThreadPool(4, new WriteAsyncThreadFactory());

    public static void execute(WriteAsyncRunnable writeAsyncRunnable) {
        threadPool.execute(writeAsyncRunnable);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class WriteAsyncThreadFactory implements ThreadFactory {
        private volatile int threadCount;

        private WriteAsyncThreadFactory() {
            this.threadCount = 0;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            int i;
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            synchronized (this) {
                i = this.threadCount;
                this.threadCount = i + 1;
            }
            return new Thread(runnable2, "so-write-" + i);
        }
    }

    public static WriteAsyncRunnable getDefaultWriteAsyncRunnable(WriteObjectBlockingDeque<WriteObject> writeObjectBlockingDeque, final MultiFileSplitWriter multiFileSplitWriter) {
        return new WriteAsyncRunnable(writeObjectBlockingDeque) { // from class: com.bytedance.android.sodecompress.multi.WriteAsyncThreadPool.1
            @Override // com.bytedance.android.sodecompress.multi.WriteAsyncThreadPool.WriteAsyncRunnable
            public int getRetryTime() {
                return 3;
            }

            @Override // com.bytedance.android.sodecompress.multi.WriteAsyncThreadPool.WriteAsyncRunnable
            public int getTimeout() {
                return 10;
            }

            @Override // com.bytedance.android.sodecompress.multi.WriteAsyncThreadPool.WriteAsyncRunnable
            public TimeUnit getTimeUnit() {
                return WriteAsyncThreadPool.DEFAULT_TIME_UNIT;
            }

            @Override // com.bytedance.android.sodecompress.multi.WriteAsyncThreadPool.WriteAsyncRunnable
            public void execute(WriteObject writeObject) {
                try {
                    multiFileSplitWriter.write(writeObject);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        };
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class WriteAsyncRunnable implements Runnable {
        private int mHasRetryTime = 0;
        private WriteObjectBlockingDeque mWriteObjectDeque;

        public abstract void execute(WriteObject writeObject);

        public abstract int getRetryTime();

        public abstract TimeUnit getTimeUnit();

        public abstract int getTimeout();

        public WriteAsyncRunnable(WriteObjectBlockingDeque<WriteObject> writeObjectBlockingDeque) {
            this.mWriteObjectDeque = writeObjectBlockingDeque;
        }

        @Override // java.lang.Runnable
        public void run() {
            WriteObject writeObject;
            long j = 0;
            while (true) {
                if (this.mWriteObjectDeque.getCanShutdown() && this.mWriteObjectDeque.size() == 0) {
                    break;
                }
                try {
                    writeObject = (WriteObject) ZeusTransformUtils.preCheckCast(this.mWriteObjectDeque.poll(getTimeout(), getTimeUnit()), WriteObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                } catch (InterruptedException unused) {
                    int i = this.mHasRetryTime + 1;
                    this.mHasRetryTime = i;
                    if (i > getRetryTime()) {
                        break;
                    }
                }
                if (writeObject == null) {
                    break;
                }
                long nanoTime = System.nanoTime();
                execute(writeObject);
                j += System.nanoTime() - nanoTime;
                this.mHasRetryTime = 0;
            }
            System.out.println("total write use time: " + ((j / 1000) / 1000) + " ms");
        }
    }
}
