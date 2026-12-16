package com.mob.commons.a;

import com.mob.commons.ab;
import com.mob.commons.s;
import com.mob.tools.MobLog;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class g extends c {
    private static com.mob.commons.k c;
    private static final String d = s.a("014MehXf ecdhHdci0diddWfYdhVg[dkej");

    public g() {
        super(s.a("002Yffdi"), 0L, s.a("005<ffdiej1dj"), 30L, 0L);
    }

    private void b(long j) {
        if (com.mob.commons.l.a().b()) {
            return;
        }
        g gVar = new g();
        gVar.a(true).b(false).a(new Long[]{3L, Long.valueOf(j)});
        d.a().a(gVar, l(), 0);
    }

    private void m() {
        try {
            HashMap hashMap = (HashMap) ab.a().c(d, null);
            if (hashMap == null || hashMap.isEmpty()) {
                return;
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                long longValue = ((Long) entry.getKey()).longValue();
                long longValue2 = ((Long) entry.getValue()).longValue();
                HashMap<String, Object> hashMap2 = new HashMap<>();
                hashMap2.put(s.a("005Qdg%eiYdiBg"), Long.valueOf(longValue2));
                hashMap2.put(s.a("008<djdg eiEdidf=f0fi"), Long.valueOf(longValue2 - longValue));
                a("BKIOMT", hashMap2);
            }
            ab.a().b(d);
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
        }
    }

    private static synchronized boolean n() {
        synchronized (g.class) {
            if (c != null) {
                return false;
            }
            c = new com.mob.commons.k() { // from class: com.mob.commons.a.g.1
                private volatile long a = 0;

                @Override // com.mob.commons.k
                public void a(boolean z, boolean z2, long j) {
                    if (z2) {
                        this.a = System.currentTimeMillis();
                        c gVar = new g();
                        gVar.a(new Long[]{0L, Long.valueOf(this.a), Long.valueOf(System.currentTimeMillis())}).b(false).a(true);
                        d.a().a(gVar, 0L, 1);
                    }
                    if (!z) {
                        if (j > 0) {
                            c gVar2 = new g();
                            gVar2.a(new Long[]{2L, Long.valueOf(this.a), Long.valueOf(System.currentTimeMillis())}).b(false).a(true);
                            d.a().a(gVar2, 0L, 1);
                            return;
                        }
                        return;
                    }
                    if (z2) {
                        return;
                    }
                    this.a = System.currentTimeMillis();
                    c gVar3 = new g();
                    gVar3.a(new Long[]{1L, Long.valueOf(this.a), Long.valueOf(System.currentTimeMillis())}).b(false).a(true);
                    d.a().a(gVar3, 0L, 0);
                }
            };
            com.mob.commons.l.a().a(c);
            return true;
        }
    }

    @Override // com.mob.commons.a.c
    public void a() {
        long longValue;
        if (g()) {
            return;
        }
        Long[] lArr = (Long[]) this.b;
        long longValue2 = lArr[0].longValue();
        long longValue3 = lArr[1].longValue();
        if (longValue2 == 3 && lArr.length < 3) {
            longValue = System.currentTimeMillis();
        } else {
            longValue = lArr[2].longValue();
        }
        if (longValue2 == 0) {
            m();
            a(longValue3, longValue);
            b(longValue3);
        } else if (longValue2 == 1 || longValue2 == 3) {
            a(longValue3, longValue);
            b(longValue3);
        } else if (longValue2 == 2) {
            a(longValue3, longValue);
            m();
        }
    }

    @Override // com.mob.commons.a.c
    public void c() {
        n();
    }

    private void a(long j, long j2) {
        try {
            ab a = ab.a();
            String str = d;
            HashMap hashMap = (HashMap) a.c(str, null);
            if (hashMap == null) {
                hashMap = new HashMap();
            }
            hashMap.put(Long.valueOf(j), Long.valueOf(j2));
            ab.a().b(str, hashMap);
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
        }
    }
}
