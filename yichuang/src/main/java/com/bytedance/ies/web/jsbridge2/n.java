package com.bytedance.ies.web.jsbridge2;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.concurrent.Executor;

/* compiled from: IBridgePermissionConfigurator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface n {

    /* compiled from: IBridgePermissionConfigurator.java */
    /* renamed from: com.bytedance.ies.web.jsbridge2.n$-CC, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final /* synthetic */ class CC {
        public static c $default$f(n nVar) {
            return null;
        }

        public static String $default$g(n nVar) {
            return null;
        }
    }

    /* compiled from: IBridgePermissionConfigurator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {

        /* compiled from: IBridgePermissionConfigurator.java */
        /* renamed from: com.bytedance.ies.web.jsbridge2.n$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public interface InterfaceC0070a {
        }

        void a(String str, InterfaceC0070a interfaceC0070a);

        void a(String str, String str2);
    }

    /* compiled from: IBridgePermissionConfigurator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        boolean a(String str);

        boolean a(String str, String str2);
    }

    /* compiled from: IBridgePermissionConfigurator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface c {
        String a(String str);
    }

    /* compiled from: IBridgePermissionConfigurator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface d {
        void a(String str, String str2);

        void a(boolean z, String str, String str2, String str3);
    }

    e a();

    Collection<String> b();

    a c();

    Executor d();

    int e();

    c f();

    String g();

    /* compiled from: IBridgePermissionConfigurator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum e {
        CN("https://jsb.snssdk.com/src/server/v2/package");

        String b;

        public static e valueOf(String str) {
            return (e) ZeusTransformUtils.preCheckCast(Enum.valueOf(e.class, str), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        e(String str) {
            this.b = str;
        }
    }
}
