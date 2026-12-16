package com.bytedance.android.live.liveinteract.widget.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkGradeView;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.live.BattleConsecutiveRecordInfo;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRivalTag;
import com.bytedance.android.livesdkapi.depend.model.live.BattleUserInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: PkBattleUserInfoLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0002J\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J\u0018\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u000e\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0017J\u0006\u0010\u001a\u001a\u00020\fJ\u0018\u0010\u001b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PkBattleUserInfoLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "init", "", "setBattleUserInfo", "leftBattleUserInfo", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleUserInfo;", "rightBattleUserInfo", "isAnchor", "", "setConsecutiveWinCount", "view", "Landroid/widget/TextView;", "winCount", "", "startUserInfoInAnimation", "skin", "startUserInfoOutAnimation", "updateGradeView", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PkBattleUserInfoLayout extends ConstraintLayout {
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

    /* compiled from: PkBattleUserInfoLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PkBattleUserInfoLayout$Companion;", "", "()V", "DEFAULT_RESIZE_HEIGHT", "", "DEFAULT_RESIZE_WIDTH", "PK_USER_INFO_ANIMATION_BEGIN_OUT_TIME", "", "PK_USER_INFO_IN_ANIMATION_DUTAION", "PK_USER_INFO_OUT_ANIMATION_DURATION", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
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
    public PkBattleUserInfoLayout(android.content.Context r3, android.util.AttributeSet r4) {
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
            r2.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.PkBattleUserInfoLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private final void b() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_battle_user_info, "layout", "ttlive_view_pk_battle_user_info"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), true, "com.byted.broadcast.lite");
    }

    public final void a(BattleUserInfo battleUserInfo, BattleUserInfo battleUserInfo2, boolean z) {
        kotlin.jvm.internal.l.d(battleUserInfo, "leftBattleUserInfo");
        kotlin.jvm.internal.l.d(battleUserInfo2, "rightBattleUserInfo");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.left_user_nick_name, "id", "left_user_nick_name")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView, "left_user_nick_name");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(battleUserInfo.userInfo.nickName, CharSequence.class, "com.byted.broadcast.lite"));
        SettingKey<Boolean> settingKey = LiveSettingKeys.ENABLE_BITMAP_CROP;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.ENABLE_BITMAP_CROP");
        Object value = settingKey.getValue();
        kotlin.jvm.internal.l.b(value, "LiveSettingKeys.ENABLE_BITMAP_CROP.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            com.bytedance.android.livesdk.chatroom.utils.l.b((VHeadView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.left_user_avatar, "id", "left_user_avatar")), VHeadView.class, "com.byted.broadcast.lite"), battleUserInfo.userInfo.avatarThumb, an.a(36.0f), an.a(36.0f), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        } else {
            VHeadView vHeadView = (VHeadView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.left_user_avatar, "id", "left_user_avatar")), VHeadView.class, "com.byted.broadcast.lite");
            ImageModel imageModel = battleUserInfo.userInfo.avatarThumb;
            VHeadView vHeadView2 = (VHeadView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.left_user_avatar, "id", "left_user_avatar")), VHeadView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(vHeadView2, "left_user_avatar");
            int width = vHeadView2.getWidth();
            VHeadView vHeadView3 = (VHeadView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.left_user_avatar, "id", "left_user_avatar")), VHeadView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(vHeadView3, "left_user_avatar");
            com.bytedance.android.livesdk.chatroom.utils.l.b(vHeadView, imageModel, width, vHeadView3.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        }
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.right_user_nick_name, "id", "right_user_nick_name")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView2, "right_user_nick_name");
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(battleUserInfo2.userInfo.nickName, CharSequence.class, "com.byted.broadcast.lite"));
        SettingKey<Boolean> settingKey2 = LiveSettingKeys.ENABLE_BITMAP_CROP;
        kotlin.jvm.internal.l.b(settingKey2, "LiveSettingKeys.ENABLE_BITMAP_CROP");
        Object value2 = settingKey2.getValue();
        kotlin.jvm.internal.l.b(value2, "LiveSettingKeys.ENABLE_BITMAP_CROP.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            com.bytedance.android.livesdk.chatroom.utils.l.b((VHeadView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.right_user_avatar, "id", "right_user_avatar")), VHeadView.class, "com.byted.broadcast.lite"), battleUserInfo2.userInfo.avatarThumb, an.a(36.0f), an.a(36.0f), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        } else {
            VHeadView vHeadView4 = (VHeadView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.right_user_avatar, "id", "right_user_avatar")), VHeadView.class, "com.byted.broadcast.lite");
            ImageModel imageModel2 = battleUserInfo2.userInfo.avatarThumb;
            VHeadView vHeadView5 = (VHeadView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.right_user_avatar, "id", "right_user_avatar")), VHeadView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(vHeadView5, "right_user_avatar");
            int width2 = vHeadView5.getWidth();
            VHeadView vHeadView6 = (VHeadView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.right_user_avatar, "id", "right_user_avatar")), VHeadView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(vHeadView6, "right_user_avatar");
            com.bytedance.android.livesdk.chatroom.utils.l.b(vHeadView4, imageModel2, width2, vHeadView6.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        }
        if (battleUserInfo.tagList.size() > 0) {
            String str = ((BattleRivalTag) ZeusTransformUtils.preCheckCast(battleUserInfo.tagList.get(0), BattleRivalTag.class, "com.byted.broadcast.lite")).content;
            kotlin.jvm.internal.l.b(str, "leftBattleUserInfo.tagList.get(0).content");
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.left_user_label, "id", "left_user_label")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView3, "left_user_label");
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
            TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.left_user_label, "id", "left_user_label")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView4, "left_user_label");
            textView4.setVisibility(0);
        }
        if (battleUserInfo2.tagList.size() > 0) {
            String str2 = ((BattleRivalTag) ZeusTransformUtils.preCheckCast(battleUserInfo2.tagList.get(0), BattleRivalTag.class, "com.byted.broadcast.lite")).content;
            kotlin.jvm.internal.l.b(str2, "rightBattleUserInfo.tagList.get(0).content");
            TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.right_user_label, "id", "right_user_label")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView5, "right_user_label");
            textView5.setText((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"));
            TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.right_user_label, "id", "right_user_label")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView6, "right_user_label");
            textView6.setVisibility(0);
        }
        BattleConsecutiveRecordInfo battleConsecutiveRecordInfo = battleUserInfo.battleConsecutiveRecordInfo;
        if (battleConsecutiveRecordInfo != null && battleConsecutiveRecordInfo.battleResultType == 1 && battleUserInfo.battleConsecutiveRecordInfo.consecutiveCount >= 2) {
            TextView textView7 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.left_user_consecutive_win_label, "id", "left_user_consecutive_win_label")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView7, "left_user_consecutive_win_label");
            a(textView7, battleUserInfo.battleConsecutiveRecordInfo.consecutiveCount);
        } else {
            TextView textView8 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.left_user_consecutive_win_label, "id", "left_user_consecutive_win_label")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView8, "left_user_consecutive_win_label");
            textView8.setVisibility(8);
        }
        BattleConsecutiveRecordInfo battleConsecutiveRecordInfo2 = battleUserInfo2.battleConsecutiveRecordInfo;
        if (battleConsecutiveRecordInfo2 != null && battleConsecutiveRecordInfo2.battleResultType == 1 && battleUserInfo2.battleConsecutiveRecordInfo.consecutiveCount >= 2) {
            TextView textView9 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.right_user_consecutive_win_label, "id", "right_user_consecutive_win_label")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView9, "right_user_consecutive_win_label");
            a(textView9, battleUserInfo2.battleConsecutiveRecordInfo.consecutiveCount);
        } else {
            TextView textView10 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.right_user_consecutive_win_label, "id", "right_user_consecutive_win_label")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView10, "right_user_consecutive_win_label");
            textView10.setVisibility(8);
        }
        a(battleUserInfo, battleUserInfo2);
    }

    private final void a(BattleUserInfo battleUserInfo, BattleUserInfo battleUserInfo2) {
        if (PkStarActivityInfoLayout.a.a()) {
            List list = battleUserInfo.tagList;
            if (list != null && list.size() > 0) {
                LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.left_user_label_container, "id", "left_user_label_container")), LinearLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(linearLayout, "left_user_label_container");
                linearLayout.setVisibility(8);
                PkGradeView pkGradeView = (PkGradeView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.left_grade_container, "id", "left_grade_container")), PkGradeView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(pkGradeView, "left_grade_container");
                pkGradeView.setVisibility(0);
                PkGradeView pkGradeView2 = (PkGradeView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.left_grade_container, "id", "left_grade_container")), PkGradeView.class, "com.byted.broadcast.lite");
                Object obj = list.get(0);
                kotlin.jvm.internal.l.b(obj, "it[0]");
                pkGradeView2.a((BattleRivalTag) ZeusTransformUtils.preCheckCast(obj, BattleRivalTag.class, "com.byted.broadcast.lite"), 1);
            }
            List list2 = battleUserInfo2.tagList;
            if (list2 == null || list2.size() <= 0) {
                return;
            }
            LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.right_user_label_container, "id", "right_user_label_container")), LinearLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(linearLayout2, "right_user_label_container");
            linearLayout2.setVisibility(8);
            PkGradeView pkGradeView3 = (PkGradeView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.right_grade_container, "id", "right_grade_container")), PkGradeView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(pkGradeView3, "right_grade_container");
            pkGradeView3.setVisibility(0);
            PkGradeView pkGradeView4 = (PkGradeView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.right_grade_container, "id", "right_grade_container")), PkGradeView.class, "com.byted.broadcast.lite");
            Object obj2 = list2.get(0);
            kotlin.jvm.internal.l.b(obj2, "it[0]");
            pkGradeView4.a((BattleRivalTag) ZeusTransformUtils.preCheckCast(obj2, BattleRivalTag.class, "com.byted.broadcast.lite"), 1);
        }
    }

    private final void a(TextView textView, long j) {
        if (j > 99) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_consecutive_upper_limit_win_count, "string", "ttlive_interact_pk_consecutive_upper_limit_win_count")), CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_consecutive_win_count, "string", "ttlive_interact_pk_consecutive_win_count"), new Object[]{Long.valueOf(j)}), CharSequence.class, "com.byted.broadcast.lite"));
        }
        textView.setVisibility(0);
    }

    public final void a(long j) {
        String str;
        String str2;
        String str3;
        String str4;
        SettingKey<Map<Long, com.bytedance.android.livesdk.config.an>> settingKey = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
        Map map = (Map) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.config.an anVar = map != null ? (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(map.get(Long.valueOf(j)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite") : null;
        try {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.left_user_nick_name, "id", "left_user_nick_name")), TextView.class, "com.byted.broadcast.lite");
            if (anVar == null || (str4 = anVar.D) == null) {
                str = null;
            } else {
                if (str4 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                str = kotlin.e.n.b((CharSequence) ZeusTransformUtils.preCheckCast(str4, CharSequence.class, "com.byted.broadcast.lite")).toString();
            }
            textView.setTextColor(Color.parseColor(str));
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.right_user_nick_name, "id", "right_user_nick_name")), TextView.class, "com.byted.broadcast.lite");
            if (anVar == null || (str3 = anVar.E) == null) {
                str2 = null;
            } else {
                if (str3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                str2 = kotlin.e.n.b((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, "com.byted.broadcast.lite")).toString();
            }
            textView2.setTextColor(Color.parseColor(str2));
        } catch (Exception e) {
            e.printStackTrace();
        }
        com.bytedance.android.livesdk.chatroom.utils.l.a((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.left_bg, "id", "left_bg")), HSImageView.class, "com.byted.broadcast.lite"), anVar != null ? anVar.B : null);
        com.bytedance.android.livesdk.chatroom.utils.l.a((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.right_bg, "id", "right_bg")), HSImageView.class, "com.byted.broadcast.lite"), anVar != null ? anVar.C : null);
        RelativeLayout relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rl_left_user_info, "id", "rl_left_user_info")), RelativeLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(relativeLayout, "rl_left_user_info");
        relativeLayout.setAlpha(1.0f);
        RelativeLayout relativeLayout2 = (RelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rl_right_user_info, "id", "rl_right_user_info")), RelativeLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(relativeLayout2, "rl_right_user_info");
        relativeLayout2.setAlpha(1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat((RelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rl_left_user_info, "id", "rl_left_user_info")), RelativeLayout.class, "com.byted.broadcast.lite"), "translationX", -200.0f, 0.0f);
        kotlin.jvm.internal.l.b(ofFloat, "ObjectAnimator.ofFloat(r…translationX\", -200f, 0f)");
        Animator animator = (Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite");
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat((RelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rl_right_user_info, "id", "rl_right_user_info")), RelativeLayout.class, "com.byted.broadcast.lite"), "translationX", 200.0f, 0.0f);
        kotlin.jvm.internal.l.b(ofFloat2, "ObjectAnimator.ofFloat(r…\"translationX\", 200f, 0f)");
        animatorSet.playTogether(animator, (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"));
        animatorSet.setDuration(400L);
        if (Build.VERSION.SDK_INT >= 21) {
            animatorSet.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new PathInterpolator(0.32f, 0.94f, 0.0f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        }
        animatorSet.start();
    }

    public final void a() {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat((RelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rl_left_user_info, "id", "rl_left_user_info")), RelativeLayout.class, "com.byted.broadcast.lite"), "alpha", 1.0f, 0.0f);
        kotlin.jvm.internal.l.b(ofFloat, "ObjectAnimator.ofFloat(r…er_info, \"alpha\", 1f, 0f)");
        Animator animator = (Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite");
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat((RelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rl_right_user_info, "id", "rl_right_user_info")), RelativeLayout.class, "com.byted.broadcast.lite"), "alpha", 1.0f, 0.0f);
        kotlin.jvm.internal.l.b(ofFloat2, "ObjectAnimator.ofFloat(r…er_info, \"alpha\", 1f, 0f)");
        animatorSet.playTogether(animator, (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"));
        animatorSet.setDuration(200L);
        animatorSet.start();
    }
}
