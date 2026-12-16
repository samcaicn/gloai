package com.ss.android.ugc.aweme.a;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ThreadPoolStore.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class j {
    private final Map<String, WeakReference<ExecutorService>> a = new HashMap();
    private Map<k, AtomicInteger> b = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(k kVar, ExecutorService executorService, boolean z) {
        ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, "com.byted.broadcast.lite");
        if (z) {
            this.a.put(kVar.name(), new WeakReference<>(executorService2));
            return;
        }
        if (this.b.get(kVar) == null) {
            this.b.put(kVar, new AtomicInteger(0));
        }
        this.a.put(kVar.name() + "_" + ((AtomicInteger) ZeusTransformUtils.preCheckCast(this.b.get(kVar), AtomicInteger.class, "com.byted.broadcast.lite")).incrementAndGet(), new WeakReference<>(executorService2));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator<Map.Entry<String, WeakReference<ExecutorService>>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
            if (((WeakReference) ZeusTransformUtils.preCheckCast(entry.getValue(), WeakReference.class, "com.byted.broadcast.lite")).get() != null) {
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) ZeusTransformUtils.preCheckCast(((WeakReference) ZeusTransformUtils.preCheckCast(entry.getValue(), WeakReference.class, "com.byted.broadcast.lite")).get(), ThreadPoolExecutor.class, "com.byted.broadcast.lite");
                sb.append("pool=");
                sb.append(str);
                sb.append(", core.size=");
                sb.append(threadPoolExecutor.getCorePoolSize());
                sb.append(", pool.size=");
                sb.append(threadPoolExecutor.getPoolSize());
                sb.append(", largest.pool.size=");
                sb.append(threadPoolExecutor.getLargestPoolSize());
                sb.append(", queue.size=");
                sb.append(threadPoolExecutor.getQueue().size());
                sb.append(", task.count=");
                sb.append(threadPoolExecutor.getTaskCount());
                sb.append(", task.completed.count=");
                sb.append(threadPoolExecutor.getCompletedTaskCount());
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
