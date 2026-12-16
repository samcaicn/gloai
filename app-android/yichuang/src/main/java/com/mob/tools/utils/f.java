package com.mob.tools.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.GnssStatus;
import android.os.Build;
import android.os.Handler;
import com.mob.MobSDK;
import com.mob.commons.CSCenter;
import com.mob.commons.l;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ReflectHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SuppressLint({"MissingPermission"})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class f {
    private static f a;
    private volatile Object d;

    /* renamed from: f, reason: collision with root package name */
    private volatile Class<?> f301f;
    private long g;
    private a h;
    private volatile Object i;
    private volatile List b = new ArrayList();
    private volatile List c = new ArrayList();
    private volatile Object e = f();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a();
    }

    private f() {
    }

    private Object f() {
        HashMap hashMap = new HashMap();
        final int identityHashCode = System.identityHashCode(hashMap);
        try {
            hashMap.put(l.a("0178fm^g5hgfm'efkCfkfm$gLgfXjfg]glLh?fe"), new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.utils.f.5
                @Override // com.mob.tools.utils.ReflectHelper.a
                public Object a(Object[] objArr) {
                    if (objArr != null) {
                        try {
                            if (objArr.length > 0) {
                                MobLog.getInstance().d("[212] oncge" + objArr[0], new Object[0]);
                                if (!(objArr[0] instanceof List)) {
                                    f.this.c.add(objArr[0]);
                                } else {
                                    f.this.c.addAll((List) objArr[0]);
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                MobLog.getInstance().d(th);
                                synchronized (f.this) {
                                    notifyAll();
                                    return null;
                                }
                            } catch (Throwable th2) {
                                synchronized (f.this) {
                                    notifyAll();
                                    throw th2;
                                }
                            }
                        }
                    }
                    f.this.i();
                    synchronized (f.this) {
                        notifyAll();
                    }
                    return null;
                }
            });
            hashMap.put("equals", new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.utils.f.6
                @Override // com.mob.tools.utils.ReflectHelper.a
                public Object a(Object[] objArr) {
                    MobLog.getInstance().d("equals " + objArr, new Object[0]);
                    if (objArr == null || objArr[0] == null) {
                        return Boolean.FALSE;
                    }
                    return Boolean.valueOf(objArr[0].hashCode() == identityHashCode);
                }
            });
            hashMap.put(l.a("008jf*hk(jEgffmfeCh"), new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.utils.f.7
                @Override // com.mob.tools.utils.ReflectHelper.a
                public Object a(Object[] objArr) {
                    MobLog.getInstance().d(l.a("008jfRhk%jFgffmfe,h"), new Object[0]);
                    return Integer.valueOf(identityHashCode);
                }
            });
            return ReflectHelper.createProxy((Map<String, ReflectHelper.a<Object[], Object>>) hashMap, (Class<?>[]) new Class[]{j()});
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    private GnssStatus.Callback g() {
        if (Build.VERSION.SDK_INT >= 31) {
            return new GnssStatus.Callback() { // from class: com.mob.tools.utils.f.8
                @Override // android.location.GnssStatus.Callback
                public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
                    super.onSatelliteStatusChanged(gnssStatus);
                    f.this.h();
                }
            };
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        try {
            a aVar = this.h;
            if (aVar != null) {
                aVar.a();
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th, "%s", "[cl]");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (this.e != null) {
            ReflectHelper.invokeInstanceMethod(this.d, l.a("013]fl2hHfhfmff6hDgmIl3feUfkh(hk"), new Object[]{this.e}, new Class[]{j()}, null);
        }
    }

    private Class<?> j() {
        if (this.f301f == null) {
            try {
                this.f301f = Class.forName(l.a("033fg feflfmfkfefn1i:fm3efk^fkfm'gUfnhgfmQefk$fkfm gKhgfkhk5khgh6fl"));
            } catch (Throwable unused) {
            }
        }
        return this.f301f;
    }

    public static f a() {
        if (a == null) {
            synchronized (f.class) {
                if (a == null) {
                    a = new f();
                }
            }
        }
        return a;
    }

    private Object b(String str) {
        if (Build.VERSION.SDK_INT <= 25) {
            return com.mob.tools.b.e.a(MobSDK.getContext()).b(str);
        }
        try {
            return com.mob.tools.b.h.a(MobSDK.getContext(), str);
        } catch (Throwable unused) {
            return com.mob.tools.b.e.a(MobSDK.getContext()).b(str);
        }
    }

    private void d() {
        if (com.mob.commons.d.g()) {
            try {
                if (DH.SyncMtd.checkPermission(l.a("039fgGfeflfmfkfefnUlhPflfhfkhkhkfkfmNgOfnhfgfgfikgngnfjiegggiikfjhgijgfhfheggijgi"))) {
                    if (this.d == null) {
                        this.d = DH.SyncMtd.getSystemServiceSafe(l.a("008iVfmLefkEfkfmTg"));
                    }
                    if (this.d == null) {
                        return;
                    }
                    int i = Build.VERSION.SDK_INT;
                    if (i < 31 && MobSDK.getContext().getApplicationInfo().targetSdkVersion < 31) {
                        com.mob.commons.a.l.a().b().post(new Runnable() { // from class: com.mob.tools.utils.f.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    ReflectHelper.invokeInstanceMethod(f.this.d, l.a("020f-fefekfUlJhkgnDkfk;fihkhgfkhk_khghAfl"), new Object[]{f.this.e()}, new Class[]{Class.forName(l.a("026fgIfeflfmfkfefnPi(fmPefkWfkfm.g%fnkfJl4hkgn2kfk;fihk") + "$" + l.a("008[hgfkhk9khgh[fl"))});
                                    MobLog.getInstance().d("[212] rg < 31", new Object[0]);
                                } catch (Throwable th) {
                                    MobLog.getInstance().d(th, "%s", "[cl]");
                                }
                            }
                        });
                    } else if (i >= 31) {
                        ReflectHelper.invokeInstanceMethod(this.d, l.a("0262flPh.glfkhk%kh flkf^g2hkhkgnHkfk@fihkgfRfii,hhKfeEgj"), new Object[]{g(), com.mob.commons.a.l.a().b()}, new Class[]{GnssStatus.Callback.class, Handler.class});
                        MobLog.getInstance().d("[212] rg >= 31", new Object[0]);
                    }
                }
            } catch (Throwable th) {
                MobLog.getInstance().d(th, "%s", "[212]");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object e() {
        HashMap hashMap = new HashMap();
        final int identityHashCode = System.identityHashCode(hashMap);
        hashMap.put(l.a("018QfmBg(kf>l hkgnWkfkLfihkgf$jfgOgl3h2fe"), new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.utils.f.2
            @Override // com.mob.tools.utils.ReflectHelper.a
            public Object a(Object[] objArr) {
                if (objArr == null || ((Integer) objArr[0]).intValue() != 4) {
                    return null;
                }
                f.this.h();
                return null;
            }
        });
        hashMap.put("equals", new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.utils.f.3
            @Override // com.mob.tools.utils.ReflectHelper.a
            public Object a(Object[] objArr) {
                if (objArr != null) {
                    if (objArr[0] != null) {
                        return Boolean.valueOf(objArr[0].hashCode() == identityHashCode);
                    }
                }
                return Boolean.FALSE;
            }
        });
        hashMap.put(l.a("008jf+hkEj_gffmfeRh"), new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.utils.f.4
            @Override // com.mob.tools.utils.ReflectHelper.a
            public Object a(Object[] objArr) {
                return Integer.valueOf(identityHashCode);
            }
        });
        return ReflectHelper.createProxy((Map<String, ReflectHelper.a<Object[], Object>>) hashMap, (Class<?>[]) new Class[]{Class.forName(l.a("026fg8feflfmfkfefnWi^fm5efkLfkfm)g1fnkfDlBhkgn_kfk*fihk") + "$" + l.a("008^hgfkhk'khghMfl"))});
    }

    public Object c() {
        return b(l.a("003WglSlPhk"));
    }

    private void b(Context context, String str, long j) {
        if (com.mob.commons.d.e()) {
            try {
                com.mob.tools.b.e.a(context).a(str, 1000L, 0.0f, this.e);
                wait(j);
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
            i();
        }
    }

    public void a(a aVar) {
        this.h = aVar;
        d();
    }

    public List a(Context context, int i, int i2, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        if (CSCenter.getInstance().isLocationDataEnable()) {
            arrayList.addAll(a(z2));
            if (arrayList.isEmpty()) {
                synchronized (f.class) {
                    arrayList.addAll(a(z2));
                    if (arrayList.isEmpty()) {
                        arrayList.addAll(a(context, i, i2, z));
                    }
                }
            }
        } else {
            arrayList.add(CSCenter.getInstance().getLocation());
        }
        return arrayList;
    }

    public Object b() {
        return this.i;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025 A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:3:0x0005, B:5:0x0013, B:10:0x0025, B:12:0x0029, B:13:0x0035, B:17:0x003b, B:33:0x0084, B:40:0x0085, B:43:0x008f, B:45:0x009b, B:46:0x00a0, B:48:0x00a8, B:50:0x00b4, B:51:0x00b9, B:53:0x00c1, B:55:0x00c9, B:56:0x00ce, B:58:0x00d6, B:59:0x00dc, B:61:0x00e2, B:64:0x00e8, B:69:0x0115, B:36:0x0043, B:38:0x0051, B:24:0x0067, B:26:0x0075, B:27:0x0081), top: B:2:0x0005, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009b A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:3:0x0005, B:5:0x0013, B:10:0x0025, B:12:0x0029, B:13:0x0035, B:17:0x003b, B:33:0x0084, B:40:0x0085, B:43:0x008f, B:45:0x009b, B:46:0x00a0, B:48:0x00a8, B:50:0x00b4, B:51:0x00b9, B:53:0x00c1, B:55:0x00c9, B:56:0x00ce, B:58:0x00d6, B:59:0x00dc, B:61:0x00e2, B:64:0x00e8, B:69:0x0115, B:36:0x0043, B:38:0x0051, B:24:0x0067, B:26:0x0075, B:27:0x0081), top: B:2:0x0005, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d6 A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:3:0x0005, B:5:0x0013, B:10:0x0025, B:12:0x0029, B:13:0x0035, B:17:0x003b, B:33:0x0084, B:40:0x0085, B:43:0x008f, B:45:0x009b, B:46:0x00a0, B:48:0x00a8, B:50:0x00b4, B:51:0x00b9, B:53:0x00c1, B:55:0x00c9, B:56:0x00ce, B:58:0x00d6, B:59:0x00dc, B:61:0x00e2, B:64:0x00e8, B:69:0x0115, B:36:0x0043, B:38:0x0051, B:24:0x0067, B:26:0x0075, B:27:0x0081), top: B:2:0x0005, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.List a(android.content.Context r7, int r8, int r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mob.tools.utils.f.a(android.content.Context, int, int, boolean):java.util.List");
    }

    private void a(Context context, String str, long j) {
        if (Build.VERSION.SDK_INT <= 25) {
            b(context, str, j);
            return;
        }
        try {
            Object a2 = com.mob.tools.b.h.a(context, str, j);
            if (a2 != null) {
                this.c.add(a2);
            }
        } catch (Throwable th) {
            MobLog.getInstance().d("[212] cur err " + th, new Object[0]);
            b(context, str, j);
        }
    }

    private boolean a(Object obj, String str) {
        return com.mob.commons.d.e() && ((Boolean) ReflectHelper.invokeInstanceMethodNoThrow(obj, l.a("017<fkhkinflfmfffkfeIhKflik6gf3hhLihKfe"), Boolean.FALSE, str)).booleanValue();
    }

    private List a(boolean z) {
        ArrayList arrayList = new ArrayList();
        if (!z) {
            try {
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
            if (!this.b.isEmpty() && System.currentTimeMillis() - this.g <= 180000) {
                for (Object obj : this.b) {
                    if (obj != null) {
                        arrayList.add(ReflectHelper.newInstance(ReflectHelper.importClass(l.a("025fg)feflfmfkfefn8iBfmUefkTfkfmBg*fnhgfm;efk]fkfm!g")), obj));
                    }
                }
                return arrayList;
            }
        }
        this.b.clear();
        return arrayList;
    }

    public void a(Object obj) {
        if (obj != null) {
            this.i = obj;
        }
    }

    public boolean a(String str) {
        return (l.a("003SglMl>hk").equalsIgnoreCase(str) && DH.SyncMtd.checkPermission(l.a("039fg*feflfmfkfefnTlh+flfhfkhkhkfkfm=gDfnhfgfgfikgngnfjiegggiikfjhgijgfhfheggijgi"))) || (l.a("007ghkVhifmflgj").equalsIgnoreCase(str) && DH.SyncMtd.checkPermission(l.a("039fgQfeflfmfkfefnZlhBflfhfkhkhkfkfm gWfnhfgfgfikgngnfjiegggiikfjhgijgfhfheggijgi"))) || ((l.a("007ghk(hifmflgj").equalsIgnoreCase(str) && DH.SyncMtd.checkPermission(l.a("041fgDfeflfmfkfefnSlhSflfhfkhkhkfkfm_gIfnhfgfgfikgngnfjgfijhfilgnikfjhgijgfhfheggijgi"))) || (("passive".equalsIgnoreCase(str) && DH.SyncMtd.checkPermission(l.a("039fgEfeflfmfkfefn:lhHflfhfkhkhkfkfmSg:fnhfgfgfikgngnfjiegggiikfjhgijgfhfheggijgi"))) || ("passive".equalsIgnoreCase(str) && DH.SyncMtd.checkPermission(l.a("041fg'feflfmfkfefnWlhXflfhfkhkhkfkfm8gFfnhfgfgfikgngnfjgfijhfilgnikfjhgijgfhfheggijgi")))));
    }
}
