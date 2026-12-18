package com.bytedance.android.livesdk.feed.openui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.ILiveBorderAnimControllerWrapper;
import com.bytedance.android.live.core.e.a_.b;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;

/* compiled from: HorizontalListAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u008b\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u00128\u0010\u000b\u001a4\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\f\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0002\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u0004H\u0014J\u001a\u0010\u001c\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u0004H\u0014J\b\u0010\u001d\u001a\u00020\u0004H\u0014J\u001a\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002H\u0014J\u001a\u0010 \u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u0004H\u0014J\u0010\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u0018H\u0016J\u0010\u0010#\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u0018H\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u0012\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R@\u0010\u000b\u001a4\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/adapter/HorizontalListAdapter;", "Lcom/bytedance/android/live/core/paging/adapter/PagingAdapter;", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "itemBg", "", "liveTagBg", "liveTagRadius", "liveTvNicknameColor", "liveUseNewStyle", "animationController", "Lcom/bytedance/android/live/base/api/ILiveBorderAnimControllerWrapper;", "onItemClick", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "room", "position", "", "enterFromMerge", "", "enterMethod", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/bytedance/android/live/base/api/ILiveBorderAnimControllerWrapper;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/Integer;", "createFooterViewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", "createLoadingViewHolder", "getEmptyResId", "getNormalViewType", "data", "onCreateNormalViewHolder", "onViewAttachedToWindow", "holder", "onViewDetachedFromWindow", "ItemComparator", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.openui.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class HorizontalListAdapter extends b<Room> {
    private final Integer a;
    private final Integer b;
    private final Integer c;
    private final Integer d;
    private final Integer e;
    private final ILiveBorderAnimControllerWrapper f;
    private final Function2<Room, Integer, ab> g;
    private final String h;
    private final String i;

    public int a(int i, Room room) {
        return 0;
    }

    public /* synthetic */ int a(int i, Object obj) {
        return a(i, (Room) ZeusTransformUtils.preCheckCast(obj, Room.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalListAdapter(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper, Function2<? super Room, ? super Integer, ab> function2, String str, String str2) {
        super((DiffUtil.ItemCallback) ZeusTransformUtils.preCheckCast(new a(), DiffUtil.ItemCallback.class, "com.byted.broadcast.lite"));
        ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper2 = (ILiveBorderAnimControllerWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveBorderAnimControllerWrapper, ILiveBorderAnimControllerWrapper.class, "com.byted.broadcast.lite");
        Function2<Room, Integer, ab> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        l.d(function22, "onItemClick");
        l.d(str, "enterFromMerge");
        l.d(str2, "enterMethod");
        this.a = num;
        this.b = num2;
        this.c = num3;
        this.d = num4;
        this.e = num5;
        this.f = iLiveBorderAnimControllerWrapper2;
        this.g = function22;
        this.h = str;
        this.i = str2;
    }

    public RecyclerView.ViewHolder d(ViewGroup viewGroup, int i) {
        View inflate;
        Integer num = this.e;
        if (num != null && num.intValue() == 1) {
            inflate = ZeusTransformUtils.inflate(LayoutInflater.from(viewGroup != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null), ZeusTransformUtils.mapRes(R.layout.ttlive_feed_item_horizontal_list_new_style, "layout", "ttlive_feed_item_horizontal_list_new_style"), viewGroup, false, "com.byted.broadcast.lite");
            l.b(inflate, "LayoutInflater.from(pare…new_style, parent, false)");
        } else {
            inflate = ZeusTransformUtils.inflate(LayoutInflater.from(viewGroup != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null), ZeusTransformUtils.mapRes(R.layout.ttlive_feed_item_horizontal_list, "layout", "ttlive_feed_item_horizontal_list"), viewGroup, false, "com.byted.broadcast.lite");
            l.b(inflate, "LayoutInflater.from(pare…ntal_list, parent, false)");
        }
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(new FollowLiveSkyLightViewHolder(inflate, this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public RecyclerView.ViewHolder b(ViewGroup viewGroup, int i) {
        Integer num = this.e;
        if (num != null && num.intValue() == 1) {
            RecyclerView.ViewHolder e = super.e(viewGroup, i);
            l.b(e, "super.onCreateEmptyViewHolder(parent, viewType)");
            return e;
        }
        RecyclerView.ViewHolder b = super.b(viewGroup, i);
        l.b(b, "super.createLoadingViewHolder(parent, viewType)");
        return b;
    }

    public RecyclerView.ViewHolder c(ViewGroup viewGroup, int i) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(new b.d(ZeusTransformUtils.inflate(LayoutInflater.from(viewGroup != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null), ZeusTransformUtils.mapRes(R.layout.ttlive_feed_empty_view, "layout", "ttlive_feed_empty_view"), viewGroup, false, "com.byted.broadcast.lite")), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public int a() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_feed_empty_view, "layout", "ttlive_feed_empty_view");
    }

    /* compiled from: HorizontalListAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/adapter/HorizontalListAdapter$ItemComparator;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "()V", "areContentsTheSame", "", "p0", "p1", "areItemsTheSame", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class a extends DiffUtil.ItemCallback<Room> {
        public /* synthetic */ boolean areContentsTheSame(Object obj, Object obj2) {
            return b((Room) ZeusTransformUtils.preCheckCast(obj, Room.class, "com.byted.broadcast.lite"), (Room) ZeusTransformUtils.preCheckCast(obj2, Room.class, "com.byted.broadcast.lite"));
        }

        public /* synthetic */ boolean areItemsTheSame(Object obj, Object obj2) {
            return a((Room) ZeusTransformUtils.preCheckCast(obj, Room.class, "com.byted.broadcast.lite"), (Room) ZeusTransformUtils.preCheckCast(obj2, Room.class, "com.byted.broadcast.lite"));
        }

        public boolean a(Room room, Room room2) {
            l.d(room, "p0");
            l.d(room2, "p1");
            return room.getId() == room2.getId() && room.getStatus() == room2.getStatus();
        }

        public boolean b(Room room, Room room2) {
            l.d(room, "p0");
            l.d(room2, "p1");
            return room.getId() == room2.getId() && room.getStatus() == room2.getStatus();
        }
    }

    public void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        l.d(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (ZeusTransformUtils.instanceOf(holder, FollowLiveSkyLightViewHolder.class)) {
            ((FollowLiveSkyLightViewHolder) ZeusTransformUtils.preCheckCast(holder, FollowLiveSkyLightViewHolder.class, "com.byted.broadcast.lite")).g();
            ((FollowLiveSkyLightViewHolder) ZeusTransformUtils.preCheckCast(holder, FollowLiveSkyLightViewHolder.class, "com.byted.broadcast.lite")).f();
        }
    }

    public void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        l.d(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (ZeusTransformUtils.instanceOf(holder, FollowLiveSkyLightViewHolder.class)) {
            ((FollowLiveSkyLightViewHolder) ZeusTransformUtils.preCheckCast(holder, FollowLiveSkyLightViewHolder.class, "com.byted.broadcast.lite")).h();
        }
    }
}
