package com.bytedance.android.live.liveinteract.api.b.model;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LinkApplyType.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/liveinteract/api/chatroom/model/LinkMatchType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NONE", "MATCH", "AGAIN_MATCH", "SHAKE_MATCH", "AGAIN_SHAKE", "Companion", "liveinteract-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.api.b.model.LinkMatchType, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public enum LinkMatchType {
    NONE("none"),
    MATCH("match"),
    AGAIN_MATCH("again_match"),
    SHAKE_MATCH("shake_match"),
    AGAIN_SHAKE("again_shake");

    public static final a f = new a(null);
    private final String h;

    public static LinkMatchType valueOf(String str) {
        return (LinkMatchType) ZeusTransformUtils.preCheckCast(Enum.valueOf(LinkMatchType.class, str), LinkMatchType.class, "com.byted.broadcast.lite");
    }

    LinkMatchType(String str) {
        this.h = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getH() {
        return this.h;
    }

    /* compiled from: LinkApplyType.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/api/chatroom/model/LinkMatchType$Companion;", "", "()V", "getMatchType", "Lcom/bytedance/android/live/liveinteract/api/chatroom/model/LinkMatchType;", "value", "", "liveinteract-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.api.b.c.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        @JvmStatic
        public final LinkMatchType a(String str) {
            l.d(str, "value");
            return l.a(str, LinkMatchType.MATCH.getH()) ? LinkMatchType.MATCH : l.a(str, LinkMatchType.AGAIN_MATCH.getH()) ? LinkMatchType.AGAIN_MATCH : l.a(str, LinkMatchType.SHAKE_MATCH.getH()) ? LinkMatchType.SHAKE_MATCH : l.a(str, LinkMatchType.AGAIN_SHAKE.getH()) ? LinkMatchType.AGAIN_SHAKE : LinkMatchType.NONE;
        }
    }
}
