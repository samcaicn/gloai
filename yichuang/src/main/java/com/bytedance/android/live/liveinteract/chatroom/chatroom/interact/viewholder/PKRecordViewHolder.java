package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder;

import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ae;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.PkFeedbackDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkRecordContract;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.live.BaseUserInfo;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRecord;
import com.bytedance.android.livesdkapi.depend.model.live.BattleUserInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.facebook.drawee.backends.pipeline.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: PKRecordViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ/\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0007R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewholder/PKRecordViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "listener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/InteractDialogPkRecordContract$InviteListener;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Landroid/view/View;Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/InteractDialogPkRecordContract$InviteListener;Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "mDataCenter", "mInviteType", "", "mListener", "onBindViewHolder", "", "inviteType", "battleRecord", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleRecord;", "skinType", "consecutiveVictoryCount", "(ILcom/bytedance/android/livesdkapi/depend/model/live/BattleRecord;ILjava/lang/Integer;)V", "showRecordUserProfile", "userId", "", "timeStampConvert", "timeStampMillis", "", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PKRecordViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5176a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.ies.sdk.widgets.a f5177b;

    /* renamed from: c, reason: collision with root package name */
    private InteractDialogPkRecordContract.a f5178c;
    private int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PKRecordViewHolder(View view, InteractDialogPkRecordContract.a aVar, com.bytedance.ies.sdk.widgets.a aVar2) {
        super(view);
        InteractDialogPkRecordContract.a aVar3 = (InteractDialogPkRecordContract.a) ZeusTransformUtils.wrapperContextForParams(aVar, InteractDialogPkRecordContract.a.class, "com.byted.broadcast.lite");
        l.d(view, "view");
        l.d(aVar3, "listener");
        this.f5177b = aVar2;
        this.f5178c = aVar3;
        this.d = 8;
    }

    /* compiled from: PKRecordViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewholder/PKRecordViewHolder$Companion;", "", "()V", "IV_ON_GOING_PATH", "", "PK_RECORD_DRAW", "", "PK_RECORD_LOSE", "PK_RECORD_WIN", "USER_GENDER_FEMALE", "USER_GENDER_MALE", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a(int i, BattleRecord battleRecord, int i2, Integer num) {
        String str;
        BaseUserInfo baseUserInfo;
        int i3;
        String str2;
        BaseUserInfo baseUserInfo2;
        BaseUserInfo baseUserInfo3;
        if (battleRecord == null) {
            return;
        }
        this.d = i;
        View view = this.itemView;
        l.b(view, "itemView");
        VHeadView vHeadView = (VHeadView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.head_view, "id", "head_view")), VHeadView.class, "com.byted.broadcast.lite");
        BattleUserInfo battleUserInfo = battleRecord.battleUserInfo;
        ImageModel imageModel = (battleUserInfo == null || (baseUserInfo3 = battleUserInfo.userInfo) == null) ? null : baseUserInfo3.avatarThumb;
        View view2 = this.itemView;
        l.b(view2, "itemView");
        VHeadView vHeadView2 = (VHeadView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.head_view, "id", "head_view")), VHeadView.class, "com.byted.broadcast.lite");
        l.b(vHeadView2, "itemView.head_view");
        int width = vHeadView2.getWidth();
        View view3 = this.itemView;
        l.b(view3, "itemView");
        VHeadView vHeadView3 = (VHeadView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.head_view, "id", "head_view")), VHeadView.class, "com.byted.broadcast.lite");
        l.b(vHeadView3, "itemView.head_view");
        com.bytedance.android.livesdk.chatroom.utils.l.b(vHeadView, imageModel, width, vHeadView3.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        View view4 = this.itemView;
        l.b(view4, "itemView");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nick_name, "id", "tv_nick_name")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "itemView.tv_nick_name");
        BattleUserInfo battleUserInfo2 = battleRecord.battleUserInfo;
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast((battleUserInfo2 == null || (baseUserInfo2 = battleUserInfo2.userInfo) == null) ? null : baseUserInfo2.nickName, CharSequence.class, "com.byted.broadcast.lite"));
        View view5 = this.itemView;
        l.b(view5, "itemView");
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.tv_pk_start_time, "id", "tv_pk_start_time")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView2, "itemView.tv_pk_start_time");
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(a(battleRecord.battleStartTime * 1000), CharSequence.class, "com.byted.broadcast.lite"));
        SettingKey settingKey = LiveSettingKeys.PK_FEEDBACK_ENABLE;
        l.b(settingKey, "LiveSettingKeys.PK_FEEDBACK_ENABLE");
        Object value = settingKey.getValue();
        l.b(value, "LiveSettingKeys.PK_FEEDBACK_ENABLE.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            View view6 = this.itemView;
            l.b(view6, "itemView");
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(view6.findViewById(ZeusTransformUtils.mapRes(R.id.tv_feedback, "id", "tv_feedback")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout, "itemView.tv_feedback");
            linearLayout.setVisibility(0);
            View view7 = this.itemView;
            l.b(view7, "itemView");
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(view7.findViewById(ZeusTransformUtils.mapRes(R.id.invite_container, "id", "invite_container")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout, "itemView.invite_container");
            ae.f((View) ZeusTransformUtils.preCheckCast(frameLayout, View.class, "com.byted.broadcast.lite"), an.a(8.0f));
        } else {
            View view8 = this.itemView;
            l.b(view8, "itemView");
            LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(view8.findViewById(ZeusTransformUtils.mapRes(R.id.tv_feedback, "id", "tv_feedback")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout2, "itemView.tv_feedback");
            linearLayout2.setVisibility(8);
            View view9 = this.itemView;
            l.b(view9, "itemView");
            FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(view9.findViewById(ZeusTransformUtils.mapRes(R.id.invite_container, "id", "invite_container")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout2, "itemView.invite_container");
            ae.f((View) ZeusTransformUtils.preCheckCast(frameLayout2, View.class, "com.byted.broadcast.lite"), an.a(16.0f));
        }
        if (battleRecord.rivalLivingRoomId != 0) {
            View view10 = this.itemView;
            l.b(view10, "itemView");
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(view10.findViewById(ZeusTransformUtils.mapRes(R.id.circle_living_view, "id", "circle_living_view")), ImageView.class, "com.byted.broadcast.lite");
            l.b(imageView, "itemView.circle_living_view");
            imageView.setVisibility(0);
            View view11 = this.itemView;
            l.b(view11, "itemView");
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(view11.findViewById(ZeusTransformUtils.mapRes(R.id.living_view, "id", "living_view")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView, "itemView.living_view");
            hSImageView.setVisibility(0);
            View view12 = this.itemView;
            l.b(view12, "itemView");
            VHeadView vHeadView4 = (VHeadView) ZeusTransformUtils.preCheckCast(view12.findViewById(ZeusTransformUtils.mapRes(R.id.gender_view, "id", "gender_view")), VHeadView.class, "com.byted.broadcast.lite");
            l.b(vHeadView4, "itemView.gender_view");
            vHeadView4.setVisibility(8);
            View view13 = this.itemView;
            l.b(view13, "itemView");
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(view13.findViewById(ZeusTransformUtils.mapRes(R.id.tv_invite_another, "id", "tv_invite_another")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView3, "itemView.tv_invite_another");
            textView3.setVisibility(0);
            com.facebook.drawee.b.a j = ((e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a("asset://com.ss.android.ies.live.sdk/ttlive_item_rank_top_on_going_hd.webp").c(true), e.class, "com.byted.broadcast.lite")).j();
            l.b(j, "Fresco.newDraweeControll…\n                .build()");
            com.facebook.drawee.g.a aVar = (com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite");
            View view14 = this.itemView;
            l.b(view14, "itemView");
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(view14.findViewById(ZeusTransformUtils.mapRes(R.id.living_view, "id", "living_view")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView2, "itemView.living_view");
            hSImageView2.setController(aVar);
            SettingKey settingKey2 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
            l.b(settingKey2, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
            Map map = (Map) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Map.class, "com.byted.broadcast.lite");
            if (!(map == null || map.isEmpty())) {
                SettingKey settingKey3 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                l.b(settingKey3, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                long j2 = i2;
                com.bytedance.android.livesdk.config.an anVar = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j2)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(anVar != null ? anVar.P : null, CharSequence.class, "com.byted.broadcast.lite");
                if (!(charSequence == null || charSequence.length() == 0)) {
                    View view15 = this.itemView;
                    l.b(view15, "itemView");
                    HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(view15.findViewById(ZeusTransformUtils.mapRes(R.id.iv_invite_another, "id", "iv_invite_another")), HSImageView.class, "com.byted.broadcast.lite");
                    SettingKey settingKey4 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                    l.b(settingKey4, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                    com.bytedance.android.livesdk.config.an anVar2 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey4.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j2)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                    com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView3, anVar2 != null ? anVar2.P : null);
                    View view16 = this.itemView;
                    l.b(view16, "itemView");
                    HSImageView hSImageView4 = (HSImageView) ZeusTransformUtils.preCheckCast(view16.findViewById(ZeusTransformUtils.mapRes(R.id.iv_invite_another, "id", "iv_invite_another")), HSImageView.class, "com.byted.broadcast.lite");
                    l.b(hSImageView4, "itemView.iv_invite_another");
                    hSImageView4.setVisibility(0);
                    View view17 = this.itemView;
                    l.b(view17, "itemView");
                    ((TextView) ZeusTransformUtils.preCheckCast(view17.findViewById(ZeusTransformUtils.mapRes(R.id.tv_invite_another, "id", "tv_invite_another")), TextView.class, "com.byted.broadcast.lite")).setBackgroundColor(0);
                }
                SettingKey settingKey5 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                l.b(settingKey5, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                com.bytedance.android.livesdk.config.an anVar3 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey5.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j2)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(anVar3 != null ? anVar3.Q : null, CharSequence.class, "com.byted.broadcast.lite");
                if (!(charSequence2 == null || charSequence2.length() == 0)) {
                    try {
                        View view18 = this.itemView;
                        l.b(view18, "itemView");
                        TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(view18.findViewById(ZeusTransformUtils.mapRes(R.id.tv_invite_another, "id", "tv_invite_another")), TextView.class, "com.byted.broadcast.lite");
                        SettingKey settingKey6 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                        l.b(settingKey6, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                        com.bytedance.android.livesdk.config.an anVar4 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey6.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j2)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                        textView4.setTextColor(Color.parseColor(anVar4 != null ? anVar4.Q : null));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            str = "drawable";
        } else {
            BattleUserInfo battleUserInfo3 = battleRecord.battleUserInfo;
            Integer valueOf = (battleUserInfo3 == null || (baseUserInfo = battleUserInfo3.userInfo) == null) ? null : Integer.valueOf(baseUserInfo.gender);
            if (valueOf != null && valueOf.intValue() == 1) {
                View view19 = this.itemView;
                l.b(view19, "itemView");
                str = "drawable";
                ((VHeadView) ZeusTransformUtils.preCheckCast(view19.findViewById(ZeusTransformUtils.mapRes(R.id.gender_view, "id", "gender_view")), VHeadView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_male_icon, str, "ttlive_gender_male_icon"));
                View view20 = this.itemView;
                l.b(view20, "itemView");
                VHeadView vHeadView5 = (VHeadView) ZeusTransformUtils.preCheckCast(view20.findViewById(ZeusTransformUtils.mapRes(R.id.gender_view, "id", "gender_view")), VHeadView.class, "com.byted.broadcast.lite");
                l.b(vHeadView5, "itemView.gender_view");
                vHeadView5.setVisibility(0);
            } else {
                str = "drawable";
                if (valueOf != null && valueOf.intValue() == 2) {
                    View view21 = this.itemView;
                    l.b(view21, "itemView");
                    ((VHeadView) ZeusTransformUtils.preCheckCast(view21.findViewById(ZeusTransformUtils.mapRes(R.id.gender_view, "id", "gender_view")), VHeadView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_female_icon, str, "ttlive_gender_female_icon"));
                    View view22 = this.itemView;
                    l.b(view22, "itemView");
                    VHeadView vHeadView6 = (VHeadView) ZeusTransformUtils.preCheckCast(view22.findViewById(ZeusTransformUtils.mapRes(R.id.gender_view, "id", "gender_view")), VHeadView.class, "com.byted.broadcast.lite");
                    l.b(vHeadView6, "itemView.gender_view");
                    vHeadView6.setVisibility(0);
                } else {
                    View view23 = this.itemView;
                    l.b(view23, "itemView");
                    VHeadView vHeadView7 = (VHeadView) ZeusTransformUtils.preCheckCast(view23.findViewById(ZeusTransformUtils.mapRes(R.id.gender_view, "id", "gender_view")), VHeadView.class, "com.byted.broadcast.lite");
                    l.b(vHeadView7, "itemView.gender_view");
                    vHeadView7.setVisibility(8);
                }
            }
            View view24 = this.itemView;
            l.b(view24, "itemView");
            HSImageView hSImageView5 = (HSImageView) ZeusTransformUtils.preCheckCast(view24.findViewById(ZeusTransformUtils.mapRes(R.id.iv_invite_another, "id", "iv_invite_another")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView5, "itemView.iv_invite_another");
            hSImageView5.setVisibility(8);
            View view25 = this.itemView;
            l.b(view25, "itemView");
            TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(view25.findViewById(ZeusTransformUtils.mapRes(R.id.tv_invite_another, "id", "tv_invite_another")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView5, "itemView.tv_invite_another");
            textView5.setVisibility(8);
            View view26 = this.itemView;
            l.b(view26, "itemView");
            ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(view26.findViewById(ZeusTransformUtils.mapRes(R.id.circle_living_view, "id", "circle_living_view")), ImageView.class, "com.byted.broadcast.lite");
            l.b(imageView2, "itemView.circle_living_view");
            imageView2.setVisibility(8);
            View view27 = this.itemView;
            l.b(view27, "itemView");
            HSImageView hSImageView6 = (HSImageView) ZeusTransformUtils.preCheckCast(view27.findViewById(ZeusTransformUtils.mapRes(R.id.living_view, "id", "living_view")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView6, "itemView.living_view");
            hSImageView6.setVisibility(8);
        }
        if (battleRecord.battleResultType == 1) {
            SettingKey settingKey7 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
            l.b(settingKey7, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(settingKey7.getValue(), Map.class, "com.byted.broadcast.lite");
            if (map2 == null || map2.isEmpty()) {
                str2 = str;
                i3 = i2;
            } else {
                SettingKey settingKey8 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                l.b(settingKey8, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                str2 = str;
                i3 = i2;
                long j3 = i3;
                com.bytedance.android.livesdk.config.an anVar5 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey8.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j3)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                CharSequence charSequence3 = (CharSequence) ZeusTransformUtils.preCheckCast(anVar5 != null ? anVar5.K : null, CharSequence.class, "com.byted.broadcast.lite");
                if (!(charSequence3 == null || charSequence3.length() == 0)) {
                    View view28 = this.itemView;
                    l.b(view28, "itemView");
                    HSImageView hSImageView7 = (HSImageView) ZeusTransformUtils.preCheckCast(view28.findViewById(ZeusTransformUtils.mapRes(R.id.result_view, "id", "result_view")), HSImageView.class, "com.byted.broadcast.lite");
                    SettingKey settingKey9 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                    l.b(settingKey9, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                    com.bytedance.android.livesdk.config.an anVar6 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey9.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j3)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                    com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView7, anVar6 != null ? anVar6.K : null);
                }
            }
            View view29 = this.itemView;
            l.b(view29, "itemView");
            ((HSImageView) ZeusTransformUtils.preCheckCast(view29.findViewById(ZeusTransformUtils.mapRes(R.id.result_view, "id", "result_view")), HSImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_record_result_win_default, str2, "ttlive_ic_pk_record_result_win_default"));
        } else {
            String str3 = str;
            i3 = i2;
            if (battleRecord.battleResultType == 2) {
                SettingKey settingKey10 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                l.b(settingKey10, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                Map map3 = (Map) ZeusTransformUtils.preCheckCast(settingKey10.getValue(), Map.class, "com.byted.broadcast.lite");
                if (!(map3 == null || map3.isEmpty())) {
                    SettingKey settingKey11 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                    l.b(settingKey11, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                    long j4 = i3;
                    com.bytedance.android.livesdk.config.an anVar7 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey11.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j4)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                    CharSequence charSequence4 = (CharSequence) ZeusTransformUtils.preCheckCast(anVar7 != null ? anVar7.M : null, CharSequence.class, "com.byted.broadcast.lite");
                    if (!(charSequence4 == null || charSequence4.length() == 0)) {
                        View view30 = this.itemView;
                        l.b(view30, "itemView");
                        HSImageView hSImageView8 = (HSImageView) ZeusTransformUtils.preCheckCast(view30.findViewById(ZeusTransformUtils.mapRes(R.id.result_view, "id", "result_view")), HSImageView.class, "com.byted.broadcast.lite");
                        SettingKey settingKey12 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                        l.b(settingKey12, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                        com.bytedance.android.livesdk.config.an anVar8 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey12.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j4)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                        com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView8, anVar8 != null ? anVar8.M : null);
                    }
                }
                View view31 = this.itemView;
                l.b(view31, "itemView");
                ((HSImageView) ZeusTransformUtils.preCheckCast(view31.findViewById(ZeusTransformUtils.mapRes(R.id.result_view, "id", "result_view")), HSImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_record_result_lose_default, str3, "ttlive_ic_pk_record_result_lose_default"));
            } else {
                SettingKey settingKey13 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                l.b(settingKey13, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                Map map4 = (Map) ZeusTransformUtils.preCheckCast(settingKey13.getValue(), Map.class, "com.byted.broadcast.lite");
                if (!(map4 == null || map4.isEmpty())) {
                    SettingKey settingKey14 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                    l.b(settingKey14, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                    long j5 = i3;
                    com.bytedance.android.livesdk.config.an anVar9 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey14.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j5)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                    CharSequence charSequence5 = (CharSequence) ZeusTransformUtils.preCheckCast(anVar9 != null ? anVar9.L : null, CharSequence.class, "com.byted.broadcast.lite");
                    if (!(charSequence5 == null || charSequence5.length() == 0)) {
                        View view32 = this.itemView;
                        l.b(view32, "itemView");
                        HSImageView hSImageView9 = (HSImageView) ZeusTransformUtils.preCheckCast(view32.findViewById(ZeusTransformUtils.mapRes(R.id.result_view, "id", "result_view")), HSImageView.class, "com.byted.broadcast.lite");
                        SettingKey settingKey15 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                        l.b(settingKey15, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                        com.bytedance.android.livesdk.config.an anVar10 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey15.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j5)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                        com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView9, anVar10 != null ? anVar10.L : null);
                    }
                }
                View view33 = this.itemView;
                l.b(view33, "itemView");
                ((HSImageView) ZeusTransformUtils.preCheckCast(view33.findViewById(ZeusTransformUtils.mapRes(R.id.result_view, "id", "result_view")), HSImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_record_result_draw_default, str3, "ttlive_ic_pk_record_result_draw_default"));
            }
        }
        if (num != null) {
            int intValue = ((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue();
            if (intValue > 0) {
                if (intValue > 99) {
                    View view34 = this.itemView;
                    l.b(view34, "itemView");
                    TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(view34.findViewById(ZeusTransformUtils.mapRes(R.id.tv_consecutive_victory, "id", "tv_consecutive_victory")), TextView.class, "com.byted.broadcast.lite");
                    l.b(textView6, "itemView.tv_consecutive_victory");
                    textView6.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_consecutive_upper_limit_win_count, "string", "ttlive_interact_pk_consecutive_upper_limit_win_count")), CharSequence.class, "com.byted.broadcast.lite"));
                } else {
                    View view35 = this.itemView;
                    l.b(view35, "itemView");
                    TextView textView7 = (TextView) ZeusTransformUtils.preCheckCast(view35.findViewById(ZeusTransformUtils.mapRes(R.id.tv_consecutive_victory, "id", "tv_consecutive_victory")), TextView.class, "com.byted.broadcast.lite");
                    l.b(textView7, "itemView.tv_consecutive_victory");
                    textView7.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_consecutive_win_count, "string", "ttlive_interact_pk_consecutive_win_count"), num), CharSequence.class, "com.byted.broadcast.lite"));
                }
                SettingKey settingKey16 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                l.b(settingKey16, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                Map map5 = (Map) ZeusTransformUtils.preCheckCast(settingKey16.getValue(), Map.class, "com.byted.broadcast.lite");
                if (!(map5 == null || map5.isEmpty())) {
                    SettingKey settingKey17 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                    l.b(settingKey17, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                    long j6 = i3;
                    com.bytedance.android.livesdk.config.an anVar11 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey17.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j6)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                    CharSequence charSequence6 = (CharSequence) ZeusTransformUtils.preCheckCast(anVar11 != null ? anVar11.R : null, CharSequence.class, "com.byted.broadcast.lite");
                    if (!(charSequence6 == null || charSequence6.length() == 0)) {
                        View view36 = this.itemView;
                        l.b(view36, "itemView");
                        HSImageView hSImageView10 = (HSImageView) ZeusTransformUtils.preCheckCast(view36.findViewById(ZeusTransformUtils.mapRes(R.id.iv_consecutive_victory, "id", "iv_consecutive_victory")), HSImageView.class, "com.byted.broadcast.lite");
                        SettingKey settingKey18 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                        l.b(settingKey18, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                        com.bytedance.android.livesdk.config.an anVar12 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey18.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j6)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                        com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView10, anVar12 != null ? anVar12.R : null);
                        View view37 = this.itemView;
                        l.b(view37, "itemView");
                        HSImageView hSImageView11 = (HSImageView) ZeusTransformUtils.preCheckCast(view37.findViewById(ZeusTransformUtils.mapRes(R.id.iv_consecutive_victory, "id", "iv_consecutive_victory")), HSImageView.class, "com.byted.broadcast.lite");
                        l.b(hSImageView11, "itemView.iv_consecutive_victory");
                        hSImageView11.setVisibility(0);
                        View view38 = this.itemView;
                        l.b(view38, "itemView");
                        ((TextView) ZeusTransformUtils.preCheckCast(view38.findViewById(ZeusTransformUtils.mapRes(R.id.tv_consecutive_victory, "id", "tv_consecutive_victory")), TextView.class, "com.byted.broadcast.lite")).setBackgroundColor(0);
                    }
                    SettingKey settingKey19 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                    l.b(settingKey19, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                    com.bytedance.android.livesdk.config.an anVar13 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey19.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j6)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                    CharSequence charSequence7 = (CharSequence) ZeusTransformUtils.preCheckCast(anVar13 != null ? anVar13.T : null, CharSequence.class, "com.byted.broadcast.lite");
                    if (!(charSequence7 == null || charSequence7.length() == 0)) {
                        try {
                            View view39 = this.itemView;
                            l.b(view39, "itemView");
                            TextView textView8 = (TextView) ZeusTransformUtils.preCheckCast(view39.findViewById(ZeusTransformUtils.mapRes(R.id.tv_consecutive_victory, "id", "tv_consecutive_victory")), TextView.class, "com.byted.broadcast.lite");
                            SettingKey settingKey20 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                            l.b(settingKey20, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                            com.bytedance.android.livesdk.config.an anVar14 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey20.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j6)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                            textView8.setTextColor(Color.parseColor(anVar14 != null ? anVar14.T : null));
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    SettingKey settingKey21 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                    l.b(settingKey21, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                    com.bytedance.android.livesdk.config.an anVar15 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey21.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j6)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                    CharSequence charSequence8 = (CharSequence) ZeusTransformUtils.preCheckCast(anVar15 != null ? anVar15.S : null, CharSequence.class, "com.byted.broadcast.lite");
                    if (!(charSequence8 == null || charSequence8.length() == 0)) {
                        View view40 = this.itemView;
                        l.b(view40, "itemView");
                        TextView textView9 = (TextView) ZeusTransformUtils.preCheckCast(view40.findViewById(ZeusTransformUtils.mapRes(R.id.tv_consecutive_victory, "id", "tv_consecutive_victory")), TextView.class, "com.byted.broadcast.lite");
                        l.b(textView9, "itemView.tv_consecutive_victory");
                        SettingKey settingKey22 = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
                        l.b(settingKey22, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
                        com.bytedance.android.livesdk.config.an anVar16 = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(settingKey22.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j6)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                        textView9.setText((CharSequence) ZeusTransformUtils.preCheckCast(anVar16 != null ? anVar16.S : null, CharSequence.class, "com.byted.broadcast.lite"));
                    }
                }
                View view41 = this.itemView;
                l.b(view41, "itemView");
                FrameLayout frameLayout3 = (FrameLayout) ZeusTransformUtils.preCheckCast(view41.findViewById(ZeusTransformUtils.mapRes(R.id.consecutive_victory_container, "id", "consecutive_victory_container")), FrameLayout.class, "com.byted.broadcast.lite");
                l.b(frameLayout3, "itemView.consecutive_victory_container");
                frameLayout3.setVisibility(0);
            } else {
                View view42 = this.itemView;
                l.b(view42, "itemView");
                FrameLayout frameLayout4 = (FrameLayout) ZeusTransformUtils.preCheckCast(view42.findViewById(ZeusTransformUtils.mapRes(R.id.consecutive_victory_container, "id", "consecutive_victory_container")), FrameLayout.class, "com.byted.broadcast.lite");
                l.b(frameLayout4, "itemView.consecutive_victory_container");
                frameLayout4.setVisibility(8);
            }
        }
        View view43 = this.itemView;
        l.b(view43, "itemView");
        ((TextView) ZeusTransformUtils.preCheckCast(view43.findViewById(ZeusTransformUtils.mapRes(R.id.tv_invite_another, "id", "tv_invite_another")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(i, battleRecord), View.OnClickListener.class, "com.byted.broadcast.lite"));
        View view44 = this.itemView;
        l.b(view44, "itemView");
        ((LinearLayout) ZeusTransformUtils.preCheckCast(view44.findViewById(ZeusTransformUtils.mapRes(R.id.tv_feedback, "id", "tv_feedback")), LinearLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(battleRecord), View.OnClickListener.class, "com.byted.broadcast.lite"));
        View view45 = this.itemView;
        l.b(view45, "itemView");
        ((VHeadView) ZeusTransformUtils.preCheckCast(view45.findViewById(ZeusTransformUtils.mapRes(R.id.head_view, "id", "head_view")), VHeadView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(battleRecord), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: PKRecordViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5180b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ BattleRecord f5181c;

        b(int i, BattleRecord battleRecord) {
            this.f5180b = i;
            this.f5181c = battleRecord;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InteractDialogPkRecordContract.a aVar = PKRecordViewHolder.this.f5178c;
            if (aVar != null) {
                aVar.a(this.f5180b, this.f5181c);
            }
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("oncemore_click_from", "pk_history");
            h.a().a("livesdk_pk_oncemore_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
        }
    }

    /* compiled from: PKRecordViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.g$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ BattleRecord f5183b;

        c(BattleRecord battleRecord) {
            this.f5183b = battleRecord;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InteractDialogPkRecordContract.a aVar = PKRecordViewHolder.this.f5178c;
            if (aVar != null) {
                aVar.a(this.f5183b);
            }
            h.a().a("livesdk_pk_start_feedback_icon_click", new Object[]{Room.class, new s()});
        }
    }

    /* compiled from: PKRecordViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.g$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ BattleRecord f5185b;

        d(BattleRecord battleRecord) {
            this.f5185b = battleRecord;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PKRecordViewHolder pKRecordViewHolder = PKRecordViewHolder.this;
            String str = this.f5185b.battleUserInfo.userInfo.userId;
            l.b(str, "battleRecord.battleUserInfo.userInfo.userId");
            pKRecordViewHolder.a(str);
        }
    }

    public final String a(long j) {
        String format = new SimpleDateFormat("MM月dd日 HH:mm").format(new Date(j));
        l.b(format, "pkStartTime");
        return format;
    }

    public final void a(String str) {
        l.d(str, "userId");
        UserProfileEvent userProfileEvent = new UserProfileEvent(str);
        userProfileEvent.setClickUserPosition("pk_history");
        userProfileEvent.interactLogLabel = "right_anchor";
        userProfileEvent.mReportSource = PkFeedbackDialog.f4617b;
        userProfileEvent.mReportTypeForLog = "data_card_pk_anchor";
        com.bytedance.ies.sdk.widgets.a aVar = this.f5177b;
        if (aVar != null) {
            aVar.a("cmd_show_user_profile", userProfileEvent);
        }
    }
}
