package com.bytedance.bdinstall;

import android.accounts.Account;
import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.an;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OpInstallServiceImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ao implements an.a, com.bytedance.bdinstall.j.b {
    private ah a;
    private com.bytedance.bdinstall.b.b b;
    private w c;

    @Override // com.bytedance.bdinstall.j.b
    public void a() {
    }

    @Override // com.bytedance.bdinstall.j.b
    public void a(Account account) {
    }

    @Override // com.bytedance.bdinstall.j.b
    public void a(Context context, r rVar, long j, am amVar) {
    }

    @Override // com.bytedance.bdinstall.j.b
    public void a(Context context, Map<String, Object> map) {
    }

    @Override // com.bytedance.bdinstall.j.b
    public void a(Context context, Map<String, String> map, boolean z, boolean z2) {
    }

    @Override // com.bytedance.bdinstall.j.b
    public void a(r rVar) {
    }

    @Override // com.bytedance.bdinstall.j.b
    public boolean a(JSONObject jSONObject) {
        return false;
    }

    @Override // com.bytedance.bdinstall.j.b
    public void b(r rVar) {
    }

    @Override // com.bytedance.bdinstall.j.b
    public boolean d() {
        return false;
    }

    @Override // com.bytedance.bdinstall.j.b
    public JSONObject e() {
        return null;
    }

    @Override // com.bytedance.bdinstall.j.b
    public boolean f() {
        return false;
    }

    @Override // com.bytedance.bdinstall.j.b
    public r g() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ao(w wVar) {
        this.c = (w) ZeusTransformUtils.wrapperContextForParams(wVar, w.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        q.a("OTHER PROCESS IMPL");
    }

    public void a(com.bytedance.bdinstall.b.b bVar) {
        this.b = bVar;
    }

    @Override // com.bytedance.bdinstall.j.b
    public void a(ai aiVar, r rVar) {
        an anVar = new an((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aiVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        anVar.a(aiVar);
        anVar.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aiVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this);
        l.a(aiVar);
        com.bytedance.bdinstall.j.e.a(o.class, new m(aiVar), String.valueOf(aiVar.a()));
    }

    @Override // com.bytedance.bdinstall.j.b
    public void a(ah ahVar) {
        this.a = ahVar;
    }

    @Override // com.bytedance.bdinstall.j.b
    public ah b() {
        ah ahVar = this.a;
        if (ahVar == null) {
            return null;
        }
        return ahVar.clone();
    }

    @Override // com.bytedance.bdinstall.j.b
    public String c() {
        ah ahVar = this.a;
        if (ahVar == null) {
            return null;
        }
        return ahVar.d();
    }

    @Override // com.bytedance.bdinstall.an.a
    public void a(ah ahVar, String str) {
        q.a("install info changed : " + ahVar);
        this.c.a(ahVar);
        com.bytedance.bdinstall.b.b bVar = this.b;
        if (bVar != null) {
            bVar.b(new com.bytedance.bdinstall.b.a.b(ahVar));
        }
    }
}
