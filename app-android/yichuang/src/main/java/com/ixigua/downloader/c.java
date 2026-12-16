package com.ixigua.downloader;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.concurrent.SimpleThreadFactory;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: GlobalConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private static ThreadPoolExecutor a;
    private ExecutorService b;

    private c(ExecutorService executorService) {
        ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (executorService2 != null) {
            this.b = executorService2;
        } else {
            this.b = a();
        }
    }

    static ExecutorService a() {
        if (a == null) {
            synchronized (c.class) {
                if (a == null) {
                    PThreadPoolExecutor pThreadPoolExecutor = new PThreadPoolExecutor(6, 6, 60L, TimeUnit.SECONDS, new PriorityBlockingQueue(), new SimpleThreadFactory("downloader"));
                    a = pThreadPoolExecutor;
                    pThreadPoolExecutor.allowCoreThreadTimeOut(true);
                }
            }
        }
        return a;
    }

    /* compiled from: GlobalConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class a {
        private ExecutorService a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public c a() {
            return new c(this.a);
        }
    }
}
