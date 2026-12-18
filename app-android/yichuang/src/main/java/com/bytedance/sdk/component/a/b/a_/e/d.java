package com.bytedance.sdk.component.a.b.a_.e;

import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.util.HttpHost;
import com.bytedance.sdk.component.a.a.s;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Hpack.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class d {
    static final c[] a = {new c(c.f, ""), new c(c.c, "GET"), new c(c.c, "POST"), new c(c.d, "/"), new c(c.d, "/index.html"), new c(c.e, HttpHost.DEFAULT_SCHEME_NAME), new c(c.e, "https"), new c(c.b, "200"), new c(c.b, "204"), new c(c.b, "206"), new c(c.b, "304"), new c(c.b, "400"), new c(c.b, "404"), new c(c.b, "500"), new c("accept-charset", ""), new c("accept-encoding", "gzip, deflate"), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c("age", ""), new c("allow", ""), new c("authorization", ""), new c("cache-control", ""), new c("content-disposition", ""), new c("content-encoding", ""), new c("content-language", ""), new c("content-length", ""), new c("content-location", ""), new c("content-range", ""), new c("content-type", ""), new c(BaseHttpRequestInfo.KEY_COOKIE, ""), new c("date", ""), new c("etag", ""), new c("expect", ""), new c("expires", ""), new c("from", ""), new c("host", ""), new c("if-match", ""), new c("if-modified-since", ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c("link", ""), new c("location", ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c(AppConstants.BUNDLE_REFERER, ""), new c("refresh", ""), new c("retry-after", ""), new c("server", ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c("transfer-encoding", ""), new c("user-agent", ""), new c("vary", ""), new c("via", ""), new c("www-authenticate", "")};
    static final Map<com.bytedance.sdk.component.a.a.f, Integer> b = a();

    /* compiled from: Hpack.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a {
        c[] a;
        int b;
        int c;
        int d;
        private final List<c> e;
        private final com.bytedance.sdk.component.a.a.e f;
        private final int g;
        private int h;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(int i, s sVar) {
            this(i, i, (s) ZeusTransformUtils.wrapperContextForParams(sVar, s.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        a(int i, int i2, s sVar) {
            s sVar2 = (s) ZeusTransformUtils.wrapperContextForParams(sVar, s.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.e = new ArrayList();
            this.a = new c[8];
            this.b = r0.length - 1;
            this.c = 0;
            this.d = 0;
            this.g = i;
            this.h = i2;
            this.f = com.bytedance.sdk.component.a.a.l.a(sVar2);
        }

        private void d() {
            int i = this.h;
            int i2 = this.d;
            if (i < i2) {
                if (i == 0) {
                    e();
                } else {
                    a(i2 - i);
                }
            }
        }

        private void e() {
            Arrays.fill(this.a, (Object) null);
            this.b = this.a.length - 1;
            this.c = 0;
            this.d = 0;
        }

        private int a(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.a.length;
                while (true) {
                    length--;
                    i2 = this.b;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    i -= this.a[length].i;
                    this.d -= this.a[length].i;
                    this.c--;
                    i3++;
                }
                c[] cVarArr = this.a;
                System.arraycopy(cVarArr, i2 + 1, cVarArr, i2 + 1 + i3, this.c);
                this.b += i3;
            }
            return i3;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a() throws IOException {
            while (!this.f.e()) {
                int g = this.f.g() & 255;
                if (g == 128) {
                    throw new IOException("index == 0");
                }
                if ((g & RoomErrorKt.ERROR_CODE_TEEN_MODE) == 128) {
                    b(a(g, RoomErrorKt.ERROR_CODE_SECRET_USER) - 1);
                } else if (g == 64) {
                    g();
                } else if ((g & 64) == 64) {
                    e(a(g, 63) - 1);
                } else if ((g & 32) == 32) {
                    int a = a(g, 31);
                    this.h = a;
                    if (a < 0 || a > this.g) {
                        throw new IOException("Invalid dynamic table size update " + this.h);
                    }
                    d();
                } else if (g == 16 || g == 0) {
                    f();
                } else {
                    d(a(g, 15) - 1);
                }
            }
        }

        public List<c> b() {
            ArrayList arrayList = new ArrayList(this.e);
            this.e.clear();
            return arrayList;
        }

        private void b(int i) throws IOException {
            if (g(i)) {
                this.e.add(d.a[i]);
                return;
            }
            int c = c(i - d.a_.length);
            if (c >= 0) {
                c[] cVarArr = this.a;
                if (c <= cVarArr.length - 1) {
                    this.e.add(cVarArr[c]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private int c(int i) {
            return this.b + 1 + i;
        }

        private void d(int i) throws IOException {
            this.e.add(new c(f(i), c()));
        }

        private void f() throws IOException {
            this.e.add(new c(d.a(c()), c()));
        }

        private void e(int i) throws IOException {
            a(-1, new c(f(i), c()));
        }

        private void g() throws IOException {
            a(-1, new c(d.a(c()), c()));
        }

        private com.bytedance.sdk.component.a.a.f f(int i) {
            if (g(i)) {
                return d.a[i].g;
            }
            return this.a[c(i - d.a_.length)].g;
        }

        private boolean g(int i) {
            return i >= 0 && i <= d.a_.length - 1;
        }

        private void a(int i, c cVar) {
            this.e.add(cVar);
            int i2 = cVar.i;
            if (i != -1) {
                i2 -= this.a[c(i)].i;
            }
            int i3 = this.h;
            if (i2 > i3) {
                e();
                return;
            }
            int a = a((this.d + i2) - i3);
            if (i == -1) {
                int i4 = this.c + 1;
                c[] cVarArr = this.a;
                if (i4 > cVarArr.length) {
                    c[] cVarArr2 = new c[cVarArr.length * 2];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    this.b = this.a.length - 1;
                    this.a = cVarArr2;
                }
                int i5 = this.b;
                this.b = i5 - 1;
                this.a[i5] = cVar;
                this.c++;
            } else {
                this.a[i + c(i) + a] = cVar;
            }
            this.d += i2;
        }

        private int h() throws IOException {
            return this.f.g() & 255;
        }

        int a(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int h = h();
                if ((h & RoomErrorKt.ERROR_CODE_TEEN_MODE) == 0) {
                    return i2 + (h << i4);
                }
                i2 += (h & RoomErrorKt.ERROR_CODE_SECRET_USER) << i4;
                i4 += 7;
            }
        }

        com.bytedance.sdk.component.a.a.f c() throws IOException {
            int h = h();
            boolean z = (h & RoomErrorKt.ERROR_CODE_TEEN_MODE) == 128;
            int a = a(h, RoomErrorKt.ERROR_CODE_SECRET_USER);
            if (z) {
                return com.bytedance.sdk.component.a.a.f.a(k.a().a(this.f.g(a)));
            }
            return this.f.c(a);
        }
    }

    private static Map<com.bytedance.sdk.component.a.a.f, Integer> a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(a.length);
        int i = 0;
        while (true) {
            c[] cVarArr = a;
            if (i < cVarArr.length) {
                if (!linkedHashMap.containsKey(cVarArr[i].g)) {
                    linkedHashMap.put(cVarArr[i].g, Integer.valueOf(i));
                }
                i++;
            } else {
                return Collections.unmodifiableMap(linkedHashMap);
            }
        }
    }

    /* compiled from: Hpack.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b {
        int a;
        int b;
        c[] c;
        int d;
        int e;
        int f;
        private final com.bytedance.sdk.component.a.a.c g;
        private final boolean h;
        private int i;
        private boolean j;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(com.bytedance.sdk.component.a.a.c cVar) {
            this(4096, true, cVar);
        }

        b(int i, boolean z, com.bytedance.sdk.component.a.a.c cVar) {
            this.i = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
            this.c = new c[8];
            this.d = r0.length - 1;
            this.e = 0;
            this.f = 0;
            this.a = i;
            this.b = i;
            this.h = z;
            this.g = cVar;
        }

        private void a() {
            Arrays.fill(this.c, (Object) null);
            this.d = this.c.length - 1;
            this.e = 0;
            this.f = 0;
        }

        private int b(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.c.length;
                while (true) {
                    length--;
                    i2 = this.d;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    i -= this.c[length].i;
                    this.f -= this.c[length].i;
                    this.e--;
                    i3++;
                }
                c[] cVarArr = this.c;
                System.arraycopy(cVarArr, i2 + 1, cVarArr, i2 + 1 + i3, this.e);
                c[] cVarArr2 = this.c;
                int i4 = this.d;
                Arrays.fill(cVarArr2, i4 + 1, i4 + 1 + i3, (Object) null);
                this.d += i3;
            }
            return i3;
        }

        private void a(c cVar) {
            int i = cVar.i;
            int i2 = this.b;
            if (i > i2) {
                a();
                return;
            }
            b((this.f + i) - i2);
            int i3 = this.e + 1;
            c[] cVarArr = this.c;
            if (i3 > cVarArr.length) {
                c[] cVarArr2 = new c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.d = this.c.length - 1;
                this.c = cVarArr2;
            }
            int i4 = this.d;
            this.d = i4 - 1;
            this.c[i4] = cVar;
            this.e++;
            this.f += i;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(List<c> list) throws IOException {
            int i;
            int i2;
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (this.j) {
                int i3 = this.i;
                if (i3 < this.b) {
                    a(i3, 31, 32);
                }
                this.j = false;
                this.i = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
                a(this.b, 31, 32);
            }
            int size = list2.size();
            for (int i4 = 0; i4 < size; i4++) {
                c cVar = (c) ZeusTransformUtils.preCheckCast(list2.get(i4), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                com.bytedance.sdk.component.a.a.f f = cVar.g.f();
                com.bytedance.sdk.component.a.a.f fVar = cVar.h;
                Integer num = (Integer) ZeusTransformUtils.preCheckCast(d.b.get(f), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (num != null) {
                    i = num.intValue() + 1;
                    if (i > 1 && i < 8) {
                        if (com.bytedance.sdk.component.a.b.a_.c_.a(d.a[i - 1].h, fVar)) {
                            i2 = i;
                        } else if (com.bytedance.sdk.component.a.b.a_.c_.a(d.a[i].h, fVar)) {
                            i2 = i;
                            i++;
                        }
                    }
                    i2 = i;
                    i = -1;
                } else {
                    i = -1;
                    i2 = -1;
                }
                if (i == -1) {
                    int i5 = this.d + 1;
                    int length = this.c.length;
                    while (true) {
                        if (i5 >= length) {
                            break;
                        }
                        if (com.bytedance.sdk.component.a.b.a_.c_.a(this.c[i5].g, f)) {
                            if (com.bytedance.sdk.component.a.b.a_.c_.a(this.c[i5].h, fVar)) {
                                i = d.a_.length + (i5 - this.d);
                                break;
                            } else if (i2 == -1) {
                                i2 = (i5 - this.d) + d.a_.length;
                            }
                        }
                        i5++;
                    }
                }
                if (i != -1) {
                    a(i, RoomErrorKt.ERROR_CODE_SECRET_USER, RoomErrorKt.ERROR_CODE_TEEN_MODE);
                } else if (i2 == -1) {
                    this.g.i(64);
                    a(f);
                    a(fVar);
                    a(cVar);
                } else if (glide.a(c.a) && !c.f.equals(f)) {
                    a(i2, 15, 0);
                    a(fVar);
                } else {
                    a(i2, 63, 64);
                    a(fVar);
                    a(cVar);
                }
            }
        }

        void a(int i, int i2, int i3) {
            if (i < i2) {
                this.g.i(i | i3);
                return;
            }
            this.g.i(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.g.i(128 | (i4 & RoomErrorKt.ERROR_CODE_SECRET_USER));
                i4 >>>= 7;
            }
            this.g.i(i4);
        }

        void a(com.bytedance.sdk.component.a.a.f fVar) throws IOException {
            if (this.h && k.a().a(fVar) < fVar.g()) {
                com.bytedance.sdk.component.a.a.c cVar = new com.bytedance.sdk.component.a.a.c();
                k.a().a(fVar, cVar);
                com.bytedance.sdk.component.a.a.f m = cVar.m();
                a(m.g(), RoomErrorKt.ERROR_CODE_SECRET_USER, RoomErrorKt.ERROR_CODE_TEEN_MODE);
                this.g.a(m);
                return;
            }
            a(fVar.g(), RoomErrorKt.ERROR_CODE_SECRET_USER, 0);
            this.g.a(fVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(int i) {
            this.a = i;
            int min = Math.min(i, 16384);
            int i2 = this.b;
            if (i2 == min) {
                return;
            }
            if (min < i2) {
                this.i = Math.min(this.i, min);
            }
            this.j = true;
            this.b = min;
            b();
        }

        private void b() {
            int i = this.b;
            int i2 = this.f;
            if (i < i2) {
                if (i == 0) {
                    a();
                } else {
                    b(i2 - i);
                }
            }
        }
    }

    static com.bytedance.sdk.component.a.a.f a(com.bytedance.sdk.component.a.a.f fVar) throws IOException {
        int g = fVar.g();
        for (int i = 0; i < g; i++) {
            byte a2 = fVar.a(i);
            if (a2 >= 65 && a2 <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + fVar.a());
            }
        }
        return fVar;
    }
}
