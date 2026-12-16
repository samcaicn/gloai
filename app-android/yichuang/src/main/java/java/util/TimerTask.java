package java.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class TimerTask implements Runnable {
    static final int CANCELLED = 3;
    static final int EXECUTED = 2;
    static final int SCHEDULED = 1;
    static final int VIRGIN = 0;
    long nextExecutionTime;
    final Object lock = new Object();
    int state = 0;
    long period = 0;

    @Override // java.lang.Runnable
    public abstract void run();

    protected TimerTask() {
    }

    public boolean cancel() {
        boolean result;
        synchronized (this.lock) {
            boolean z = true;
            if (this.state != 1) {
                z = false;
            }
            result = z;
            this.state = 3;
        }
        return result;
    }

    public long scheduledExecutionTime() {
        long j;
        synchronized (this.lock) {
            j = this.period < 0 ? this.nextExecutionTime + this.period : this.nextExecutionTime - this.period;
        }
        return j;
    }
}
