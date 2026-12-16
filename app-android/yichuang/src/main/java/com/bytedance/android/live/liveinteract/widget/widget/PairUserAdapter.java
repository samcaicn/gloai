package com.bytedance.android.live.liveinteract.widget.widget;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;

/* compiled from: PairUserAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002%&B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u001a\u001a\u00020\u0015H\u0016J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0015H\u0016J\u0018\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0015H\u0016J\u0014\u0010#\u001a\u00020\u001c2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120$R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PairUserAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "context", "Landroid/content/Context;", "callback", "Lcom/bytedance/android/live/liveinteract/widget/widget/PairUserAdapter$PairUserViewHolder$ViewHolderCallBack;", "(Landroid/content/Context;Lcom/bytedance/android/live/liveinteract/widget/widget/PairUserAdapter$PairUserViewHolder$ViewHolderCallBack;)V", "getCallback", "()Lcom/bytedance/android/live/liveinteract/widget/widget/PairUserAdapter$PairUserViewHolder$ViewHolderCallBack;", "setCallback", "(Lcom/bytedance/android/live/liveinteract/widget/widget/PairUserAdapter$PairUserViewHolder$ViewHolderCallBack;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "data", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/liveinteract/plantform/model/PairUser;", "Lkotlin/collections/ArrayList;", "mCoolStatus", "", "getMCoolStatus", "()I", "setMCoolStatus", "(I)V", "getItemCount", "onBindViewHolder", "", "viewHolder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setData", "", "Companion", "PairUserViewHolder", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.widget.widget.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PairUserAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final a a = new a(null);
    private final ArrayList<com.bytedance.android.live.liveinteract.plantform.model.h> b;
    private int c;
    private Context d;
    private b.a e;

    public PairUserAdapter(Context context, b.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        b.a aVar2 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(aVar2, "callback");
        this.d = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.e = aVar2;
        this.b = new ArrayList<>();
        this.c = 1;
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getD() {
        return this.d;
    }

    /* compiled from: PairUserAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PairUserAdapter$Companion;", "", "()V", "COOLING_STATUS_IN_COOLING", "", "COOLING_STATUS_NORMAL", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.l$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public final void a(int i) {
        this.c = i;
    }

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.l.d(parent, "parent");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.d), ZeusTransformUtils.mapRes(R.layout.ttlive_item_video_friend_pair_user, "layout", "ttlive_item_video_friend_pair_user"), parent, false, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(inflate, "LayoutInflater.from(cont…pair_user, parent, false)");
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(new b(inflate, this.e), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int position) {
        kotlin.jvm.internal.l.d(viewHolder, "viewHolder");
        if (ZeusTransformUtils.instanceOf(viewHolder, b.class)) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(viewHolder, b.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.liveinteract.plantform.model.h hVar = this.b.get(position);
            kotlin.jvm.internal.l.b(hVar, "data[position]");
            bVar.a((com.bytedance.android.live.liveinteract.plantform.model.h) ZeusTransformUtils.preCheckCast(hVar, com.bytedance.android.live.liveinteract.plantform.model.h.class, "com.byted.broadcast.lite"), this.c);
        }
    }

    public int getItemCount() {
        return this.b.size();
    }

    public final void a(List<? extends com.bytedance.android.live.liveinteract.plantform.model.h> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(list2, "data");
        this.b.clear();
        this.b.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: PairUserAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0012B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PairUserAdapter$PairUserViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "callback", "Lcom/bytedance/android/live/liveinteract/widget/widget/PairUserAdapter$PairUserViewHolder$ViewHolderCallBack;", "(Landroid/view/View;Lcom/bytedance/android/live/liveinteract/widget/widget/PairUserAdapter$PairUserViewHolder$ViewHolderCallBack;)V", "getCallback", "()Lcom/bytedance/android/live/liveinteract/widget/widget/PairUserAdapter$PairUserViewHolder$ViewHolderCallBack;", "setCallback", "(Lcom/bytedance/android/live/liveinteract/widget/widget/PairUserAdapter$PairUserViewHolder$ViewHolderCallBack;)V", "bind", "", "pairUser", "Lcom/bytedance/android/live/liveinteract/plantform/model/PairUser;", "coolStatus", "", "updateCoolStatus", "ViewHolderCallBack", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.l$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends RecyclerView.ViewHolder {
        private a a;

        /* compiled from: PairUserAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PairUserAdapter$PairUserViewHolder$ViewHolderCallBack;", "", "onClickChangePair", "", "pairUser", "Lcom/bytedance/android/live/liveinteract/plantform/model/PairUser;", "onClickPair", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.l$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public interface a {
            void a(com.bytedance.android.live.liveinteract.plantform.model.h hVar);

            void b(com.bytedance.android.live.liveinteract.plantform.model.h hVar);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view, a aVar) {
            super(view);
            a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(view, "itemView");
            kotlin.jvm.internal.l.d(aVar2, "callback");
            this.a = aVar2;
        }

        /* renamed from: a, reason: from getter */
        public final a getA() {
            return this.a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: PairUserAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.l$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class ViewOnClickListenerC0008b implements View.OnClickListener {
            final /* synthetic */ com.bytedance.android.live.liveinteract.plantform.model.h b;

            ViewOnClickListenerC0008b(com.bytedance.android.live.liveinteract.plantform.model.h hVar) {
                this.b = hVar;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.this.getA().b(this.b);
            }
        }

        public final void a(com.bytedance.android.live.liveinteract.plantform.model.h hVar, int i) {
            User a2;
            User a3;
            kotlin.jvm.internal.l.d(hVar, "pairUser");
            View view = this.itemView;
            kotlin.jvm.internal.l.b(view, "itemView");
            ((TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_change_pair, "id", "tv_change_pair")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new ViewOnClickListenerC0008b(hVar), View.OnClickListener.class, "com.byted.broadcast.lite"));
            View view2 = this.itemView;
            kotlin.jvm.internal.l.b(view2, "itemView");
            ((TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.tv_pair, "id", "tv_pair")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(hVar), View.OnClickListener.class, "com.byted.broadcast.lite"));
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = hVar.a;
            if (dVar != null && (a3 = dVar.a()) != null) {
                View view3 = this.itemView;
                kotlin.jvm.internal.l.b(view3, "itemView");
                com.bytedance.android.livesdk.chatroom.utils.l.b((VHeadView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.guest_head_view, "id", "guest_head_view")), VHeadView.class, "com.byted.broadcast.lite"), a3.getAvatarMedium());
                View view4 = this.itemView;
                kotlin.jvm.internal.l.b(view4, "itemView");
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nick_name, "id", "tv_nick_name")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView, "itemView.tv_nick_name");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(a3.getNickName(), CharSequence.class, "com.byted.broadcast.lite"));
            }
            com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = hVar.b;
            if ((dVar2 != null ? dVar2.a() : null) == null) {
                View view5 = this.itemView;
                kotlin.jvm.internal.l.b(view5, "itemView");
                ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.iv_pair_icon, "id", "iv_pair_icon")), ImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(imageView, "itemView.iv_pair_icon");
                imageView.setVisibility(8);
                View view6 = this.itemView;
                kotlin.jvm.internal.l.b(view6, "itemView");
                ((VHeadView) ZeusTransformUtils.preCheckCast(view6.findViewById(ZeusTransformUtils.mapRes(R.id.investor_head_view, "id", "investor_head_view")), VHeadView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
                View view7 = this.itemView;
                kotlin.jvm.internal.l.b(view7, "itemView");
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view7.findViewById(ZeusTransformUtils.mapRes(R.id.tv_investor_name, "id", "tv_investor_name")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView2, "itemView.tv_investor_name");
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_video_friend_no_investor, "string", "ttlive_video_friend_no_investor")), CharSequence.class, "com.byted.broadcast.lite"));
                View view8 = this.itemView;
                kotlin.jvm.internal.l.b(view8, "itemView");
                ((TextView) ZeusTransformUtils.preCheckCast(view8.findViewById(ZeusTransformUtils.mapRes(R.id.tv_investor_name, "id", "tv_investor_name")), TextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor("#57161823"));
                i = 2;
            } else {
                com.bytedance.android.live.liveinteract.plantform.model.d dVar3 = hVar.b;
                if (dVar3 != null && (a2 = dVar3.a()) != null) {
                    View view9 = this.itemView;
                    kotlin.jvm.internal.l.b(view9, "itemView");
                    ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(view9.findViewById(ZeusTransformUtils.mapRes(R.id.iv_pair_icon, "id", "iv_pair_icon")), ImageView.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(imageView2, "itemView.iv_pair_icon");
                    imageView2.setVisibility(0);
                    View view10 = this.itemView;
                    kotlin.jvm.internal.l.b(view10, "itemView");
                    com.bytedance.android.livesdk.chatroom.utils.l.b((VHeadView) ZeusTransformUtils.preCheckCast(view10.findViewById(ZeusTransformUtils.mapRes(R.id.investor_head_view, "id", "investor_head_view")), VHeadView.class, "com.byted.broadcast.lite"), a2.getAvatarMedium());
                    View view11 = this.itemView;
                    kotlin.jvm.internal.l.b(view11, "itemView");
                    TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(view11.findViewById(ZeusTransformUtils.mapRes(R.id.tv_investor_name, "id", "tv_investor_name")), TextView.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(textView3, "itemView.tv_investor_name");
                    textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2.getNickName(), CharSequence.class, "com.byted.broadcast.lite"));
                    View view12 = this.itemView;
                    kotlin.jvm.internal.l.b(view12, "itemView");
                    ((TextView) ZeusTransformUtils.preCheckCast(view12.findViewById(ZeusTransformUtils.mapRes(R.id.tv_investor_name, "id", "tv_investor_name")), TextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor("#B3161823"));
                }
            }
            a(i);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: PairUserAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.l$b$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class c implements View.OnClickListener {
            final /* synthetic */ com.bytedance.android.live.liveinteract.plantform.model.h b;

            c(com.bytedance.android.live.liveinteract.plantform.model.h hVar) {
                this.b = hVar;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.this.getA().a(this.b);
            }
        }

        private final void a(int i) {
            if (i == 2) {
                View view = this.itemView;
                kotlin.jvm.internal.l.b(view, "itemView");
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_change_pair, "id", "tv_change_pair")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView, "itemView.tv_change_pair");
                textView.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_video_friend_change_pair_cooling, "drawable", "ttlive_bg_video_friend_change_pair_cooling")));
                View view2 = this.itemView;
                kotlin.jvm.internal.l.b(view2, "itemView");
                ((TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.tv_change_pair, "id", "tv_change_pair")), TextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor("#4D000000"));
                View view3 = this.itemView;
                kotlin.jvm.internal.l.b(view3, "itemView");
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.tv_change_pair, "id", "tv_change_pair")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView2, "itemView.tv_change_pair");
                textView2.setClickable(false);
                View view4 = this.itemView;
                kotlin.jvm.internal.l.b(view4, "itemView");
                TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.tv_pair, "id", "tv_pair")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView3, "itemView.tv_pair");
                textView3.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_video_friend_pair_cooling, "drawable", "ttlive_bg_video_friend_pair_cooling")));
                View view5 = this.itemView;
                kotlin.jvm.internal.l.b(view5, "itemView");
                ((TextView) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.tv_pair, "id", "tv_pair")), TextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor("#7AFFFFFF"));
                View view6 = this.itemView;
                kotlin.jvm.internal.l.b(view6, "itemView");
                TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(view6.findViewById(ZeusTransformUtils.mapRes(R.id.tv_pair, "id", "tv_pair")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView4, "itemView.tv_pair");
                textView4.setClickable(false);
                return;
            }
            View view7 = this.itemView;
            kotlin.jvm.internal.l.b(view7, "itemView");
            TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(view7.findViewById(ZeusTransformUtils.mapRes(R.id.tv_change_pair, "id", "tv_change_pair")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView5, "itemView.tv_change_pair");
            textView5.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_video_friend_change_pair, "drawable", "ttlive_bg_video_friend_change_pair")));
            View view8 = this.itemView;
            kotlin.jvm.internal.l.b(view8, "itemView");
            ((TextView) ZeusTransformUtils.preCheckCast(view8.findViewById(ZeusTransformUtils.mapRes(R.id.tv_change_pair, "id", "tv_change_pair")), TextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor("#E6000000"));
            View view9 = this.itemView;
            kotlin.jvm.internal.l.b(view9, "itemView");
            TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(view9.findViewById(ZeusTransformUtils.mapRes(R.id.tv_change_pair, "id", "tv_change_pair")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView6, "itemView.tv_change_pair");
            textView6.setClickable(true);
            View view10 = this.itemView;
            kotlin.jvm.internal.l.b(view10, "itemView");
            TextView textView7 = (TextView) ZeusTransformUtils.preCheckCast(view10.findViewById(ZeusTransformUtils.mapRes(R.id.tv_pair, "id", "tv_pair")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView7, "itemView.tv_pair");
            textView7.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_video_friend_pair, "drawable", "ttlive_bg_video_friend_pair")));
            View view11 = this.itemView;
            kotlin.jvm.internal.l.b(view11, "itemView");
            ((TextView) ZeusTransformUtils.preCheckCast(view11.findViewById(ZeusTransformUtils.mapRes(R.id.tv_pair, "id", "tv_pair")), TextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor("#FFFFFF"));
            View view12 = this.itemView;
            kotlin.jvm.internal.l.b(view12, "itemView");
            TextView textView8 = (TextView) ZeusTransformUtils.preCheckCast(view12.findViewById(ZeusTransformUtils.mapRes(R.id.tv_pair, "id", "tv_pair")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView8, "itemView.tv_pair");
            textView8.setClickable(true);
        }
    }
}
