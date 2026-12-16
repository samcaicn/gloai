package com.bytedance.frameworks.baselib.network.http.retrofit;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.dispatcher.ApiTask;
import com.bytedance.frameworks.baselib.network.dispatcher.IRequest;
import com.bytedance.frameworks.baselib.network.dispatcher.IRequestQueue;
import com.bytedance.frameworks.baselib.network.dispatcher.RequestQueue;
import com.bytedance.frameworks.baselib.network.dispatcher.ThreadPoolConfig;
import com.bytedance.retrofit2.SsRunnable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SsHttpExecutor implements Executor {
    private static volatile IRequestQueue sRequestQueue;

    public static void setRequestQueue(RequestQueue requestQueue) {
        sRequestQueue = requestQueue;
    }

    public static void setThreadPoolConfig(ThreadPoolConfig threadPoolConfig) {
        RequestQueue.setThreadPoolConfig(threadPoolConfig);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        IRequest.Priority priority;
        boolean z;
        int i;
        IRequest.Priority priority2;
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (runnable2 != null) {
            IRequest.Priority priority3 = IRequest.Priority.NORMAL;
            if (ZeusTransformUtils.instanceOf(runnable2, SsRunnable.class)) {
                SsRunnable ssRunnable = (SsRunnable) ZeusTransformUtils.preCheckCast(runnable2, SsRunnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                int priority4 = ssRunnable.priority();
                if (priority4 == 0) {
                    priority2 = IRequest.Priority.LOW;
                } else {
                    if (1 != priority4) {
                        if (2 == priority4) {
                            priority2 = IRequest.Priority.HIGH;
                        } else if (3 == priority4) {
                            priority2 = IRequest.Priority.IMMEDIATE;
                        }
                    }
                    priority2 = IRequest.Priority.NORMAL;
                }
                boolean isStreaming = ssRunnable.isStreaming();
                i = ssRunnable.getRequestDelayTime();
                priority = priority2;
                z = isStreaming;
            } else {
                priority = priority3;
                z = false;
                i = 0;
            }
            if (sRequestQueue == null) {
                sRequestQueue = RequestQueue.getDefaultRequestQueue();
            }
            ApiTask apiTask = new ApiTask("NetExecutor", priority, i, runnable2, z);
            if (z) {
                sRequestQueue.addDownload(apiTask);
            } else {
                sRequestQueue.add(apiTask);
            }
        }
    }
}
