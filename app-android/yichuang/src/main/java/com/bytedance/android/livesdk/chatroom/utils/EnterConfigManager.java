package com.bytedance.android.livesdk.chatroom.utils;

import com.bytedance.android.live.room.EnterConfig;
import com.bytedance.android.live.room.IEnterConfigManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: EnterConfigManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0016J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/utils/EnterConfigManager;", "Lcom/bytedance/android/live/room/IEnterConfigManager;", "()V", "currentFragmentHashCode", "", "enterConfig", "Lcom/bytedance/android/live/room/EnterConfig;", "getEnterConfig", "Lcom/bytedance/android/live/room/IEnterConfigManager$IEnterConfig;", "initEnterConfig", "", "roomFragmentHashCode", "release", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.n.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class EnterConfigManager implements IEnterConfigManager {
    private EnterConfig a;
    private int b = -1;

    @Override // com.bytedance.android.live.room.IEnterConfigManager
    public void a(EnterConfig enterConfig, int i) {
        l.d(enterConfig, "enterConfig");
        this.a = enterConfig;
        this.b = i;
    }

    @Override // com.bytedance.android.live.room.IEnterConfigManager
    public void a(int i) {
        if (this.b != i) {
            return;
        }
        this.a = (EnterConfig) ZeusTransformUtils.preCheckCast((Object) null, EnterConfig.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.room.IEnterConfigManager
    public IEnterConfigManager.a a() {
        return (IEnterConfigManager.a) ZeusTransformUtils.preCheckCast(this.a, IEnterConfigManager.a.class, "com.byted.broadcast.lite");
    }
}
