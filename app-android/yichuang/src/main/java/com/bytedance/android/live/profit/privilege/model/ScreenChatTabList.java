package com.bytedance.android.live.profit.privilege.model;

import com.bytedance.android.live.profit.privilege.model.ScreenChatTabResponse;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: ScreenChatTabList.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J\t\u0010\u0019\u001a\u00020\u000bHÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\tHÖ\u0001J\u0006\u0010\u001e\u001a\u00020\u0006J\t\u0010\u001f\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0012R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/bytedance/android/live/profit/privilege/model/ScreenChatTabList;", "", "list", "", "Lcom/bytedance/android/live/profit/privilege/model/ScreenChatTabResponse$TabItem;", "isPrivilegeBarrageAvailable", "", "hasAdminTab", "adminTabIndex", "", "errorReason", "", "(Ljava/util/List;ZZILjava/lang/String;)V", "getAdminTabIndex", "()I", "getErrorReason", "()Ljava/lang/String;", "getHasAdminTab", "()Z", "getList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "isEmpty", "toString", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.profit.privilege.model.b, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class ScreenChatTabList {

    /* renamed from: a, reason: from toString */
    private final List<ScreenChatTabResponse.TabItem> list;

    /* renamed from: b, reason: from toString */
    private final boolean isPrivilegeBarrageAvailable;

    /* renamed from: c, reason: from toString */
    private final boolean hasAdminTab;

    /* renamed from: d, reason: from toString */
    private final int adminTabIndex;

    /* renamed from: e, reason: from toString */
    private final String errorReason;

    public ScreenChatTabList() {
        this(null, false, false, 0, null, 31, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, ScreenChatTabList.class)) {
            return false;
        }
        ScreenChatTabList screenChatTabList = (ScreenChatTabList) ZeusTransformUtils.preCheckCast(other, ScreenChatTabList.class, "com.byted.broadcast.lite");
        return l.a(this.list, screenChatTabList.list) && this.isPrivilegeBarrageAvailable == screenChatTabList.isPrivilegeBarrageAvailable && this.hasAdminTab == screenChatTabList.hasAdminTab && this.adminTabIndex == screenChatTabList.adminTabIndex && l.a(this.errorReason, screenChatTabList.errorReason);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        List<ScreenChatTabResponse.TabItem> list = this.list;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        boolean z = this.isPrivilegeBarrageAvailable;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode + i) * 31;
        boolean z2 = this.hasAdminTab;
        int i3 = (((i2 + (z2 ? 1 : z2 ? 1 : 0)) * 31) + this.adminTabIndex) * 31;
        String str = this.errorReason;
        return i3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ScreenChatTabList(list=" + this.list + ", isPrivilegeBarrageAvailable=" + this.isPrivilegeBarrageAvailable + ", hasAdminTab=" + this.hasAdminTab + ", adminTabIndex=" + this.adminTabIndex + ", errorReason=" + this.errorReason + ")";
    }

    public ScreenChatTabList(List<ScreenChatTabResponse.TabItem> list, boolean z, boolean z2, int i, String str) {
        List<ScreenChatTabResponse.TabItem> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "list");
        l.d(str, "errorReason");
        this.list = list2;
        this.isPrivilegeBarrageAvailable = z;
        this.hasAdminTab = z2;
        this.adminTabIndex = i;
        this.errorReason = str;
    }

    public /* synthetic */ ScreenChatTabList(List list, boolean z, boolean z2, int i, String str, int i2, g gVar) {
        this((i2 & 1) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? true : z, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? -1 : i, (i2 & 16) != 0 ? "" : str);
    }

    public final List<ScreenChatTabResponse.TabItem> b() {
        return this.list;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsPrivilegeBarrageAvailable() {
        return this.isPrivilegeBarrageAvailable;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getHasAdminTab() {
        return this.hasAdminTab;
    }

    /* renamed from: e, reason: from getter */
    public final int getAdminTabIndex() {
        return this.adminTabIndex;
    }

    /* renamed from: f, reason: from getter */
    public final String getErrorReason() {
        return this.errorReason;
    }

    public final boolean a() {
        return this.list.isEmpty();
    }
}
