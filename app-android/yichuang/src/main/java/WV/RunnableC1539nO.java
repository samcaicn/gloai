package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.nO, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC1539nO implements Runnable {
    public Runnable a;
    public final /* synthetic */ ExecutorC1667pO b;

    public RunnableC1539nO(ExecutorC1667pO executorC1667pO) {
        this.b = executorC1667pO;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0044, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
    
        r10.a.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        r10.a = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005f, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
    
        WV.ExecutorC1667pO.f.getClass();
        java.lang.String.valueOf(r10.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003b, code lost:
    
        if (r1 == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            WV.pO r2 = r10.b     // Catch: java.lang.Throwable -> L4e
            java.util.ArrayDeque r2 = r2.b     // Catch: java.lang.Throwable -> L4e
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L4e
            r3 = 1
            if (r0 != 0) goto L28
            WV.pO r0 = r10.b     // Catch: java.lang.Throwable -> L1c
            int r4 = r0.c     // Catch: java.lang.Throwable -> L1c
            r5 = 4
            if (r4 != r5) goto L1e
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto L3e
        L14:
            java.lang.Thread r10 = java.lang.Thread.currentThread()
            r10.interrupt()
            goto L3e
        L1c:
            r10 = move-exception
            goto L60
        L1e:
            long r6 = r0.d     // Catch: java.lang.Throwable -> L1c
            r8 = 1
            long r6 = r6 + r8
            r0.d = r6     // Catch: java.lang.Throwable -> L1c
            r0.c = r5     // Catch: java.lang.Throwable -> L1c
            r0 = r3
        L28:
            WV.pO r4 = r10.b     // Catch: java.lang.Throwable -> L1c
            java.util.ArrayDeque r4 = r4.b     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L1c
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L1c
            r10.a = r4     // Catch: java.lang.Throwable -> L1c
            if (r4 != 0) goto L3f
            WV.pO r10 = r10.b     // Catch: java.lang.Throwable -> L1c
            r10.c = r3     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto L3e
            goto L14
        L3e:
            return
        L3f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1c
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L4e
            r1 = r1 | r2
            r2 = 0
            java.lang.Runnable r3 = r10.a     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            r3.run()     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
        L4b:
            r10.a = r2     // Catch: java.lang.Throwable -> L4e
            goto L2
        L4e:
            r10 = move-exception
            goto L62
        L50:
            r0 = move-exception
            goto L5d
        L52:
            WV.Dy r3 = WV.ExecutorC1667pO.f     // Catch: java.lang.Throwable -> L50
            r3.getClass()     // Catch: java.lang.Throwable -> L50
            java.lang.Runnable r3 = r10.a     // Catch: java.lang.Throwable -> L50
            java.lang.String.valueOf(r3)     // Catch: java.lang.Throwable -> L50
            goto L4b
        L5d:
            r10.a = r2     // Catch: java.lang.Throwable -> L4e
            throw r0     // Catch: java.lang.Throwable -> L4e
        L60:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1c
            throw r10     // Catch: java.lang.Throwable -> L4e
        L62:
            if (r1 == 0) goto L6b
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L6b:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.RunnableC1539nO.a():void");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Error e) {
            synchronized (this.b.b) {
                this.b.c = 1;
                throw e;
            }
        }
    }

    public final String toString() {
        String str;
        Runnable runnable = this.a;
        if (runnable != null) {
            return AbstractC1915tH.a("SequentialExecutorWorker{running=", String.valueOf(runnable), "}");
        }
        int i = this.b.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str = "null";
                    } else {
                        str = "RUNNING";
                    }
                } else {
                    str = "QUEUED";
                }
            } else {
                str = "QUEUING";
            }
        } else {
            str = "IDLE";
        }
        return AbstractC1915tH.a("SequentialExecutorWorker{state=", str, "}");
    }
}
