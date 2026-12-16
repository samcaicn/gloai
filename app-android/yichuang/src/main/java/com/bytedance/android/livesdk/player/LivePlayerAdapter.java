package com.bytedance.android.livesdk.player;

import android.view.MotionEvent;
import com.bytedance.applog.server.Api;
import kotlin.Metadata;

/* compiled from: LivePlayerOptionsAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0004J\u0018\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\fJ \u0010\r\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/player/LivePlayerAdapter;", "", "()V", "getIntOptions", "", "player", "Lcom/ss/videoarch/liveplayer/VideoLiveManager;", Api.KEY_OPTIONS, "onTouchEvent", "", "livePlayer", Api.KEY_V1, "Landroid/view/MotionEvent;", "setIntOption", "option", "value", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerAdapter {
    public static final LivePlayerAdapter a = new LivePlayerAdapter();

    public final int a(com.ss.videoarch.a.i iVar, int i) {
        return -1;
    }

    public final void a(com.ss.videoarch.a.i iVar, int i, int i2) {
    }

    public final void a(com.ss.videoarch.a.i iVar, MotionEvent motionEvent) {
        kotlin.jvm.internal.l.e(motionEvent, Api.KEY_V1);
    }

    private LivePlayerAdapter() {
    }
}
