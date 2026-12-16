package com.bytedance.ies.xelement.overlay;

import android.view.MotionEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.JavaOnlyArray;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LynxOverlayManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u0004H\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/ies/xelement/overlay/LynxOverlayManager;", "", "()V", "DEFAULT_OVERLAY_ID_PREFIX", "", "GLOBAL_OVERLAYS", "", "Lcom/bytedance/ies/xelement/overlay/LynxOverlayManager$OverlayData;", "sCurrentId", "", "addGlobalId", "id", "dialog", "Lcom/bytedance/ies/xelement/overlay/LynxOverlayDialog;", "dispatchTouchEvent", "", "ev", "Landroid/view/MotionEvent;", "generateDefaultId", "removeGlobalId", "", "wrapEventParams", "Lcom/lynx/react/bridge/JavaOnlyArray;", "OverlayData", "x-element-overlay_newelement"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.overlay.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxOverlayManager {
    public static final LynxOverlayManager a = new LynxOverlayManager();
    private static final List<OverlayData> b = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private static int c;

    private LynxOverlayManager() {
    }

    /* compiled from: LynxOverlayManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/bytedance/ies/xelement/overlay/LynxOverlayManager$OverlayData;", "", "id", "", "dialog", "Lcom/bytedance/ies/xelement/overlay/LynxOverlayDialog;", "(Ljava/lang/String;Lcom/bytedance/ies/xelement/overlay/LynxOverlayDialog;)V", "getDialog", "()Lcom/bytedance/ies/xelement/overlay/LynxOverlayDialog;", "getId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "x-element-overlay_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.overlay.b$a, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final /* data */ class OverlayData {

        /* renamed from: a, reason: from toString */
        private final String id;

        /* renamed from: b, reason: from toString */
        private final LynxOverlayDialog dialog;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, OverlayData.class)) {
                return false;
            }
            OverlayData overlayData = (OverlayData) ZeusTransformUtils.preCheckCast(other, OverlayData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return l.a(this.id, overlayData.id) && l.a(this.dialog, overlayData.dialog);
        }

        public int hashCode() {
            String str = this.id;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            LynxOverlayDialog lynxOverlayDialog = this.dialog;
            return hashCode + (lynxOverlayDialog != null ? lynxOverlayDialog.hashCode() : 0);
        }

        public String toString() {
            return "OverlayData(id=" + this.id + ", dialog=" + this.dialog + ")";
        }

        public OverlayData(String str, LynxOverlayDialog lynxOverlayDialog) {
            l.d(str, "id");
            l.d(lynxOverlayDialog, "dialog");
            this.id = str;
            this.dialog = lynxOverlayDialog;
        }

        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: b, reason: from getter */
        public final LynxOverlayDialog getDialog() {
            return this.dialog;
        }
    }

    private final String b() {
        StringBuilder sb = new StringBuilder("default_overlay_id_");
        int i = c;
        c = i + 1;
        sb.append(i);
        String sb2 = sb.toString();
        l.b(sb2, "StringBuilder(DEFAULT_OV… sCurrentId++).toString()");
        return sb2;
    }

    public final JavaOnlyArray a() {
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(b, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            javaOnlyArray.pushString(((OverlayData) ZeusTransformUtils.preCheckCast(it.next(), OverlayData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getId());
        }
        return javaOnlyArray;
    }

    public final String a(String str, LynxOverlayDialog lynxOverlayDialog) {
        l.d(lynxOverlayDialog, "dialog");
        if (str == null) {
            str = b();
        }
        b.add(0, new OverlayData(str, lynxOverlayDialog));
        return str;
    }

    public final void a(String str) {
        if (str != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(b, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it.hasNext()) {
                OverlayData overlayData = (OverlayData) ZeusTransformUtils.preCheckCast(it.next(), OverlayData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (l.a(overlayData.getId(), str)) {
                    b.remove(overlayData);
                    return;
                }
            }
        }
    }

    public final boolean a(MotionEvent motionEvent) {
        l.d(motionEvent, "ev");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(b, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            OverlayData overlayData = (OverlayData) ZeusTransformUtils.preCheckCast(it.next(), OverlayData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (overlayData.getDialog().a(motionEvent.getX(), motionEvent.getY())) {
                return overlayData.getDialog().a(motionEvent);
            }
        }
        List<OverlayData> list = b;
        if (!(!((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty())) {
            list = null;
        }
        if (list != null) {
            return ((OverlayData) ZeusTransformUtils.preCheckCast(list.get(0), OverlayData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDialog().b(motionEvent);
        }
        return false;
    }
}
