package com.bytedance.android.live.liveinteract.chatroom.chatroom.list;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: InviteListBinders.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001 B!\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ$\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u000fH\u0002J\u0018\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0002H\u0014J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0014J\u0012\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\u00020\u0005*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006!"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/FriendsInviteItemBinder;", "Lme/drakeet/multitype/ItemViewBinder;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/FriendsInviteItemBinder$ViewHolder;", "isVideo", "", "onInvite", "Lkotlin/Function1;", "", "(ZLkotlin/jvm/functions/Function1;)V", "canBeInvite", "getCanBeInvite", "(Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;)Z", "filterMarkIconMap", "", "", "Lcom/bytedance/android/live/base/model/ImageModel;", "list", "", "filterNeedImageType", "imgType", "onBindViewHolder", "holder", "info", "onCreateViewHolder", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "showUserProfile", "user", "Lcom/bytedance/android/live/base/model/user/User;", "ViewHolder", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class FriendsInviteItemBinder extends me.a.a.c<d, a> {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f4743a;

    /* renamed from: b, reason: collision with root package name */
    private final Function1<d, ab> f4744b;

    private final boolean a(int i) {
        return i == 1 || i == 7 || i == 23;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InviteListBinders.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/FriendsInviteItemBinder$onBindViewHolder$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.o$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends m implements Function1<View, ab> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f4749b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(d dVar) {
            super(1);
            this.f4749b = dVar;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(View view) {
            l.d(view, "it");
            if (this.f4749b.j && this.f4749b.m == 1) {
                FriendsInviteItemBinder.this.a(this.f4749b.a());
            }
        }
    }

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj) {
        a((a) ZeusTransformUtils.preCheckCast(viewHolder, a.class, "com.byted.broadcast.lite"), (d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(layoutInflater, viewGroup), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public FriendsInviteItemBinder(boolean z, Function1<? super d, ab> function1) {
        Function1<d, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(function12, "onInvite");
        this.f4743a = z;
        this.f4744b = function12;
    }

    /* compiled from: InviteListBinders.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0017\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010\nR\u001a\u0010#\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R\u001a\u0010,\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u000e\"\u0004\b.\u0010\u0010R\u001a\u0010/\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001d\"\u0004\b1\u0010\u001fR\u001a\u00102\u001a\u000203X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u00068"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/FriendsInviteItemBinder$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "bangIcon", "Lcom/bytedance/android/live/core/widget/HSImageView;", "getBangIcon", "()Lcom/bytedance/android/live/core/widget/HSImageView;", "setBangIcon", "(Lcom/bytedance/android/live/core/widget/HSImageView;)V", "btnInvite", "Landroid/widget/TextView;", "getBtnInvite", "()Landroid/widget/TextView;", "setBtnInvite", "(Landroid/widget/TextView;)V", "douGiftMoneyTV", "getDouGiftMoneyTV", "setDouGiftMoneyTV", "funsContent", "getFunsContent", "setFunsContent", "funsIcon", "getFunsIcon", "setFunsIcon", "funsIconPanel", "Landroid/widget/FrameLayout;", "getFunsIconPanel", "()Landroid/widget/FrameLayout;", "setFunsIconPanel", "(Landroid/widget/FrameLayout;)V", "huizhangIcon", "getHuizhangIcon", "setHuizhangIcon", "imgAvatar", "Lcom/bytedance/android/livesdk/widget/VHeadView;", "getImgAvatar", "()Lcom/bytedance/android/livesdk/widget/VHeadView;", "setImgAvatar", "(Lcom/bytedance/android/livesdk/widget/VHeadView;)V", "sexAvatar", "getSexAvatar", "setSexAvatar", "tvNameView", "getTvNameView", "setTvNameView", "userAvatarPanel", "getUserAvatarPanel", "setUserAvatarPanel", "userInfoPanel", "Landroid/widget/LinearLayout;", "getUserInfoPanel", "()Landroid/widget/LinearLayout;", "setUserInfoPanel", "(Landroid/widget/LinearLayout;)V", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.o$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends RecyclerView.ViewHolder {

        /* renamed from: a, reason: collision with root package name */
        private FrameLayout f4745a;

        /* renamed from: b, reason: collision with root package name */
        private VHeadView f4746b;

        /* renamed from: c, reason: collision with root package name */
        private VHeadView f4747c;
        private TextView d;
        private TextView e;
        private HSImageView f;
        private HSImageView g;
        private FrameLayout h;
        private HSImageView i;
        private TextView j;
        private TextView k;
        private LinearLayout l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            l.d(view, "itemView");
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.img_avatar_panel, "id", "img_avatar_panel"));
            l.b(findViewById, "itemView.findViewById(R.id.img_avatar_panel)");
            this.f4745a = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById, FrameLayout.class, "com.byted.broadcast.lite");
            View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.inviter_avatar, "id", "inviter_avatar"));
            l.b(findViewById2, "itemView.findViewById(R.id.inviter_avatar)");
            this.f4746b = (VHeadView) ZeusTransformUtils.preCheckCast(findViewById2, VHeadView.class, "com.byted.broadcast.lite");
            View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.inviter_gender_view, "id", "inviter_gender_view"));
            l.b(findViewById3, "itemView.findViewById(R.id.inviter_gender_view)");
            this.f4747c = (VHeadView) ZeusTransformUtils.preCheckCast(findViewById3, VHeadView.class, "com.byted.broadcast.lite");
            View findViewById4 = view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_invite, "id", "btn_invite"));
            l.b(findViewById4, "itemView.findViewById(R.id.btn_invite)");
            this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById4, TextView.class, "com.byted.broadcast.lite");
            View findViewById5 = view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_user_name, "id", "tv_user_name"));
            l.b(findViewById5, "itemView.findViewById(R.id.tv_user_name)");
            this.e = (TextView) ZeusTransformUtils.preCheckCast(findViewById5, TextView.class, "com.byted.broadcast.lite");
            View findViewById6 = view.findViewById(ZeusTransformUtils.mapRes(R.id.img_bang, "id", "img_bang"));
            l.b(findViewById6, "itemView.findViewById(R.id.img_bang)");
            this.f = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById6, HSImageView.class, "com.byted.broadcast.lite");
            View findViewById7 = view.findViewById(ZeusTransformUtils.mapRes(R.id.img_huizhang, "id", "img_huizhang"));
            l.b(findViewById7, "itemView.findViewById(R.id.img_huizhang)");
            this.g = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById7, HSImageView.class, "com.byted.broadcast.lite");
            View findViewById8 = view.findViewById(ZeusTransformUtils.mapRes(R.id.img_funs_panel, "id", "img_funs_panel"));
            l.b(findViewById8, "itemView.findViewById(R.id.img_funs_panel)");
            this.h = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById8, FrameLayout.class, "com.byted.broadcast.lite");
            View findViewById9 = view.findViewById(ZeusTransformUtils.mapRes(R.id.img_funs, "id", "img_funs"));
            l.b(findViewById9, "itemView.findViewById(R.id.img_funs)");
            this.i = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById9, HSImageView.class, "com.byted.broadcast.lite");
            View findViewById10 = view.findViewById(ZeusTransformUtils.mapRes(R.id.img_funs_content, "id", "img_funs_content"));
            l.b(findViewById10, "itemView.findViewById(R.id.img_funs_content)");
            this.j = (TextView) ZeusTransformUtils.preCheckCast(findViewById10, TextView.class, "com.byted.broadcast.lite");
            View findViewById11 = view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_dou_money, "id", "tv_dou_money"));
            l.b(findViewById11, "itemView.findViewById(R.id.tv_dou_money)");
            this.k = (TextView) ZeusTransformUtils.preCheckCast(findViewById11, TextView.class, "com.byted.broadcast.lite");
            View findViewById12 = view.findViewById(ZeusTransformUtils.mapRes(R.id.user_info_panel, "id", "user_info_panel"));
            l.b(findViewById12, "itemView.findViewById(R.id.user_info_panel)");
            this.l = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById12, LinearLayout.class, "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: from getter */
        public final FrameLayout getF4745a() {
            return this.f4745a;
        }

        /* renamed from: b, reason: from getter */
        public final VHeadView getF4746b() {
            return this.f4746b;
        }

        /* renamed from: c, reason: from getter */
        public final VHeadView getF4747c() {
            return this.f4747c;
        }

        /* renamed from: d, reason: from getter */
        public final TextView getD() {
            return this.d;
        }

        /* renamed from: e, reason: from getter */
        public final TextView getE() {
            return this.e;
        }

        /* renamed from: f, reason: from getter */
        public final HSImageView getF() {
            return this.f;
        }

        /* renamed from: g, reason: from getter */
        public final HSImageView getG() {
            return this.g;
        }

        /* renamed from: h, reason: from getter */
        public final FrameLayout getH() {
            return this.h;
        }

        /* renamed from: i, reason: from getter */
        public final HSImageView getI() {
            return this.i;
        }

        /* renamed from: j, reason: from getter */
        public final TextView getJ() {
            return this.j;
        }

        /* renamed from: k, reason: from getter */
        public final TextView getK() {
            return this.k;
        }
    }

    public a a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        l.d(layoutInflater, "inflater");
        l.d(viewGroup, "parent");
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_item_talk_invite_friend_item, "layout", "ttlive_item_talk_invite_friend_item"), viewGroup, false, "com.byted.broadcast.lite");
        l.b(inflate, "inflater.inflate(R.layou…iend_item, parent, false)");
        return new a(inflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(User user) {
        if (user == null) {
            return;
        }
        com.bytedance.android.livesdk.ak.a.a().a(new UserProfileEvent(user).setClickUserPosition("pk_linked_audience").setReportSource("audience_audio").setReportType("data_card_linked_audience"));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.bytedance.android.live.liveinteract.chatroom.chatroom.list.FriendsInviteItemBinder.a r11, com.bytedance.android.live.liveinteract.plantform.model.d r12) {
        /*
            Method dump skipped, instructions count: 621
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.list.FriendsInviteItemBinder.a(com.bytedance.android.live.liveinteract.chatroom.chatroom.e.o$a, com.bytedance.android.live.liveinteract.plantform.model.d):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InviteListBinders.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/FriendsInviteItemBinder$onBindViewHolder$1$2$1", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/FriendsInviteItemBinder$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.o$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f4751b;

        c(d dVar) {
            this.f4751b = dVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FriendsInviteItemBinder.this.f4744b.invoke(this.f4751b);
        }
    }

    private final Map<Integer, ImageModel> a(List<ImageModel> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite");
        if (collection == null || collection.isEmpty()) {
            return (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        }
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite");
        Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj : iterable) {
            if (!a(((ImageModel) ZeusTransformUtils.preCheckCast(obj, ImageModel.class, "com.byted.broadcast.lite")).getImageType())) {
                collection2.add(obj);
            }
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection2, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            list2.remove((ImageModel) ZeusTransformUtils.preCheckCast(it.next(), ImageModel.class, "com.byted.broadcast.lite"));
        }
        Map<Integer, ImageModel> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            ImageModel imageModel = (ImageModel) ZeusTransformUtils.preCheckCast(it2.next(), ImageModel.class, "com.byted.broadcast.lite");
            Collection collection3 = (Collection) ZeusTransformUtils.preCheckCast(imageModel.getUrls(), Collection.class, "com.byted.broadcast.lite");
            if (!(collection3 == null || collection3.isEmpty())) {
                map.put(Integer.valueOf(imageModel.getImageType()), imageModel);
            }
        }
        return map;
    }

    private final boolean a(d dVar) {
        SettingKey settingKey = LiveConfigSettingKeys.INTERACT_TALK_INVITE_FRIENDS_INTERVAL;
        l.b(settingKey, "LiveConfigSettingKeys.IN…K_INVITE_FRIENDS_INTERVAL");
        return dVar.l < 0 || br.a() - dVar.l > ((long) (((Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() * 1000));
    }
}
