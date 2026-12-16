package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.recyclerview;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ExposeRecyclerView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J&\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\tJ\u000e\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0012J\u0006\u0010\u001d\u001a\u00020\u0018J\u000e\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\fR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/utils/recyclerview/ExposeRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defaultStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mExposeListener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/utils/recyclerview/OnItemExposeListener;", "computeRangeAsLinear", "", "manager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getGlobalVisibleRectCompact", "", "rect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "notifyItemLogicVisible", "", "position", "visible", "orientation", "onPageContentVisibilityChanged", "onViewScroll", "setRecyclerItemExposeListener", "listener", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ExposeRecyclerView extends RecyclerView {

    /* renamed from: a, reason: collision with root package name */
    private OnItemExposeListener f5240a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ExposeRecyclerView(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.recyclerview.ExposeRecyclerView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final void setRecyclerItemExposeListener(OnItemExposeListener onItemExposeListener) {
        OnItemExposeListener onItemExposeListener2 = (OnItemExposeListener) ZeusTransformUtils.wrapperContextForParams(onItemExposeListener, OnItemExposeListener.class, "com.byted.broadcast.lite");
        l.d(onItemExposeListener2, "listener");
        this.f5240a = onItemExposeListener2;
        addOnScrollListener((RecyclerView.OnScrollListener) ZeusTransformUtils.preCheckCast(new a(), RecyclerView.OnScrollListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: ExposeRecyclerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J \u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/utils/recyclerview/ExposeRecyclerView$setRecyclerItemExposeListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", "", "onScrolled", "dx", "dy", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends RecyclerView.OnScrollListener {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            l.d(recyclerView, "recyclerView");
            if (newState == 0 || newState == 1 || newState == 2) {
                ExposeRecyclerView.this.a();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
            l.d(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, dx, dy);
            ExposeRecyclerView.this.a();
        }
    }

    public final void a() {
        if (isShown() && a(new Rect())) {
            int[] iArr = (int[]) null;
            int i = -1;
            RecyclerView.LayoutManager layoutManager = getLayoutManager();
            if (ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
                iArr = a((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite"));
                i = ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).getOrientation();
            }
            if (layoutManager == null || iArr == null || iArr.length < 2) {
                return;
            }
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt != null) {
                    int position = layoutManager.getPosition(childAt);
                    a(childAt, position, position >= iArr[0] && position <= iArr[1], i);
                }
            }
        }
    }

    private final boolean a(Rect rect) {
        return a((View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite"), rect);
    }

    private final boolean a(View view, Rect rect) {
        return (!view.getGlobalVisibleRect(rect) && rect.top == 0 && rect.bottom == 0 && rect.left == 0 && rect.right == 0) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(android.view.View r6, int r7, boolean r8, int r9) {
        /*
            r5 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.d(r6, r0)
            boolean r0 = r6.isShown()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L4a
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            boolean r0 = r5.a(r6, r0)
            if (r0 == 0) goto L4a
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r5.a(r6, r0)
            if (r9 != r2) goto L31
            int r3 = r0.height()
            int r4 = r6.getMeasuredHeight()
            int r4 = r4 / 2
            if (r3 <= r4) goto L31
            r3 = 1
            goto L32
        L31:
            r3 = 0
        L32:
            if (r9 != 0) goto L42
            int r9 = r0.width()
            int r0 = r6.getMeasuredWidth()
            int r0 = r0 / 2
            if (r9 <= r0) goto L42
            r9 = 1
            goto L43
        L42:
            r9 = 0
        L43:
            if (r3 != 0) goto L4a
            if (r9 == 0) goto L48
            goto L4a
        L48:
            r9 = 0
            goto L4b
        L4a:
            r9 = 1
        L4b:
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.recyclerview.a r0 = r5.f5240a
            if (r0 == 0) goto L5d
            if (r9 == 0) goto L5a
            boolean r9 = r6.isShown()
            if (r9 == 0) goto L5a
            if (r8 == 0) goto L5a
            r1 = 1
        L5a:
            r0.a(r6, r1, r7)
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.recyclerview.ExposeRecyclerView.a(android.view.View, int, boolean, int):void");
    }

    public final int[] a(LinearLayoutManager linearLayoutManager) {
        l.d(linearLayoutManager, "manager");
        return new int[]{linearLayoutManager.findFirstVisibleItemPosition(), linearLayoutManager.findLastVisibleItemPosition()};
    }

    public final void a(boolean z) {
        int i;
        int[] iArr = (int[]) null;
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
            iArr = a((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite"));
            i = ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).getOrientation();
        } else {
            i = -1;
        }
        if (layoutManager == null || iArr == null || iArr.length < 2) {
            return;
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt != null) {
                int position = layoutManager.getPosition(childAt);
                a(childAt, position, z && position >= iArr[0] && position <= iArr[1], i);
            }
        }
    }
}
