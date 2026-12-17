package com.bytedance.android.live.liveinteract.videotalk.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.FansClubMember;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FansClubData;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.m;
import com.bytedance.android.live.base.model.vip.UserVipInfo;
import com.bytedance.android.live.base.model.vip.VipBadge;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.at;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.ListCallback;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListUserInfo;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.o;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: VideoTalkGuestViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EJ\u0012\u0010F\u001a\u0004\u0018\u00010G2\u0006\u0010H\u001a\u00020IH\u0002J\u0010\u0010J\u001a\u00020C2\u0006\u0010H\u001a\u00020IH\u0002R\u0019\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\n \u000b*\u0004\u0018\u00010\u00110\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0016\u001a\n \u000b*\u0004\u0018\u00010\u00170\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\n \u000b*\u0004\u0018\u00010\u00030\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010!\"\u0004\b\"\u0010#R\u0019\u0010$\u001a\n \u000b*\u0004\u0018\u00010%0%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0019\u0010(\u001a\n \u000b*\u0004\u0018\u00010)0)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0019\u0010,\u001a\n \u000b*\u0004\u0018\u00010%0%¢\u0006\b\n\u0000\u001a\u0004\b-\u0010'R\u0019\u0010.\u001a\n \u000b*\u0004\u0018\u00010)0)¢\u0006\b\n\u0000\u001a\u0004\b/\u0010+R\u0019\u00100\u001a\n \u000b*\u0004\u0018\u00010)0)¢\u0006\b\n\u0000\u001a\u0004\b1\u0010+R\u0019\u00102\u001a\n \u000b*\u0004\u0018\u00010303¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0019\u00106\u001a\n \u000b*\u0004\u0018\u00010\n0\n¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\rR\u0019\u00108\u001a\n \u000b*\u0004\u0018\u00010\n0\n¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\rR\u0019\u0010:\u001a\n \u000b*\u0004\u0018\u00010\n0\n¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\rR\u0019\u0010<\u001a\n \u000b*\u0004\u0018\u00010\n0\n¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\rR\u0019\u0010>\u001a\n \u000b*\u0004\u0018\u00010\n0\n¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b@\u0010A¨\u0006K"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/adapter/VideoTalkGuestViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "type", "", "callback", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/ListCallback;", "(Landroid/view/View;ILcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/ListCallback;)V", "btn", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "getBtn", "()Landroid/widget/TextView;", "getCallback", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/ListCallback;", "fansLayout", "Landroid/widget/FrameLayout;", "getFansLayout", "()Landroid/widget/FrameLayout;", "setFansLayout", "(Landroid/widget/FrameLayout;)V", "friendLayout", "Landroid/widget/RelativeLayout;", "getFriendLayout", "()Landroid/widget/RelativeLayout;", "gap", "getGap", "()Landroid/view/View;", "setGap", "(Landroid/view/View;)V", "isAnchor", "", "()Z", "setAnchor", "(Z)V", "ivDistance", "Landroid/widget/ImageView;", "getIvDistance", "()Landroid/widget/ImageView;", "ivFans", "Lcom/bytedance/android/live/core/widget/HSImageView;", "getIvFans", "()Lcom/bytedance/android/live/core/widget/HSImageView;", "ivGender", "getIvGender", "ivHead", "getIvHead", "ivHonor", "getIvHonor", "otherInfoContainer", "Landroid/widget/LinearLayout;", "getOtherInfoContainer", "()Landroid/widget/LinearLayout;", "tvDistance", "getTvDistance", "tvFans", "getTvFans", "tvFriend", "getTvFriend", "tvName", "getTvName", "tvTime", "getTvTime", "getType", "()I", "bindView", "", "linkPlayerInfo", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "getFansImage", "Lcom/bytedance/android/live/base/model/ImageModel;", "user", "Lcom/bytedance/android/live/base/model/user/User;", "loadIdentity", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoTalkGuestViewHolder extends RecyclerView.ViewHolder {
    private final TextView btn;
    private final s callback;
    private FrameLayout fansLayout;
    private final RelativeLayout friendLayout;
    private View gap;
    private boolean isAnchor;
    private final ImageView ivDistance;
    private final HSImageView ivFans;
    private final ImageView ivGender;
    private final HSImageView ivHead;
    private final HSImageView ivHonor;
    private final LinearLayout otherInfoContainer;
    private final TextView tvDistance;
    private final TextView tvFans;
    private final TextView tvFriend;
    private final TextView tvName;
    private final TextView tvTime;
    private final int type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTalkGuestViewHolder(View view, int i, s sVar) {
        super(view);
        q<Boolean> h;
        Boolean bool;
        s sVar2 = (s) ZeusTransformUtils.wrapperContextForParams(sVar, s.class, "com.byted.broadcast.lite");
        l.d(view, "view");
        this.type = i;
        this.callback = sVar2;
        View view2 = this.itemView;
        l.b(view2, "itemView");
        this.ivHead = (HSImageView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.iv_head, "id", "iv_head")), HSImageView.class, "com.byted.broadcast.lite");
        View view3 = this.itemView;
        l.b(view3, "itemView");
        this.tvName = (TextView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.tv_name, "id", "tv_name")), TextView.class, "com.byted.broadcast.lite");
        View view4 = this.itemView;
        l.b(view4, "itemView");
        this.tvTime = (TextView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.tv_time, "id", "tv_time")), TextView.class, "com.byted.broadcast.lite");
        View view5 = this.itemView;
        l.b(view5, "itemView");
        this.btn = (TextView) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.btn, "id", "btn")), TextView.class, "com.byted.broadcast.lite");
        View view6 = this.itemView;
        l.b(view6, "itemView");
        this.ivGender = (ImageView) ZeusTransformUtils.preCheckCast(view6.findViewById(ZeusTransformUtils.mapRes(R.id.iv_gender, "id", "iv_gender")), ImageView.class, "com.byted.broadcast.lite");
        View view7 = this.itemView;
        l.b(view7, "itemView");
        this.ivHonor = (HSImageView) ZeusTransformUtils.preCheckCast(view7.findViewById(ZeusTransformUtils.mapRes(R.id.iv_honor, "id", "iv_honor")), HSImageView.class, "com.byted.broadcast.lite");
        View view8 = this.itemView;
        l.b(view8, "itemView");
        this.ivFans = (HSImageView) ZeusTransformUtils.preCheckCast(view8.findViewById(ZeusTransformUtils.mapRes(R.id.iv_fans, "id", "iv_fans")), HSImageView.class, "com.byted.broadcast.lite");
        View view9 = this.itemView;
        l.b(view9, "itemView");
        this.fansLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(view9.findViewById(ZeusTransformUtils.mapRes(R.id.fans_layout, "id", "fans_layout")), FrameLayout.class, "com.byted.broadcast.lite");
        View view10 = this.itemView;
        l.b(view10, "itemView");
        this.tvFans = (TextView) ZeusTransformUtils.preCheckCast(view10.findViewById(ZeusTransformUtils.mapRes(R.id.tv_fans, "id", "tv_fans")), TextView.class, "com.byted.broadcast.lite");
        View view11 = this.itemView;
        l.b(view11, "itemView");
        this.friendLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(view11.findViewById(ZeusTransformUtils.mapRes(R.id.friend_layout, "id", "friend_layout")), RelativeLayout.class, "com.byted.broadcast.lite");
        View view12 = this.itemView;
        l.b(view12, "itemView");
        this.tvFriend = (TextView) ZeusTransformUtils.preCheckCast(view12.findViewById(ZeusTransformUtils.mapRes(R.id.tv_friend, "id", "tv_friend")), TextView.class, "com.byted.broadcast.lite");
        View view13 = this.itemView;
        l.b(view13, "itemView");
        this.tvDistance = (TextView) ZeusTransformUtils.preCheckCast(view13.findViewById(ZeusTransformUtils.mapRes(R.id.tv_distance, "id", "tv_distance")), TextView.class, "com.byted.broadcast.lite");
        View view14 = this.itemView;
        l.b(view14, "itemView");
        this.ivDistance = (ImageView) ZeusTransformUtils.preCheckCast(view14.findViewById(ZeusTransformUtils.mapRes(R.id.iv_location, "id", "iv_location")), ImageView.class, "com.byted.broadcast.lite");
        View view15 = this.itemView;
        l.b(view15, "itemView");
        this.gap = view15.findViewById(ZeusTransformUtils.mapRes(R.id.gap, "id", "gap"));
        View view16 = this.itemView;
        l.b(view16, "itemView");
        this.otherInfoContainer = (LinearLayout) ZeusTransformUtils.preCheckCast(view16.findViewById(ZeusTransformUtils.mapRes(R.id.other_info_container, "id", "other_info_container")), LinearLayout.class, "com.byted.broadcast.lite");
        RoomContext a = RoomContext.a.a(RoomContext.b, null, 0L, 3, null);
        this.isAnchor = (a == null || (h = a.h()) == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")) == null) ? false : bool.booleanValue();
    }

    public final s getCallback() {
        return this.callback;
    }

    public final int getType() {
        return this.type;
    }

    public final HSImageView getIvHead() {
        return this.ivHead;
    }

    public final TextView getTvName() {
        return this.tvName;
    }

    public final TextView getTvTime() {
        return this.tvTime;
    }

    public final TextView getBtn() {
        return this.btn;
    }

    public final ImageView getIvGender() {
        return this.ivGender;
    }

    public final HSImageView getIvHonor() {
        return this.ivHonor;
    }

    public final HSImageView getIvFans() {
        return this.ivFans;
    }

    public final FrameLayout getFansLayout() {
        return this.fansLayout;
    }

    public final void setFansLayout(FrameLayout frameLayout) {
        this.fansLayout = frameLayout;
    }

    public final TextView getTvFans() {
        return this.tvFans;
    }

    public final RelativeLayout getFriendLayout() {
        return this.friendLayout;
    }

    public final TextView getTvFriend() {
        return this.tvFriend;
    }

    public final TextView getTvDistance() {
        return this.tvDistance;
    }

    public final ImageView getIvDistance() {
        return this.ivDistance;
    }

    public final View getGap() {
        return this.gap;
    }

    public final void setGap(View view) {
        this.gap = view;
    }

    public final LinearLayout getOtherInfoContainer() {
        return this.otherInfoContainer;
    }

    /* renamed from: isAnchor, reason: from getter */
    public final boolean getIsAnchor() {
        return this.isAnchor;
    }

    public final void setAnchor(boolean z) {
        this.isAnchor = z;
    }

    public final void bindView(d dVar) {
        boolean z;
        boolean z2;
        VipBadge badges;
        Map icons;
        l.d(dVar, "linkPlayerInfo");
        User a = dVar.a();
        if (a != null) {
            TextView textView = this.tvName;
            l.b(textView, "tvName");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(a.getNickName(), CharSequence.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.chatroom.utils.l.b((ImageView) ZeusTransformUtils.preCheckCast(this.ivHead, ImageView.class, "com.byted.broadcast.lite"), a.getAvatarThumb());
            this.ivHead.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(o.a(0L, (Function1) ZeusTransformUtils.preCheckCast(new VideoTalkGuestViewHolder$bindView$1$1(a), Function1.class, "com.byted.broadcast.lite"), 1, (Object) null), View.OnClickListener.class, "com.byted.broadcast.lite"));
            if (a.getGender() == 1) {
                ImageView imageView = this.ivGender;
                l.b(imageView, "ivGender");
                imageView.setVisibility(0);
                this.ivGender.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_male_icon, "drawable", "ttlive_gender_male_icon"));
            } else if (a.getGender() == 2) {
                ImageView imageView2 = this.ivGender;
                l.b(imageView2, "ivGender");
                imageView2.setVisibility(0);
                this.ivGender.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_female_icon, "drawable", "ttlive_gender_female_icon"));
            } else {
                ImageView imageView3 = this.ivGender;
                l.b(imageView3, "ivGender");
                imageView3.setVisibility(8);
            }
            loadIdentity(a);
            m userHonor = a.getUserHonor();
            ImageModel e = userHonor != null ? userHonor.e() : null;
            UserVipInfo userVipInfo = a.getUserVipInfo();
            if (userVipInfo != null && (badges = userVipInfo.getBadges()) != null && (icons = badges.getIcons()) != null) {
            }
            if (e == null) {
                HSImageView hSImageView = this.ivHonor;
                l.b(hSImageView, "ivHonor");
                hSImageView.setVisibility(8);
            } else {
                HSImageView hSImageView2 = this.ivHonor;
                l.b(hSImageView2, "ivHonor");
                hSImageView2.setVisibility(0);
                com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) ZeusTransformUtils.preCheckCast(this.ivHonor, ImageView.class, "com.byted.broadcast.lite"), e);
            }
            this.btn.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(o.a(0L, (Function1) ZeusTransformUtils.preCheckCast(new VideoTalkGuestViewHolder$bindView$$inlined$let$lambda$1(this, dVar), Function1.class, "com.byted.broadcast.lite"), 1, (Object) null), View.OnClickListener.class, "com.byted.broadcast.lite"));
            TextView textView2 = this.tvTime;
            l.b(textView2, "tvTime");
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(at.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), dVar.e() * 1000), CharSequence.class, "com.byted.broadcast.lite"));
            TextView textView3 = this.tvDistance;
            l.b(textView3, "tvDistance");
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(dVar.f, CharSequence.class, "com.byted.broadcast.lite"));
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.f, CharSequence.class, "com.byted.broadcast.lite"))) {
                TextView textView4 = this.tvDistance;
                l.b(textView4, "tvDistance");
                textView4.setVisibility(8);
                ImageView imageView4 = this.ivDistance;
                l.b(imageView4, "ivDistance");
                imageView4.setVisibility(8);
                View view = this.gap;
                l.b(view, "gap");
                view.setVisibility(8);
            } else {
                TextView textView5 = this.tvDistance;
                l.b(textView5, "tvDistance");
                textView5.setVisibility(0);
                ImageView imageView5 = this.ivDistance;
                l.b(imageView5, "ivDistance");
                imageView5.setVisibility(0);
                if (this.type == 0) {
                    View view2 = this.gap;
                    l.b(view2, "gap");
                    view2.setVisibility(0);
                } else {
                    View view3 = this.gap;
                    l.b(view3, "gap");
                    view3.setVisibility(8);
                }
            }
            if (this.type == 0) {
                TextView textView6 = this.tvTime;
                l.b(textView6, "tvTime");
                textView6.setVisibility(0);
                if (dVar.D) {
                    TextView textView7 = this.btn;
                    l.b(textView7, "btn");
                    textView7.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_accept_ready, "string", "ttlive_live_interact_accept_ready")), CharSequence.class, "com.byted.broadcast.lite"));
                    this.btn.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_grey_btn, "drawable", "ttlive_bg_live_grey_btn"));
                    z = false;
                    z2 = false;
                } else {
                    TextView textView8 = this.btn;
                    l.b(textView8, "btn");
                    textView8.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_accept, "string", "ttlive_live_interact_accept")), CharSequence.class, "com.byted.broadcast.lite"));
                    this.btn.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_red_btn, "drawable", "ttlive_bg_live_red_btn"));
                    z = true;
                    z2 = true;
                }
                if (z) {
                    b bVar = b.a;
                    String id = a.getId();
                    WaitingListUserInfo waitingListUserInfo = dVar.o;
                    bVar.a(id, z2, waitingListUserInfo != null ? waitingListUserInfo.applyReason : null, "list", this.isAnchor);
                }
            } else {
                TextView textView9 = this.tvTime;
                l.b(textView9, "tvTime");
                textView9.setVisibility(8);
                if (dVar.C) {
                    TextView textView10 = this.btn;
                    l.b(textView10, "btn");
                    textView10.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_invite_ready, "string", "ttlive_live_interact_invite_ready")), CharSequence.class, "com.byted.broadcast.lite"));
                    this.btn.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_grey_btn, "drawable", "ttlive_bg_live_grey_btn"));
                } else {
                    TextView textView11 = this.btn;
                    l.b(textView11, "btn");
                    textView11.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_invite, "string", "ttlive_live_interact_invite")), CharSequence.class, "com.byted.broadcast.lite"));
                    this.btn.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_red_btn, "drawable", "ttlive_bg_live_red_btn"));
                }
            }
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.f, CharSequence.class, "com.byted.broadcast.lite")) && this.type == 1) {
                LinearLayout linearLayout = this.otherInfoContainer;
                l.b(linearLayout, "otherInfoContainer");
                linearLayout.setVisibility(8);
            } else {
                LinearLayout linearLayout2 = this.otherInfoContainer;
                l.b(linearLayout2, "otherInfoContainer");
                linearLayout2.setVisibility(0);
            }
        }
    }

    private final void loadIdentity(User user) {
        FansClubData data;
        ImageModel fansImage = getFansImage(user);
        if (user.getFollowInfo() != null) {
            FollowInfo followInfo = user.getFollowInfo();
            l.b(followInfo, "user.followInfo");
            if (followInfo.getFollowStatus() == 2) {
                FrameLayout frameLayout = this.fansLayout;
                l.b(frameLayout, "fansLayout");
                frameLayout.setVisibility(8);
                RelativeLayout relativeLayout = this.friendLayout;
                l.b(relativeLayout, "friendLayout");
                relativeLayout.setVisibility(0);
                this.tvFriend.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_audio_talk_list_friends, "drawable", "ttlive_bg_audio_talk_list_friends"));
                TextView textView = this.tvFriend;
                l.b(textView, "tvFriend");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_user_relation_friends, "string", "ttlive_user_relation_friends")), CharSequence.class, "com.byted.broadcast.lite"));
                return;
            }
        }
        if (fansImage != null) {
            FrameLayout frameLayout2 = this.fansLayout;
            l.b(frameLayout2, "fansLayout");
            frameLayout2.setVisibility(0);
            RelativeLayout relativeLayout2 = this.friendLayout;
            l.b(relativeLayout2, "friendLayout");
            relativeLayout2.setVisibility(8);
            com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) ZeusTransformUtils.preCheckCast(this.ivFans, ImageView.class, "com.byted.broadcast.lite"), fansImage);
            TextView textView2 = this.tvFans;
            l.b(textView2, "tvFans");
            FansClubMember fansClub = user.getFansClub();
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast((fansClub == null || (data = fansClub.getData()) == null) ? null : data.clubName, CharSequence.class, "com.byted.broadcast.lite"));
            return;
        }
        if (user.getFollowInfo() != null) {
            FollowInfo followInfo2 = user.getFollowInfo();
            l.b(followInfo2, "user.followInfo");
            if (followInfo2.getFollowStatus() == 3) {
                FrameLayout frameLayout3 = this.fansLayout;
                l.b(frameLayout3, "fansLayout");
                frameLayout3.setVisibility(8);
                RelativeLayout relativeLayout3 = this.friendLayout;
                l.b(relativeLayout3, "friendLayout");
                relativeLayout3.setVisibility(0);
                this.tvFriend.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_audio_talk_list_fans, "drawable", "ttlive_bg_audio_talk_list_fans"));
                TextView textView3 = this.tvFriend;
                l.b(textView3, "tvFriend");
                textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_user_relation_fans, "string", "ttlive_user_relation_fans")), CharSequence.class, "com.byted.broadcast.lite"));
                return;
            }
        }
        FrameLayout frameLayout4 = this.fansLayout;
        l.b(frameLayout4, "fansLayout");
        frameLayout4.setVisibility(8);
        RelativeLayout relativeLayout4 = this.friendLayout;
        l.b(relativeLayout4, "friendLayout");
        relativeLayout4.setVisibility(8);
    }

    private final ImageModel getFansImage(User user) {
        FansClubMember fansClub;
        FansClubData data;
        if (user == null || (fansClub = user.getFansClub()) == null || (data = fansClub.getData()) == null || !FansClubData.isValid(data) || data.badge == null || data.badge.icons == null || data.badge.icons.isEmpty()) {
            return null;
        }
        Iterator it = data.badge.icons.keySet().iterator();
        while (it.hasNext()) {
            ImageModel imageModel = (ImageModel) ZeusTransformUtils.preCheckCast(data.badge.icons.get((Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, "com.byted.broadcast.lite")), ImageModel.class, "com.byted.broadcast.lite");
            if (imageModel != null) {
                return imageModel;
            }
        }
        return null;
    }
}
