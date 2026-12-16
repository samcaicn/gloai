package com.bytedance.android.live.liveinteract.multianchor.data;

import com.bytedance.android.live.liveinteract.multianchor.ComponentsOption;
import com.bytedance.android.live.liveinteract.multianchor.StatusBarOption;
import com.bytedance.android.live.liveinteract.multianchor.utils.b;
import com.bytedance.android.live.liveinteract.multianchor.utils.g;
import com.bytedance.android.livesdkapi.model.CropSeiData;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;
import org.json.JSONArray;

/* compiled from: TransferParam.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\fHÆ\u0003JG\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\r\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\u0002\u0010#J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020\bHÖ\u0001R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/data/TransferParam;", "", "parentW", "", "parentH", "isFullScreen", "", "sei", "", "statusBarOption", "Lcom/bytedance/android/live/liveinteract/multianchor/StatusBarOption;", "components", "Lcom/bytedance/android/live/liveinteract/multianchor/ComponentsOption;", "(IIZLjava/lang/String;Lcom/bytedance/android/live/liveinteract/multianchor/StatusBarOption;Lcom/bytedance/android/live/liveinteract/multianchor/ComponentsOption;)V", "getComponents", "()Lcom/bytedance/android/live/liveinteract/multianchor/ComponentsOption;", "()Z", "getParentH", "()I", "getParentW", "getSei", "()Ljava/lang/String;", "getStatusBarOption", "()Lcom/bytedance/android/live/liveinteract/multianchor/StatusBarOption;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "getCoreRatioWH", "", "()Ljava/lang/Float;", "hashCode", "toString", "liveinteract-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.b.d, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class TransferParam {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final int parentW;

    /* renamed from: b, reason: collision with root package name and from toString */
    private final int parentH;

    /* renamed from: c, reason: collision with root package name and from toString */
    private final boolean isFullScreen;

    /* renamed from: d, reason: from toString */
    private final String sei;

    /* renamed from: e, reason: from toString */
    private final StatusBarOption statusBarOption;

    /* renamed from: f, reason: from toString */
    private final ComponentsOption components;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, TransferParam.class)) {
            return false;
        }
        TransferParam transferParam = (TransferParam) ZeusTransformUtils.preCheckCast(other, TransferParam.class, "com.byted.broadcast.lite");
        return this.parentW == transferParam.parentW && this.parentH == transferParam.parentH && this.isFullScreen == transferParam.isFullScreen && l.a(this.sei, transferParam.sei) && l.a(this.statusBarOption, transferParam.statusBarOption) && l.a(this.components, transferParam.components);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int i = ((this.parentW * 31) + this.parentH) * 31;
        boolean z = this.isFullScreen;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        String str = this.sei;
        int hashCode = (i3 + (str != null ? str.hashCode() : 0)) * 31;
        StatusBarOption statusBarOption = this.statusBarOption;
        int hashCode2 = (hashCode + (statusBarOption != null ? statusBarOption.hashCode() : 0)) * 31;
        ComponentsOption componentsOption = this.components;
        return hashCode2 + (componentsOption != null ? componentsOption.hashCode() : 0);
    }

    public String toString() {
        return "TransferParam(parentW=" + this.parentW + ", parentH=" + this.parentH + ", isFullScreen=" + this.isFullScreen + ", sei=" + this.sei + ", statusBarOption=" + this.statusBarOption + ", components=" + this.components + ")";
    }

    public TransferParam(int i, int i2, boolean z, String str, StatusBarOption statusBarOption, ComponentsOption componentsOption) {
        l.d(str, "sei");
        l.d(statusBarOption, "statusBarOption");
        this.parentW = i;
        this.parentH = i2;
        this.isFullScreen = z;
        this.sei = str;
        this.statusBarOption = statusBarOption;
        this.components = componentsOption;
    }

    /* renamed from: b, reason: from getter */
    public final int getParentW() {
        return this.parentW;
    }

    /* renamed from: c, reason: from getter */
    public final int getParentH() {
        return this.parentH;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsFullScreen() {
        return this.isFullScreen;
    }

    /* renamed from: e, reason: from getter */
    public final StatusBarOption getStatusBarOption() {
        return this.statusBarOption;
    }

    /* renamed from: f, reason: from getter */
    public final ComponentsOption getComponents() {
        return this.components;
    }

    public final Float a() {
        JSONArray a2 = g.a(this.sei);
        if (a2 == null) {
            return null;
        }
        double a3 = b.a(a2);
        double d = b.d(a2);
        if (a3 <= 0.0d || d <= 0.0d) {
            return null;
        }
        CropSeiData c2 = g.c(this.sei);
        if (c2 != null) {
            n a4 = t.a(Integer.valueOf(c2.cropW), Integer.valueOf(c2.cropH));
            int intValue = ((Number) ZeusTransformUtils.preCheckCast(a4.c(), Number.class, "com.byted.broadcast.lite")).intValue();
            int intValue2 = ((Number) ZeusTransformUtils.preCheckCast(a4.d(), Number.class, "com.byted.broadcast.lite")).intValue();
            if (intValue != 0 && intValue2 != 0) {
                return Float.valueOf(((float) (intValue * a3)) / ((float) (intValue2 * d)));
            }
        }
        n<Integer, Integer> d2 = g.d(this.sei);
        if (d2 == null) {
            d2 = t.a(0, 0);
        }
        int intValue3 = ((Number) ZeusTransformUtils.preCheckCast(d2.c(), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue4 = ((Number) ZeusTransformUtils.preCheckCast(d2.d(), Number.class, "com.byted.broadcast.lite")).intValue();
        if (intValue3 == 0 || intValue4 == 0) {
            return null;
        }
        return Float.valueOf(((float) (intValue3 * a3)) / ((float) (intValue4 * d)));
    }
}
