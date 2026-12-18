package com.bytedance.android.live.pushstream;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.pushstream.report.IPushStreamReport;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.Metadata;

/* compiled from: IPushStreamService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\fH&J\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000bH&J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H&J\b\u0010\u0019\u001a\u00020\u001aH'J\b\u0010\u001b\u001a\u00020\u001aH&¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/live/pushstream/IPushStreamService;", "Lcom/bytedance/android/live/base/IService;", "createGuestAudioFactory", "Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "context", "Landroid/content/Context;", "createGuestClient", "Lcom/ss/avframework/livestreamv2/core/Client;", "config", "Lcom/ss/avframework/livestreamv2/core/interact/model/InteractConfig;", "createLiveStreamWithConfig", "Lcom/bytedance/android/live/pushstream/ILiveStream;", "Lcom/bytedance/android/live/pushstream/LiveStreamConfig;", "getCameraCaptureInst", "Lcom/bytedance/android/live/pushstream/capture/AbsCameraCapture;", "surfaceView", "Landroid/view/SurfaceView;", "liveStream", "getRecordLiveStream", "getStreamReporter", "Lcom/bytedance/android/live/pushstream/report/IPushStreamReport;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "statusResultListener", "Lcom/bytedance/android/live/pushstream/report/IStatusResultListener;", "init", "", "releaseRecordLiveStream", "livepushstream-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.pushstream.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IPushStreamService extends IService {
    com.ss.avframework.livestreamv2.c_.b createGuestClient(Context context, com.ss.avframework.livestreamv2.c_.b_.e_.b bVar);

    b getRecordLiveStream(Context context);

    IPushStreamReport getStreamReporter(Room room, com.bytedance.android.live.pushstream.report.b bVar);

    void releaseRecordLiveStream();
}
