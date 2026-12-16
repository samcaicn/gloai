package com.bytedance.android.live.broadcast.api.model;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: InteractEntranceResponse.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/model/GameOrientation;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "Portrait", "Landscape", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.broadcast.api.model.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public enum GameOrientation {
    Portrait(1),
    Landscape(2);

    private final int d;

    public static GameOrientation valueOf(String str) {
        return (GameOrientation) ZeusTransformUtils.preCheckCast(Enum.valueOf(GameOrientation.class, str), GameOrientation.class, "com.byted.broadcast.lite");
    }

    GameOrientation(int i) {
        this.d = i;
    }

    /* renamed from: a, reason: from getter */
    public final int getD() {
        return this.d;
    }
}
