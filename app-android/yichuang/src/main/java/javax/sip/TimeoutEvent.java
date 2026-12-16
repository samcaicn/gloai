package javax.sip;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class TimeoutEvent extends TransactionTerminatedEvent {
    private Timeout mTimeout;

    public TimeoutEvent(Object source, ServerTransaction serverTransaction, Timeout timeout) {
        super(source, serverTransaction);
        this.mTimeout = timeout;
    }

    public TimeoutEvent(Object source, ClientTransaction clientTransaction, Timeout timeout) {
        super(source, clientTransaction);
        this.mTimeout = timeout;
    }

    public Timeout getTimeout() {
        return this.mTimeout;
    }
}
