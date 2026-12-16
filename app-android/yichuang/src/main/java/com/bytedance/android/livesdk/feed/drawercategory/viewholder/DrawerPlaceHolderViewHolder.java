package com.bytedance.android.livesdk.feed.drawercategory.viewholder;

import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.follow.PlaceHolder;
import com.bytedance.android.live.core.g.a;
import com.bytedance.android.livesdk.feed.k.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.subjects.PublishSubject;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DrawerPlaceHolderViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u001a\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u00022\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020 H\u0002J\b\u0010%\u001a\u00020 H\u0016R\u000e\u0010\r\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006&"}, d2 = {"Lcom/bytedance/android/livesdk/feed/drawercategory/viewholder/DrawerPlaceHolderViewHolder;", "Lcom/bytedance/android/live/core/viewholder/BaseViewHolder;", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "itemView", "Landroid/view/View;", "userVisibility", "Lio/reactivex/subjects/PublishSubject;", "", "feedDataKey", "Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;", "feedTabRepository", "Lcom/bytedance/android/livesdk/feed/repository/IFeedTabRepository;", "(Landroid/view/View;Lio/reactivex/subjects/PublishSubject;Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;Lcom/bytedance/android/livesdk/feed/repository/IFeedTabRepository;)V", "centerContainer", "centerDivideTextView", "Landroid/widget/TextView;", "centerTextView", "getFeedDataKey", "()Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;", "setFeedDataKey", "(Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;)V", "feedItem", "getFeedTabRepository", "()Lcom/bytedance/android/livesdk/feed/repository/IFeedTabRepository;", "setFeedTabRepository", "(Lcom/bytedance/android/livesdk/feed/repository/IFeedTabRepository;)V", "leftTextView", "getUserVisibility", "()Lio/reactivex/subjects/PublishSubject;", "setUserVisibility", "(Lio/reactivex/subjects/PublishSubject;)V", "bind", "", "data", "position", "", "onItemShow", "onViewAttachedToWindow", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.drawercategory.c.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DrawerPlaceHolderViewHolder extends a<FeedItem> {
    private TextView a;
    private TextView b;
    private View c;
    private TextView d;
    private FeedItem e;
    private PublishSubject<Boolean> f;
    private c g;
    private com.bytedance.android.livesdk.feed.repository.a h;

    public /* synthetic */ void a(Object obj, int i) {
        a((FeedItem) ZeusTransformUtils.preCheckCast(obj, FeedItem.class, "com.byted.broadcast.lite"), i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawerPlaceHolderViewHolder(View view, PublishSubject<Boolean> publishSubject, c cVar, com.bytedance.android.livesdk.feed.repository.a aVar) {
        super(view);
        com.bytedance.android.livesdk.feed.repository.a aVar2 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        l.d(view, "itemView");
        this.f = publishSubject;
        this.g = cVar;
        this.h = aVar2;
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.drawer_left, "id", "drawer_left"));
        l.b(findViewById, "itemView.findViewById(R.id.drawer_left)");
        this.a = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
        View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.drawer_center, "id", "drawer_center"));
        l.b(findViewById2, "itemView.findViewById(R.id.drawer_center)");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
        View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.drawer_center_divide_container, "id", "drawer_center_divide_container"));
        l.b(findViewById3, "itemView.findViewById(R.…_center_divide_container)");
        this.c = findViewById3;
        View findViewById4 = view.findViewById(ZeusTransformUtils.mapRes(R.id.drawer_center_divide, "id", "drawer_center_divide"));
        l.b(findViewById4, "itemView.findViewById(R.id.drawer_center_divide)");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById4, TextView.class, "com.byted.broadcast.lite");
    }

    public void a(FeedItem feedItem, int i) {
        PlaceHolder placeHolder;
        this.e = feedItem;
        if (feedItem == null || (placeHolder = feedItem.placeHolder) == null) {
            return;
        }
        int i2 = placeHolder.type;
        if (i2 == 1) {
            this.a.setVisibility(8);
            this.b.setVisibility(8);
            this.c.setVisibility(0);
            this.d.setText((CharSequence) ZeusTransformUtils.preCheckCast(placeHolder.msg, CharSequence.class, "com.byted.broadcast.lite"));
            return;
        }
        if (i2 == 2) {
            this.a.setVisibility(0);
            this.b.setVisibility(8);
            this.c.setVisibility(8);
            this.a.setText((CharSequence) ZeusTransformUtils.preCheckCast(placeHolder.msg, CharSequence.class, "com.byted.broadcast.lite"));
            return;
        }
        if (i2 != 3) {
            return;
        }
        this.a.setVisibility(8);
        this.b.setVisibility(0);
        this.c.setVisibility(8);
        this.b.setText((CharSequence) ZeusTransformUtils.preCheckCast(placeHolder.msg, CharSequence.class, "com.byted.broadcast.lite"));
    }

    public void c() {
        super.c();
    }
}
