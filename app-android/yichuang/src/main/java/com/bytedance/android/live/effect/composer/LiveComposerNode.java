package com.bytedance.android.live.effect.composer;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveComposerNode.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B/\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB\u000f\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\u0000¢\u0006\u0002\u0010\fJ\b\u0010\"\u001a\u00020\u0003H\u0016R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/bytedance/android/live/effect/composer/LiveComposerNode;", "", "panel", "", "effectId", "path", "isWithoutFace", "", "updateTime", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJ)V", "node", "(Lcom/bytedance/android/live/effect/composer/LiveComposerNode;)V", "coexistGroup", "", "", "getCoexistGroup", "()Ljava/util/List;", "getEffectId", "()Ljava/lang/String;", "()Z", "getPanel", "getPath", "tagList", "Lcom/bytedance/android/live/effect/composer/LiveComposerTagNode;", "getTagList", "getUpdateTime", "()J", "setUpdateTime", "(J)V", "use", "getUse", "setUse", "(Z)V", "toString", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.d.c, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveComposerNode {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final String panel;

    /* renamed from: b, reason: collision with root package name and from toString */
    private final String effectId;

    /* renamed from: c, reason: collision with root package name and from toString */
    private final String path;

    /* renamed from: d, reason: from toString */
    private final boolean isWithoutFace;

    /* renamed from: e, reason: from toString */
    private long updateTime;

    /* renamed from: f, reason: from toString */
    private final List<Integer> coexistGroup;

    /* renamed from: g, reason: from toString */
    private final List<LiveComposerTagNode> tagList;

    /* renamed from: h, reason: from toString */
    private boolean use;

    /* renamed from: a, reason: from getter */
    public final String getPanel() {
        return this.panel;
    }

    /* renamed from: b, reason: from getter */
    public final String getEffectId() {
        return this.effectId;
    }

    /* renamed from: c, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsWithoutFace() {
        return this.isWithoutFace;
    }

    public final void a(long j) {
        this.updateTime = j;
    }

    /* renamed from: e, reason: from getter */
    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final List<Integer> f() {
        return this.coexistGroup;
    }

    public final List<LiveComposerTagNode> g() {
        return this.tagList;
    }

    public final void a(boolean z) {
        this.use = z;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getUse() {
        return this.use;
    }

    public LiveComposerNode(String str, String str2, String str3, boolean z, long j) {
        l.d(str, "panel");
        l.d(str2, "effectId");
        l.d(str3, "path");
        this.coexistGroup = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.tagList = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.panel = str;
        this.effectId = str2;
        this.path = str3;
        this.isWithoutFace = z;
        this.updateTime = j;
    }

    public LiveComposerNode(LiveComposerNode liveComposerNode) {
        l.d(liveComposerNode, "node");
        List<Integer> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.coexistGroup = list;
        List<LiveComposerTagNode> list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.tagList = list2;
        this.panel = liveComposerNode.panel;
        this.effectId = liveComposerNode.effectId;
        this.path = liveComposerNode.path;
        this.isWithoutFace = liveComposerNode.isWithoutFace;
        this.updateTime = liveComposerNode.updateTime;
        this.use = liveComposerNode.use;
        list.addAll((Collection) ZeusTransformUtils.preCheckCast(liveComposerNode.coexistGroup, Collection.class, "com.byted.broadcast.lite"));
        list2.addAll((Collection) ZeusTransformUtils.preCheckCast(liveComposerNode.tagList, Collection.class, "com.byted.broadcast.lite"));
    }

    public String toString() {
        return "LiveComposerNode(panel='" + this.panel + "', effectId='" + this.effectId + "', path='" + this.path + "', isWithoutFace=" + this.isWithoutFace + ", updateTime=" + this.updateTime + ", coexistGroup=" + this.coexistGroup + ", use=" + this.use + ", tagList=" + this.tagList + ')';
    }
}
