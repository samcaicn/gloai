package com.bytedance.android.livehostapi.business.depend.floatwindow;

import android.os.Bundle;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.n;

/* compiled from: FloatWindowContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livehostapi/business/depend/floatwindow/FloatWindowContext;", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "videoSize", "Lkotlin/Pair;", "", "arguments", "Landroid/os/Bundle;", "param", "", "", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Lkotlin/Pair;Landroid/os/Bundle;Ljava/util/Map;)V", "getArguments", "()Landroid/os/Bundle;", "getParam", "()Ljava/util/Map;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getVideoSize", "()Lkotlin/Pair;", "hostapp-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FloatWindowContext {
    private final Bundle arguments;
    private final Map<String, String> param;
    private final Room room;
    private final n<Integer, Integer> videoSize;

    public FloatWindowContext(Room room, n<Integer, Integer> nVar, Bundle bundle, Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(room, "room");
        l.d(nVar, "videoSize");
        l.d(bundle, "arguments");
        l.d(map2, "param");
        this.room = room;
        this.videoSize = nVar;
        this.arguments = bundle;
        this.param = map2;
    }

    public final Room getRoom() {
        return this.room;
    }

    public final n<Integer, Integer> getVideoSize() {
        return this.videoSize;
    }

    public final Bundle getArguments() {
        return this.arguments;
    }

    public final Map<String, String> getParam() {
        return this.param;
    }
}
