package com.bytedance.android.live.browser;

import android.util.Log;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.livesdkapi.jsb.IExternalLiveAnnieComponent;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: ExternalLiveHybridComponentProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J(\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000fH\u0016J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J0\u0010\u0011\u001a\u00020\f\"\u0004\b\u0000\u0010\u0015\"\u0004\b\u0001\u0010\u00162\u0006\u0010\u0012\u001a\u00020\u00062\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u0002H\u0015\u0012\u0004\u0012\u0002H\u00160\u0018H\u0016J\b\u0010\u0019\u001a\u00020\fH\u0016J'\u0010\u001a\u001a\u00020\f\"\b\b\u0000\u0010\u001b*\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u0002H\u001bH\u0016¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\f2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006!"}, d2 = {"Lcom/bytedance/android/live/browser/ExternalLiveHybridComponentProxy;", "Lcom/bytedance/android/livesdkapi/jsb/IExternalLiveAnnieComponent;", "hybridCard", "Lcom/bytedance/android/annie/api/card/HybridCard;", "(Lcom/bytedance/android/annie/api/card/HybridCard;)V", "TAG", "", "getHybridCard", "()Lcom/bytedance/android/annie/api/card/HybridCard;", "getHybridView", "Landroid/view/View;", "load", "", "url", "m", "", "", "registerMethod", "name", "provider", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "P", "R", "method", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "release", "sendJsEvent", "T", NotificationCompat.CATEGORY_EVENT, "params", "(Ljava/lang/String;Ljava/lang/Object;)V", "updateData", "data", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ExternalLiveHybridComponentProxy implements IExternalLiveAnnieComponent {

    /* renamed from: a, reason: collision with root package name */
    private final String f2470a;

    /* renamed from: b, reason: collision with root package name */
    private final HybridCard f2471b;

    public ExternalLiveHybridComponentProxy(HybridCard hybridCard) {
        kotlin.jvm.internal.l.d(hybridCard, "hybridCard");
        this.f2471b = hybridCard;
        this.f2470a = "shopping-debug-ExternalLiveHybridComponentProxy";
    }

    public View getHybridView() {
        Log.d(this.f2470a, "getHybridView card=" + this.f2471b);
        return (View) ZeusTransformUtils.preCheckCast(this.f2471b, View.class, "com.byted.broadcast.lite");
    }

    public void load(String url, Map<String, ? extends Object> m) {
        Map<String, ? extends Object> map = (Map) ZeusTransformUtils.wrapperContextForParams(m, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(url, "url");
        Log.d(this.f2470a, "load url=" + url);
        this.f2471b.a(url, map);
    }

    public <P, R> void registerMethod(String str, com.bytedance.ies.web.jsbridge2.f<P, R> fVar) {
        kotlin.jvm.internal.l.d(str, "name");
        kotlin.jvm.internal.l.d(fVar, "method");
        Log.d(this.f2470a, "registerMethod");
        this.f2471b.a(str, (com.bytedance.ies.web.jsbridge2.f) fVar);
    }

    public void registerMethod(String str, e.b bVar) {
        e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "name");
        kotlin.jvm.internal.l.d(bVar2, "provider");
        Log.d(this.f2470a, "registerMethod");
        this.f2471b.a(str, bVar2);
    }

    public void updateData(Map<String, ? extends Object> data) {
        Map<String, ? extends Object> map = (Map) ZeusTransformUtils.wrapperContextForParams(data, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(map, "data");
        Log.d(this.f2470a, "updateData");
        this.f2471b.a(map);
    }

    public <T> void sendJsEvent(String event, T params) {
        kotlin.jvm.internal.l.d(event, NotificationCompat.CATEGORY_EVENT);
        kotlin.jvm.internal.l.d(params, "params");
        Log.d(this.f2470a, "sendJsEvent");
        this.f2471b.a(event, (String) params);
    }

    public void release() {
        Log.d(this.f2470a, "release");
        this.f2471b.b_();
    }
}
