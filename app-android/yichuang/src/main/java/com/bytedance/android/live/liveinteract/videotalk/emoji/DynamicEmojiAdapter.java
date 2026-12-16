package com.bytedance.android.live.liveinteract.videotalk.emoji;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDummyEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: DynamicEmojiAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0002\u0010\u000bJ\u001e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J \u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004H\u0002J\b\u0010\u001f\u001a\u00020\u0004H\u0016J\u0016\u0010 \u001a\u00020\u00042\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0004H\u0016J\u0018\u0010&\u001a\u00020\u00022\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0004H\u0016J\u0010\u0010*\u001a\u00020#2\u0006\u0010+\u001a\u00020\u0002H\u0016J\u0014\u0010,\u001a\u00020#2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020-0\u0012J\u000e\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020\u0010R\u0011\u0010\n\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u00060"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/emoji/DynamicEmojiAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/DynamicEmojiViewHolder;", "pageRow", "", "pageColumn", "isAnchor", "", "requestPage", "", "curScene", "(IIZLjava/lang/String;I)V", "getCurScene", "()I", "()Z", "mEmojiClickListener", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/DynamicEmojiClickListener;", "mEmojiList", "", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/model/TalkRoomBaseEmoji;", "mPageItemCount", "getPageColumn", "getPageRow", "getRequestPage", "()Ljava/lang/String;", "addDummyPanel", "emojiList", "convertPosition", "position", "row", "column", "getItemCount", "getPageCount", "list", "onBindViewHolder", "", "viewHolder", "index", "onCreateViewHolder", "p0", "Landroid/view/ViewGroup;", "p1", "onViewAttachedToWindow", "holder", "setEmojiListWithDiffUpdate", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/model/TalkRoomDynamicEmoji;", "setOnEmojiClickListener", "listener", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DynamicEmojiAdapter extends RecyclerView.Adapter<DynamicEmojiViewHolder> {
    private final int curScene;
    private final boolean isAnchor;
    private DynamicEmojiClickListener mEmojiClickListener;
    private List<? extends TalkRoomBaseEmoji> mEmojiList;
    private int mPageItemCount;
    private final int pageColumn;
    private final int pageRow;
    private final String requestPage;

    public DynamicEmojiAdapter(int i, int i2, boolean z, String str, int i3) {
        l.d(str, "requestPage");
        this.pageRow = i;
        this.pageColumn = i2;
        this.isAnchor = z;
        this.requestPage = str;
        this.curScene = i3;
        this.mPageItemCount = i * i2;
    }

    public final int getCurScene() {
        return this.curScene;
    }

    public final int getPageColumn() {
        return this.pageColumn;
    }

    public final int getPageRow() {
        return this.pageRow;
    }

    public final String getRequestPage() {
        return this.requestPage;
    }

    /* renamed from: isAnchor, reason: from getter */
    public final boolean getIsAnchor() {
        return this.isAnchor;
    }

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder((DynamicEmojiViewHolder) ZeusTransformUtils.preCheckCast(viewHolder, DynamicEmojiViewHolder.class, "com.byted.broadcast.lite"), i);
    }

    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(m13onCreateViewHolder(viewGroup, i), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        onViewAttachedToWindow((DynamicEmojiViewHolder) ZeusTransformUtils.preCheckCast(viewHolder, DynamicEmojiViewHolder.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: onCreateViewHolder, reason: collision with other method in class */
    public DynamicEmojiViewHolder m13onCreateViewHolder(ViewGroup p0, int p1) {
        l.d(p0, "p0");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(p0.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_dynamic_emoji_vh, "layout", "ttlive_item_dynamic_emoji_vh"), p0, false, "com.byted.broadcast.lite");
        l.b(inflate, "LayoutInflater.from(p0.c…amic_emoji_vh, p0, false)");
        DynamicEmojiViewHolder dynamicEmojiViewHolder = new DynamicEmojiViewHolder(inflate);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(an.b() / this.pageColumn, an.a(72.0f));
        ConstraintLayout container = dynamicEmojiViewHolder.getContainer();
        l.b(container, "holder.container");
        container.setLayoutParams(layoutParams);
        return dynamicEmojiViewHolder;
    }

    public int getItemCount() {
        List<? extends TalkRoomBaseEmoji> list = this.mEmojiList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public void onBindViewHolder(final DynamicEmojiViewHolder viewHolder, int index) {
        l.d(viewHolder, "viewHolder");
        List<? extends TalkRoomBaseEmoji> list = this.mEmojiList;
        final TalkRoomBaseEmoji talkRoomBaseEmoji = list != null ? (TalkRoomBaseEmoji) ZeusTransformUtils.preCheckCast(list.get(index), TalkRoomBaseEmoji.class, "com.byted.broadcast.lite") : null;
        if (talkRoomBaseEmoji != null) {
            if (ZeusTransformUtils.instanceOf(talkRoomBaseEmoji, TalkRoomDummyEmoji.class)) {
                View view = viewHolder.itemView;
                l.b(view, "viewHolder.itemView");
                view.setVisibility(4);
                viewHolder.setEmoji((TalkRoomDynamicEmoji) ZeusTransformUtils.preCheckCast((Object) null, TalkRoomDynamicEmoji.class, "com.byted.broadcast.lite"));
                return;
            }
            if (ZeusTransformUtils.instanceOf(talkRoomBaseEmoji, TalkRoomDynamicEmoji.class)) {
                View view2 = viewHolder.itemView;
                l.b(view2, "viewHolder.itemView");
                view2.setVisibility(0);
                viewHolder.setEmoji((TalkRoomDynamicEmoji) ZeusTransformUtils.preCheckCast(talkRoomBaseEmoji, TalkRoomDynamicEmoji.class, "com.byted.broadcast.lite"));
                ImageModel imageModel = ((TalkRoomDynamicEmoji) ZeusTransformUtils.preCheckCast(talkRoomBaseEmoji, TalkRoomDynamicEmoji.class, "com.byted.broadcast.lite")).emojiImage;
                if (imageModel != null) {
                    com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) ZeusTransformUtils.preCheckCast(viewHolder.getEmojiIcon(), ImageView.class, "com.byted.broadcast.lite"), imageModel, ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_default_emoji, "drawable", "ttlive_icon_default_emoji"));
                }
                viewHolder.getContainer().setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiAdapter$onBindViewHolder$$inlined$let$lambda$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        DynamicEmojiClickListener dynamicEmojiClickListener;
                        dynamicEmojiClickListener = this.mEmojiClickListener;
                        if (dynamicEmojiClickListener != null) {
                            dynamicEmojiClickListener.onEmojiClick((TalkRoomDynamicEmoji) ZeusTransformUtils.preCheckCast(TalkRoomBaseEmoji.this, TalkRoomDynamicEmoji.class, "com.byted.broadcast.lite"));
                        }
                    }
                }, View.OnClickListener.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public void onViewAttachedToWindow(DynamicEmojiViewHolder holder) {
        l.d(holder, "holder");
        super.onViewAttachedToWindow((RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(holder, RecyclerView.ViewHolder.class, "com.byted.broadcast.lite"));
        TalkRoomDynamicEmoji emoji = holder.getEmoji();
        if (emoji != null) {
            TalkRoomLogUtils.a(this.isAnchor, this.requestPage, this.curScene, emoji, true);
        }
    }

    public final void setOnEmojiClickListener(DynamicEmojiClickListener listener) {
        DynamicEmojiClickListener dynamicEmojiClickListener = (DynamicEmojiClickListener) ZeusTransformUtils.wrapperContextForParams(listener, DynamicEmojiClickListener.class, "com.byted.broadcast.lite");
        l.d(dynamicEmojiClickListener, "listener");
        this.mEmojiClickListener = dynamicEmojiClickListener;
    }

    public final void setEmojiListWithDiffUpdate(List<? extends TalkRoomDynamicEmoji> emojiList) {
        List<? extends TalkRoomBaseEmoji> list = (List) ZeusTransformUtils.wrapperContextForParams(emojiList, List.class, "com.byted.broadcast.lite");
        l.d(list, "emojiList");
        List<TalkRoomBaseEmoji> addDummyPanel = addDummyPanel(list);
        List<? extends TalkRoomBaseEmoji> list2 = this.mEmojiList;
        DiffUtil.DiffResult calculateDiff = DiffUtil.calculateDiff((DiffUtil.Callback) ZeusTransformUtils.preCheckCast(new DynamicEmojiDiffCallback(list2 != null ? s.l((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")) : null, addDummyPanel), DiffUtil.Callback.class, "com.byted.broadcast.lite"));
        l.b(calculateDiff, "DiffUtil.calculateDiff(\n…t\n            )\n        )");
        this.mEmojiList = addDummyPanel;
        calculateDiff.dispatchUpdatesTo((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(this, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
    }

    private final List<TalkRoomBaseEmoji> addDummyPanel(List<? extends TalkRoomBaseEmoji> emojiList) {
        List<? extends TalkRoomBaseEmoji> list = (List) ZeusTransformUtils.wrapperContextForParams(emojiList, List.class, "com.byted.broadcast.lite");
        int pageCount = getPageCount(list) * this.mPageItemCount;
        TalkRoomBaseEmoji[] talkRoomBaseEmojiArr = new TalkRoomBaseEmoji[pageCount];
        int i = 0;
        for (int i2 = 0; i2 < pageCount; i2++) {
            talkRoomBaseEmojiArr[i2] = (TalkRoomBaseEmoji) ZeusTransformUtils.preCheckCast(new TalkRoomDummyEmoji(), TalkRoomBaseEmoji.class, "com.byted.broadcast.lite");
        }
        Iterator<? extends TalkRoomBaseEmoji> it = list.iterator();
        while (it.hasNext()) {
            TalkRoomBaseEmoji talkRoomBaseEmoji = (TalkRoomBaseEmoji) ZeusTransformUtils.preCheckCast(it.next(), TalkRoomBaseEmoji.class, "com.byted.broadcast.lite");
            int convertPosition = convertPosition(i, this.pageRow, this.pageColumn);
            i++;
            if (convertPosition < pageCount) {
                talkRoomBaseEmojiArr[convertPosition] = talkRoomBaseEmoji;
            }
        }
        return j.j(talkRoomBaseEmojiArr);
    }

    private final int convertPosition(int position, int row, int column) {
        int i = this.mPageItemCount;
        int i2 = position / i;
        int i3 = position % i;
        int i4 = ((i3 / column) + 1) - 1;
        return (row * (i3 - (column * i4))) + i4 + (i2 * i);
    }

    private final int getPageCount(List<? extends TalkRoomBaseEmoji> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (Lists.isEmpty(list2)) {
            return 0;
        }
        return (list2.size() / this.mPageItemCount) + (list2.size() % this.mPageItemCount > 0 ? 1 : 0);
    }
}
