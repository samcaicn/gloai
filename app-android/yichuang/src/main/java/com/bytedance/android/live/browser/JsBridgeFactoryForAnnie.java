package com.bytedance.android.live.browser;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.api.bridge.FragmentStateFulProvider;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.bridge.IShareInfoProvider;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.live.browser.jsbridge.newmethods.UploadScreenMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.aq;
import com.bytedance.android.live.browser.jsbridge.share.SharePanelForXTMethod;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;

/* compiled from: JsBridgeFactoryForAnnie.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J,\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f0\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J$\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J4\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0014\u0012\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00120\u00110\u00042\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u001c\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J$\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f0\u00042\u0006\u0010\u0018\u001a\u00020\u0019H\u0016¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/browser/JsBridgeFactoryForAnnie;", "Lcom/bytedance/android/annie/api/bridge/BaseJSBridgeMethodFactory;", "()V", "provideDialogFragmentLegacyMethods", "", "", "Lcom/bytedance/ies/web/jsbridge/IJavaMethod;", "activity", "Landroid/app/Activity;", "dialogFragment", "Lcom/bytedance/android/annie/api/container/HybridDialog;", "provideDialogFragmentStatusLessMethods", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "provideFragmentLegacyMethods", "fragment", "Lcom/bytedance/android/annie/api/container/HybridFragment;", "provideProxyStateFulFragmentMethods", "Lcom/bytedance/android/annie/api/bridge/FragmentStateFulProvider;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "context", "Landroid/content/Context;", "provideStateFulFragmentMethods", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "provideStatelessMethods", "manager", "Lcom/bytedance/android/annie/api/bridge/IJSBridgeManager;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.t, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class JsBridgeFactoryForAnnie extends BaseJSBridgeMethodFactory {

    /* renamed from: a, reason: collision with root package name */
    public static final JsBridgeFactoryForAnnie f3137a = new JsBridgeFactoryForAnnie();

    /* compiled from: JsBridgeFactoryForAnnie.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/UploadScreenMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.t$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final c f3141a = new c();

        c() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final UploadScreenMethod a() {
            return new UploadScreenMethod();
        }
    }

    /* compiled from: JsBridgeFactoryForAnnie.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/share/SharePanelForXTMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.t$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HybridFragment f3142a;

        d(HybridFragment hybridFragment) {
            this.f3142a = hybridFragment;
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final SharePanelForXTMethod a() {
            return new SharePanelForXTMethod((IShareInfoProvider) ZeusTransformUtils.preCheckCast(this.f3142a, IShareInfoProvider.class, "com.byted.broadcast.lite"));
        }
    }

    private JsBridgeFactoryForAnnie() {
    }

    @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
    public Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> a(IJSBridgeManager iJSBridgeManager) {
        kotlin.jvm.internal.l.d((IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite"), "manager");
        return ak.a();
    }

    /* compiled from: JsBridgeFactoryForAnnie.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\n\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bH\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/live/browser/JsBridgeFactoryForAnnie$provideProxyStateFulFragmentMethods$1", "Lcom/bytedance/android/annie/api/bridge/FragmentStateFulProvider;", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/GetContactMethod;", "onActivityResult", "", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "provideRealMethod", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.t$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends FragmentStateFulProvider<com.bytedance.android.live.browser.jsbridge.newmethods.ab> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HybridFragment f3138a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f3139b;

        a(HybridFragment hybridFragment, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.f3138a = hybridFragment;
            this.f3139b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider
        public com.bytedance.ies.web.jsbridge2.e<?, ?> b() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.browser.jsbridge.newmethods.ab((Fragment) ZeusTransformUtils.preCheckCast(this.f3138a, Fragment.class, "com.byted.broadcast.lite")), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.annie.api.container.HybridFragment.b
        public void a(int i, int i2, Intent intent) {
            com.bytedance.android.live.browser.jsbridge.newmethods.ab abVar = (com.bytedance.android.live.browser.jsbridge.newmethods.ab) ZeusTransformUtils.preCheckCast(a(), com.bytedance.android.live.browser.jsbridge.newmethods.ab.class, "com.byted.broadcast.lite");
            if (abVar != null) {
                abVar.a(i, i2, intent, this.f3139b);
            }
        }
    }

    @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
    public Map<String, FragmentStateFulProvider<? extends com.bytedance.ies.web.jsbridge2.e<?, ?>>> a(Context context, HybridFragment hybridFragment) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(hybridFragment, "fragment");
        return ak.a(new kotlin.n[]{kotlin.t.a("phoneNumberPicker", new a(hybridFragment, context2)), kotlin.t.a("ocrTakePhoto", new b(hybridFragment))});
    }

    /* compiled from: JsBridgeFactoryForAnnie.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\n\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bH\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/live/browser/JsBridgeFactoryForAnnie$provideProxyStateFulFragmentMethods$2", "Lcom/bytedance/android/annie/api/bridge/FragmentStateFulProvider;", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/OcrTakePhotoMethod;", "onActivityResult", "", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "provideRealMethod", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.t$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends FragmentStateFulProvider<aq> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HybridFragment f3140a;

        b(HybridFragment hybridFragment) {
            this.f3140a = hybridFragment;
        }

        @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider
        public com.bytedance.ies.web.jsbridge2.e<?, ?> b() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.browser.jsbridge.newmethods.ab((Fragment) ZeusTransformUtils.preCheckCast(this.f3140a, Fragment.class, "com.byted.broadcast.lite")), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.annie.api.container.HybridFragment.b
        public void a(int i, int i2, Intent intent) {
            aq aqVar = (aq) ZeusTransformUtils.preCheckCast(a(), aq.class, "com.byted.broadcast.lite");
            if (aqVar != null) {
                aqVar.a(i, i2, intent);
            }
        }
    }

    @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
    public Map<String, e.b> a(HybridFragment hybridFragment) {
        kotlin.jvm.internal.l.d(hybridFragment, "fragment");
        return ak.a(new kotlin.n[]{kotlin.t.a("uploadScreenshot", c.f3141a), kotlin.t.a("fullParamsSharePanel", new d(hybridFragment))});
    }

    @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
    public Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> a(Activity activity, HybridDialog hybridDialog) {
        kotlin.jvm.internal.l.d((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "activity");
        kotlin.jvm.internal.l.d(hybridDialog, "dialogFragment");
        return ak.a();
    }

    @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
    public Map<String, com.bytedance.ies.web.a.d> b(Activity activity, HybridDialog hybridDialog) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        kotlin.jvm.internal.l.d(hybridDialog, "dialogFragment");
        return ak.a(kotlin.t.a("open_live", new com.bytedance.android.live.browser.jsbridge.d.a.a(new WeakReference(activity2), (DialogFragment) ZeusTransformUtils.preCheckCast(hybridDialog, DialogFragment.class, "com.byted.broadcast.lite"))));
    }

    @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
    public Map<String, com.bytedance.ies.web.a.d> a(Activity activity, HybridFragment hybridFragment) {
        kotlin.jvm.internal.l.d((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "activity");
        kotlin.jvm.internal.l.d(hybridFragment, "fragment");
        return ak.a();
    }
}
