package com.bytedance.android.livesdk.authorize;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.chatroom.authroutine.impl.UrlClick;
import com.bytedance.android.livesdk.config.AccountAuthConfig;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: NewAuthConfirmDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002¨\u0006\u0006"}, d2 = {"bindPrivacyText", "", "linkTv", "Landroid/widget/TextView;", "isCheckBox", "", "livesdk_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class j {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(TextView textView, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(z ? "已" : "请");
        sb.append("阅读并同意 抖音用户协议 和 抖音隐私政策");
        String sb2 = sb.toString();
        int a = kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(sb2, CharSequence.class, "com.byted.broadcast.lite"), "抖音隐私政策", 0, false, 6, (Object) null);
        int a2 = kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(sb2, CharSequence.class, "com.byted.broadcast.lite"), "抖音用户协议", 0, false, 6, (Object) null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence) ZeusTransformUtils.preCheckCast(sb2, CharSequence.class, "com.byted.broadcast.lite"));
        SettingKey<AccountAuthConfig> settingKey = LiveConfigSettingKeys.ACCOUNT_AUTH_GUIDE;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.ACCOUNT_AUTH_GUIDE");
        String g = ((AccountAuthConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), AccountAuthConfig.class, "com.byted.broadcast.lite")).getG();
        SettingKey<AccountAuthConfig> settingKey2 = LiveConfigSettingKeys.ACCOUNT_AUTH_GUIDE;
        kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.ACCOUNT_AUTH_GUIDE");
        String h = ((AccountAuthConfig) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), AccountAuthConfig.class, "com.byted.broadcast.lite")).getH();
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "linkTv.context");
        UrlClick urlClick = new UrlClick(context, h);
        int i = a + 6;
        spannableStringBuilder.setSpan(urlClick, a, i, 33);
        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context2, "linkTv.context");
        UrlClick urlClick2 = new UrlClick(context2, g);
        int i2 = a2 + 6;
        spannableStringBuilder.setSpan(urlClick2, a2, i2, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_room_notice_dialog_details_color, "color", "ttlive_room_notice_dialog_details_color"))), a, i, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_room_notice_dialog_details_color, "color", "ttlive_room_notice_dialog_details_color"))), a2, i2, 33);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(0);
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(spannableStringBuilder, CharSequence.class, "com.byted.broadcast.lite"));
    }
}
