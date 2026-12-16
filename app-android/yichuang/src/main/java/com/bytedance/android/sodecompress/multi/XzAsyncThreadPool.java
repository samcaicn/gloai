package com.bytedance.android.sodecompress.multi;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.log.Log;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class XzAsyncThreadPool {
    private static final int MAX_THREAD_SIZE = 4;
    private static final String TAG = "XzAsyncThreadPool";
    private static ExecutorService threadPool = PThreadExecutorsUtils.newFixedThreadPool(4, new DecompressAsyncThreadFactory());

    public static void execute(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Log.d(TAG, "start execute runnable.");
        threadPool.execute(runnable2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class DecompressAsyncThreadFactory implements ThreadFactory {
        private volatile int threadCount;

        private DecompressAsyncThreadFactory() {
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
            return new Thread(runnable2, "so-decompress-" + i);
        }
    }
}
