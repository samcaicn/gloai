package com.bytedance.android.live.liveinteract.widget.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: PkResultConsecutiveVictoryInfoLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0002J \u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J \u0010\u0013\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012J\u0006\u0010\u0017\u001a\u00020\fJ\u0006\u0010\u0018\u001a\u00020\f¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PkResultConsecutiveVictoryInfoLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "init", "", "loadVictoryBackground", "view", "Lcom/bytedance/android/live/core/widget/HSImageView;", "countNum", "skinType", "", "setData", "result", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder$PkResult;", "consecutiveCount", "startInAnimation", "startOutAnimation", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PkResultConsecutiveVictoryInfoLayout extends ConstraintLayout {
    public static final a a = new a(null);
    private HashMap b;

    /* JADX WARN: Multi-variable type inference failed */
    public View a(int i) {
        if (this.b == null) {
            this.b = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.b.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* compiled from: PkResultConsecutiveVictoryInfoLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PkResultConsecutiveVictoryInfoLayout$Companion;", "", "()V", "BACKGROUND_UPPER_LIMIT_BRONZE", "", "BACKGROUND_UPPER_LIMIT_GOLD", "BACKGROUND_UPPER_LIMIT_PLATINUM", "BACKGROUND_UPPER_LIMIT_SILVER", "IN_ANIMATION_DURATION", "", "OUT_ANIMATION_DURATION", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PkResultConsecutiveVictoryInfoLayout(android.content.Context r3, android.util.AttributeSet r4) {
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
            r2.<init>(r3, r4)
            r2.c()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.PkResultConsecutiveVictoryInfoLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private final void c() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_result_consecutive_victory_info, "layout", "ttlive_view_pk_result_consecutive_victory_info"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), true, "com.byted.broadcast.lite");
    }

    public final void a(c.e eVar, long j, long j2) {
        if (eVar != null) {
            int i = m.a[eVar.ordinal()];
            if (i == 1) {
                HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_consecutive_win_goon_info, "id", "iv_consecutive_win_goon_info")), HSImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(hSImageView, "iv_consecutive_win_goon_info");
                int i2 = (int) (1 + j2);
                a(hSImageView, i2, j);
                if (j2 >= 99) {
                    TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_consecutive_win_goon_info, "id", "tv_consecutive_win_goon_info")), TextView.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(textView, "tv_consecutive_win_goon_info");
                    textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_consecutive_upper_limit_win_count, "string", "ttlive_interact_pk_consecutive_upper_limit_win_count")), CharSequence.class, "com.byted.broadcast.lite"));
                } else {
                    TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_consecutive_win_goon_info, "id", "tv_consecutive_win_goon_info")), TextView.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(textView2, "tv_consecutive_win_goon_info");
                    textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_consecutive_win_count, "string", "ttlive_interact_pk_consecutive_win_count"), new Object[]{Integer.valueOf(i2)}), CharSequence.class, "com.byted.broadcast.lite"));
                }
                FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.goon_container, "id", "goon_container")), FrameLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(frameLayout, "goon_container");
                frameLayout.setVisibility(0);
                return;
            }
            if (i == 2) {
                if (j2 > 99) {
                    TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_consecutive_win_interrupt_info, "id", "tv_consecutive_win_interrupt_info")), TextView.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(textView3, "tv_consecutive_win_interrupt_info");
                    textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_consecutive_upper_limit_win_count_interrupt, "string", "ttlive_interact_pk_consecutive_upper_limit_win_count_interrupt")), CharSequence.class, "com.byted.broadcast.lite"));
                } else {
                    TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_consecutive_win_interrupt_info, "id", "tv_consecutive_win_interrupt_info")), TextView.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(textView4, "tv_consecutive_win_interrupt_info");
                    textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_consecutive_win_count_interrupt, "string", "ttlive_interact_pk_consecutive_win_count_interrupt"), new Object[]{Long.valueOf(j2)}), CharSequence.class, "com.byted.broadcast.lite"));
                }
                FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.interrupt_container, "id", "interrupt_container")), FrameLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(frameLayout2, "interrupt_container");
                frameLayout2.setVisibility(0);
                return;
            }
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.view_container, "id", "view_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(constraintLayout, "view_container");
        constraintLayout.setVisibility(8);
    }

    private final void a(HSImageView hSImageView, int i, long j) {
        if (i < 10) {
            SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
            Map map = (Map) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Map.class, "com.byted.broadcast.lite");
            if (!(map == null || map.isEmpty())) {
                SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey2 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                com.bytedance.android.livesdk.config.an anVar = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(anVar != null ? anVar.F : null, CharSequence.class, "com.byted.broadcast.lite");
                if (!(charSequence == null || charSequence.length() == 0)) {
                    SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey3 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                    kotlin.jvm.internal.l.b(settingKey3, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                    com.bytedance.android.livesdk.config.an anVar2 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                    com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, anVar2 != null ? anVar2.F : null);
                    return;
                }
            }
            hSImageView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_pk_result_consecutive_victory_bronze, "drawable", "ttlive_bg_pk_result_consecutive_victory_bronze"));
            return;
        }
        if (i < 25) {
            SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey4 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
            kotlin.jvm.internal.l.b(settingKey4, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(settingKey4.getValue(), Map.class, "com.byted.broadcast.lite");
            if (!(map2 == null || map2.isEmpty())) {
                SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey5 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                kotlin.jvm.internal.l.b(settingKey5, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                com.bytedance.android.livesdk.config.an anVar3 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey5.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(anVar3 != null ? anVar3.G : null, CharSequence.class, "com.byted.broadcast.lite");
                if (!(charSequence2 == null || charSequence2.length() == 0)) {
                    SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey6 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                    kotlin.jvm.internal.l.b(settingKey6, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                    com.bytedance.android.livesdk.config.an anVar4 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey6.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                    com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, anVar4 != null ? anVar4.G : null);
                    return;
                }
            }
            hSImageView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_pk_result_consecutive_victory_silver, "drawable", "ttlive_bg_pk_result_consecutive_victory_silver"));
            return;
        }
        if (i < 50) {
            SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey7 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
            kotlin.jvm.internal.l.b(settingKey7, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(settingKey7.getValue(), Map.class, "com.byted.broadcast.lite");
            if (!(map3 == null || map3.isEmpty())) {
                SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey8 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                kotlin.jvm.internal.l.b(settingKey8, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                com.bytedance.android.livesdk.config.an anVar5 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey8.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                CharSequence charSequence3 = (CharSequence) ZeusTransformUtils.preCheckCast(anVar5 != null ? anVar5.H : null, CharSequence.class, "com.byted.broadcast.lite");
                if (!(charSequence3 == null || charSequence3.length() == 0)) {
                    SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey9 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                    kotlin.jvm.internal.l.b(settingKey9, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                    com.bytedance.android.livesdk.config.an anVar6 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey9.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                    com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, anVar6 != null ? anVar6.H : null);
                    return;
                }
            }
            hSImageView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_pk_result_consecutive_victory_gold, "drawable", "ttlive_bg_pk_result_consecutive_victory_gold"));
            return;
        }
        if (i < 99) {
            SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey10 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
            kotlin.jvm.internal.l.b(settingKey10, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
            Map map4 = (Map) ZeusTransformUtils.preCheckCast(settingKey10.getValue(), Map.class, "com.byted.broadcast.lite");
            if (!(map4 == null || map4.isEmpty())) {
                SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey11 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                kotlin.jvm.internal.l.b(settingKey11, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                com.bytedance.android.livesdk.config.an anVar7 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey11.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                CharSequence charSequence4 = (CharSequence) ZeusTransformUtils.preCheckCast(anVar7 != null ? anVar7.I : null, CharSequence.class, "com.byted.broadcast.lite");
                if (!(charSequence4 == null || charSequence4.length() == 0)) {
                    SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey12 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                    kotlin.jvm.internal.l.b(settingKey12, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                    com.bytedance.android.livesdk.config.an anVar8 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey12.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                    com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, anVar8 != null ? anVar8.I : null);
                    return;
                }
            }
            hSImageView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_pk_result_consecutive_victory_platinum, "drawable", "ttlive_bg_pk_result_consecutive_victory_platinum"));
            return;
        }
        SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey13 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
        kotlin.jvm.internal.l.b(settingKey13, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
        Map map5 = (Map) ZeusTransformUtils.preCheckCast(settingKey13.getValue(), Map.class, "com.byted.broadcast.lite");
        if (!(map5 == null || map5.isEmpty())) {
            SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey14 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
            kotlin.jvm.internal.l.b(settingKey14, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
            com.bytedance.android.livesdk.config.an anVar9 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey14.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
            CharSequence charSequence5 = (CharSequence) ZeusTransformUtils.preCheckCast(anVar9 != null ? anVar9.J : null, CharSequence.class, "com.byted.broadcast.lite");
            if (!(charSequence5 == null || charSequence5.length() == 0)) {
                SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey15 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                kotlin.jvm.internal.l.b(settingKey15, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                com.bytedance.android.livesdk.config.an anVar10 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey15.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, anVar10 != null ? anVar10.J : null);
                return;
            }
        }
        hSImageView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_pk_result_consecutive_victory_diamond, "drawable", "ttlive_bg_pk_result_consecutive_victory_diamond"));
    }

    public final void a() {
        ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.view_container, "id", "view_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(constraintLayout, "view_container");
        constraintLayout.setVisibility(0);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.view_container, "id", "view_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(constraintLayout2, "view_container");
        constraintLayout2.setAlpha(1.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat((ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.view_container, "id", "view_container")), ConstraintLayout.class, "com.byted.broadcast.lite"), "translationY", 50.0f, 0.0f);
        kotlin.jvm.internal.l.b(ofFloat, "ObjectAnimator.ofFloat(v… \"translationY\", 50f, 0f)");
        Animator animator = (Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite");
        animator.setDuration(200L);
        if (Build.VERSION.SDK_INT >= 21) {
            animator.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new PathInterpolator(0.32f, 0.94f, 0.6f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        }
        animator.start();
    }

    public final void b() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat((ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.view_container, "id", "view_container")), ConstraintLayout.class, "com.byted.broadcast.lite"), "alpha", 1.0f, 0.0f);
        kotlin.jvm.internal.l.b(ofFloat, "ObjectAnimator.ofFloat(v…ntainer, \"alpha\", 1f, 0f)");
        Animator animator = (Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite");
        animator.setDuration(500L);
        animator.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new b(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        animator.start();
    }

    /* compiled from: PkResultConsecutiveVictoryInfoLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/liveinteract/widget/widget/PkResultConsecutiveVictoryInfoLayout$startOutAnimation$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(PkResultConsecutiveVictoryInfoLayout.this.a(ZeusTransformUtils.mapRes(R.id.view_container, "id", "view_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(constraintLayout, "view_container");
            constraintLayout.setVisibility(8);
        }
    }
}
