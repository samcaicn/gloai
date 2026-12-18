package com.bytedance.android.livesdk.chatroom.barrage.viewholder;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.emoji.api.a_;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.chatroom.barrage.view.StrokeColorTextView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.dc;
import com.bytedance.android.livesdk.setting.PrivilegeDanmakuSettingConfig;
import com.ss.ugc.live.barrage.view.BarrageLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AdvancedBarrageViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\b\u0010\u0013\u001a\u0004\u0018\u00010\nR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/barrage/viewholder/AdvancedBarrageViewHolder;", "", "itemView", "Landroid/view/View;", "barrageLayout", "Lcom/ss/ugc/live/barrage/view/BarrageLayout;", "danmakuSettingConfig", "Lcom/bytedance/android/livesdk/setting/PrivilegeDanmakuSettingConfig;", "(Landroid/view/View;Lcom/ss/ugc/live/barrage/view/BarrageLayout;Lcom/bytedance/android/livesdk/setting/PrivilegeDanmakuSettingConfig;)V", "barrage", "Lcom/bytedance/android/livesdk/chatroom/barrage/viewholder/AdvancedBarrage;", "textView", "Lcom/bytedance/android/livesdk/chatroom/barrage/view/StrokeColorTextView;", "bindView", "", "privilegeScreenChatMessage", "Lcom/bytedance/android/livesdk/message/model/PrivilegeScreenChatMessage;", "isPortrait", "", "getBarrage", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.barrage.d.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AdvancedBarrageViewHolder {
    private final StrokeColorTextView a;
    private AdvancedBarrage b;
    private final View c;
    private final BarrageLayout d;
    private PrivilegeDanmakuSettingConfig e;

    public AdvancedBarrageViewHolder(View view, BarrageLayout barrageLayout, PrivilegeDanmakuSettingConfig privilegeDanmakuSettingConfig) {
        l.d(view, "itemView");
        l.d(barrageLayout, "barrageLayout");
        l.d(privilegeDanmakuSettingConfig, "danmakuSettingConfig");
        this.c = view;
        this.d = barrageLayout;
        this.e = privilegeDanmakuSettingConfig;
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.advanced_barrage, "id", "advanced_barrage"));
        l.b(findViewById, "itemView.findViewById(R.id.advanced_barrage)");
        this.a = (StrokeColorTextView) ZeusTransformUtils.preCheckCast(findViewById, StrokeColorTextView.class, "com.byted.broadcast.lite");
    }

    public final void a(dc dcVar, boolean z, PrivilegeDanmakuSettingConfig privilegeDanmakuSettingConfig) {
        String nickName;
        l.d(dcVar, "privilegeScreenChatMessage");
        l.d(privilegeDanmakuSettingConfig, "danmakuSettingConfig");
        this.e = privilegeDanmakuSettingConfig;
        String str = dcVar.b;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        User user = dcVar.a;
        if (user != null && (nickName = user.getNickName()) != null) {
            spannableStringBuilder.append((CharSequence) ZeusTransformUtils.preCheckCast(nickName + (char) 65306, CharSequence.class, "com.byted.broadcast.lite"));
            spannableStringBuilder.setSpan(new StyleSpan(1), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) ZeusTransformUtils.preCheckCast(((a) ZeusTransformUtils.preCheckCast(e.a(a.class), a.class, "com.byted.broadcast.lite")).parseEmojiWithFontSize((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), privilegeDanmakuSettingConfig.getA().getE(), false), CharSequence.class, "com.byted.broadcast.lite"));
        this.a.setText((CharSequence) ZeusTransformUtils.preCheckCast(spannableStringBuilder, CharSequence.class, "com.byted.broadcast.lite"));
        if (dcVar.d == dc.f) {
            StrokeColorTextView strokeColorTextView = this.a;
            strokeColorTextView.a(privilegeDanmakuSettingConfig.getA().getM(), new float[]{0.0f, 1.0f});
            strokeColorTextView.setTextSize(0, privilegeDanmakuSettingConfig.getA().getE());
            strokeColorTextView.a(an.a(0.5f), -1);
            if (!z) {
                strokeColorTextView.b(privilegeDanmakuSettingConfig.getA().getO(), new float[]{0.0f, 1.0f});
            } else {
                strokeColorTextView.b(privilegeDanmakuSettingConfig.getA().getN(), new float[]{0.0f, 1.0f});
            }
            strokeColorTextView.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_barrage_advanced_background, "drawable", "ttlive_barrage_advanced_background")));
            strokeColorTextView.setAlpha(privilegeDanmakuSettingConfig.getD() / 100.0f);
        } else {
            StrokeColorTextView strokeColorTextView2 = this.a;
            strokeColorTextView2.setTextColor(privilegeDanmakuSettingConfig.getA().getP());
            strokeColorTextView2.setTextSize(0, privilegeDanmakuSettingConfig.getA().getE());
            strokeColorTextView2.a(an.a(0.5f), -1);
            if (!z) {
                strokeColorTextView2.setStrokeColor(privilegeDanmakuSettingConfig.getA().getR());
            } else {
                strokeColorTextView2.setStrokeColor(privilegeDanmakuSettingConfig.getA().getQ());
            }
            strokeColorTextView2.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_barrage_base_background, "drawable", "ttlive_barrage_base_background")));
            strokeColorTextView2.setAlpha(privilegeDanmakuSettingConfig.getD() / 100.0f);
        }
        this.b = new AdvancedBarrage(this.d, this.c, z, privilegeDanmakuSettingConfig);
    }

    /* renamed from: a, reason: from getter */
    public final AdvancedBarrage getB() {
        return this.b;
    }
}
