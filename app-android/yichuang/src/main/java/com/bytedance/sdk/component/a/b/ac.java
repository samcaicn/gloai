package com.bytedance.sdk.component.a.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.Objects;

/* compiled from: Route.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ac {
    final a a;
    final Proxy b;
    final InetSocketAddress c;

    public ac(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        Objects.requireNonNull(aVar, "address == null");
        Objects.requireNonNull(proxy, "proxy == null");
        Objects.requireNonNull(inetSocketAddress, "inetSocketAddress == null");
        this.a = aVar;
        this.b = proxy;
        this.c = inetSocketAddress;
    }

    public a a() {
        return this.a;
    }

    public Proxy b() {
        return this.b;
    }

    public InetSocketAddress c() {
        return this.c;
    }

    public boolean d() {
        return this.a.i != null && this.b.type() == Proxy.Type.HTTP;
    }

    public boolean equals(Object obj) {
        return ZeusTransformUtils.instanceOf(obj, ac.class) && ((ac) ZeusTransformUtils.preCheckCast(obj, ac.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a.equals(this.a) && ((ac) ZeusTransformUtils.preCheckCast(obj, ac.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b.equals(this.b) && ((ac) ZeusTransformUtils.preCheckCast(obj, ac.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c.equals(this.c);
    }

    public int hashCode() {
        return ((((527 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "Route{" + this.c + "}";
    }
}
