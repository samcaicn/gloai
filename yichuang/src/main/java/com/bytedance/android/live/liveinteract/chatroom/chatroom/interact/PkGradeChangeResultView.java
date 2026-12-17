package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PkGradeChangeResultView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u001a\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkGradeChangeResultView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "updateByGradeChange", "", "battleStarActivityGradeChange", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleStarActivityGradeChange;", "updateByResultStr", "string", "", "result", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder$PkResult;", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PkGradeChangeResultView extends ConstraintLayout {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4842a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private HashMap f4843b;

    public PkGradeChangeResultView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    public View a(int i) {
        if (this.f4843b == null) {
            this.f4843b = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.f4843b.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f4843b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PkGradeChangeResultView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = com.byted.broadcast.lite.R.layout.ttlive_item_pk_grade_change_result_view
            java.lang.String r5 = "layout"
            java.lang.String r0 = "ttlive_item_pk_grade_change_result_view"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r3, r4, r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkGradeChangeResultView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public /* synthetic */ PkGradeChangeResultView(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* compiled from: PkGradeChangeResultView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkGradeChangeResultView$Companion;", "", "()V", "ALPHA_IN_DURATION", "", "ALPHA_IN_START_DELAY", "ANIM_OUT_DURATION", "ANIM_OUT_START_DELAY", "ENLARGE_DURATION", "ENLARGE_FROM", "", "INTERPOLATOR_CONTROL_X1", "INTERPOLATOR_CONTROL_X2", "INTERPOLATOR_CONTROL_Y1", "INTERPOLATOR_CONTROL_Y2", "ONE_SCALE", "SHRINK_DURATION", "SHRINK_FROM", "SHRINK_TO", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.bytedance.android.livesdkapi.depend.model.live.BattleStarActivityGradeChange r15) {
        /*
            Method dump skipped, instructions count: 1020
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkGradeChangeResultView.a(com.bytedance.android.livesdkapi.depend.model.live.BattleStarActivityGradeChange):void");
    }

    public final void a(String str, c.e eVar) {
        if (str == null) {
            setVisibility(8);
            return;
        }
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_grade_change, "id", "tv_grade_change")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "tv_grade_change");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_star, "id", "iv_star")), ImageView.class, "com.byted.broadcast.lite");
        l.b(imageView, "iv_star");
        imageView.setVisibility(8);
        ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_grade_change, "id", "tv_grade_change")), TextView.class, "com.byted.broadcast.lite")).setPadding(an.a(6.0f), 0, an.a(6.0f), 0);
        if (eVar != null) {
            int i = g.f5039a[eVar.ordinal()];
            if (i == 1) {
                ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_grade_change, "id", "tv_grade_change")), TextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor("#362A80"));
                SettingKey settingKey = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                l.b(settingKey, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                Map map = (Map) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Map.class, "com.byted.broadcast.lite");
                if (!(map == null || map.isEmpty())) {
                    SettingKey settingKey2 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                    l.b(settingKey2, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                    com.bytedance.android.livesdk.config.an anVar = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Map.class, "com.byted.broadcast.lite")).get(5L), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                    CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(anVar != null ? anVar.Y : null, CharSequence.class, "com.byted.broadcast.lite");
                    if (!(charSequence == null || charSequence.length() == 0)) {
                        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_bg, "id", "iv_bg")), HSImageView.class, "com.byted.broadcast.lite");
                        SettingKey settingKey3 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                        l.b(settingKey3, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                        com.bytedance.android.livesdk.config.an anVar2 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), Map.class, "com.byted.broadcast.lite")).get(5L), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                        com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, anVar2 != null ? anVar2.Y : null);
                        return;
                    }
                }
                ((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_bg, "id", "iv_bg")), HSImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_pk_rank_season_draw_result_bg, "drawable", "ttlive_pk_rank_season_draw_result_bg"));
                return;
            }
            if (i == 2) {
                ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_grade_change, "id", "tv_grade_change")), TextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor("#FFFFFF"));
                SettingKey settingKey4 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                l.b(settingKey4, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                Map map2 = (Map) ZeusTransformUtils.preCheckCast(settingKey4.getValue(), Map.class, "com.byted.broadcast.lite");
                if (!(map2 == null || map2.isEmpty())) {
                    SettingKey settingKey5 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                    l.b(settingKey5, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                    com.bytedance.android.livesdk.config.an anVar3 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey5.getValue(), Map.class, "com.byted.broadcast.lite")).get(5L), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                    CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(anVar3 != null ? anVar3.W : null, CharSequence.class, "com.byted.broadcast.lite");
                    if (!(charSequence2 == null || charSequence2.length() == 0)) {
                        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_bg, "id", "iv_bg")), HSImageView.class, "com.byted.broadcast.lite");
                        SettingKey settingKey6 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                        l.b(settingKey6, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                        com.bytedance.android.livesdk.config.an anVar4 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey6.getValue(), Map.class, "com.byted.broadcast.lite")).get(5L), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                        com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView2, anVar4 != null ? anVar4.W : null);
                        return;
                    }
                }
                ((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_bg, "id", "iv_bg")), HSImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_pk_result_text_win_bg, "drawable", "ttlive_pk_result_text_win_bg"));
                return;
            }
        }
        ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_grade_change, "id", "tv_grade_change")), TextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor("#33409F"));
        SettingKey settingKey7 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
        l.b(settingKey7, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
        Map map3 = (Map) ZeusTransformUtils.preCheckCast(settingKey7.getValue(), Map.class, "com.byted.broadcast.lite");
        if (!(map3 == null || map3.isEmpty())) {
            SettingKey settingKey8 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
            l.b(settingKey8, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
            com.bytedance.android.livesdk.config.an anVar5 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey8.getValue(), Map.class, "com.byted.broadcast.lite")).get(5L), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
            CharSequence charSequence3 = (CharSequence) ZeusTransformUtils.preCheckCast(anVar5 != null ? anVar5.Z : null, CharSequence.class, "com.byted.broadcast.lite");
            if (!(charSequence3 == null || charSequence3.length() == 0)) {
                HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_bg, "id", "iv_bg")), HSImageView.class, "com.byted.broadcast.lite");
                SettingKey settingKey9 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                l.b(settingKey9, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                com.bytedance.android.livesdk.config.an anVar6 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey9.getValue(), Map.class, "com.byted.broadcast.lite")).get(5L), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView3, anVar6 != null ? anVar6.Z : null);
                return;
            }
        }
        ((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_bg, "id", "iv_bg")), HSImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_pk_rank_season_down_result_bg, "drawable", "ttlive_pk_rank_season_down_result_bg"));
    }
}
