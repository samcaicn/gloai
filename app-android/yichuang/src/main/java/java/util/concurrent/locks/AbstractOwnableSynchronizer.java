package java.util.concurrent.locks;

import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class AbstractOwnableSynchronizer implements Serializable {
    private static final long serialVersionUID = 3737899427754241961L;
    private transient Thread exclusiveOwnerThread;

    /* JADX INFO: Access modifiers changed from: protected */
    public final void setExclusiveOwnerThread(Thread thread) {
        this.exclusiveOwnerThread = thread;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Thread getExclusiveOwnerThread() {
        return this.exclusiveOwnerThread;
    }
}
