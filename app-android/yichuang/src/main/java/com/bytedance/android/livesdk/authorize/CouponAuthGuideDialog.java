package com.bytedance.android.livesdk.authorize;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.commerce.IHostCommerceServiceLive;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CouponAuthGuideDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0003J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0012\u001a\u00020\fH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/CouponAuthGuideDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "outContext", "Landroid/content/Context;", "params", "Lorg/json/JSONObject;", "(Landroid/content/Context;Lorg/json/JSONObject;)V", "onCancelListener", "Landroid/view/View$OnClickListener;", "getParams", "()Lorg/json/JSONObject;", "doOauthImmediately", "", "getLayoutId", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "show", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.authorize.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CouponAuthGuideDialog extends com.bytedance.android.livesdk.widget.CommonBottomDialog {
    private final View.OnClickListener a;
    private final Context b;
    private final JSONObject c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CouponAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/base/model/user/IUser;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements Consumer<com.bytedance.android.live.base.model.user.h> {
        public static final a a = new a();

        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.base.model.user.h hVar) {
            IHostCommerceServiceLive i = TTLiveSDKContext.getHostService().i();
            if (i != null) {
                try {
                    i.sendMessage(new JSONObject().put("applyNormalCoupon", true), (Function1) null);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CouponAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Throwable> {
        public static final b a = new b();

        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            if (th != null) {
                th.printStackTrace();
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CouponAuthGuideDialog(android.content.Context r3, org.json.JSONObject r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "outContext"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3)
            android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r3, r1)
            r2.b = r3
            r2.c = r4
            com.bytedance.android.livesdk.authorize.e$c r3 = new com.bytedance.android.livesdk.authorize.e$c
            r3.<init>()
            java.lang.Class<android.view.View$OnClickListener> r4 = android.view.View.OnClickListener.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            android.view.View$OnClickListener r3 = (android.view.View.OnClickListener) r3
            r2.a = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.authorize.CouponAuthGuideDialog.<init>(android.content.Context, org.json.JSONObject):void");
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_coupon_auth_confirm, "layout", "ttlive_dialog_coupon_auth_confirm");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setCanceledOnTouchOutside(true);
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tvAuthTitle, "id", "tvAuthTitle")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView, "tvAuthTitle");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_coupon_auth_guide_title, "string", "ttlive_coupon_auth_guide_title")), CharSequence.class, "com.byted.broadcast.lite"));
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tvAuthContent, "id", "tvAuthContent")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView2, "tvAuthContent");
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_coupon_auth_guide_sub_content, "string", "ttlive_coupon_auth_guide_sub_content")), CharSequence.class, "com.byted.broadcast.lite"));
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btnConfirm, "id", "btnConfirm")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView3, "btnConfirm");
        textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_coupon_auth_dialog_confirm_auth, "string", "ttlive_coupon_auth_dialog_confirm_auth")), CharSequence.class, "com.byted.broadcast.lite"));
        kotlin.n<String, String> a2 = CouponUtils.a.a(this.c.optInt("coupon_type", 0), this.c.optInt("coupon_threshold", 0), this.c.optInt("coupon_amount", 0));
        TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_coupon_info, "id", "tv_coupon_info")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView4, "tv_coupon_info");
        textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2.a(), CharSequence.class, "com.byted.broadcast.lite"));
        TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_coupon_num, "id", "tv_coupon_num")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView5, "tv_coupon_num");
        textView5.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2.b(), CharSequence.class, "com.byted.broadcast.lite"));
        findViewById(ZeusTransformUtils.mapRes(R.id.ivClose, "id", "ivClose")).setOnClickListener(this.a);
        ((ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_close, "id", "iv_close")), ImageView.class, "com.byted.broadcast.lite")).setOnClickListener(this.a);
        ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btnConfirm, "id", "btnConfirm")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: CouponAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.e$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CouponAuthGuideDialog.this.dismiss();
            CouponAuthGuideDialog.this.a();
            NewAuthReport.a.c(true);
        }
    }

    /* compiled from: CouponAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CouponAuthGuideDialog.this.dismiss();
            NewAuthReport.a.c(false);
        }
    }

    public void show() {
        super.show();
        NewAuthReport.a.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        com.bytedance.android.livesdk.user.f user = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
        if (user.d()) {
            return;
        }
        user.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setFromType(-1).setSource("coupon").setCouponState(true).build()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(a.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(b.a, Consumer.class, "com.byted.broadcast.lite"));
    }
}
