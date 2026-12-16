package com.bytedance.android.live.com.bytedance.android.live.pushstream;

import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: AudioFocusChangedEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/com/bytedance/android/live/pushstream/AudioFocusChangedEvent;", "", "hasFocus", "", "(Z)V", "getHasFocus", "()Z", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AudioFocusChangedEvent {
    private final boolean hasFocus;

    public AudioFocusChangedEvent() {
        this(false, 1, null);
    }

    public AudioFocusChangedEvent(boolean z) {
        this.hasFocus = z;
    }

    public /* synthetic */ AudioFocusChangedEvent(boolean z, int i, g gVar) {
        this((i & 1) != 0 ? false : z);
    }

    public final boolean getHasFocus() {
        return this.hasFocus;
    }
}
