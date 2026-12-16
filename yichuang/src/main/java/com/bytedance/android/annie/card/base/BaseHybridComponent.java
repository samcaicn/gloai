package com.bytedance.android.annie.card.base;

import android.view.View;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.scheme.vo.CardParamVo;
import com.bytedance.android.annie.service.ability.StatusDataProvider;
import com.bytedance.android.annie.service.data.DataProviderService;
import com.bytedance.android.annie.websocket.SocketManager;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: BaseHybridComponent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b&\u0018\u0000 22\u00020\u0001:\u00012B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&J\n\u0010\u0010\u001a\u0004\u0018\u00010\rH&J(\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00122\u0006\u0010\u0014\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\bH\u0004J\b\u0010\u0016\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\u0017H&J\u0010\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0018\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J0\u0010\u001c\u001a\u00020\u0017\"\u0004\b\u0000\u0010 \"\u0004\b\u0001\u0010!2\u0006\u0010\u001d\u001a\u00020\b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u0002H \u0012\u0004\u0012\u0002H!0\"H\u0016J\b\u0010#\u001a\u00020\u0017H\u0016J'\u0010$\u001a\u00020\u0017\"\b\b\u0000\u0010%*\u00020\u00132\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010&\u001a\u0002H%H\u0016¢\u0006\u0002\u0010'J\u0010\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020*H\u0016J\u0010\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020-H\u0016J\u0018\u0010.\u001a\u00020\u00172\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000200H&R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/bytedance/android/annie/card/base/BaseHybridComponent;", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "()V", "dataHolder", "Lcom/bytedance/android/annie/service/ability/StatusDataProvider;", "dataProviderService", "Lcom/bytedance/android/annie/service/data/DataProviderService;", "mContainerId", "", "containerId", "getAnnieContext", "Lcom/bytedance/android/annie/param/AnnieContext;", "getHybridView", "Landroid/view/View;", "getJSBridgeManger", "Lcom/bytedance/android/annie/bridge/JSBridgeManager;", "getView", "observeWith", "", "", "url", "oriScheme", "onPause", "", "onResume", "registerLifecycleCallback", "lifecycleCallback", "Lcom/bytedance/android/annie/card/base/IBaseLifecycleCallback;", "registerMethod", "name", "method", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "P", "R", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "release", "sendJsEvent", "T", "data", "(Ljava/lang/String;Ljava/lang/Object;)V", "setJSBridgeListener", "listener", "Lcom/bytedance/android/annie/api/card/IHybridComponent$IJSBridgeListener;", "updateHybridParams", "params", "Lcom/bytedance/android/annie/scheme/vo/CardParamVo;", "updateScreenMetrics", "width", "", "height", "Companion", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.card.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class BaseHybridComponent implements IHybridComponent {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1343a = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private StatusDataProvider f1345c;

    /* renamed from: b, reason: collision with root package name */
    private String f1344b = ComponentManager.f1350a.a();
    private DataProviderService d = new DataProviderService();

    public abstract void a(int i, int i2);

    public abstract void a(IBaseLifecycleCallback iBaseLifecycleCallback);

    public void a(CardParamVo cardParamVo) {
        l.d(cardParamVo, "params");
    }

    /* renamed from: g */
    public abstract JSBridgeManager getD();

    public abstract View h();

    public abstract void i();

    public abstract void j();

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void setJSBridgeListener(IHybridComponent.c cVar) {
        l.d((IHybridComponent.c) ZeusTransformUtils.wrapperContextForParams(cVar, IHybridComponent.c.class, "com.byted.broadcast.lite"), "listener");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseHybridComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "", "invoke", "com/bytedance/android/annie/card/base/BaseHybridComponent$observeWith$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends m implements Function1<String, ab> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1347b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f1348c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, String str2) {
            super(1);
            this.f1347b = str;
            this.f1348c = str2;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(String str) {
            l.d(str, "it");
            BaseHybridComponent.this.a("stateObserverChange", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseHybridComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.a.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c extends m implements Function1<String, ab> {
        c() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(String str) {
            l.d(str, "it");
            BaseHybridComponent.this.a("stateObserverChange", str);
        }
    }

    public BaseHybridComponent() {
        ComponentManager.f1350a.a(this.f1344b, (IHybridComponent) ZeusTransformUtils.preCheckCast(this, IHybridComponent.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.annie.api.card.IRadiusLayout
    public void a(float f, float f2, float f3, float f4) {
        IHybridComponent.a.a(this, f, f2, f3, f4);
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public boolean e() {
        return IHybridComponent.a.a(this);
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void f() {
        IHybridComponent.a.b(this);
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void setOnScrollChangeListener(IHybridComponent.d dVar) {
        IHybridComponent.d dVar2 = (IHybridComponent.d) ZeusTransformUtils.wrapperContextForParams(dVar, IHybridComponent.d.class, "com.byted.broadcast.lite");
        l.d(dVar2, "l");
        IHybridComponent.a.a(this, dVar2);
    }

    @Override // com.bytedance.android.annie.api.card.IRadiusLayout
    public void setRadius(float f) {
        IHybridComponent.a.a(this, f);
    }

    /* compiled from: BaseHybridComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/annie/card/base/BaseHybridComponent$Companion;", "", "()V", "GLOBAL_PROPS", "", "INITIAL_PROPS_QUERY_KEY", "INJECT_NATIVE_DATA", "STATE_OBSERVER_CHANGE", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    /* renamed from: c, reason: from getter */
    public String getF1344b() {
        return this.f1344b;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void b_() {
        StatusDataProvider statusDataProvider = this.f1345c;
        if (statusDataProvider != null) {
            statusDataProvider.b();
        }
        this.d.b();
        ComponentManager.f1350a.a(this.f1344b);
        SocketManager.f1610a.a().a(this.f1344b, null);
        JSBridgeManager d = getD();
        if (d != null) {
            d.a();
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public <P, R> void a(String str, f<P, R> fVar) {
        l.d(str, "name");
        l.d(fVar, "method");
        JSBridgeManager d = getD();
        if (d != null) {
            d.a(str, (f) fVar);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void a(String str, e.b bVar) {
        e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
        l.d(str, "name");
        l.d(bVar2, "method");
        JSBridgeManager d = getD();
        if (d != null) {
            d.a(str, bVar2);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public <T> void a(String str, T t) {
        l.d(str, "name");
        l.d(t, "data");
        JSBridgeManager d = getD();
        if (d != null) {
            d.a(str, (String) t);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public View getHybridView() {
        return h();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0094 A[Catch: all -> 0x00d9, TryCatch #5 {all -> 0x00d9, blocks: (B:13:0x003e, B:15:0x0050, B:19:0x005a, B:23:0x0062, B:27:0x0083, B:30:0x008a, B:32:0x0094, B:39:0x00d4, B:49:0x0079, B:50:0x00a2, B:55:0x00c3, B:58:0x00ca, B:61:0x00b9, B:54:0x00ac, B:26:0x006c), top: B:12:0x003e, inners: #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0190 A[Catch: all -> 0x01d5, TryCatch #2 {all -> 0x01d5, blocks: (B:78:0x013b, B:80:0x014d, B:84:0x0157, B:88:0x015e, B:92:0x017f, B:95:0x0186, B:97:0x0190, B:104:0x01d0, B:114:0x0175, B:115:0x019e, B:120:0x01bf, B:123:0x01c6, B:126:0x01b5, B:119:0x01a8, B:91:0x0168), top: B:77:0x013b, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> a(java.lang.String r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.card.base.BaseHybridComponent.a(java.lang.String, java.lang.String):java.util.Map");
    }
}
