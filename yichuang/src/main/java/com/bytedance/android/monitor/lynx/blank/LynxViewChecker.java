package com.bytedance.android.monitor.lynx.blank;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ugc.blankcheck.MapInfo;
import com.bytedance.ugc.blankcheck.UGCBlankViewCheck;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LynxViewChecker.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002JR\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0016JZ\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0002¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/monitor/lynx/blank/LynxViewChecker;", "Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$BaseViewChecker;", "()V", "assertVisible", "", "view", "Lcom/lynx/tasm/LynxView;", "ui", "Lcom/lynx/tasm/behavior/ui/LynxBaseUI;", "checkDrawable", "", "drawable", "Landroid/graphics/drawable/Drawable;", "onCheck", "mapInfo", "Lcom/bytedance/ugc/blankcheck/MapInfo;", "Landroid/view/View;", "startX", "startY", "left", "top", "right", "bottom", "extraHandler", "onCheckInner", "", "lynx_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitor.lynx.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxViewChecker extends UGCBlankViewCheck.a {
    public static final LynxViewChecker a = new LynxViewChecker();

    private LynxViewChecker() {
    }

    @Override // com.bytedance.ugc.blankcheck.UGCBlankViewCheck.a
    public boolean a(MapInfo mapInfo, View view, int i, int i2, int i3, int i4, int i5, int i6, UGCBlankViewCheck.a aVar) {
        l.d(mapInfo, "mapInfo");
        l.d(view, "view");
        if (!ZeusTransformUtils.instanceOf(view, LynxView.class)) {
            return false;
        }
        try {
            LynxView lynxView = (LynxView) ZeusTransformUtils.preCheckCast(view, LynxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            UIGroup<UIBody.a> lynxUIRoot = ((LynxView) ZeusTransformUtils.preCheckCast(view, LynxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLynxUIRoot();
            l.b(lynxUIRoot, "view.lynxUIRoot");
            a(lynxView, mapInfo, (LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxUIRoot, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, i2, i3, i4, i5, i6, aVar);
            return true;
        } catch (Throwable th) {
            mapInfo.a(i3, i4, i5, i6, 1);
            th.printStackTrace();
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0185, code lost:
    
        if ((r0.length() > 0 ? 1 : 0) != 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0187, code lost:
    
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x018a, code lost:
    
        r6 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01ad, code lost:
    
        if ((r0.length() > 0 ? 1 : 0) != 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0271, code lost:
    
        if ((r0.length() > 0 ? 1 : 0) != 0) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(com.lynx.tasm.LynxView r22, com.bytedance.ugc.blankcheck.MapInfo r23, com.lynx.tasm.behavior.ui.LynxBaseUI r24, int r25, int r26, int r27, int r28, int r29, int r30, com.bytedance.ugc.blankcheck.UGCBlankViewCheck.a r31) {
        /*
            Method dump skipped, instructions count: 791
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.monitor.lynx.blank.LynxViewChecker.a(com.lynx.tasm.LynxView, com.bytedance.ugc.a.b, com.lynx.tasm.behavior.ui.LynxBaseUI, int, int, int, int, int, int, com.bytedance.ugc.a.c$a):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0046, code lost:
    
        if (r0.getScaleY() >= 0.01d) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0061, code lost:
    
        if (((com.lynx.tasm.behavior.ui.LynxFlattenUI) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r12, com.lynx.tasm.behavior.ui.LynxFlattenUI.class, com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b() < 0.05d) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean a(com.lynx.tasm.LynxView r11, com.lynx.tasm.behavior.ui.LynxBaseUI r12) {
        /*
            r10 = this;
            java.lang.Class<com.lynx.tasm.behavior.ui.LynxUI> r0 = com.lynx.tasm.behavior.ui.LynxUI.class
            boolean r0 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r12, r0)
            r1 = 0
            r2 = 4587366580439587226(0x3fa999999999999a, double:0.05)
            java.lang.String r4 = "view"
            r5 = 1
            java.lang.String r6 = "com.byted.broadcast.lite"
            if (r0 == 0) goto L4a
            java.lang.Class<com.lynx.tasm.behavior.ui.LynxUI> r0 = com.lynx.tasm.behavior.ui.LynxUI.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r12, r0, r6)
            com.lynx.tasm.behavior.ui.LynxUI r0 = (com.lynx.tasm.behavior.ui.LynxUI) r0
            android.view.View r0 = r0.getView()
            kotlin.jvm.internal.l.b(r0, r4)
            int r7 = r0.getVisibility()
            if (r7 != 0) goto L48
            float r7 = r0.getAlpha()
            double r7 = (double) r7
            int r9 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r9 < 0) goto L48
            float r2 = r0.getScaleX()
            double r2 = (double) r2
            r7 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
            int r9 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r9 < 0) goto L48
            float r0 = r0.getScaleY()
            double r2 = (double) r0
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 >= 0) goto L64
        L48:
            r1 = 1
            goto L64
        L4a:
            java.lang.Class<com.lynx.tasm.behavior.ui.LynxFlattenUI> r0 = com.lynx.tasm.behavior.ui.LynxFlattenUI.class
            boolean r0 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r12, r0)
            if (r0 == 0) goto Lfc
            java.lang.Class<com.lynx.tasm.behavior.ui.LynxFlattenUI> r0 = com.lynx.tasm.behavior.ui.LynxFlattenUI.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r12, r0, r6)
            com.lynx.tasm.behavior.ui.LynxFlattenUI r0 = (com.lynx.tasm.behavior.ui.LynxFlattenUI) r0
            float r0 = r0.b()
            double r7 = (double) r0
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 >= 0) goto L64
            goto L48
        L64:
            if (r1 == 0) goto Lfb
            com.bytedance.android.monitor.lynx.a.a$a r0 = new com.bytedance.android.monitor.lynx.a.a$a
            r0.<init>()
            int r2 = r12.getLeft()
            r0.a = r2
            int r2 = r12.getLeft()
            int r3 = r12.getWidth()
            int r2 = r2 + r3
            r0.b = r2
            int r2 = r12.getTop()
            r0.c = r2
            int r2 = r12.getTop()
            int r3 = r12.getHeight()
            int r2 = r2 + r3
            r0.d = r2
            java.lang.Class<com.lynx.tasm.behavior.ui.LynxUI> r2 = com.lynx.tasm.behavior.ui.LynxUI.class
            boolean r2 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r12, r2)
            if (r2 == 0) goto Ld3
            java.lang.Class<com.lynx.tasm.behavior.ui.LynxUI> r2 = com.lynx.tasm.behavior.ui.LynxUI.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r12, r2, r6)
            com.lynx.tasm.behavior.ui.LynxUI r2 = (com.lynx.tasm.behavior.ui.LynxUI) r2
            android.view.View r2 = r2.getView()
            java.lang.Class<com.lynx.tasm.behavior.ui.LynxUI> r3 = com.lynx.tasm.behavior.ui.LynxUI.class
            java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r12, r3, r6)
            com.lynx.tasm.behavior.ui.LynxUI r12 = (com.lynx.tasm.behavior.ui.LynxUI) r12
            android.view.View r12 = r12.getView()
            java.lang.Class r12 = r12.getClass()
            java.lang.String r12 = r12.getName()
            r0.e = r12
            kotlin.jvm.internal.l.b(r2, r4)
            int r12 = r2.getVisibility()
            r0.i = r12
            float r12 = r2.getAlpha()
            r0.f = r12
            float r12 = r2.getScaleX()
            r0.g = r12
            float r12 = r2.getScaleY()
            r0.h = r12
            goto Lf6
        Ld3:
            r2 = 4
            r0.i = r2
            java.lang.Class<com.lynx.tasm.behavior.ui.LynxFlattenUI> r2 = com.lynx.tasm.behavior.ui.LynxFlattenUI.class
            boolean r2 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r12, r2)
            if (r2 == 0) goto Lec
            java.lang.Class<com.lynx.tasm.behavior.ui.LynxFlattenUI> r2 = com.lynx.tasm.behavior.ui.LynxFlattenUI.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r12, r2, r6)
            com.lynx.tasm.behavior.ui.LynxFlattenUI r2 = (com.lynx.tasm.behavior.ui.LynxFlattenUI) r2
            float r2 = r2.b()
            r0.f = r2
        Lec:
            java.lang.Class r12 = r12.getClass()
            java.lang.String r12 = r12.getName()
            r0.e = r12
        Lf6:
            com.bytedance.android.monitor.lynx.a.d r12 = com.bytedance.android.monitor.lynx.blank.LynxViewBlankRecoder.a
            r12.a(r11, r0)
        Lfb:
            return r1
        Lfc:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.monitor.lynx.blank.LynxViewChecker.a(com.lynx.tasm.LynxView, com.lynx.tasm.behavior.ui.LynxBaseUI):boolean");
    }

    private final int a(Drawable drawable) {
        while (ZeusTransformUtils.instanceOf(drawable, StateListDrawable.class)) {
            drawable = ((StateListDrawable) ZeusTransformUtils.preCheckCast(drawable, StateListDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getCurrent();
        }
        if (drawable == null) {
            return 0;
        }
        if (ZeusTransformUtils.instanceOf(drawable, ColorDrawable.class)) {
            int color = ((ColorDrawable) ZeusTransformUtils.preCheckCast(drawable, ColorDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getColor();
            if (Color.alpha(color) < 5) {
                return 0;
            }
            int red = Color.red(color);
            int green = Color.green(color);
            int blue = Color.blue(color);
            if (red > 240 && green > 240 && blue > 240) {
                return 2;
            }
        }
        return 1;
    }
}
