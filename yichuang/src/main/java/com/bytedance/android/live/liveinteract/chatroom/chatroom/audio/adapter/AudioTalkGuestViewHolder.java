package com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.adapter;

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
import com.bytedance.android.live.base.model.vip.UserVipInfo;
import com.bytedance.android.live.base.model.vip.VipBadge;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.at;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.ListCallback;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.utils.o;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: AudioTalkGuestViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010@J\u0012\u0010A\u001a\u0004\u0018\u00010B2\u0006\u0010C\u001a\u00020DH\u0002J\u0010\u0010E\u001a\u00020>2\u0006\u0010C\u001a\u00020DH\u0002R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0012\u001a\n \r*\u0004\u0018\u00010\u00130\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\n \r*\u0004\u0018\u00010\u00030\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0019\u0010\u001b\u001a\n \r*\u0004\u0018\u00010\u001c0\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u001f\u001a\n \r*\u0004\u0018\u00010 0 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0019\u0010#\u001a\n \r*\u0004\u0018\u00010\u001c0\u001c¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0019\u0010%\u001a\n \r*\u0004\u0018\u00010 0 ¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0019\u0010'\u001a\n \r*\u0004\u0018\u00010 0 ¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\"R\u0019\u0010)\u001a\n \r*\u0004\u0018\u00010*0*¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0019\u0010-\u001a\n \r*\u0004\u0018\u00010.0.¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0019\u00101\u001a\n \r*\u0004\u0018\u00010.0.¢\u0006\b\n\u0000\u001a\u0004\b2\u00100R\u0019\u00103\u001a\n \r*\u0004\u0018\u00010.0.¢\u0006\b\n\u0000\u001a\u0004\b4\u00100R\u0019\u00105\u001a\n \r*\u0004\u0018\u00010.0.¢\u0006\b\n\u0000\u001a\u0004\b6\u00100R\u0019\u00107\u001a\n \r*\u0004\u0018\u00010.0.¢\u0006\b\n\u0000\u001a\u0004\b8\u00100R\u0019\u00109\u001a\n \r*\u0004\u0018\u00010.0.¢\u0006\b\n\u0000\u001a\u0004\b:\u00100R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<¨\u0006F"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/adapter/AudioTalkGuestViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "type", "", "callback", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/ListCallback;", "(Landroid/view/View;ILcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/ListCallback;)V", "getCallback", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/ListCallback;", "fansLayout", "Landroid/widget/FrameLayout;", "kotlin.jvm.PlatformType", "getFansLayout", "()Landroid/widget/FrameLayout;", "setFansLayout", "(Landroid/widget/FrameLayout;)V", "friendLayout", "Landroid/widget/RelativeLayout;", "getFriendLayout", "()Landroid/widget/RelativeLayout;", "gap", "getGap", "()Landroid/view/View;", "setGap", "(Landroid/view/View;)V", "ivDistance", "Landroid/widget/ImageView;", "getIvDistance", "()Landroid/widget/ImageView;", "ivFans", "Lcom/bytedance/android/live/core/widget/HSImageView;", "getIvFans", "()Lcom/bytedance/android/live/core/widget/HSImageView;", "ivGender", "getIvGender", "ivHead", "getIvHead", "ivHonor", "getIvHonor", "otherInfoContainer", "Landroid/widget/LinearLayout;", "getOtherInfoContainer", "()Landroid/widget/LinearLayout;", "permitBtn", "Landroid/widget/TextView;", "getPermitBtn", "()Landroid/widget/TextView;", "tvDistance", "getTvDistance", "tvFans", "getTvFans", "tvFriend", "getTvFriend", "tvName", "getTvName", "tvTime", "getTvTime", "getType", "()I", "bindView", "", "linkPlayerInfo", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "getFansImage", "Lcom/bytedance/android/live/base/model/ImageModel;", "user", "Lcom/bytedance/android/live/base/model/user/User;", "loadIdentity", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AudioTalkGuestViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a, reason: collision with root package name */
    private final HSImageView f4526a;

    /* renamed from: b, reason: collision with root package name */
    private final TextView f4527b;

    /* renamed from: c, reason: collision with root package name */
    private final TextView f4528c;
    private final TextView d;
    private final ImageView e;
    private final HSImageView f;
    private final HSImageView g;
    private FrameLayout h;
    private final TextView i;
    private final RelativeLayout j;
    private final TextView k;
    private final TextView l;
    private final ImageView m;
    private View n;
    private final LinearLayout o;
    private final int p;
    private final ListCallback q;

    /* compiled from: AudioTalkGuestViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "view", "Landroid/view/View;", "invoke", "com/bytedance/android/live/liveinteract/chatroom/chatroom/audio/adapter/AudioTalkGuestViewHolder$bindView$1$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends m implements Function1<View, ab> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f4530b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(d dVar) {
            super(1);
            this.f4530b = dVar;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(View view) {
            l.d(view, "view");
            if (this.f4530b.D) {
                return;
            }
            this.f4530b.D = true;
            ListCallback q = AudioTalkGuestViewHolder.this.getQ();
            if (q != null) {
                q.accept(this.f4530b);
            }
        }
    }

    /* compiled from: AudioTalkGuestViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "view", "Landroid/view/View;", "invoke", "com/bytedance/android/live/liveinteract/chatroom/chatroom/audio/adapter/AudioTalkGuestViewHolder$bindView$1$3"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function1<View, ab> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f4532b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(d dVar) {
            super(1);
            this.f4532b = dVar;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(View view) {
            l.d(view, "view");
            if (this.f4532b.C) {
                return;
            }
            this.f4532b.C = true;
            ListCallback q = AudioTalkGuestViewHolder.this.getQ();
            if (q != null) {
                q.invite(this.f4532b);
            }
        }
    }

    /* compiled from: AudioTalkGuestViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "v", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.a.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c extends m implements Function1<View, ab> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ User f4533a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(User user) {
            super(1);
            this.f4533a = user;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(View view) {
            l.d(view, "v");
            com.bytedance.android.livesdk.ak.a.a().a(new UserProfileEvent(this.f4533a).setClickUserPosition("pk_linked_audience").setReportSource("audience_audio").setReportType("data_card_linked_audience"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioTalkGuestViewHolder(View view, int i, ListCallback listCallback) {
        super(view);
        ListCallback listCallback2 = (ListCallback) ZeusTransformUtils.wrapperContextForParams(listCallback, ListCallback.class, "com.byted.broadcast.lite");
        l.d(view, "view");
        this.p = i;
        this.q = listCallback2;
        View view2 = this.itemView;
        l.b(view2, "itemView");
        this.f4526a = (HSImageView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.iv_head, "id", "iv_head")), HSImageView.class, "com.byted.broadcast.lite");
        View view3 = this.itemView;
        l.b(view3, "itemView");
        this.f4527b = (TextView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.tv_name, "id", "tv_name")), TextView.class, "com.byted.broadcast.lite");
        View view4 = this.itemView;
        l.b(view4, "itemView");
        this.f4528c = (TextView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.tv_time, "id", "tv_time")), TextView.class, "com.byted.broadcast.lite");
        View view5 = this.itemView;
        l.b(view5, "itemView");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.permit_btn, "id", "permit_btn")), TextView.class, "com.byted.broadcast.lite");
        View view6 = this.itemView;
        l.b(view6, "itemView");
        this.e = (ImageView) ZeusTransformUtils.preCheckCast(view6.findViewById(ZeusTransformUtils.mapRes(R.id.iv_gender, "id", "iv_gender")), ImageView.class, "com.byted.broadcast.lite");
        View view7 = this.itemView;
        l.b(view7, "itemView");
        this.f = (HSImageView) ZeusTransformUtils.preCheckCast(view7.findViewById(ZeusTransformUtils.mapRes(R.id.iv_honor, "id", "iv_honor")), HSImageView.class, "com.byted.broadcast.lite");
        View view8 = this.itemView;
        l.b(view8, "itemView");
        this.g = (HSImageView) ZeusTransformUtils.preCheckCast(view8.findViewById(ZeusTransformUtils.mapRes(R.id.iv_fans, "id", "iv_fans")), HSImageView.class, "com.byted.broadcast.lite");
        View view9 = this.itemView;
        l.b(view9, "itemView");
        this.h = (FrameLayout) ZeusTransformUtils.preCheckCast(view9.findViewById(ZeusTransformUtils.mapRes(R.id.fans_layout, "id", "fans_layout")), FrameLayout.class, "com.byted.broadcast.lite");
        View view10 = this.itemView;
        l.b(view10, "itemView");
        this.i = (TextView) ZeusTransformUtils.preCheckCast(view10.findViewById(ZeusTransformUtils.mapRes(R.id.tv_fans, "id", "tv_fans")), TextView.class, "com.byted.broadcast.lite");
        View view11 = this.itemView;
        l.b(view11, "itemView");
        this.j = (RelativeLayout) ZeusTransformUtils.preCheckCast(view11.findViewById(ZeusTransformUtils.mapRes(R.id.friend_layout, "id", "friend_layout")), RelativeLayout.class, "com.byted.broadcast.lite");
        View view12 = this.itemView;
        l.b(view12, "itemView");
        this.k = (TextView) ZeusTransformUtils.preCheckCast(view12.findViewById(ZeusTransformUtils.mapRes(R.id.tv_friend, "id", "tv_friend")), TextView.class, "com.byted.broadcast.lite");
        View view13 = this.itemView;
        l.b(view13, "itemView");
        this.l = (TextView) ZeusTransformUtils.preCheckCast(view13.findViewById(ZeusTransformUtils.mapRes(R.id.tv_distance, "id", "tv_distance")), TextView.class, "com.byted.broadcast.lite");
        View view14 = this.itemView;
        l.b(view14, "itemView");
        this.m = (ImageView) ZeusTransformUtils.preCheckCast(view14.findViewById(ZeusTransformUtils.mapRes(R.id.iv_location, "id", "iv_location")), ImageView.class, "com.byted.broadcast.lite");
        View view15 = this.itemView;
        l.b(view15, "itemView");
        this.n = view15.findViewById(ZeusTransformUtils.mapRes(R.id.gap, "id", "gap"));
        View view16 = this.itemView;
        l.b(view16, "itemView");
        this.o = (LinearLayout) ZeusTransformUtils.preCheckCast(view16.findViewById(ZeusTransformUtils.mapRes(R.id.other_info_container, "id", "other_info_container")), LinearLayout.class, "com.byted.broadcast.lite");
    }

    /* renamed from: a, reason: from getter */
    public final ListCallback getQ() {
        return this.q;
    }

    /* renamed from: getType, reason: from getter */
    public final int getP() {
        return this.p;
    }

    public final void a(d dVar) {
        User a2;
        VipBadge badges;
        Map<Long, ImageModel> icons;
        if (dVar == null || (a2 = dVar.a()) == null) {
            return;
        }
        TextView textView = this.f4527b;
        l.b(textView, "tvName");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2.getNickName(), CharSequence.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.chatroom.utils.l.b((ImageView) ZeusTransformUtils.preCheckCast(this.f4526a, ImageView.class, "com.byted.broadcast.lite"), a2.getAvatarThumb());
        this.f4526a.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(o.a(0L, (Function1) ZeusTransformUtils.preCheckCast(new c(a2), Function1.class, "com.byted.broadcast.lite"), 1, (Object) null), View.OnClickListener.class, "com.byted.broadcast.lite"));
        int gender = a2.getGender();
        if (gender == 1) {
            ImageView imageView = this.e;
            l.b(imageView, "ivGender");
            imageView.setVisibility(0);
            this.e.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_male_icon, "drawable", "ttlive_gender_male_icon"));
        } else if (gender == 2) {
            ImageView imageView2 = this.e;
            l.b(imageView2, "ivGender");
            imageView2.setVisibility(0);
            this.e.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_female_icon, "drawable", "ttlive_gender_female_icon"));
        } else {
            ImageView imageView3 = this.e;
            l.b(imageView3, "ivGender");
            imageView3.setVisibility(8);
        }
        a(a2);
        com.bytedance.android.live.base.model.user.m userHonor = a2.getUserHonor();
        ImageModel e = userHonor != null ? userHonor.e() : null;
        UserVipInfo userVipInfo = a2.getUserVipInfo();
        if (userVipInfo != null && (badges = userVipInfo.getBadges()) != null && (icons = badges.getIcons()) != null) {
        }
        if (e == null) {
            HSImageView hSImageView = this.f;
            l.b(hSImageView, "ivHonor");
            hSImageView.setVisibility(8);
        } else {
            HSImageView hSImageView2 = this.f;
            l.b(hSImageView2, "ivHonor");
            hSImageView2.setVisibility(0);
            com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) ZeusTransformUtils.preCheckCast(this.f, ImageView.class, "com.byted.broadcast.lite"), e);
        }
        TextView textView2 = this.f4528c;
        l.b(textView2, "tvTime");
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(at.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), dVar.e() * 1000), CharSequence.class, "com.byted.broadcast.lite"));
        TextView textView3 = this.l;
        l.b(textView3, "tvDistance");
        textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(dVar.f, CharSequence.class, "com.byted.broadcast.lite"));
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.f, CharSequence.class, "com.byted.broadcast.lite"))) {
            TextView textView4 = this.l;
            l.b(textView4, "tvDistance");
            textView4.setVisibility(8);
            ImageView imageView4 = this.m;
            l.b(imageView4, "ivDistance");
            imageView4.setVisibility(8);
            View view = this.n;
            l.b(view, "gap");
            view.setVisibility(8);
        } else {
            TextView textView5 = this.l;
            l.b(textView5, "tvDistance");
            textView5.setVisibility(0);
            ImageView imageView5 = this.m;
            l.b(imageView5, "ivDistance");
            imageView5.setVisibility(0);
            if (this.p == 0) {
                View view2 = this.n;
                l.b(view2, "gap");
                view2.setVisibility(0);
            } else {
                View view3 = this.n;
                l.b(view3, "gap");
                view3.setVisibility(8);
            }
        }
        if (this.p == 0) {
            TextView textView6 = this.f4528c;
            l.b(textView6, "tvTime");
            textView6.setVisibility(0);
            if (dVar.D) {
                TextView textView7 = this.d;
                l.b(textView7, "permitBtn");
                textView7.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_accept_ready, "string", "ttlive_live_interact_accept_ready")), CharSequence.class, "com.byted.broadcast.lite"));
                this.d.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_live_dialog_button_text_disable, "color", "ttlive_live_dialog_button_text_disable")));
                this.d.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_grey_btn, "drawable", "ttlive_bg_live_grey_btn"));
            } else {
                TextView textView8 = this.d;
                l.b(textView8, "permitBtn");
                textView8.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_accept, "string", "ttlive_live_interact_accept")), CharSequence.class, "com.byted.broadcast.lite"));
                this.d.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_red_btn, "drawable", "ttlive_bg_live_red_btn"));
            }
            this.d.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(o.a(0L, (Function1) ZeusTransformUtils.preCheckCast(new a(dVar), Function1.class, "com.byted.broadcast.lite"), 1, (Object) null), View.OnClickListener.class, "com.byted.broadcast.lite"));
        } else {
            TextView textView9 = this.f4528c;
            l.b(textView9, "tvTime");
            textView9.setVisibility(8);
            if (dVar.C) {
                TextView textView10 = this.d;
                l.b(textView10, "permitBtn");
                textView10.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_invite_ready, "string", "ttlive_live_interact_invite_ready")), CharSequence.class, "com.byted.broadcast.lite"));
                this.d.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_live_dialog_button_text_disable, "color", "ttlive_live_dialog_button_text_disable")));
                this.d.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_grey_btn, "drawable", "ttlive_bg_live_grey_btn"));
            } else {
                TextView textView11 = this.d;
                l.b(textView11, "permitBtn");
                textView11.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_invite, "string", "ttlive_live_interact_invite")), CharSequence.class, "com.byted.broadcast.lite"));
                this.d.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.white, "color", "white")));
                this.d.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_red_btn, "drawable", "ttlive_bg_live_red_btn"));
            }
            this.d.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(o.a(0L, (Function1) ZeusTransformUtils.preCheckCast(new b(dVar), Function1.class, "com.byted.broadcast.lite"), 1, (Object) null), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.f, CharSequence.class, "com.byted.broadcast.lite")) && this.p == 1) {
            LinearLayout linearLayout = this.o;
            l.b(linearLayout, "otherInfoContainer");
            linearLayout.setVisibility(8);
        } else {
            LinearLayout linearLayout2 = this.o;
            l.b(linearLayout2, "otherInfoContainer");
            linearLayout2.setVisibility(0);
        }
    }

    private final void a(User user) {
        FansClubData data;
        ImageModel b2 = b(user);
        if (user.getFollowInfo() != null) {
            FollowInfo followInfo = user.getFollowInfo();
            l.b(followInfo, "user.followInfo");
            if (followInfo.getFollowStatus() == 2) {
                FrameLayout frameLayout = this.h;
                l.b(frameLayout, "fansLayout");
                frameLayout.setVisibility(8);
                RelativeLayout relativeLayout = this.j;
                l.b(relativeLayout, "friendLayout");
                relativeLayout.setVisibility(0);
                this.k.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_audio_talk_list_friends, "drawable", "ttlive_bg_audio_talk_list_friends"));
                TextView textView = this.k;
                l.b(textView, "tvFriend");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_user_relation_friends, "string", "ttlive_user_relation_friends")), CharSequence.class, "com.byted.broadcast.lite"));
                return;
            }
        }
        if (b2 != null) {
            FrameLayout frameLayout2 = this.h;
            l.b(frameLayout2, "fansLayout");
            frameLayout2.setVisibility(0);
            RelativeLayout relativeLayout2 = this.j;
            l.b(relativeLayout2, "friendLayout");
            relativeLayout2.setVisibility(8);
            com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) ZeusTransformUtils.preCheckCast(this.g, ImageView.class, "com.byted.broadcast.lite"), b2);
            TextView textView2 = this.i;
            l.b(textView2, "tvFans");
            FansClubMember fansClub = user.getFansClub();
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast((fansClub == null || (data = fansClub.getData()) == null) ? null : data.clubName, CharSequence.class, "com.byted.broadcast.lite"));
            return;
        }
        if (user.getFollowInfo() != null) {
            FollowInfo followInfo2 = user.getFollowInfo();
            l.b(followInfo2, "user.followInfo");
            if (followInfo2.getFollowStatus() == 3) {
                FrameLayout frameLayout3 = this.h;
                l.b(frameLayout3, "fansLayout");
                frameLayout3.setVisibility(8);
                RelativeLayout relativeLayout3 = this.j;
                l.b(relativeLayout3, "friendLayout");
                relativeLayout3.setVisibility(0);
                this.k.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_audio_talk_list_fans, "drawable", "ttlive_bg_audio_talk_list_fans"));
                TextView textView3 = this.k;
                l.b(textView3, "tvFriend");
                textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_user_relation_fans, "string", "ttlive_user_relation_fans")), CharSequence.class, "com.byted.broadcast.lite"));
                return;
            }
        }
        FrameLayout frameLayout4 = this.h;
        l.b(frameLayout4, "fansLayout");
        frameLayout4.setVisibility(8);
        RelativeLayout relativeLayout4 = this.j;
        l.b(relativeLayout4, "friendLayout");
        relativeLayout4.setVisibility(8);
    }

    private final ImageModel b(User user) {
        FansClubData data;
        FansClubMember fansClub = user.getFansClub();
        if (fansClub == null || (data = fansClub.getData()) == null || !FansClubData.isValid(data) || data.badge == null || data.badge.icons == null || data.badge.icons.isEmpty()) {
            return null;
        }
        Iterator<Integer> it = data.badge.icons.keySet().iterator();
        while (it.hasNext()) {
            ImageModel imageModel = (ImageModel) ZeusTransformUtils.preCheckCast(data.badge.icons.get((Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, "com.byted.broadcast.lite")), ImageModel.class, "com.byted.broadcast.lite");
            if (imageModel != null) {
                return imageModel;
            }
        }
        return null;
    }
}
