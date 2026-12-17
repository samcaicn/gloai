package com.bytedance.android.annie.api.card;

import android.view.View;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.card.IRadiusLayout;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: IHybridComponent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0003%&'J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\n\u0010\b\u001a\u0004\u0018\u00010\tH&J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\fH&J.\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0018\b\u0002\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010H&J\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015H&J0\u0010\u0012\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0016\"\u0004\b\u0001\u0010\u00172\u0006\u0010\u0013\u001a\u00020\u00072\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u0002H\u0016\u0012\u0004\u0012\u0002H\u00170\u0018H&J\b\u0010\u0019\u001a\u00020\u0005H&J'\u0010\u001a\u001a\u00020\u0005\"\b\b\u0000\u0010\u001b*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u0002H\u001bH&¢\u0006\u0002\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 H&J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020#H\u0016J\u001e\u0010$\u001a\u00020\u00052\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010H&¨\u0006("}, d2 = {"Lcom/bytedance/android/annie/api/card/IHybridComponent;", "Lcom/bytedance/android/annie/api/card/IRadiusLayout;", "canGoBack", "", ILivePushWrapper.ClickTypeWrapper.CLOSE, "", "containerId", "", "getHybridView", "Landroid/view/View;", "goBack", "hybridType", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "load", "url", "renderData", "", "", "registerMethod", "name", "method", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "P", "R", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "release", "sendJsEvent", "T", "data", "(Ljava/lang/String;Ljava/lang/Object;)V", "setJSBridgeListener", "listener", "Lcom/bytedance/android/annie/api/card/IHybridComponent$IJSBridgeListener;", "setOnScrollChangeListener", "l", "Lcom/bytedance/android/annie/api/card/IHybridComponent$IOnScrollChangeListener;", "updateData", "HybridType", "IJSBridgeListener", "IOnScrollChangeListener", "annie-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.api.card.IHybridComponent, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IHybridComponent extends IRadiusLayout {

    /* compiled from: IHybridComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/annie/api/card/IHybridComponent$IJSBridgeListener;", "", "onJSBridgeCreated", "", "manager", "Lcom/bytedance/android/annie/api/bridge/IJSBridgeManager;", "annie-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.a.b.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface c {
        void a(IJSBridgeManager iJSBridgeManager);
    }

    /* compiled from: IHybridComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H&¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/annie/api/card/IHybridComponent$IOnScrollChangeListener;", "", "onScrollChange", "", "component", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "scrollX", "", "scrollY", "oldScrollX", "oldScrollY", "annie-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.a.b.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface d {
        void a(IHybridComponent iHybridComponent, int i, int i2, int i3, int i4);
    }

    void a(String str, e.b bVar);

    <P, R> void a(String str, f<P, R> fVar);

    <T> void a(String str, T t);

    void a(String str, Map<String, ? extends Object> map);

    void a(Map<String, ? extends Object> map);

    b b();

    void b_();

    String c();

    void d();

    boolean e();

    void f();

    View getHybridView();

    void setJSBridgeListener(c cVar);

    void setOnScrollChangeListener(d dVar);

    /* compiled from: IHybridComponent.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.a.b.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        public static void a(IHybridComponent iHybridComponent, float f) {
            IRadiusLayout.a.a((IRadiusLayout) ZeusTransformUtils.preCheckCast((IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite"), IRadiusLayout.class, "com.byted.broadcast.lite"), f);
        }

        public static void a(IHybridComponent iHybridComponent, float f, float f2, float f3, float f4) {
            IRadiusLayout.a.a((IRadiusLayout) ZeusTransformUtils.preCheckCast((IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite"), IRadiusLayout.class, "com.byted.broadcast.lite"), f, f2, f3, f4);
        }

        public static void a(IHybridComponent iHybridComponent, d dVar) {
            l.d((d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite"), "l");
        }

        public static boolean a(IHybridComponent iHybridComponent) {
            return false;
        }

        public static void b(IHybridComponent iHybridComponent) {
        }

        public static /* synthetic */ void a(IHybridComponent iHybridComponent, String str, Map map, int i, Object obj) {
            IHybridComponent iHybridComponent2 = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
            Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
            }
            if ((i & 1) != 0) {
                str = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
            }
            if ((i & 2) != 0) {
                map2 = (Map) ZeusTransformUtils.preCheckCast((Object) null, Map.class, "com.byted.broadcast.lite");
            }
            iHybridComponent2.a(str, map2);
        }
    }

    /* compiled from: IHybridComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "", "hybridName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getHybridName", "()Ljava/lang/String;", "H5", "LYNX", "annie-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.a.b.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum b {
        H5("H5"),
        LYNX("Lynx");

        private final String d;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
        }

        b(String str) {
            this.d = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getD() {
            return this.d;
        }
    }
}
