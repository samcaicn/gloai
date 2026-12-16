package com.bytedance.android.live.user;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: IUserService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/user/AuthorizeResultWithSource;", "", "source", "Lcom/bytedance/android/live/user/VcdAuthorizationSource;", "result", "", "(Lcom/bytedance/android/live/user/VcdAuthorizationSource;Z)V", "getResult", "()Z", "getSource", "()Lcom/bytedance/android/live/user/VcdAuthorizationSource;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "account-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.user.a, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class AuthorizeResultWithSource {

    /* renamed from: a, reason: from toString */
    private final VcdAuthorizationSource source;

    /* renamed from: b, reason: from toString */
    private final boolean result;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, AuthorizeResultWithSource.class)) {
            return false;
        }
        AuthorizeResultWithSource authorizeResultWithSource = (AuthorizeResultWithSource) ZeusTransformUtils.preCheckCast(other, AuthorizeResultWithSource.class, "com.byted.broadcast.lite");
        return l.a(this.source, authorizeResultWithSource.source) && this.result == authorizeResultWithSource.result;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        VcdAuthorizationSource vcdAuthorizationSource = this.source;
        int hashCode = (vcdAuthorizationSource != null ? vcdAuthorizationSource.hashCode() : 0) * 31;
        boolean z = this.result;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode + i;
    }

    public String toString() {
        return "AuthorizeResultWithSource(source=" + this.source + ", result=" + this.result + ")";
    }

    public AuthorizeResultWithSource(VcdAuthorizationSource vcdAuthorizationSource, boolean z) {
        l.d(vcdAuthorizationSource, "source");
        this.source = vcdAuthorizationSource;
        this.result = z;
    }
}
