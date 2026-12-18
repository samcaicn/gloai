package com.mob.commons.a_;

import com.mob.commons.ab;
import com.mob.tools.MobLog;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a extends c {
    private static volatile long c;
    private static volatile HashMap<Long, Long> d;

    public a() {
        super(com.mob.commons.l.a("002fk"), 0L, com.mob.commons.l.a("005fkEgl:fl"), 900L, 0L);
        if (d == null) {
            c = System.currentTimeMillis();
            d = ab.a().f();
        }
    }

    private void m() {
        try {
            HashMap<String, Object> hashMap = new HashMap<>();
            for (Map.Entry<Long, Long> entry : d.entrySet()) {
                if (entry != null) {
                    hashMap.put(com.mob.commons.l.a("008if!fiGgej2hf1k"), entry.getKey());
                    hashMap.put(com.mob.commons.l.a("008!fefiflZfk]fkfmLg"), entry.getValue());
                }
            }
            a("ARSTAMT", hashMap);
            ab.a().a(ab.f252f, System.currentTimeMillis());
            if (d != null) {
                d.clear();
            }
            ab.a().a((HashMap<Long, Long>) null);
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
        }
    }

    @Override // com.mob.commons.a_.c
    public void a() {
        if (d == null) {
            d = new HashMap<>();
        }
        for (Map.Entry<Long, Long> entry : d.entrySet()) {
            if (entry != null && entry.getKey().longValue() != c) {
                m();
            }
        }
        long currentTimeMillis = System.currentTimeMillis() - c;
        d.put(Long.valueOf(c), Long.valueOf(currentTimeMillis));
        ab.a().a(d);
        long b = ab.a().b(ab.f252f, 0L);
        long l = l() * 1000;
        if (currentTimeMillis < l || System.currentTimeMillis() - b <= l) {
            return;
        }
        m();
    }

    @Override // com.mob.commons.a_.c
    public void b() {
        long longValue = ((Long) a(d(), (String) 0L)).longValue();
        if (longValue <= 0 || longValue >= 604800) {
            return;
        }
        a(longValue);
    }
}
