package com.mob.apc.a;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import com.mob.MobACService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    private MobACService a;
    private volatile boolean b = false;
    private final d c = new d() { // from class: com.mob.apc.a.a.1
        @Override // com.mob.apc.a.d
        public e a(e eVar) {
            com.mob.apc.a aVar;
            f.a().b("APC msg received. msg: " + eVar, new Object[0]);
            if (a.this.b) {
                f.a().b("inited: " + com.mob.apc.b.a, new Object[0]);
                if (!com.mob.apc.b.a) {
                    a.this.b = false;
                    if (eVar != null && (aVar = eVar.a) != null) {
                        Bundle bundle = new Bundle();
                        int i = aVar.a;
                        if (i == 1001) {
                            bundle.putInt("acsActType", 1);
                        } else if (i == 9004) {
                            bundle.putInt("acsActType", 2);
                        }
                        bundle.putString("pkg", eVar.c);
                        c.a().a(bundle);
                    }
                }
            }
            return c.a().a(eVar);
        }
    };

    public a(MobACService mobACService) {
        this.a = mobACService;
    }

    public void b() {
        this.b = false;
    }

    public boolean b(Intent intent) {
        return this.a.a(intent);
    }

    public void a() {
        try {
            this.b = true;
            com.mob.apc.b.a(this.a.getApplicationContext());
        } catch (Throwable th) {
            f.a().a(th);
        }
    }

    public int a(Intent intent, int i, int i2) {
        return this.a.a(intent, i, i2);
    }

    public IBinder a(Intent intent) {
        return this.c;
    }
}
