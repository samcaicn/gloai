package com.bytedance.android.livesdk.rank.adapter;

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
import com.bytedance.android.live.base.model.user.m;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.rank.model.e;
import com.bytedance.android.livesdkapi.eventbus.DoFollowEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: LinkerRankAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0019\u001a\u001bB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0014\u0010\r\u001a\u00020\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J\u0018\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0011H\u0016J\u0018\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u0011H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/rank/adapter/LinkerRankAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "setContext", "data", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "addAll", "", "", "getItemCount", "", "getItemViewType", "position", "onBindViewHolder", "p0", "p1", "onCreateViewHolder", "Landroid/view/ViewGroup;", "Companion", "LinkerRankItemViewHolder", "LinkerRankTitleViewHolder", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.rank.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LinkerRankAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final a a = new a(null);
    private final ArrayList<Object> b;
    private Context c;

    public int getItemViewType(int position) {
        return position == 0 ? 0 : 1;
    }

    public LinkerRankAdapter(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        this.c = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = new ArrayList<>();
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getC() {
        return this.c;
    }

    /* compiled from: LinkerRankAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/rank/adapter/LinkerRankAdapter$Companion;", "", "()V", "TYPE_HEADER", "", "TYPE_NORMAL", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int p1) {
        l.d(p0, "p0");
        if (p1 == 0) {
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.c), ZeusTransformUtils.mapRes(R.layout.ttlive_linker_rank_title_view, "layout", "ttlive_linker_rank_title_view"), p0, false, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(inflate, "LayoutInflater.from(cont…nk_title_view, p0, false)");
            return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(new c(inflate), RecyclerView.ViewHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        View inflate2 = ZeusTransformUtils.inflate(LayoutInflater.from(this.c), ZeusTransformUtils.mapRes(R.layout.ttlive_item_linker_rank, "layout", "ttlive_item_linker_rank"), p0, false, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(inflate2, "LayoutInflater.from(cont…m_linker_rank, p0, false)");
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(new b(inflate2), RecyclerView.ViewHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void onBindViewHolder(RecyclerView.ViewHolder p0, int p1) {
        l.d(p0, "p0");
        int size = this.b.size();
        if (p1 >= 0 && size >= p1) {
            if (ZeusTransformUtils.instanceOf(p0, c.class) && ZeusTransformUtils.instanceOf(this.b.get(0), String.class)) {
                c cVar = (c) ZeusTransformUtils.preCheckCast(p0, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Resources resources = ZeusTransformUtils.getResources(this.c, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String string = resources != null ? resources.getString(ZeusTransformUtils.mapRes(R.string.ttlive_user_rank_title_top100, "string", "ttlive_user_rank_title_top100")) : null;
                Object obj = this.b.get(0);
                if (obj == null) {
                    throw new u("null cannot be cast to non-null type kotlin.String");
                }
                cVar.a(string, (String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            if (ZeusTransformUtils.instanceOf(p0, b.class) && ZeusTransformUtils.instanceOf(this.b.get(p1), e.a.class)) {
                b bVar = (b) ZeusTransformUtils.preCheckCast(p0, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Object obj2 = this.b.get(p1);
                if (obj2 == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.rank.model.LinkerRankListResponse.Rank");
                }
                bVar.a((e.a) ZeusTransformUtils.preCheckCast(obj2, e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    public int getItemCount() {
        return this.b.size();
    }

    public final void a(Collection<? extends Object> collection) {
        Collection<? extends Object> collection2 = (Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(collection2, "data");
        this.b.clear();
        this.b.addAll(collection2);
    }

    /* compiled from: LinkerRankAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0011\u001a\u00020\u00122\n\u0010\u0013\u001a\u00060\u0014R\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0018H\u0002J\u0010\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/livesdk/rank/adapter/LinkerRankAdapter$LinkerRankItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "fansGroupName", "Landroid/widget/TextView;", "fansIcon", "Landroid/widget/ImageView;", "honor", "rankNum", "ticketCount", "userAvatar", "userAvatarBorder", "Lcom/bytedance/android/live/core/widget/HSImageView;", "userFollow", "userName", "bind", "", "item", "Lcom/bytedance/android/livesdk/rank/model/LinkerRankListResponse$Rank;", "Lcom/bytedance/android/livesdk/rank/model/LinkerRankListResponse;", "bindFansIcon", "userInfo", "Lcom/bytedance/android/live/base/model/user/User;", "bindHonor", "follow", "user", "setFansViewVisibility", "visibility", "", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends RecyclerView.ViewHolder {
        private TextView a;
        private ImageView b;
        private ImageView c;
        private TextView d;
        private ImageView e;
        private ImageView f;
        private TextView g;
        private TextView h;
        private HSImageView i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            l.d(view, "itemView");
            this.a = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.rank_num, "id", "rank_num")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.user_avatar, "id", "user_avatar")), ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.c = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.user_follow, "id", "user_follow")), ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.d = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.user_name, "id", "user_name")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.e = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.honor, "id", "honor")), ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.f = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.fans_icon, "id", "fans_icon")), ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.g = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.fans_group_name, "id", "fans_group_name")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.h = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.ticket_count, "id", "ticket_count")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.i = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_avatar_border, "id", "iv_avatar_border")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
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
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.rank.adapter.LinkerRankAdapter.b.a(com.bytedance.android.livesdk.rank.model.e$a):void");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LinkerRankAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/livesdk/rank/adapter/LinkerRankAdapter$LinkerRankItemViewHolder$bind$3$1"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.livesdk.rank.a.a$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class a implements View.OnClickListener {
            final /* synthetic */ User b;
            final /* synthetic */ boolean c;

            a(User user, boolean z) {
                this.b = user;
                this.c = z;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (this.c) {
                    User user = this.b;
                    if (user != null) {
                        b.this.a(user);
                        return;
                    }
                    return;
                }
                User user2 = this.b;
                if (user2 != null) {
                    com.bytedance.android.livesdk.ak.a.a().a(new UserProfileEvent(user2.getId()).setReportType("data_type_card_linker_rank"));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LinkerRankAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.livesdk.rank.a.a$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class ViewOnClickListenerC0007b implements View.OnClickListener {
            final /* synthetic */ User a;

            ViewOnClickListenerC0007b(User user) {
                this.a = user;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                User user = this.a;
                if (user != null) {
                    com.bytedance.android.livesdk.ak.a.a().a(new UserProfileEvent(user.getId()).setReportType("data_type_card_linker_rank"));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(User user) {
            com.bytedance.android.live.base.d.a b = com.bytedance.android.live.base.d.b.b();
            if (b != null && b.a()) {
                Resources resources = an.getResources();
                if (resources == null) {
                    l.a();
                }
                au.a(resources.getString(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_ban_user_card_tip_follow, "string", "ttlive_anchor_ban_user_card_tip_follow")));
                return;
            }
            if (((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().d() && user.getFollowInfo() != null && user.getSecret() == 1) {
                Resources resources2 = an.getResources();
                if (resources2 == null) {
                    l.a();
                }
                au.a(resources2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_follow_secret_account_toast_text, "string", "ttlive_follow_secret_account_toast_text")));
                return;
            }
            com.bytedance.android.livesdk.ak.a.a().a(new DoFollowEvent(user.getId(), true));
        }

        private final void b(User user) {
            ImageView imageView = this.e;
            if (imageView != null) {
                ImageModel imageModel = (ImageModel) ZeusTransformUtils.preCheckCast((Object) null, ImageModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (user.getUserHonor() != null) {
                    m userHonor = user.getUserHonor();
                    l.b(userHonor, "userInfo.userHonor");
                    imageModel = userHonor.e();
                }
                if (imageModel != null && !CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(imageModel.getUrls(), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    com.bytedance.android.livesdk.chatroom.n.l.a(this.e, imageModel, (z.a) ZeusTransformUtils.preCheckCast(new d(imageView), z.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    imageView.setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                }
            }
        }

        /* compiled from: LinkerRankAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bH\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"com/bytedance/android/livesdk/rank/adapter/LinkerRankAdapter$LinkerRankItemViewHolder$bindHonor$1$1", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.livesdk.rank.a.a$b$d */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class d implements z.a {
            final /* synthetic */ ImageView a;

            public void a(ImageModel imageModel) {
            }

            public void a(ImageModel imageModel, Exception exc) {
            }

            d(ImageView imageView) {
                this.a = imageView;
            }

            public void a(ImageModel imageModel, int i, int i2, boolean z) {
                ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                l.b(layoutParams, "layoutParams");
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
            l.b(fansClub, "userInfo.fansClub");
            FansClubData data = fansClub.getData();
            l.b(data, "userInfo.fansClub.data");
            if (FansClubData.isValid(data) && data.badge != null && data.badge.icons != null && (imageModel = (ImageModel) ZeusTransformUtils.preCheckCast(data.badge.icons.get(2), ImageModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && !CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(imageModel.getUrls(), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                com.bytedance.android.livesdk.chatroom.n.l.a(this.f, imageModel, (z.a) ZeusTransformUtils.preCheckCast(new c(data), z.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                a(0);
            } else {
                a(8);
            }
        }

        /* compiled from: LinkerRankAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"com/bytedance/android/livesdk/rank/adapter/LinkerRankAdapter$LinkerRankItemViewHolder$bindFansIcon$1", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.livesdk.rank.a.a$b$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class c implements z.a {
            final /* synthetic */ FansClubData b;

            public void a(ImageModel imageModel) {
                l.d(imageModel, "imageModel");
            }

            public void a(ImageModel imageModel, Exception exc) {
                l.d(imageModel, "imageModel");
                l.d(exc, "e");
            }

            c(FansClubData fansClubData) {
                this.b = fansClubData;
            }

            public void a(ImageModel imageModel, int i, int i2, boolean z) {
                l.d(imageModel, "imageModel");
                ImageView imageView = b.this.f;
                if (imageView != null) {
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    l.b(layoutParams, "layoutParams");
                    int a = an.a(16.0f);
                    layoutParams.height = a;
                    layoutParams.width = (i * a) / i2;
                    imageView.setLayoutParams(layoutParams);
                    UIUtils.updateLayout((View) ZeusTransformUtils.preCheckCast(b.this.g, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), layoutParams.width, layoutParams.height);
                    UIUtils.setText(b.this.g, (CharSequence) ZeusTransformUtils.preCheckCast(this.b.clubName, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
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

    /* compiled from: LinkerRankAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/rank/adapter/LinkerRankAdapter$LinkerRankTitleViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "bind", "", "leftTitle", "", "rightTitle", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.a.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(View view) {
            super(view);
            l.d(view, "itemView");
        }

        public final void a(String str, String str2) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(this.itemView.findViewById(ZeusTransformUtils.mapRes(R.id.left_title, "id", "left_title")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (textView != null) {
                textView.setText((CharSequence) (str != null ? ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : ZeusTransformUtils.preCheckCast("", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            }
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(this.itemView.findViewById(ZeusTransformUtils.mapRes(R.id.right_title, "id", "right_title")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (textView2 != null) {
                textView2.setText((CharSequence) (str2 != null ? ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : ZeusTransformUtils.preCheckCast("", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            }
        }
    }
}
