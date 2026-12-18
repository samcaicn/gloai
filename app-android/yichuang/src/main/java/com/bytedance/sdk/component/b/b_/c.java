package com.bytedance.sdk.component.b.b_;

import android.text.TextUtils;
import com.bytedance.sdk.component.a.b.aa;
import com.bytedance.sdk.component.a.b.e;
import com.bytedance.sdk.component.a.b.f;
import com.bytedance.sdk.component.a.b.r;
import com.bytedance.sdk.component.a.b.u;
import com.bytedance.sdk.component.a.b.v;
import com.bytedance.sdk.component.a.b.y;
import com.bytedance.sdk.component.a.b.z;
import com.bytedance.sdk.component.b.d.d;
import java.io.IOException;
import java.util.HashMap;

/* compiled from: PostExecutor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c extends b {
    z a;

    public c(v vVar) {
        super(vVar);
        this.a = null;
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "{}";
        }
        this.a = z.a(u.a("application/json; charset=utf-8"), str);
    }

    public void a(String str, byte[] bArr) {
        this.a = z.a(u.a(str), bArr);
    }

    public void a(final com.bytedance.sdk.component.b.a_.a aVar) {
        y.a aVar2 = new y.a();
        if (TextUtils.isEmpty(this.f)) {
            aVar.onFailure(this, new IOException("Url is Empty"));
            return;
        }
        try {
            aVar2.a(this.f);
            if (this.a == null) {
                if (aVar != null) {
                    aVar.onFailure(this, new IOException("RequestBody is null, content type is not support!!"));
                }
            } else {
                a(aVar2);
                aVar2.a((Object) b());
                this.c.a(aVar2.a(this.a).b()).a(new f() { // from class: com.bytedance.sdk.component.b.b_.c.1
                    @Override // com.bytedance.sdk.component.a.b.f
                    public void a(e eVar, IOException iOException) {
                        com.bytedance.sdk.component.b.a_.a aVar3 = aVar;
                        if (aVar3 != null) {
                            aVar3.onFailure(c.this, iOException);
                        }
                    }

                    @Override // com.bytedance.sdk.component.a.b.f
                    public void a(e eVar, aa aaVar) throws IOException {
                        if (aVar != null) {
                            HashMap hashMap = new HashMap();
                            if (aaVar != null) {
                                r g = aaVar.g();
                                if (g != null) {
                                    for (int i = 0; i < g.a(); i++) {
                                        hashMap.put(g.a(i), g.b(i));
                                    }
                                }
                                aVar.onResponse(c.this, new com.bytedance.sdk.component.b.b(aaVar.d(), aaVar.c(), aaVar.e(), hashMap, aaVar.h().d(), aaVar.m(), aaVar.n()));
                            }
                        }
                    }
                });
            }
        } catch (IllegalArgumentException unused) {
            aVar.onFailure(this, new IOException("Url is not a valid HTTP or HTTPS URL"));
        }
    }

    public com.bytedance.sdk.component.b.b a() {
        y.a aVar = new y.a();
        if (TextUtils.isEmpty(this.f)) {
            d.a("PostExecutor", "execute: Url is Empty");
            return null;
        }
        try {
            aVar.a(this.f);
            if (this.a == null) {
                d.a("PostExecutor", "RequestBody is null, content type is not support!!");
                return null;
            }
            a(aVar);
            aVar.a((Object) b());
            try {
                aa a = this.c.a(aVar.a(this.a).b()).a();
                if (a != null) {
                    HashMap hashMap = new HashMap();
                    r g = a.g();
                    if (g != null) {
                        for (int i = 0; i < g.a(); i++) {
                            hashMap.put(g.a(i), g.b(i));
                        }
                        return new com.bytedance.sdk.component.b.b(a.d(), a.c(), a.e(), hashMap, a.h().d(), a.m(), a.n());
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            return null;
        } catch (IllegalArgumentException unused) {
            d.a("PostExecutor", "execute: Url is not a valid HTTP or HTTPS URL");
            return null;
        }
    }
}
