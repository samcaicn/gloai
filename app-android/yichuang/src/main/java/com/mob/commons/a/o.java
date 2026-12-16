package com.mob.commons.a;

import android.text.TextUtils;
import com.mob.commons.ab;
import com.mob.commons.v;
import com.mob.tools.MobLog;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class o extends c {
    private volatile long c;
    private volatile AtomicInteger d;

    public o() {
        super(com.mob.commons.l.a("002?hi(i"), 0L, com.mob.commons.l.a("004.hiNiThkfl"), 300L, c.a(com.mob.commons.l.a("002?hi(i"), (Long) 0L));
        this.c = 0L;
        this.d = new AtomicInteger(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        this.c = System.currentTimeMillis();
        v.a(new com.mob.tools.utils.e<ArrayList<HashMap<String, Object>>>() { // from class: com.mob.commons.a.o.2
            @Override // com.mob.tools.utils.e
            public void a(ArrayList<HashMap<String, Object>> arrayList) {
                if (arrayList != null) {
                    try {
                        if (arrayList.isEmpty()) {
                            return;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<HashMap<String, Object>> it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object obj = it.next().get(com.mob.commons.l.a("005Xhlgngngghn"));
                            if (obj != null) {
                                arrayList2.add(String.valueOf(obj));
                            }
                        }
                        Collections.sort(arrayList2);
                        String MD5 = Data.MD5(TextUtils.join("", arrayList2));
                        ab a = ab.a();
                        String str = ab.j;
                        String b = a.b(str, (String) null);
                        long currentTimeMillis = System.currentTimeMillis();
                        ab a2 = ab.a();
                        String str2 = ab.k;
                        long b2 = a2.b(str2, 0L);
                        long intValue = ((Integer) o.this.a(com.mob.commons.l.a("005-hi=iTgl*fl"), (String) 7200)).intValue() * 1000;
                        if (b == null || !b.equals(MD5) || currentTimeMillis - intValue >= b2) {
                            o.this.a(0L, "WLMT", (Object) arrayList, true);
                            ab.a().a(str, MD5);
                            ab.a().a(str2, currentTimeMillis);
                        }
                    } catch (Throwable th) {
                        MobLog.getInstance().w(th);
                    }
                }
            }
        });
    }

    @Override // com.mob.commons.a.c
    public void a() {
        Object obj = this.b;
        if (obj != null && (obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
            this.d.set(0);
        }
        m();
    }

    @Override // com.mob.commons.a.c
    public void c() {
        com.mob.tools.utils.k.a().a(getClass().getName(), new k.a() { // from class: com.mob.commons.a.o.1
            @Override // com.mob.tools.utils.k.a
            public void a() {
                if (o.this.e()) {
                    try {
                        long currentTimeMillis = System.currentTimeMillis() - o.this.c;
                        long intValue = ((Integer) com.mob.commons.b.a("wsct", 300)).intValue() * 1000;
                        if (currentTimeMillis >= intValue) {
                            o.this.m();
                        } else if (o.this.d.get() == 0) {
                            o.this.d.getAndSet(1);
                            o oVar = new o();
                            oVar.a(Boolean.TRUE).a(true);
                            d.a().a(oVar, (intValue - currentTimeMillis) / 1000, 0);
                        }
                    } catch (Throwable th) {
                        MobLog.getInstance().d(th);
                    }
                }
            }
        });
    }
}
