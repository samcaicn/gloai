package com.bytedance.android.livesdk.authorize;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.chatroom.event.ab;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.OneKeyAuth;
import com.bytedance.android.livesdk.config.OneKeyAuthDialogTitleConfig;
import com.bytedance.android.livesdk.config.Passive;
import com.bytedance.android.livesdk.config.Title;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.filter.s;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.auth.IAuthDialogCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;

/* compiled from: NewAuthConfirmDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0002J\u0012\u0010\u0019\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/NewAuthConfirmDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "context", "Landroid/content/Context;", "encryptedPhoneNumber", "", "callback", "Lcom/bytedance/android/livesdkapi/auth/IAuthDialogCallback;", "needHint", "", "(Landroid/content/Context;Ljava/lang/String;Lcom/bytedance/android/livesdkapi/auth/IAuthDialogCallback;Z)V", "getCallback", "()Lcom/bytedance/android/livesdkapi/auth/IAuthDialogCallback;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getEncryptedPhoneNumber", "()Ljava/lang/String;", "getNeedHint", "()Z", "useOneKeyAuth", "dismiss", "", "getLayoutId", "", "getSceneTitle", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.authorize.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NewAuthConfirmDialog extends com.bytedance.android.livesdk.widget.CommonBottomDialog {
    public static final a a = new a(null);
    private static boolean g;
    private final CompositeDisposable b;
    private boolean c;
    private final String d;
    private final IAuthDialogCallback e;
    private final boolean f;

    /* compiled from: NewAuthConfirmDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/event/LiveLoginEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.i$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<ab> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((ab) ZeusTransformUtils.preCheckCast(obj, ab.class, "com.byted.broadcast.lite"));
        }

        public final void a(ab abVar) {
            if (abVar.a) {
                NewAuthConfirmDialog.this.dismiss();
            }
        }
    }

    /* renamed from: a, reason: from getter */
    public final IAuthDialogCallback getE() {
        return this.e;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NewAuthConfirmDialog(android.content.Context r3, java.lang.String r4, com.bytedance.android.livesdkapi.auth.IAuthDialogCallback r5, boolean r6) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<com.bytedance.android.livesdkapi.auth.IAuthDialogCallback> r0 = com.bytedance.android.livesdkapi.auth.IAuthDialogCallback.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            com.bytedance.android.livesdkapi.auth.IAuthDialogCallback r5 = (com.bytedance.android.livesdkapi.auth.IAuthDialogCallback) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.l.d(r5, r0)
            r2.<init>(r3)
            r2.d = r4
            r2.e = r5
            r2.f = r6
            io.reactivex.disposables.CompositeDisposable r3 = new io.reactivex.disposables.CompositeDisposable
            r3.<init>()
            r2.b = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.authorize.NewAuthConfirmDialog.<init>(android.content.Context, java.lang.String, com.bytedance.android.livesdkapi.auth.IAuthDialogCallback, boolean):void");
    }

    /* compiled from: NewAuthConfirmDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/NewAuthConfirmDialog$Companion;", "", "()V", "isAuthShowing", "", "()Z", "setAuthShowing", "(Z)V", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final boolean a() {
            return NewAuthConfirmDialog.g;
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_new_auth_confirm, "layout", "ttlive_dialog_new_auth_confirm");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        g = true;
        this.c = !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.d, CharSequence.class, "com.byted.broadcast.lite"));
        NewAuthReport.a.a(this.c);
        SettingKey<OneKeyAuthDialogTitleConfig> settingKey = LiveConfigSettingKeys.LIVE_ONE_KEY_AUTH_DIALOG_TITLE;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…ONE_KEY_AUTH_DIALOG_TITLE");
        OneKeyAuthDialogTitleConfig oneKeyAuthDialogTitleConfig = (OneKeyAuthDialogTitleConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), OneKeyAuthDialogTitleConfig.class, "com.byted.broadcast.lite");
        setOnCancelListener((DialogInterface.OnCancelListener) ZeusTransformUtils.preCheckCast(new b(), DialogInterface.OnCancelListener.class, "com.byted.broadcast.lite"));
        findViewById(ZeusTransformUtils.mapRes(R.id.ivClose, "id", "ivClose")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        if (this.c) {
            OneKeyAuth b2 = oneKeyAuthDialogTitleConfig.getB();
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tvAuthTitle, "id", "tvAuthTitle")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView, "tvAuthTitle");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(c(), CharSequence.class, "com.byted.broadcast.lite"));
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tvAuthContent, "id", "tvAuthContent")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView2, "tvAuthContent");
            textView2.setVisibility(0);
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tvAuthContent, "id", "tvAuthContent")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView3, "tvAuthContent");
            String b3 = b2.getB();
            String str = this.d;
            if (str == null) {
                str = "";
            }
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(kotlin.e.n.a(b3, "*", str, false, 4, (Object) null), CharSequence.class, "com.byted.broadcast.lite"));
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.llProtoContainer, "id", "llProtoContainer")), LinearLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(linearLayout, "llProtoContainer");
            linearLayout.setVisibility(0);
            TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tvProtocol, "id", "tvProtocol")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView4, "tvProtocol");
            j.b(textView4, true);
            TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btnDouyinAuth, "id", "btnDouyinAuth")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView5, "btnDouyinAuth");
            textView5.setVisibility(0);
            TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btnConfirm, "id", "btnConfirm")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView6, "btnConfirm");
            textView6.setText((CharSequence) ZeusTransformUtils.preCheckCast(b2.getA(), CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            Passive c2 = oneKeyAuthDialogTitleConfig.getC();
            TextView textView7 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tvAuthTitle, "id", "tvAuthTitle")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView7, "tvAuthTitle");
            textView7.setText((CharSequence) ZeusTransformUtils.preCheckCast(c2.getB(), CharSequence.class, "com.byted.broadcast.lite"));
            TextView textView8 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btnConfirm, "id", "btnConfirm")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView8, "btnConfirm");
            textView8.setText((CharSequence) ZeusTransformUtils.preCheckCast(c2.getA(), CharSequence.class, "com.byted.broadcast.lite"));
            TextView textView9 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tvAuthContent, "id", "tvAuthContent")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView9, "tvAuthContent");
            textView9.setVisibility(8);
            LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.llProtoContainer, "id", "llProtoContainer")), LinearLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(linearLayout2, "llProtoContainer");
            linearLayout2.setVisibility(8);
            TextView textView10 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btnDouyinAuth, "id", "btnDouyinAuth")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView10, "btnDouyinAuth");
            textView10.setVisibility(8);
        }
        ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btnDouyinAuth, "id", "btnDouyinAuth")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btnConfirm, "id", "btnConfirm")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        Observable a2 = com.bytedance.android.livesdk.ak.a.a().a(ab.class);
        kotlin.jvm.internal.l.b(a2, "RxBus.getInstance().regi…veLoginEvent::class.java)");
        com.bytedance.android.live.core.rxutils.k.a(com.bytedance.android.live.core.rxutils.k.b(a2).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite")), this.b);
    }

    /* compiled from: NewAuthConfirmDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onCancel"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.i$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            NewAuthReport.a.a(NewAuthConfirmDialog.this.c, NewAuthReport.a.a());
            NewAuthConfirmDialog.this.getE().onCancel();
        }
    }

    /* compiled from: NewAuthConfirmDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.i$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            NewAuthReport.a.a(NewAuthConfirmDialog.this.c, NewAuthReport.a.a());
            NewAuthConfirmDialog.this.getE().onCancel();
            NewAuthConfirmDialog.this.dismiss();
        }
    }

    /* compiled from: NewAuthConfirmDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.i$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            NewAuthReport.a.a(NewAuthConfirmDialog.this.c, NewAuthReport.a.c());
            NewAuthConfirmDialog.this.getE().onExtraButtonClicked("USE_DY_AUTH");
            NewAuthConfirmDialog.this.dismiss();
        }
    }

    /* compiled from: NewAuthConfirmDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.i$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            NewAuthReport.a.a(NewAuthConfirmDialog.this.c, NewAuthReport.a.b());
            if (NewAuthConfirmDialog.this.c) {
                CheckBox checkBox = (CheckBox) ZeusTransformUtils.preCheckCast(NewAuthConfirmDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.cbProtocol, "id", "cbProtocol")), CheckBox.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(checkBox, "cbProtocol");
                if (!checkBox.isChecked()) {
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(NewAuthConfirmDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(context, "context");
                    new ProtocolConfirmDialog(context, NewAuthConfirmDialog.this.getE()).show();
                    NewAuthConfirmDialog.this.dismiss();
                }
            }
            NewAuthConfirmDialog.this.getE().onConfirm();
            NewAuthConfirmDialog.this.dismiss();
        }
    }

    public void dismiss() {
        super.dismiss();
        this.b.clear();
        g = false;
    }

    private final String c() {
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(LoginParams.class);
        if (!ZeusTransformUtils.instanceOf(a2, s.class)) {
            a2 = null;
        }
        s sVar = (s) ZeusTransformUtils.preCheckCast(a2, s.class, "com.byted.broadcast.lite");
        LoginParams loginParams = sVar != null ? sVar.a : null;
        String b2 = loginParams != null ? loginParams.b() : null;
        String d2 = loginParams != null ? loginParams.d() : null;
        String c2 = loginParams != null ? loginParams.c() : null;
        SettingKey<OneKeyAuthDialogTitleConfig> settingKey = LiveConfigSettingKeys.LIVE_ONE_KEY_AUTH_DIALOG_TITLE;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…ONE_KEY_AUTH_DIALOG_TITLE");
        Title c3 = ((OneKeyAuthDialogTitleConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), OneKeyAuthDialogTitleConfig.class, "com.byted.broadcast.lite")).getB().getC();
        StringBuilder sb = new StringBuilder();
        sb.append("loginSource:");
        sb.append(b2);
        sb.append(" actionType:");
        sb.append(d2);
        sb.append(" enterFrom:");
        sb.append(loginParams != null ? loginParams.c() : null);
        com.bytedance.android.live.core.b_.a.d("NewAuthGuide", sb.toString());
        if (d2 != null) {
            int hashCode = d2.hashCode();
            if (hashCode != -573204857) {
                if (hashCode != 570580279) {
                    if (hashCode == 592288702 && d2.equals("red_envelope")) {
                        return c3.getE();
                    }
                } else if (d2.equals("gift_send")) {
                    return c3.getI();
                }
            } else if (d2.equals("livesdk_click_product")) {
                return c3.getN();
            }
        }
        if (kotlin.jvm.internal.l.a(b2, "follow")) {
            if (kotlin.jvm.internal.l.a(c2, "search_result")) {
                return c3.getK();
            }
            return c3.getA();
        }
        if (b2 != null) {
            switch (b2.hashCode()) {
                case -1656187844:
                    if (b2.equals("charge_record")) {
                        return c3.getP();
                    }
                    break;
                case -934521548:
                    if (b2.equals("report")) {
                        return c3.getC();
                    }
                    break;
                case -726814093:
                    if (b2.equals("coin_task")) {
                        return c3.getG();
                    }
                    break;
                case -167677288:
                    if (b2.equals("red_package")) {
                        return c3.getF();
                    }
                    break;
                case 3003872:
                    if (b2.equals("atTA")) {
                        return c3.getB();
                    }
                    break;
                case 3172656:
                    if (b2.equals("gift")) {
                        return c3.getI();
                    }
                    break;
                case 3321751:
                    if (b2.equals("like")) {
                        return c3.getJ();
                    }
                    break;
                case 256771786:
                    if (b2.equals("ranklist")) {
                        return c3.getO();
                    }
                    break;
                case 354670409:
                    if (b2.equals("lottery")) {
                        return c3.getE();
                    }
                    break;
                case 950398559:
                    if (b2.equals("comment")) {
                        return c3.getH();
                    }
                    break;
                case 1266364425:
                    if (b2.equals("short_touch_coupon")) {
                        return c3.getD();
                    }
                    break;
                case 2127484579:
                    if (b2.equals("personality_gift_task")) {
                        return c3.getG();
                    }
                    break;
            }
        }
        return c3.getQ();
    }
}
