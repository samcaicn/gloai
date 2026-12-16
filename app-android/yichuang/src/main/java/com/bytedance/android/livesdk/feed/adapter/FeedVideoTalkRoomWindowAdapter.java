package com.bytedance.android.livesdk.feed.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.aj;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: FeedVideoTalkRoomWindowAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0017\u0018\u0019B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\rH\u0016J\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\rH\u0016R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/feed/adapter/FeedVideoTalkRoomWindowAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "()V", "guestList", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "Lkotlin/collections/ArrayList;", "getGuestList", "()Ljava/util/ArrayList;", "setGuestList", "(Ljava/util/ArrayList;)V", "getItemCount", "", "getItemViewType", "position", "onBindViewHolder", "", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "BaseAudioGuestViewHolder", "Companion", "EmptyStubViewHolder", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FeedVideoTalkRoomWindowAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final b a = new b(null);
    private ArrayList<d> b = new ArrayList<>(6);

    public FeedVideoTalkRoomWindowAdapter() {
        for (int i = 0; i <= 5; i++) {
            this.b.add(new d());
        }
    }

    public final void a(ArrayList<d> arrayList) {
        l.d(arrayList, "<set-?>");
        this.b = arrayList;
    }

    /* compiled from: FeedVideoTalkRoomWindowAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/feed/adapter/FeedVideoTalkRoomWindowAdapter$Companion;", "", "()V", "VIEW_TYPE_EMPTY", "", "VIEW_TYPE_GUEST", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.a.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(g gVar) {
            this();
        }
    }

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        l.d(parent, "parent");
        if (viewType == 0) {
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(parent.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_video_talkroom_empty, "layout", "ttlive_item_feed_video_talkroom_empty"), parent, false, "com.byted.broadcast.lite");
            l.b(inflate, "LayoutInflater.from(pare…oom_empty, parent, false)");
            return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(new c(this, inflate), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
        }
        View inflate2 = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(parent.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_video_talkroom_guest, "layout", "ttlive_item_feed_video_talkroom_guest"), parent, false, "com.byted.broadcast.lite");
        l.b(inflate2, "LayoutInflater.from(pare…oom_guest, parent, false)");
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(new a(this, inflate2), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public int getItemViewType(int position) {
        d dVar = this.b.get(position);
        l.b(dVar, "guestList[position]");
        String d = ((d) ZeusTransformUtils.preCheckCast(dVar, d.class, "com.byted.broadcast.lite")).d();
        return (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(d, CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(d, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(IHostAction.IBeautyValueChangeService.GENDER_MALE, CharSequence.class, "com.byted.broadcast.lite"))) ? 0 : 1;
    }

    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        l.d(holder, "holder");
        if (ZeusTransformUtils.instanceOf(holder, c.class)) {
            ((c) ZeusTransformUtils.preCheckCast(holder, c.class, "com.byted.broadcast.lite")).a(position);
        } else if (ZeusTransformUtils.instanceOf(holder, a.class)) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(holder, a.class, "com.byted.broadcast.lite");
            d dVar = this.b.get(position);
            l.b(dVar, "guestList[position]");
            aVar.a((d) ZeusTransformUtils.preCheckCast(dVar, d.class, "com.byted.broadcast.lite"), position);
        }
    }

    public int getItemCount() {
        return this.b.size();
    }

    /* compiled from: FeedVideoTalkRoomWindowAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/feed/adapter/FeedVideoTalkRoomWindowAdapter$BaseAudioGuestViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/bytedance/android/livesdk/feed/adapter/FeedVideoTalkRoomWindowAdapter;Landroid/view/View;)V", "mGuestAvatar", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mGuestBg", "mGuestInfo", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "getMGuestInfo", "()Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "setMGuestInfo", "(Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;)V", "mGuestName", "Landroid/widget/TextView;", "mSilenceBg", "mSilenceIcon", "bind", "", "guestInfo", "position", "", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final class a extends RecyclerView.ViewHolder {
        final /* synthetic */ FeedVideoTalkRoomWindowAdapter a;
        private final HSImageView b;
        private final HSImageView c;
        private final TextView d;
        private final View e;
        private final View f;
        private d g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FeedVideoTalkRoomWindowAdapter feedVideoTalkRoomWindowAdapter, View view) {
            super(view);
            l.d(view, "itemView");
            this.a = feedVideoTalkRoomWindowAdapter;
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.guest_avatar, "id", "guest_avatar"));
            l.b(findViewById, "itemView.findViewById(R.id.guest_avatar)");
            this.b = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById, HSImageView.class, "com.byted.broadcast.lite");
            View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.guest_bg, "id", "guest_bg"));
            l.b(findViewById2, "itemView.findViewById(R.id.guest_bg)");
            this.c = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById2, HSImageView.class, "com.byted.broadcast.lite");
            View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.guest_name, "id", "guest_name"));
            l.b(findViewById3, "itemView.findViewById(R.id.guest_name)");
            this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
            View findViewById4 = view.findViewById(ZeusTransformUtils.mapRes(R.id.guest_silence_bg, "id", "guest_silence_bg"));
            l.b(findViewById4, "itemView.findViewById(R.id.guest_silence_bg)");
            this.e = findViewById4;
            View findViewById5 = view.findViewById(ZeusTransformUtils.mapRes(R.id.guest_silence_icon, "id", "guest_silence_icon"));
            l.b(findViewById5, "itemView.findViewById(R.id.guest_silence_icon)");
            this.f = findViewById5;
        }

        public final void a(d dVar, int i) {
            l.d(dVar, "guestInfo");
            this.g = dVar;
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(this.b, ImageView.class, "com.byted.broadcast.lite");
            User a = dVar.a();
            l.b(a, "guestInfo.user");
            com.bytedance.android.livesdk.chatroom.utils.l.b(imageView, a.getAvatarMedium());
            TextView textView = this.d;
            User a2 = dVar.a();
            l.b(a2, "guestInfo.user");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(d.b(a2.getNickName()), CharSequence.class, "com.byted.broadcast.lite"));
            HSImageView hSImageView = this.c;
            User a3 = dVar.a();
            l.b(a3, "guestInfo.user");
            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, a3.getAvatarMedium(), (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(8), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite"));
            if (dVar.d != 0) {
                this.e.setVisibility(0);
                this.f.setVisibility(0);
            } else {
                this.e.setVisibility(8);
                this.f.setVisibility(8);
            }
        }
    }

    /* compiled from: FeedVideoTalkRoomWindowAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/feed/adapter/FeedVideoTalkRoomWindowAdapter$EmptyStubViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/bytedance/android/livesdk/feed/adapter/FeedVideoTalkRoomWindowAdapter;Landroid/view/View;)V", "mEmptyTv", "Landroid/widget/TextView;", "mPosition", "", "bind", "", "position", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.a.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final class c extends RecyclerView.ViewHolder {
        final /* synthetic */ FeedVideoTalkRoomWindowAdapter a;
        private final TextView b;
        private int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(FeedVideoTalkRoomWindowAdapter feedVideoTalkRoomWindowAdapter, View view) {
            super(view);
            l.d(view, "itemView");
            this.a = feedVideoTalkRoomWindowAdapter;
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_empty_tips, "id", "tv_empty_tips"));
            l.b(findViewById, "itemView.findViewById(R.id.tv_empty_tips)");
            this.b = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
        }

        public final void a(int i) {
            this.c = i;
            this.b.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_video_talkroom_window_want_link, "string", "ttlive_video_talkroom_window_want_link")), CharSequence.class, "com.byted.broadcast.lite"));
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite"), 0);
        }
    }
}
