package com.bytedance.android.live.liveinteract.api.b.model;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LinkApplyType.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/api/chatroom/model/LinkApplyType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "NORMAL", "SONG", "MATCH", "CITY", "CITYSONG", "liveinteract-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public enum LinkApplyType {
    NORMAL(0),
    SONG(1),
    MATCH(2),
    CITY(4),
    CITYSONG(5);

    private final int g;

    public static LinkApplyType valueOf(String str) {
        return (LinkApplyType) ZeusTransformUtils.preCheckCast(Enum.valueOf(LinkApplyType.class, str), LinkApplyType.class, "com.byted.broadcast.lite");
    }

    LinkApplyType(int i) {
        this.g = i;
    }

    /* renamed from: a, reason: from getter */
    public final int getG() {
        return this.g;
    }
}
