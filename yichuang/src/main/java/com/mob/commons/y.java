package com.mob.commons;

import android.content.pm.ApplicationInfo;
import android.media.MediaDrm;
import android.os.Build;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.commons.a_;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class y {
    private static volatile y e;

    /* renamed from: f, reason: collision with root package name */
    private HashMap<String, Integer> f272f;
    private volatile String a = null;
    private volatile String b = null;
    private volatile String c = null;
    private volatile String d = null;
    private final byte[] g = new byte[0];
    private final byte[] h = new byte[0];

    private y() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            HashMap hashMap = (HashMap) ab.a().a("key_drds");
            if (hashMap == null) {
                hashMap = new HashMap();
            }
            if (hashMap.containsKey(str)) {
                int intValue = ((Integer) hashMap.get(str)).intValue();
                if (intValue < 100000) {
                    hashMap.put(str, Integer.valueOf(intValue + 1));
                }
            } else {
                hashMap.put(str, 1);
            }
            ArrayList<Map.Entry> arrayList = new ArrayList(hashMap.entrySet());
            Collections.sort(arrayList, new Comparator<Map.Entry<String, Integer>>() { // from class: com.mob.commons.y.2
                @Override // java.util.Comparator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public int compare(Map.Entry<String, Integer> entry, Map.Entry<String, Integer> entry2) {
                    return entry2.getValue().compareTo(entry.getValue());
                }
            });
            for (int size = arrayList.size(); size > 7; size--) {
                arrayList.remove(size - 1);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : arrayList) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            ab.a().a("key_drds", linkedHashMap);
            this.f272f = new LinkedHashMap();
            int min = Math.min(3, arrayList.size());
            for (int i = 0; i < min; i++) {
                Map.Entry entry2 = (Map.Entry) arrayList.get(i);
                this.f272f.put(entry2.getKey(), entry2.getValue());
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }

    private String j() {
        if (!TextUtils.isEmpty(h())) {
            return "12" + c(h());
        }
        if (!TextUtils.isEmpty(g())) {
            return "22" + c(g());
        }
        if (!TextUtils.isEmpty(l())) {
            return "32" + c(this.d);
        }
        return "42" + c(UUID.randomUUID().toString());
    }

    private String k() {
        if (!TextUtils.isEmpty(h())) {
            return "12" + c(h());
        }
        return "42" + c(UUID.randomUUID().toString());
    }

    private String l() {
        DH.requester(MobSDK.getContext()).getOD().request(new DH.DHResponder() { // from class: com.mob.commons.y.1
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                String od = dHResponse.getOD();
                List<String> asList = Arrays.asList("00000000-0000-0000-0000-000000000000", "00000000000000000000000000000000");
                a.c i = ab.a().i();
                if (i != null && i.d() != null) {
                    asList = i.d();
                }
                if (TextUtils.isEmpty(od) || asList.contains(od)) {
                    return;
                }
                y.this.d = od;
            }
        });
        return this.d;
    }

    private String m() {
        if (Build.VERSION.SDK_INT < 18) {
            return null;
        }
        final String[] strArr = {null};
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        z.c.execute(new com.mob.tools.utils.i() { // from class: com.mob.commons.y.3
            @Override // com.mob.tools.utils.i
            public void a() {
                int i = Build.VERSION.SDK_INT;
                long currentTimeMillis = System.currentTimeMillis();
                String a = com.mob.commons.a_.l.a("061h)fjkgeeiigiiiEg)fgjlik4gdRemeeThCiigj?dgKfgedimemejfkejggjliikgjlieem0j3fkfj2dRfjijggKdWggemelgjfkijedifigif-d%iiigigjljl?d'iggi");
                UUID uuid = new UUID(-1301668207276963122L, -6645017420763422227L);
                MediaDrm mediaDrm = null;
                try {
                    try {
                        MediaDrm mediaDrm2 = new MediaDrm(uuid);
                        try {
                            com.mob.tools.a_.d.a(MobSDK.getContext()).a(mediaDrm2.getClass(), mediaDrm2, com.mob.commons.a_.l.a("012fej]ejeeFgVeigj8gj:ehFk"), new Class[]{Object.class, byte[].class, String.class}, new Object[]{new WeakReference(mediaDrm2), y.this.a(uuid), a}, (Object[]) null);
                            byte[] propertyByteArray = mediaDrm2.getPropertyByteArray(com.mob.commons.a_.l.a("014EedPgHeeejYdg5fl=f;ejefehTg$ffed"));
                            strArr[0] = Data.byteToHex(propertyByteArray, 0, propertyByteArray.length);
                            MobLog.getInstance().d("rddd wv c " + (System.currentTimeMillis() - currentTimeMillis), new Object[0]);
                            countDownLatch.countDown();
                            if (i >= 28) {
                                mediaDrm2.close();
                            } else {
                                mediaDrm2.release();
                            }
                        } catch (Throwable th) {
                            th = th;
                            mediaDrm = mediaDrm2;
                            try {
                                MobLog.getInstance().d(th);
                                countDownLatch.countDown();
                                if (i >= 28) {
                                    if (mediaDrm != null) {
                                        mediaDrm.close();
                                    }
                                } else if (mediaDrm != null) {
                                    mediaDrm.release();
                                }
                            } catch (Throwable th2) {
                                try {
                                    countDownLatch.countDown();
                                    if (i >= 28) {
                                        if (mediaDrm != null) {
                                            mediaDrm.close();
                                        }
                                    } else if (mediaDrm != null) {
                                        mediaDrm.release();
                                    }
                                    throw th2;
                                } catch (Throwable th3) {
                                    MobLog.getInstance().d(th3);
                                    throw th2;
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        MobLog.getInstance().d(th4);
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            }
        });
        countDownLatch.await(3L, TimeUnit.SECONDS);
        return strArr[0];
    }

    private String n() {
        int i = Build.VERSION.SDK_INT;
        final String[] strArr = new String[1];
        if (b.a(com.mob.commons.a_.l.a("003ehh"))) {
            try {
                strArr[0] = ab.a().b("key_pddt", (String) null);
                if (!TextUtils.isEmpty(strArr[0])) {
                    long b = ab.a().b("key_lgpdt", 0L);
                    long j = 604800000;
                    try {
                        j = Long.parseLong(String.valueOf(b.a(com.mob.commons.a_.l.a("006IgjfdgjfkBek"), 604800))) * 1000;
                    } catch (Throwable unused) {
                    }
                    if (System.currentTimeMillis() - b < j) {
                        MobLog.getInstance().d("rddd che p useable", new Object[0]);
                        return strArr[0];
                    }
                }
                if ((com.mob.commons.a_.l.a("004Geeejeeel").equalsIgnoreCase(DH.SyncMtd.getManufacturer()) && i <= 25) || (com.mob.commons.a_.l.a("006iRehOePghYgUej").equalsIgnoreCase(DH.SyncMtd.getManufacturer()) && i <= 22)) {
                    return null;
                }
                final List<String> o = o();
                if (!o.isEmpty()) {
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    final StringBuilder sb = new StringBuilder();
                    DH.RequestBuilder requester = DH.requester(MobSDK.getContext());
                    Iterator<String> it = o.iterator();
                    while (it.hasNext()) {
                        requester.getAInfoForPkg(it.next(), 1);
                    }
                    requester.request(new DH.DHResponder() { // from class: com.mob.commons.y.4
                        @Override // com.mob.tools.utils.DH.DHResponder
                        public void onResponse(DH.DHResponse dHResponse) {
                            int i2 = 0;
                            for (int i3 = 0; i3 < o.size(); i3++) {
                                try {
                                    ApplicationInfo aInfoForPkg = dHResponse.getAInfoForPkg(i3);
                                    if (aInfoForPkg != null) {
                                        sb.append((String) o.get(i3));
                                        sb.append(com.mob.tools.c_.a(aInfoForPkg, (String) o.get(i3)));
                                        i2++;
                                    }
                                } finally {
                                    countDownLatch.countDown();
                                }
                            }
                            if (i2 > 0) {
                                StringBuilder sb2 = sb;
                                String str = Build.BRAND;
                                Locale locale = Locale.ROOT;
                                sb2.append(str.toUpperCase(locale));
                                sb2.append(Build.MODEL.toUpperCase(locale));
                                sb2.append(Build.MANUFACTURER.toUpperCase(locale));
                                sb.append(i2);
                                strArr[0] = Data.MD5(sb.toString());
                                ab.a().a("key_pddt", strArr[0]);
                                ab.a().a("key_lgpdt", System.currentTimeMillis());
                            }
                        }
                    });
                    try {
                        countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                    } catch (Throwable unused2) {
                    }
                }
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        return strArr[0];
    }

    private List<String> o() {
        final ArrayList arrayList = new ArrayList();
        DH.requester(MobSDK.getContext()).getSA().request(new DH.DHResponder() { // from class: com.mob.commons.y.5
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                if (dHResponse.getSA() == null || dHResponse.getSA().isEmpty()) {
                    return;
                }
                Iterator<HashMap<String, String>> it = dHResponse.getSA().iterator();
                while (it.hasNext()) {
                    String str = it.next().get(com.mob.commons.a_.l.a("003kKfifk"));
                    if (str != null && !str.contains("com.google.android") && !str.contains("com.miui.packageinstaller")) {
                        arrayList.add(str);
                    }
                }
                Collections.sort(arrayList);
            }
        });
        return arrayList;
    }

    public String b() {
        return "2";
    }

    public String c() {
        if (TextUtils.isEmpty(this.b)) {
            String b = ab.a().b("key_rdt2", (String) null);
            if (!TextUtils.isEmpty(b)) {
                this.b = b;
            }
        }
        return this.b;
    }

    public boolean d() {
        if (!TextUtils.isEmpty(this.b)) {
            return false;
        }
        synchronized (this) {
            if (!TextUtils.isEmpty(this.b)) {
                return false;
            }
            return TextUtils.isEmpty(ab.a().b("key_rdt2", (String) null));
        }
    }

    public synchronized String e() {
        String c;
        c = c();
        if (TextUtils.isEmpty(c)) {
            c = j();
            this.b = c;
            if (!TextUtils.isEmpty(c)) {
                ab.a().a("key_rdt2", c);
            }
        }
        return c;
    }

    public String f() {
        String c = c();
        if (TextUtils.isEmpty(c)) {
            c = k();
            this.b = c;
            if (!TextUtils.isEmpty(c)) {
                ab.a().a("key_rdt2", c);
            }
        }
        return c;
    }

    public String g() {
        if (TextUtils.isEmpty(this.c)) {
            synchronized (this.h) {
                if (TextUtils.isEmpty(this.c)) {
                    this.c = n();
                }
            }
        }
        return this.c;
    }

    public String h() {
        if (TextUtils.isEmpty(this.a)) {
            synchronized (this.g) {
                if (TextUtils.isEmpty(this.a)) {
                    try {
                        this.a = m();
                        b(this.a);
                    } catch (Throwable th) {
                        MobLog.getInstance().d(th);
                    }
                }
            }
        }
        return this.a;
    }

    public HashMap<String, Integer> i() {
        return this.f272f;
    }

    public static y a() {
        if (e == null) {
            synchronized (y.class) {
                if (e == null) {
                    e = new y();
                }
            }
        }
        return e;
    }

    private String c(String str) {
        StringBuilder sb = new StringBuilder(str);
        String manufacturer = DH.SyncMtd.getManufacturer();
        String model = DH.SyncMtd.getModel();
        if (!TextUtils.isEmpty(manufacturer)) {
            sb.append(manufacturer.trim().toUpperCase());
        }
        if (!TextUtils.isEmpty(model)) {
            sb.append(model.trim().toUpperCase());
        }
        return Data.MD5(sb.toString());
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, this.b)) {
            return;
        }
        MobLog.getInstance().d("rddd saveRD pre is " + this.b + " cur is " + str, new Object[0]);
        ab.a().a("key_rdt2", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] a(UUID uuid) {
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        byte[] bArr = new byte[16];
        for (int i = 0; i < 8; i++) {
            int i2 = (7 - i) * 8;
            bArr[i] = (byte) (mostSignificantBits >>> i2);
            bArr[i + 8] = (byte) (leastSignificantBits >>> i2);
        }
        return bArr;
    }
}
