package com.airbnb.lottie.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.opt.OptConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LExecutor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/airbnb/lottie/utils/LExecutor;", "", "()V", "drawTasks", "", "handlers", "Ljava/util/ArrayList;", "Landroid/os/Handler;", "Lkotlin/collections/ArrayList;", "workers", "Ljava/util/concurrent/ConcurrentHashMap;", "", "work", "lottieDrawable", "Lcom/airbnb/lottie/LottieDrawable;", "lottie_release"}, k = 1, mv = {1, 1, 15})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LExecutor {
    private static long drawTasks;
    public static final LExecutor INSTANCE = new LExecutor();
    private static final ConcurrentHashMap<Integer, Handler> workers = new ConcurrentHashMap<>();
    private static final ArrayList<Handler> handlers = new ArrayList<>();

    private LExecutor() {
    }

    public final Handler work(LottieDrawable lottieDrawable) {
        Handler handler;
        l.d(lottieDrawable, "lottieDrawable");
        ConcurrentHashMap<Integer, Handler> concurrentHashMap = workers;
        synchronized (concurrentHashMap) {
            int hashCode = lottieDrawable.hashCode();
            if (!concurrentHashMap.containsKey(Integer.valueOf(hashCode))) {
                int max = Math.max(OptConfig.Settings.maxAsyncDrawThreads, 1);
                long j = drawTasks;
                drawTasks = 1 + j;
                int i = (int) (j % max);
                ArrayList<Handler> arrayList = handlers;
                if (arrayList.size() > i) {
                    Map map = (Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite");
                    Integer valueOf = Integer.valueOf(hashCode);
                    Handler handler2 = arrayList.get(i);
                    l.b(handler2, "handlers[groupId]");
                    map.put(valueOf, handler2);
                    Handler handler3 = concurrentHashMap.get(Integer.valueOf(hashCode));
                    if (handler3 == null) {
                        l.a();
                    }
                    l.b(handler3, "workers[key]!!");
                    handler = (Handler) ZeusTransformUtils.preCheckCast(handler3, Handler.class, "com.byted.broadcast.lite");
                } else {
                    long currentTimeMillis = System.currentTimeMillis();
                    HandlerThread handlerThread = new HandlerThread("LottieWorkThread-" + i);
                    handlerThread.start();
                    Handler handler4 = new Handler(handlerThread.getLooper());
                    arrayList.add(handler4);
                    ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(Integer.valueOf(hashCode), handler4);
                    if (OptConfig.DEBUG) {
                        Log.d(L.TAG, "LExecutor work thread create cost: " + (System.currentTimeMillis() - currentTimeMillis));
                    }
                    handler = handler4;
                }
                return handler;
            }
            Handler handler5 = concurrentHashMap.get(Integer.valueOf(hashCode));
            if (handler5 == null) {
                l.a();
            }
            return (Handler) ZeusTransformUtils.preCheckCast(handler5, Handler.class, "com.byted.broadcast.lite");
        }
    }
}
