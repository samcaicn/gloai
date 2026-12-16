package com.bytedance.framwork.core.e.a;

import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.date.DateDef;
import com.bytedance.geckox.Constants;
import com.bytedance.geckox.net.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: LogReportController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    private static final long[] a = {AppConstants.BLOCK_WV_NETWORK_DELAY_MILLIS, 300000, Constants.CHECK_UPDATE_CHANNEL_INTERVAL, 1800000, DateDef.HOUR};
    private volatile int b;
    private volatile int c;
    private volatile int d;
    private volatile int e;
    private volatile int f;
    private List<String> g;
    private volatile boolean h;
    private AtomicLong i;
    private AtomicLong j;
    private final ConcurrentHashMap<String, Boolean> k;
    private volatile boolean l;
    private volatile boolean m;

    /* compiled from: LogReportController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class a {
        static d a = new d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long d() {
        return 5L;
    }

    private d() {
        this.d = 0;
        this.h = true;
        this.k = new ConcurrentHashMap<>();
        this.l = true;
        this.i = new AtomicLong(0L);
        this.j = new AtomicLong();
    }

    public static d a() {
        return a.a;
    }

    public void a(String str, List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.bytedance.a.a.e.a(list2) || !com.bytedance.a.a.e.a(this.g)) {
            return;
        }
        this.g = a((List<String>) list2);
    }

    public void a(String str, boolean z) {
        boolean z2;
        this.k.put(str, Boolean.valueOf(z));
        Iterator<Boolean> it = this.k.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = false;
                break;
            } else if (((Boolean) ZeusTransformUtils.preCheckCast(it.next(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
                z2 = true;
                break;
            }
        }
        this.l = z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        if (this.b == 0) {
            this.b = 1;
            this.c = 300000;
        } else if (this.b == 1) {
            this.b = 2;
            this.c = 900000;
        } else if (this.b == 2) {
            this.b = 3;
            this.c = Constants.GLOBAL_REQUEST_FAIL_INTERVAL;
        } else {
            this.b = 4;
            this.c = Constants.GLOBAL_REQUEST_FAIL_INTERVAL;
        }
        if (k.d()) {
            com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "longBackOff:" + this.c + " netFailCount:" + this.b);
        }
        l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        if (this.d == 0) {
            this.d = 1;
            this.e = 30000;
        } else if (this.d == 1) {
            this.d = 2;
            this.e = 60000;
        } else if (this.d == 2) {
            this.d = 3;
            this.e = 120000;
        } else if (this.d == 3) {
            this.d = 4;
            this.e = 240000;
        } else {
            this.d = 5;
            this.e = 300000;
        }
        if (k.d()) {
            com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "shortStopInterval:" + this.e + " shortFailCount:" + this.d);
        }
        l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long a(int i) {
        int i2 = i - 1;
        if (i2 < 0) {
            return 0L;
        }
        long[] jArr = a;
        if (i2 >= jArr.length) {
            return jArr[jArr.length - 1];
        }
        return jArr[i2];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        this.h = true;
        this.m = false;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.j.set(0L);
        this.i.set(0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f() {
        return this.h || System.currentTimeMillis() - this.i.get() > m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g() {
        b();
        this.m = true;
        this.j.set(System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        this.m = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean i() {
        if (this.m) {
            return System.currentTimeMillis() - this.j.get() <= m();
        }
        return this.m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j) {
        this.f = (int) (j * 1000);
        l();
    }

    private void l() {
        this.h = false;
        this.i.set(System.currentTimeMillis());
    }

    private long m() {
        long j = this.c > this.e ? this.c : this.e;
        return j > ((long) this.f) ? j : this.f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<String> j() {
        if (com.bytedance.a.a.e.a(this.g)) {
            return com.bytedance.a.a.b.a.a;
        }
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean k() {
        return this.l;
    }

    private static List<String> a(List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LinkedList linkedList = new LinkedList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            try {
                linkedList.add((Api.SCHEMA_HTTPS + new URL((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHost()) + "/monitor/collect/batch/");
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
        }
        return linkedList;
    }
}
