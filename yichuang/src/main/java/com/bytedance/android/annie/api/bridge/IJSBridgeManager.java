package com.bytedance.android.annie.api.bridge;

import android.app.Activity;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.ies.web.a.d;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.f;
import com.bytedance.ies.web.jsbridge2.y;
import com.bytedance.ies.web.jsbridge2.z;
import kotlin.Metadata;

/* compiled from: IJSBridgeManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0010H&J0\u0010\n\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0011\"\u0004\b\u0001\u0010\u00122\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u0002H\u0011\u0012\u0004\u0012\u0002H\u00120\u0013H&J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\u000bH&J#\u0010\u0018\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u00192\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001a\u001a\u0002H\u0019H&¢\u0006\u0002\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H&¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/annie/api/bridge/IJSBridgeManager;", "", "getActivity", "Landroid/app/Activity;", "getHybridComponent", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "getJSBridge2", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "getJSBridge2IESSupport", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2IESSupport;", "registerMethod", "", "name", "", "method", "Lcom/bytedance/ies/web/jsbridge/IJavaMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "P", "R", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "registerMethodFromFactory", "factory", "Lcom/bytedance/android/annie/api/bridge/BaseJSBridgeMethodFactory;", "release", "sendJSEvent", "T", "data", "(Ljava/lang/String;Ljava/lang/Object;)V", "unregisterFromFactory", "annie-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.a.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IJSBridgeManager {
    void a();

    void a(String str, d dVar);

    void a(String str, e.b bVar);

    <P, R> void a(String str, f<P, R> fVar);

    <T> void a(String str, T t);

    y b();

    z c();

    IHybridComponent d();

    Activity getActivity();
}
