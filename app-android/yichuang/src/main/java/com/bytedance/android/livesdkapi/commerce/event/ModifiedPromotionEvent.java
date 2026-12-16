package com.bytedance.android.livesdkapi.commerce.event;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: ModifiedPromotionEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\u0003HÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdkapi/commerce/event/ModifiedPromotionEvent;", "", "num", "", "(I)V", "getNum", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class ModifiedPromotionEvent {
    private final int num;

    public ModifiedPromotionEvent() {
        this(0, 1, null);
    }

    public static /* synthetic */ ModifiedPromotionEvent copy$default(ModifiedPromotionEvent modifiedPromotionEvent, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = modifiedPromotionEvent.num;
        }
        return modifiedPromotionEvent.copy(i);
    }

    /* renamed from: component1, reason: from getter */
    public final int getNum() {
        return this.num;
    }

    public final ModifiedPromotionEvent copy(int num) {
        return new ModifiedPromotionEvent(num);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(other, ModifiedPromotionEvent.class)) {
            return this.num == ((ModifiedPromotionEvent) ZeusTransformUtils.preCheckCast(other, ModifiedPromotionEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).num;
        }
        return false;
    }

    public int hashCode() {
        return this.num;
    }

    public String toString() {
        return "ModifiedPromotionEvent(num=" + this.num + ")";
    }

    public ModifiedPromotionEvent(int i) {
        this.num = i;
    }

    public /* synthetic */ ModifiedPromotionEvent(int i, int i2, g gVar) {
        this((i2 & 1) != 0 ? 0 : i);
    }

    public final int getNum() {
        return this.num;
    }
}
