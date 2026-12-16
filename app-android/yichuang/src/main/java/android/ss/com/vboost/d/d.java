package android.ss.com.vboost.d;

import android.ss.com.vboost.CapabilityType;

/* compiled from: Request.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d implements Comparable {
    private static final String o = "d";
    private static final android.ss.com.vboost.f p = android.ss.com.vboost.f.LEVEL_9;

    /* renamed from: a, reason: collision with root package name */
    public CapabilityType f127a;

    /* renamed from: b, reason: collision with root package name */
    public android.ss.com.vboost.f f128b;

    /* renamed from: c, reason: collision with root package name */
    public long f129c;
    public int d;
    public int e;
    public android.ss.com.vboost.c f;
    public android.ss.com.vboost.e g;
    public android.ss.com.vboost.i h;
    public boolean i;
    public boolean j;
    c k;
    public e l;
    public android.ss.com.vboost.d m;
    public android.ss.com.vboost.c.i n;
    private g q;
    private long r;
    private i s;
    private long t;
    private h u;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(CapabilityType capabilityType) {
        this.f127a = capabilityType;
        b(capabilityType);
        a(capabilityType);
        long currentTimeMillis = System.currentTimeMillis();
        this.t = currentTimeMillis;
        this.r = currentTimeMillis;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long a() {
        long j = this.f129c - (this.t - this.r);
        android.ss.com.vboost.e.c.a(o, "real timeout:" + j);
        return j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i b() {
        return this.s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j) {
        this.t = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(h hVar) {
        this.u = hVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h c() {
        return this.u;
    }

    public g d() {
        return this.q;
    }

    private void a(CapabilityType capabilityType) {
        switch (AnonymousClass1.f130a[capabilityType.ordinal()]) {
            case 1:
            case 2:
                this.q = g.ONE_TIME;
                return;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                this.q = g.USER_CANCEL;
                return;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                this.q = g.USE_OURS;
                return;
            default:
                return;
        }
    }

    public void a(g gVar) {
        this.q = gVar;
    }

    private void b(CapabilityType capabilityType) {
        switch (AnonymousClass1.f130a[capabilityType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 18:
                this.s = i.FIFO;
                return;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                this.s = i.SMALL;
                return;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                this.s = i.LAGER;
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
    
        if (r4 == r6) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
    
        r1 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        if (r4 == r6) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
    
        if (r1 == 0) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008f, code lost:
    
        if (r4 == r6) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00db, code lost:
    
        if (r4 == r6) goto L32;
     */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int compareTo(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.ss.com.vboost.d.d.compareTo(java.lang.Object):int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Request.java */
    /* renamed from: android.ss.com.vboost.d.d$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f130a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f131b;

        static {
            int[] iArr = new int[i.values().length];
            f131b = iArr;
            try {
                iArr[i.LAGER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f131b[i.SMALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f131b[i.FIFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f131b[i.LIFO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[CapabilityType.values().length];
            f130a = iArr2;
            try {
                iArr2[CapabilityType.IO_PRELOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f130a[CapabilityType.THUMB_FETCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f130a[CapabilityType.PRESET_SCENE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f130a[CapabilityType.CPU_AFFINITY.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f130a[CapabilityType.TASK_PRIORITY.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f130a[CapabilityType.VIBRATE_ENHANCE.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f130a[CapabilityType.IDLE_STATE.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f130a[CapabilityType.CPU_FREQ_MAX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f130a[CapabilityType.CPU_CORE_MAX.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f130a[CapabilityType.GPU_FREQ_MAX.ordinal()] = 10;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f130a[CapabilityType.BUS_FREQ_MAX.ordinal()] = 11;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f130a[CapabilityType.UFS_FREQ_MAX.ordinal()] = 12;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f130a[CapabilityType.CPU_FREQ_MIN.ordinal()] = 13;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f130a[CapabilityType.CPU_CORE_MIN.ordinal()] = 14;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f130a[CapabilityType.GPU_FREQ_MIN.ordinal()] = 15;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f130a[CapabilityType.BUS_FREQ_MIN.ordinal()] = 16;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f130a[CapabilityType.UFS_FREQ_MIN.ordinal()] = 17;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f130a[CapabilityType.NETWORK_ENHANCE.ordinal()] = 18;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    public String toString() {
        return "Request{type=" + this.f127a + ", level=" + this.f128b + ", timeout=" + this.f129c + ", tid=" + this.d + ", priority=" + this.e + ", cluster=" + this.f + ", timeoutStrategy=" + this.q + ", createTime=" + this.r + ", updateStrategy=" + this.s + ", info=" + this.l + ", commitTime=" + this.t + ", task=" + this.u + '}';
    }
}
