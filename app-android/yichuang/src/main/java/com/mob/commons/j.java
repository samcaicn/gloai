package com.mob.commons;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.ResHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class j {
    private static j b = new j();
    private volatile boolean c = false;
    private volatile long d = 0;
    private final ConcurrentHashMap<String, Object> e = new ConcurrentHashMap<>();

    /* renamed from: f, reason: collision with root package name */
    private final ConcurrentHashMap<String, Object> f266f = new ConcurrentHashMap<>();
    public final AtomicBoolean a = new AtomicBoolean(false);

    private j() {
    }

    private boolean d() {
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        DH.requester(MobSDK.getContext()).getCarrier().request(new DH.DHResponder() { // from class: com.mob.commons.j.2
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                String carrier = dHResponse.getCarrier();
                if (!TextUtils.isEmpty(carrier) && !TextUtils.equals("-1", carrier)) {
                    linkedBlockingQueue.offer(Boolean.valueOf(!carrier.startsWith("460")));
                }
                linkedBlockingQueue.offer(Boolean.valueOf(!j.this.a(MobSDK.getContext())));
            }
        });
        try {
            Boolean bool = (Boolean) linkedBlockingQueue.poll(120L, TimeUnit.MILLISECONDS);
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean b() {
        return a(false);
    }

    public ConcurrentHashMap<String, Object> c() {
        return this.e;
    }

    private synchronized boolean b(boolean z) {
        long longValue;
        String str;
        try {
            if (z) {
                HashMap fromJson = HashonHelper.fromJson(ab.a().d());
                if (fromJson.isEmpty()) {
                    fromJson = HashonHelper.fromJson(ab.a().c());
                }
                longValue = ((Long) ResHelper.forceCast(fromJson.get(s.a("004fcfGei")), 5L)).longValue() * 1000;
                str = (String) ResHelper.forceCast(fromJson.get(s.a("002cMdc")), s.a("006^hehehfhfhfhf"));
            } else {
                longValue = ((Long) b.a(s.a("004fcfTei"), 5L)).longValue() * 1000;
                str = (String) b.a(s.a("002c+dc"), s.a("006<hehehfhfhfhf"));
            }
            if (this.d != 0 && System.currentTimeMillis() - this.d <= longValue) {
                return this.c;
            }
            boolean a = a(str);
            if (this.d == 0 || a != this.c) {
                c(a);
            }
            this.d = System.currentTimeMillis();
            this.c = a;
            return a;
        } catch (Throwable th) {
            MobLog.getInstance().e(th);
            return true;
        }
    }

    private void c(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put(s.a("005cgfdZdj"), Integer.valueOf(!z ? 1 : 0));
        hashMap.put(s.a("0021dg4c"), ResHelper.forceCast(this.e.get(s.a("0021dg4c")), 0));
        hashMap.put(s.a("002Edgdc"), ResHelper.forceCast(this.e.get(s.a("002Edgdc")), 0));
        hashMap.put(s.a("002)ddJj"), ResHelper.forceCast(this.e.get(s.a("002)ddJj")), 0));
        hashMap.put(s.a("002NfgRj"), ResHelper.forceCast(this.e.get(s.a("002NfgRj")), 0));
        hashMap.put(s.a("002Cdj>i"), ResHelper.forceCast(this.e.get(s.a("002Cdj>i")), 0));
        hashMap.put(s.a("002*ei'j"), ResHelper.forceCast(this.e.get(s.a("002*ei'j")), 0));
        long currentTimeMillis = System.currentTimeMillis();
        HashMap<String, Object> hashMap2 = new HashMap<>();
        hashMap2.put(s.a("004i@ecSjf"), "ECMT");
        hashMap2.put(s.a("004%dc did"), hashMap);
        hashMap2.put(s.a("008=dcEdifi didf?f"), Long.valueOf(currentTimeMillis));
        c.a().a(currentTimeMillis, hashMap2);
    }

    public static j a() {
        return b;
    }

    public synchronized boolean a(boolean z) {
        return !b(z);
    }

    private boolean a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            char[] charArray = str.toCharArray();
            HashMap hashMap = new HashMap();
            boolean z = false;
            for (int i = 0; i < charArray.length; i++) {
                if (charArray[i] == '1') {
                    z |= a(i);
                } else if (charArray[i] != '0') {
                    List list = (List) hashMap.get(Character.valueOf(charArray[i]));
                    if (list == null) {
                        list = new ArrayList();
                    }
                    list.add(Integer.valueOf(i));
                    hashMap.put(Character.valueOf(charArray[i]), list);
                }
            }
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
                boolean z2 = true;
                while (it2.hasNext()) {
                    z2 &= a(((Integer) it2.next()).intValue());
                }
                z |= z2;
            }
            return z;
        } catch (Throwable th) {
            MobLog.getInstance().e(th);
            return true;
        }
    }

    private boolean b(String str) {
        String d = v.d();
        if (TextUtils.isEmpty(d) || d.length() < str.length()) {
            return false;
        }
        String[] split = d.split("");
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (int i = 0; i < charArray.length; i++) {
            if (charArray[i] == '1') {
                z |= TextUtils.equals(split[i], "1");
            } else if (charArray[i] == '2') {
                arrayList.add(Integer.valueOf(i));
            }
        }
        if (arrayList.size() <= 0) {
            return z;
        }
        Iterator it = arrayList.iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            z2 &= TextUtils.equals(split[((Integer) it.next()).intValue()], "1");
        }
        return z | z2;
    }

    private boolean a(final int i) {
        final boolean[] zArr = {true};
        DH.RequestBuilder requester = DH.requester(MobSDK.getContext());
        if (i == 0) {
            requester.checkUA();
        } else if (i == 1) {
            requester.usbEnable();
        } else if (i == 2) {
            requester.vpn();
        } else if (i == 3) {
            requester.isMwpy();
        } else if (i == 4) {
            requester.isRooted();
        } else if (i == 5) {
            requester.cx();
        }
        requester.request(new DH.DHResponder() { // from class: com.mob.commons.j.1
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                int i2 = i;
                if (i2 == 0) {
                    zArr[0] = dHResponse.checkUA();
                    j.this.e.put(s.a("002^dgQc"), Integer.valueOf(zArr[0] ? 1 : 0));
                    return;
                }
                if (i2 == 1) {
                    zArr[0] = dHResponse.usbEnable();
                    j.this.e.put(s.a("002Xdgdc"), Integer.valueOf(zArr[0] ? 1 : 0));
                    return;
                }
                if (i2 == 2) {
                    zArr[0] = dHResponse.vpn();
                    j.this.e.put(s.a("002:ddHj"), Integer.valueOf(zArr[0] ? 1 : 0));
                    return;
                }
                if (i2 == 3) {
                    zArr[0] = dHResponse.isMwpy();
                    j.this.e.put(s.a("0027fg*j"), Integer.valueOf(zArr[0] ? 1 : 0));
                } else if (i2 == 4) {
                    zArr[0] = dHResponse.isRooted();
                    j.this.e.put(s.a("002!dj^i"), Integer.valueOf(zArr[0] ? 1 : 0));
                } else {
                    if (i2 != 5) {
                        return;
                    }
                    zArr[0] = dHResponse.cx();
                    j.this.e.put(s.a("002Eei8j"), Integer.valueOf(zArr[0] ? 1 : 0));
                }
            }
        });
        return zArr[0];
    }

    public boolean a(HashMap<String, Object> hashMap) {
        try {
            List<String> list = (List) ResHelper.forceCast(hashMap.get("j"), null);
            if (list != null && list.size() > 0) {
                boolean z = false;
                for (String str : list) {
                    if (str.contains(",")) {
                        boolean z2 = true;
                        for (String str2 : str.split(",")) {
                            z2 &= a(str2, hashMap);
                        }
                        z |= z2;
                    } else {
                        z |= a(str, hashMap);
                    }
                }
                this.e.put(s.a("0063ej;jBdhdj(f5fi"), Boolean.valueOf(z ? false : true));
                return !z;
            }
        } catch (Throwable th) {
            MobLog.getInstance().e(th);
        }
        this.e.put(s.a("006Qej*jKdhdj)f:fi"), Boolean.TRUE);
        return true;
    }

    private boolean b(final ArrayList<Boolean> arrayList, final List<String> list) {
        DH.RequestBuilder requester = DH.requester(MobSDK.getContext());
        if (list == null || list.size() == 0) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            requester.isPackageInstalled(it.next());
        }
        final boolean[] zArr = {false};
        requester.request(new DH.DHResponder() { // from class: com.mob.commons.j.4
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                for (int i = 0; i < list.size(); i++) {
                    boolean isPackageInstalled = dHResponse.isPackageInstalled(i);
                    arrayList.add(Boolean.valueOf(isPackageInstalled));
                    boolean[] zArr2 = zArr;
                    zArr2[0] = isPackageInstalled | zArr2[0];
                    if (zArr2[0]) {
                        return;
                    }
                }
            }
        });
        return zArr[0];
    }

    private boolean a(String str, HashMap<String, Object> hashMap) {
        boolean z;
        if (TextUtils.equals(str, "a")) {
            z = ((Integer) ResHelper.forceCast(hashMap.get("a"), 0)).intValue() == 1 && d();
            this.f266f.put("a", Boolean.valueOf(z));
            return z;
        }
        if (TextUtils.equals(str, "p")) {
            List<String> list = (List) ResHelper.forceCast(hashMap.get("p"), null);
            ArrayList<Boolean> arrayList = new ArrayList<>();
            boolean b2 = b(arrayList, list);
            this.f266f.put("p", arrayList);
            return b2;
        }
        if (TextUtils.equals(str, "fp")) {
            List<String> list2 = (List) ResHelper.forceCast(hashMap.get("fp"), null);
            ArrayList<Boolean> arrayList2 = new ArrayList<>();
            boolean b3 = b(arrayList2, list2);
            this.f266f.put("fp", arrayList2);
            return b3;
        }
        if (TextUtils.equals(str, "s")) {
            boolean a = a(new ArrayList<>(), (List<String>) ResHelper.forceCast(hashMap.get("s"), null));
            this.f266f.put("s", Boolean.valueOf(a));
            return a;
        }
        if (TextUtils.equals(str, "fs")) {
            boolean a2 = a(new ArrayList<>(), (List<String>) ResHelper.forceCast(hashMap.get("fs"), null));
            this.f266f.put("fs", Boolean.valueOf(a2));
            return a2;
        }
        if (TextUtils.equals(str, "d")) {
            z = ((Integer) ResHelper.forceCast(hashMap.get("d"), 0)).intValue() == 1 && com.mob.tools.b.c.a(MobSDK.getContext()).d().aw();
            this.f266f.put("d", Boolean.valueOf(z));
            return z;
        }
        if (!TextUtils.equals(str, "bl")) {
            return false;
        }
        boolean b4 = b((String) ResHelper.forceCast(hashMap.get("bl"), ""));
        this.f266f.put("bl", Boolean.valueOf(b4));
        return b4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(Context context) {
        Locale locale = context.getResources().getConfiguration().locale;
        return locale.getLanguage().startsWith("zh") && TextUtils.equals(locale.getCountry(), "CN");
    }

    private boolean a(ArrayList<Boolean> arrayList, final List<String> list) {
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        if (list != null && list.size() > 0) {
            DH.RequestBuilder requester = DH.requester(MobSDK.getContext());
            for (int i = 0; i < list.size(); i++) {
                requester.queryIntentServices(new Intent(list.get(i)), 0);
            }
            requester.request(new DH.DHResponder() { // from class: com.mob.commons.j.3
                @Override // com.mob.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) {
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        List<ResolveInfo> queryIntentServices = dHResponse.queryIntentServices(i2);
                        if (queryIntentServices != null && queryIntentServices.size() > 0) {
                            linkedBlockingQueue.offer(Boolean.TRUE);
                        }
                    }
                    linkedBlockingQueue.offer(Boolean.FALSE);
                }
            });
        }
        try {
            Boolean bool = (Boolean) linkedBlockingQueue.poll(150L, TimeUnit.MILLISECONDS);
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public void a(HashMap<String, Object> hashMap, HashMap<String, Object> hashMap2, HashMap<String, Object> hashMap3) {
        try {
            Object obj = this.e.get(s.a("006fNdfdhdjTf5fi"));
            Boolean bool = Boolean.FALSE;
            boolean booleanValue = ((Boolean) ResHelper.forceCast(obj, bool)).booleanValue();
            boolean booleanValue2 = ((Boolean) ResHelper.forceCast(this.e.get(s.a("006Fej-j,dhdjUfSfi")), bool)).booleanValue();
            HashMap hashMap4 = new HashMap(4);
            hashMap4.put(s.a("003ZdjYf[fi"), Boolean.valueOf(booleanValue));
            hashMap4.put(s.a("003>djdidc"), ResHelper.forceCast(hashMap.get(s.a("003>djdidc")), null));
            if (!booleanValue && hashMap2 != null) {
                hashMap4.put(s.a("003Wfididc"), ResHelper.forceCast(hashMap2.get(s.a("003Wfididc")), null));
            } else {
                hashMap4.put(s.a("003:fididc"), ResHelper.forceCast(hashMap.get(s.a("003:fididc")), null));
            }
            this.e.put(s.a("006f)dfdhdj2f7fi"), HashonHelper.fromHashMap(hashMap4));
            if (booleanValue) {
                HashMap hashMap5 = new HashMap(4);
                hashMap5.put(s.a("0031dj'f2fi"), Boolean.valueOf(booleanValue2));
                hashMap5.put(s.a("003Zdjdidc"), ResHelper.forceCast(hashMap.get(s.a("003Zdjdidc")), null));
                if (!booleanValue2 && hashMap3 != null) {
                    hashMap5.put(s.a("0030fididc"), ResHelper.forceCast(hashMap3.get(s.a("0030fididc")), null));
                } else {
                    hashMap5.put(s.a("0038fididc"), ResHelper.forceCast(hashMap.get(s.a("0038fididc")), null));
                }
                hashMap5.putAll(this.f266f);
                this.e.put(s.a("006[ejHjXdhdj;f$fi"), HashonHelper.fromHashMap(hashMap5));
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }
}
