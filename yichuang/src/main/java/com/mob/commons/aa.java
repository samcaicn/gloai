package com.mob.commons;

import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class aa {
    public static final String[] a = {s.a("008=elfkfdgjgielflic"), s.a("006Aelhcelelflic"), s.a("007Shcghfjfeeeegic"), s.a("007Dhcghfjglekelfk"), s.a("009 elgiedgkgigjeegcil"), s.a("008Qhcghfjfdflelflic"), s.a("008Uhcghfjidekfdgjfl")};
    private static AtomicBoolean b = new AtomicBoolean(false);
    private static AtomicBoolean c = new AtomicBoolean(false);
    private static final HashMap<String, MobProduct> d = new HashMap<>();

    public static void a() {
        g();
        z.c.execute(new com.mob.tools.utils.i() { // from class: com.mob.commons.aa.1
            @Override // com.mob.tools.utils.i
            public void a() {
                MobLog.getInstance().d("init sks start", new Object[0]);
                aa.b();
                MobLog.getInstance().d("init sks over", new Object[0]);
            }
        });
    }

    public static ArrayList<MobProduct> b() {
        ArrayList<MobProduct> arrayList;
        HashMap<String, MobProduct> hashMap = d;
        synchronized (hashMap) {
            if (x.h() && b.compareAndSet(false, true)) {
                hashMap.putAll(h());
            }
            arrayList = new ArrayList<>();
            arrayList.addAll(hashMap.values());
        }
        return arrayList;
    }

    public static synchronized String c() {
        String a2;
        synchronized (aa.class) {
            a2 = a(b(), 0);
        }
        return a2;
    }

    public static synchronized String d() {
        String a2;
        synchronized (aa.class) {
            a2 = a(b(), 1);
        }
        return a2;
    }

    public static synchronized String e() {
        String a2;
        synchronized (aa.class) {
            a2 = a(b(), 2);
        }
        return a2;
    }

    public static synchronized String f() {
        String a2;
        synchronized (aa.class) {
            a2 = a(b(), 3);
        }
        return a2;
    }

    private static void g() {
        if (x.h() && c.compareAndSet(false, true)) {
            try {
                MOBLINK moblink = new MOBLINK();
                if (moblink instanceof MobProduct) {
                    moblink.getProductTag();
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static HashMap<String, MobProduct> h() {
        Class<?> cls;
        HashMap<String, MobProduct> hashMap = new HashMap<>();
        for (Object obj : t.a) {
            try {
                if (obj instanceof String) {
                    cls = Class.forName(String.valueOf(obj).trim());
                } else {
                    cls = (Class) obj;
                }
                if (MobProduct.class.isAssignableFrom(cls) && !MobProduct.class.equals(cls)) {
                    MobProduct mobProduct = (MobProduct) cls.newInstance();
                    String productTag = mobProduct.getProductTag();
                    String[] strArr = a;
                    int length = strArr.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            String str = strArr[i];
                            if (str.equals(productTag)) {
                                hashMap.put(str, mobProduct);
                                break;
                            }
                            i++;
                        }
                    }
                } else {
                    cls.newInstance();
                }
            } catch (Throwable unused) {
            }
        }
        return hashMap;
    }

    public static void a(MobProduct mobProduct) {
        HashMap<String, MobProduct> hashMap = d;
        synchronized (hashMap) {
            if (mobProduct != null) {
                if (!hashMap.containsKey(mobProduct.getProductTag())) {
                    hashMap.put(mobProduct.getProductTag(), mobProduct);
                }
            }
        }
    }

    private static synchronized String a(final ArrayList<MobProduct> arrayList, final int i) {
        String str;
        synchronized (aa.class) {
            final String[] strArr = {""};
            DH.RequestBuilder carrier = DH.requester(MobSDK.getContext()).getMIUIVersion().getDetailNetworkTypeForStatic().getCarrier();
            if (x.b() && i != 3) {
                carrier.getDeviceKey();
            } else {
                carrier.getDeviceKeyFromCache(true);
            }
            carrier.request(new DH.DHResponder() { // from class: com.mob.commons.aa.2
                @Override // com.mob.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) {
                    String deviceKeyFromCache;
                    String str2;
                    String str3;
                    String str4 = "";
                    String encode = TextUtils.isEmpty(DH.SyncMtd.getPackageName()) ? "" : URLEncoder.encode(DH.SyncMtd.getPackageName(), "utf-8");
                    String encode2 = TextUtils.isEmpty(DH.SyncMtd.getAppVersionName()) ? "" : URLEncoder.encode(DH.SyncMtd.getAppVersionName(), "utf-8");
                    String encode3 = TextUtils.isEmpty(DH.SyncMtd.getManufacturer()) ? "" : URLEncoder.encode(DH.SyncMtd.getManufacturer(), "utf-8");
                    String encode4 = TextUtils.isEmpty(DH.SyncMtd.getModel()) ? "" : URLEncoder.encode(DH.SyncMtd.getModel(), "utf-8");
                    String encode5 = TextUtils.isEmpty(dHResponse.getMIUIVersion()) ? "" : URLEncoder.encode(dHResponse.getMIUIVersion(), "utf-8");
                    String encode6 = TextUtils.isEmpty(DH.SyncMtd.getOSVersionName()) ? "" : URLEncoder.encode(DH.SyncMtd.getOSVersionName(), "utf-8");
                    HashMap<String, Object> b2 = s.a().b();
                    String str5 = s.a("004Jfdglgl[l") + encode + ";" + encode2;
                    String str6 = s.a("012_elilel=lJfd.eFdcdjdkdidcjg") + DH.SyncMtd.getOSVersionInt() + ";" + encode6;
                    if (x.b() && i != 3) {
                        deviceKeyFromCache = dHResponse.getDeviceKey();
                    } else {
                        deviceKeyFromCache = dHResponse.getDeviceKeyFromCache(new int[0]);
                    }
                    String str7 = s.a("004-elfleeIl") + deviceKeyFromCache;
                    String str8 = s.a("0038gchc=l") + encode3 + ";" + encode4;
                    if (!TextUtils.isEmpty(encode5)) {
                        str8 = str8 + ";" + encode5;
                    }
                    String str9 = s.a("003JeggiSl") + dHResponse.getDetailNetworkTypeForStatic() + ";" + dHResponse.getCarrier();
                    String str10 = s.a("005Jfe=deKejTl") + Locale.getDefault().toString().replace(s.a("0027hkdj"), "-");
                    String str11 = s.a("0047edfegkOl") + MobSDK.SDK_VERSION_CODE;
                    String a2 = s.a("004Velflic1l");
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            try {
                                MobProduct mobProduct = (MobProduct) arrayList.get(i2);
                                if (i2 != 0) {
                                    str3 = str4;
                                    try {
                                        a2 = a2 + ",";
                                    } catch (Throwable unused) {
                                    }
                                } else {
                                    str3 = str4;
                                }
                                try {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(a2);
                                    String str12 = a2;
                                    try {
                                        sb.append(mobProduct.getProductTag());
                                        sb.append(";");
                                        sb.append(mobProduct.getSdkver());
                                        sb.append(";");
                                        sb.append(b2.get(mobProduct.getProductTag()));
                                        a2 = sb.toString();
                                    } catch (Throwable unused2) {
                                        a2 = str12;
                                    }
                                } catch (Throwable unused3) {
                                }
                            } catch (Throwable unused4) {
                                str3 = str4;
                            }
                            i2++;
                            str4 = str3;
                        }
                    }
                    String str13 = str4;
                    String str14 = CSCenter.getInstance().isCusControllerNotNull() ? "DC/7" : "DC/2";
                    int i3 = i;
                    if (i3 == 1) {
                        str14 = "DC/[DC]";
                    } else if (i3 == 2) {
                        str14 = "DC/[DC2]";
                    }
                    String timezone = DH.SyncMtd.getTimezone();
                    if (TextUtils.isEmpty(timezone)) {
                        str2 = str13;
                    } else {
                        str2 = s.a("003Cfcijdh") + timezone;
                    }
                    String c2 = ac.a().c();
                    String str15 = "TID/";
                    if (!TextUtils.isEmpty(c2)) {
                        str15 = "TID/" + c2;
                    }
                    int a3 = com.mob.commons.cc.a.a();
                    String str16 = "SVM/" + a3;
                    if (com.mob.tools.b_.d.c()) {
                        if (!s.a("004!elflic9l").equals(a2)) {
                            a2 = a2 + ",";
                        }
                        a2 = a2 + "CS;" + a3;
                    }
                    String str17 = "RD/";
                    String f2 = y.a().f();
                    if (!TextUtils.isEmpty(f2)) {
                        str17 = "RD/" + f2;
                    }
                    strArr[0] = str5 + " " + str6 + " " + str7 + " " + str8 + " " + str9 + " " + str10 + " " + str11 + " " + a2 + " " + str14 + " " + str2 + " " + str15 + " " + str16 + " " + str17;
                }
            });
            str = strArr[0];
        }
        return str;
    }
}
