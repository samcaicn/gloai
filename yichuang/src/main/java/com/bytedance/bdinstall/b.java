package com.bytedance.bdinstall;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AbsEnv.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class b implements Cloneable {
    private boolean a;
    private ak b;
    private boolean c;
    private boolean d;
    private final com.bytedance.bdinstall.l_.r<SharedPreferences> e = new com.bytedance.bdinstall.l_.r<SharedPreferences>() { // from class: com.bytedance.bdinstall.b_.1
        @Override // com.bytedance.bdinstall.l_.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SharedPreferences create(Object... objArr) {
            String a = com.bytedance.bdinstall.l_.j.a(b.this);
            if (TextUtils.equals(a, "ug_install_settings_pref")) {
                return com.bytedance.bdinstall.l_.j.a((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            return ((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSharedPreferences(a, 0);
        }
    };
    private final com.bytedance.bdinstall.l_.k<SharedPreferences> f = new com.bytedance.bdinstall.l_.k<SharedPreferences>() { // from class: com.bytedance.bdinstall.b_.2
        @Override // com.bytedance.bdinstall.l_.k
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SharedPreferences b(String str, Object... objArr) {
            String a = com.bytedance.bdinstall.l_.j.a(b.this, str);
            if (TextUtils.equals(a, "ug_install_settings_pref_" + str)) {
                return com.bytedance.bdinstall.l_.j.a((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
            }
            return ((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSharedPreferences(a, 0);
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(ak akVar, boolean z, boolean z2, boolean z3) {
        this.b = akVar;
        this.c = z;
        this.d = z2;
        this.a = z3;
    }

    public ak a() {
        return this.b;
    }

    public boolean b() {
        return this.c;
    }

    public boolean c() {
        return this.d;
    }

    public boolean d() {
        return this.a;
    }

    public String toString() {
        return "AbsEnv{isChildMode=" + this.a + ", config=" + this.b + ", isI18n=" + this.c + ", isBoe=" + this.d + '}';
    }

    public SharedPreferences a(ai aiVar) {
        return aiVar.o() ? a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aiVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) : a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aiVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), String.valueOf(aiVar.a()));
    }

    public SharedPreferences a(Context context) {
        return (SharedPreferences) ZeusTransformUtils.preCheckCast(this.e.get((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), SharedPreferences.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public SharedPreferences a(Context context, String str) {
        return (SharedPreferences) ZeusTransformUtils.preCheckCast(this.f.c(str, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), SharedPreferences.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return ZeusTransformUtils.instanceOf(obj, b.class) && this.b.equals(((b) ZeusTransformUtils.preCheckCast(obj, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b) && this.d == ((b) ZeusTransformUtils.preCheckCast(obj, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d && this.c == ((b) ZeusTransformUtils.preCheckCast(obj, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c && this.a == ((b) ZeusTransformUtils.preCheckCast(obj, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d();
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
