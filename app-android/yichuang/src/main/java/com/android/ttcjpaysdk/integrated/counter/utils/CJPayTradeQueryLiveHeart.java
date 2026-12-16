package com.android.ttcjpaysdk.integrated.counter.utils;

import android.os.Handler;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: CJPayTradeQueryLiveHeart.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\"B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u001cH\u0007J\u0006\u0010\u001e\u001a\u00020\fJ\b\u0010\u001f\u001a\u00020\u001cH\u0016J\u0006\u0010 \u001a\u00020\u001cJ\u0006\u0010!\u001a\u00020\u001cR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayTradeQueryLiveHeart;", "Ljava/lang/Runnable;", "timeSpan", "", "maxRequestCount", "(II)V", "mCurrentRequestCount", "getMCurrentRequestCount", "()I", "setMCurrentRequestCount", "(I)V", "mIsQueryConnecting", "", "getMIsQueryConnecting", "()Z", "setMIsQueryConnecting", "(Z)V", "mIsRunning", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mThread", "Ljava/lang/Thread;", "onTradeQueryListener", "Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayTradeQueryLiveHeart$OnTradeQueryListener;", "getOnTradeQueryListener", "()Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayTradeQueryLiveHeart$OnTradeQueryListener;", "setOnTradeQueryListener", "(Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayTradeQueryLiveHeart$OnTradeQueryListener;)V", "askPayResult", "", "goOnQuerying", "isLastRequest", "run", "start", "stop", "OnTradeQueryListener", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayTradeQueryLiveHeart implements Runnable {
    private int mCurrentRequestCount;
    private volatile boolean mIsQueryConnecting;
    private AtomicBoolean mIsRunning;
    private Thread mThread;
    private int maxRequestCount;
    private OnTradeQueryListener onTradeQueryListener;
    private final int timeSpan;

    /* compiled from: CJPayTradeQueryLiveHeart.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayTradeQueryLiveHeart$OnTradeQueryListener;", "", "onTradeQuery", "", "params", "", "", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnTradeQueryListener {
        void onTradeQuery(Map<String, String> params);
    }

    public CJPayTradeQueryLiveHeart(int i, int i2) {
        this.timeSpan = i;
        this.maxRequestCount = i2;
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.mIsRunning = atomicBoolean;
        atomicBoolean.set(true);
        this.mThread = new Thread((Runnable) ZeusTransformUtils.preCheckCast(this, Runnable.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ CJPayTradeQueryLiveHeart(int i, int i2, int i3, g gVar) {
        this(i, (i3 & 2) != 0 ? 5 : i2);
    }

    public final int getMCurrentRequestCount() {
        return this.mCurrentRequestCount;
    }

    public final void setMCurrentRequestCount(int i) {
        this.mCurrentRequestCount = i;
    }

    public final boolean getMIsQueryConnecting() {
        return this.mIsQueryConnecting;
    }

    public final void setMIsQueryConnecting(boolean z) {
        this.mIsQueryConnecting = z;
    }

    public final OnTradeQueryListener getOnTradeQueryListener() {
        return this.onTradeQueryListener;
    }

    public final void setOnTradeQueryListener(OnTradeQueryListener onTradeQueryListener) {
        this.onTradeQueryListener = (OnTradeQueryListener) ZeusTransformUtils.wrapperContextForParams(onTradeQueryListener, OnTradeQueryListener.class, "com.byted.broadcast.lite");
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.mIsRunning.get()) {
            int i = this.mCurrentRequestCount;
            int i2 = this.maxRequestCount;
            if ((i < i2 || i2 == -1) && !this.mIsQueryConnecting) {
                this.mCurrentRequestCount++;
                askPayResult();
            }
        }
    }

    public final void start() {
        this.mIsRunning.set(true);
        Thread thread = this.mThread;
        if (thread != null) {
            if (thread == null) {
                l.a();
            }
            if (thread.isAlive()) {
                return;
            }
        }
        Thread thread2 = this.mThread;
        if (thread2 != null) {
            thread2.start();
        }
    }

    public final void stop() {
        this.mIsRunning.set(false);
        this.mThread = (Thread) ZeusTransformUtils.preCheckCast((Object) null, Thread.class, "com.byted.broadcast.lite");
    }

    private final void askPayResult() {
        try {
            HashMap hashMap = new HashMap();
            OnTradeQueryListener onTradeQueryListener = this.onTradeQueryListener;
            if (onTradeQueryListener != null) {
                onTradeQueryListener.onTradeQuery((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
            }
            this.mIsQueryConnecting = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void goOnQuerying() {
        this.mIsQueryConnecting = false;
        new Handler().postDelayed((Runnable) ZeusTransformUtils.preCheckCast(this, Runnable.class, "com.byted.broadcast.lite"), this.timeSpan);
    }

    public final boolean isLastRequest() {
        return this.mCurrentRequestCount >= this.maxRequestCount;
    }
}
