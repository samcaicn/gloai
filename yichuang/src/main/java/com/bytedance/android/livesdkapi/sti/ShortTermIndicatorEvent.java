package com.bytedance.android.livesdkapi.sti;

import android.graphics.Rect;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: ShortTermIndicatorEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdkapi/sti/ShortTermIndicatorEvent;", "", "()V", "icon", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "getIcon", "()Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "Added", "InsertionStarted", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIndicatorEvent$Added;", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIndicatorEvent$InsertionStarted;", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class ShortTermIndicatorEvent {
    public abstract ShortTermIcon getIcon();

    private ShortTermIndicatorEvent() {
    }

    public /* synthetic */ ShortTermIndicatorEvent(g gVar) {
        this();
    }

    /* compiled from: ShortTermIndicatorEvent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdkapi/sti/ShortTermIndicatorEvent$Added;", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIndicatorEvent;", "icon", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "(Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;)V", "getIcon", "()Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final /* data */ class Added extends ShortTermIndicatorEvent {
        private final ShortTermIcon icon;

        public static /* synthetic */ Added copy$default(Added added, ShortTermIcon shortTermIcon, int i, Object obj) {
            if ((i & 1) != 0) {
                shortTermIcon = added.getIcon();
            }
            return added.copy(shortTermIcon);
        }

        public final ShortTermIcon component1() {
            return getIcon();
        }

        public final Added copy(ShortTermIcon icon) {
            l.d(icon, "icon");
            return new Added(icon);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, Added.class)) {
                return l.a(getIcon(), ((Added) ZeusTransformUtils.preCheckCast(other, Added.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getIcon());
            }
            return false;
        }

        public int hashCode() {
            ShortTermIcon icon = getIcon();
            if (icon != null) {
                return icon.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "Added(icon=" + getIcon() + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Added(ShortTermIcon shortTermIcon) {
            super(null);
            l.d(shortTermIcon, "icon");
            this.icon = shortTermIcon;
        }

        @Override // com.bytedance.android.livesdkapi.sti.ShortTermIndicatorEvent
        public ShortTermIcon getIcon() {
            return this.icon;
        }
    }

    /* compiled from: ShortTermIndicatorEvent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdkapi/sti/ShortTermIndicatorEvent$InsertionStarted;", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIndicatorEvent;", "icon", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "finalPositionOnScreen", "Landroid/graphics/Rect;", "(Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;Landroid/graphics/Rect;)V", "getFinalPositionOnScreen", "()Landroid/graphics/Rect;", "getIcon", "()Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final /* data */ class InsertionStarted extends ShortTermIndicatorEvent {
        private final Rect finalPositionOnScreen;
        private final ShortTermIcon icon;

        public static /* synthetic */ InsertionStarted copy$default(InsertionStarted insertionStarted, ShortTermIcon shortTermIcon, Rect rect, int i, Object obj) {
            if ((i & 1) != 0) {
                shortTermIcon = insertionStarted.getIcon();
            }
            if ((i & 2) != 0) {
                rect = insertionStarted.finalPositionOnScreen;
            }
            return insertionStarted.copy(shortTermIcon, rect);
        }

        public final ShortTermIcon component1() {
            return getIcon();
        }

        /* renamed from: component2, reason: from getter */
        public final Rect getFinalPositionOnScreen() {
            return this.finalPositionOnScreen;
        }

        public final InsertionStarted copy(ShortTermIcon icon, Rect finalPositionOnScreen) {
            l.d(icon, "icon");
            l.d(finalPositionOnScreen, "finalPositionOnScreen");
            return new InsertionStarted(icon, finalPositionOnScreen);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, InsertionStarted.class)) {
                return false;
            }
            InsertionStarted insertionStarted = (InsertionStarted) ZeusTransformUtils.preCheckCast(other, InsertionStarted.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return l.a(getIcon(), insertionStarted.getIcon()) && l.a(this.finalPositionOnScreen, insertionStarted.finalPositionOnScreen);
        }

        public int hashCode() {
            ShortTermIcon icon = getIcon();
            int hashCode = (icon != null ? icon.hashCode() : 0) * 31;
            Rect rect = this.finalPositionOnScreen;
            return hashCode + (rect != null ? rect.hashCode() : 0);
        }

        public String toString() {
            return "InsertionStarted(icon=" + getIcon() + ", finalPositionOnScreen=" + this.finalPositionOnScreen + ")";
        }

        @Override // com.bytedance.android.livesdkapi.sti.ShortTermIndicatorEvent
        public ShortTermIcon getIcon() {
            return this.icon;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InsertionStarted(ShortTermIcon shortTermIcon, Rect rect) {
            super(null);
            l.d(shortTermIcon, "icon");
            l.d(rect, "finalPositionOnScreen");
            this.icon = shortTermIcon;
            this.finalPositionOnScreen = rect;
        }

        public final Rect getFinalPositionOnScreen() {
            return this.finalPositionOnScreen;
        }
    }
}
