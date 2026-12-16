package com.bytedance.android.livesdk.gift.platform.business.effect.c;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: RecyclerViewFinder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0003\u001a,\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b\u001a\u001a\u0010\t\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001\u001a\u001a\u0010\n\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001¨\u0006\u000b"}, d2 = {"findFirstVisibleItemByRange", "", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "rvPercentage", "Landroidx/recyclerview/widget/RecyclerView;", "targetPercent", "range", "", "findFirstVisibleItem", "findLastVisibleItem", "livegift-impl_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class d {
    public static final int a(LinearLayoutManager linearLayoutManager, RecyclerView recyclerView, int i) {
        l.d(linearLayoutManager, "$this$findFirstVisibleItem");
        l.d(recyclerView, "rvPercentage");
        return a(linearLayoutManager, recyclerView, i, (Iterable) ZeusTransformUtils.preCheckCast(new IntRange(linearLayoutManager.findFirstVisibleItemPosition(), linearLayoutManager.findLastVisibleItemPosition()), Iterable.class, "com.byted.broadcast.lite"));
    }

    public static final int b(LinearLayoutManager linearLayoutManager, RecyclerView recyclerView, int i) {
        l.d(linearLayoutManager, "$this$findLastVisibleItem");
        l.d(recyclerView, "rvPercentage");
        return a(linearLayoutManager, recyclerView, i, (Iterable) ZeusTransformUtils.preCheckCast(RangesKt.downTo(linearLayoutManager.findLastVisibleItemPosition(), linearLayoutManager.findFirstVisibleItemPosition()), Iterable.class, "com.byted.broadcast.lite"));
    }

    public static final int a(LinearLayoutManager linearLayoutManager, RecyclerView recyclerView, int i, Iterable<Integer> iterable) {
        int height;
        Iterable iterable2 = (Iterable) ZeusTransformUtils.wrapperContextForParams(iterable, Iterable.class, "com.byted.broadcast.lite");
        l.d(linearLayoutManager, "layoutManager");
        l.d(recyclerView, "rvPercentage");
        l.d(iterable2, "range");
        Rect rect = new Rect();
        recyclerView.getGlobalVisibleRect(rect);
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            int intValue = ((Number) ZeusTransformUtils.preCheckCast(it.next(), Number.class, "com.byted.broadcast.lite")).intValue();
            Rect rect2 = new Rect();
            View findViewByPosition = linearLayoutManager.findViewByPosition(intValue);
            if (findViewByPosition != null) {
                findViewByPosition.getGlobalVisibleRect(rect2);
                if (rect2.bottom >= rect.bottom) {
                    height = ((rect.bottom - rect2.top) * 100) / findViewByPosition.getHeight();
                } else {
                    height = ((rect2.bottom - rect.top) * 100) / findViewByPosition.getHeight();
                }
                if ((height <= 100 ? height : 100) > i) {
                    return intValue;
                }
            }
        }
        return -1;
    }
}
