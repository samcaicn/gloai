package com.bytedance.android.live.browser.jsbridge.event;

import com.bytedance.android.livesdk.message.model.ap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ShowFollowGuideEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/event/ShowFollowGuideEvent;", "", "message", "Lcom/bytedance/android/livesdk/message/model/FollowGuideMessage;", "(Lcom/bytedance/android/livesdk/message/model/FollowGuideMessage;)V", "getMessage", "()Lcom/bytedance/android/livesdk/message/model/FollowGuideMessage;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.event.y, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class ShowFollowGuideEvent {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final ap message;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(other, ShowFollowGuideEvent.class)) {
            return kotlin.jvm.internal.l.a(this.message, ((ShowFollowGuideEvent) ZeusTransformUtils.preCheckCast(other, ShowFollowGuideEvent.class, "com.byted.broadcast.lite")).message);
        }
        return false;
    }

    public int hashCode() {
        ap apVar = this.message;
        if (apVar != null) {
            return apVar.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "ShowFollowGuideEvent(message=" + this.message + ")";
    }

    public ShowFollowGuideEvent(ap apVar) {
        kotlin.jvm.internal.l.d(apVar, "message");
        this.message = apVar;
    }

    /* renamed from: a, reason: from getter */
    public final ap getMessage() {
        return this.message;
    }
}
