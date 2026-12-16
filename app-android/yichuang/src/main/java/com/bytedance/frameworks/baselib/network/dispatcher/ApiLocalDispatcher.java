package com.bytedance.frameworks.baselib.network.dispatcher;

import android.os.Process;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.frameworks.baselib.network.dispatcher.IRequest;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.BlockingQueue;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class ApiLocalDispatcher extends Thread {
    private static final String TAG = "ApiLocalDispatcher";
    private final BlockingQueue<IRequest> mLocalQueue;
    private final BlockingQueue<IRequest> mNetworkQueue;
    private volatile boolean mQuit;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiLocalDispatcher(BlockingQueue<IRequest> blockingQueue, BlockingQueue<IRequest> blockingQueue2) {
        super("ApiLocalDispatcher-Thread");
        BlockingQueue<IRequest> blockingQueue3 = (BlockingQueue) ZeusTransformUtils.wrapperContextForParams(blockingQueue, BlockingQueue.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        BlockingQueue<IRequest> blockingQueue4 = (BlockingQueue) ZeusTransformUtils.wrapperContextForParams(blockingQueue2, BlockingQueue.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mQuit = false;
        this.mLocalQueue = blockingQueue3;
        this.mNetworkQueue = blockingQueue4;
    }

    public void quit() {
        this.mQuit = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                IRequest iRequest = (IRequest) ZeusTransformUtils.preCheckCast(this.mLocalQueue.take(), IRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                ApiThread apiThread = ZeusTransformUtils.instanceOf(iRequest, ApiThread.class) ? (ApiThread) ZeusTransformUtils.preCheckCast(iRequest, ApiThread.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
                if (apiThread != null) {
                    String name = Thread.currentThread().getName();
                    String name2 = apiThread.getName();
                    try {
                    } catch (Throwable th) {
                        Logger.e(TAG, "Unhandled exception: " + th);
                    }
                    if (!apiThread.isCanceled()) {
                        if (!StringUtils.isEmpty(name2) && !StringUtils.isEmpty(name)) {
                            Thread.currentThread().setName("ApiLocalDispatcher-" + name2);
                        }
                        if (Logger.debug()) {
                            Logger.d(TAG, "run4Local " + name2 + ", queue size: " + this.mLocalQueue.size() + " " + this.mNetworkQueue.size());
                        }
                        if (!apiThread.run4Local()) {
                            if (apiThread.getPriority() == IRequest.Priority.IMMEDIATE) {
                                ThreadPlus.submitRunnable(apiThread);
                            } else {
                                this.mNetworkQueue.add(apiThread);
                            }
                        }
                        if (!StringUtils.isEmpty(name2) && !StringUtils.isEmpty(name)) {
                            Thread.currentThread().setName(name);
                        }
                    }
                }
            } catch (InterruptedException unused) {
                if (this.mQuit) {
                    return;
                }
            }
        }
    }
}
