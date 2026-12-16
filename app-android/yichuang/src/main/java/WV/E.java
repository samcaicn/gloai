package WV;

import java.util.UUID;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class E implements LV {
    public final InterfaceC0219Il a;
    public final UUID b;
    public final String c;
    public Thread d;

    public E(String str, UUID uuid, GU gu) {
        this.c = str;
        this.a = null;
        this.b = uuid;
        gu.getClass();
        this.d = Thread.currentThread();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        GU a = AbstractC1375kq.a();
        LV lv = a.b;
        String str = this.c;
        if (lv != null) {
            if (this == lv) {
                AbstractC1375kq.b(a, ((E) lv).a);
                this.d = null;
                return;
            }
            throw new IllegalStateException("Tried to end span " + str + ", but that span is not the current span. The current span is " + ((E) lv).c + ".");
        }
        throw new IllegalStateException(AbstractC1915tH.a("Tried to end [", str, "], but no trace was active. This is caused by mismatched or missing calls to beginSpan."));
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x01f4, code lost:
    
        if (r8.c(r14, r15, r12, (r12 + r15) - r14) != false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00b5, code lost:
    
        r17 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00c3, code lost:
    
        if (r8.c.d.containsKey(java.lang.Integer.valueOf(r14)) != false) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00c5, code lost:
    
        r8.c.d.put(java.lang.Integer.valueOf(r14), new WV.KR(r11, 1073741824));
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00d5, code lost:
    
        if (r15 == null) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00d7, code lost:
    
        r15.c = r8.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x00e9, code lost:
    
        if (r15 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00eb, code lost:
    
        r15.c = r8.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x00ef, code lost:
    
        r8.d = r11;
        r8.e++;
        r8.d();
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0215 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02cb A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.E.toString():java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public E(String str, InterfaceC0219Il interfaceC0219Il, GU gu) {
        this.c = str;
        this.a = interfaceC0219Il;
        this.b = ((E) interfaceC0219Il).b;
        this.d = Thread.currentThread();
    }
}
