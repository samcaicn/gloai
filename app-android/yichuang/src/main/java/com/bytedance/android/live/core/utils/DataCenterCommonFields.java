package com.bytedance.android.live.core.utils;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: DataCenterExtensions.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/core/utils/DataCenterCommonFields;", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "isPortrait", "", "isAnchor", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;ZZ)V", "()Z", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "livecore_release"}, DataCenterCommonFields = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.utils.DataCenterCommonFields, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class DataCenterCommonFields {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final Room room;

    /* renamed from: b, reason: collision with root package name and from toString */
    private final boolean isPortrait;

    /* renamed from: c, reason: collision with root package name and from toString */
    private final boolean isAnchor;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, DataCenterCommonFields.class)) {
            return false;
        }
        DataCenterCommonFields dataCenterCommonFields = (DataCenterCommonFields) ZeusTransformUtils.preCheckCast(other, DataCenterCommonFields.class, "com.byted.broadcast.lite");
        return kotlin.jvm.internal.l.a(this.room, dataCenterCommonFields.room) && this.isPortrait == dataCenterCommonFields.isPortrait && this.isAnchor == dataCenterCommonFields.isAnchor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        Room room = this.room;
        int hashCode = (room != null ? room.hashCode() : 0) * 31;
        boolean z = this.isPortrait;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode + i) * 31;
        boolean z2 = this.isAnchor;
        return i2 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public String toString() {
        return "DataCenterCommonFields(room=" + this.room + ", isPortrait=" + this.isPortrait + ", isAnchor=" + this.isAnchor + ")";
    }

    public DataCenterCommonFields(Room room, boolean z, boolean z2) {
        this.room = room;
        this.isPortrait = z;
        this.isAnchor = z2;
    }

    /* renamed from: a, reason: from getter */
    public final Room getRoom() {
        return this.room;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsPortrait() {
        return this.isPortrait;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsAnchor() {
        return this.isAnchor;
    }
}
