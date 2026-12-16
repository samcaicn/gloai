package com.bytedance.android.livesdk.broadcast.view;

import android.view.View;
import android.widget.TextView;
import com.a.a.a.a.e;
import com.a.a.a.a.h;
import com.a.a.a.a.i;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SimpleFooterView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0016J \u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\rH\u0016J0\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\rH\u0016J \u0010 \u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\rH\u0016J \u0010!\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\rH\u0016J \u0010\"\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$H\u0016J\u0010\u0010&\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000bH\u0016J\u0014\u0010(\u001a\u00020\u00122\n\u0010)\u001a\u00020*\"\u00020\rH\u0016¨\u0006+"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/view/SimpleFooterView;", "Landroid/widget/TextView;", "Lcom/scwang/smartrefresh/layout/api/RefreshFooter;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getSpinnerStyle", "Lcom/scwang/smartrefresh/layout/constant/SpinnerStyle;", "getView", "Landroid/view/View;", "isSupportHorizontalDrag", "", "onFinish", "", "refreshLayout", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "success", "onHorizontalDrag", "", "percentX", "", "offsetX", "offsetMax", "onInitialized", "kernel", "Lcom/scwang/smartrefresh/layout/api/RefreshKernel;", "height", "maxDragHeight", "onMoving", "isDragging", "percent", "offset", "onReleased", "onStartAnimator", "onStateChanged", "oldState", "Lcom/scwang/smartrefresh/layout/constant/RefreshState;", "newState", "setNoMoreData", "noMoreData", "setPrimaryColors", "colors", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.view.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SimpleFooterView extends TextView implements e {
    public void a(float f, int i, int i2) {
    }

    public void a(h hVar, int i, int i2) {
        l.d((h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite"), "kernel");
    }

    public void a(i iVar, int i, int i2) {
        l.d((i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite"), "refreshLayout");
    }

    public void a(boolean z, float f, int i, int i2, int i3) {
    }

    public boolean a() {
        return false;
    }

    public boolean a(boolean z) {
        return true;
    }

    public void b(i iVar, int i, int i2) {
        l.d((i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite"), "refreshLayout");
    }

    public void setPrimaryColors(int... colors) {
        l.d(colors, "colors");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SimpleFooterView(android.content.Context r6) {
        /*
            r5 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.content.Context r6 = (android.content.Context) r6
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r6, r0)
            r5.<init>(r6)
            r0 = 1
            r5.setMaxLines(r0)
            r5.setSingleLine()
            int r2 = com.byted.broadcast.lite.R.color.ttlive_white_50
            java.lang.String r3 = "color"
            java.lang.String r4 = "ttlive_white_50"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r3, r4)
            int r6 = androidx.core.content.ContextCompat.getColor(r6, r2)
            r5.setTextColor(r6)
            r6 = 1094713344(0x41400000, float:12.0)
            r5.setTextSize(r0, r6)
            r6 = 17
            r5.setGravity(r6)
            java.lang.Class<java.lang.CharSequence> r6 = java.lang.CharSequence.class
            java.lang.String r0 = "加载中..."
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r6, r1)
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r5.setText(r6)
            r6 = 4
            int r6 = com.bytedance.android.live.core.utils.ay.b(r6)
            r0 = 0
            r5.setPadding(r0, r0, r0, r6)
            android.view.ViewGroup$LayoutParams r6 = new android.view.ViewGroup$LayoutParams
            r0 = -1
            r1 = -2
            r6.<init>(r0, r1)
            r5.setLayoutParams(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.view.SimpleFooterView.<init>(android.content.Context):void");
    }

    public void a(i iVar, com.a.a.a.b.b bVar, com.a.a.a.b.b bVar2) {
        l.d((i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite"), "refreshLayout");
        l.d(bVar, "oldState");
        l.d(bVar2, "newState");
        if (bVar2 == com.a.a.a.b.b.a) {
            setText((CharSequence) ZeusTransformUtils.preCheckCast("加载中...", CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    public View getView() {
        return (View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite");
    }

    public com.a.a.a.b.c getSpinnerStyle() {
        com.a.a.a.b.c cVar = com.a.a.a.b.c.a;
        l.b(cVar, "SpinnerStyle.Translate");
        return cVar;
    }

    public int a(i iVar, boolean z) {
        l.d((i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite"), "refreshLayout");
        setText((CharSequence) ZeusTransformUtils.preCheckCast(z ? "加载完成" : "加载失败", CharSequence.class, "com.byted.broadcast.lite"));
        return 10;
    }
}
