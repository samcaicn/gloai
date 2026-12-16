package com.bytedance.android.livesdkapi.depend.log;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.android.livesdkapi.depend.log.LiveSingleExecutor;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveTaskManager {
    private static final int DEFAULT_CAPACITY = 64;
    private static final String TAG = "LiveTaskManager";
    private static volatile LiveTaskManager inst;
    private static volatile LiveSingleExecutor.RejectionHandler sRejectHandler;
    private Executor mExecutor;
    private boolean mIsInit = false;
    private Handler mMainHandler;
    private static final String DEFAULT_THREAD_NAME = LiveTaskManager.class.getSimpleName() + "-Thread";
    private static final LiveSingleExecutor.RejectionHandler DEFAULT_REJECTION_HANDLER = new LiveSingleExecutor.RejectionHandler() { // from class: com.bytedance.android.livesdkapi.depend.log.LiveTaskManager.1
        @Override // com.bytedance.android.livesdkapi.depend.log.LiveSingleExecutor.RejectionHandler
        public void onRejected() {
            Logger.e(LiveTaskManager.TAG, "Task count exceeded, rejection triggered. ");
            if (LiveTaskManager.sRejectHandler != null) {
                LiveTaskManager.sRejectHandler.onRejected();
            }
        }
    };

    public static LiveTaskManager inst() {
        if (inst == null) {
            synchronized (LiveTaskManager.class) {
                if (inst == null) {
                    inst = new LiveTaskManager();
                    inst.init();
                }
            }
        }
        return inst;
    }

    private static void checkInit(LiveTaskManager liveTaskManager) {
        if (!liveTaskManager.mIsInit) {
            throw new IllegalStateException("LiveTaskManager: Must call init() before use.");
        }
    }

    private static Runnable async(Handler handler, Callable callable, int i) {
        return new Runnable(handler, (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i) { // from class: com.bytedance.android.livesdkapi.depend.log.LiveTaskManager.2
            final /* synthetic */ Callable val$c;
            final /* synthetic */ Handler val$handler;
            final /* synthetic */ int val$what;

            {
                this.val$c = (Callable) ZeusTransformUtils.wrapperContextForParams(r4, Callable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.val$what = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                Handler handler2 = this.val$handler;
                if (handler2 == null) {
                    try {
                        this.val$c.call();
                        return;
                    } catch (Exception e) {
                        Logger.e(LiveTaskManager.TAG, e.getMessage());
                        return;
                    }
                }
                Message obtainMessage = handler2.obtainMessage(this.val$what);
                try {
                    obtainMessage.obj = this.val$c.call();
                } catch (Exception e2) {
                    obtainMessage.obj = e2;
                }
                this.val$handler.sendMessage(obtainMessage);
            }
        };
    }

    private LiveTaskManager() {
    }

    public void commit(Handler handler, Callable callable, int i) {
        Callable callable2 = (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        checkInit(this);
        this.mExecutor.execute(async(handler, callable2, i));
    }

    public void commit(Callable callable) {
        commit(null, (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
    }

    public void postMain(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        checkInit(this);
        Handler handler = this.mMainHandler;
        if (handler != null) {
            handler.post(runnable2);
        }
    }

    public synchronized void init(Executor executor) {
        this.mExecutor = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mMainHandler = new Handler(Looper.getMainLooper());
        this.mIsInit = true;
    }

    public synchronized void init() {
        init(64);
    }

    public synchronized void init(int i) {
        init(i, DEFAULT_THREAD_NAME);
    }

    public synchronized void init(int i, String str) {
        init(i, str, DEFAULT_REJECTION_HANDLER);
    }

    public synchronized void init(int i, String str, LiveSingleExecutor.RejectionHandler rejectionHandler) {
        init(new LiveSingleExecutor.Builder().setCapacity(i).setThreadName(str).setRejectionHandler((LiveSingleExecutor.RejectionHandler) ZeusTransformUtils.wrapperContextForParams(rejectionHandler, LiveSingleExecutor.RejectionHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).build());
    }

    public synchronized void registerRejectHandler(LiveSingleExecutor.RejectionHandler rejectionHandler) {
        sRejectHandler = (LiveSingleExecutor.RejectionHandler) ZeusTransformUtils.wrapperContextForParams(rejectionHandler, LiveSingleExecutor.RejectionHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
