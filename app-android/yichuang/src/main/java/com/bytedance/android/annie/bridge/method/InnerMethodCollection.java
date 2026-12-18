package com.bytedance.android.annie.bridge.method;

import androidx.fragment.app.DialogFragment;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.bridge.method.StorageMethods;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.JvmStatic;

/* compiled from: InnerMethodCollection.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J$\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0007J,\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00100\u00042\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0007J\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J$\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00100\u00042\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u001c\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J$\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00100\u00042\u0006\u0010\u0016\u001a\u00020\u0017H\u0007¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/InnerMethodCollection;", "", "()V", "getDefaultLegacyMethods", "", "", "Lcom/bytedance/ies/web/jsbridge/IJavaMethod;", "manager", "Lcom/bytedance/android/annie/bridge/JSBridgeManager;", "mHybridComponent", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "getDefaultStatefulMethods", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "jsBridgeManager", "component", "getDefaultStatelessMethods", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "getDialogFragmentStatusFulMethods", "dialogFragment", "Lcom/bytedance/android/annie/api/container/HybridDialog;", "getDialogFragmentStatusLessMethods", "getFragmentStatusFulMethods", "fragment", "Lcom/bytedance/android/annie/api/container/HybridFragment;", "getFragmentStatusLessMethods", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.p, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InnerMethodCollection {

    /* renamed from: a, reason: collision with root package name */
    public static final InnerMethodCollection f1182a = new InnerMethodCollection();

    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/GetContainerIdMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IHybridComponent f1183a;

        a(IHybridComponent iHybridComponent) {
            this.f1183a = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final GetContainerIdMethod a() {
            return new GetContainerIdMethod(this.f1183a);
        }
    }

    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/VibratePhoneMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final b f1184a = new b();

        b() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final VibratePhoneMethod a() {
            return new VibratePhoneMethod();
        }
    }

    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/GetAppInfoMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final c f1185a = new c();

        c() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final GetAppInfoMethod a() {
            return new GetAppInfoMethod();
        }
    }

    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/StorageMethods$SetStorageItemMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final d f1186a = new d();

        d() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final StorageMethods.c a() {
            return new StorageMethods.c();
        }
    }

    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/StorageMethods$GetStorageItemMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final e f1187a = new e();

        e() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final StorageMethods.a a() {
            return new StorageMethods.a();
        }
    }

    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/StorageMethods$RemoveStorageItemMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class f implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final f f1188a = new f();

        f() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final StorageMethods.b a() {
            return new StorageMethods.b();
        }
    }

    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/ShowToastMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class g implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final g f1189a = new g();

        g() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final ShowToastMethod a() {
            return new ShowToastMethod();
        }
    }

    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/DownloadFileMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class h implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IHybridComponent f1190a;

        h(IHybridComponent iHybridComponent) {
            this.f1190a = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final DownloadFileMethod a() {
            return new DownloadFileMethod(this.f1190a);
        }
    }

    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/SaveDataURLMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class i implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IHybridComponent f1191a;

        i(IHybridComponent iHybridComponent) {
            this.f1191a = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final SaveDataURLMethod a() {
            return new SaveDataURLMethod(this.f1191a);
        }
    }

    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/CloseMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class j implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSBridgeManager f1192a;

        j(JSBridgeManager jSBridgeManager) {
            this.f1192a = jSBridgeManager;
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final CloseMethod a() {
            return new CloseMethod(ZeusTransformUtils.getActivity(this.f1192a, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/CanIUseMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class k implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSBridgeManager f1193a;

        k(JSBridgeManager jSBridgeManager) {
            this.f1193a = jSBridgeManager;
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final CanIUseMethod a() {
            return new CanIUseMethod(this.f1193a);
        }
    }

    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/FetchV2Method;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class l implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final l f1194a = new l();

        l() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final FetchV2Method a() {
            return new FetchV2Method();
        }
    }

    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/AppInfoMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class m implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final m f1195a = new m();

        m() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.annie.bridge.method.a a() {
            return new com.bytedance.android.annie.bridge.method.a();
        }
    }

    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/ConnectSocketMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class n implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IHybridComponent f1196a;

        n(IHybridComponent iHybridComponent) {
            this.f1196a = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final ConnectSocketMethod a() {
            return new ConnectSocketMethod(this.f1196a);
        }
    }

    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/CloseSocketMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class o implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IHybridComponent f1197a;

        o(IHybridComponent iHybridComponent) {
            this.f1197a = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final CloseSocketMethod a() {
            return new CloseSocketMethod(this.f1197a);
        }
    }

    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/SendSocketMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class p implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IHybridComponent f1198a;

        p(IHybridComponent iHybridComponent) {
            this.f1198a = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final SendSocketMethod a() {
            return new SendSocketMethod(this.f1198a);
        }
    }

    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/OpenMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class q implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IHybridComponent f1199a;

        q(IHybridComponent iHybridComponent) {
            this.f1199a = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final OpenMethod a() {
            return new OpenMethod(this.f1199a);
        }
    }

    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/RequestMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class r implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final r f1200a = new r();

        r() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final RequestMethod a() {
            return new RequestMethod();
        }
    }

    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/CloseMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$s */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class s implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HybridDialog f1201a;

        s(HybridDialog hybridDialog) {
            this.f1201a = hybridDialog;
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final CloseMethod a() {
            return new CloseMethod((DialogFragment) ZeusTransformUtils.preCheckCast(this.f1201a, DialogFragment.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/HybridTitleMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$t */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class t implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HybridFragment f1202a;

        t(HybridFragment hybridFragment) {
            this.f1202a = hybridFragment;
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final HybridTitleMethod a() {
            return new HybridTitleMethod(this.f1202a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/CancelLoadingMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$u */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class u implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HybridFragment f1203a;

        u(HybridFragment hybridFragment) {
            this.f1203a = hybridFragment;
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final CancelLoadingMethod a() {
            return new CancelLoadingMethod(this.f1203a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InnerMethodCollection.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/SetContainerMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.p$v */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class v implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HybridFragment f1204a;

        v(HybridFragment hybridFragment) {
            this.f1204a = hybridFragment;
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final SetContainerMethod a() {
            return new SetContainerMethod(this.f1204a);
        }
    }

    private InnerMethodCollection() {
    }

    @JvmStatic
    public static final Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> a(JSBridgeManager jSBridgeManager, IHybridComponent iHybridComponent) {
        IHybridComponent iHybridComponent2 = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(jSBridgeManager, "jsBridgeManager");
        kotlin.jvm.internal.l.d(iHybridComponent2, "component");
        return ak.a(new kotlin.n[]{kotlin.t.a("closeAndOpen", new CloseAndOpenMethod(ZeusTransformUtils.getActivity(jSBridgeManager, "com.byted.broadcast.lite"))), kotlin.t.a("sendLogV3", new y()), kotlin.t.a("toast", new ai()), kotlin.t.a("reportAppLog", new y())});
    }

    @JvmStatic
    public static final Map<String, e.b> b(JSBridgeManager jSBridgeManager, IHybridComponent iHybridComponent) {
        IHybridComponent iHybridComponent2 = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(jSBridgeManager, "jsBridgeManager");
        kotlin.jvm.internal.l.d(iHybridComponent2, "component");
        return ak.a(new kotlin.n[]{kotlin.t.a("getContainerID", new a(iHybridComponent2)), kotlin.t.a("canIUse", new k(jSBridgeManager)), kotlin.t.a("fetch", l.f1194a), kotlin.t.a("appInfo", m.f1195a), kotlin.t.a("connectSocket", new n(iHybridComponent2)), kotlin.t.a("closeSocket", new o(iHybridComponent2)), kotlin.t.a("sendSocketData", new p(iHybridComponent2)), kotlin.t.a("open", new q(iHybridComponent2)), kotlin.t.a("request", r.f1200a), kotlin.t.a("vibrate", b.f1184a), kotlin.t.a("getAppInfo", c.f1185a), kotlin.t.a("setStorageItem", d.f1186a), kotlin.t.a("getStorageItem", e.f1187a), kotlin.t.a("removeStorageItem", glide.f1188a), kotlin.t.a("showToast", g.f1189a), kotlin.t.a("downloadFile", new h(iHybridComponent2)), kotlin.t.a("saveDataURL", new i(iHybridComponent2)), kotlin.t.a(ILivePushWrapper.ClickTypeWrapper.CLOSE, new j(jSBridgeManager))});
    }

    @JvmStatic
    public static final Map<String, com.bytedance.ies.web.a.d> c(JSBridgeManager jSBridgeManager, IHybridComponent iHybridComponent) {
        IHybridComponent iHybridComponent2 = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(jSBridgeManager, "manager");
        kotlin.jvm.internal.l.d(iHybridComponent2, "mHybridComponent");
        return ak.a(kotlin.t.a("openLive", new com.bytedance.android.annie.bridge.method.r(new WeakReference(ZeusTransformUtils.getActivity(jSBridgeManager, "com.byted.broadcast.lite")))));
    }

    @JvmStatic
    public static final Map<String, e.b> a(HybridDialog hybridDialog) {
        kotlin.jvm.internal.l.d(hybridDialog, "dialogFragment");
        return ak.a(kotlin.t.a(ILivePushWrapper.ClickTypeWrapper.CLOSE, new s(hybridDialog)));
    }

    @JvmStatic
    public static final Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> b(HybridDialog hybridDialog) {
        kotlin.jvm.internal.l.d(hybridDialog, "dialogFragment");
        return ak.a(new kotlin.n[]{kotlin.t.a("closeAndOpen", new CloseAndOpenMethod((DialogFragment) ZeusTransformUtils.preCheckCast(hybridDialog, DialogFragment.class, "com.byted.broadcast.lite"))), kotlin.t.a("halfFullSwitch", new HalfFullSwitchMethod(hybridDialog)), kotlin.t.a("setLive", new SetLiveMethod(hybridDialog)), kotlin.t.a("dialogPullDownClose", new PullDownCloseMethod(hybridDialog)), kotlin.t.a("pull_down_height", new SetPullDownHeightMethod(hybridDialog))});
    }

    @JvmStatic
    public static final Map<String, e.b> a(HybridFragment hybridFragment) {
        kotlin.jvm.internal.l.d(hybridFragment, "fragment");
        return ak.a(new kotlin.n[]{kotlin.t.a("setTitle", new t(hybridFragment)), kotlin.t.a("cancelLoading", new u(hybridFragment)), kotlin.t.a("setContainer", new v(hybridFragment))});
    }

    @JvmStatic
    public static final Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> b(HybridFragment hybridFragment) {
        kotlin.jvm.internal.l.d(hybridFragment, "fragment");
        return ak.a(kotlin.t.a("setSideslip", new SetSideslipMethod(hybridFragment)));
    }
}
