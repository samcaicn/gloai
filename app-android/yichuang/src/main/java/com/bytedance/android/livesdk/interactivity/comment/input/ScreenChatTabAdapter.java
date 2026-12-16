package com.bytedance.android.livesdk.interactivity.comment.input;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.profit.privilege.model.ScreenChatTabList;
import com.bytedance.android.live.profit.privilege.model.ScreenChatTabResponse;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.collections.s;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: ScreenChatTabAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004$%&'B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0011\u001a\u00020\tH\u0016J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0016J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\tJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\tJ\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0018\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\tH\u0017J\u0018\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\tH\u0016J\u000e\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020#R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/input/ScreenChatTabAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemSelectedListener", "Lcom/bytedance/android/livesdk/interactivity/comment/input/ScreenChatTabAdapter$OnItemSelectedListener;", "isPortrait", "", "(Lcom/bytedance/android/livesdk/interactivity/comment/input/ScreenChatTabAdapter$OnItemSelectedListener;Z)V", "curSelectedItem", "", "itemSize", "getItemSize", "()I", "tabItems", "", "Lcom/bytedance/android/live/profit/privilege/model/ScreenChatTabResponse$TabItem;", "tabWidth", "getItemCount", "getItemViewType", "position", "getTabByPosition", "initPosition", "", "logTabClick", "tabItem", "results", "", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setTabItems", "tabList", "Lcom/bytedance/android/live/profit/privilege/model/ScreenChatTabList;", "Companion", "OnItemSelectedListener", "SeparatorHolder", "TabHolder", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.interactivity.comment.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ScreenChatTabAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final a a = new a(null);
    private List<ScreenChatTabResponse.TabItem> b;
    private int c;
    private int d;
    private final b e;
    private final boolean f;

    /* compiled from: ScreenChatTabAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/input/ScreenChatTabAdapter$OnItemSelectedListener;", "", "curTabItem", "", "tabItem", "Lcom/bytedance/android/live/profit/privilege/model/ScreenChatTabResponse$TabItem;", "position", "", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.a.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {
        void curTabItem(ScreenChatTabResponse.TabItem tabItem, int position);
    }

    public ScreenChatTabAdapter(b bVar, boolean z) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "onItemSelectedListener");
        this.e = bVar2;
        this.f = z;
        this.b = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    }

    /* compiled from: ScreenChatTabAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/input/ScreenChatTabAdapter$Companion;", "", "()V", "TAB_GREY_ALPHA", "", "TAB_MARGIN", "TAB_PADDING", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    private final int a() {
        return this.b.size();
    }

    public final void a(ScreenChatTabList screenChatTabList) {
        l.d(screenChatTabList, "tabList");
        this.b.clear();
        this.b.addAll((Collection) ZeusTransformUtils.preCheckCast(screenChatTabList.b(), Collection.class, "com.byted.broadcast.lite"));
        if (this.f && a() == 3) {
            this.d = ((an.b() - (an.a(16.0f) * 2)) - (an.a(8.0f) * 2)) / 3;
        }
    }

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        l.d(parent, "parent");
        if (viewType == 20) {
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(parent.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_screen_chat_tab_item_separator, "layout", "ttlive_screen_chat_tab_item_separator"), parent, false, "com.byted.broadcast.lite");
            l.b(inflate, "itemView");
            return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(new c(inflate), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
        }
        View inflate2 = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(parent.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_screen_chat_tab_item_privilege, "layout", "ttlive_screen_chat_tab_item_privilege"), parent, false, "com.byted.broadcast.lite");
        l.b(inflate2, "itemView");
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(new d(inflate2), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public int getItemCount() {
        return a();
    }

    public int getItemViewType(int position) {
        return ((ScreenChatTabResponse.TabItem) ZeusTransformUtils.preCheckCast(this.b.get(position), ScreenChatTabResponse.TabItem.class, "com.byted.broadcast.lite")).style;
    }

    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        l.d(holder, "holder");
        ScreenChatTabResponse.TabItem tabItem = (ScreenChatTabResponse.TabItem) ZeusTransformUtils.preCheckCast(s.c(this.b, position), ScreenChatTabResponse.TabItem.class, "com.byted.broadcast.lite");
        if (tabItem == null || !ZeusTransformUtils.instanceOf(holder, d.class)) {
            return;
        }
        if (this.d > 0) {
            ((d) ZeusTransformUtils.preCheckCast(holder, d.class, "com.byted.broadcast.lite")).getA().getLayoutParams().width = this.d;
        }
        if (position == this.c && ((ScreenChatTabResponse.TabItem) ZeusTransformUtils.preCheckCast(this.b.get(position), ScreenChatTabResponse.TabItem.class, "com.byted.broadcast.lite")).status == 0) {
            ((d) ZeusTransformUtils.preCheckCast(holder, d.class, "com.byted.broadcast.lite")).getA().setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_screen_chat_img_selected, "drawable", "ttlive_bg_screen_chat_img_selected"));
        } else {
            ((d) ZeusTransformUtils.preCheckCast(holder, d.class, "com.byted.broadcast.lite")).getA().setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_screen_tab, "drawable", "ttlive_bg_screen_tab"));
        }
        if (this.f) {
            com.bytedance.android.livesdk.chatroom.utils.l.a(((d) ZeusTransformUtils.preCheckCast(holder, d.class, "com.byted.broadcast.lite")).getA(), tabItem.img);
        } else {
            com.bytedance.android.livesdk.chatroom.utils.l.a(((d) ZeusTransformUtils.preCheckCast(holder, d.class, "com.byted.broadcast.lite")).getA(), tabItem.landscapeImg);
        }
        int i = tabItem.status;
        if (i == 0) {
            ((d) ZeusTransformUtils.preCheckCast(holder, d.class, "com.byted.broadcast.lite")).getB().setVisibility(8);
        } else if (i == 1) {
            ((d) ZeusTransformUtils.preCheckCast(holder, d.class, "com.byted.broadcast.lite")).getB().setVisibility(0);
        } else if (i == 2) {
            ((d) ZeusTransformUtils.preCheckCast(holder, d.class, "com.byted.broadcast.lite")).getB().setVisibility(8);
            ((d) ZeusTransformUtils.preCheckCast(holder, d.class, "com.byted.broadcast.lite")).getA().setImageAlpha(128);
        }
        holder.itemView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(tabItem, holder, position), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: ScreenChatTabAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.a.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements View.OnClickListener {
        final /* synthetic */ ScreenChatTabResponse.TabItem b;
        final /* synthetic */ RecyclerView.ViewHolder c;
        final /* synthetic */ int d;

        e(ScreenChatTabResponse.TabItem tabItem, RecyclerView.ViewHolder viewHolder, int i) {
            this.b = tabItem;
            this.c = viewHolder;
            this.d = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (this.b.status != 0) {
                au.a(this.b.toast);
                ScreenChatTabAdapter.this.a(this.b, "fail");
            } else {
                ScreenChatTabAdapter.this.c = ((d) ZeusTransformUtils.preCheckCast(this.c, d.class, "com.byted.broadcast.lite")).getAdapterPosition();
                ScreenChatTabAdapter.this.e.curTabItem(this.b, this.d);
                ScreenChatTabAdapter.this.a(this.b, "success");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ScreenChatTabResponse.TabItem tabItem, String str) {
        com.bytedance.android.live.base.model.user.a.b userHonor;
        f user;
        IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
        Integer num = null;
        h a2 = (iUserService == null || (user = iUserService.user()) == null) ? null : user.a();
        n[] nVarArr = new n[6];
        nVarArr[0] = t.a("user_id", String.valueOf(a2 != null ? a2.getId() : null));
        if (a2 != null && (userHonor = a2.getUserHonor()) != null) {
            num = Integer.valueOf(userHonor.f());
        }
        nVarArr[1] = t.a("privilege_level", String.valueOf(num));
        nVarArr[2] = t.a("screen_layout", this.f ? "portrait" : "landscape");
        nVarArr[3] = t.a("click_results", str);
        nVarArr[4] = t.a("danmu_level", String.valueOf(tabItem.style));
        nVarArr[5] = t.a("results_reason", tabItem.toast);
        com.bytedance.android.livesdk.u.h.a().a("livesdk_danmu_tab_click", ak.b(nVarArr), new Object[]{Room.class, com.bytedance.android.livesdk.u.c.s.class});
    }

    /* compiled from: ScreenChatTabAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/input/ScreenChatTabAdapter$TabHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "lockImg", "Landroid/widget/ImageView;", "getLockImg", "()Landroid/widget/ImageView;", "tabImg", "getTabImg", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.a.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends RecyclerView.ViewHolder {
        private final ImageView a;
        private final ImageView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(view);
            l.d(view, "itemView");
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.screen_tab_img, "id", "screen_tab_img"));
            l.b(findViewById, "itemView.findViewById(R.id.screen_tab_img)");
            this.a = (ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite");
            View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.screen_tab_lock, "id", "screen_tab_lock"));
            l.b(findViewById2, "itemView.findViewById(R.id.screen_tab_lock)");
            this.b = (ImageView) ZeusTransformUtils.preCheckCast(findViewById2, ImageView.class, "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: from getter */
        public final ImageView getA() {
            return this.a;
        }

        /* renamed from: b, reason: from getter */
        public final ImageView getB() {
            return this.b;
        }
    }

    /* compiled from: ScreenChatTabAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/input/ScreenChatTabAdapter$SeparatorHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "separator", "getSeparator", "()Landroid/view/View;", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.a.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends RecyclerView.ViewHolder {
        private final View a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(View view) {
            super(view);
            l.d(view, "itemView");
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.screen_tab_separator, "id", "screen_tab_separator"));
            l.b(findViewById, "itemView.findViewById(R.id.screen_tab_separator)");
            this.a = findViewById;
        }
    }

    public final void a(int i) {
        if (i < 0) {
            i = 0;
        }
        this.c = i;
    }

    public final ScreenChatTabResponse.TabItem b(int i) {
        if (a() < 1 || i >= a() || i < 0) {
            return null;
        }
        return (ScreenChatTabResponse.TabItem) ZeusTransformUtils.preCheckCast(this.b.get(i), ScreenChatTabResponse.TabItem.class, "com.byted.broadcast.lite");
    }
}
