package com.bytedance.android.livesdk.widget.recyclerview;

import androidx.core.os.TraceCompat;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GapWorker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class h implements Runnable {
    static final ThreadLocal<h> a = new ThreadLocal<>();
    static Comparator<b> e = new Comparator<b>() { // from class: com.bytedance.android.livesdk.widget.recyclerview.h.1
        @Override // java.util.Comparator
        public /* synthetic */ int compare(b bVar, b bVar2) {
            return a((b) ZeusTransformUtils.preCheckCast(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (b) ZeusTransformUtils.preCheckCast(bVar2, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public int a(b bVar, b bVar2) {
            if ((bVar.d == null) != (bVar2.d == null)) {
                return bVar.d == null ? 1 : -1;
            }
            if (bVar.a != bVar2.a) {
                return bVar.a ? -1 : 1;
            }
            int i = bVar2.b - bVar.b;
            if (i != 0) {
                return i;
            }
            int i2 = bVar.c - bVar2.c;
            if (i2 != 0) {
                return i2;
            }
            return 0;
        }
    };
    long c;
    long d;
    ArrayList<LiveOuterRecyclerView> b = new ArrayList<>();
    private ArrayList<b> f = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GapWorker.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b {
        public boolean a;
        public int b;
        public int c;
        public LiveOuterRecyclerView d;
        public int e;

        b() {
        }

        public void a() {
            this.a = false;
            this.b = 0;
            this.c = 0;
            this.d = null;
            this.e = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GapWorker.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a implements LiveOuterRecyclerView.g.a {
        int a;
        int b;
        int[] c;
        int d;

        void a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        void a(LiveOuterRecyclerView liveOuterRecyclerView, boolean z) {
            this.d = 0;
            int[] iArr = this.c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            LiveOuterRecyclerView.g gVar = liveOuterRecyclerView.p;
            if (liveOuterRecyclerView.o == null || gVar == null || !gVar.q()) {
                return;
            }
            if (z) {
                if (!liveOuterRecyclerView.h.d()) {
                    gVar.a(liveOuterRecyclerView.o.b(), this);
                }
            } else if (!liveOuterRecyclerView.v()) {
                gVar.a(this.a, this.b, liveOuterRecyclerView.F, this);
            }
            if (this.d > gVar.x) {
                gVar.x = this.d;
                gVar.y = z;
                liveOuterRecyclerView.g.b();
            }
        }

        @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g.a
        public void b(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i2 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i3 = this.d * 2;
            int[] iArr = this.c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i3 >= iArr.length) {
                int[] iArr3 = new int[i3 * 2];
                this.c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.c;
            iArr4[i3] = i;
            iArr4[i3 + 1] = i2;
            this.d++;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean a(int i) {
            if (this.c != null) {
                int i2 = this.d * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.c[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a() {
            int[] iArr = this.c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.d = 0;
        }
    }

    public void a(LiveOuterRecyclerView liveOuterRecyclerView) {
        this.b.add(liveOuterRecyclerView);
    }

    public void b(LiveOuterRecyclerView liveOuterRecyclerView) {
        this.b.remove(liveOuterRecyclerView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(LiveOuterRecyclerView liveOuterRecyclerView, int i, int i2) {
        if (liveOuterRecyclerView.isAttachedToWindow() && this.c == 0) {
            this.c = liveOuterRecyclerView.getNanoTime();
            liveOuterRecyclerView.post(this);
        }
        liveOuterRecyclerView.E.a(i, i2);
    }

    private void a() {
        b bVar;
        int size = this.b.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            LiveOuterRecyclerView liveOuterRecyclerView = (LiveOuterRecyclerView) ZeusTransformUtils.preCheckCast(this.b.get(i2), LiveOuterRecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (liveOuterRecyclerView.getWindowVisibility() == 0) {
                liveOuterRecyclerView.E.a(liveOuterRecyclerView, false);
                i += liveOuterRecyclerView.E.d;
            }
        }
        this.f.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            LiveOuterRecyclerView liveOuterRecyclerView2 = (LiveOuterRecyclerView) ZeusTransformUtils.preCheckCast(this.b.get(i4), LiveOuterRecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (liveOuterRecyclerView2.getWindowVisibility() == 0) {
                a aVar = liveOuterRecyclerView2.E;
                int abs = Math.abs(aVar.a) + Math.abs(aVar.b);
                for (int i5 = 0; i5 < aVar.d * 2; i5 += 2) {
                    if (i3 >= this.f.size()) {
                        bVar = new b();
                        this.f.add(bVar);
                    } else {
                        bVar = (b) ZeusTransformUtils.preCheckCast(this.f.get(i3), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    }
                    int i6 = aVar.c[i5 + 1];
                    bVar.a = i6 <= abs;
                    bVar.b = abs;
                    bVar.c = i6;
                    bVar.d = liveOuterRecyclerView2;
                    bVar.e = aVar.c[i5];
                    i3++;
                }
            }
        }
        Collections.sort(this.f, e);
    }

    static boolean a(LiveOuterRecyclerView liveOuterRecyclerView, int i) {
        int c = liveOuterRecyclerView.i.c();
        for (int i2 = 0; i2 < c; i2++) {
            LiveOuterRecyclerView.v e2 = LiveOuterRecyclerView.e(liveOuterRecyclerView.i.d(i2));
            if (e2.c == i && !e2.n()) {
                return true;
            }
        }
        return false;
    }

    private LiveOuterRecyclerView.v a(LiveOuterRecyclerView liveOuterRecyclerView, int i, long j) {
        if (a(liveOuterRecyclerView, i)) {
            return null;
        }
        LiveOuterRecyclerView.n nVar = liveOuterRecyclerView.g;
        try {
            liveOuterRecyclerView.l();
            LiveOuterRecyclerView.v a2 = nVar.a(i, false, j);
            if (a2 != null) {
                if (a2.p() && !a2.n()) {
                    nVar.a(a2.a);
                } else {
                    nVar.a(a2, false);
                }
            }
            return a2;
        } finally {
            liveOuterRecyclerView.b(false);
        }
    }

    private void a(LiveOuterRecyclerView liveOuterRecyclerView, long j) {
        if (liveOuterRecyclerView == null) {
            return;
        }
        if (liveOuterRecyclerView.z && liveOuterRecyclerView.i.c() != 0) {
            liveOuterRecyclerView.c();
        }
        a aVar = liveOuterRecyclerView.E;
        aVar.a(liveOuterRecyclerView, true);
        if (aVar.d != 0) {
            try {
                TraceCompat.beginSection("RV Nested Prefetch");
                liveOuterRecyclerView.F.a(liveOuterRecyclerView.o);
                for (int i = 0; i < aVar.d * 2; i += 2) {
                    a(liveOuterRecyclerView, aVar.c[i], j);
                }
            } finally {
                TraceCompat.endSection();
            }
        }
    }

    private void a(b bVar, long j) {
        LiveOuterRecyclerView.v a2 = a(bVar.d, bVar.e, bVar.a ? Long.MAX_VALUE : j);
        if (a2 == null || a2.b == null || !a2.p() || a2.n()) {
            return;
        }
        a((LiveOuterRecyclerView) ZeusTransformUtils.preCheckCast(a2.b.get(), LiveOuterRecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j);
    }

    private void b(long j) {
        for (int i = 0; i < this.f.size(); i++) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(this.f.get(i), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (bVar.d == null) {
                return;
            }
            a(bVar, j);
            bVar.a();
        }
    }

    void a(long j) {
        a();
        b(j);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            TraceCompat.beginSection("RV Prefetch");
            if (!this.b.isEmpty()) {
                int size = this.b.size();
                long j = 0;
                for (int i = 0; i < size; i++) {
                    LiveOuterRecyclerView liveOuterRecyclerView = (LiveOuterRecyclerView) ZeusTransformUtils.preCheckCast(this.b.get(i), LiveOuterRecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (liveOuterRecyclerView.getWindowVisibility() == 0) {
                        j = Math.max(liveOuterRecyclerView.getDrawingTime(), j);
                    }
                }
                if (j != 0) {
                    a(TimeUnit.MILLISECONDS.toNanos(j) + this.d);
                }
            }
        } finally {
            this.c = 0L;
            TraceCompat.endSection();
        }
    }
}
