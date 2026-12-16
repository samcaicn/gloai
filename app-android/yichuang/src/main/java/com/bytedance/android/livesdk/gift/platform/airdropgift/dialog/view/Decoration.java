package com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.WindowManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: AirdropGiftListWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ(\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/view/Decoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "paddingTop", "", "mContext", "Landroid/content/Context;", "mViewModel", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftViewModelManager;", "(ILandroid/content/Context;Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftViewModelManager;)V", "getMContext", "()Landroid/content/Context;", "getMViewModel", "()Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftViewModelManager;", "getPaddingTop", "()I", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "getItemWidth", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
final class Decoration extends RecyclerView.ItemDecoration {
    private final int a;
    private final Context b;
    private final com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i c;

    public Decoration(int i, Context context, com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i iVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "mContext");
        l.d(iVar, "mViewModel");
        this.a = i;
        this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.c = iVar;
    }

    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        l.d(outRect, "outRect");
        l.d(view, "view");
        l.d(parent, "parent");
        l.d(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        if (!ZeusTransformUtils.instanceOf(layoutManager, GridLayoutManager.class)) {
            layoutManager = null;
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, GridLayoutManager.class, "com.byted.broadcast.lite");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        float width = (parent.getWidth() - ((a() * 3) * 1.0f)) / 4;
        if (gridLayoutManager == null) {
            return;
        }
        int spanGroupIndex = gridLayoutManager.getSpanSizeLookup().getSpanGroupIndex(childAdapterPosition, gridLayoutManager.getSpanCount());
        outRect.top = this.a;
        int i = spanGroupIndex % 3;
        if (i == 0) {
            outRect.left = (int) width;
            outRect.right = (int) Math.ceil(width / 2);
        } else if (i == 1) {
            double d = width / 2;
            outRect.left = (int) Math.ceil(d);
            outRect.right = (int) Math.ceil(d);
        } else {
            if (i != 2) {
                return;
            }
            outRect.left = (int) Math.ceil(width / 2);
            outRect.right = (int) width;
        }
    }

    private final int a() {
        Point point = new Point();
        if (ZeusTransformUtils.instanceOf(this.b.getSystemService("window"), WindowManager.class)) {
            Object systemService = this.b.getSystemService("window");
            if (systemService == null) {
                throw new u("null cannot be cast to non-null type android.view.WindowManager");
            }
            ((WindowManager) ZeusTransformUtils.preCheckCast(systemService, WindowManager.class, "com.byted.broadcast.lite")).getDefaultDisplay().getSize(point);
        }
        return this.c.j() ? point.x / 4 : ((int) UIUtils.dip2Px(this.b, 398)) / 4;
    }
}
