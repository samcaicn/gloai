package com.bytedance.forest.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.u;

/* compiled from: ResourceMetaData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u0004\u0018\u00010\nJ\b\u0010\u000b\u001a\u0004\u0018\u00010\fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/bytedance/forest/model/ResourceMetaData;", "", "()V", "metaInfo", "Lcom/bytedance/forest/model/BasicMetaInfo;", "getMetaInfo", "()Lcom/bytedance/forest/model/BasicMetaInfo;", "setMetaInfo", "(Lcom/bytedance/forest/model/BasicMetaInfo;)V", "asFileMeta", "Lcom/bytedance/forest/model/FileMetaInfo;", "asStreamMeta", "Lcom/bytedance/forest/model/StreamMetaInfo;", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.b.p, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ResourceMetaData {
    private BasicMetaInfo a;

    public final void a(BasicMetaInfo basicMetaInfo) {
        this.a = basicMetaInfo;
    }

    public final FileMetaInfo a() {
        BasicMetaInfo basicMetaInfo = this.a;
        if (!ZeusTransformUtils.instanceOf(basicMetaInfo, FileMetaInfo.class)) {
            basicMetaInfo = null;
        }
        if (basicMetaInfo == null) {
            return null;
        }
        if (basicMetaInfo != null) {
            return (FileMetaInfo) ZeusTransformUtils.preCheckCast(basicMetaInfo, FileMetaInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        throw new u("null cannot be cast to non-null type com.bytedance.forest.model.FileMetaInfo");
    }
}
