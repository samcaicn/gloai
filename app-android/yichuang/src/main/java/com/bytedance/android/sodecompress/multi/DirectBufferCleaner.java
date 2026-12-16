package com.bytedance.android.sodecompress.multi;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.log.Log;
import com.bytedance.android.sodecompress.utils.StringUtils;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.MappedByteBuffer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DirectBufferCleaner {
    private static final String TAG = "DirectBufferCleaner";
    private static ExecutorService cleanPool = PThreadExecutorsUtils.newSingleThreadExecutor(new CleanerThreadFactory());

    public static void clean(MappedByteBuffer mappedByteBuffer, String str, OnFlushDiskCompleteListener onFlushDiskCompleteListener) {
        cleanPool.execute(new Runnable(mappedByteBuffer, str, (OnFlushDiskCompleteListener) ZeusTransformUtils.wrapperContextForParams(onFlushDiskCompleteListener, OnFlushDiskCompleteListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.bytedance.android.sodecompress.multi.DirectBufferCleaner.1
            final /* synthetic */ String val$dataAbsPath;
            final /* synthetic */ OnFlushDiskCompleteListener val$listener;
            final /* synthetic */ MappedByteBuffer val$mappedByteBuffer;

            {
                this.val$listener = (OnFlushDiskCompleteListener) ZeusTransformUtils.wrapperContextForParams(r5, OnFlushDiskCompleteListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.val$mappedByteBuffer != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    try {
                        this.val$mappedByteBuffer.force();
                    } catch (Throwable th) {
                        Log.w(DirectBufferCleaner.TAG, "Exception while force data to disk!Exception is " + StringUtils.stacktrace2string(th));
                    }
                    Log.d(DirectBufferCleaner.TAG, "Force data " + this.val$dataAbsPath + " to disk! And use time: " + (System.currentTimeMillis() - currentTimeMillis));
                    this.val$listener.onFlushDiskComplete();
                }
            }
        });
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class CleanerThreadFactory implements ThreadFactory {
        private CleanerThreadFactory() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "direct-buffer-clean");
        }
    }
}
