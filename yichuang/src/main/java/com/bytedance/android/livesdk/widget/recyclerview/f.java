package com.bytedance.android.livesdk.widget.recyclerview;

import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* compiled from: DiffUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f {
    private static final Comparator<e> a = new Comparator<e>() { // from class: com.bytedance.android.livesdk.widget.recyclerview.f.1
        @Override // java.util.Comparator
        public /* synthetic */ int compare(e eVar, e eVar2) {
            return a((e) ZeusTransformUtils.preCheckCast(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (e) ZeusTransformUtils.preCheckCast(eVar2, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public int a(e eVar, e eVar2) {
            int i = eVar.a - eVar2.a;
            return i == 0 ? eVar.b - eVar2.b : i;
        }
    };

    /* compiled from: DiffUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class a {
        public abstract int a();

        public abstract boolean a(int i, int i2);

        public abstract int b();

        public abstract boolean b(int i, int i2);

        public Object c(int i, int i2) {
            return null;
        }
    }

    public static b a(a aVar) {
        return a(aVar, true);
    }

    public static b a(a aVar, boolean z) {
        int a2 = aVar.a();
        int b2 = aVar.b();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new d(0, a2, 0, b2));
        int abs = a2 + b2 + Math.abs(a2 - b2);
        int i = abs * 2;
        int[] iArr = new int[i];
        int[] iArr2 = new int[i];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            d dVar = (d) ZeusTransformUtils.preCheckCast(arrayList2.remove(arrayList2.size() - 1), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            e a3 = a(aVar, dVar.a, dVar.b, dVar.c, dVar.d, iArr, iArr2, abs);
            if (a3 != null) {
                if (a3.c > 0) {
                    arrayList.add(a3);
                }
                a3.a += dVar.a;
                a3.b += dVar.c;
                d dVar2 = arrayList3.isEmpty() ? new d() : (d) ZeusTransformUtils.preCheckCast(arrayList3.remove(arrayList3.size() - 1), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                dVar2.a = dVar.a;
                dVar2.c = dVar.c;
                if (a3.e) {
                    dVar2.b = a3.a;
                    dVar2.d = a3.b;
                } else if (a3.d) {
                    dVar2.b = a3.a - 1;
                    dVar2.d = a3.b;
                } else {
                    dVar2.b = a3.a;
                    dVar2.d = a3.b - 1;
                }
                arrayList2.add(dVar2);
                if (a3.e) {
                    if (a3.d) {
                        dVar.a = a3.a + a3.c + 1;
                        dVar.c = a3.b + a3.c;
                    } else {
                        dVar.a = a3.a + a3.c;
                        dVar.c = a3.b + a3.c + 1;
                    }
                } else {
                    dVar.a = a3.a + a3.c;
                    dVar.c = a3.b + a3.c;
                }
                arrayList2.add(dVar);
            } else {
                arrayList3.add(dVar);
            }
        }
        Collections.sort(arrayList, a);
        return new b(aVar, arrayList, iArr, iArr2, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
    
        if (r24[r13 - 1] < r24[r13 + r5]) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ba, code lost:
    
        if (r25[r12 - 1] < r25[r12 + 1]) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e3 A[LOOP:4: B:54:0x00cf->B:58:0x00e3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ee A[EDGE_INSN: B:59:0x00ee->B:60:0x00ee BREAK  A[LOOP:4: B:54:0x00cf->B:58:0x00e3], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.bytedance.android.livesdk.widget.recyclerview.f.e a(com.bytedance.android.livesdk.widget.recyclerview.f.a r19, int r20, int r21, int r22, int r23, int[] r24, int[] r25, int r26) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.recyclerview.f.a(com.bytedance.android.livesdk.widget.recyclerview.f$a, int, int, int, int, int[], int[], int):com.bytedance.android.livesdk.widget.recyclerview.f$e");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiffUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class e {
        int a;
        int b;
        int c;
        boolean d;
        boolean e;

        e() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiffUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class d {
        int a;
        int b;
        int c;
        int d;

        public d() {
        }

        public d(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }
    }

    /* compiled from: DiffUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b {
        private final List<e> a;
        private final int[] b;
        private final int[] c;
        private final a d;
        private final int e;
        private final int f;
        private final boolean g;

        b(a aVar, List<e> list, int[] iArr, int[] iArr2, boolean z) {
            this.a = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = iArr;
            this.c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.d = aVar;
            this.e = aVar.a();
            this.f = aVar.b();
            this.g = z;
            a();
            b();
        }

        private void a() {
            e eVar = this.a.isEmpty() ? null : (e) ZeusTransformUtils.preCheckCast(this.a.get(0), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (eVar != null && eVar.a == 0 && eVar.b == 0) {
                return;
            }
            e eVar2 = new e();
            eVar2.a = 0;
            eVar2.b = 0;
            eVar2.d = false;
            eVar2.c = 0;
            eVar2.e = false;
            this.a.add(0, eVar2);
        }

        private void b() {
            int i = this.e;
            int i2 = this.f;
            for (int size = this.a.size() - 1; size >= 0; size--) {
                e eVar = (e) ZeusTransformUtils.preCheckCast(this.a.get(size), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                int i3 = eVar.a + eVar.c;
                int i4 = eVar.b + eVar.c;
                if (this.g) {
                    while (i > i3) {
                        a(i, i2, size);
                        i--;
                    }
                    while (i2 > i4) {
                        b(i, i2, size);
                        i2--;
                    }
                }
                for (int i5 = 0; i5 < eVar.c; i5++) {
                    int i6 = eVar.a + i5;
                    int i7 = eVar.b + i5;
                    int i8 = this.d.b(i6, i7) ? 1 : 2;
                    this.b[i6] = (i7 << 5) | i8;
                    this.c[i7] = (i6 << 5) | i8;
                }
                i = eVar.a;
                i2 = eVar.b;
            }
        }

        private void a(int i, int i2, int i3) {
            if (this.b[i - 1] != 0) {
                return;
            }
            a(i, i2, i3, false);
        }

        private void b(int i, int i2, int i3) {
            if (this.c[i2 - 1] != 0) {
                return;
            }
            a(i, i2, i3, true);
        }

        private boolean a(int i, int i2, int i3, boolean z) {
            int i4;
            int i5;
            int i6;
            if (z) {
                i2--;
                i5 = i;
                i4 = i2;
            } else {
                i4 = i - 1;
                i5 = i4;
            }
            while (i3 >= 0) {
                e eVar = (e) ZeusTransformUtils.preCheckCast(this.a.get(i3), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                int i7 = eVar.a + eVar.c;
                int i8 = eVar.b + eVar.c;
                if (z) {
                    for (int i9 = i5 - 1; i9 >= i7; i9--) {
                        if (this.d.a(i9, i4)) {
                            i6 = this.d.b(i9, i4) ? 8 : 4;
                            this.c[i4] = (i9 << 5) | 16;
                            this.b[i9] = (i4 << 5) | i6;
                            return true;
                        }
                    }
                } else {
                    for (int i10 = i2 - 1; i10 >= i8; i10--) {
                        if (this.d.a(i4, i10)) {
                            i6 = this.d.b(i4, i10) ? 8 : 4;
                            int i11 = i - 1;
                            this.b[i11] = (i10 << 5) | 16;
                            this.c[i10] = (i11 << 5) | i6;
                            return true;
                        }
                    }
                }
                i5 = eVar.a;
                i2 = eVar.b;
                i3--;
            }
            return false;
        }

        public void a(LiveOuterRecyclerView.a aVar) {
            a(new com.bytedance.android.livesdk.widget.recyclerview.b(aVar));
        }

        public void a(l lVar) {
            com.bytedance.android.livesdk.widget.recyclerview.c cVar;
            int i;
            l lVar2 = (l) ZeusTransformUtils.wrapperContextForParams(lVar, l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(lVar2, com.bytedance.android.livesdk.widget.recyclerview.c.class)) {
                cVar = (com.bytedance.android.livesdk.widget.recyclerview.c) ZeusTransformUtils.preCheckCast(lVar2, com.bytedance.android.livesdk.widget.recyclerview.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } else {
                cVar = new com.bytedance.android.livesdk.widget.recyclerview.c(lVar2);
            }
            ArrayList arrayList = new ArrayList();
            int i2 = this.e;
            int i3 = this.f;
            for (int size = this.a.size() - 1; size >= 0; size--) {
                e eVar = (e) ZeusTransformUtils.preCheckCast(this.a.get(size), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                int i4 = eVar.c;
                int i5 = eVar.a + i4;
                int i6 = eVar.b + i4;
                if (i5 < i2) {
                    i = i6;
                    b(arrayList, cVar, i5, i2 - i5, i5);
                } else {
                    i = i6;
                }
                if (i < i3) {
                    a(arrayList, cVar, i5, i3 - i, i);
                }
                for (int i7 = i4 - 1; i7 >= 0; i7--) {
                    if ((this.b[eVar.a + i7] & 31) == 2) {
                        cVar.a(eVar.a + i7, 1, this.d.c(eVar.a + i7, eVar.b + i7));
                    }
                }
                i2 = eVar.a;
                i3 = eVar.b;
            }
            cVar.a();
        }

        private static c a(List<c> list, int i, boolean z) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int size = list2.size() - 1;
            while (size >= 0) {
                c cVar = (c) ZeusTransformUtils.preCheckCast(list2.get(size), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (cVar.a == i && cVar.c == z) {
                    list2.remove(size);
                    while (size < list2.size()) {
                        ((c) ZeusTransformUtils.preCheckCast(list2.get(size), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b += z ? 1 : -1;
                        size++;
                    }
                    return cVar;
                }
                size--;
            }
            return null;
        }

        private void a(List<c> list, l lVar, int i, int i2, int i3) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l lVar2 = (l) ZeusTransformUtils.wrapperContextForParams(lVar, l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!this.g) {
                lVar2.a(i, i2);
                return;
            }
            for (int i4 = i2 - 1; i4 >= 0; i4--) {
                int[] iArr = this.c;
                int i5 = i3 + i4;
                int i6 = iArr[i5] & 31;
                if (i6 == 0) {
                    lVar2.a(i, 1);
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        ((c) ZeusTransformUtils.preCheckCast(it.next(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b++;
                    }
                } else if (i6 == 4 || i6 == 8) {
                    int i7 = iArr[i5] >> 5;
                    lVar2.c(a((List<c>) list2, i7, true).b, i);
                    if (i6 == 4) {
                        lVar2.a(i, 1, this.d.c(i7, i5));
                    }
                } else if (i6 == 16) {
                    list2.add(new c(i5, i, false));
                } else {
                    throw new IllegalStateException("unknown flag for pos " + i5 + " " + Long.toBinaryString(i6));
                }
            }
        }

        private void b(List<c> list, l lVar, int i, int i2, int i3) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l lVar2 = (l) ZeusTransformUtils.wrapperContextForParams(lVar, l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!this.g) {
                lVar2.b(i, i2);
                return;
            }
            for (int i4 = i2 - 1; i4 >= 0; i4--) {
                int[] iArr = this.b;
                int i5 = i3 + i4;
                int i6 = iArr[i5] & 31;
                if (i6 == 0) {
                    lVar2.b(i + i4, 1);
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        ((c) ZeusTransformUtils.preCheckCast(it.next(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b--;
                    }
                } else if (i6 == 4 || i6 == 8) {
                    int i7 = iArr[i5] >> 5;
                    c a = a((List<c>) list2, i7, false);
                    lVar2.c(i + i4, a.b - 1);
                    if (i6 == 4) {
                        lVar2.a(a.b - 1, 1, this.d.c(i5, i7));
                    }
                } else if (i6 == 16) {
                    list2.add(new c(i5, i + i4, true));
                } else {
                    throw new IllegalStateException("unknown flag for pos " + i5 + " " + Long.toBinaryString(i6));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiffUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class c {
        int a;
        int b;
        boolean c;

        public c(int i, int i2, boolean z) {
            this.a = i;
            this.b = i2;
            this.c = z;
        }
    }
}
