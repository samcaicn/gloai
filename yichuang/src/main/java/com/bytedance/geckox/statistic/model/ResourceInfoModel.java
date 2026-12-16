package com.bytedance.geckox.statistic.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ResourceInfoModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/bytedance/geckox/statistic/model/ResourceInfoModel;", "", "accessKey", "", "accessKeyResourceUsage", "", "ChannelCount", "", "businessVersion", "deleteOldDirCount", "(Ljava/lang/String;JILjava/lang/String;I)V", "getChannelCount", "()I", "getAccessKey", "()Ljava/lang/String;", "getAccessKeyResourceUsage", "()J", "getBusinessVersion", "getDeleteOldDirCount", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "geckox_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class ResourceInfoModel {
    private final int ChannelCount;
    private final String accessKey;
    private final long accessKeyResourceUsage;
    private final String businessVersion;
    private final int deleteOldDirCount;

    public static /* synthetic */ ResourceInfoModel copy$default(ResourceInfoModel resourceInfoModel, String str, long j, int i, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = resourceInfoModel.accessKey;
        }
        if ((i3 & 2) != 0) {
            j = resourceInfoModel.accessKeyResourceUsage;
        }
        long j2 = j;
        if ((i3 & 4) != 0) {
            i = resourceInfoModel.ChannelCount;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            str2 = resourceInfoModel.businessVersion;
        }
        String str3 = str2;
        if ((i3 & 16) != 0) {
            i2 = resourceInfoModel.deleteOldDirCount;
        }
        return resourceInfoModel.copy(str, j2, i4, str3, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAccessKey() {
        return this.accessKey;
    }

    /* renamed from: component2, reason: from getter */
    public final long getAccessKeyResourceUsage() {
        return this.accessKeyResourceUsage;
    }

    /* renamed from: component3, reason: from getter */
    public final int getChannelCount() {
        return this.ChannelCount;
    }

    /* renamed from: component4, reason: from getter */
    public final String getBusinessVersion() {
        return this.businessVersion;
    }

    /* renamed from: component5, reason: from getter */
    public final int getDeleteOldDirCount() {
        return this.deleteOldDirCount;
    }

    public final ResourceInfoModel copy(String accessKey, long accessKeyResourceUsage, int ChannelCount, String businessVersion, int deleteOldDirCount) {
        l.d(accessKey, "accessKey");
        l.d(businessVersion, "businessVersion");
        return new ResourceInfoModel(accessKey, accessKeyResourceUsage, ChannelCount, businessVersion, deleteOldDirCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, ResourceInfoModel.class)) {
            return false;
        }
        ResourceInfoModel resourceInfoModel = (ResourceInfoModel) ZeusTransformUtils.preCheckCast(other, ResourceInfoModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return l.a(this.accessKey, resourceInfoModel.accessKey) && this.accessKeyResourceUsage == resourceInfoModel.accessKeyResourceUsage && this.ChannelCount == resourceInfoModel.ChannelCount && l.a(this.businessVersion, resourceInfoModel.businessVersion) && this.deleteOldDirCount == resourceInfoModel.deleteOldDirCount;
    }

    public int hashCode() {
        String str = this.accessKey;
        int hashCode = str != null ? str.hashCode() : 0;
        long j = this.accessKeyResourceUsage;
        int i = ((((hashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.ChannelCount) * 31;
        String str2 = this.businessVersion;
        return ((i + (str2 != null ? str2.hashCode() : 0)) * 31) + this.deleteOldDirCount;
    }

    public String toString() {
        return "ResourceInfoModel(accessKey=" + this.accessKey + ", accessKeyResourceUsage=" + this.accessKeyResourceUsage + ", ChannelCount=" + this.ChannelCount + ", businessVersion=" + this.businessVersion + ", deleteOldDirCount=" + this.deleteOldDirCount + ")";
    }

    public ResourceInfoModel(String str, long j, int i, String str2, int i2) {
        l.d(str, "accessKey");
        l.d(str2, "businessVersion");
        this.accessKey = str;
        this.accessKeyResourceUsage = j;
        this.ChannelCount = i;
        this.businessVersion = str2;
        this.deleteOldDirCount = i2;
    }

    public final String getAccessKey() {
        return this.accessKey;
    }

    public final long getAccessKeyResourceUsage() {
        return this.accessKeyResourceUsage;
    }

    public final int getChannelCount() {
        return this.ChannelCount;
    }

    public final String getBusinessVersion() {
        return this.businessVersion;
    }

    public final int getDeleteOldDirCount() {
        return this.deleteOldDirCount;
    }
}
