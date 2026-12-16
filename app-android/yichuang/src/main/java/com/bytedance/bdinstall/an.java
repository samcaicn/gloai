package com.bytedance.bdinstall;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.at;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OpInstallOptionsHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class an implements ac {
    private final Context a;
    private ai b;

    /* compiled from: OpInstallOptionsHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    interface a {
        void a(ah ahVar, String str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public an(Context context) {
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void a(ai aiVar) {
        this.b = aiVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        ai aiVar = this.b;
        if (aiVar == null) {
            return;
        }
        BDInstall.getInstance(String.valueOf(aiVar.a())).a(true, (ac) this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Context context, a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.b == null) {
            return;
        }
        at.a(context2).a(this.b.b(), "install_info", new at.a(this, aVar2) { // from class: com.bytedance.bdinstall.an.1
            final /* synthetic */ a a;
            final /* synthetic */ an b;

            {
                a aVar3 = (a) ZeusTransformUtils.wrapperContextForParams(aVar2, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = this;
                this.a = aVar3;
            }

            @Override // com.bytedance.bdinstall.at.a
            public void a(String str, String str2) {
                q.a("install_info onUpdate " + str);
                ah f = ah.f(str);
                if (f == null || TextUtils.isEmpty(f.d()) || TextUtils.isEmpty(f.a())) {
                    q.a("install_info onUpdate invalid value " + f);
                    return;
                }
                a aVar3 = this.a;
                if (aVar3 != null) {
                    aVar3.a(f, str2);
                }
            }
        });
    }

    @Override // com.bytedance.bdinstall.ac
    public void installFinished(ah ahVar) {
        if (this.b == null) {
            return;
        }
        String jSONObject = ahVar.f().toString();
        if (this.b.b) {
            this.a.getSharedPreferences("ug_install_op_pref", 0).edit().putString("install_info", jSONObject).apply();
        }
        at.a(this.a).a(this.b.b(), "install_info", jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ah b() {
        try {
            return ah.f(this.a.getSharedPreferences("ug_install_op_pref", 0).getString("install_info", null));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
