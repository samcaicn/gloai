package android.net.connectivity.org.chromium.base.task;

import android.net.connectivity.org.chromium.base.TraceEvent;
import android.util.Pair;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class ChainedTasks {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private volatile boolean mCanceled;
    private boolean mFinalized;
    private final LinkedList<Pair<Integer, Runnable>> mTasks = new LinkedList<>();
    private int mIterationIdForTesting = PostTask.sTestIterationForTesting;
    private final Runnable mRunAndPost = new Runnable() { // from class: android.net.connectivity.org.chromium.base.task.ChainedTasks.1
        @Override // java.lang.Runnable
        public void run() {
            if (ChainedTasks.this.mIterationIdForTesting != PostTask.sTestIterationForTesting) {
                ChainedTasks.this.cancel();
            }
            if (ChainedTasks.this.mCanceled) {
                return;
            }
            Pair<Integer, Runnable> pair = (Pair) ChainedTasks.this.mTasks.pop();
            TraceEvent e = TraceEvent.scoped("ChainedTask.run: " + ((Runnable) pair.second).getClass().getName());
            try {
                ((Runnable) pair.second).run();
                if (e != null) {
                    e.close();
                }
                if (!ChainedTasks.this.mTasks.isEmpty()) {
                    PostTask.postTask(((Integer) ((Pair) ChainedTasks.this.mTasks.peek()).first).intValue(), this);
                }
            } catch (Throwable th) {
                if (e != null) {
                    try {
                        e.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    };

    public void add(int traits, Runnable task) {
        synchronized (this.mTasks) {
            this.mTasks.add(new Pair<>(Integer.valueOf(traits), task));
        }
    }

    public void cancel() {
        synchronized (this.mTasks) {
            this.mFinalized = true;
            this.mCanceled = true;
        }
    }

    public void start(boolean coalesceTasks) {
        synchronized (this.mTasks) {
            this.mFinalized = true;
        }
        if (this.mTasks.isEmpty()) {
            return;
        }
        if (coalesceTasks) {
            int traits = ((Integer) this.mTasks.peek().first).intValue();
            PostTask.runOrPostTask(traits, new Runnable() { // from class: android.net.connectivity.org.chromium.base.task.ChainedTasks$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ChainedTasks.this.lambda$start$0();
                }
            });
        } else {
            PostTask.postTask(((Integer) this.mTasks.peek().first).intValue(), this.mRunAndPost);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start$0() {
        Iterator<Pair<Integer, Runnable>> it = this.mTasks.iterator();
        while (it.hasNext()) {
            Pair<Integer, Runnable> pair = it.next();
            ((Runnable) pair.second).run();
            if (this.mCanceled) {
                return;
            }
        }
    }
}
