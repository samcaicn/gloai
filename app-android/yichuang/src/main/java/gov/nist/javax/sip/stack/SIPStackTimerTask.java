package gov.nist.javax.sip.stack;

import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public abstract class SIPStackTimerTask extends TimerTask {
    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        try {
            runTask();
        } catch (Throwable th) {
            System.out.println("SIP stack timer task failed due to exception:");
            th.printStackTrace();
        }
    }

    protected abstract void runTask();
}
