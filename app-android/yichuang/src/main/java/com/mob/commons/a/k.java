package com.mob.commons.a;

import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.commons.ab;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.ResHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class k extends c {
    private String c;
    private long d;
    private ArrayList<HashMap<String, String>> e;

    public k() {
        super(com.mob.commons.m.a("002hb"), 0L, com.mob.commons.m.a("004hbSdgbh"), 300L, c.a(com.mob.commons.m.a("002hb"), (Long) 0L));
        this.c = null;
        this.d = 0L;
        this.e = null;
        try {
            File dataCacheFile = ResHelper.getDataCacheFile(MobSDK.getContext(), com.mob.commons.m.c, true);
            if (!dataCacheFile.getParentFile().exists()) {
                dataCacheFile.getParentFile().mkdirs();
            }
            if (!dataCacheFile.exists()) {
                dataCacheFile.createNewFile();
            }
            this.c = dataCacheFile.getAbsolutePath();
            this.d = ab.a().b(ab.b, -1L);
        } catch (Throwable unused) {
        }
    }

    private boolean m() {
        try {
            File file = new File(this.c);
            file.delete();
            file.createNewFile();
            return true;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return false;
        }
    }

    private HashMap<String, String> b(ArrayList<HashMap<String, String>> arrayList, String str) {
        Iterator<HashMap<String, String>> it = arrayList.iterator();
        while (it.hasNext()) {
            HashMap<String, String> next = it.next();
            if (str.equals(next.get(com.mob.commons.m.a("003hKcfch")))) {
                return next;
            }
        }
        return new HashMap<>();
    }

    @Override // com.mob.commons.a.c
    public void a() {
        DH.requester(MobSDK.getContext()).getIAForce(false, false).request(new DH.DHResponder() { // from class: com.mob.commons.a.k.1
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                ArrayList a = k.this.a(dHResponse.getIAForce(new int[0]));
                if (!TextUtils.isEmpty(k.this.c)) {
                    k kVar = k.this;
                    kVar.a((ArrayList<HashMap<String, String>>) a, kVar.c, DH.SyncMtd.getModel());
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - k.this.d < ((Long) k.this.a(com.mob.commons.m.a("005hb3ch3bh"), (String) 3600L)).longValue() * 1000 || !k.this.b((ArrayList<HashMap<String, String>>) a)) {
                    return;
                }
                k.this.d = ab.a().b(ab.b, -1L);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<HashMap<String, String>> a(ArrayList<HashMap<String, String>> arrayList) {
        ArrayList<HashMap<String, String>> a = !TextUtils.isEmpty(this.c) ? a(this.c, DH.SyncMtd.getModel()) : null;
        if (a == null) {
            a = new ArrayList<>();
        }
        if (a.isEmpty()) {
            ab.a().a("key_rcdat", System.currentTimeMillis());
        }
        ArrayList<HashMap<String, String>> arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.isEmpty() || com.mob.commons.b.a) {
            com.mob.commons.b.a = false;
            this.e = arrayList;
        }
        ArrayList<HashMap<String, String>> arrayList3 = this.e;
        if (arrayList3 != null) {
            for (int i = 0; i < arrayList3.size(); i++) {
                HashMap<String, String> hashMap = arrayList3.get(i);
                String str = hashMap != null ? hashMap.get(com.mob.commons.m.a("003h%cfch")) : null;
                if (!TextUtils.isEmpty(str) && a(str)) {
                    HashMap<String, String> b = b(a, str);
                    b.put(com.mob.commons.m.a("003h>cfch"), str);
                    b.put(com.mob.commons.m.a("004cb?bdKd"), hashMap.get(com.mob.commons.m.a("004cb?bdKd")));
                    b.put(com.mob.commons.m.a("007Wbb]dXbhdgbgbi.c"), hashMap.get(com.mob.commons.m.a("007Wbb]dXbhdgbgbi.c")));
                    int parseInt = b.get(com.mob.commons.m.a("008Cbhbe<cg-bgbd-dTdg")) == null ? 0 : Integer.parseInt(String.valueOf(b.get(com.mob.commons.m.a("008Cbhbe<cg-bgbd-dTdg"))));
                    b.put(com.mob.commons.m.a("008[bhbeZcgXbgbd)dMdg"), (parseInt + l()) + "");
                    if (!a(a, str)) {
                        a.add(b);
                    }
                }
            }
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(ArrayList<HashMap<String, String>> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return false;
        }
        try {
            HashMap<String, Object> hashMap = new HashMap<>();
            hashMap.put(com.mob.commons.m.a("008Qbh[daZbibhbaXbg"), Long.valueOf(ab.a().b("key_rcdat", -1L)));
            a(0L, "PRTMT", arrayList, hashMap, false);
        } catch (Throwable unused) {
        }
        ab.a().a(ab.b, System.currentTimeMillis());
        return m();
    }

    private static ArrayList<HashMap<String, String>> b(String str) {
        try {
            ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
            if (TextUtils.isEmpty(str)) {
                return arrayList;
            }
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(HashonHelper.fromJson(jSONArray.getJSONObject(i).toString()));
            }
            return arrayList;
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
            return new ArrayList<>();
        }
    }

    private boolean a(final String str) {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        DH.requester(MobSDK.getContext()).getMpfof(true, str, 0).request(new DH.DHResponder() { // from class: com.mob.commons.a.k.2
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                boolean z = false;
                Object mpfof = dHResponse.getMpfof(new int[0]);
                if (mpfof != null) {
                    ApplicationInfo a = com.mob.tools.c.a(mpfof, str);
                    if (a != null) {
                        int i = a.flags;
                        boolean z2 = (i & 1) == 0 && (i & 128) == 0;
                        boolean z3 = (i & 2097152) == 0;
                        AtomicBoolean atomicBoolean2 = atomicBoolean;
                        if (z2 && z3) {
                            z = true;
                        }
                        atomicBoolean2.set(z);
                        return;
                    }
                    return;
                }
                atomicBoolean.set(false);
            }
        });
        return atomicBoolean.get();
    }

    private boolean a(ArrayList<HashMap<String, String>> arrayList, String str) {
        Iterator<HashMap<String, String>> it = arrayList.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().get(com.mob.commons.m.a("003hHcfch")))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ArrayList<HashMap<String, String>> arrayList, String str, String str2) {
        ResHelper.writeToFileNoCompress(new File(str), a(str2, arrayList));
    }

    private ArrayList<HashMap<String, String>> a(String str, String str2) {
        return a(str2, ResHelper.readFromFileNoCompress(new File(str)));
    }

    private static byte[] a(String str, ArrayList<HashMap<String, String>> arrayList) {
        new HashonHelper();
        String fromObject = HashonHelper.fromObject(arrayList);
        try {
            return Data.AES128Encode(str, fromObject);
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
            return fromObject.getBytes();
        }
    }

    private static ArrayList<HashMap<String, String>> a(String str, byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    return b(Data.AES128PaddingDecode(str.getBytes("UTF-8"), bArr));
                }
            } catch (Throwable th) {
                MobLog.getInstance().w(th);
                return new ArrayList<>();
            }
        }
        return new ArrayList<>();
    }
}
