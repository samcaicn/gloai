package com.bytedance.android.livesdk.authorize;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.Agreement;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.OneKeyAuthDialogTitleConfig;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.auth.IAuthDialogCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: NewAuthConfirmDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/ProtocolConfirmDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "context", "Landroid/content/Context;", "callback", "Lcom/bytedance/android/livesdkapi/auth/IAuthDialogCallback;", "(Landroid/content/Context;Lcom/bytedance/android/livesdkapi/auth/IAuthDialogCallback;)V", "getCallback", "()Lcom/bytedance/android/livesdkapi/auth/IAuthDialogCallback;", "getLayoutId", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.authorize.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ProtocolConfirmDialog extends com.bytedance.android.livesdk.widget.CommonBottomDialog {
    private final IAuthDialogCallback a;

    /* renamed from: a, reason: from getter */
    public final IAuthDialogCallback getA() {
        return this.a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ProtocolConfirmDialog(android.content.Context r3, com.bytedance.android.livesdkapi.auth.IAuthDialogCallback r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<com.bytedance.android.livesdkapi.auth.IAuthDialogCallback> r0 = com.bytedance.android.livesdkapi.auth.IAuthDialogCallback.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.bytedance.android.livesdkapi.auth.IAuthDialogCallback r4 = (com.bytedance.android.livesdkapi.auth.IAuthDialogCallback) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3)
            r2.a = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.authorize.ProtocolConfirmDialog.<init>(android.content.Context, com.bytedance.android.livesdkapi.auth.IAuthDialogCallback):void");
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_new_auth_proto_confirm, "layout", "ttlive_dialog_new_auth_proto_confirm");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tvProtoContent, "id", "tvProtoContent")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView, "tvProtoContent");
        j.b(textView, false);
        SettingKey<OneKeyAuthDialogTitleConfig> settingKey = LiveConfigSettingKeys.LIVE_ONE_KEY_AUTH_DIALOG_TITLE;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…ONE_KEY_AUTH_DIALOG_TITLE");
        Agreement a2 = ((OneKeyAuthDialogTitleConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), OneKeyAuthDialogTitleConfig.class, "com.byted.broadcast.lite")).getA();
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tvProtoTitle, "id", "tvProtoTitle")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView2, "tvProtoTitle");
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2.getB(), CharSequence.class, "com.byted.broadcast.lite"));
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btnProtoConfirm, "id", "btnProtoConfirm")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView3, "btnProtoConfirm");
        textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2.getA(), CharSequence.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btnProtoConfirm, "id", "btnProtoConfirm")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        setOnCancelListener((DialogInterface.OnCancelListener) ZeusTransformUtils.preCheckCast(new b(), DialogInterface.OnCancelListener.class, "com.byted.broadcast.lite"));
        findViewById(ZeusTransformUtils.mapRes(R.id.ivProtoClose, "id", "ivProtoClose")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        NewAuthReport.a.b(true);
    }

    /* compiled from: NewAuthConfirmDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.m$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            NewAuthReport.a.b(true, NewAuthReport.a.d());
            ProtocolConfirmDialog.this.getA().onConfirm();
            ProtocolConfirmDialog.this.dismiss();
        }
    }

    /* compiled from: NewAuthConfirmDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onCancel"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.m$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            NewAuthReport.a.b(true, NewAuthReport.a.a());
            ProtocolConfirmDialog.this.getA().onCancel();
        }
    }

    /* compiled from: NewAuthConfirmDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.m$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            NewAuthReport.a.b(true, NewAuthReport.a.a());
            ProtocolConfirmDialog.this.getA().onCancel();
            ProtocolConfirmDialog.this.dismiss();
        }
    }
}
