package com.bytedance.android.annie.dialog;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bytedance.android.livesdk.pannel.d;
import com.bytedance.android.livesdk.pannel.view.RadiusLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: NoMarginSheetBaseDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\r"}, d2 = {"Lcom/bytedance/android/annie/dialog/NoMarginSheetBaseDialog;", "Lcom/bytedance/android/livesdk/pannel/SheetBaseDialog;", "context", "Landroid/content/Context;", "isLandscape", "", "isPad", "transStatusBar", "(Landroid/content/Context;ZZZ)V", "onViewCreated", "", "view", "Landroid/view/View;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class NoMarginSheetBaseDialog extends d {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NoMarginSheetBaseDialog(android.content.Context r3, boolean r4, boolean r5, boolean r6) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.dialog.NoMarginSheetBaseDialog.<init>(android.content.Context, boolean, boolean, boolean):void");
    }

    public void a(View view) {
        if (view == null || !b()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (ZeusTransformUtils.instanceOf(layoutParams, CoordinatorLayout.LayoutParams.class)) {
            ((CoordinatorLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, CoordinatorLayout.LayoutParams.class, "com.byted.broadcast.lite")).leftMargin = 0;
            ((CoordinatorLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, CoordinatorLayout.LayoutParams.class, "com.byted.broadcast.lite")).rightMargin = 0;
            ((CoordinatorLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, CoordinatorLayout.LayoutParams.class, "com.byted.broadcast.lite")).topMargin = 0;
            ((CoordinatorLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, CoordinatorLayout.LayoutParams.class, "com.byted.broadcast.lite")).bottomMargin = 0;
        }
        if (ZeusTransformUtils.instanceOf(view, RadiusLayout.class)) {
            ((RadiusLayout) ZeusTransformUtils.preCheckCast(view, RadiusLayout.class, "com.byted.broadcast.lite")).setMaxHeight(0);
        }
        layoutParams.width = -2;
        view.setLayoutParams(layoutParams);
    }
}
