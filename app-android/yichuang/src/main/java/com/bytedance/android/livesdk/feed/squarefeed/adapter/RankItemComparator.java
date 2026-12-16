package com.bytedance.android.livesdk.feed.squarefeed.adapter;

import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.android.live.base.model.rank.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: OpenRankAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/feed/squarefeed/adapter/RankItemComparator;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/bytedance/android/live/base/model/rank/FeedRankItem;", "()V", "areContentsTheSame", "", "oldItem", "newItem", "areItemsTheSame", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.squarefeed.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RankItemComparator extends DiffUtil.ItemCallback<a> {
    public /* synthetic */ boolean areContentsTheSame(Object obj, Object obj2) {
        return b((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), (a) ZeusTransformUtils.preCheckCast(obj2, a.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ boolean areItemsTheSame(Object obj, Object obj2) {
        return a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), (a) ZeusTransformUtils.preCheckCast(obj2, a.class, "com.byted.broadcast.lite"));
    }

    public boolean a(a aVar, a aVar2) {
        l.d(aVar, "oldItem");
        l.d(aVar2, "newItem");
        return (aVar.f == null || aVar2.f == null || !l.a(aVar.f.a, aVar2.f.a)) ? false : true;
    }

    public boolean b(a aVar, a aVar2) {
        l.d(aVar, "oldItem");
        l.d(aVar2, "newItem");
        return (aVar.f == null || aVar2.f == null || !l.a(aVar.f.a, aVar2.f.a)) ? false : true;
    }
}
