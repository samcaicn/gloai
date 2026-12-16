package com.monitor.cloudmessage.b;

import java.util.ArrayList;
import java.util.List;

/* compiled from: CloudConstants.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class a {
    public static String a = "data";
    public static String b = "aid";
    public static String c = "x-auth-token";

    /* renamed from: d, reason: collision with root package name */
    public static String f131d = "device_id";

    /* renamed from: e, reason: collision with root package name */
    public static String f132e = "uid";

    /* renamed from: f, reason: collision with root package name */
    public static String f133f = "device_platform";

    /* renamed from: g, reason: collision with root package name */
    public static String f134g = "os";
    public static String h = "os_api";
    public static String i = "channel";
    public static String j = "update_version_code";
    public static String k = "https://";
    public static final String l;
    public static String m;
    public static String n;
    public static final List<String> o;
    public static final List<String> p;
    public static final List<String> q;

    static {
        String str = k + "apmplus.volces.com";
        l = str;
        m = "/monitor/collect/c/cloudcontrol/file";
        n = "/monitor/collect/c/cloudcontrol/get";
        ArrayList arrayList = new ArrayList();
        o = arrayList;
        ArrayList arrayList2 = new ArrayList();
        p = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        q = arrayList3;
        arrayList.add(str + n);
        arrayList2.add(str + m);
        arrayList3.add(str + "/monitor/collect/c/logcollect");
    }
}
