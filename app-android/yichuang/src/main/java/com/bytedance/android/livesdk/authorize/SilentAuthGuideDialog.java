package com.bytedance.android.livesdk.authorize;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.authroutine.impl.UrlClick;
import com.bytedance.android.livesdk.chatroom.model.AuthGuideDialogTitle;
import com.bytedance.android.livesdk.config.AccountAuthConfig;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.auth.IAuthDialogCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;

/* compiled from: SilentAuthGuideDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0003J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u0012\u0010\u0017\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0012H\u0016J\b\u0010\u001b\u001a\u00020\u0012H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/SilentAuthGuideDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "outContext", "Landroid/content/Context;", "callback", "Lcom/bytedance/android/livesdkapi/auth/IAuthDialogCallback;", "titleMap", "Lcom/bytedance/android/livesdk/chatroom/model/AuthGuideDialogTitle;", "showProtocolCheck", "", "(Landroid/content/Context;Lcom/bytedance/android/livesdkapi/auth/IAuthDialogCallback;Lcom/bytedance/android/livesdk/chatroom/model/AuthGuideDialogTitle;Z)V", "getCallback", "()Lcom/bytedance/android/livesdkapi/auth/IAuthDialogCallback;", "onCancelListener", "Landroid/view/View$OnClickListener;", "protocolConfirmDialog", "Lcom/bytedance/android/livesdk/authorize/SilentAuthProtocolDialog;", "doOauthImmediately", "", "getLayoutId", "", "getMainTitle", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "show", "showProtocolDialog", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.authorize.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SilentAuthGuideDialog extends com.bytedance.android.livesdk.widget.CommonBottomDialog {
    private final View.OnClickListener a;
    private SilentAuthProtocolDialog b;
    private final Context c;
    private final IAuthDialogCallback d;
    private final AuthGuideDialogTitle e;
    private final boolean f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/base/model/user/IUser;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.o$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements Consumer<com.bytedance.android.live.base.model.user.h> {
        public static final a a = new a();

        a() {
        }

        public final void a(com.bytedance.android.live.base.model.user.h hVar) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.o$b */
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
    public SilentAuthGuideDialog(android.content.Context r3, com.bytedance.android.livesdkapi.auth.IAuthDialogCallback r4, com.bytedance.android.livesdk.chatroom.model.AuthGuideDialogTitle r5, boolean r6) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<com.bytedance.android.livesdkapi.auth.IAuthDialogCallback> r0 = com.bytedance.android.livesdkapi.auth.IAuthDialogCallback.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.bytedance.android.livesdkapi.auth.IAuthDialogCallback r4 = (com.bytedance.android.livesdkapi.auth.IAuthDialogCallback) r4
            java.lang.String r0 = "outContext"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3)
            android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r3, r1)
            r2.c = r3
            r2.d = r4
            r2.e = r5
            r2.f = r6
            com.bytedance.android.livesdk.authorize.o$c r3 = new com.bytedance.android.livesdk.authorize.o$c
            r3.<init>()
            java.lang.Class<android.view.View$OnClickListener> r4 = android.view.View.OnClickListener.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            android.view.View$OnClickListener r3 = (android.view.View.OnClickListener) r3
            r2.a = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.authorize.SilentAuthGuideDialog.<init>(android.content.Context, com.bytedance.android.livesdkapi.auth.IAuthDialogCallback, com.bytedance.android.livesdk.chatroom.model.g, boolean):void");
    }

    /* renamed from: a, reason: from getter */
    public final IAuthDialogCallback getD() {
        return this.d;
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_silent_auth_confirm, "layout", "ttlive_dialog_silent_auth_confirm");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setCanceledOnTouchOutside(true);
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tvAuthTitle, "id", "tvAuthTitle")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView, "tvAuthTitle");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(b(), CharSequence.class, "com.byted.broadcast.lite"));
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tvAuthContent, "id", "tvAuthContent")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView2, "tvAuthContent");
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_silent_auth_guide_sub_content, "string", "ttlive_silent_auth_guide_sub_content")), CharSequence.class, "com.byted.broadcast.lite"));
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btnConfirm, "id", "btnConfirm")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView3, "btnConfirm");
        textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_coupon_silent_auth_dialog_confirm_auth, "string", "ttlive_coupon_silent_auth_dialog_confirm_auth")), CharSequence.class, "com.byted.broadcast.lite"));
        String string = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_dy_auth_protocol_dialog_content, "string", "ttlive_dy_auth_protocol_dialog_content"));
        String string2 = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_auth_guide_dy_user_agreement, "string", "ttlive_auth_guide_dy_user_agreement"));
        String string3 = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_auth_guide_dy_privacy_policy, "string", "ttlive_auth_guide_dy_privacy_policy"));
        kotlin.jvm.internal.l.b(string, "fullLinkText");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(string2, "userAgreementText");
        int a2 = kotlin.e.n.a(charSequence, string2, 0, false, 6, (Object) null);
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(string3, "privacyPolicyText");
        int a3 = kotlin.e.n.a(charSequence2, string3, 0, false, 6, (Object) null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite"));
        SettingKey<AccountAuthConfig> settingKey = LiveConfigSettingKeys.ACCOUNT_AUTH_GUIDE;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.ACCOUNT_AUTH_GUIDE");
        String g = ((AccountAuthConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), AccountAuthConfig.class, "com.byted.broadcast.lite")).getG();
        SettingKey<AccountAuthConfig> settingKey2 = LiveConfigSettingKeys.ACCOUNT_AUTH_GUIDE;
        kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.ACCOUNT_AUTH_GUIDE");
        String h = ((AccountAuthConfig) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), AccountAuthConfig.class, "com.byted.broadcast.lite")).getH();
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "context");
        spannableStringBuilder.setSpan(new UrlClick(context, h), a3, string3.length() + a3, 33);
        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context2, "context");
        spannableStringBuilder.setSpan(new UrlClick(context2, g), a2, string2.length() + a2, 33);
        Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context3, "context");
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ZeusTransformUtils.getResources(context3, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_std_link_4, "color", "ttlive_std_link_4"))), a3, string3.length() + a3, 33);
        Context context4 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context4, "context");
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ZeusTransformUtils.getResources(context4, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_std_link_4, "color", "ttlive_std_link_4"))), a2, string2.length() + a2, 33);
        setOnCancelListener((DialogInterface.OnCancelListener) ZeusTransformUtils.preCheckCast(new d(), DialogInterface.OnCancelListener.class, "com.byted.broadcast.lite"));
        findViewById(ZeusTransformUtils.mapRes(R.id.ivClose, "id", "ivClose")).setOnClickListener(this.a);
        ((ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_close, "id", "iv_close")), ImageView.class, "com.byted.broadcast.lite")).setOnClickListener(this.a);
        TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tvProtocol, "id", "tvProtocol")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView4, "tvProtocol");
        textView4.setMovementMethod(LinkMovementMethod.getInstance());
        TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tvProtocol, "id", "tvProtocol")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView5, "tvProtocol");
        textView5.setText((CharSequence) ZeusTransformUtils.preCheckCast(spannableStringBuilder, CharSequence.class, "com.byted.broadcast.lite"));
        if (!this.f) {
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.llProtoContainer, "id", "llProtoContainer")), LinearLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(linearLayout, "llProtoContainer");
            linearLayout.setVisibility(8);
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_close, "id", "iv_close")), ImageView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(imageView, "iv_close");
            imageView.setVisibility(8);
            LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.douyin_protect_tips_v1, "id", "douyin_protect_tips_v1")), LinearLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(linearLayout2, "douyin_protect_tips_v1");
            linearLayout2.setVisibility(8);
            LinearLayout linearLayout3 = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.douyin_protect_tips_v2, "id", "douyin_protect_tips_v2")), LinearLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(linearLayout3, "douyin_protect_tips_v2");
            linearLayout3.setVisibility(0);
        }
        ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btnConfirm, "id", "btnConfirm")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: SilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onCancel"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.o$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements DialogInterface.OnCancelListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            SilentAuthGuideDialog.this.getD().onCancel();
        }
    }

    /* compiled from: SilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.o$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CheckBox checkBox = (CheckBox) ZeusTransformUtils.preCheckCast(SilentAuthGuideDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.cbProtocol, "id", "cbProtocol")), CheckBox.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(checkBox, "cbProtocol");
            if (checkBox.isChecked() || !SilentAuthGuideDialog.this.f) {
                SilentAuthGuideDialog.this.dismiss();
                SilentAuthGuideDialog.this.c();
                NewAuthReport.a.a(true, true, true, "guide", false, (r14 & 32) != 0 ? false : false);
            } else {
                SilentAuthGuideDialog.this.dismiss();
                NewAuthReport.a.a(true, true, false, "guide", false, (r14 & 32) != 0 ? false : false);
                SilentAuthGuideDialog.this.d();
            }
        }
    }

    /* compiled from: SilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.o$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SilentAuthGuideDialog.this.getD().onCancel();
            SilentAuthGuideDialog.this.dismiss();
            NewAuthReport newAuthReport = NewAuthReport.a;
            CheckBox checkBox = (CheckBox) ZeusTransformUtils.preCheckCast(SilentAuthGuideDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.cbProtocol, "id", "cbProtocol")), CheckBox.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(checkBox, "cbProtocol");
            newAuthReport.a(false, true, checkBox.isChecked(), "guide", false, (r14 & 32) != 0 ? false : false);
        }
    }

    public void show() {
        super.show();
        NewAuthReport.a(NewAuthReport.a, true, "guide", false, false, 8, null);
    }

    private final String b() {
        if (this.e == null) {
            String string = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_silent_auth_guide_title_default, "string", "ttlive_silent_auth_guide_title_default"));
            kotlin.jvm.internal.l.b(string, "context.getString(R.stri…auth_guide_title_default)");
            return string;
        }
        com.bytedance.android.livesdk.chatroom.e a2 = com.bytedance.android.livesdk.chatroom.e.a();
        kotlin.jvm.internal.l.b(a2, "LiveOntologyInfoManager.getInstance()");
        String enterFromMerge = a2.getEnterFromMerge();
        if (enterFromMerge != null && kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(enterFromMerge, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("ad_union", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
            com.bytedance.android.livesdk.chatroom.e a3 = com.bytedance.android.livesdk.chatroom.e.a();
            kotlin.jvm.internal.l.b(a3, "LiveOntologyInfoManager.getInstance()");
            if (a3.e()) {
                return this.e.getExcitationTitle();
            }
            return this.e.getJustAdTitle();
        }
        return this.e.getDefaultTitle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        com.bytedance.android.livesdk.user.f user = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
        if (user.d()) {
            return;
        }
        user.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setFromType(-1).setSource("silent_auth_guide").build()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(a.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(b.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        SilentAuthProtocolDialog silentAuthProtocolDialog;
        if (this.b == null) {
            this.b = new SilentAuthProtocolDialog(this.c, false, false, 4, null);
        }
        SilentAuthProtocolDialog silentAuthProtocolDialog2 = this.b;
        if (silentAuthProtocolDialog2 != null && silentAuthProtocolDialog2.isShowing() && (silentAuthProtocolDialog = this.b) != null) {
            silentAuthProtocolDialog.dismiss();
        }
        SilentAuthProtocolDialog silentAuthProtocolDialog3 = this.b;
        if (silentAuthProtocolDialog3 != null) {
            silentAuthProtocolDialog3.show();
        }
    }
}
