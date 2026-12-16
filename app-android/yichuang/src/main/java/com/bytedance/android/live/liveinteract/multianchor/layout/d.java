package com.bytedance.android.live.liveinteract.multianchor.layout;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.live.liveinteract.multianchor.transfer.e;
import com.bytedance.android.live.liveinteract.multianchor.ui.f;
import com.bytedance.android.live.liveinteract.multianchor.ui.h;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: IWindowLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u001a;\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010\u000e\u001a;\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010\u000e\u001a\u0016\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014\u001a\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0014¨\u0006\u0019"}, d2 = {"getContentTop", "", "windowsTop", "barLayouts", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/PkBarLayoutParams;", "getWindowsBottom", "isPortrait", "", "isStatusBarShown", "playerTopMargin", "playerHeight", "windows", "", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindow;", "(ZZIILjava/util/List;)Ljava/lang/Integer;", "getWindowsTop", "isSameLayout", "params", "Landroid/widget/FrameLayout$LayoutParams;", "layoutData", "Lcom/bytedance/android/live/liveinteract/multianchor/layout/ComponentLayoutData;", "updateLayoutParamsIfDiff", "", "view", "Landroid/view/View;", "liveinteract-impl_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class d {
    public static final boolean a(FrameLayout.LayoutParams layoutParams, ComponentLayoutData componentLayoutData) {
        l.d(layoutParams, "params");
        l.d(componentLayoutData, "layoutData");
        return layoutParams.width == componentLayoutData.getWidth() && layoutParams.height == componentLayoutData.getHeight() && layoutParams.leftMargin == componentLayoutData.getLeftMargin() && layoutParams.rightMargin == componentLayoutData.getRightMargin() && layoutParams.topMargin == componentLayoutData.getTopMargin() && layoutParams.gravity == componentLayoutData.getGravity();
    }

    public static final void a(View view, ComponentLayoutData componentLayoutData) {
        l.d(view, "view");
        l.d(componentLayoutData, "layoutData");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!ZeusTransformUtils.instanceOf(layoutParams, FrameLayout.LayoutParams.class)) {
            layoutParams = null;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        if (layoutParams2 == null || a(layoutParams2, componentLayoutData)) {
            return;
        }
        layoutParams2.width = componentLayoutData.getWidth();
        layoutParams2.height = componentLayoutData.getHeight();
        layoutParams2.leftMargin = componentLayoutData.getLeftMargin();
        layoutParams2.rightMargin = componentLayoutData.getRightMargin();
        layoutParams2.topMargin = componentLayoutData.getTopMargin();
        layoutParams2.gravity = componentLayoutData.getGravity();
        view.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
    }

    public static final Integer a(boolean z, boolean z2, int i, int i2, List<f> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "windows");
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (true) {
            Double d = null;
            if (!it.hasNext()) {
                break;
            }
            SeiRegion mSeiRegion = ((f) ZeusTransformUtils.preCheckCast(it.next(), f.class, "com.byted.broadcast.lite")).getMSeiRegion();
            if (mSeiRegion != null && mSeiRegion.getWidth() != 0.0d && mSeiRegion.getHeight() != 0.0d) {
                d = Double.valueOf(mSeiRegion.getY());
            }
            if (d != null) {
                collection.add(d);
            }
        }
        Double d2 = (Double) ZeusTransformUtils.preCheckCast(s.h(s.j((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite"))), Double.class, "com.byted.broadcast.lite");
        if (d2 != null) {
            return Integer.valueOf((int) ((d2.doubleValue() * i2) + i + e.a(z, z2)));
        }
        return null;
    }

    public static final Integer b(boolean z, boolean z2, int i, int i2, List<f> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "windows");
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (true) {
            Double d = null;
            if (!it.hasNext()) {
                break;
            }
            SeiRegion mSeiRegion = ((f) ZeusTransformUtils.preCheckCast(it.next(), f.class, "com.byted.broadcast.lite")).getMSeiRegion();
            if (mSeiRegion != null && mSeiRegion.getWidth() != 0.0d && mSeiRegion.getHeight() != 0.0d) {
                d = Double.valueOf(mSeiRegion.getY() + mSeiRegion.getHeight());
            }
            if (d != null) {
                collection.add(d);
            }
        }
        Double d2 = (Double) ZeusTransformUtils.preCheckCast(s.j(s.j((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite"))), Double.class, "com.byted.broadcast.lite");
        if (d2 != null) {
            return Integer.valueOf((int) ((d2.doubleValue() * i2) + i + e.a(z, z2)));
        }
        return null;
    }

    public static final int a(int i, h hVar) {
        return (hVar == null || hVar.c()) ? i : i - hVar.e();
    }
}
