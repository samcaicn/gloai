package com.bytedance.android.livesdk.player.api;

import android.content.Context;
import kotlin.Metadata;

/* compiled from: IPlayerAudioFocusController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u001c\u0010\u000b\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\nH&¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/player/api/IPlayerAudioFocusController;", "", "abandonAudioFocus", "", "context", "Landroid/content/Context;", "audioLostFocusTime", "", "listenAudioFocusInBackground", "enable", "", "requestAudioFocus", "mute", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.api.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IPlayerAudioFocusController {
    void a(Context context);

    void a(boolean z);

    boolean a(Context context, boolean z);

    long b();
}
