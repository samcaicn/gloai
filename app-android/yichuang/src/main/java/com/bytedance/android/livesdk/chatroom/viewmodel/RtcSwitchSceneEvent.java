package com.bytedance.android.livesdk.chatroom.viewmodel;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: IVoiceTalkRoomSubScene.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodel/RtcSwitchSceneEvent;", "Lcom/bytedance/android/livesdk/chatroom/viewmodel/SwitchSceneEvent;", "scene", "", "isFromBroadcast", "", "rtcExtInfo", "", "liveCoreExtInfo", "(IZLjava/lang/String;Ljava/lang/String;)V", "getLiveCoreExtInfo", "()Ljava/lang/String;", "getRtcExtInfo", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.o.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RtcSwitchSceneEvent extends SwitchSceneEvent {
    private final String a;
    private final String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RtcSwitchSceneEvent(int i, boolean z, String str, String str2) {
        super(i, z);
        l.d(str, "rtcExtInfo");
        l.d(str2, "liveCoreExtInfo");
        this.a = str;
        this.b = str2;
    }
}
