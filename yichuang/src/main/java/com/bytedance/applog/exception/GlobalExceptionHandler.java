package com.bytedance.applog.exception;

import android.os.Process;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.util.AbsSingleton;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.Thread;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class GlobalExceptionHandler implements Thread.UncaughtExceptionHandler {
    private static final AbsSingleton<GlobalExceptionHandler> INSTANCE = new AbsSingleton<GlobalExceptionHandler>() { // from class: com.bytedance.applog.exception.GlobalExceptionHandler.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bytedance.applog.util.AbsSingleton
        public GlobalExceptionHandler create(Object... objArr) {
            return new GlobalExceptionHandler();
        }
    };
    private final CopyOnWriteArraySet<UncaughtExceptionCallback> callbacks;
    private final Thread.UncaughtExceptionHandler defaultHandler;

    public static GlobalExceptionHandler getInstance() {
        return (GlobalExceptionHandler) ZeusTransformUtils.preCheckCast(INSTANCE.get(new Object[0]), GlobalExceptionHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private GlobalExceptionHandler() {
        this.callbacks = new CopyOnWriteArraySet<>();
        this.defaultHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public void addExceptionCallback(UncaughtExceptionCallback uncaughtExceptionCallback) {
        this.callbacks.add((UncaughtExceptionCallback) ZeusTransformUtils.wrapperContextForParams(uncaughtExceptionCallback, UncaughtExceptionCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void removeExceptionCallback(UncaughtExceptionCallback uncaughtExceptionCallback) {
        this.callbacks.remove((UncaughtExceptionCallback) ZeusTransformUtils.wrapperContextForParams(uncaughtExceptionCallback, UncaughtExceptionCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        Iterator<UncaughtExceptionCallback> it = this.callbacks.iterator();
        while (it.hasNext()) {
            ((UncaughtExceptionCallback) ZeusTransformUtils.preCheckCast(it.next(), UncaughtExceptionCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onException(thread, th);
        }
        handleException(thread, th);
    }

    private void handleException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.defaultHandler;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
            return;
        }
        try {
            Process.killProcess(Process.myPid());
            System.exit(10);
        } catch (Throwable unused) {
        }
    }
}
