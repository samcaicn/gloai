package com.bytedance.android.live.liveinteract.widget.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.FansClubMember;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FansClubData;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.rank.model.e;
import com.bytedance.android.livesdkapi.eventbus.DoFollowEvent;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;

/* compiled from: SelectPairRankAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0018\u0010\u0015\u001a\u00020\u00162\u0010\u0010\u0010\u001a\f\u0012\b\u0012\u00060\u0012R\u00020\u00130\u0017J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0019H\u0016J\u0018\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u0019H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR&\u0010\u0010\u001a\u001a\u0012\b\u0012\u00060\u0012R\u00020\u00130\u0011j\f\u0012\b\u0012\u00060\u0012R\u00020\u0013`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/SelectPairRankAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "context", "Landroid/content/Context;", "callback", "Lcom/bytedance/android/live/liveinteract/widget/widget/SelectPairRankAdapter$SelectPairRankItemViewHolder$CallBack;", "(Landroid/content/Context;Lcom/bytedance/android/live/liveinteract/widget/widget/SelectPairRankAdapter$SelectPairRankItemViewHolder$CallBack;)V", "getCallback", "()Lcom/bytedance/android/live/liveinteract/widget/widget/SelectPairRankAdapter$SelectPairRankItemViewHolder$CallBack;", "setCallback", "(Lcom/bytedance/android/live/liveinteract/widget/widget/SelectPairRankAdapter$SelectPairRankItemViewHolder$CallBack;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "data", "Ljava/util/ArrayList;", "Lcom/bytedance/android/livesdk/rank/model/LinkerRankListResponse$Rank;", "Lcom/bytedance/android/livesdk/rank/model/LinkerRankListResponse;", "Lkotlin/collections/ArrayList;", "addAll", "", "", "getItemCount", "", "onBindViewHolder", "viewHolder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "SelectPairRankItemViewHolder", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.widget.widget.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SelectPairRankAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final ArrayList<e.a> a;
    private Context b;
    private a.InterfaceC0009a c;

    public SelectPairRankAdapter(Context context, a.InterfaceC0009a interfaceC0009a) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        a.InterfaceC0009a interfaceC0009a2 = (a.InterfaceC0009a) ZeusTransformUtils.wrapperContextForParams(interfaceC0009a, a.InterfaceC0009a.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(interfaceC0009a2, "callback");
        this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.c = interfaceC0009a2;
        this.a = new ArrayList<>();
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getB() {
        return this.b;
    }

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int position) {
        kotlin.jvm.internal.l.d(parent, "parent");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.b), ZeusTransformUtils.mapRes(R.layout.ttlive_item_video_firend_select_pair_ranklist, "layout", "ttlive_item_video_firend_select_pair_ranklist"), parent, false, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(inflate, "LayoutInflater.from(cont…_ranklist, parent, false)");
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(new a(inflate, this.c), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int position) {
        kotlin.jvm.internal.l.d(viewHolder, "viewHolder");
        if (ZeusTransformUtils.instanceOf(viewHolder, a.class)) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(viewHolder, a.class, "com.byted.broadcast.lite");
            e.a aVar2 = this.a.get(position);
            kotlin.jvm.internal.l.b(aVar2, "data[position]");
            aVar.a((e.a) ZeusTransformUtils.preCheckCast(aVar2, e.a.class, "com.byted.broadcast.lite"));
        }
    }

    public int getItemCount() {
        return this.a.size();
    }

    public final void a(List<? extends e.a> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(list2, "data");
        this.a.clear();
        this.a.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: SelectPairRankAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001%B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0017\u001a\u00020\u00182\n\u0010\u0019\u001a\u00060\u001aR\u00020\u001bJ\u0010\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u001eH\u0002J\u0010\u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020$H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/SelectPairRankAdapter$SelectPairRankItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "callback", "Lcom/bytedance/android/live/liveinteract/widget/widget/SelectPairRankAdapter$SelectPairRankItemViewHolder$CallBack;", "(Landroid/view/View;Lcom/bytedance/android/live/liveinteract/widget/widget/SelectPairRankAdapter$SelectPairRankItemViewHolder$CallBack;)V", "getCallback", "()Lcom/bytedance/android/live/liveinteract/widget/widget/SelectPairRankAdapter$SelectPairRankItemViewHolder$CallBack;", "setCallback", "(Lcom/bytedance/android/live/liveinteract/widget/widget/SelectPairRankAdapter$SelectPairRankItemViewHolder$CallBack;)V", "fansGroupName", "Landroid/widget/TextView;", "fansIcon", "Landroid/widget/ImageView;", "honor", "rankNum", "ticketCount", "userAvatar", "userAvatarBorder", "Lcom/bytedance/android/live/core/widget/HSImageView;", "userFollow", "userName", "bind", "", "item", "Lcom/bytedance/android/livesdk/rank/model/LinkerRankListResponse$Rank;", "Lcom/bytedance/android/livesdk/rank/model/LinkerRankListResponse;", "bindFansIcon", "userInfo", "Lcom/bytedance/android/live/base/model/user/User;", "bindHonor", "follow", "user", "setFansViewVisibility", "visibility", "", "CallBack", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.o$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends RecyclerView.ViewHolder {
        private TextView a;
        private ImageView b;
        private ImageView c;
        private TextView d;
        private ImageView e;
        private ImageView f;
        private TextView g;
        private TextView h;
        private HSImageView i;
        private InterfaceC0009a j;

        /* compiled from: SelectPairRankAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/SelectPairRankAdapter$SelectPairRankItemViewHolder$CallBack;", "", "onSelectRankItem", "", "item", "Lcom/bytedance/android/live/base/model/user/User;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.o$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public interface InterfaceC0009a {
            void a(User user);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view, InterfaceC0009a interfaceC0009a) {
            super(view);
            InterfaceC0009a interfaceC0009a2 = (InterfaceC0009a) ZeusTransformUtils.wrapperContextForParams(interfaceC0009a, InterfaceC0009a.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(view, "itemView");
            kotlin.jvm.internal.l.d(interfaceC0009a2, "callback");
            this.j = interfaceC0009a2;
            this.a = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.rank_num, "id", "rank_num")), TextView.class, "com.byted.broadcast.lite");
            this.b = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.user_avatar, "id", "user_avatar")), ImageView.class, "com.byted.broadcast.lite");
            this.d = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.user_name, "id", "user_name")), TextView.class, "com.byted.broadcast.lite");
            this.e = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.honor, "id", "honor")), ImageView.class, "com.byted.broadcast.lite");
            this.f = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.fans_icon, "id", "fans_icon")), ImageView.class, "com.byted.broadcast.lite");
            this.g = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.fans_group_name, "id", "fans_group_name")), TextView.class, "com.byted.broadcast.lite");
            this.h = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.ticket_count, "id", "ticket_count")), TextView.class, "com.byted.broadcast.lite");
            this.i = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_avatar_border, "id", "iv_avatar_border")), HSImageView.class, "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: from getter */
        public final InterfaceC0009a getJ() {
            return this.j;
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00c7, code lost:
        
            if ((!kotlin.jvm.internal.l.a(r6, r7)) != false) goto L38;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(com.bytedance.android.livesdk.rank.model.e.a r14) {
            /*
                Method dump skipped, instructions count: 389
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.SelectPairRankAdapter.a.a(com.bytedance.android.livesdk.rank.model.e$a):void");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: SelectPairRankAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/live/liveinteract/widget/widget/SelectPairRankAdapter$SelectPairRankItemViewHolder$bind$3$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.o$a$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b implements View.OnClickListener {
            final /* synthetic */ User b;
            final /* synthetic */ boolean c;

            b(User user, boolean z) {
                this.b = user;
                this.c = z;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (this.c) {
                    User user = this.b;
                    if (user != null) {
                        a.this.a(user);
                        return;
                    }
                    return;
                }
                User user2 = this.b;
                if (user2 != null) {
                    com.bytedance.android.livesdk.ak.a.a().a(new UserProfileEvent(user2.getId()).setReportType(UserProfileEvent.DATA_TYPE_CARD_LINKER_RANK));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: SelectPairRankAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.o$a$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class c implements View.OnClickListener {
            final /* synthetic */ User b;

            c(User user) {
                this.b = user;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (this.b != null) {
                    a.this.getJ().a(this.b);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(User user) {
            com.bytedance.android.live.base.d.a b2 = com.bytedance.android.live.base.d.b.b();
            if (b2 != null && b2.a()) {
                Resources resources = an.getResources();
                if (resources == null) {
                    kotlin.jvm.internal.l.a();
                }
                au.a(resources.getString(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_ban_user_card_tip_follow, "string", "ttlive_anchor_ban_user_card_tip_follow")));
                return;
            }
            com.bytedance.android.livesdk.ak.a.a().a(new DoFollowEvent(user.getId(), true));
        }

        private final void b(User user) {
            ImageView imageView = this.e;
            if (imageView != null) {
                ImageModel imageModel = (ImageModel) ZeusTransformUtils.preCheckCast((Object) null, ImageModel.class, "com.byted.broadcast.lite");
                if (user.getUserHonor() != null) {
                    com.bytedance.android.live.base.model.user.m userHonor = user.getUserHonor();
                    kotlin.jvm.internal.l.b(userHonor, "userInfo.userHonor");
                    imageModel = userHonor.l();
                }
                if (imageModel != null && !CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(imageModel.getUrls(), Collection.class, "com.byted.broadcast.lite"))) {
                    com.bytedance.android.livesdk.chatroom.utils.l.a(this.e, imageModel, (z.a) ZeusTransformUtils.preCheckCast(new e(imageView), z.a.class, "com.byted.broadcast.lite"));
                    imageView.setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                }
            }
        }

        /* compiled from: SelectPairRankAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bH\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"com/bytedance/android/live/liveinteract/widget/widget/SelectPairRankAdapter$SelectPairRankItemViewHolder$bindHonor$1$1", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.o$a$e */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class e implements z.a {
            final /* synthetic */ ImageView a;

            public void a(ImageModel imageModel) {
            }

            public void a(ImageModel imageModel, Exception exc) {
            }

            e(ImageView imageView) {
                this.a = imageView;
            }

            public void a(ImageModel imageModel, int i, int i2, boolean z) {
                ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                kotlin.jvm.internal.l.b(layoutParams, "layoutParams");
                int a = an.a(30.0f);
                layoutParams.width = a;
                layoutParams.height = (i2 * a) / i;
                this.a.setLayoutParams(layoutParams);
            }
        }

        private final void c(User user) {
            ImageModel imageModel;
            if (user.getFansClub() == null) {
                a(8);
                return;
            }
            FansClubMember fansClub = user.getFansClub();
            kotlin.jvm.internal.l.b(fansClub, "userInfo.fansClub");
            FansClubData data = fansClub.getData();
            kotlin.jvm.internal.l.b(data, "userInfo.fansClub.data");
            if (FansClubData.isValid(data) && data.badge != null && data.badge.icons != null && (imageModel = (ImageModel) ZeusTransformUtils.preCheckCast(data.badge.icons.get(2), ImageModel.class, "com.byted.broadcast.lite")) != null && !CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(imageModel.getUrls(), Collection.class, "com.byted.broadcast.lite"))) {
                com.bytedance.android.livesdk.chatroom.utils.l.a(this.f, imageModel, (z.a) ZeusTransformUtils.preCheckCast(new d(data), z.a.class, "com.byted.broadcast.lite"));
                a(0);
            } else {
                a(8);
            }
        }

        /* compiled from: SelectPairRankAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"com/bytedance/android/live/liveinteract/widget/widget/SelectPairRankAdapter$SelectPairRankItemViewHolder$bindFansIcon$1", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.o$a$d */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class d implements z.a {
            final /* synthetic */ FansClubData b;

            public void a(ImageModel imageModel) {
                kotlin.jvm.internal.l.d(imageModel, "imageModel");
            }

            public void a(ImageModel imageModel, Exception exc) {
                kotlin.jvm.internal.l.d(imageModel, "imageModel");
                kotlin.jvm.internal.l.d(exc, "e");
            }

            d(FansClubData fansClubData) {
                this.b = fansClubData;
            }

            public void a(ImageModel imageModel, int i, int i2, boolean z) {
                kotlin.jvm.internal.l.d(imageModel, "imageModel");
                ImageView imageView = a.this.f;
                if (imageView != null) {
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    kotlin.jvm.internal.l.b(layoutParams, "layoutParams");
                    int a = an.a(16.0f);
                    layoutParams.height = a;
                    layoutParams.width = (i * a) / i2;
                    imageView.setLayoutParams(layoutParams);
                    UIUtils.updateLayout((View) ZeusTransformUtils.preCheckCast(a.this.g, View.class, "com.byted.broadcast.lite"), layoutParams.width, layoutParams.height);
                    UIUtils.setText(a.this.g, (CharSequence) ZeusTransformUtils.preCheckCast(this.b.clubName, CharSequence.class, "com.byted.broadcast.lite"));
                }
            }
        }

        private final void a(int i) {
            ImageView imageView = this.f;
            if (imageView != null) {
                imageView.setVisibility(i);
            }
            TextView textView = this.g;
            if (textView != null) {
                textView.setVisibility(i);
            }
        }
    }
}
