package android.app.ondeviceintelligence;

import android.annotation.SystemApi;
import android.app.ondeviceintelligence.IProcessingSignal;
import android.app.ondeviceintelligence.ProcessingSignal;
import android.os.PersistableBundle;
import android.os.RemoteException;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.Executor;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class ProcessingSignal {
    private static final int MAX_QUEUE_SIZE = 10;
    private Executor mExecutor;
    private OnProcessingSignalCallback mOnProcessingSignalCallback;
    private IProcessingSignal mRemote;
    private final Object mLock = new Object();
    private final ArrayDeque<PersistableBundle> mActionParamsQueue = new ArrayDeque<>(10);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface OnProcessingSignalCallback {
        void onSignalReceived(PersistableBundle persistableBundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
    
        if (r2 != null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (r6.mActionParamsQueue.isEmpty() != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        r2.sendSignal(r6.mActionParamsQueue.removeFirst());
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        throw new java.lang.RuntimeException(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void sendSignal(android.os.PersistableBundle r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.mLock
            monitor-enter(r0)
            java.util.ArrayDeque<android.os.PersistableBundle> r1 = r6.mActionParamsQueue     // Catch: java.lang.Throwable -> L5a
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L5a
            r2 = 10
            if (r1 > r2) goto L52
            java.util.ArrayDeque<android.os.PersistableBundle> r1 = r6.mActionParamsQueue     // Catch: java.lang.Throwable -> L5a
            r1.add(r7)     // Catch: java.lang.Throwable -> L5a
            android.app.ondeviceintelligence.ProcessingSignal$OnProcessingSignalCallback r1 = r6.mOnProcessingSignalCallback     // Catch: java.lang.Throwable -> L5a
            android.app.ondeviceintelligence.IProcessingSignal r2 = r6.mRemote     // Catch: java.lang.Throwable -> L5a
            if (r1 == 0) goto L33
        L18:
            java.util.ArrayDeque<android.os.PersistableBundle> r3 = r6.mActionParamsQueue     // Catch: java.lang.Throwable -> L5a
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L5a
            if (r3 != 0) goto L33
            java.util.ArrayDeque<android.os.PersistableBundle> r3 = r6.mActionParamsQueue     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r3 = r3.removeFirst()     // Catch: java.lang.Throwable -> L5a
            android.os.PersistableBundle r3 = (android.os.PersistableBundle) r3     // Catch: java.lang.Throwable -> L5a
            java.util.concurrent.Executor r4 = r6.mExecutor     // Catch: java.lang.Throwable -> L5a
            android.app.ondeviceintelligence.ProcessingSignal$$ExternalSyntheticLambda1 r5 = new android.app.ondeviceintelligence.ProcessingSignal$$ExternalSyntheticLambda1     // Catch: java.lang.Throwable -> L5a
            r5.<init>()     // Catch: java.lang.Throwable -> L5a
            r4.execute(r5)     // Catch: java.lang.Throwable -> L5a
            goto L18
        L33:
            if (r2 == 0) goto L50
        L35:
            java.util.ArrayDeque<android.os.PersistableBundle> r3 = r6.mActionParamsQueue     // Catch: java.lang.Throwable -> L5a
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L5a
            if (r3 != 0) goto L50
            java.util.ArrayDeque<android.os.PersistableBundle> r3 = r6.mActionParamsQueue     // Catch: android.os.RemoteException -> L49 java.lang.Throwable -> L5a
            java.lang.Object r3 = r3.removeFirst()     // Catch: android.os.RemoteException -> L49 java.lang.Throwable -> L5a
            android.os.PersistableBundle r3 = (android.os.PersistableBundle) r3     // Catch: android.os.RemoteException -> L49 java.lang.Throwable -> L5a
            r2.sendSignal(r3)     // Catch: android.os.RemoteException -> L49 java.lang.Throwable -> L5a
            goto L35
        L49:
            r3 = move-exception
            java.lang.RuntimeException r4 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L5a
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L5a
            throw r4     // Catch: java.lang.Throwable -> L5a
        L50:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5a
            return
        L52:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L5a
            java.lang.String r2 = "Maximum actions that can be queued are : 10"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L5a
            throw r1     // Catch: java.lang.Throwable -> L5a
        L5a:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5a
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.app.ondeviceintelligence.ProcessingSignal.sendSignal(android.os.PersistableBundle):void");
    }

    public void setOnProcessingSignalCallback(Executor executor, final OnProcessingSignalCallback callback) {
        Objects.requireNonNull(executor);
        synchronized (this.mLock) {
            if (this.mOnProcessingSignalCallback == callback) {
                return;
            }
            this.mOnProcessingSignalCallback = callback;
            this.mExecutor = executor;
            if (callback != null && !this.mActionParamsQueue.isEmpty()) {
                while (!this.mActionParamsQueue.isEmpty()) {
                    final PersistableBundle params = this.mActionParamsQueue.removeFirst();
                    this.mExecutor.execute(new Runnable() { // from class: android.app.ondeviceintelligence.ProcessingSignal$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            ProcessingSignal.OnProcessingSignalCallback.this.onSignalReceived(params);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setRemote(IProcessingSignal remote) {
        synchronized (this.mLock) {
            this.mRemote = remote;
            if (!this.mActionParamsQueue.isEmpty()) {
                if (remote == null) {
                }
                while (!this.mActionParamsQueue.isEmpty()) {
                    try {
                        remote.sendSignal(this.mActionParamsQueue.removeFirst());
                    } catch (RemoteException e) {
                        throw new RuntimeException("Failed to send action to remote signal", e);
                    }
                }
            }
        }
    }

    public static IProcessingSignal createTransport() {
        return new Transport();
    }

    public static ProcessingSignal fromTransport(IProcessingSignal transport) {
        if (transport instanceof Transport) {
            return ((Transport) transport).mProcessingSignal;
        }
        return null;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    private static final class Transport extends IProcessingSignal.Stub {
        final ProcessingSignal mProcessingSignal;

        private Transport() {
            this.mProcessingSignal = new ProcessingSignal();
        }

        @Override // android.app.ondeviceintelligence.IProcessingSignal
        public void sendSignal(PersistableBundle actionParams) {
            this.mProcessingSignal.sendSignal(actionParams);
        }
    }
}
