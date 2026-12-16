package com.bytedance.android.live.browser.webview.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentTransaction;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.IJsBridgeService;
import com.bytedance.android.live.browser.jsbridge.IJsBridgeManager;
import com.bytedance.android.live.browser.jsbridge.e;
import com.bytedance.android.live.browser.webview.fragment.a;
import com.bytedance.android.live.browser.webview.fragment.n;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.b;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.base.ILiveWebCommonApi;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.inject.Inject;

/* compiled from: FullWebDialogFragment.java */
@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f extends com.bytedance.android.live.core.widget.a implements e, a.c, n.c, ILiveWebCommonApi.OnPageLoadListener {

    /* renamed from: a, reason: collision with root package name */
    protected View f3169a;

    /* renamed from: b, reason: collision with root package name */
    @Inject
    IJsBridgeService f3170b;
    private TextView f;
    private TextView g;
    private String h;
    private String i;
    private String j;
    private n k;
    private long l;
    private long m;

    public void onPageReceivedError(int i) {
    }

    /* compiled from: FullWebDialogFragment.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private String f3171a;

        /* renamed from: b, reason: collision with root package name */
        private String f3172b;

        /* renamed from: c, reason: collision with root package name */
        private String f3173c;
        private boolean d;

        private a(String str) {
            this.f3171a = str;
        }

        public static a a(String str) {
            return new a(str);
        }

        public a b(String str) {
            this.f3173c = str;
            return this;
        }

        public a a(boolean z) {
            this.d = z;
            return this;
        }

        public com.bytedance.android.live.core.widget.a a() {
            Bundle bundle = new Bundle();
            bundle.putString("key_url", this.f3171a);
            bundle.putString("key_from_type", this.f3173c);
            bundle.putString("key_title", this.f3172b);
            bundle.putBoolean("key_with_title_bar", this.d);
            f fVar = new f();
            fVar.setArguments(bundle);
            return fVar;
        }
    }

    @Override // com.bytedance.android.live.core.widget.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BrowserServiceImpl.INSTANCE.a().c().a(this);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_fullwebdialog, "style", "ttlive_fullwebdialog"));
        this.h = getArguments().getString("key_url");
        this.i = getArguments().getString("key_from_type", "");
        String string = getArguments().getString("key_title", "");
        this.j = string;
        if (TextUtils.isEmpty(string)) {
            this.j = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_ss_title_browser, "string", "ttlive_ss_title_browser"));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        WindowManager.LayoutParams attributes;
        super.onStart();
        Window window = getDialog() != null ? getDialog().getWindow() : null;
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
        com.bytedance.android.live.core.utils.c.a.a(getDialog(), getView().findViewById(ZeusTransformUtils.mapRes(R.id.fake_status_bar, "id", "fake_status_bar")));
        b.a(getDialog().getWindow().findViewById(android.R.id.content));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().getWindow().setWindowAnimations(ZeusTransformUtils.mapRes(R.style.ttlive_fullwebdialog, "style", "ttlive_fullwebdialog"));
        long currentTimeMillis = System.currentTimeMillis();
        this.l = currentTimeMillis;
        Logger.d("onCreateView", String.valueOf(currentTimeMillis));
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_browser_full_fragment, "layout", "ttlive_browser_full_fragment"), viewGroup, false, "com.byted.broadcast.lite");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.back, "id", "back")), TextView.class, "com.byted.broadcast.lite");
        this.g = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", "title")), TextView.class, "com.byted.broadcast.lite");
        this.f3169a = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.title_bar, "id", "title_bar"));
        n e = e();
        this.k = e;
        e.setArguments(c());
        FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
        beginTransaction.replace(ZeusTransformUtils.mapRes(R.id.browser_fragment, "id", "browser_fragment"), this.k);
        beginTransaction.commitAllowingStateLoss();
        this.k.setOnPageLoadListener(this);
        this.f.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.browser.webview.b.-$$Lambda$f$tyu-vxOOL21P_QKWIpDXHvmo75M
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f.this.a(view);
            }
        });
        this.g.setText(this.j);
        if (!getArguments().getBoolean("key_with_title_bar", true)) {
            this.f3169a.setVisibility(8);
        }
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        d();
        dismiss();
    }

    private Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putString("url", this.h);
        bundle.putBoolean("bundle_user_webview_title", true);
        bundle.putBoolean("hide_nav_bar", true);
        bundle.putString("from_container", "full_dialog");
        return bundle;
    }

    private void d() {
        h.a().a("click_withdraw_popup", new Object[]{new s().b("video").f("show").a(this.i).c("popup").g(ILivePushWrapper.ClickTypeWrapper.CLOSE)});
    }

    private n e() {
        n nVar = new n();
        nVar.d(this.i);
        nVar.a((a.c) this);
        nVar.a((n.c) this);
        return nVar;
    }

    public void onPageStarted() {
        long currentTimeMillis = System.currentTimeMillis();
        this.m = currentTimeMillis;
        Logger.d("onPageStarted", String.valueOf(currentTimeMillis - this.l));
    }

    public void onPageFinished() {
        Logger.d("onPageStarted", String.valueOf(System.currentTimeMillis() - this.m));
    }

    @Override // com.bytedance.android.live.browser.webview.b.a.c
    public void a(IJsBridgeManager iJsBridgeManager) {
        IJsBridgeManager iJsBridgeManager2 = (IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJsBridgeManager, IJsBridgeManager.class, "com.byted.broadcast.lite");
        iJsBridgeManager2.a(ILivePushWrapper.ClickTypeWrapper.CLOSE, (com.bytedance.ies.web.jsbridge2.f) this.f3170b.a((DialogFragment) this));
        iJsBridgeManager2.a("closeAndOpen", (com.bytedance.ies.web.jsbridge2.f) this.f3170b.b(this));
    }

    @Override // com.bytedance.android.live.browser.jsbridge.e
    public <T> void a(String str, T t) {
        n nVar = this.k;
        if (nVar != null) {
            nVar.a(str, (String) t);
        }
    }

    @Override // com.bytedance.android.live.browser.webview.b.n.c
    public void a(String str) {
        this.j = str;
        TextView textView = this.g;
        if (textView != null) {
            textView.setText(str);
        }
    }
}
