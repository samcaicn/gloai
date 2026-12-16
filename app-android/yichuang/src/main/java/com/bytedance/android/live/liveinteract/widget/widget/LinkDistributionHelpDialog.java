package com.bytedance.android.live.liveinteract.widget.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.DoubleColorBallAnimationView;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.u;

/* compiled from: LinkDistributionHelpDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0002&'B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0014J\u0012\u0010\u001a\u001a\u00020\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0012\u0010\u001d\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J&\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010#\u001a\u00020\u0015H\u0016J\u001a\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u001c2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0011\u0010\u0012¨\u0006("}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/LinkDistributionHelpDialog;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "Landroid/view/View$OnClickListener;", "mHelpUrl", "", "onBackPressedListener", "Lcom/bytedance/android/live/liveinteract/widget/widget/LinkDistributionHelpDialog$OnBackPressedListener;", "(Ljava/lang/String;Lcom/bytedance/android/live/liveinteract/widget/widget/LinkDistributionHelpDialog$OnBackPressedListener;)V", "mWebViewRecord", "Lcom/bytedance/android/live/browser/webview/IWebViewRecord;", "getMWebViewRecord", "()Lcom/bytedance/android/live/browser/webview/IWebViewRecord;", "mWebViewRecord$delegate", "Lkotlin/Lazy;", "webViewManager", "Lcom/bytedance/android/live/browser/IBrowserService;", "kotlin.jvm.PlatformType", "getWebViewManager", "()Lcom/bytedance/android/live/browser/IBrowserService;", "webViewManager$delegate", "onActivityCreated", "", "savedInstanceState", "Landroid/os/Bundle;", "onBackPressed", "", "onClick", v.a, "Landroid/view/View;", "onCreate", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onViewCreated", "view", "Companion", "OnBackPressedListener", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.widget.widget.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LinkDistributionHelpDialog extends LiveDialogFragment implements View.OnClickListener {
    public static final a a = new a(null);
    private final kotlin.g b;
    private final kotlin.g c;
    private String d;
    private b e;
    private HashMap f;

    /* compiled from: LinkDistributionHelpDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/LinkDistributionHelpDialog$OnBackPressedListener;", "", "onBackPressed", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.h$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {
        void a();
    }

    /* compiled from: LinkDistributionHelpDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "disableDragDown"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.h$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements g.c {
        public static final d a = new d();

        d() {
        }

        public /* synthetic */ boolean a(int i) {
            return g.c.-CC.$default$a(this, i);
        }

        public final boolean disableDragDown() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IBrowserService a() {
        return (IBrowserService) ZeusTransformUtils.preCheckCast(this.b.a(), IBrowserService.class, "com.byted.broadcast.lite");
    }

    private final com.bytedance.android.live.browser.webview.e b() {
        return (com.bytedance.android.live.browser.webview.e) ZeusTransformUtils.preCheckCast(this.c.a(), com.bytedance.android.live.browser.webview.e.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.f;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public View _$_findCachedViewById(int i) {
        if (this.f == null) {
            this.f = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.f.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public LinkDistributionHelpDialog(String str, b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "mHelpUrl");
        this.d = str;
        this.e = bVar2;
        this.b = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(e.a, Function0.class, "com.byted.broadcast.lite"));
        this.c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LinkDistributionHelpDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/LinkDistributionHelpDialog$Companion;", "", "()V", "URL", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: LinkDistributionHelpDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/IBrowserService;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.h$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e extends kotlin.jvm.internal.m implements Function0<IBrowserService> {
        public static final e a = new e();

        e() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IBrowserService invoke() {
            return (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LinkDistributionHelpDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/webview/IWebViewRecord;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.h$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends kotlin.jvm.internal.m implements Function0<com.bytedance.android.live.browser.webview.e> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.android.live.browser.webview.e invoke() {
            IBrowserService a = LinkDistributionHelpDialog.this.a();
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LinkDistributionHelpDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context == null) {
                throw new u("null cannot be cast to non-null type android.app.Activity");
            }
            com.bytedance.android.live.browser.webview.e createWebViewRecord = a.createWebViewRecord((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"), (IBrowserService.d) ZeusTransformUtils.preCheckCast(new IBrowserService.d() { // from class: com.bytedance.android.live.liveinteract.widget.widget.h.c.1
                public void onPageFinished(WebView webView, String url) {
                    kotlin.jvm.internal.l.d(webView, "webView");
                    kotlin.jvm.internal.l.d(url, IHostAction.BUNDLE_URL);
                    DoubleColorBallAnimationView doubleColorBallAnimationView = (DoubleColorBallAnimationView) ZeusTransformUtils.preCheckCast(LinkDistributionHelpDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.loading_view, "id", "loading_view")), DoubleColorBallAnimationView.class, "com.byted.broadcast.lite");
                    if (doubleColorBallAnimationView != null) {
                        doubleColorBallAnimationView.c();
                    }
                    DoubleColorBallAnimationView doubleColorBallAnimationView2 = (DoubleColorBallAnimationView) ZeusTransformUtils.preCheckCast(LinkDistributionHelpDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.loading_view, "id", "loading_view")), DoubleColorBallAnimationView.class, "com.byted.broadcast.lite");
                    if (doubleColorBallAnimationView2 != null) {
                        doubleColorBallAnimationView2.setVisibility(8);
                    }
                    FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(LinkDistributionHelpDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.web_container, "id", "web_container")), FrameLayout.class, "com.byted.broadcast.lite");
                    if (frameLayout != null) {
                        frameLayout.removeAllViews();
                    }
                    FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(LinkDistributionHelpDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.web_container, "id", "web_container")), FrameLayout.class, "com.byted.broadcast.lite");
                    if (frameLayout2 != null) {
                        frameLayout2.addView((View) ZeusTransformUtils.preCheckCast(webView, View.class, "com.byted.broadcast.lite"));
                    }
                }
            }, IBrowserService.d.class, "com.byted.broadcast.lite"));
            if (Build.VERSION.SDK_INT <= 19) {
                createWebViewRecord.a().setLayerType(1, null);
            }
            createWebViewRecord.a().setBackgroundColor(0);
            return createWebViewRecord;
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setBottomSheetSlideProcessor((g.c) ZeusTransformUtils.preCheckCast(d.a, g.c.class, "com.byted.broadcast.lite"));
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_link_distribution_more_help, "layout", "ttlive_dialog_link_distribution_more_help"), container, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.page_back, "id", "page_back")), ImageView.class, "com.byted.broadcast.lite");
        if (imageView != null) {
            imageView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        View _$_findCachedViewById = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.close, "id", "close"));
        if (_$_findCachedViewById != null) {
            _$_findCachedViewById.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = (DoubleColorBallAnimationView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.loading_view, "id", "loading_view")), DoubleColorBallAnimationView.class, "com.byted.broadcast.lite");
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(0);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = (DoubleColorBallAnimationView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.loading_view, "id", "loading_view")), DoubleColorBallAnimationView.class, "com.byted.broadcast.lite");
        if (doubleColorBallAnimationView2 != null) {
            doubleColorBallAnimationView2.b();
        }
        b().a().setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        b().a(this.d);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Dialog dialog = getDialog();
        kotlin.jvm.internal.l.b(dialog, "dialog");
        Window window = dialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setGravity(80);
            window.setBackgroundDrawable((Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(0), Drawable.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Integer valueOf = v != null ? Integer.valueOf(v.getId()) : null;
        int mapRes = ZeusTransformUtils.mapRes(R.id.page_back, "id", "page_back");
        if (valueOf != null && valueOf.intValue() == mapRes) {
            onBackPressed();
            return;
        }
        int mapRes2 = ZeusTransformUtils.mapRes(R.id.close, "id", "close");
        if (valueOf != null && valueOf.intValue() == mapRes2) {
            dismiss();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        dismiss();
        b bVar = this.e;
        if (bVar != null) {
            bVar.a();
        }
        return super.onBackPressed();
    }

    public void onDestroy() {
        super.onDestroy();
        b().e();
    }
}
