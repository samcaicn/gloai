package com.oplus.app;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import com.oplus.osense.OsenseResManager;
import com.oplus.uifirst.OplusUIFirstManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusLifecycleHelperThread extends HandlerThread {
    private static final String DEFAULT_THREAD_NAME = "oplus_lifecycle_helper";
    private static final int DEFAULT_THREAD_PRIORITY = -4;
    private static final int UAH_EVENT_ID = 2022;
    private Handler mHandler;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class SingletonInstance {
        private static final OplusLifecycleHelperThread INSTANCE = new OplusLifecycleHelperThread();

        private SingletonInstance() {
        }
    }

    public static OplusLifecycleHelperThread getInstance() {
        return SingletonInstance.INSTANCE;
    }

    private OplusLifecycleHelperThread() {
        super(DEFAULT_THREAD_NAME, -4);
        init();
    }

    private void init() {
        start();
        this.mHandler = new Handler(getLooper());
        setUx();
    }

    public Handler getHandler() {
        return this.mHandler;
    }

    public void execute(Runnable runnable) {
        if (Looper.myLooper() == getLooper()) {
            runnable.run();
        } else {
            getHandler().post(runnable);
        }
    }

    private void setUx() {
        execute(new Runnable() { // from class: com.oplus.app.OplusLifecycleHelperThread$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                OplusLifecycleHelperThread.lambda$setUx$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$setUx$0() {
        OplusUIFirstManager.getInstance().setUxThreadValue(Process.myPid(), Process.myTid(), String.valueOf(129));
        Bundle extra = new Bundle();
        OsenseResManager.getInstance().reportKeyThread(DEFAULT_THREAD_NAME, Process.myTid(), UAH_EVENT_ID, extra);
        OsenseResManager.getInstance().requestSysResource(UAH_EVENT_ID, extra);
    }
}
