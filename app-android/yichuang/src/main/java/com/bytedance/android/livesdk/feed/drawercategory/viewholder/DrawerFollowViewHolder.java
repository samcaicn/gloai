package com.bytedance.android.livesdk.feed.drawercategory.viewholder;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.follow.ScheduledLiveItem;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.feed.drawercategory.util.LiveDrawerLogHelper;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.schema.interfaces.b;
import com.bytedance.android.livesdkapi.ILiveOntologyInfoManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DrawerFollowViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u001a\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0012\u0010\u0019\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0015H\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/feed/drawercategory/viewholder/DrawerFollowViewHolder;", "Lcom/bytedance/android/live/core/viewholder/BaseViewHolder;", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "itemView", "Landroid/view/View;", "userVisibility", "Lio/reactivex/subjects/PublishSubject;", "", "(Landroid/view/View;Lio/reactivex/subjects/PublishSubject;)V", "avatarImageView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "broadcastTimeTv", "Landroid/widget/TextView;", "feedItem", "userInfoTv", "userNameTv", "getUserVisibility", "()Lio/reactivex/subjects/PublishSubject;", "setUserVisibility", "(Lio/reactivex/subjects/PublishSubject;)V", "bind", "", "data", "position", "", "onItemShow", "live", "Lcom/bytedance/android/live/base/model/follow/ScheduledLiveItem;", "onViewAttachedToWindow", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.drawercategory.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DrawerFollowViewHolder extends com.bytedance.android.live.core.g.a<FeedItem> {
    private HSImageView a;
    private TextView b;
    private TextView c;
    private TextView d;
    private FeedItem e;
    private PublishSubject<Boolean> f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawerFollowViewHolder(View view, PublishSubject<Boolean> publishSubject) {
        super(view);
        l.d(view, "itemView");
        this.f = publishSubject;
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_avatar, "id", "iv_avatar"));
        l.b(findViewById, "itemView.findViewById(R.id.iv_avatar)");
        this.a = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById, HSImageView.class, "com.byted.broadcast.lite");
        View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.txt_user_name, "id", "txt_user_name"));
        l.b(findViewById2, "itemView.findViewById(R.id.txt_user_name)");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
        View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.txt_follow_info, "id", "txt_follow_info"));
        l.b(findViewById3, "itemView.findViewById(R.id.txt_follow_info)");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
        View findViewById4 = view.findViewById(ZeusTransformUtils.mapRes(R.id.txt_follow_live_time, "id", "txt_follow_live_time"));
        l.b(findViewById4, "itemView.findViewById(R.id.txt_follow_live_time)");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById4, TextView.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void a(Object obj, int i) {
        a((FeedItem) ZeusTransformUtils.preCheckCast(obj, FeedItem.class, "com.byted.broadcast.lite"), i);
    }

    public void a(FeedItem feedItem, int i) {
        ScheduledLiveItem scheduledLiveItem;
        this.e = feedItem;
        if (feedItem != null && (scheduledLiveItem = feedItem.scheduledLive) != null) {
            this.b.setText((CharSequence) ZeusTransformUtils.preCheckCast(scheduledLiveItem.nickName, CharSequence.class, "com.byted.broadcast.lite"));
            this.c.setText((CharSequence) ZeusTransformUtils.preCheckCast(scheduledLiveItem.scheduledText, CharSequence.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.chatroom.utils.l.b((ImageView) ZeusTransformUtils.preCheckCast(this.a, ImageView.class, "com.byted.broadcast.lite"), scheduledLiveItem.avatar);
        }
        this.itemView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(feedItem), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawerFollowViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.c.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements View.OnClickListener {
        final /* synthetic */ FeedItem b;

        a(FeedItem feedItem) {
            this.b = feedItem;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ScheduledLiveItem scheduledLiveItem;
            FeedItem feedItem = this.b;
            if (feedItem == null || (scheduledLiveItem = feedItem.scheduledLive) == null) {
                return;
            }
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            b actionHandler = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).actionHandler();
            String str = scheduledLiveItem.userId;
            View view2 = DrawerFollowViewHolder.this.itemView;
            l.b(view2, "itemView");
            actionHandler.showUserProfile(str, (String) null, map, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
    }

    public void c() {
        ScheduledLiveItem scheduledLiveItem;
        super.c();
        FeedItem feedItem = this.e;
        if (feedItem == null || (scheduledLiveItem = feedItem.scheduledLive) == null) {
            return;
        }
        a(scheduledLiveItem);
    }

    private final void a(ScheduledLiveItem scheduledLiveItem) {
        String str;
        ILiveOntologyInfoManager liveOntologyRecord;
        if (scheduledLiveItem == null) {
            return;
        }
        LiveDrawerLogHelper liveDrawerLogHelper = LiveDrawerLogHelper.a;
        m mVar = (m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite");
        if (mVar == null || (liveOntologyRecord = mVar.getLiveOntologyRecord()) == null || (str = liveOntologyRecord.getEnterFromMerge()) == null) {
            str = "drawer_null";
        }
        String str2 = scheduledLiveItem.userId;
        l.b(str2, "live.userId");
        liveDrawerLogHelper.a(str, str2);
    }
}
