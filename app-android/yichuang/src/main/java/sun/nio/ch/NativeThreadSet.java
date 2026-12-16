package sun.nio.ch;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class NativeThreadSet {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private long[] elts;
    private int used = 0;
    private boolean waitingToEmpty;

    /* JADX INFO: Access modifiers changed from: package-private */
    public NativeThreadSet(int n) {
        this.elts = new long[n];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int add() {
        long th = NativeThread.current();
        if (th == 0) {
            th = -1;
        }
        synchronized (this) {
            int start = 0;
            if (this.used >= this.elts.length) {
                int on = this.elts.length;
                int nn = on * 2;
                long[] nelts = new long[nn];
                System.arraycopy((Object) this.elts, 0, (Object) nelts, 0, on);
                this.elts = nelts;
                start = on;
            }
            for (int i = start; i < this.elts.length; i++) {
                if (this.elts[i] == 0) {
                    this.elts[i] = th;
                    this.used++;
                    return i;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void remove(int i) {
        synchronized (this) {
            this.elts[i] = 0;
            this.used--;
            if (this.used == 0 && this.waitingToEmpty) {
                notifyAll();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void signalAndWait() {
        boolean interrupted = false;
        while (this.used > 0) {
            int u = this.used;
            int n = this.elts.length;
            for (int i = 0; i < n; i++) {
                long th = this.elts[i];
                if (th != 0) {
                    if (th != -1) {
                        NativeThread.signal(th);
                    }
                    u--;
                    if (u == 0) {
                        break;
                    }
                }
            }
            this.waitingToEmpty = true;
            try {
                wait(50L);
            } catch (InterruptedException e) {
                interrupted = true;
            } catch (Throwable th2) {
                this.waitingToEmpty = false;
                throw th2;
            }
            this.waitingToEmpty = false;
        }
        if (interrupted) {
            Thread.currentThread().interrupt();
        }
    }
}
