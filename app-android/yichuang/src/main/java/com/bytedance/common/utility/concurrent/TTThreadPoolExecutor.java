package com.bytedance.common.utility.concurrent;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TTThreadPoolExecutor extends PThreadPoolExecutor {
    private static final RejectedExecutionHandler DEFAULT_HANDLER = new ThreadPoolExecutor.AbortPolicy();

    public void shutdown() {
    }

    public TTThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue) {
        super(i, i2, j, timeUnit, (BlockingQueue) ZeusTransformUtils.wrapperContextForParams(blockingQueue, BlockingQueue.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Executors.defaultThreadFactory(), DEFAULT_HANDLER);
    }

    public TTThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j, timeUnit, (BlockingQueue) ZeusTransformUtils.wrapperContextForParams(blockingQueue, BlockingQueue.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Executors.defaultThreadFactory(), (RejectedExecutionHandler) ZeusTransformUtils.wrapperContextForParams(rejectedExecutionHandler, RejectedExecutionHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public TTThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, (BlockingQueue) ZeusTransformUtils.wrapperContextForParams(blockingQueue, BlockingQueue.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ThreadFactory) ZeusTransformUtils.wrapperContextForParams(threadFactory, ThreadFactory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), DEFAULT_HANDLER);
    }

    public TTThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j, timeUnit, (BlockingQueue) ZeusTransformUtils.wrapperContextForParams(blockingQueue, BlockingQueue.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ThreadFactory) ZeusTransformUtils.wrapperContextForParams(threadFactory, ThreadFactory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (RejectedExecutionHandler) ZeusTransformUtils.wrapperContextForParams(rejectedExecutionHandler, RejectedExecutionHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public List<Runnable> shutdownNow() {
        return new ArrayList();
    }
}
