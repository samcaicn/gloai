package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.e, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0933e extends com.google.common.util.concurrent.p implements Runnable {
    public InterfaceFutureC1704pz e;
    public Class f;
    public UV g;

    @Override // com.google.common.util.concurrent.m
    public final void k() {
        r(this.e);
        this.e = null;
        this.f = null;
        this.g = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r9 = this;
            WV.pz r0 = r9.e
            java.lang.Class r1 = r9.f
            WV.UV r2 = r9.g
            r3 = 0
            r4 = 1
            if (r0 != 0) goto Lc
            r5 = r4
            goto Ld
        Lc:
            r5 = r3
        Ld:
            if (r1 != 0) goto L11
            r6 = r4
            goto L12
        L11:
            r6 = r3
        L12:
            r5 = r5 | r6
            if (r2 != 0) goto L16
            r3 = r4
        L16:
            r3 = r3 | r5
            if (r3 != 0) goto Lac
            boolean r3 = r9.isCancelled()
            if (r3 == 0) goto L21
            goto Lac
        L21:
            r3 = 0
            r9.e = r3
            boolean r4 = r0 instanceof WV.AbstractC0385Ow     // Catch: java.lang.Throwable -> L30 java.util.concurrent.ExecutionException -> L32
            if (r4 == 0) goto L34
            r4 = r0
            WV.Ow r4 = (WV.AbstractC0385Ow) r4     // Catch: java.lang.Throwable -> L30 java.util.concurrent.ExecutionException -> L32
            java.lang.Throwable r4 = r4.b()     // Catch: java.lang.Throwable -> L30 java.util.concurrent.ExecutionException -> L32
            goto L35
        L30:
            r4 = move-exception
            goto L3c
        L32:
            r4 = move-exception
            goto L3e
        L34:
            r4 = r3
        L35:
            if (r4 != 0) goto L3c
            java.lang.Object r5 = WV.AbstractC0587Wq.a(r0)     // Catch: java.lang.Throwable -> L30 java.util.concurrent.ExecutionException -> L32
            goto L76
        L3c:
            r5 = r3
            goto L76
        L3e:
            java.lang.Throwable r5 = r4.getCause()
            if (r5 != 0) goto L74
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.Class r6 = r0.getClass()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Future type "
            r7.<init>(r8)
            r7.append(r6)
            java.lang.String r6 = " threw "
            r7.append(r6)
            r7.append(r4)
            java.lang.String r4 = " without a cause"
            r7.append(r4)
            java.lang.String r4 = r7.toString()
            r5.<init>(r4)
        L74:
            r4 = r5
            goto L3c
        L76:
            if (r4 != 0) goto L7c
            r9.u(r5)
            return
        L7c:
            boolean r1 = r1.isInstance(r4)
            if (r1 != 0) goto L86
            r9.w(r0)
            return
        L86:
            WV.pz r0 = r2.apply(r4)     // Catch: java.lang.Throwable -> L92
            r9.f = r3
            r9.g = r3
            r9.w(r0)
            goto Lac
        L92:
            r0 = move-exception
            boolean r1 = r0 instanceof java.lang.InterruptedException     // Catch: java.lang.Throwable -> La6
            if (r1 == 0) goto L9e
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> La6
            r1.interrupt()     // Catch: java.lang.Throwable -> La6
        L9e:
            r9.v(r0)     // Catch: java.lang.Throwable -> La6
            r9.f = r3
            r9.g = r3
            return
        La6:
            r0 = move-exception
            r9.f = r3
            r9.g = r3
            throw r0
        Lac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.RunnableC0933e.run():void");
    }

    @Override // com.google.common.util.concurrent.m
    public final String s() {
        String str;
        InterfaceFutureC1704pz interfaceFutureC1704pz = this.e;
        Class cls = this.f;
        UV uv = this.g;
        String s = super.s();
        if (interfaceFutureC1704pz != null) {
            str = AbstractC1915tH.a("inputFuture=[", String.valueOf(interfaceFutureC1704pz), "], ");
        } else {
            str = "";
        }
        if (cls != null && uv != null) {
            return str + "exceptionType=[" + String.valueOf(cls) + "], fallback=[" + String.valueOf(uv) + "]";
        }
        if (s != null) {
            return AbstractC1960u.a(str, s);
        }
        return null;
    }
}
