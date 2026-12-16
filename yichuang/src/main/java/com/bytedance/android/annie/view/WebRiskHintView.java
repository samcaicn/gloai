package com.bytedance.android.annie.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: WebRiskHintView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/annie/view/WebRiskHintView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "closeIv", "Landroid/widget/ImageView;", "hintTv", "Landroid/widget/TextView;", "webRiskView", "Landroid/view/ViewGroup;", "updateBannerInfo", "", "hintText", "", "annie_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WebRiskHintView extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private TextView f1907a;

    /* renamed from: b, reason: collision with root package name */
    private ImageView f1908b;

    /* renamed from: c, reason: collision with root package name */
    private ViewGroup f1909c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WebRiskHintView(android.content.Context r5, android.util.AttributeSet r6) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.util.AttributeSet r6 = (android.util.AttributeSet) r6
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "attrs"
            kotlin.jvm.internal.l.d(r6, r0)
            r4.<init>(r5, r6)
            com.bytedance.android.annie.service.r.d<java.lang.Boolean> r5 = com.bytedance.android.annie.service.setting.a.O
            java.lang.String r6 = "AnnieConfigSettingKeys.ENABLE_OPT_UI_CREATION"
            kotlin.jvm.internal.l.b(r5, r6)
            java.lang.Object r5 = r5.a()
            java.lang.Class<java.lang.Boolean> r6 = java.lang.Boolean.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto Lb6
            android.content.Context r5 = r4.getContext()
            android.content.Context r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r5, r1)
            java.lang.Class<android.content.Context> r6 = android.content.Context.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            android.content.Context r5 = (android.content.Context) r5
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r5)
            int r6 = com.byted.broadcast.lite.R.layout.annie_web_risk_hint_layout
            java.lang.String r0 = "layout"
            java.lang.String r2 = "annie_web_risk_hint_layout"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r2)
            java.lang.Class<android.view.ViewGroup> r0 = android.view.ViewGroup.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r0, r1)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            android.view.View r5 = com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r5, r6, r0, r1)
            java.lang.Class<android.view.ViewGroup> r6 = android.view.ViewGroup.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            r4.f1909c = r5
            java.lang.String r6 = "id"
            r0 = 0
            if (r5 == 0) goto L86
            int r2 = com.byted.broadcast.lite.R.id.annie_web_risk_info_tv
            java.lang.String r3 = "annie_web_risk_info_tv"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r6, r3)
            android.view.View r5 = r5.findViewById(r2)
            java.lang.Class<android.widget.TextView> r2 = android.widget.TextView.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r2, r1)
            android.widget.TextView r5 = (android.widget.TextView) r5
            goto L87
        L86:
            r5 = r0
        L87:
            r4.f1907a = r5
            android.view.ViewGroup r5 = r4.f1909c
            if (r5 == 0) goto La2
            int r0 = com.byted.broadcast.lite.R.id.annie_web_risk_close_banner_iv
            java.lang.String r2 = "annie_web_risk_close_banner_iv"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r6, r2)
            android.view.View r5 = r5.findViewById(r6)
            java.lang.Class<android.widget.ImageView> r6 = android.widget.ImageView.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            r0 = r5
            android.widget.ImageView r0 = (android.widget.ImageView) r0
        La2:
            r4.f1908b = r0
            if (r0 == 0) goto Lb6
            com.bytedance.android.annie.view.WebRiskHintView$1 r5 = new com.bytedance.android.annie.view.WebRiskHintView$1
            r5.<init>()
            java.lang.Class<android.view.View$OnClickListener> r6 = android.view.View.OnClickListener.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            android.view.View$OnClickListener r5 = (android.view.View.OnClickListener) r5
            r0.setOnClickListener(r5)
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.view.WebRiskHintView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* compiled from: WebRiskHintView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1912b;

        a(String str) {
            this.f1912b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextView textView = WebRiskHintView.this.f1907a;
            if (textView != null) {
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.f1912b, CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public final void a(String str) {
        l.d(str, "hintText");
        ViewGroup viewGroup = this.f1909c;
        if (viewGroup != null) {
            viewGroup.post((Runnable) ZeusTransformUtils.preCheckCast(new a(str), Runnable.class, "com.byted.broadcast.lite"));
        } else {
            post((Runnable) ZeusTransformUtils.preCheckCast(new b(str), Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: WebRiskHintView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1914b;

        b(String str) {
            this.f1914b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            WebRiskHintView webRiskHintView = WebRiskHintView.this;
            webRiskHintView.f1909c = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(webRiskHintView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.annie_web_risk_hint_layout, "layout", "annie_web_risk_hint_layout"), (ViewGroup) ZeusTransformUtils.preCheckCast(WebRiskHintView.this, ViewGroup.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite"), ViewGroup.class, "com.byted.broadcast.lite");
            WebRiskHintView webRiskHintView2 = WebRiskHintView.this;
            ViewGroup viewGroup = webRiskHintView2.f1909c;
            webRiskHintView2.f1907a = viewGroup != null ? (TextView) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.annie_web_risk_info_tv, "id", "annie_web_risk_info_tv")), TextView.class, "com.byted.broadcast.lite") : null;
            WebRiskHintView webRiskHintView3 = WebRiskHintView.this;
            ViewGroup viewGroup2 = webRiskHintView3.f1909c;
            webRiskHintView3.f1908b = viewGroup2 != null ? (ImageView) ZeusTransformUtils.preCheckCast(viewGroup2.findViewById(ZeusTransformUtils.mapRes(R.id.annie_web_risk_close_banner_iv, "id", "annie_web_risk_close_banner_iv")), ImageView.class, "com.byted.broadcast.lite") : null;
            ImageView imageView = WebRiskHintView.this.f1908b;
            if (imageView != null) {
                imageView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.annie.view.WebRiskHintView.b.1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewGroup viewGroup3 = WebRiskHintView.this.f1909c;
                        if (viewGroup3 != null) {
                            viewGroup3.setVisibility(8);
                        }
                    }
                }, View.OnClickListener.class, "com.byted.broadcast.lite"));
            }
            TextView textView = WebRiskHintView.this.f1907a;
            if (textView != null) {
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.f1914b, CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
    }
}
