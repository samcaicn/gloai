package com.bytedance.android.livesdk.sign;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.jsbridge.event.n;
import com.bytedance.android.live.browser.jsbridge.event.o;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.verify.api.ZhimaVerifyApi;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdkapi.LiveActivityProxy;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BroadcastSigningActivityProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/sign/BroadcastSigningActivityProxy;", "Lcom/bytedance/android/livesdkapi/LiveActivityProxy;", "activity", "Landroidx/fragment/app/FragmentActivity;", "(Landroid/support/v4/app/FragmentActivity;)V", "hasStartVerify", "", "onCreate", "", "onResume", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BroadcastSigningActivityProxy extends LiveActivityProxy {
    private boolean a;

    /* compiled from: BroadcastSigningActivityProxy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/browser/jsbridge/event/OpenVerifyEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a<T> implements Consumer<n> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((n) ZeusTransformUtils.preCheckCast(obj, n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(n nVar) {
            BroadcastSigningActivityProxy.this.a = true;
        }
    }

    /* compiled from: BroadcastSigningActivityProxy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "objectResponse", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/base/model/verify/CertificationStatus;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b<T> implements Consumer<d<com.bytedance.android.live.base.model.f.a>> {
        public static final b a = new b();

        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((d) ZeusTransformUtils.preCheckCast(obj, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(d<com.bytedance.android.live.base.model.f.a> dVar) {
            int i;
            com.bytedance.android.live.base.model.f.a aVar = (com.bytedance.android.live.base.model.f.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.base.model.f.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            com.bytedance.android.livesdk.ak.a a2 = com.bytedance.android.livesdk.ak.a.a();
            if (aVar.a) {
                i = 1;
            } else {
                l.b(aVar, "data");
                i = aVar.b() == 3 ? 2 : 0;
            }
            a2.a(new o(i));
        }
    }

    @Override // com.bytedance.android.livesdkapi.LiveActivityProxy
    public void onCreate() {
        super.onCreate();
        this.mActivity.setContentView(ZeusTransformUtils.mapRes(R.layout.ttlive_activity_proxy_container, "layout", "ttlive_activity_proxy_container"));
        FragmentActivity fragmentActivity = this.mActivity;
        l.b(fragmentActivity, "mActivity");
        String stringExtra = fragmentActivity.getIntent().getStringExtra("url");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(stringExtra, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            this.mActivity.finish();
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(AppConstants.BUNDLE_USE_WEBVIEW_TITLE, true);
        bundle.putString("url", stringExtra);
        Fragment fragment = ((IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).createBrowserFragment(bundle).getFragment();
        l.b(fragment, "mSigningFragment");
        fragment.setArguments(bundle);
        FragmentActivity fragmentActivity2 = this.mActivity;
        l.b(fragmentActivity2, "mActivity");
        FragmentTransaction beginTransaction = fragmentActivity2.getSupportFragmentManager().beginTransaction();
        l.b(beginTransaction, "mActivity.supportFragmen…anager.beginTransaction()");
        beginTransaction.replace(ZeusTransformUtils.mapRes(R.id.content_container, "id", "content_container"), fragment);
        beginTransaction.commitAllowingStateLoss();
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(n.class).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a(this.mActivity), ObservableConverter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.LiveActivityProxy
    public void onResume() {
        super.onResume();
        if (this.a) {
            ((y) ZeusTransformUtils.preCheckCast(ZhimaVerifyApi.a.a((ZhimaVerifyApi) ZeusTransformUtils.preCheckCast(h.k().b().a(ZhimaVerifyApi.class), ZhimaVerifyApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0, (String) null, (String) null, 7, (Object) null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a(this.mActivity), ObservableConverter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((Consumer) ZeusTransformUtils.preCheckCast(b.a, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }
}
