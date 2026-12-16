package com.bytedance.android.livesdkapi.depend.model.broadcast;

import kotlin.Metadata;

/* compiled from: IBroadcastStream.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/broadcast/IBroadcastStream;", "", "createPlayer", "Lcom/bytedance/android/livesdkapi/depend/model/broadcast/IBroadcastPlayer;", "startAudioPlayer", "", "livebase_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IBroadcastStream {
    IBroadcastPlayer createPlayer();

    void startAudioPlayer();
}
