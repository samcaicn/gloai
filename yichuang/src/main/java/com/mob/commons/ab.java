package com.mob.commons;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.mob.MobSDK;
import com.mob.commons.a_;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.SharePrefrenceHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ab {
    private static ab s;
    private SharePrefrenceHelper t;
    private static final String n = m.a("011>bdbiddbfTaBbibdbdbiBcQdg");
    public static final String a = m.a("009_cf[d(cabfbabgch<bh");
    public static final String b = m.a("0109cf,dRcabfMc.beXhDbhPaBba");
    public static final String c = m.a("009NcfVdJcabf.c:beMebe");
    public static final String d = m.a("0105cf]dPcabfdgTcGbe[ebe");
    public static final String e = m.a("011OcfLdQcabf-hh'bfchbh;g'ba");

    /* renamed from: f, reason: collision with root package name */
    public static final String f252f = m.a("0313cf9d+cabf'cd<cgCg1bfbe,he8bi bPbabfAbhh*bf(bagRbgbbKdAbf>g8bgbd@d");
    public static final String g = m.a("0251cf:d^cabfddbecdcd@dIbh2d babfVeObiVabg3bgbi0c'bfbdbafg");
    public static final String h = m.a("038BcfEdQcabf:cd]cg@g>bfbeQhe$bi<b2babfddbecdcdBdBbhFd!babfLe<bi%abgBbgbiVcIbf!gAbgbdUd");
    public static final String i = m.a("0142debgcdbgbfNeb4dgCg!bfbgUcCcdbi");
    public static final String j = m.a("018;cfZd2cabfdebgcdbgbfFe0bgdg(g+bfKfbGdg4f");
    public static final String k = m.a("030Tcf+d-cabfAcd$cg;g2bfbeKhe,bi7bPbabfdebgcdbgbf<e4bgdgPgVbf6gNbgbd@d");
    public static final String l = m.a("012,cf'dYcabfdgdebgZgafdNdg");
    public static final String m = m.a("022(cfHdIcabfdgdebg5gafdQdgbfFg;bgbd3d5dgUgb6bdEh");
    private static final String o = m.a("019Icf3d4cabf$bhh]bf]bag^bgbb[d)bf-gKbgbdMd");
    private static final String p = m.a("012?cfPd^cabf7afbccde9dg");
    private static AtomicBoolean q = new AtomicBoolean(false);
    private static AtomicBoolean r = new AtomicBoolean(false);

    private ab() {
        if (this.t == null) {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(MobSDK.getContext());
            this.t = sharePrefrenceHelper;
            sharePrefrenceHelper.open(n, 1);
        }
    }

    public static synchronized ab a() {
        ab abVar;
        synchronized (ab.class) {
            if (s == null) {
                s = new ab();
            }
            abVar = s;
        }
        return abVar;
    }

    public static boolean b() {
        if (MobSDK.getContext() == null) {
            return false;
        }
        Context context = MobSDK.getContext();
        String str = n;
        if (SharePrefrenceHelper.isMpfFileExist(context, str, 1)) {
            return true;
        }
        boolean isMobSpFileExist = SharePrefrenceHelper.isMobSpFileExist(MobSDK.getContext(), str, 1);
        return !isMobSpFileExist ? com.mob.tools.utils.c.a() || com.mob.tools.utils.c.b() : isMobSpFileExist;
    }

    public static void r() {
        if (q.compareAndSet(false, true)) {
            new com.mob.tools.utils.j(m.a("004%djgjfied")) { // from class: com.mob.commons.ab.1
                @Override // com.mob.tools.utils.j
                public void a() {
                    Object obj = p.i;
                    synchronized (obj) {
                        try {
                            obj.wait(600000L);
                            h.a().a(11);
                            ConcurrentHashMap<String, Object> e2 = b.e();
                            if (e2 != null && e2.size() > 0) {
                                h.a().a(12);
                                Object obj2 = e2.get("h");
                                Object obj3 = e2.get("k");
                                Object obj4 = e2.get(m.a("001Wdd"));
                                Object obj5 = e2.get("s");
                                Object obj6 = e2.get(m.a("002ac"));
                                Object obj7 = e2.get(m.a("002;cd(c"));
                                e2.clear();
                                c.a(obj2, obj3, obj4, obj5, obj6, obj7);
                            }
                        } finally {
                        }
                    }
                }
            }.start();
        }
        t();
    }

    private static String s() {
        return Data.MD5(DH.SyncMtd.getModel());
    }

    private static void t() {
        if (r.compareAndSet(false, true)) {
            new com.mob.tools.utils.j("DS-W") { // from class: com.mob.commons.ab.2
                @Override // com.mob.tools.utils.j
                public void a() {
                    Object obj = p.j;
                    synchronized (obj) {
                        try {
                            obj.wait();
                            ConcurrentHashMap<String, Object> f2 = b.f();
                            ArrayList arrayList = (ArrayList) f2.get(m.a("002eg"));
                            f2.clear();
                            c.a((ArrayList<HashMap<String, Object>>) arrayList, new com.mob.tools.utils.e<Void>() { // from class: com.mob.commons.ab.2.1
                                @Override // com.mob.tools.utils.e
                                public void a(Void r1) {
                                }
                            });
                        } finally {
                        }
                    }
                }
            }.start();
        }
    }

    public Object c(String str, Object obj) {
        return this.t.get(str, obj);
    }

    public void d(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = Base64.encodeToString(Data.AES128Encode(s(), str), 0);
                a(m, System.currentTimeMillis());
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        a("key_gfrt", str);
    }

    public void e() {
        c((String) null);
        d((String) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HashMap<Long, Long> f() {
        HashMap fromJson;
        String string = this.t.getString(o);
        HashMap<Long, Long> hashMap = new HashMap<>();
        if (!TextUtils.isEmpty(string) && (fromJson = HashonHelper.fromJson(string)) != null && !fromJson.isEmpty()) {
            for (Map.Entry entry : fromJson.entrySet()) {
                if (entry != null) {
                    hashMap.put(Long.valueOf(Long.parseLong((String) entry.getKey())), entry.getValue());
                }
            }
        }
        return hashMap;
    }

    public HashMap<String, Object> g() {
        String b2 = b(p, (String) null);
        if (TextUtils.isEmpty(b2)) {
            return null;
        }
        return HashonHelper.fromJson(b2);
    }

    public int h() {
        return b("key_mstrgy", 0);
    }

    public a.c i() {
        return a.c.a(b("key_duid_param_blacklist", (String) null));
    }

    public a.C0139a j() {
        try {
            String b2 = b("key_duid_entity", (String) null);
            if (!TextUtils.isEmpty(b2)) {
                return a.C0139a.a(Data.AES128Decode(DH.SyncMtd.getModel(), Base64.decode(b2, 0)));
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
        return null;
    }

    public String k() {
        return b("key_chd_ak", (String) null);
    }

    public String l() {
        return b("key_chd_as", (String) null);
    }

    public HashMap<String, HashMap<String, ArrayList<String>>> m() {
        return HashonHelper.fromJson(b("key_chd_busi_dm", (String) null));
    }

    public HashMap<String, String> n() {
        return HashonHelper.fromJson(b("key_ckd_busi_dm", (String) null));
    }

    public ArrayList<String> o() {
        HashMap fromJson = HashonHelper.fromJson(b("key_chd_prx_dm", (String) null));
        if (fromJson != null && !fromJson.isEmpty()) {
            return (ArrayList) fromJson.get(m.a("0083cdQbXcfJdeIbgdg3g"));
        }
        return new ArrayList<>();
    }

    public HashMap<String, Long> p() {
        return HashonHelper.fromJson(b("key_dm_ck_tm", (String) null));
    }

    public long q() {
        return b("key_fst_lnch_tm", 0L);
    }

    public void c(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = Base64.encodeToString(Data.AES128Encode(s(), str), 0);
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        a(l, str);
    }

    public void e(String str) {
        a("key_chd_ak", str);
    }

    public void a(String str, long j2) {
        this.t.putLong(str, Long.valueOf(j2));
    }

    public void e(HashMap<String, Long> hashMap) {
        a("key_dm_ck_tm", HashonHelper.fromHashMap(hashMap));
    }

    public void a(String str, int i2) {
        this.t.putInt(str, Integer.valueOf(i2));
    }

    public long b(String str, long j2) {
        return this.t.getLong(str, j2);
    }

    public void a(String str, boolean z) {
        this.t.putBoolean(str, Boolean.valueOf(z));
    }

    public int b(String str, int i2) {
        return this.t.getInt(str, i2);
    }

    public void a(String str, String str2) {
        if (str2 == null) {
            this.t.remove(str);
        } else {
            this.t.putString(str, str2);
        }
    }

    public boolean b(String str, boolean z) {
        return this.t.getBoolean(str, z);
    }

    public String b(String str, String str2) {
        return this.t.getString(str, str2);
    }

    public String c() {
        String b2 = b(l, (String) null);
        if (TextUtils.isEmpty(b2)) {
            return b2;
        }
        try {
            String s2 = s();
            return Data.AES128PaddingDecode(s2.getBytes("UTF-8"), Base64.decode(b2, 0));
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return b2;
        }
    }

    public String d() {
        String b2 = b("key_gfrt", (String) null);
        if (TextUtils.isEmpty(b2)) {
            return b2;
        }
        try {
            String s2 = s();
            return Data.AES128PaddingDecode(s2.getBytes("UTF-8"), Base64.decode(b2, 0));
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return b2;
        }
    }

    public void f(String str) {
        a("key_chd_as", str);
    }

    public void a(String str, Object obj) {
        this.t.put(str, obj);
    }

    public void b(String str, Object obj) {
        this.t.put(str, obj);
    }

    public Object a(String str) {
        return this.t.get(str);
    }

    public void b(String str) {
        this.t.remove(str);
    }

    public void a(HashMap<Long, Long> hashMap) {
        if (hashMap != null && !hashMap.isEmpty()) {
            HashMap hashMap2 = new HashMap();
            for (Map.Entry<Long, Long> entry : hashMap.entrySet()) {
                if (entry != null) {
                    hashMap2.put(String.valueOf(entry.getKey()), entry.getValue());
                }
            }
            this.t.putString(o, HashonHelper.fromHashMap(hashMap2));
            return;
        }
        this.t.remove(o);
    }

    public void b(HashMap<String, Object> hashMap) {
        a(p, HashonHelper.fromHashMap(hashMap));
    }

    public void c(HashMap<String, HashMap<String, ArrayList<String>>> hashMap) {
        a("key_chd_busi_dm", HashonHelper.fromHashMap(hashMap));
    }

    public void d(HashMap<String, String> hashMap) {
        a("key_ckd_busi_dm", HashonHelper.fromHashMap(hashMap));
    }

    public void a(int i2) {
        if (i2 >= 0) {
            a("key_mstrgy", i2);
        }
    }

    public void a(a.c cVar) {
        a("key_duid_param_blacklist", cVar != null ? cVar.a() : null);
    }

    public void a(a.C0139a c0139a) {
        String str = null;
        if (c0139a != null) {
            try {
                str = c0139a.a();
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
                return;
            }
        }
        a("key_duid_entity", Base64.encodeToString(Data.EncodeNoPadding(DH.SyncMtd.getModel(), str), 0));
    }

    public void a(ArrayList<String> arrayList) {
        a("key_chd_prx_dm", (arrayList == null || arrayList.isEmpty()) ? null : HashonHelper.fromObject(arrayList));
    }

    public void a(long j2) {
        a("key_fst_lnch_tm", j2);
    }
}
