package com.bytedance.forest.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: ResourceMetaData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/bytedance/forest/model/FileMetaInfo;", "Lcom/bytedance/forest/model/BasicMetaInfo;", "file", "Ljava/io/File;", "from", "Lcom/bytedance/forest/model/ResourceFrom;", "(Ljava/io/File;Lcom/bytedance/forest/model/ResourceFrom;)V", "channelVersion", "", "getChannelVersion", "()Ljava/lang/Long;", "setChannelVersion", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getFile", "()Ljava/io/File;", "filePathUri", "Landroid/net/Uri;", "getFilePathUri", "()Landroid/net/Uri;", "setFilePathUri", "(Landroid/net/Uri;)V", "getFrom", "()Lcom/bytedance/forest/model/ResourceFrom;", "setFrom", "(Lcom/bytedance/forest/model/ResourceFrom;)V", "isCache", "", "()Z", "setCache", "(Z)V", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.b.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class FileMetaInfo extends BasicMetaInfo {
    private Long a;
    private final File b;
    private ResourceFrom c;

    public FileMetaInfo(File file, ResourceFrom resourceFrom) {
        l.d(file, "file");
        this.b = file;
        this.c = resourceFrom;
    }

    public /* synthetic */ FileMetaInfo(File file, ResourceFrom resourceFrom, int i, g gVar) {
        this(file, (i & 2) != 0 ? (ResourceFrom) ZeusTransformUtils.preCheckCast((Object) null, ResourceFrom.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : resourceFrom);
    }

    public final void a(ResourceFrom resourceFrom) {
        this.c = resourceFrom;
    }

    /* renamed from: b, reason: from getter */
    public final File getB() {
        return this.b;
    }

    /* renamed from: a, reason: from getter */
    public final Long getA() {
        return this.a;
    }

    public final void a(Long l) {
        this.a = l;
    }
}
