package com.bytedance.ies.xbridge.event;

import android.webkit.WebView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: Subscriber.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/bytedance/ies/xbridge/event/Subscriber;", "", "containerID", "", "timestamp", "", "jsEventDelegate", "Lcom/bytedance/ies/xbridge/XBridgeMethod$JsEventDelegate;", "webView", "Landroid/webkit/WebView;", "(Ljava/lang/String;JLcom/bytedance/ies/xbridge/XBridgeMethod$JsEventDelegate;Landroid/webkit/WebView;)V", "getContainerID", "()Ljava/lang/String;", "getJsEventDelegate", "()Lcom/bytedance/ies/xbridge/XBridgeMethod$JsEventDelegate;", "getTimestamp", "()J", "getWebView", "()Landroid/webkit/WebView;", "equals", "", "other", "hashCode", "", "x-bridge-event_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xbridge.c.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class Subscriber {
    private final String a;
    private final long b;
    private final XBridgeMethod.e c;
    private final WebView d;

    public Subscriber(String str, long j, XBridgeMethod.e eVar, WebView webView) {
        XBridgeMethod.e eVar2 = (XBridgeMethod.e) ZeusTransformUtils.wrapperContextForParams(eVar, XBridgeMethod.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "containerID");
        this.a = str;
        this.b = j;
        this.c = eVar2;
        this.d = webView;
    }

    /* renamed from: a, reason: from getter */
    public final String getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final long getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final XBridgeMethod.e getC() {
        return this.c;
    }

    public boolean equals(Object other) {
        if (other == null || !ZeusTransformUtils.instanceOf(other, Subscriber.class)) {
            return false;
        }
        Subscriber subscriber = (Subscriber) ZeusTransformUtils.preCheckCast(other, Subscriber.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (l.a(this.a, subscriber.a)) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(this.a, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                return true;
            }
        }
        return l.a(this.a, subscriber.a) && l.a(this.d, subscriber.d) && this.d != null;
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
