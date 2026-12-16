package com.mob.commons.a;

import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.commons.ab;
import com.mob.tools.MobLog;
import com.mob.tools.b.h;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class f extends c {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a {
        private static volatile a d;
        private long a;
        private long b;
        private AtomicInteger c = new AtomicInteger(0);

        private a() {
            com.mob.tools.utils.f.a().a(new f.a() { // from class: com.mob.commons.a.f.a.1
                @Override // com.mob.tools.utils.f.a
                public void a() {
                    if (com.mob.commons.b.c()) {
                        if (System.currentTimeMillis() - a.this.a >= ((Integer) com.mob.commons.b.a("gpdi", 120)).intValue() * 1000) {
                            MobLog.getInstance().d("[cl] tme > ", new Object[0]);
                            a.this.b();
                            a.this.a = System.currentTimeMillis();
                        }
                        a.this.c();
                    }
                }
            });
        }

        private void d() {
            Object c = com.mob.tools.utils.f.a().c();
            this.c.getAndIncrement();
            this.b = System.currentTimeMillis();
            Object b = com.mob.tools.utils.f.a().b();
            float f2 = 0.0f;
            if (c != null && b != null) {
                try {
                    f2 = new h.a(c).a(b);
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                    return;
                }
            }
            if (c != null) {
                if (b == null || f2 > ((Float) com.mob.commons.b.a("gped", Float.valueOf(10.0f))).floatValue()) {
                    MobLog.getInstance().d("[cl] cur != las", new Object[0]);
                    com.mob.tools.utils.f.a().a(c);
                    f fVar = new f();
                    fVar.a(true).a(c).b(false);
                    d.a().a(fVar, 0L, 0);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            this.c.getAndSet(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            if (this.c.get() >= 3 || System.currentTimeMillis() - this.b < ((Integer) com.mob.commons.b.a("gpdi", 120)).intValue() * 1000) {
                return;
            }
            d();
        }

        public static a a() {
            if (d == null) {
                synchronized (a.class) {
                    if (d == null) {
                        d = new a();
                    }
                }
            }
            return d;
        }
    }

    public f() {
        super(com.mob.commons.l.a("002Ofm%i"), 0L, com.mob.commons.l.a("006;fm;i-gl+flj"), 60L, c.a(com.mob.commons.l.a("002Ofm%i"), (Long) 0L));
    }

    private void m() {
        DH.requester(MobSDK.getContext()).getPosCommForce(0, 0, true, false).getMbcdi().getMcdi().request(new DH.DHResponder() { // from class: com.mob.commons.a.f.1
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                List<HashMap<String, Object>> a2;
                JSONObject jSONObject;
                if (dHResponse.getPosCommForce(new int[0]) == null || dHResponse.getPosCommForce(new int[0]).isEmpty() || (a2 = f.this.a(dHResponse.getPosCommForce(new int[0]))) == null || a2.isEmpty()) {
                    return;
                }
                HashMap<String, Object> hashMap = a2.get(a2.size() - 1);
                if (hashMap == null || hashMap.isEmpty()) {
                    return;
                }
                f.this.a(hashMap, hashMap);
                HashMap hashMap2 = hashMap.get("nl") != null ? (HashMap) hashMap.get("nl") : null;
                String mcdi = dHResponse.getMcdi();
                String mbcdi = dHResponse.getMbcdi();
                if (!TextUtils.isEmpty(mbcdi)) {
                    hashMap.put("cbsmt", mbcdi);
                }
                if (!TextUtils.isEmpty(mcdi)) {
                    hashMap.put("cssmt", mcdi);
                }
                if (hashMap2 != null && !hashMap2.isEmpty()) {
                    TreeMap treeMap = new TreeMap();
                    treeMap.put("ltdmt", hashMap2.get("ltdmt"));
                    treeMap.put("lndmt", hashMap2.get("lndmt"));
                    jSONObject = new JSONObject(treeMap);
                } else {
                    jSONObject = new JSONObject(f.this.b(dHResponse.getPosCommForce(new int[0]).get(a2.size() - 1)));
                }
                String MD5 = Data.MD5(jSONObject.toString());
                ab a3 = ab.a();
                String str = ab.g;
                String b = a3.b(str, (String) null);
                ab a4 = ab.a();
                String str2 = ab.h;
                long b2 = a4.b(str2, 0L);
                long longValue = ((Long) f.this.a(com.mob.commons.l.a("0066fmYiDgl6fli"), (String) 3600L)).longValue() * 1000;
                long currentTimeMillis = System.currentTimeMillis();
                if (TextUtils.isEmpty(b) || !b.equals(MD5) || currentTimeMillis - b2 >= longValue) {
                    int i = f.this.g() ? 1 : currentTimeMillis - b2 >= longValue ? 2 : 3;
                    hashMap.put("pt", Integer.valueOf(i));
                    if (hashMap2 != null && !hashMap2.isEmpty()) {
                        hashMap2.put("pt", Integer.valueOf(i));
                    }
                    f.this.a("O_LCMT", hashMap);
                    ab.a().a(str, MD5);
                    ab.a().a(str2, currentTimeMillis);
                }
            }
        });
    }

    @Override // com.mob.commons.a.c
    public void a() {
        HashMap<String, Object> hashMap;
        if (this.b != null) {
            MobLog.getInstance().d("[cl] paramObj not null", new Object[0]);
            Object obj = this.b;
            ArrayList arrayList = new ArrayList();
            arrayList.add(obj);
            List<HashMap<String, Object>> a2 = a((List) arrayList);
            if (a2 == null || a2.isEmpty() || (hashMap = a2.get(a2.size() - 1)) == null || hashMap.isEmpty()) {
                return;
            }
            hashMap.put("pt", 4);
            a("O_LCMT", hashMap);
            return;
        }
        m();
    }

    @Override // com.mob.commons.a.c
    public void c() {
        a.a();
    }
}
