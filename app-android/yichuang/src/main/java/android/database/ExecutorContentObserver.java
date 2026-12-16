package android.database;

import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public abstract class ExecutorContentObserver extends ContentObserver {
    public ExecutorContentObserver(Executor executor) {
        super(executor, 0);
    }
}
