package com.bytedance.sdk.component.b.b_;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.a.b.aa;
import com.bytedance.sdk.component.a.b.d;
import com.bytedance.sdk.component.a.b.e;
import com.bytedance.sdk.component.a.b.f;
import com.bytedance.sdk.component.a.b.r;
import com.bytedance.sdk.component.a.b.s;
import com.bytedance.sdk.component.a.b.v;
import com.bytedance.sdk.component.a.b.y;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: GetExecutor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends b {
    public static final d a = new d.a().a().c();
    public static final d b = new d.a().c();
    private d g;
    private Map<String, String> h;

    public a(v vVar) {
        super(vVar);
        this.g = a;
        this.h = new HashMap();
    }

    public void a(String str, String str2) {
        if (str == null) {
            com.bytedance.sdk.component.b.d.d.a("GetExecutor", "name cannot be null !!!");
        } else {
            this.h.put(str, str2);
        }
    }

    public void a(final com.bytedance.sdk.component.b.a_.a aVar) {
        y.a aVar2 = new y.a();
        s.a aVar3 = new s.a();
        try {
            Uri parse = Uri.parse(this.f);
            aVar3.a(parse.getScheme());
            aVar3.d(parse.getHost());
            String encodedPath = parse.getEncodedPath();
            if (!TextUtils.isEmpty(encodedPath)) {
                if (encodedPath.startsWith("/")) {
                    encodedPath = encodedPath.substring(1);
                }
                aVar3.e(encodedPath);
            }
            Set<String> queryParameterNames = parse.getQueryParameterNames();
            if (queryParameterNames != null && queryParameterNames.size() > 0) {
                Iterator<String> it = queryParameterNames.iterator();
                while (it.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.h.put(str, parse.getQueryParameter(str));
                }
            }
            Iterator<Map.Entry<String, String>> it2 = this.h.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                aVar3.a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            a(aVar2);
            aVar2.a(this.g);
            aVar2.a((Object) b());
            this.c.a(aVar2.a(aVar3.c()).a().b()).a(new f() { // from class: com.bytedance.sdk.component.b.b_.a.1
                @Override // com.bytedance.sdk.component.a.b.f
                public void a(e eVar, IOException iOException) {
                    com.bytedance.sdk.component.b.a_.a aVar4 = aVar;
                    if (aVar4 != null) {
                        aVar4.onFailure(a.this, iOException);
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
                            aVar.onResponse(a.this, new com.bytedance.sdk.component.b.b(aaVar.d(), aaVar.c(), aaVar.e(), hashMap, aaVar.h().d(), aaVar.m(), aaVar.n()));
                        }
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
            aVar.onFailure(this, new IOException("Url is not a valid HTTP or HTTPS URL"));
        }
    }

    public com.bytedance.sdk.component.b.b a() {
        y.a aVar = new y.a();
        s.a aVar2 = new s.a();
        try {
            Uri parse = Uri.parse(this.f);
            aVar2.a(parse.getScheme());
            aVar2.d(parse.getHost());
            String encodedPath = parse.getEncodedPath();
            if (!TextUtils.isEmpty(encodedPath)) {
                if (encodedPath.startsWith("/")) {
                    encodedPath = encodedPath.substring(1);
                }
                aVar2.e(encodedPath);
            }
            Set<String> queryParameterNames = parse.getQueryParameterNames();
            if (queryParameterNames != null && queryParameterNames.size() > 0) {
                Iterator<String> it = queryParameterNames.iterator();
                while (it.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.h.put(str, parse.getQueryParameter(str));
                }
            }
            Iterator<Map.Entry<String, String>> it2 = this.h.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                aVar2.a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            a(aVar);
            aVar.a(this.g);
            aVar.a((Object) b());
            try {
                aa a2 = this.c.a(aVar.a(aVar2.c()).a().b()).a();
                if (a2 != null) {
                    HashMap hashMap = new HashMap();
                    r g = a2.g();
                    if (g != null) {
                        for (int i = 0; i < g.a(); i++) {
                            hashMap.put(g.a(i), g.b(i));
                        }
                    }
                    return new com.bytedance.sdk.component.b.b(a2.d(), a2.c(), a2.e(), hashMap, a2.h().d(), a2.m(), a2.n());
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
