package com.mob.mgs.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.apc.b;
import com.mob.commons.j;
import com.mob.commons.u;
import com.mob.elp.MobELP;
import com.mob.mcl.MobMCL;
import com.mob.mcl.a;
import com.mob.mgs.MobMGS;
import com.mob.tools.MobLog;
import com.mob.tools.utils.ActivityTracker;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ReflectHelper;
import com.mob.tools.utils.ResHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class c implements b.a, b.InterfaceC0138b, b.c {
    private static final String[] a = {"com.mob.intent.MOB_GUARD_SERVICE", "com.mob.intent.MOB_ID_SERVICE"};
    private static final String[] b = {"com.mob.guard.MobGuardPullUpService", "com.mob.id.MobIDService"};
    private static final String[] c = {"com.mob.guard.MobTranPullUpActivity", "com.mob.id.MobIDActivity"};
    private static c d = new c();
    private static AtomicBoolean e = new AtomicBoolean(false);
    private boolean m;
    private boolean n;

    /* renamed from: f, reason: collision with root package name */
    private ExecutorService f279f = Executors.newSingleThreadExecutor();
    private String g = null;
    private boolean h = false;
    private int i = 0;
    private int j = 0;
    private List<HashMap<String, Object>> k = null;
    private HashMap<String, Integer> l = null;
    private Context o = MobSDK.getContext();

    /* renamed from: com.mob.mgs.impl.c$6, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class AnonymousClass6 extends com.mob.tools.utils.e<Boolean> {
        public final /* synthetic */ String a;
        public final /* synthetic */ com.mob.tools.utils.e b;
        public final /* synthetic */ int c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;

        public AnonymousClass6(String str, com.mob.tools.utils.e eVar, int i, String str2, String str3) {
            this.a = str;
            this.b = eVar;
            this.c = i;
            this.d = str2;
            this.e = str3;
        }

        @Override // com.mob.tools.utils.e
        public void a(Boolean bool) {
            e.a().a("[GD]target: " + this.a + ", isLv: " + bool);
            if (!bool.booleanValue()) {
                if (c.this.l == null) {
                    c.this.a(new com.mob.tools.utils.e<List<HashMap<String, String>>>() { // from class: com.mob.mgs.impl.c.6.1
                        @Override // com.mob.tools.utils.e
                        public void a(List<HashMap<String, String>> list) {
                            AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                            if (anonymousClass6.b != null) {
                                c.this.b(anonymousClass6.c, anonymousClass6.a, anonymousClass6.d, anonymousClass6.e, new com.mob.tools.utils.e<HashMap<String, Object>>() { // from class: com.mob.mgs.impl.c.6.1.1
                                    @Override // com.mob.tools.utils.e
                                    public void a(HashMap<String, Object> hashMap) {
                                        AnonymousClass6.this.b.a(hashMap);
                                    }
                                });
                            }
                        }
                    });
                    return;
                } else {
                    if (this.b != null) {
                        c.this.b(this.c, this.a, this.d, this.e, new com.mob.tools.utils.e<HashMap<String, Object>>() { // from class: com.mob.mgs.impl.c.6.2
                            @Override // com.mob.tools.utils.e
                            public void a(HashMap<String, Object> hashMap) {
                                AnonymousClass6.this.b.a(hashMap);
                            }
                        });
                        return;
                    }
                    return;
                }
            }
            com.mob.tools.utils.e eVar = this.b;
            if (eVar != null) {
                eVar.a(new HashMap());
            }
        }
    }

    private c() {
        ActivityTracker.getInstance(MobSDK.getContext()).addTracker(com.mob.mcl.a.a(new a.C0145a() { // from class: com.mob.mgs.impl.c.1
            @Override // com.mob.mcl.a.C0145a
            public void a() {
                if (c.this.m) {
                    c.this.a((String) null, true);
                }
            }
        }));
    }

    private void f() {
        try {
            if (e.compareAndSet(false, true)) {
                MobSDK.init(MobSDK.getContext());
                com.mob.apc.b.a(MobSDK.getContext());
                String f2 = f.a().f();
                try {
                    MobELP.init(f2);
                } catch (Throwable unused) {
                    e.a().a("No [MobELP] module.");
                }
                com.mob.apc.b.a(MobMGS.MGS_TAG, this);
                com.mob.apc.b.a((b.c) this);
                com.mob.apc.b.a((b.a) this);
                MobMCL.initMCLink(MobSDK.getContext(), u.a(), f2);
                MobMCL.getSuid();
                e.a().a("[Guard] init guardId:" + MobMCL.getSuid() + ", time: " + MobMCL.getCreateSuidTime());
            }
        } catch (Throwable th) {
            e.a().b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        Bundle bundle;
        e.a().a("[Guard] syncId upPkgList: " + this.k);
        List<HashMap<String, Object>> list = this.k;
        if (list == null || list.size() == 0) {
            return;
        }
        String suid = MobMCL.getSuid();
        long createSuidTime = MobMCL.getCreateSuidTime();
        Iterator<HashMap<String, Object>> it = this.k.iterator();
        String str = suid;
        while (it.hasNext()) {
            com.mob.apc.a aVar = null;
            String str2 = (String) ResHelper.forceCast(it.next().get("pkg"), null);
            com.mob.apc.a aVar2 = new com.mob.apc.a();
            aVar2.a = 1001;
            try {
                aVar = com.mob.apc.b.a(1, str2, MobMGS.MGS_TAG, aVar2, 5000L);
            } catch (Throwable th) {
                e.a().b(th);
            }
            e.a().a("[Guard] syncId getClientIDs sendAPCMessage pkg: " + str2 + ", response:" + aVar);
            if (aVar != null && (bundle = aVar.e) != null) {
                String string = bundle.getString("guardId");
                long j = bundle.getLong("timestamp");
                if (!TextUtils.isEmpty(string) && j > 0 && j < createSuidTime) {
                    str = string;
                    createSuidTime = j;
                }
            }
        }
        e.a().a("[Guard] syncId update guardId :" + str + ", oldId: " + suid);
        if (!str.equals(suid)) {
            final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            MobMCL.syncSuid(str, createSuidTime, new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mgs.impl.c.16
                @Override // com.mob.tools.utils.e
                public void a(Boolean bool) {
                    linkedBlockingQueue.offer(bool);
                }
            });
            try {
                ((Boolean) linkedBlockingQueue.poll(1000L, TimeUnit.MILLISECONDS)).booleanValue();
            } catch (Throwable th2) {
                MobLog.getInstance().d(th2);
            }
        }
        a(str, createSuidTime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(String str) {
        try {
            String string = Settings.Secure.getString(MobSDK.getContext().getContentResolver(), "app_lock_list");
            if (!TextUtils.isEmpty(string)) {
                for (String str2 : string.split(";")) {
                    if (str2 != null && str2.equals(str)) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public void d() {
        if (this.h) {
            g();
        }
    }

    public void b() {
        f();
        if (!MobMGS.getDS()) {
            e.a().a("DS off");
        } else {
            DH.requester(MobSDK.getContext()).getAInfoForPkg(MobSDK.getContext().getPackageName(), 128).request(new DH.DHResponder() { // from class: com.mob.mgs.impl.c.9
                @Override // com.mob.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) {
                    Bundle bundle;
                    Object obj;
                    ApplicationInfo aInfoForPkg = dHResponse.getAInfoForPkg(new int[0]);
                    String str = null;
                    if (aInfoForPkg != null && (bundle = aInfoForPkg.metaData) != null && !bundle.isEmpty() && (obj = bundle.get("disable_mob_a_guard")) != null) {
                        str = String.valueOf(obj);
                    }
                    e.a().a("[Guard] run disable_mob_a_guard:" + str);
                    if ("true".equals(str)) {
                        return;
                    }
                    com.mob.commons.b.a("cd", "221111", 0L);
                    boolean b2 = j.a().b();
                    e.a().a("[EC] isClear init: " + b2);
                    if (b2) {
                        boolean z = ((Integer) com.mob.commons.b.a("all", 1, 0L)).intValue() == 1;
                        e.a().a("als on: " + z);
                        if (z) {
                            c.this.b(new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mgs.impl.c.9.1
                                @Override // com.mob.tools.utils.e
                                public void a(Boolean bool) {
                                    try {
                                        e.a().a("[GD] checkAndInitGuardParams:" + bool);
                                        if (bool.booleanValue()) {
                                            if (c.this.c()) {
                                                LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                                                e.a().a("[GD] registerServerSocket");
                                                a.a().a(linkedBlockingQueue);
                                                boolean booleanValue = ((Boolean) linkedBlockingQueue.take()).booleanValue();
                                                e.a().a("[GD] registerServerSocket: " + booleanValue);
                                                if (booleanValue) {
                                                    c cVar = c.this;
                                                    cVar.a(cVar.h, (String) null);
                                                    if (c.this.h) {
                                                        Thread.sleep(500L);
                                                        c.this.g();
                                                        return;
                                                    }
                                                    return;
                                                }
                                            }
                                            e.a().a("[Guard] registerClientSocket");
                                            a.a().b();
                                        }
                                    } catch (Throwable th) {
                                        MobLog.getInstance().d(th);
                                    }
                                }
                            });
                        }
                    }
                }
            });
        }
    }

    public boolean c() {
        return this.j == 1;
    }

    public static c a() {
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.mob.tools.utils.e<List<HashMap<String, String>>> eVar) {
        final ArrayList arrayList = new ArrayList();
        try {
            final String packageName = MobSDK.getContext().getPackageName();
            final HashSet hashSet = new HashSet();
            final ArrayList arrayList2 = new ArrayList();
            DH.RequestBuilder requestBuilder = null;
            int i = 0;
            while (true) {
                String[] strArr = a;
                if (i >= strArr.length) {
                    break;
                }
                ReflectHelper.importClass("android.content.Intent");
                Intent intent = (Intent) ReflectHelper.newInstance("Intent", strArr[i]);
                if (requestBuilder == null) {
                    requestBuilder = DH.requester(MobSDK.getContext());
                }
                requestBuilder = requestBuilder.queryIntentServices(intent, 0);
                i++;
            }
            if (requestBuilder != null) {
                requestBuilder.request(new DH.DHResponder() { // from class: com.mob.mgs.impl.c.10
                    @Override // com.mob.tools.utils.DH.DHResponder
                    public void onResponse(DH.DHResponse dHResponse) {
                        for (int i2 = 0; i2 < c.a.length; i2++) {
                            try {
                                List<ResolveInfo> queryIntentServices = dHResponse.queryIntentServices(i2);
                                if (queryIntentServices != null && queryIntentServices.size() > 0) {
                                    arrayList2.addAll(queryIntentServices);
                                }
                            } catch (Throwable th) {
                                MobLog.getInstance().d(th);
                                com.mob.tools.utils.e eVar2 = eVar;
                                if (eVar2 != null) {
                                    eVar2.a(arrayList);
                                    return;
                                }
                                return;
                            }
                        }
                        c.this.l = new HashMap();
                        if (arrayList2 != null && c.this.l != null) {
                            DH.RequestBuilder requestBuilder2 = null;
                            final ArrayList arrayList3 = new ArrayList();
                            for (ResolveInfo resolveInfo : arrayList2) {
                                ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                                if (serviceInfo.exported && !packageName.equals(serviceInfo.packageName)) {
                                    if (requestBuilder2 == null) {
                                        requestBuilder2 = DH.requester(MobSDK.getContext());
                                    }
                                    requestBuilder2 = requestBuilder2.getMpfof(true, resolveInfo.serviceInfo.packageName, 128);
                                    arrayList3.add(resolveInfo.serviceInfo.packageName);
                                }
                            }
                            if (requestBuilder2 != null) {
                                requestBuilder2.request(new DH.DHResponder() { // from class: com.mob.mgs.impl.c.10.1
                                    @Override // com.mob.tools.utils.DH.DHResponder
                                    public void onResponse(DH.DHResponse dHResponse2) {
                                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                                            try {
                                                int i4 = 1;
                                                ApplicationInfo a2 = com.mob.tools.c.a(dHResponse2.getMpfof(i3), (String) arrayList3.get(i3));
                                                Bundle bundle = a2 != null ? a2.metaData : null;
                                                if (bundle != null && !bundle.isEmpty()) {
                                                    Object obj = bundle.get("mob_id_ver");
                                                    if (obj == null) {
                                                        obj = bundle.get("mob_guard_version");
                                                        i4 = 0;
                                                    }
                                                    if (obj != null) {
                                                        AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                                                        if (!hashSet.contains(((ResolveInfo) arrayList2.get(i3)).serviceInfo.packageName)) {
                                                            AnonymousClass10 anonymousClass102 = AnonymousClass10.this;
                                                            if (!c.this.c(((ResolveInfo) arrayList2.get(i3)).serviceInfo.packageName)) {
                                                                AnonymousClass10 anonymousClass103 = AnonymousClass10.this;
                                                                hashSet.add(((ResolveInfo) arrayList2.get(i3)).serviceInfo.packageName);
                                                                String valueOf = String.valueOf(obj);
                                                                HashMap hashMap = new HashMap();
                                                                hashMap.put("appPackage", ((ResolveInfo) arrayList2.get(i3)).serviceInfo.packageName);
                                                                hashMap.put("targetVer", valueOf);
                                                                arrayList.add(hashMap);
                                                                c.this.l.put(((ResolveInfo) arrayList2.get(i3)).serviceInfo.packageName, Integer.valueOf(i4));
                                                            }
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                MobLog.getInstance().d(th2);
                                                AnonymousClass10 anonymousClass104 = AnonymousClass10.this;
                                                com.mob.tools.utils.e eVar3 = eVar;
                                                if (eVar3 != null) {
                                                    eVar3.a(arrayList);
                                                    return;
                                                }
                                                return;
                                            }
                                        }
                                        AnonymousClass10 anonymousClass105 = AnonymousClass10.this;
                                        com.mob.tools.utils.e eVar4 = eVar;
                                        if (eVar4 != null) {
                                            eVar4.a(arrayList);
                                        }
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        com.mob.tools.utils.e eVar3 = eVar;
                        if (eVar3 != null) {
                            eVar3.a(arrayList);
                        }
                    }
                });
            } else if (eVar != null) {
                eVar.a(arrayList);
            }
        } catch (Throwable th) {
            e.a().b(th);
            if (eVar != null) {
                eVar.a(arrayList);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final com.mob.tools.utils.e<Boolean> eVar) {
        a(new com.mob.tools.utils.e<List<HashMap<String, String>>>() { // from class: com.mob.mgs.impl.c.11
            @Override // com.mob.tools.utils.e
            public void a(List<HashMap<String, String>> list) {
                com.mob.tools.utils.e eVar2;
                boolean z;
                com.mob.tools.utils.e eVar3;
                Boolean bool = Boolean.FALSE;
                try {
                    e.a().a("[GD] avlb uplv tg: " + list);
                    HashMap hashMap = (HashMap) d.a(list, MobMCL.getSuid(), MobMGS.getDS());
                    e.a().a("[GD] gd resp:" + hashMap);
                    z = false;
                    if (hashMap != null && !hashMap.isEmpty()) {
                        c.this.g = (String) ResHelper.forceCast(hashMap.get("workId"), null);
                        c.this.h = ((Boolean) ResHelper.forceCast(hashMap.get("syncIdState"), bool)).booleanValue();
                        c.this.j = ((Integer) ResHelper.forceCast(hashMap.get("asMaster"), 0)).intValue();
                        c.this.i = ((Integer) ResHelper.forceCast(hashMap.get("pollTotal"), 0)).intValue();
                        c.this.k = (List) hashMap.get("pkgList");
                        z = true;
                    }
                    eVar3 = eVar;
                } catch (Throwable th) {
                    try {
                        e.a().b(th);
                        if (eVar2 == null) {
                            return;
                        }
                    } finally {
                        eVar2 = eVar;
                        if (eVar2 != null) {
                            eVar2.a(bool);
                        }
                    }
                }
                if (eVar3 != null) {
                    bool = Boolean.valueOf(z);
                }
            }
        });
    }

    public void b(String str) {
        e.a().a("[Guard] syncId newClientPkg : " + str + " syncIdFailed : " + this.n);
        if (this.n) {
            this.f279f.execute(new Runnable() { // from class: com.mob.mgs.impl.c.15
                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.n) {
                        c.this.d();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i, final String str, String str2, String str3, final com.mob.tools.utils.e<HashMap<String, Object>> eVar) {
        final HashMap<String, Object> hashMap = new HashMap<>();
        try {
            ComponentName componentName = new ComponentName(str, c[((Integer) ResHelper.forceCast(this.l.get(str), 0)).intValue()]);
            Intent intent = new Intent();
            intent.addFlags(411041792);
            intent.setComponent(componentName);
            intent.putExtra("workId", str2);
            intent.putExtra("duid", str3);
            intent.putExtra("appkey", u.a());
            intent.putExtra("pkg", MobSDK.getContext().getPackageName());
            intent.putExtra("guardId", MobMCL.getSuid());
            intent.putExtra("busType", i);
            long currentTimeMillis = System.currentTimeMillis();
            hashMap.put("startActivityTime", Long.valueOf(currentTimeMillis));
            MobSDK.getContext().startActivity(intent);
            hashMap.put("startActivityDuration", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            Thread.sleep(320L);
            a(MobSDK.getContext(), str, new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mgs.impl.c.7
                @Override // com.mob.tools.utils.e
                public void a(Boolean bool) {
                    e.a().a("[GD] stAct rst. pkg: " + str + ", lv: " + bool);
                    if (bool.booleanValue()) {
                        hashMap.put("executeResult", "success");
                    } else {
                        hashMap.put("executeResult", "uncertain");
                    }
                    com.mob.tools.utils.e eVar2 = eVar;
                    if (eVar2 != null) {
                        eVar2.a(hashMap);
                    }
                }
            });
        } catch (Throwable th) {
            e.a().a(th);
            e.a().a("[GD] stAct rst.  pkg: " + str + ", exception: " + th.getMessage());
            hashMap.put("executeResult", "fail");
            if (eVar != null) {
                eVar.a(hashMap);
            }
        }
    }

    public void a(final String str, final boolean z) {
        this.f279f.execute(new Runnable() { // from class: com.mob.mgs.impl.c.12
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Thread.sleep(200L);
                    c.this.a(false, str);
                    if (z) {
                        Thread.sleep(500L);
                        c.this.d();
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, String str) {
        boolean booleanValue;
        Boolean bool;
        int i;
        HashMap hashMap;
        int i2;
        try {
            boolean b2 = j.a().b();
            e.a().a("[EC] isClear upl: " + b2);
            if (b2) {
                int i3 = 0;
                this.m = false;
                int i4 = this.i;
                if (z) {
                    i4 = this.k.size();
                }
                e.a().a("[GD] uplvapp whole: " + z + ", alwup: " + i4 + ", frm: " + this.k);
                if (i4 == 0) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (HashMap<String, Object> hashMap2 : this.k) {
                    String str2 = (String) ResHelper.forceCast(hashMap2.get("pkg"), null);
                    int intValue = ((Integer) ResHelper.forceCast(hashMap2.get("times"), Integer.valueOf(i3))).intValue();
                    if (str2 != null) {
                        HashMap hashMap3 = new HashMap();
                        hashMap3.put("pkg", str2);
                        if (intValue <= 0) {
                            hashMap3.put("executeResult", "ooo");
                            arrayList.add(hashMap3);
                        } else {
                            if (i4 <= 0) {
                                break;
                            }
                            int i5 = i4 - 1;
                            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                            int a2 = a.a().a(str2, linkedBlockingQueue);
                            e.a().a("[GD] sendAliveCheckMessage appStatus: " + a2 + ", whole: " + z);
                            if (a2 == 0 && !z && !str2.equals(str)) {
                                final LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
                                a(MobSDK.getContext(), str2, new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mgs.impl.c.13
                                    @Override // com.mob.tools.utils.e
                                    public void a(Boolean bool2) {
                                        linkedBlockingQueue2.offer(bool2);
                                    }
                                });
                                booleanValue = ((Boolean) linkedBlockingQueue2.poll(1000L, TimeUnit.MILLISECONDS)).booleanValue();
                            } else {
                                booleanValue = (a2 != 1 || (bool = (Boolean) linkedBlockingQueue.poll(2000L, TimeUnit.MILLISECONDS)) == null) ? false : bool.booleanValue();
                            }
                            e.a().a("[GD] Proc gd. pkgName: " + str2 + ", islv: " + booleanValue + ", times: " + intValue + ", alwup: " + i5);
                            if (!booleanValue) {
                                final LinkedBlockingQueue linkedBlockingQueue3 = new LinkedBlockingQueue();
                                i = i5;
                                a(2000, str2, this.g, f.a().f(), new com.mob.tools.utils.e<HashMap<String, Object>>() { // from class: com.mob.mgs.impl.c.14
                                    @Override // com.mob.tools.utils.e
                                    public void a(HashMap<String, Object> hashMap4) {
                                        linkedBlockingQueue3.offer(hashMap4);
                                    }
                                });
                                HashMap hashMap4 = (HashMap) linkedBlockingQueue3.poll(3000L, TimeUnit.MILLISECONDS);
                                if ("uncertain".equals(hashMap4.get("executeResult") != null ? (String) hashMap4.get("executeResult") : null)) {
                                    this.m = true;
                                }
                                hashMap = hashMap3;
                                hashMap.putAll(hashMap4);
                                i2 = intValue - 1;
                                hashMap2.put("times", Integer.valueOf(i2));
                            } else {
                                i = i5;
                                hashMap = hashMap3;
                                hashMap.put("executeResult", "alive");
                                i2 = intValue;
                            }
                            hashMap.put("remainCount", Integer.valueOf(i2));
                            arrayList.add(hashMap);
                            i4 = i;
                            i3 = 0;
                        }
                    }
                }
                e.a().a("[GD] uplvapp result: " + arrayList);
                if (arrayList.size() > 0) {
                    d.a(arrayList, MobMCL.getSuid(), this.g);
                }
            }
        } catch (Throwable th) {
            e.a().a("[GD] uplvapp exception: " + th.getMessage());
            e.a().a(th);
        }
    }

    private void a(String str, long j) {
        this.n = false;
        Iterator<HashMap<String, Object>> it = this.k.iterator();
        while (it.hasNext()) {
            String str2 = (String) ResHelper.forceCast(it.next().get("pkg"), null);
            try {
                com.mob.apc.a aVar = new com.mob.apc.a();
                aVar.a = 1003;
                Bundle bundle = new Bundle();
                bundle.putString("guardId", str);
                bundle.putLong("timestamp", j);
                bundle.putString("workId", this.g);
                aVar.e = bundle;
                com.mob.apc.a a2 = com.mob.apc.b.a(1, str2, MobMGS.MGS_TAG, aVar, 5000L);
                e.a().a("[Guard] syncId updateClientIDs sendAPCMessage :" + str2 + ", response: " + a2);
            } catch (Throwable th) {
                e.a().a(th);
                this.n = true;
            }
        }
    }

    @Override // com.mob.apc.b.InterfaceC0138b
    public com.mob.apc.a a(String str, com.mob.apc.a aVar, long j) {
        Bundle bundle;
        e.a().a("[Guard] onAPCMessageReceive APCMessage:" + aVar + ", pkg:" + str);
        com.mob.apc.a aVar2 = new com.mob.apc.a();
        String suid = MobMCL.getSuid();
        long createSuidTime = MobMCL.getCreateSuidTime();
        int i = aVar.a;
        if (i == 1001) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("guardId", suid);
            bundle2.putLong("timestamp", createSuidTime);
            bundle2.putString("pkg", MobSDK.getContext().getPackageName());
            aVar2.e = bundle2;
        } else if (i == 1003 && (bundle = aVar.e) != null) {
            final String string = bundle.getString("guardId");
            final long j2 = bundle.getLong("timestamp");
            bundle.getString("workId");
            if (string != null && j2 > 0 && !suid.equals(string) && j2 < createSuidTime) {
                new h() { // from class: com.mob.mgs.impl.c.2
                    @Override // com.mob.tools.utils.j
                    public void a() {
                        MobMCL.syncSuid(string, j2, new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mgs.impl.c.2.1
                            @Override // com.mob.tools.utils.e
                            public void a(Boolean bool) {
                            }
                        });
                    }
                }.start();
            }
        }
        return aVar2;
    }

    @Override // com.mob.apc.b.c
    public void a(Bundle bundle) {
        if (bundle != null) {
            Intent intent = new Intent();
            intent.putExtra("workId", bundle.getString("workId"));
            intent.putExtra("appkey", bundle.getString("appkey"));
            intent.putExtra("duid", bundle.getString("duid"));
            intent.putExtra("guardId", bundle.getString("guardId"));
            intent.putExtra("pkg", bundle.getString("pkg"));
            intent.putExtra("acServiceType", bundle.getInt("acsActType"));
        }
    }

    @Override // com.mob.apc.b.a
    public HashMap<String, Object> a(int i, String str) {
        int i2 = i == 1 ? 2001 : i == 2 ? 2002 : -1;
        e.a().a("[requestInvokeGd]finalBusType: " + i2);
        if (i2 != -1) {
            HashMap<String, Object> hashMap = new HashMap<>();
            try {
                final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                a(i2, str, new com.mob.tools.utils.e<HashMap<String, Object>>() { // from class: com.mob.mgs.impl.c.3
                    @Override // com.mob.tools.utils.e
                    public void a(HashMap<String, Object> hashMap2) {
                        linkedBlockingQueue.offer(hashMap2);
                    }
                });
                return (HashMap) linkedBlockingQueue.poll(2000L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
                return hashMap;
            }
        }
        return new HashMap<>();
    }

    @Override // com.mob.apc.b.a
    public boolean a(String str) {
        try {
            final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            a(str, new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mgs.impl.c.4
                @Override // com.mob.tools.utils.e
                public void a(Boolean bool) {
                    linkedBlockingQueue.offer(bool);
                }
            });
            return ((Boolean) linkedBlockingQueue.poll(1000L, TimeUnit.MILLISECONDS)).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    private static void a(Context context, final String str, final com.mob.tools.utils.e<Boolean> eVar) {
        DH.requester(context).getMpfof(true, str, 0).request(new DH.DHResponder() { // from class: com.mob.mgs.impl.c.5
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                Boolean bool = Boolean.FALSE;
                try {
                    Object mpfof = dHResponse.getMpfof(new int[0]);
                    if (mpfof != null) {
                        int i = com.mob.tools.c.a(mpfof, str).flags;
                        boolean z = (i & 1) == 0 && (i & 128) == 0;
                        boolean z2 = (i & 2097152) == 0;
                        if (z && z2) {
                            com.mob.tools.utils.e eVar2 = eVar;
                            if (eVar2 != null) {
                                eVar2.a(Boolean.TRUE);
                                return;
                            }
                            return;
                        }
                        com.mob.tools.utils.e eVar3 = eVar;
                        if (eVar3 != null) {
                            eVar3.a(bool);
                            return;
                        }
                        return;
                    }
                    com.mob.tools.utils.e eVar4 = eVar;
                    if (eVar4 != null) {
                        eVar4.a(bool);
                    }
                } catch (Throwable th) {
                    e.a().b(th);
                    com.mob.tools.utils.e eVar5 = eVar;
                    if (eVar5 != null) {
                        eVar5.a(bool);
                    }
                }
            }
        });
    }

    private void a(int i, String str, String str2, String str3, com.mob.tools.utils.e<HashMap<String, Object>> eVar) {
        e.a().a("[GD]busType: " + i + ", target: " + str + ", workId: " + str2 + ", duid: " + str3);
        a(MobSDK.getContext(), str, new AnonymousClass6(str, eVar, i, str2, str3));
    }

    public void a(int i, String str, com.mob.tools.utils.e<HashMap<String, Object>> eVar) {
        a(i, str, this.g, f.a().f(), eVar);
    }

    private void a(String str, final com.mob.tools.utils.e<Boolean> eVar) {
        e a2;
        StringBuilder sb;
        boolean z;
        final boolean[] zArr = {false};
        try {
            if (this.o.equals(str) && eVar != null) {
                zArr[0] = true;
                eVar.a(Boolean.valueOf(zArr[0]));
            }
            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            int a3 = a.a().a(str, linkedBlockingQueue);
            if (a3 == 0) {
                a(this.o, str, new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mgs.impl.c.8
                    @Override // com.mob.tools.utils.e
                    public void a(Boolean bool) {
                        if (eVar != null) {
                            zArr[0] = bool.booleanValue();
                            eVar.a(Boolean.valueOf(zArr[0]));
                        }
                    }
                });
            } else if (a3 == 1) {
                Boolean bool = (Boolean) linkedBlockingQueue.poll(2000L, TimeUnit.MILLISECONDS);
                if (bool != null) {
                    zArr[0] = bool.booleanValue();
                }
                if (eVar != null) {
                    eVar.a(Boolean.valueOf(zArr[0]));
                }
            }
            a2 = e.a();
            sb = new StringBuilder();
            sb.append("checkAppLive appStatus: ");
            sb.append(a3);
            sb.append(", isLive: ");
            z = zArr[0];
        } catch (Throwable th) {
            try {
                e.a().a(th);
                if (eVar != null) {
                    eVar.a(Boolean.valueOf(zArr[0]));
                }
                a2 = e.a();
                sb = new StringBuilder();
                sb.append("checkAppLive appStatus: ");
                sb.append(-1);
                sb.append(", isLive: ");
                z = zArr[0];
            } catch (Throwable th2) {
                e.a().a("checkAppLive appStatus: -1, isLive: " + zArr[0]);
                throw th2;
            }
        }
        sb.append(z);
        a2.a(sb.toString());
    }
}
