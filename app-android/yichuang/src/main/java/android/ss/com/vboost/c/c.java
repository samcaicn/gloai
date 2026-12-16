package android.ss.com.vboost.c;

import android.content.Context;
import android.ss.com.vboost.CapabilityType;
import android.ss.com.vboost.e.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CapabilityProviderManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static final String f90a = "c";

    /* renamed from: b, reason: collision with root package name */
    private static Context f91b;

    /* renamed from: c, reason: collision with root package name */
    private h f92c;
    private h d;
    private h e;

    /* synthetic */ c(AnonymousClass1 anonymousClass1) {
        this();
    }

    public static void a(Context context) {
        f91b = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CapabilityProviderManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final c f95a = new c(null);
    }

    public static c a() {
        if (f91b != null) {
            return a.f95a;
        }
        android.ss.com.vboost.e.c.c(f90a, "Some provider must inject a application context!!!");
        return null;
    }

    private c() {
        if (this.f92c == null) {
            d.a a2 = android.ss.com.vboost.e.d.a();
            android.ss.com.vboost.e.c.a(f90a, "create " + a2 + " provider.");
            if (android.ss.com.vboost.e.a.a()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("vendor", a2.name());
                    android.ss.com.vboost.e.a.a("vboost_event_launch", jSONObject, "behavior");
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            int i = AnonymousClass1.f93a[a2.ordinal()];
            if (i == 1) {
                this.f92c = new l(f91b);
            } else if (i == 2) {
                this.f92c = new b(f91b);
            } else if (i == 3) {
                this.f92c = new e(f91b);
            } else {
                android.ss.com.vboost.e.c.c(f90a, "Not implement provider of this device " + a2 + "!");
            }
        }
        f fVar = new f(f91b);
        this.d = fVar;
        h hVar = this.f92c;
        if (hVar != null) {
            this.e = hVar;
        } else {
            this.e = fVar;
        }
    }

    public boolean a(CapabilityType capabilityType) {
        android.ss.com.vboost.e.c.a(f90a, "name:" + capabilityType.a() + "  index:" + capabilityType.b());
        return ((android.ss.com.vboost.c.a) ZeusTransformUtils.preCheckCast(this.d, android.ss.com.vboost.c.a.class, "com.byted.broadcast.lite")).a(capabilityType);
    }

    public boolean a(android.ss.com.vboost.d.d dVar) {
        h hVar = this.f92c;
        return (hVar != null && hVar.b(dVar.f127a)) || this.d.b(dVar.f127a);
    }

    private i d(android.ss.com.vboost.d.d dVar) {
        i iVar = new i(dVar.f127a);
        dVar.n = iVar;
        switch (AnonymousClass1.f94b[iVar.f108a.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                h hVar = this.f92c;
                if (hVar != null && hVar.b(iVar.f108a) && this.d.b(iVar.f108a)) {
                    d dVar2 = (d) ZeusTransformUtils.preCheckCast(k.a().a(g.VENDOR, iVar.f108a).get(dVar.f128b), d.class, "com.byted.broadcast.lite");
                    if (dVar2 == null) {
                        android.ss.com.vboost.e.c.c(f90a, "No level regulation set！！！");
                        return null;
                    }
                    if (dVar.f129c > dVar2.f98c) {
                        if (dVar2.a(dVar.f128b, (int) dVar.f129c)) {
                            d dVar3 = (d) ZeusTransformUtils.preCheckCast(k.a().a(g.VENDOR, iVar.f108a).get(dVar2.d), d.class, "com.byted.broadcast.lite");
                            if (dVar3 == null) {
                                android.ss.com.vboost.e.c.c(f90a, "Fallback level regulation is not set！！！");
                                return null;
                            }
                            iVar.f = dVar.f129c;
                            iVar.f110c = dVar3.f96a;
                            iVar.f109b = dVar3.f97b == g.PLATFORM ? this.d : this.f92c;
                            this.e = dVar3.f97b == g.PLATFORM ? this.d : this.f92c;
                        } else {
                            iVar.f110c = dVar2.f96a;
                            iVar.f = dVar2.f98c;
                            iVar.f109b = dVar2.f97b == g.PLATFORM ? this.d : this.f92c;
                            this.e = dVar2.f97b == g.PLATFORM ? this.d : this.f92c;
                        }
                    } else {
                        iVar.f = dVar.f129c;
                        iVar.f110c = dVar2.f96a;
                        iVar.f109b = dVar2.f97b == g.PLATFORM ? this.d : this.f92c;
                        this.e = dVar2.f97b == g.PLATFORM ? this.d : this.f92c;
                    }
                } else {
                    h hVar2 = this.f92c;
                    if (hVar2 != null && hVar2.b(dVar.f127a)) {
                        h hVar3 = this.f92c;
                        this.e = hVar3;
                        iVar.f109b = hVar3;
                        d dVar4 = (d) ZeusTransformUtils.preCheckCast(k.a().a(g.VENDOR, iVar.f108a).get(dVar.f128b), d.class, "com.byted.broadcast.lite");
                        if (dVar4 == null) {
                            android.ss.com.vboost.e.c.c(f90a, "No level regulation set！！！");
                            return null;
                        }
                        iVar.f = dVar.f129c > ((long) dVar4.f98c) ? dVar4.f98c : dVar.f129c;
                        iVar.f110c = dVar4.f96a;
                    } else if (this.d.b(dVar.f127a)) {
                        iVar.f109b = this.d;
                        this.e = this.d;
                        d dVar5 = (d) ZeusTransformUtils.preCheckCast(k.a().a(g.PLATFORM, iVar.f108a).get(dVar.f128b), d.class, "com.byted.broadcast.lite");
                        if (dVar5 == null) {
                            android.ss.com.vboost.e.c.c(f90a, "No level regulation set！！！");
                            return null;
                        }
                        iVar.f = dVar.f129c > ((long) dVar5.f98c) ? dVar5.f98c : dVar.f129c;
                        iVar.f110c = dVar5.f96a;
                    } else {
                        android.ss.com.vboost.e.c.c(f90a, "No provider support this capability!!!");
                        return null;
                    }
                }
                return iVar;
            case 9:
                iVar.h = dVar.d;
                iVar.g = dVar.f;
                h hVar4 = this.f92c;
                if (hVar4 != null && hVar4.b(dVar.f127a)) {
                    h hVar5 = this.f92c;
                    this.e = hVar5;
                    iVar.f109b = hVar5;
                } else {
                    h hVar6 = this.d;
                    this.e = hVar6;
                    iVar.f109b = hVar6;
                }
                return iVar;
            case 10:
                d dVar6 = (d) ZeusTransformUtils.preCheckCast(k.a().a(g.PLATFORM, iVar.f108a).get(dVar.f128b), d.class, "com.byted.broadcast.lite");
                if (dVar6 == null) {
                    android.ss.com.vboost.e.c.c(f90a, "No level regulation set！！！");
                    return null;
                }
                iVar.h = dVar.d;
                iVar.f110c = dVar6.f96a;
                iVar.f109b = dVar6.f97b == g.PLATFORM ? this.d : this.f92c;
                this.e = dVar6.f97b == g.PLATFORM ? this.d : this.f92c;
                return iVar;
            case 11:
                if (this.d.b(iVar.f108a)) {
                    h hVar7 = this.d;
                    this.e = hVar7;
                    iVar.f109b = hVar7;
                } else if (this.f92c.b(iVar.f108a)) {
                    h hVar8 = this.f92c;
                    this.e = hVar8;
                    iVar.f109b = hVar8;
                }
                iVar.d = new j(dVar.g);
                if (dVar.i) {
                    iVar.d.f112b = android.ss.com.vboost.h.END;
                } else {
                    iVar.d.f112b = android.ss.com.vboost.h.BEGIN;
                }
                return iVar;
            case 12:
                if (this.d.b(iVar.f108a)) {
                    h hVar9 = this.d;
                    this.e = hVar9;
                    iVar.f109b = hVar9;
                } else if (this.f92c.b(iVar.f108a)) {
                    h hVar10 = this.f92c;
                    this.e = hVar10;
                    iVar.f109b = hVar10;
                }
                return iVar;
            case 13:
                if (this.d.b(iVar.f108a)) {
                    iVar.e = dVar.h;
                    h hVar11 = this.d;
                    this.e = hVar11;
                    iVar.f109b = hVar11;
                } else if (this.f92c.b(iVar.f108a)) {
                    h hVar12 = this.f92c;
                    this.e = hVar12;
                    iVar.f109b = hVar12;
                }
                return iVar;
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CapabilityProviderManager.java */
    /* renamed from: android.ss.com.vboost.c.c$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f93a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f94b;

        static {
            int[] iArr = new int[CapabilityType.values().length];
            f94b = iArr;
            try {
                iArr[CapabilityType.CPU_FREQ_MAX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f94b[CapabilityType.GPU_FREQ_MAX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f94b[CapabilityType.BUS_FREQ_MAX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f94b[CapabilityType.UFS_FREQ_MAX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f94b[CapabilityType.CPU_FREQ_MIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f94b[CapabilityType.GPU_FREQ_MIN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f94b[CapabilityType.BUS_FREQ_MIN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f94b[CapabilityType.UFS_FREQ_MIN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f94b[CapabilityType.CPU_AFFINITY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f94b[CapabilityType.TASK_PRIORITY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f94b[CapabilityType.PRESET_SCENE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f94b[CapabilityType.THUMB_FETCH.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f94b[CapabilityType.VIBRATE_ENHANCE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            int[] iArr2 = new int[d.a.values().length];
            f93a = iArr2;
            try {
                iArr2[d.a.SS.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f93a[d.a.CHRY.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f93a[d.a.OP.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    public Object b(android.ss.com.vboost.d.d dVar) {
        i d = d(dVar);
        if (d == null || d.f109b == null) {
            return null;
        }
        return d.f109b.a(d);
    }

    public Object c(android.ss.com.vboost.d.d dVar) {
        i d;
        if (dVar.i) {
            d = dVar.n;
        } else {
            d = d(dVar);
        }
        if (d == null || d.f109b == null) {
            return null;
        }
        if (d.d != null) {
            d.d.f112b = android.ss.com.vboost.h.END;
        }
        return d.f109b.b(d);
    }
}
