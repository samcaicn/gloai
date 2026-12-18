package com.ss.videoarch.a.d_;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.SystemHookUtils;
import com.ss.videoarch.a.d_.b;
import com.ss.videoarch.a.d_.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.text.Normalizer;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: DnsHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class a {
    private static volatile long k;
    public volatile String a;
    private final ExecutorService b;
    private final com.ss.videoarch.a.d c;

    /* renamed from: d, reason: collision with root package name */
    private Context f1291d;

    /* renamed from: e, reason: collision with root package name */
    private Future f1292e;

    /* renamed from: f, reason: collision with root package name */
    private volatile boolean f1293f;

    /* renamed from: g, reason: collision with root package name */
    private String f1294g;
    private volatile boolean h;
    private volatile InterfaceC0055a i;
    private int j;

    /* compiled from: DnsHelper.java */
    /* renamed from: com.ss.videoarch.a.d_.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface InterfaceC0055a {
        void a(String str, String str2, com.ss.videoarch.a.a_.a aVar, boolean z);
    }

    static /* synthetic */ void a(a aVar, String str, List list) {
        aVar.a(str, (List<String>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DnsHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b {
        int a;
        int b;
        int c;

        b(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    private String e(String str) {
        return String.format("https://%s/q?host=%s", this.f1294g, str);
    }

    public a(Context context, ExecutorService executorService, com.ss.videoarch.a.d dVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, "com.byted.broadcast.lite");
        com.ss.videoarch.a.d dVar2 = (com.ss.videoarch.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.ss.videoarch.a.d_.class, "com.byted.broadcast.lite");
        this.f1293f = false;
        this.f1294g = null;
        this.h = false;
        this.j = 600000;
        this.f1291d = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.b = executorService2;
        this.c = dVar2;
    }

    public void a(boolean z, String str) {
        this.f1293f = (!z || this.c == null || TextUtils.isEmpty(str) || str.equals("null")) ? false : true;
        this.f1294g = str;
        Log.i("DnsHelper", this.f1293f + this.f1294g);
    }

    public void a(String str, List<String> list, InterfaceC0055a interfaceC0055a) {
        String str2;
        int i;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        InterfaceC0055a interfaceC0055a2 = (InterfaceC0055a) ZeusTransformUtils.wrapperContextForParams(interfaceC0055a, InterfaceC0055a.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str) || interfaceC0055a2 == null) {
            return;
        }
        if (this.b == null) {
            throw new IllegalStateException("mExecutor should not be null");
        }
        boolean z = this.f1293f;
        a();
        this.i = interfaceC0055a2;
        boolean z2 = false;
        NetworkInfo a = d.a(this.f1291d);
        if (a == null || !a.isAvailable()) {
            str2 = null;
            i = -1;
        } else {
            i = a.getType();
            str2 = SystemHookUtils.getNetExtraInfo(a, "com.byted.broadcast.lite");
        }
        int c = com.ss.videoarch.a.d_.b.a().c();
        boolean z3 = true;
        if (i == -1) {
            Log.d("DnsHelper", "start: NetWork may have some problems");
        } else if (i == c) {
            String d2 = com.ss.videoarch.a.d_.b.a().d();
            if (str2 == null ? d2 != null : !(d2 != null && str2.equals(d2))) {
                z2 = true;
            }
            z3 = z2;
        }
        if (z3) {
            com.ss.videoarch.a.d_.b.a().b();
            com.ss.videoarch.a.d_.b.a().d(str2);
            com.ss.videoarch.a.d_.b.a().a(i);
        }
        b.a a2 = com.ss.videoarch.a.d_.b.a().a(str);
        if (a2 != null && System.currentTimeMillis() - a2.b <= this.j && !a2.c) {
            try {
                list2.addAll(com.ss.videoarch.a.d_.b.a().b(str));
            } catch (Exception e2) {
                com.ss.videoarch.a.a_.d.d("DnsHelper", e2.toString());
            }
            a(this.f1293f, str, a2.a, null, false);
            return;
        }
        if (!this.b.isShutdown()) {
            this.f1292e = this.b.submit(new Runnable(this, z, str, list2) { // from class: com.ss.videoarch.a.d_.a.1
                final /* synthetic */ boolean a;
                final /* synthetic */ String b;
                final /* synthetic */ List c;

                /* renamed from: d, reason: collision with root package name */
                final /* synthetic */ a f1295d;

                {
                    List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
                    this.f1295d = this;
                    this.c = list3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (this.a) {
                        this.f1295d.f(this.b);
                    } else {
                        a.a(this.f1295d, this.b, this.c);
                    }
                }
            });
        } else {
            a(false, str, null, null, false);
        }
    }

    public void a() {
        this.i = null;
        Future future = this.f1292e;
        if (future == null || future.isDone()) {
            return;
        }
        this.f1292e.cancel(true);
        this.f1292e = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, String str, String str2, com.ss.videoarch.a.a_.a aVar, boolean z2) {
        a(z, str, str2, (List<String>) null, aVar, z2);
    }

    private void a(boolean z, String str, String str2, List<String> list, com.ss.videoarch.a.a_.a aVar, boolean z2) {
        InterfaceC0055a interfaceC0055a;
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (this.f1293f != z || (interfaceC0055a = this.i) == null) {
            return;
        }
        if (z2 && str2 != null) {
            b.a aVar2 = new b.a();
            aVar2.b = System.currentTimeMillis();
            aVar2.a = str2;
            aVar2.c = false;
            com.ss.videoarch.a.d_.b.a().a(str, aVar2);
            com.ss.videoarch.a.d_.b.a().a(str, list2);
        }
        interfaceC0055a.a(str, str2, aVar, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(final String str) {
        e.a(this.c, e(str), this.f1294g, new e.a() { // from class: com.ss.videoarch.a.d_.a.2
            @Override // com.ss.videoarch.a.d_.e.a
            public void a(JSONObject jSONObject) {
                JSONArray optJSONArray = jSONObject.optJSONArray("ips");
                if (optJSONArray == null || optJSONArray.length() == 0) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("host", str);
                    a.this.a(true, str, null, new com.ss.videoarch.a.a_.a(-100011, "http dns response ip empty", hashMap), true);
                    return;
                }
                String str2 = null;
                try {
                    str2 = optJSONArray.getString(0);
                } catch (Exception e2) {
                    Log.d("DnsHelper", e2.toString());
                }
                a.this.a(true, str, str2, null, true);
            }

            @Override // com.ss.videoarch.a.d_.e.a
            public void a(com.ss.videoarch.a.a_.a aVar) {
                a.this.a(true, str, null, aVar, true);
            }
        });
    }

    private void a(String str, List<String> list) {
        InetAddress inetAddress;
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            if (allByName == null || allByName.length <= 0) {
                inetAddress = null;
            } else {
                inetAddress = allByName[0];
                for (InetAddress inetAddress2 : allByName) {
                    String hostAddress = inetAddress2.getHostAddress();
                    if (list2 != null) {
                        list2.add(hostAddress);
                    }
                }
            }
            if (inetAddress == null) {
                a(false, str, null, new com.ss.videoarch.a.a_.a(-100010, "", null), true);
                return;
            }
            String hostAddress2 = inetAddress.getHostAddress();
            if (ZeusTransformUtils.instanceOf(inetAddress, Inet6Address.class)) {
                hostAddress2 = String.format("[%s]", hostAddress2);
            }
            a(false, str, hostAddress2, list2, (com.ss.videoarch.a.a_.a) null, true);
        } catch (UnknownHostException e2) {
            Log.e("DnsHelper", "UnknownHostException :" + e2);
            HashMap hashMap = new HashMap();
            hashMap.put("reason", "Unknown host name");
            hashMap.put("host", str);
            hashMap.put("exception", e2.toString());
            a(false, str, null, new com.ss.videoarch.a.a_.a(-100010, "Unknown Host", hashMap), true);
        }
    }

    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return null;
        }
        b g2 = g(str);
        boolean startsWith = str.startsWith("http");
        if (b(str2)) {
            str2 = String.format("[%s]", str2);
        }
        String str3 = str.substring(0, g2.a) + str2;
        int i = g2.b;
        if (g2.c != -1) {
            str3 = str3 + str.substring(g2.b, g2.c);
            i = g2.c;
        }
        if (!startsWith) {
            str3 = str3 + "/" + c(str);
        }
        return str3 + str.substring(i);
    }

    public static String a(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return null;
        }
        b a = a(str, z);
        str.startsWith("http");
        String str3 = str.substring(0, a.a) + str2;
        int i = a.b;
        if (a.c != -1) {
            str3 = str3 + str.substring(a.b, a.c);
            i = a.c;
        }
        return str3 + str.substring(i);
    }

    public static boolean a(String str) {
        Pattern compile = Pattern.compile("(([0-9])|([1-9]\\d)|(([1]\\d{2})|(([2][0-4]\\d)|([2][5][0-5]))))(.(([0-9])|([1-9]\\d)|(([1]\\d{2})|(([2][0-4]\\d)|([2][5][0-5]))))){3}");
        if (TextUtils.isEmpty(str)) {
            Log.i("DnsHelper", "IP address is null");
            return false;
        }
        return compile.matcher(Normalizer.normalize(str, Normalizer.Form.NFKC)).matches();
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.d("DnsHelper", "IP address is null");
            return false;
        }
        return Pattern.compile("(^((([0-9A-Fa-f]{1,4}:){7}(([0-9A-Fa-f]{1,4}){1}|:))|(([0-9A-Fa-f]{1,4}:){6}((:[0-9A-Fa-f]{1,4}){1}|((22[0-3]|2[0-1][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})([.](25[0-5]|2[0-4][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})){3})|:))|(([0-9A-Fa-f]{1,4}:){5}((:[0-9A-Fa-f]{1,4}){1,2}|:((22[0-3]|2[0-1][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})([.](25[0-5]|2[0-4][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})){3})|:))|(([0-9A-Fa-f]{1,4}:){4}((:[0-9A-Fa-f]{1,4}){1,3}|:((22[0-3]|2[0-1][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})([.](25[0-5]|2[0-4][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})){3})|:))|(([0-9A-Fa-f]{1,4}:){3}((:[0-9A-Fa-f]{1,4}){1,4}|:((22[0-3]|2[0-1][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})([.](25[0-5]|2[0-4][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})){3})|:))|(([0-9A-Fa-f]{1,4}:){2}((:[0-9A-Fa-f]{1,4}){1,5}|:((22[0-3]|2[0-1][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})([.](25[0-5]|2[0-4][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})){3})|:))|(([0-9A-Fa-f]{1,4}:){1}((:[0-9A-Fa-f]{1,4}){1,6}|:((22[0-3]|2[0-1][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})([.](25[0-5]|2[0-4][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})){3})|:))|(:((:[0-9A-Fa-f]{1,4}){1,7}|(:[fF]{4}){0,1}:((22[0-3]|2[0-1][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})([.](25[0-5]|2[0-4][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})){3})|:)))$)").matcher(Normalizer.normalize(str, Normalizer.Form.NFKC)).matches();
    }

    public static String c(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        b g2 = g(str);
        return str.substring(g2.a, g2.b);
    }

    private static b g(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        int indexOf = str.indexOf("://") + 3;
        int length = str.length();
        int i = indexOf;
        int i2 = -1;
        while (indexOf < length) {
            char charAt = str.charAt(indexOf);
            if (charAt == '#' || charAt == '/') {
                break;
            }
            if (charAt == ':') {
                i2 = indexOf;
            } else {
                if (charAt == '?') {
                    break;
                }
                if (charAt == '@') {
                    i = indexOf + 1;
                }
            }
            indexOf++;
        }
        if (i2 == -1) {
            i2 = indexOf;
        }
        return new b(i, i2, indexOf);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x003a, code lost:
    
        if (r8 == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.ss.videoarch.a.d_.a.b a(java.lang.String r7, boolean r8) {
        /*
            if (r7 == 0) goto L4c
            int r0 = r7.length()
            if (r0 != 0) goto L9
            goto L4c
        L9:
            java.lang.String r0 = "://"
            int r0 = r7.indexOf(r0)
            int r0 = r0 + 3
            int r1 = r7.length()
            r2 = -1
            r3 = r0
            r4 = -1
        L18:
            if (r0 >= r1) goto L43
            char r5 = r7.charAt(r0)
            r6 = 35
            if (r5 == r6) goto L43
            r6 = 47
            if (r5 == r6) goto L43
            r6 = 58
            if (r5 == r6) goto L3a
            r6 = 93
            if (r5 == r6) goto L3d
            r6 = 63
            if (r5 == r6) goto L43
            r6 = 64
            if (r5 == r6) goto L37
            goto L40
        L37:
            int r3 = r0 + 1
            goto L40
        L3a:
            if (r8 != 0) goto L3d
            goto L3f
        L3d:
            if (r8 == 0) goto L40
        L3f:
            r4 = r0
        L40:
            int r0 = r0 + 1
            goto L18
        L43:
            if (r4 != r2) goto L46
            r4 = r0
        L46:
            com.ss.videoarch.a.d_.a$b r7 = new com.ss.videoarch.a.d_.a$b
            r7.<init>(r3, r4, r0)
            return r7
        L4c:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.a.d_.a.a(java.lang.String, boolean):com.ss.videoarch.a.d_.a$b");
    }

    public static boolean d(String str) {
        if (str == null || str.length() < 7 || str.length() > 15 || "".equals(str)) {
            return false;
        }
        return Pattern.compile("([1-9]|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])(\\\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5]){3}").matcher(str).find();
    }

    public void b() {
        if (SystemClock.elapsedRealtime() - k < 300000) {
            return;
        }
        this.b.submit(new Runnable() { // from class: com.ss.videoarch.a.d_.a.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    InetAddress byName = InetAddress.getByName("whoami.akamai.net");
                    if (byName != null) {
                        a.this.a = byName.getHostAddress();
                        long unused = a.k = SystemClock.elapsedRealtime();
                        com.ss.videoarch.a.a_.d.a("DnsHelper", "update dns server ip:" + a.this.a);
                    }
                } catch (UnknownHostException unused2) {
                }
            }
        });
    }

    public String c() {
        b();
        return this.a;
    }
}
