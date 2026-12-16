package com.bytedance.android.live.pushstream;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

/* compiled from: AudioFocusChangedEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/pushstream/AudioFocusChangedEvent;", "", "hasFocus", "", "(Z)V", "getHasFocus", "()Z", "livepushstream-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.pushstream.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AudioFocusChangedEvent {
    private final boolean a;

    public AudioFocusChangedEvent() {
        this(false, 1, null);
    }

    public AudioFocusChangedEvent(boolean z) {
        this.a = z;
    }

    public /* synthetic */ AudioFocusChangedEvent(boolean z, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? false : z);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getA() {
        return this.a;
    }
}
