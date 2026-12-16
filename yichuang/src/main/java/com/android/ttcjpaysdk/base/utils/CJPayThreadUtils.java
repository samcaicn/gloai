package com.android.ttcjpaysdk.base.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayThreadUtils {
    private static volatile CJPayThreadUtils instance;
    private volatile HandlerThread mHandlerThread = new HandlerThread("CJPayThreadUtils");
    private volatile Handler mainHandler;
    private volatile Handler workerHandler;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface SyncCallBack<T> {
        void onUIExecute(T t);

        T onWorkerExecute();
    }

    private CJPayThreadUtils() {
        this.mHandlerThread.start();
        this.workerHandler = new Handler(this.mHandlerThread.getLooper());
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    public static CJPayThreadUtils getInstance() {
        if (instance == null) {
            synchronized (CJPayThreadUtils.class) {
                if (instance == null) {
                    instance = new CJPayThreadUtils();
                }
            }
        }
        return instance;
    }

    public synchronized void runOnUIThread(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (this.mainHandler != null) {
            this.mainHandler.post(runnable2);
        }
    }

    public synchronized void runOnUIThreadDelay(Runnable runnable, int i) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (this.mainHandler != null) {
            this.mainHandler.postDelayed(runnable2, i);
        }
    }

    public synchronized void runOnWorkThread(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (this.workerHandler != null) {
            this.workerHandler.post(runnable2);
        }
    }

    public synchronized void runOnWorkThreadDelay(Runnable runnable, int i) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (this.workerHandler != null) {
            this.workerHandler.postDelayed(runnable2, i);
        }
    }

    public synchronized <T> void runOnWorkSyncUI(SyncCallBack<T> syncCallBack) {
        SyncCallBack syncCallBack2 = (SyncCallBack) ZeusTransformUtils.wrapperContextForParams(syncCallBack, SyncCallBack.class, "com.byted.broadcast.lite");
        if (this.workerHandler != null) {
            this.workerHandler.post(new Runnable(this, syncCallBack2) { // from class: com.android.ttcjpaysdk.base.utils.CJPayThreadUtils.1
                final /* synthetic */ CJPayThreadUtils this$0;
                final /* synthetic */ SyncCallBack val$callBack;

                {
                    SyncCallBack syncCallBack3 = (SyncCallBack) ZeusTransformUtils.wrapperContextForParams(syncCallBack2, SyncCallBack.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.val$callBack = syncCallBack3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    final Object onWorkerExecute = this.val$callBack.onWorkerExecute();
                    if (this.this$0.mainHandler != null) {
                        this.this$0.mainHandler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.utils.CJPayThreadUtils.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass1.this.val$callBack.onUIExecute(onWorkerExecute);
                            }
                        });
                    }
                }
            });
        }
    }
}
