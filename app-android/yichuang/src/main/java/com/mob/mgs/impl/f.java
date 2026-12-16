package com.mob.mgs.impl;

import android.text.TextUtils;
import com.mob.tools.network.NetCommunicator;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class f {
    private static volatile f a;
    private volatile String c;
    private volatile boolean e;

    /* renamed from: f, reason: collision with root package name */
    private volatile String f282f;
    private volatile boolean b = false;
    private byte[] d = new byte[0];

    private f() {
    }

    public void b() {
        if (!this.b) {
            new h() { // from class: com.mob.mgs.impl.f.1
                @Override // com.mob.tools.utils.j
                public void a() {
                    e.a().a("MgsGlobal init: start");
                    f.this.f();
                    f.this.b = true;
                    e.a().a("MgsGlobal init: done");
                }
            }.start();
        } else {
            e.a().a("MgsGlobal already initialized");
        }
    }

    public String c() {
        if (TextUtils.isEmpty(this.c)) {
            e.a().b("WARNING: getDuidQuick got null!");
        }
        return this.c;
    }

    public boolean d() {
        return this.e;
    }

    public String e() {
        return this.f282f;
    }

    public String f() {
        HashMap<String, Object> b;
        if (TextUtils.isEmpty(this.c)) {
            synchronized (this.d) {
                if (TextUtils.isEmpty(this.c) && (b = com.mob.commons.e.b(null)) != null) {
                    this.c = (String) b.get(NetCommunicator.KEY_DUID);
                    this.e = ((Boolean) b.get(NetCommunicator.KEY_IS_MODIFIED)).booleanValue();
                    this.f282f = (String) b.get(NetCommunicator.KEY_DUID_PREVIOUS);
                    e.a().a("MC Global -> duid: " + this.c + ", duidPre: " + this.f282f + ", isModified: " + this.e);
                }
            }
        }
        return this.c;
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
}
