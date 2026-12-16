package com.bytedance.bdinstall.k;

import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.bdinstall.au;
import com.bytedance.bdinstall.l.p;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.UUID;

/* compiled from: AbsDeviceParamsProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a implements com.bytedance.bdinstall.j.a {
    protected final Context a;
    protected final k b;
    protected d c;
    protected b d;
    protected String e;
    protected String f;
    protected final String g;
    private volatile String h;

    private String b(boolean z) {
        return z ? "_local" : "";
    }

    public void a(k kVar, d dVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Context context, k kVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.g = b(kVar.c());
        Context wrapperContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = wrapperContext;
        this.b = kVar;
        this.c = new j(wrapperContext, kVar.b(), kVar.h());
        if (!com.bytedance.bdinstall.migrate.a.b(context2, kVar.h())) {
            b bVar = new b(context2, kVar.f(), kVar.h());
            this.d = bVar;
            this.c.a(bVar);
            b bVar2 = this.d;
            if ((!p.E() || !p.a(context2)) && kVar.g()) {
                a(kVar, bVar2);
            }
        }
        a(kVar.e());
    }

    @Override // com.bytedance.bdinstall.j.a
    public String a(boolean z) {
        if (!TextUtils.isEmpty(this.e)) {
            return this.e;
        }
        String a = com.bytedance.bdinstall.l.g.a(this.a);
        SharedPreferences a2 = com.bytedance.bdinstall.l.j.a(this.a, this.b.h());
        String string = a2.getString(Api.KEY_OPEN_UDID, null);
        try {
            if (!au.a(a) || "9774d56d682e549c".equals(a)) {
                if (!au.a(string)) {
                    string = new BigInteger(80, new SecureRandom()).toString(16);
                    if (string.charAt(0) == '-') {
                        string = string.substring(1);
                    }
                    int length = 13 - string.length();
                    if (length > 0) {
                        StringBuilder sb = new StringBuilder();
                        while (length > 0) {
                            sb.append('F');
                            length--;
                        }
                        sb.append(string);
                        a = sb.toString();
                    }
                }
                a = string;
            }
        } catch (Exception unused) {
        }
        SharedPreferences.Editor edit = a2.edit();
        edit.putString(Api.KEY_OPEN_UDID, a);
        edit.apply();
        if (!TextUtils.isEmpty(a)) {
            a = a + this.g;
        }
        if (!TextUtils.isEmpty(a)) {
            this.e = a;
        }
        return a;
    }

    @Override // com.bytedance.bdinstall.j.a
    public String a() {
        if (!TextUtils.isEmpty(this.f)) {
            return this.f;
        }
        try {
            SharedPreferences a = com.bytedance.bdinstall.l.j.a(this.a, this.b.h());
            String string = a.getString(Api.KEY_C_UDID, null);
            if (!au.a(string)) {
                string = UUID.randomUUID().toString();
                SharedPreferences.Editor edit = a.edit();
                edit.putString(Api.KEY_C_UDID, string);
                edit.apply();
            }
            if (!TextUtils.isEmpty(string)) {
                string = string + this.g;
            }
            this.f = string;
            return string;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override // com.bytedance.bdinstall.j.a
    public String b() {
        if (!TextUtils.isEmpty(this.h)) {
            return this.h;
        }
        this.h = this.c.f("", "");
        return this.h;
    }

    @Override // com.bytedance.bdinstall.j.a
    public void a(String str) {
        if (!au.c(str) || au.a(str, this.h)) {
            return;
        }
        this.h = this.c.f(str, this.h);
    }

    @Override // com.bytedance.bdinstall.j.a
    public void a(Account account) {
        b bVar = this.d;
        if (bVar != null) {
            bVar.a(this.b.h().b(), account);
        }
    }
}
