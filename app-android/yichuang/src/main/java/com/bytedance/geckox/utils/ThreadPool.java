package com.bytedance.geckox.utils;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.policy.queue.DefaultUpdateExecutor;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ThreadPool {
    private Executor checkUpdateExecutor;
    private DefaultUpdateExecutor defaultUpdateExecutor;

    private ThreadPool() {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class SingletonHolder {
        private static ThreadPool instance = new ThreadPool();

        private SingletonHolder() {
        }
    }

    public static ThreadPool inst() {
        return SingletonHolder.instance;
    }

    public Executor getDefaultCheckUpdateExecutor() {
        if (this.checkUpdateExecutor == null) {
            this.checkUpdateExecutor = PThreadExecutorsUtils.newSingleThreadExecutor(new ThreadFactory() { // from class: com.bytedance.geckox.utils.ThreadPool.1
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    Thread thread = new Thread((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    thread.setName("gecko-check-update-thread");
                    thread.setPriority(3);
                    return thread;
                }
            });
        }
        return this.checkUpdateExecutor;
    }

    public Executor newDefaultCheckUpdateExecutor() {
        return PThreadExecutorsUtils.newSingleThreadExecutor(new ThreadFactory() { // from class: com.bytedance.geckox.utils.ThreadPool.2
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                thread.setName("gecko-check-update-thread");
                thread.setPriority(3);
                return thread;
            }
        });
    }

    public DefaultUpdateExecutor getDefaultPriorityUpdateExecutor() {
        if (this.defaultUpdateExecutor == null) {
            this.defaultUpdateExecutor = new DefaultUpdateExecutor();
        }
        return this.defaultUpdateExecutor;
    }
}
