package com.bytedance.android.livesdkapi.sti;

import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: ShortTermIcon.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u0010\u001b\u001a\u00020\u0003H\u0016J\t\u0010\u001c\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "", "typeId", "", "view", "Landroid/view/View;", "blockingEntryMs", "", "iconDesc", "", "(ILandroid/view/View;JLjava/lang/String;)V", "getBlockingEntryMs", "()J", "getIconDesc", "()Ljava/lang/String;", "getTypeId", "()I", "getView", "()Landroid/view/View;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class ShortTermIcon {
    private final long blockingEntryMs;
    private final String iconDesc;
    private final int typeId;
    private final View view;

    public ShortTermIcon(int i, View view) {
        this(i, view, 0L, null, 12, null);
    }

    public ShortTermIcon(int i, View view, long j) {
        this(i, view, j, null, 8, null);
    }

    public static /* synthetic */ ShortTermIcon copy$default(ShortTermIcon shortTermIcon, int i, View view, long j, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = shortTermIcon.typeId;
        }
        if ((i2 & 2) != 0) {
            view = shortTermIcon.view;
        }
        View view2 = view;
        if ((i2 & 4) != 0) {
            j = shortTermIcon.blockingEntryMs;
        }
        long j2 = j;
        if ((i2 & 8) != 0) {
            str = shortTermIcon.iconDesc;
        }
        return shortTermIcon.copy(i, view2, j2, str);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTypeId() {
        return this.typeId;
    }

    /* renamed from: component2, reason: from getter */
    public final View getView() {
        return this.view;
    }

    /* renamed from: component3, reason: from getter */
    public final long getBlockingEntryMs() {
        return this.blockingEntryMs;
    }

    /* renamed from: component4, reason: from getter */
    public final String getIconDesc() {
        return this.iconDesc;
    }

    public final ShortTermIcon copy(int typeId, View view, long blockingEntryMs, String iconDesc) {
        l.d(view, "view");
        l.d(iconDesc, "iconDesc");
        return new ShortTermIcon(typeId, view, blockingEntryMs, iconDesc);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, ShortTermIcon.class)) {
            return false;
        }
        ShortTermIcon shortTermIcon = (ShortTermIcon) ZeusTransformUtils.preCheckCast(other, ShortTermIcon.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this.typeId == shortTermIcon.typeId && l.a(this.view, shortTermIcon.view) && this.blockingEntryMs == shortTermIcon.blockingEntryMs && l.a(this.iconDesc, shortTermIcon.iconDesc);
    }

    public String toString() {
        return "ShortTermIcon(typeId=" + this.typeId + ", view=" + this.view + ", blockingEntryMs=" + this.blockingEntryMs + ", iconDesc=" + this.iconDesc + ")";
    }

    public ShortTermIcon(int i, View view, long j, String str) {
        l.d(view, "view");
        l.d(str, "iconDesc");
        this.typeId = i;
        this.view = view;
        this.blockingEntryMs = j;
        this.iconDesc = str;
    }

    public final int getTypeId() {
        return this.typeId;
    }

    public final View getView() {
        return this.view;
    }

    public final long getBlockingEntryMs() {
        return this.blockingEntryMs;
    }

    public /* synthetic */ ShortTermIcon(int i, View view, long j, String str, int i2, g gVar) {
        this(i, view, (i2 & 4) != 0 ? 0L : j, (i2 & 8) != 0 ? "" : str);
    }

    public final String getIconDesc() {
        return this.iconDesc;
    }

    public int hashCode() {
        int hashCode = (this.typeId * 31) + (this.view.hashCode() * 31);
        long j = this.blockingEntryMs;
        return hashCode + ((int) (j ^ (j >>> 32)));
    }
}
