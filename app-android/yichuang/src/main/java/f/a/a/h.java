package f.a.a;

import android.os.Handler;
import android.os.Looper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class h extends Handler {
    public /* synthetic */ g a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(g gVar, Looper looper) {
        super(looper);
        this.a = gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c2  */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMessage(android.os.Message r3) {
        /*
            r2 = this;
            f.a.a.g r0 = r2.a
            f.a.a.c r0 = r0.f370f
            if (r0 == 0) goto L9
            r0.b()
        L9:
            int r3 = r3.what
            switch(r3) {
                case 101: goto L65;
                case 102: goto L17;
                case 103: goto L10;
                default: goto Le;
            }
        Le:
            goto Ld0
        L10:
            f.a.a.g r3 = r2.a
            f.a.a.g.b(r3)
            goto Ld0
        L17:
            f.a.a.g r3 = r2.a
            f.a.a.g.b(r3)
            java.lang.String r3 = "force use good model...."
            f.a.c.s.f(r3)
            f.a.a.g r3 = r2.a
            f.a.a.l r0 = new f.a.a.l
            r0.<init>()
            r3.a = r0
            f.a.a.g r3 = r2.a
            f.a.a.l r3 = r3.a
            r0 = 102(0x66, float:1.43E-43)
            boolean r3 = r3.c(r0)
            if (r3 == 0) goto L50
            f.a.a.g r3 = r2.a
            java.util.concurrent.atomic.AtomicInteger r3 = f.a.a.g.d(r3)
            r0 = 4
            r3.set(r0)
            f.a.a.g r3 = r2.a
            f.a.a.c r3 = r3.f370f
            if (r3 == 0) goto L49
            r3.a()
        L49:
            java.lang.String r3 = "current mode is GOOD model..."
            f.a.c.s.f(r3)
            goto Ld0
        L50:
            java.lang.String r3 = "force use fast model...."
            f.a.c.s.f(r3)
            f.a.a.g r3 = r2.a
            f.a.a.l r3 = r3.a
            r3.f()
            f.a.a.g r3 = r2.a
            r0 = 0
            r3.a = r0
            r3.e()
            goto Ld0
        L65:
            f.a.a.g r3 = r2.a
            f.a.a.g.b(r3)
            boolean r3 = f.a.a.m.g
            r0 = 0
            if (r3 == 0) goto L8c
            boolean r3 = f.a.a.g.j()
            if (r3 != 0) goto L8c
            f.a.a.g r3 = r2.a
            f.a.a.m r1 = new f.a.a.m
            r1.<init>()
            r3.b = r1
            f.a.a.g r3 = r2.a
            f.a.a.m r3 = r3.b
            boolean r3 = r3.b()
            java.lang.String r1 = "MattingManager::use AiMaceModel..."
            f.a.c.s.f(r1)
            goto L8d
        L8c:
            r3 = 0
        L8d:
            if (r3 != 0) goto La7
            java.lang.String r3 = "MattingManager::use AiMaceModel error. switch to Tnn model..."
            f.a.c.s.f(r3)
            f.a.a.g r3 = r2.a
            f.a.a.l r1 = new f.a.a.l
            r1.<init>()
            r3.a = r1
            f.a.a.g r3 = r2.a
            f.a.a.l r3 = r3.a
            r1 = 101(0x65, float:1.42E-43)
            boolean r3 = r3.c(r1)
        La7:
            if (r3 == 0) goto Lc2
            java.lang.String r3 = "MattingManager::switch to FAST model success. . "
            f.a.c.s.f(r3)
            f.a.a.g r3 = r2.a
            java.util.concurrent.atomic.AtomicInteger r3 = f.a.a.g.d(r3)
            r0 = 2
            r3.set(r0)
            f.a.a.g r3 = r2.a
            f.a.a.c r3 = r3.f370f
            if (r3 == 0) goto Ld0
            r3.a()
            goto Ld0
        Lc2:
            java.lang.String r3 = "MattingManager::switch to FAST model error.init return false "
            f.a.c.s.f(r3)
            f.a.a.g r3 = r2.a
            java.util.concurrent.atomic.AtomicInteger r3 = f.a.a.g.d(r3)
            r3.set(r0)
        Ld0:
            f.a.a.g r3 = r2.a
            java.util.concurrent.CountDownLatch r3 = f.a.a.g.f(r3)
            if (r3 == 0) goto Le1
            f.a.a.g r3 = r2.a
            java.util.concurrent.CountDownLatch r3 = f.a.a.g.f(r3)
            r3.countDown()
        Le1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f.a.a.h.handleMessage(android.os.Message):void");
    }
}
