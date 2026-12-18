package com.mob.mcl.a_;

import android.content.Context;
import android.os.Bundle;
import com.mob.MobSDK;
import com.mob.apc.b;
import com.mob.mcl.MobMCL;
import com.mob.mcl.c.h;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.network.StringPart;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    private static volatile a a;
    private volatile Set<String> b;
    private String c;

    private a() {
    }

    public boolean b() {
        return this.b != null && this.b.size() > 0;
    }

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a();
                }
            }
        }
        return a;
    }

    public void b(String str, com.mob.apc.a aVar) {
        if (str != null) {
            Bundle bundle = new Bundle();
            bundle.putString("data", str);
            aVar.e = bundle;
        }
    }

    public void a(Context context, b.InterfaceC0138b interfaceC0138b) {
        this.c = MobMCL.SDK_TAG;
        com.mob.apc.b.a(context);
        boolean isInMainProcess = DH.SyncMtd.isInMainProcess();
        com.mob.mcl.d.b.a().b("init apc, main p: " + isInMainProcess);
        if (isInMainProcess) {
            com.mob.apc.b.a(this.c, interfaceC0138b);
        }
    }

    public void a(final e<Void> eVar) {
        if (!h.b().j) {
            if (eVar != null) {
                eVar.a(null);
                return;
            }
            return;
        }
        final ArrayList arrayList = new ArrayList();
        boolean isInMainProcess = DH.SyncMtd.isInMainProcess();
        com.mob.mcl.d.b.a().b("qy tp svc, main p: " + isInMainProcess);
        if (!isInMainProcess) {
            arrayList.add(MobSDK.getContext().getPackageName());
        }
        com.mob.apc.b.a(new e<List<String>>() { // from class: com.mob.mcl.a_.a.1
            @Override // com.mob.tools.utils.e
            public void a(List<String> list) {
                Bundle bundle;
                arrayList.addAll(list);
                com.mob.mcl.d.b.a().b("qy : " + arrayList.toString());
                a.this.b = new LinkedHashSet();
                for (String str : arrayList) {
                    com.mob.apc.a aVar = new com.mob.apc.a();
                    aVar.a = 1;
                    try {
                        com.mob.mcl.d.b.a().b("sd apc mg : " + aVar.toString() + " to ->" + str);
                        com.mob.apc.a a2 = com.mob.apc.b.a(1, str, a.this.c, aVar, 5000L);
                        if (a2 != null && (bundle = a2.e) != null && a2.a == 1 && bundle.getBoolean("isTcpAvailable")) {
                            a.this.b.add(str);
                        }
                    } catch (Throwable th) {
                        com.mob.mcl.d.b.a().b("query tcp exp : " + th.getMessage());
                    }
                }
                com.mob.mcl.d.b.a().b("apc available pg : " + a.this.b.toString());
                e eVar2 = eVar;
                if (eVar2 != null) {
                    eVar2.a(null);
                }
            }
        });
    }

    public com.mob.apc.a a(int i, Bundle bundle, String str, int i2) {
        try {
            com.mob.apc.a aVar = new com.mob.apc.a();
            aVar.a = i;
            aVar.e = bundle;
            com.mob.mcl.d.b.a().b("apc fw mg : " + i + " " + aVar.toString() + " to ->" + str);
            return com.mob.apc.b.a(1, str, this.c, aVar, i2);
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
            return null;
        }
    }

    public String a(String str, String str2, HashMap<String, String> hashMap, StringPart stringPart, int i, NetworkHelper.NetworkTimeOut networkTimeOut) {
        com.mob.apc.a a2;
        Bundle bundle;
        if (b()) {
            ArrayList<String> arrayList = new ArrayList();
            arrayList.addAll(this.b);
            for (String str3 : arrayList) {
                com.mob.apc.a aVar = new com.mob.apc.a();
                aVar.a = 2;
                aVar.e = b.a(str, str2, hashMap, stringPart, i, networkTimeOut);
                try {
                    com.mob.mcl.d.b.a().b("apc sd mg : " + aVar.toString() + " to ->" + str3);
                    a2 = com.mob.apc.b.a(1, str3, this.c, aVar, (long) networkTimeOut.readTimout);
                } catch (Throwable th) {
                    com.mob.mcl.d.b.a().a(th);
                }
                if (a2 != null && a2.a == 2 && (bundle = a2.e) != null) {
                    com.mob.mcl.d.b.a().b("apc receive rp mg : " + bundle.getString("data"));
                    str = bundle.getString("data");
                    return str;
                }
                com.mob.mcl.d.b.a().b("apc receive rp : " + a2);
            }
            return null;
        }
        com.mob.mcl.d.b.a().a("apc list is null");
        return null;
    }

    public com.mob.apc.a a(String str, com.mob.apc.a aVar) {
        com.mob.mcl.d.b.a().a("apc received mg " + aVar + " from -> " + str);
        if (aVar == null) {
            return null;
        }
        com.mob.apc.a aVar2 = new com.mob.apc.a();
        aVar2.a = aVar.a;
        int i = aVar.a;
        if (i == 1) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isTcpAvailable", h.b().e());
            aVar2.e = bundle;
            return aVar2;
        }
        if (i == 2) {
            aVar2.d = b.a(aVar.e);
            return aVar2;
        }
        if (i == 9004) {
            return aVar2;
        }
        return null;
    }
}
