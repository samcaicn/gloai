package com.bytedance.bdinstall.k_;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.constant.MagicNumber;
import com.bytedance.applog.server.Api;
import com.bytedance.bdinstall.au;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: Cache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class d implements i {
    private d a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Cache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a<L> {
        L a(L l, L l2, d dVar);

        void a(L l);

        boolean a(L l, L l2);

        L b();

        boolean b(L l);
    }

    @Override // com.bytedance.bdinstall.k_.i
    public abstract String a(String str);

    @Override // com.bytedance.bdinstall.k_.i
    public abstract void a(String str, String str2);

    public abstract void a(String str, String[] strArr);

    public abstract String[] b(String str);

    private d a() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(d dVar) {
        this.a = dVar;
    }

    public String b(String str, String str2) {
        return (String) ZeusTransformUtils.preCheckCast(a(str, str2, new a<String>() { // from class: com.bytedance.bdinstall.k_.d.1
            @Override // com.bytedance.bdinstall.k_.d.a
            public /* synthetic */ String a(String str3, String str4, d dVar) {
                return a2((String) ZeusTransformUtils.preCheckCast(str3, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(str4, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), dVar);
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            public /* synthetic */ void a(String str3) {
                b2((String) ZeusTransformUtils.preCheckCast(str3, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            public /* synthetic */ boolean a(String str3, String str4) {
                return a2((String) ZeusTransformUtils.preCheckCast(str3, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(str4, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            public /* synthetic */ boolean b(String str3) {
                return a2((String) ZeusTransformUtils.preCheckCast(str3, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() {
                return d.this.a(Api.KEY_OPEN_UDID);
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public boolean a2(String str3) {
                return au.a(str3);
            }

            /* renamed from: b, reason: avoid collision after fix types in other method */
            public void b2(String str3) {
                d.this.a(Api.KEY_OPEN_UDID, str3);
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public String a2(String str3, String str4, d dVar) {
                return dVar == null ? str3 : dVar.b(str3, str4);
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public boolean a2(String str3, String str4) {
                return au.a(str3, str4);
            }
        }), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String c(String str, String str2) {
        return (String) ZeusTransformUtils.preCheckCast(a(str, str2, new a<String>() { // from class: com.bytedance.bdinstall.k_.d.2
            @Override // com.bytedance.bdinstall.k_.d.a
            public /* synthetic */ String a(String str3, String str4, d dVar) {
                return a2((String) ZeusTransformUtils.preCheckCast(str3, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(str4, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), dVar);
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            public /* synthetic */ void a(String str3) {
                b2((String) ZeusTransformUtils.preCheckCast(str3, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            public /* synthetic */ boolean a(String str3, String str4) {
                return a2((String) ZeusTransformUtils.preCheckCast(str3, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(str4, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            public /* synthetic */ boolean b(String str3) {
                return a2((String) ZeusTransformUtils.preCheckCast(str3, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() {
                return d.this.a(Api.KEY_C_UDID);
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public boolean a2(String str3) {
                return au.a(str3);
            }

            /* renamed from: b, reason: avoid collision after fix types in other method */
            public void b2(String str3) {
                d.this.a(Api.KEY_C_UDID, str3);
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public String a2(String str3, String str4, d dVar) {
                return dVar == null ? str3 : dVar.c(str3, str4);
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public boolean a2(String str3, String str4) {
                return au.a(str3, str4);
            }
        }), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String d(String str, String str2) {
        return (String) ZeusTransformUtils.preCheckCast(a(str, str2, new a<String>() { // from class: com.bytedance.bdinstall.k_.d.3
            @Override // com.bytedance.bdinstall.k_.d.a
            public /* synthetic */ String a(String str3, String str4, d dVar) {
                return a2((String) ZeusTransformUtils.preCheckCast(str3, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(str4, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), dVar);
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            public /* synthetic */ void a(String str3) {
                b2((String) ZeusTransformUtils.preCheckCast(str3, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            public /* synthetic */ boolean a(String str3, String str4) {
                return a2((String) ZeusTransformUtils.preCheckCast(str3, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(str4, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            public /* synthetic */ boolean b(String str3) {
                return a2((String) ZeusTransformUtils.preCheckCast(str3, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() {
                return d.this.a("serial_number");
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public boolean a2(String str3) {
                return (TextUtils.isEmpty(str3) || TextUtils.equals(str3, MagicNumber.UNKNOWN)) ? false : true;
            }

            /* renamed from: b, reason: avoid collision after fix types in other method */
            public void b2(String str3) {
                d.this.a("serial_number", str3);
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public String a2(String str3, String str4, d dVar) {
                return dVar == null ? str3 : dVar.d(str3, str4);
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public boolean a2(String str3, String str4) {
                return au.a(str3, str4);
            }
        }), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String[] a(String[] strArr, String[] strArr2) {
        return (String[]) a(strArr, strArr2, new a<String[]>() { // from class: com.bytedance.bdinstall.k_.d.4
            @Override // com.bytedance.bdinstall.k_.d.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String[] b() {
                return d.this.b("sim_serial_number");
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public boolean b(String[] strArr3) {
                return strArr3 != null && strArr3.length > 0;
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            /* renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void a(String[] strArr3) {
                d.this.a("sim_serial_number", strArr3);
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            public String[] a(String[] strArr3, String[] strArr4, d dVar) {
                return dVar == null ? strArr3 : dVar.a(strArr3, strArr4);
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            public boolean a(String[] strArr3, String[] strArr4) {
                if (strArr3 == strArr4) {
                    return true;
                }
                if (strArr3 == null || strArr4 == null || strArr3.length != strArr4.length) {
                    return false;
                }
                for (String str : strArr3) {
                    boolean z = false;
                    for (String str2 : strArr4) {
                        z = au.a(str2, str) || z;
                    }
                    if (!z) {
                        return false;
                    }
                }
                return true;
            }
        });
    }

    public String e(String str, String str2) {
        return (String) ZeusTransformUtils.preCheckCast(a(str, str2, new a<String>() { // from class: com.bytedance.bdinstall.k_.d.5
            @Override // com.bytedance.bdinstall.k_.d.a
            public /* synthetic */ String a(String str3, String str4, d dVar) {
                return a2((String) ZeusTransformUtils.preCheckCast(str3, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(str4, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), dVar);
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            public /* synthetic */ void a(String str3) {
                b2((String) ZeusTransformUtils.preCheckCast(str3, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            public /* synthetic */ boolean a(String str3, String str4) {
                return a2((String) ZeusTransformUtils.preCheckCast(str3, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(str4, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            public /* synthetic */ boolean b(String str3) {
                return a2((String) ZeusTransformUtils.preCheckCast(str3, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() {
                return d.this.a("udid");
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public boolean a2(String str3) {
                return au.a(str3);
            }

            /* renamed from: b, reason: avoid collision after fix types in other method */
            public void b2(String str3) {
                d.this.a("udid", str3);
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public String a2(String str3, String str4, d dVar) {
                return dVar == null ? str3 : dVar.e(str3, str4);
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public boolean a2(String str3, String str4) {
                return au.a(str3, str4);
            }
        }), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.bdinstall.k_.i
    public String f(String str, String str2) {
        return (String) ZeusTransformUtils.preCheckCast(a(str, str2, new a<String>() { // from class: com.bytedance.bdinstall.k_.d.6
            @Override // com.bytedance.bdinstall.k_.d.a
            public /* synthetic */ String a(String str3, String str4, d dVar) {
                return a2((String) ZeusTransformUtils.preCheckCast(str3, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(str4, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), dVar);
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            public /* synthetic */ void a(String str3) {
                b2((String) ZeusTransformUtils.preCheckCast(str3, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            public /* synthetic */ boolean a(String str3, String str4) {
                return a2((String) ZeusTransformUtils.preCheckCast(str3, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(str4, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            public /* synthetic */ boolean b(String str3) {
                return a2((String) ZeusTransformUtils.preCheckCast(str3, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.k_.d.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() {
                return d.this.a(Api.KEY_DEVICE_ID);
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public boolean a2(String str3) {
                return !TextUtils.isEmpty(str3);
            }

            /* renamed from: b, reason: avoid collision after fix types in other method */
            public void b2(String str3) {
                d.this.a(Api.KEY_DEVICE_ID, str3);
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public String a2(String str3, String str4, d dVar) {
                return dVar == null ? str3 : dVar.f(str3, str4);
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public boolean a2(String str3, String str4) {
                return au.a(str3, str4);
            }
        }), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> T a(T t, T t2, a<T> aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            throw new IllegalArgumentException("agent == null");
        }
        d a2 = a();
        Object b = aVar2.b();
        boolean b2 = aVar2.b(t);
        boolean b3 = aVar2.b(b);
        if (!b2 && b3) {
            t = b;
        }
        if (a2 != null) {
            T t3 = (T) aVar2.a(t, t2, a2);
            if (!aVar2.a(t3, b)) {
                aVar2.a(t3);
            }
            return t3;
        }
        boolean z = false;
        if (b2 || b3) {
            t2 = t;
        } else {
            z = true;
        }
        if ((z && aVar2.b(t2)) || (b2 && !aVar2.a(t2, b))) {
            aVar2.a(t2);
        }
        return t2;
    }

    public void a(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        d a2 = a();
        if (a2 != null) {
            a2.a(list2);
        }
    }
}
