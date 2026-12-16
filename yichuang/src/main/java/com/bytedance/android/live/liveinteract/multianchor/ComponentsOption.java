package com.bytedance.android.live.liveinteract.multianchor;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: IMultiPlayerProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0006\u0010\b\u001a\u00020\tJ\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\tHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/ComponentsOption;", "", "pkProgressBarOption", "Lcom/bytedance/android/live/liveinteract/multianchor/PkProgressBarOption;", "(Lcom/bytedance/android/live/liveinteract/multianchor/PkProgressBarOption;)V", "getPkProgressBarOption", "()Lcom/bytedance/android/live/liveinteract/multianchor/PkProgressBarOption;", "component1", "computeMoveDistance4PkBar", "", "copy", "equals", "", "other", "hashCode", "toString", "", "liveinteract-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.a, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class ComponentsOption {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final PkProgressBarOption pkProgressBarOption;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(other, ComponentsOption.class)) {
            return l.a(this.pkProgressBarOption, ((ComponentsOption) ZeusTransformUtils.preCheckCast(other, ComponentsOption.class, "com.byted.broadcast.lite")).pkProgressBarOption);
        }
        return false;
    }

    public int hashCode() {
        PkProgressBarOption pkProgressBarOption = this.pkProgressBarOption;
        if (pkProgressBarOption != null) {
            return pkProgressBarOption.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "ComponentsOption(pkProgressBarOption=" + this.pkProgressBarOption + ")";
    }

    public ComponentsOption(PkProgressBarOption pkProgressBarOption) {
        this.pkProgressBarOption = pkProgressBarOption;
    }

    public final int a() {
        Integer pkBarHeight;
        PkProgressBarOption pkProgressBarOption = this.pkProgressBarOption;
        if (pkProgressBarOption == null || !pkProgressBarOption.getTransForPkBar() || (pkBarHeight = this.pkProgressBarOption.getPkBarHeight()) == null) {
            return 0;
        }
        return pkBarHeight.intValue();
    }
}
