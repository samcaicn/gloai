package com.bytedance.android.livesdk.broadcast.dialog;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.broadcast.presettings.PreBroadcastEvents;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PrePrivacyDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0012B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0014J\u0012\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0010\u001a\u00020\fH\u0014J\b\u0010\u0011\u001a\u00020\fH\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/dialog/PrePrivacyDialog;", "Lcom/bytedance/android/livesdk/broadcast/dialog/BaseGameBroadcastDialog;", "ctx", "Landroid/content/Context;", "listener", "Lcom/bytedance/android/livesdk/broadcast/dialog/PrePrivacyDialog$Listener;", "(Landroid/content/Context;Lcom/bytedance/android/livesdk/broadcast/dialog/PrePrivacyDialog$Listener;)V", "layoutId", "", "getLayoutId", "()I", "close", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onPositiveClick", "onStart", "Listener", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.a.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PrePrivacyDialog extends BaseGameBroadcastDialog {
    private final Context b;
    private final a c;

    /* compiled from: PrePrivacyDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/dialog/PrePrivacyDialog$Listener;", "", "onAgree", "", "onClose", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a();

        void b();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PrePrivacyDialog(android.content.Context r3, com.bytedance.android.livesdk.broadcast.dialog.PrePrivacyDialog.a r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<com.bytedance.android.livesdk.broadcast.a.i$a> r0 = com.bytedance.android.livesdk.broadcast.dialog.PrePrivacyDialog.a.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.bytedance.android.livesdk.broadcast.a.i$a r4 = (com.bytedance.android.livesdk.broadcast.dialog.PrePrivacyDialog.a) r4
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3)
            android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r3, r1)
            r2.b = r3
            r2.c = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.dialog.PrePrivacyDialog.<init>(android.content.Context, com.bytedance.android.livesdk.broadcast.a.i$a):void");
    }

    @Override // com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog, android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        a("抖音开播设置");
        e();
        b("同意并开始直播");
    }

    @Override // com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog
    public int b() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_pre_privacy_dialog, "layout", "ttlive_layout_pre_privacy_dialog");
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        PreBroadcastEvents.a.g();
        StringBuilder sb = new StringBuilder();
        sb.append("请阅读并同意");
        int length = sb.length();
        sb.append("抖音主播入驻协议");
        SpannableString spannableString = new SpannableString((CharSequence) ZeusTransformUtils.preCheckCast(sb.toString(), CharSequence.class, "com.byted.broadcast.lite"));
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#84BBF2")), length, sb.length(), 33);
        spannableString.setSpan(new b(), length, sb.length(), 33);
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_agreement, "id", "tv_agreement")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "agreementTv");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(spannableString, CharSequence.class, "com.byted.broadcast.lite"));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* compiled from: PrePrivacyDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/broadcast/dialog/PrePrivacyDialog$onStart$1", "Landroid/text/style/ClickableSpan;", "onClick", "", "widget", "Landroid/view/View;", "updateDrawState", "ds", "Landroid/text/TextPaint;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.i$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends ClickableSpan {
        b() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            l.d(widget, "widget");
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(PrePrivacyDialog.this.b, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                SettingKey<String> settingKey = LiveConfigSettingKeys.LIVE_TOB_PRE_AGREEMENT;
                l.b(settingKey, "LiveConfigSettingKeys.LIVE_TOB_PRE_AGREEMENT");
                liveService.handleSchema(context, Uri.parse((String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite")));
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds) {
            l.d(ds, "ds");
            ds.setUnderlineText(false);
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog
    public void h() {
        super.h();
        PreBroadcastEvents.a.a("close");
        this.c.a();
    }

    @Override // com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog
    public void f() {
        super.f();
        PreBroadcastEvents.a.a("agree");
        this.c.b();
    }
}
