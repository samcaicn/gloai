package com.bytedance.sdk.component.a.b.a_.c_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.bytedance.sdk.component.a.b.aa;
import com.bytedance.sdk.component.a.b.m;
import com.bytedance.sdk.component.a.b.r;
import com.bytedance.sdk.component.a.b.s;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;

/* compiled from: HttpHeaders.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class e {
    private static final Pattern a = Pattern.compile(" +([^ \"=]*)=(:?\"([^\"]*)\"|([^ \"=]*)) *(:?,|$)");

    public static long a(aa aaVar) {
        return a(aaVar.g());
    }

    public static long a(r rVar) {
        return a(rVar.a("Content-Length"));
    }

    private static long a(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static Set<String> b(r rVar) {
        Set<String> emptySet = Collections.emptySet();
        int a2 = rVar.a();
        for (int i = 0; i < a2; i++) {
            if ("Vary".equalsIgnoreCase(rVar.a(i))) {
                String b = rVar.b(i);
                if (emptySet.isEmpty()) {
                    emptySet = new TreeSet<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : b.split(",")) {
                    emptySet.add(str.trim());
                }
            }
        }
        return emptySet;
    }

    public static r b(aa aaVar) {
        return a(aaVar.j().a().c(), aaVar.g());
    }

    public static r a(r rVar, r rVar2) {
        Set<String> b = b(rVar2);
        if (b.isEmpty()) {
            return new r.a().a();
        }
        r.a aVar = new r.a();
        int a2 = rVar.a();
        for (int i = 0; i < a2; i++) {
            String a3 = rVar.a(i);
            if (b.contains(a3)) {
                aVar.a(a3, rVar.b(i));
            }
        }
        return aVar.a();
    }

    public static void a(m mVar, s sVar, r rVar) {
        m mVar2 = (m) ZeusTransformUtils.wrapperContextForParams(mVar, m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (mVar2 == m.a) {
            return;
        }
        List<com.bytedance.sdk.component.a.b.l> a2 = com.bytedance.sdk.component.a.b.l.a(sVar, rVar);
        if (a2.isEmpty()) {
            return;
        }
        mVar2.a(sVar, a2);
    }

    public static boolean c(aa aaVar) {
        if (aaVar.a().b().equals("HEAD")) {
            return false;
        }
        int c = aaVar.c();
        return (((c >= 100 && c < 200) || c == 204 || c == 304) && a(aaVar) == -1 && !"chunked".equalsIgnoreCase(aaVar.a("Transfer-Encoding"))) ? false : true;
    }

    public static int a(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    public static int a(String str, int i) {
        char charAt;
        while (i < str.length() && ((charAt = str.charAt(i)) == ' ' || charAt == '\t')) {
            i++;
        }
        return i;
    }

    public static int b(String str, int i) {
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong > 2147483647L) {
                return CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
            }
            if (parseLong < 0) {
                return 0;
            }
            return (int) parseLong;
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
