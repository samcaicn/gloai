package com.bytedance.android.livesdk.rank.entrance.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: RankEntranceData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0006\u0010\u0012\u001a\u00020\u0006J\u0015\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\u001b\u001a\u00020\u001cJ\t\u0010\u001d\u001a\u00020\u001cHÖ\u0001J\u0006\u0010\u001e\u001a\u00020\u0006J\b\u0010\u001f\u001a\u00020 H\u0016R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/model/RankEntranceData;", "", "data", "", "Lcom/bytedance/android/livesdk/rank/entrance/model/RankPage;", "displayKtv", "", "hidden", "icon", "Lcom/bytedance/android/live/base/model/ImageModel;", "(Ljava/util/List;ZZLcom/bytedance/android/live/base/model/ImageModel;)V", "getData", "()Ljava/util/List;", "getDisplayKtv", "()Z", "getHidden", "getIcon", "()Lcom/bytedance/android/live/base/model/ImageModel;", "canLoop", "component1", "component2", "component3", "component4", "copy", "equals", "other", "getFirstPage", "getPageSize", "", "hashCode", "isEmpty", "toString", "", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.rank.entrance.d.d, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class RankEntranceData {

    /* renamed from: a, reason: from toString */
    private final List<List<RankPage>> data;

    /* renamed from: b, reason: from toString */
    private final boolean displayKtv;

    /* renamed from: c, reason: from toString */
    private final boolean hidden;

    /* renamed from: d, reason: from toString */
    private final ImageModel icon;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, RankEntranceData.class)) {
            return false;
        }
        RankEntranceData rankEntranceData = (RankEntranceData) ZeusTransformUtils.preCheckCast(other, RankEntranceData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return l.a(this.data, rankEntranceData.data) && this.displayKtv == rankEntranceData.displayKtv && this.hidden == rankEntranceData.hidden && l.a(this.icon, rankEntranceData.icon);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        List<List<RankPage>> list = this.data;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        boolean z = this.displayKtv;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode + i) * 31;
        boolean z2 = this.hidden;
        int i3 = (i2 + (z2 ? 1 : z2 ? 1 : 0)) * 31;
        ImageModel imageModel = this.icon;
        return i3 + (imageModel != null ? imageModel.hashCode() : 0);
    }

    public RankEntranceData(List<? extends List<RankPage>> list, boolean z, boolean z2, ImageModel imageModel) {
        List<List<RankPage>> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(list2, "data");
        this.data = list2;
        this.displayKtv = z;
        this.hidden = z2;
        this.icon = imageModel;
    }

    public final List<List<RankPage>> e() {
        return this.data;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getDisplayKtv() {
        return this.displayKtv;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getHidden() {
        return this.hidden;
    }

    /* renamed from: h, reason: from getter */
    public final ImageModel getIcon() {
        return this.icon;
    }

    public final boolean a() {
        return c() == 0;
    }

    public final RankPage b() {
        List list;
        List<List<RankPage>> list2 = this.data;
        if (!(!((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty())) {
            list2 = null;
        }
        if (list2 == null || (list = (List) ZeusTransformUtils.preCheckCast(list2.get(0), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return null;
        }
        if (!(!((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty())) {
            list = null;
        }
        if (list != null) {
            return (RankPage) ZeusTransformUtils.preCheckCast(list.get(0), RankPage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public final int c() {
        List<List<RankPage>> list = this.data;
        if (!(!((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty())) {
            list = null;
        }
        if (list == null) {
            return 0;
        }
        int i = 0;
        int i2 = 0;
        for (Object obj : (Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                s.b();
            }
            List list2 = (List) ZeusTransformUtils.preCheckCast(obj, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!(!((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty())) {
                list2 = null;
            }
            if (list2 != null) {
                int i4 = 0;
                for (Object obj2 : (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        s.b();
                    }
                    i++;
                    i4 = i5;
                }
            }
            i2 = i3;
        }
        return i;
    }

    public final boolean d() {
        return c() >= 2;
    }

    public String toString() {
        return "RankEntranceData(data=" + this.data + ", displayKtv=" + this.displayKtv + ", hidden=" + this.hidden + ", icon=" + this.icon + ')';
    }
}
