package com.bytedance.android.live.liveinteract.chatroom.chatroom.list;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.util.InviteFriendsLogger;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.utils.br;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import me.a.a.c;

/* compiled from: InviteListBinders.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016B!\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\u0010\nJ\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0014J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u000b\u001a\u00020\u0005*\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/FriendsItemBinder;", "Lme/drakeet/multitype/ItemViewBinder;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/FriendsData;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/FriendsItemBinder$ViewHolder;", "isAudio", "", "onInvite", "Lkotlin/Function1;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "", "(ZLkotlin/jvm/functions/Function1;)V", "canBeInvited", "getCanBeInvited", "(Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;)Z", "onBindViewHolder", "holder", "item", "onCreateViewHolder", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "ViewHolder", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.p, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class FriendsItemBinder extends c<FriendsData, a> {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f4752a;

    /* renamed from: b, reason: collision with root package name */
    private final Function1<d, ab> f4753b;

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj) {
        a((a) ZeusTransformUtils.preCheckCast(viewHolder, a.class, "com.byted.broadcast.lite"), (FriendsData) ZeusTransformUtils.preCheckCast(obj, FriendsData.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(layoutInflater, viewGroup), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public FriendsItemBinder(boolean z, Function1<? super d, ab> function1) {
        Function1<d, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(function12, "onInvite");
        this.f4752a = z;
        this.f4753b = function12;
    }

    /* compiled from: InviteListBinders.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/FriendsItemBinder$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "btnInvite", "Landroid/widget/TextView;", "getBtnInvite", "()Landroid/widget/TextView;", "imgAvatar", "Lcom/bytedance/android/live/core/widget/HSImageView;", "getImgAvatar", "()Lcom/bytedance/android/live/core/widget/HSImageView;", "tvNickname", "getTvNickname", "vOnlineState", "getVOnlineState", "()Landroid/view/View;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.p$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends RecyclerView.ViewHolder {

        /* renamed from: a, reason: collision with root package name */
        private final HSImageView f4754a;

        /* renamed from: b, reason: collision with root package name */
        private final View f4755b;

        /* renamed from: c, reason: collision with root package name */
        private final TextView f4756c;
        private final TextView d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            l.d(view, "itemView");
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.img_avatar, "id", "img_avatar"));
            l.b(findViewById, "itemView.findViewById(R.id.img_avatar)");
            this.f4754a = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById, HSImageView.class, "com.byted.broadcast.lite");
            View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.v_online_state, "id", "v_online_state"));
            l.b(findViewById2, "itemView.findViewById(R.id.v_online_state)");
            this.f4755b = findViewById2;
            View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nickname, "id", "tv_nickname"));
            l.b(findViewById3, "itemView.findViewById(R.id.tv_nickname)");
            this.f4756c = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
            View findViewById4 = view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_invite, "id", "btn_invite"));
            l.b(findViewById4, "itemView.findViewById(R.id.btn_invite)");
            this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById4, TextView.class, "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: from getter */
        public final HSImageView getF4754a() {
            return this.f4754a;
        }

        /* renamed from: b, reason: from getter */
        public final View getF4755b() {
            return this.f4755b;
        }

        /* renamed from: c, reason: from getter */
        public final TextView getF4756c() {
            return this.f4756c;
        }

        /* renamed from: d, reason: from getter */
        public final TextView getD() {
            return this.d;
        }
    }

    public a a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        l.d(layoutInflater, "inflater");
        l.d(viewGroup, "parent");
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_item_talk_friend, "layout", "ttlive_item_talk_friend"), viewGroup, false, "com.byted.broadcast.lite");
        l.b(inflate, "inflater.inflate(R.layou…lk_friend, parent, false)");
        return new a(inflate);
    }

    public void a(a aVar, FriendsData friendsData) {
        CharSequence charSequence;
        int mapRes;
        l.d(aVar, "holder");
        l.d(friendsData, "item");
        d f4742a = friendsData.getF4742a();
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(aVar.getF4754a(), ImageView.class, "com.byted.broadcast.lite");
        User a2 = f4742a.a();
        com.bytedance.android.livesdk.chatroom.utils.l.b(imageView, a2 != null ? a2.getAvatarThumb() : null);
        aVar.getF4755b().setVisibility(f4742a.j ? 0 : 8);
        TextView f4756c = aVar.getF4756c();
        User a3 = f4742a.a();
        f4756c.setText((CharSequence) ZeusTransformUtils.preCheckCast(a3 != null ? a3.getNickName() : null, CharSequence.class, "com.byted.broadcast.lite"));
        TextView d = aVar.getD();
        boolean a4 = a(f4742a);
        if (a4) {
            d.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(f4742a), View.OnClickListener.class, "com.byted.broadcast.lite"));
        } else {
            d.setOnClickListener(null);
        }
        if (a4) {
            charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_invite, "string", "ttlive_live_interact_invite")), CharSequence.class, "com.byted.broadcast.lite");
        } else {
            charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_invite_ready, "string", "ttlive_live_interact_invite_ready")), CharSequence.class, "com.byted.broadcast.lite");
        }
        d.setText(charSequence);
        if (a4) {
            mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_red_btn, "drawable", "ttlive_bg_live_red_btn");
        } else {
            mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_grey_btn, "drawable", "ttlive_bg_live_grey_btn");
        }
        d.setBackgroundResource(mapRes);
        if (f4742a.J) {
            return;
        }
        InviteFriendsLogger inviteFriendsLogger = InviteFriendsLogger.f4774a;
        boolean z = this.f4752a;
        User a5 = friendsData.getF4742a().a();
        l.b(a5, "item.info.user");
        String id = a5.getId();
        l.b(id, "item.info.user.id");
        InviteFriendsLogger.a(inviteFriendsLogger, z, id, friendsData.getF4742a().j, "mutual", a(f4742a), (int[]) null, 32, (Object) null);
        f4742a.J = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InviteListBinders.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/FriendsItemBinder$onBindViewHolder$1$1$1", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/FriendsItemBinder$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.p$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f4758b;

        b(d dVar) {
            this.f4758b = dVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FriendsItemBinder.this.f4753b.invoke(this.f4758b);
        }
    }

    private final boolean a(d dVar) {
        SettingKey settingKey = LiveConfigSettingKeys.INTERACT_TALK_INVITE_FRIENDS_INTERVAL;
        l.b(settingKey, "LiveConfigSettingKeys.IN…K_INVITE_FRIENDS_INTERVAL");
        return dVar.l < 0 || br.a() - dVar.l > ((long) (((Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() * 1000));
    }
}
