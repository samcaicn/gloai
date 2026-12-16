package com.lynx.tasm.behavior.ui.text;

import android.text.Layout;
import android.text.Spanned;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.shadow.NativeLayoutNodeRef;
import com.lynx.tasm.behavior.shadow.text.h;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;

/* compiled from: UITextUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    public static Spanned a(AndroidText androidText) {
        if (androidText != null && ZeusTransformUtils.instanceOf(androidText.getText(), Spanned.class)) {
            return (Spanned) ZeusTransformUtils.preCheckCast((Spanned) ZeusTransformUtils.preCheckCast(androidText.getText(), Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public static Spanned a(Layout layout) {
        if (layout != null && ZeusTransformUtils.instanceOf(layout.getText(), Spanned.class)) {
            return (Spanned) ZeusTransformUtils.preCheckCast((Spanned) ZeusTransformUtils.preCheckCast(layout.getText(), Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public static com.lynx.tasm.behavior.a.a a(LynxBaseUI lynxBaseUI, float f, float f2, com.lynx.tasm.behavior.a.a aVar, Layout layout, Spanned spanned) {
        com.lynx.tasm.behavior.a.a aVar2 = (com.lynx.tasm.behavior.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.tasm.behavior.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Spanned spanned2 = (Spanned) ZeusTransformUtils.wrapperContextForParams(spanned, Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (layout != null && f <= layout.getWidth() && f2 <= layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical((int) f2);
            if (f2 <= layout.getLineBottom(lineForVertical) && f2 >= layout.getLineTop(lineForVertical) && f >= layout.getLineLeft(lineForVertical) && f <= layout.getLineRight(lineForVertical)) {
                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, (int) f);
                if (f < layout.getPrimaryHorizontal(offsetForHorizontal)) {
                    offsetForHorizontal--;
                }
                h[] hVarArr = spanned2 != null ? (h[]) spanned2.getSpans(offsetForHorizontal, offsetForHorizontal, h.class) : null;
                if (hVarArr != null && hVarArr.length != 0) {
                    int length = spanned2.length();
                    int length2 = hVarArr.length;
                    int i = 0;
                    com.lynx.tasm.behavior.a.a aVar3 = aVar2;
                    int i2 = 0;
                    while (i < length2) {
                        h hVar = hVarArr[i];
                        hVar.a(aVar2);
                        int spanStart = spanned2.getSpanStart(hVar);
                        int spanEnd = spanned2.getSpanEnd(hVar);
                        if (offsetForHorizontal >= spanStart && offsetForHorizontal < spanEnd && spanStart >= i2 && spanEnd <= length) {
                            hVar.a(aVar2);
                            aVar3 = hVar;
                        }
                        i++;
                        i2 = spanStart;
                        length = spanEnd;
                    }
                    if (ZeusTransformUtils.instanceOf(aVar3, NativeLayoutNodeRef.a.class)) {
                        Iterator<LynxBaseUI> it = lynxBaseUI.getChildren().iterator();
                        while (it.hasNext()) {
                            LynxBaseUI lynxBaseUI2 = (LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (lynxBaseUI2.getSign() == aVar3.getSign()) {
                                return lynxBaseUI2.hitTest(f, f2);
                            }
                        }
                    }
                    return aVar3;
                }
            }
        }
        return aVar2;
    }
}
