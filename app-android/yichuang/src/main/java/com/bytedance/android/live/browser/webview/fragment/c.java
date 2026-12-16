package com.bytedance.android.live.browser.webview.fragment;

import android.app.Application;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.live.browser.AnnieLifecycleProxy;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.m.b;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.livesdkapi.base.ILiveBrowserFragment;
import com.bytedance.android.livesdkapi.base.ILiveWebCommonApi;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AnnieFragmentProxy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c implements ILiveBrowserFragment {

    /* renamed from: a, reason: collision with root package name */
    private HybridFragment f3163a;

    /* renamed from: b, reason: collision with root package name */
    private ILiveBrowserFragment f3164b;

    public void setOnPageLoadListener(ILiveWebCommonApi.OnPageLoadListener onPageLoadListener) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Bundle bundle) {
        BaseHybridParamVo baseHybridParamVo = (BaseHybridParamVo) ZeusTransformUtils.preCheckCast(bundle.getParcelable("hybrid_pop_vo"), BaseHybridParamVo.class, "com.byted.broadcast.lite");
        if (baseHybridParamVo == null || TextUtils.isEmpty(baseHybridParamVo.getOriginSchema())) {
            this.f3164b = a(bundle);
            return;
        }
        HybridFragment hybridFragment = ((IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).getHybridFragment((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Uri.parse(baseHybridParamVo.getOriginSchema()), new AnnieLifecycleProxy());
        this.f3163a = hybridFragment;
        if (hybridFragment == null) {
            this.f3164b = a(bundle);
        }
    }

    ILiveBrowserFragment a(Bundle bundle) {
        n nVar = new n();
        nVar.setArguments(bundle);
        return nVar;
    }

    public Fragment getFragment() {
        HybridFragment hybridFragment = this.f3163a;
        if (hybridFragment != null) {
            return hybridFragment;
        }
        ILiveBrowserFragment iLiveBrowserFragment = this.f3164b;
        if (iLiveBrowserFragment != null) {
            return iLiveBrowserFragment.getFragment();
        }
        return null;
    }

    public void onBackPressed() {
        HybridFragment hybridFragment = this.f3163a;
        if (hybridFragment != null) {
            if (hybridFragment.h()) {
                this.f3163a.j();
                return;
            } else {
                this.f3163a.d();
                return;
            }
        }
        ILiveBrowserFragment iLiveBrowserFragment = this.f3164b;
        if (iLiveBrowserFragment != null) {
            iLiveBrowserFragment.onBackPressed();
        }
    }
}
