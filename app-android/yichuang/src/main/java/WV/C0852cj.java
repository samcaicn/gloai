package WV;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.cj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0852cj {
    public final ViewGroup a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public boolean d;
    public boolean e;
    public boolean f;

    public C0852cj(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    public static boolean i(ArrayList arrayList) {
        boolean z;
        int size = arrayList.size();
        int i = 0;
        loop0: while (true) {
            z = true;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                C2180xQ c2180xQ = (C2180xQ) obj;
                if (!c2180xQ.k.isEmpty()) {
                    ArrayList arrayList2 = c2180xQ.k;
                    if (arrayList2 == null || !arrayList2.isEmpty()) {
                        int size2 = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            AbstractC2116wQ abstractC2116wQ = (AbstractC2116wQ) obj2;
                            abstractC2116wQ.getClass();
                            if (!(abstractC2116wQ instanceof C0631Yi)) {
                                break;
                            }
                        }
                    }
                }
                z = false;
            }
            break loop0;
        }
        if (z) {
            ArrayList arrayList3 = new ArrayList();
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList.get(i3);
                i3++;
                Cif.a(arrayList3, ((C2180xQ) obj3).k);
            }
            if (!arrayList3.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final void a(C2180xQ c2180xQ) {
        if (c2180xQ.i) {
            AbstractC2244yQ.a(c2180xQ.a, c2180xQ.c.K(), this.a);
            c2180xQ.i = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x01cc, code lost:
    
        r1.add(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01ee, code lost:
    
        r0 = r1.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01f2, code lost:
    
        if (r11 >= r0) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01f4, code lost:
    
        r3 = r1.get(r11);
        r11 = r11 + 1;
        r3 = (WV.C0579Wi) r3;
        r4 = r3.a;
        r6 = r4.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0200, code lost:
    
        if (r2 != false) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0203, code lost:
    
        if (r5 == false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0206, code lost:
    
        r4.j.add(new WV.C0553Vi(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0211, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0219, code lost:
    
        throw new java.util.NoSuchElementException("List is empty.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0077, code lost:
    
        r13 = r13.getVisibility();
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x007b, code lost:
    
        if (r13 == 0) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x007d, code lost:
    
        if (r13 == 4) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x007f, code lost:
    
        if (r13 != 8) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x008b, code lost:
    
        throw new java.lang.IllegalArgumentException(WV.AbstractC0657Zi.a(r13, "Unknown visibility "));
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        r4 = (WV.C2180xQ) r4;
        r3 = r17.listIterator(r17.size());
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        if (r3.hasPrevious() == false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        r11 = r3.previous();
        r12 = (WV.C2180xQ) r11;
        r13 = r12.c.H;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006e, code lost:
    
        if (r13.getAlpha() != 0.0f) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0074, code lost:
    
        if (r13.getVisibility() != 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008e, code lost:
    
        if (r12.a != 2) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0090, code lost:
    
        r6 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0091, code lost:
    
        r6 = (WV.C2180xQ) r6;
        r3 = new java.util.ArrayList();
        r7 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a1, code lost:
    
        if (r17.isEmpty() != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a3, code lost:
    
        r9 = true;
        r8 = ((WV.C2180xQ) r17.get(r17.size() - 1)).c;
        r10 = r17.size();
        r11 = 0;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b7, code lost:
    
        if (r12 >= r10) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b9, code lost:
    
        r13 = r17.get(r12);
        r12 = r12 + 1;
        r13 = ((WV.C2180xQ) r13).c.K;
        r14 = r8.K;
        r13.b = r14.b;
        r13.c = r14.c;
        r13.d = r14.d;
        r13.e = r14.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d8, code lost:
    
        r8 = r17.size();
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00dd, code lost:
    
        if (r10 >= r8) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00df, code lost:
    
        r12 = r17.get(r10);
        r10 = r10 + 1;
        r12 = (WV.C2180xQ) r12;
        r3.add(new WV.C0579Wi(r12, r18));
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00f1, code lost:
    
        if (r18 == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00f3, code lost:
    
        if (r12 != r4) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f5, code lost:
    
        r14 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00fc, code lost:
    
        r13 = new WV.AbstractC0723aj(r12);
        r15 = r12.a;
        r9 = r12.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0103, code lost:
    
        if (r15 != 2) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0105, code lost:
    
        if (r18 == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0107, code lost:
    
        r15 = r9.K;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0118, code lost:
    
        if (r12.a != 2) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x011a, code lost:
    
        if (r18 == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x011c, code lost:
    
        r15 = r9.K;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x011f, code lost:
    
        r15 = r9.K;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0121, code lost:
    
        if (r14 == false) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0123, code lost:
    
        if (r18 == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0125, code lost:
    
        r9 = r9.K;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x012b, code lost:
    
        r7.add(r13);
        r12.d.add(new WV.RunnableC0475Si(r16, r12));
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0128, code lost:
    
        r9.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x010a, code lost:
    
        r9.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x010e, code lost:
    
        if (r18 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0110, code lost:
    
        r15 = r9.K;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0113, code lost:
    
        r9.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f7, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f9, code lost:
    
        if (r12 != r6) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x013a, code lost:
    
        r1 = new java.util.ArrayList();
        r2 = r7.size();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0144, code lost:
    
        if (r4 >= r2) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0146, code lost:
    
        r5 = r7.get(r4);
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0153, code lost:
    
        if (((WV.C0788bj) r5).a() != false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0155, code lost:
    
        r1.add(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0159, code lost:
    
        r2 = new java.util.ArrayList();
        r4 = r1.size();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0163, code lost:
    
        if (r5 >= r4) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0165, code lost:
    
        r6 = r1.get(r5);
        r5 = r5 + 1;
        ((WV.C0788bj) r6).getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0171, code lost:
    
        r1 = r2.size();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0176, code lost:
    
        if (r4 >= r1) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0178, code lost:
    
        r5 = r2.get(r4);
        r4 = r4 + 1;
        ((WV.C0788bj) r5).getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0184, code lost:
    
        r1 = new java.util.ArrayList();
        r2 = new java.util.ArrayList();
        r4 = r3.size();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0193, code lost:
    
        if (r5 >= r4) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0195, code lost:
    
        r6 = r3.get(r5);
        r5 = r5 + 1;
        WV.Cif.a(r2, ((WV.C0579Wi) r6).a.k);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01a5, code lost:
    
        r2 = r2.isEmpty();
        r4 = r3.size();
        r5 = false;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01af, code lost:
    
        if (r6 >= r4) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01b1, code lost:
    
        r7 = r3.get(r6);
        r6 = r6 + 1;
        r7 = (WV.C0579Wi) r7;
        r8 = r16.a.getContext();
        r9 = r7.a;
        r8 = r7.b(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01c5, code lost:
    
        if (r8 != null) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01ca, code lost:
    
        if (r8.b != null) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01d0, code lost:
    
        r8 = r9.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01d8, code lost:
    
        if (r9.k.isEmpty() != false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01de, code lost:
    
        if (r9.a != 3) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01e0, code lost:
    
        r9.i = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01e2, code lost:
    
        r9.j.add(new WV.C0631Yi(r7));
        r5 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.util.ArrayList r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0852cj.b(java.util.ArrayList, boolean):void");
    }

    public final void c(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Cif.a(arrayList2, ((C2180xQ) obj).k);
        }
        List b = AbstractC0784bf.b(AbstractC0784bf.c(arrayList2));
        int size2 = b.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((AbstractC2116wQ) b.get(i2)).b(this.a);
        }
        int size3 = arrayList.size();
        for (int i3 = 0; i3 < size3; i3++) {
            a((C2180xQ) arrayList.get(i3));
        }
        List b2 = AbstractC0784bf.b(arrayList);
        int size4 = b2.size();
        for (int i4 = 0; i4 < size4; i4++) {
            C2180xQ c2180xQ = (C2180xQ) b2.get(i4);
            if (c2180xQ.k.isEmpty()) {
                c2180xQ.b();
            }
        }
    }

    public final void d(int i, int i2, C0482Sp c0482Sp) {
        synchronized (this.b) {
            try {
                C2180xQ f = f(c0482Sp.c);
                if (f == null) {
                    AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = c0482Sp.c;
                    if (abstractComponentCallbacksC1117gp.m) {
                        f = g(abstractComponentCallbacksC1117gp);
                    } else {
                        f = null;
                    }
                }
                if (f != null) {
                    f.d(i, i2);
                    return;
                }
                final C2180xQ c2180xQ = new C2180xQ(i, i2, c0482Sp);
                this.b.add(c2180xQ);
                final int i3 = 0;
                c2180xQ.d.add(new Runnable(this) { // from class: WV.vQ
                    public final /* synthetic */ C0852cj b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i3) {
                            case 0:
                                C0852cj c0852cj = this.b;
                                ArrayList arrayList = c0852cj.b;
                                C2180xQ c2180xQ2 = c2180xQ;
                                if (arrayList.contains(c2180xQ2)) {
                                    AbstractC2244yQ.a(c2180xQ2.a, c2180xQ2.c.H, c0852cj.a);
                                    return;
                                }
                                return;
                            default:
                                C0852cj c0852cj2 = this.b;
                                ArrayList arrayList2 = c0852cj2.b;
                                C2180xQ c2180xQ3 = c2180xQ;
                                arrayList2.remove(c2180xQ3);
                                c0852cj2.c.remove(c2180xQ3);
                                return;
                        }
                    }
                });
                final int i4 = 1;
                c2180xQ.d.add(new Runnable(this) { // from class: WV.vQ
                    public final /* synthetic */ C0852cj b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i4) {
                            case 0:
                                C0852cj c0852cj = this.b;
                                ArrayList arrayList = c0852cj.b;
                                C2180xQ c2180xQ2 = c2180xQ;
                                if (arrayList.contains(c2180xQ2)) {
                                    AbstractC2244yQ.a(c2180xQ2.a, c2180xQ2.c.H, c0852cj.a);
                                    return;
                                }
                                return;
                            default:
                                C0852cj c0852cj2 = this.b;
                                ArrayList arrayList2 = c0852cj2.b;
                                C2180xQ c2180xQ3 = c2180xQ;
                                arrayList2.remove(c2180xQ3);
                                c0852cj2.c.remove(c2180xQ3);
                                return;
                        }
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        boolean z;
        if (this.f) {
            return;
        }
        if (!this.a.isAttachedToWindow()) {
            h();
            this.e = false;
            return;
        }
        synchronized (this.b) {
            try {
                ArrayList arrayList = new ArrayList(this.c);
                this.c.clear();
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    z = true;
                    if (i >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i);
                    i++;
                    C2180xQ c2180xQ = (C2180xQ) obj;
                    if (this.b.isEmpty() || !c2180xQ.c.m) {
                        z = false;
                    }
                    c2180xQ.g = z;
                }
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    C2180xQ c2180xQ2 = (C2180xQ) obj2;
                    if (this.d) {
                        c2180xQ2.b();
                    } else {
                        c2180xQ2.a(this.a);
                    }
                    this.d = false;
                    if (!c2180xQ2.f) {
                        this.c.add(c2180xQ2);
                    }
                }
                if (!this.b.isEmpty()) {
                    k();
                    ArrayList arrayList2 = new ArrayList(this.b);
                    if (arrayList2.isEmpty()) {
                        return;
                    }
                    this.b.clear();
                    this.c.addAll(arrayList2);
                    b(arrayList2, this.e);
                    boolean i3 = i(arrayList2);
                    int size3 = arrayList2.size();
                    int i4 = 0;
                    boolean z2 = true;
                    while (i4 < size3) {
                        Object obj3 = arrayList2.get(i4);
                        i4++;
                        if (!((C2180xQ) obj3).c.m) {
                            z2 = false;
                        }
                    }
                    if (!z2 || i3) {
                        z = false;
                    }
                    this.d = z;
                    if (!z2) {
                        j(arrayList2);
                        c(arrayList2);
                    } else if (i3) {
                        j(arrayList2);
                        int size4 = arrayList2.size();
                        for (int i5 = 0; i5 < size4; i5++) {
                            a((C2180xQ) arrayList2.get(i5));
                        }
                    }
                    this.e = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C2180xQ f(AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp) {
        Object obj;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                obj = arrayList.get(i);
                i++;
                C2180xQ c2180xQ = (C2180xQ) obj;
                if (AbstractC1190hx.a(c2180xQ.c, abstractComponentCallbacksC1117gp) && !c2180xQ.e) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (C2180xQ) obj;
    }

    public final C2180xQ g(AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp) {
        Object obj;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                obj = arrayList.get(i);
                i++;
                C2180xQ c2180xQ = (C2180xQ) obj;
                if (AbstractC1190hx.a(c2180xQ.c, abstractComponentCallbacksC1117gp) && !c2180xQ.e) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (C2180xQ) obj;
    }

    public final void h() {
        this.a.isAttachedToWindow();
        synchronized (this.b) {
            try {
                k();
                j(this.b);
                ArrayList arrayList = new ArrayList(this.c);
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((C2180xQ) obj).g = false;
                }
                int size2 = arrayList.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ((C2180xQ) obj2).a(this.a);
                }
                ArrayList arrayList2 = new ArrayList(this.b);
                int size3 = arrayList2.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj3 = arrayList2.get(i4);
                    i4++;
                    ((C2180xQ) obj3).g = false;
                }
                int size4 = arrayList2.size();
                while (i < size4) {
                    Object obj4 = arrayList2.get(i);
                    i++;
                    ((C2180xQ) obj4).a(this.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(ArrayList arrayList) {
        float f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C2180xQ c2180xQ = (C2180xQ) arrayList.get(i);
            if (!c2180xQ.h) {
                c2180xQ.h = true;
                int i2 = c2180xQ.b;
                C0482Sp c0482Sp = c2180xQ.l;
                if (i2 == 2) {
                    AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = c0482Sp.c;
                    View findFocus = abstractComponentCallbacksC1117gp.H.findFocus();
                    if (findFocus != null) {
                        abstractComponentCallbacksC1117gp.f().k = findFocus;
                    }
                    View K = c2180xQ.c.K();
                    if (K.getParent() == null) {
                        c0482Sp.b();
                        K.setAlpha(0.0f);
                    }
                    if (K.getAlpha() == 0.0f && K.getVisibility() == 0) {
                        K.setVisibility(4);
                    }
                    C1052fp c1052fp = abstractComponentCallbacksC1117gp.K;
                    if (c1052fp == null) {
                        f = 1.0f;
                    } else {
                        f = c1052fp.j;
                    }
                    K.setAlpha(f);
                } else if (i2 == 3) {
                    c0482Sp.c.K().clearFocus();
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj = arrayList.get(i3);
            i3++;
            Cif.a(arrayList2, ((C2180xQ) obj).k);
        }
        List b = AbstractC0784bf.b(AbstractC0784bf.c(arrayList2));
        int size3 = b.size();
        for (int i4 = 0; i4 < size3; i4++) {
            AbstractC2116wQ abstractC2116wQ = (AbstractC2116wQ) b.get(i4);
            if (!abstractC2116wQ.a) {
                abstractC2116wQ.d(this.a);
            }
            abstractC2116wQ.a = true;
        }
    }

    public final void k() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            C2180xQ c2180xQ = (C2180xQ) obj;
            int i2 = 2;
            if (c2180xQ.b == 2) {
                int visibility = c2180xQ.c.K().getVisibility();
                if (visibility != 0) {
                    i2 = 4;
                    if (visibility != 4) {
                        if (visibility == 8) {
                            i2 = 3;
                        } else {
                            throw new IllegalArgumentException(AbstractC0657Zi.a(visibility, "Unknown visibility "));
                        }
                    }
                }
                c2180xQ.d(i2, 1);
            }
        }
    }
}
