package com.bytedance.android.live.pushstream;

import android.content.Context;
import android.view.SurfaceView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.pushstream.h;
import com.bytedance.android.live.pushstream.monitor.PushStreamLogUploader;
import com.bytedance.android.live.pushstream.monitor.PushStreamLoggerImpl;
import com.bytedance.android.live.pushstream.monitor.PushStreamMonitorReport;
import com.bytedance.android.live.pushstream.report.IPushStreamReport;
import com.bytedance.android.live.pushstream.report.NewPushStreamReporter;
import com.bytedance.android.live.pushstream.utils.PushStreamHelper;
import com.bytedance.android.livesdk.chatroom.g_.e;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PushStreamService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 *2\u00020\u0001:\u0002*+B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u001bH\u0016J\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\u0014\u0010 \u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0018\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020(H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR(\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\f@GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006,"}, d2 = {"Lcom/bytedance/android/live/pushstream/PushStreamService;", "Lcom/bytedance/android/live/pushstream/IPushStreamService;", "()V", "liveStream", "Lcom/bytedance/android/live/pushstream/ILiveStream;", "<set-?>", "Lcom/bytedance/android/live/pushstream/IStreamInHouseService;", "streamInHouseService", "getStreamInHouseService", "()Lcom/bytedance/android/live/pushstream/IStreamInHouseService;", "setStreamInHouseService", "(Lcom/bytedance/android/live/pushstream/IStreamInHouseService;)V", "Lcom/bytedance/android/live/pushstream/IStreamToBService;", "streamToBService", "getStreamToBService", "()Lcom/bytedance/android/live/pushstream/IStreamToBService;", "setStreamToBService", "(Lcom/bytedance/android/live/pushstream/IStreamToBService;)V", "createGuestAudioFactory", "Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "context", "Landroid/content/Context;", "createGuestClient", "Lcom/ss/avframework/livestreamv2/core/Client;", "config", "Lcom/ss/avframework/livestreamv2/core/interact/model/InteractConfig;", "createLiveStreamWithConfig", "Lcom/bytedance/android/live/pushstream/LiveStreamConfig;", "getCameraCaptureInst", "Lcom/bytedance/android/live/pushstream/capture/AbsCameraCapture;", "surfaceView", "Landroid/view/SurfaceView;", "getRecordLiveStream", "getStreamReporter", "Lcom/bytedance/android/live/pushstream/report/IPushStreamReport;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "statusResultListener", "Lcom/bytedance/android/live/pushstream/report/IStatusResultListener;", "init", "", "releaseRecordLiveStream", "Companion", "GuestAudioFactory", "livepushstream-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PushStreamService implements IPushStreamService {
    private static final com.bytedance.android.live.pushstream.di.f diComponent;
    private com.bytedance.android.live.pushstream.b liveStream;
    private IStreamInHouseService streamInHouseService;
    private IStreamToBService streamToBService;

    public PushStreamService() {
        diComponent.a(this);
        com.bytedance.android.live.m.e.a((Class<IService>) IPushStreamService.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
    }

    public final IStreamInHouseService getStreamInHouseService() {
        return this.streamInHouseService;
    }

    @Inject
    public final void setStreamInHouseService(IStreamInHouseService iStreamInHouseService) {
        this.streamInHouseService = (IStreamInHouseService) ZeusTransformUtils.wrapperContextForParams(iStreamInHouseService, IStreamInHouseService.class, "com.byted.broadcast.lite");
    }

    public final IStreamToBService getStreamToBService() {
        return this.streamToBService;
    }

    @Inject
    public final void setStreamToBService(IStreamToBService iStreamToBService) {
        this.streamToBService = (IStreamToBService) ZeusTransformUtils.wrapperContextForParams(iStreamToBService, IStreamToBService.class, "com.byted.broadcast.lite");
    }

    static {
        com.bytedance.android.live.pushstream.di.f a = com.bytedance.android.live.pushstream.di.a.a();
        l.b(a, "Dagger_PushStreamComponent.create()");
        diComponent = a;
    }

    public void init() {
        PushStreamHelper.a.a();
    }

    public com.bytedance.android.live.pushstream.b createLiveStreamWithConfig(h hVar) {
        com.bytedance.android.live.pushstream.b a;
        l.d(hVar, "config");
        IStreamInHouseService iStreamInHouseService = this.streamInHouseService;
        if (iStreamInHouseService == null || (a = iStreamInHouseService.a(hVar)) == null) {
            IStreamToBService iStreamToBService = this.streamToBService;
            a = iStreamToBService != null ? iStreamToBService.a(hVar) : null;
        }
        if (a != null) {
            return a;
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException("live push stream must be null"), Throwable.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public com.ss.avframework.livestreamv2.c_.b createGuestClient(Context context, com.ss.avframework.livestreamv2.c_.b_.e_.b bVar) {
        h a = new h.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_stream_project_key, "string", "ttlive_stream_project_key"))).a((com.bytedance.android.live.pushstream.c.a) ZeusTransformUtils.preCheckCast(new PushStreamLogUploader(), com.bytedance.android.live.pushstream.c.a.class, "com.byted.broadcast.lite")).a((com.bytedance.android.live.pushstream.c.b) ZeusTransformUtils.preCheckCast(new PushStreamLoggerImpl(), com.bytedance.android.live.pushstream.c.b.class, "com.byted.broadcast.lite")).a(0).a((com.bytedance.android.live.pushstream.monitor.a) ZeusTransformUtils.preCheckCast(new PushStreamMonitorReport(), com.bytedance.android.live.pushstream.monitor.a.class, "com.byted.broadcast.lite")).a(true).a();
        l.b(a, "streamConfig");
        return createLiveStreamWithConfig(a).a(bVar);
    }

    public com.bytedance.android.livesdk.chatroom.g_.e createGuestAudioFactory(Context context) {
        return (com.bytedance.android.livesdk.chatroom.g_.e) ZeusTransformUtils.preCheckCast(new b(this, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), com.bytedance.android.livesdk.chatroom.g_.e.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public com.bytedance.android.live.pushstream.b getRecordLiveStream(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.pushstream.b bVar = this.liveStream;
        if (bVar != null) {
            return bVar;
        }
        PushStreamService pushStreamService = (PushStreamService) ZeusTransformUtils.preCheckCast(this, PushStreamService.class, "com.byted.broadcast.lite");
        h a = new h.a(context2).a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_stream_project_key, "string", "ttlive_stream_project_key"))).a((com.bytedance.android.live.pushstream.c.a) ZeusTransformUtils.preCheckCast(new PushStreamLogUploader(), com.bytedance.android.live.pushstream.c.a.class, "com.byted.broadcast.lite")).a((com.bytedance.android.live.pushstream.c.b) ZeusTransformUtils.preCheckCast(new PushStreamLoggerImpl(), com.bytedance.android.live.pushstream.c.b.class, "com.byted.broadcast.lite")).a(0).a((com.bytedance.android.live.pushstream.monitor.a) ZeusTransformUtils.preCheckCast(new PushStreamMonitorReport(), com.bytedance.android.live.pushstream.monitor.a.class, "com.byted.broadcast.lite")).a();
        l.b(a, "streamConfig");
        com.bytedance.android.live.pushstream.b createLiveStreamWithConfig = pushStreamService.createLiveStreamWithConfig(a);
        pushStreamService.liveStream = createLiveStreamWithConfig;
        return createLiveStreamWithConfig;
    }

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public void releaseRecordLiveStream() {
        com.bytedance.android.live.pushstream.b bVar = this.liveStream;
        if (bVar != null) {
            bVar.a();
        }
        this.liveStream = (com.bytedance.android.live.pushstream.b) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.live.pushstream.b.class, "com.byted.broadcast.lite");
    }

    public com.bytedance.android.live.pushstream.a.a getCameraCaptureInst(SurfaceView surfaceView, com.bytedance.android.live.pushstream.b bVar) {
        com.bytedance.android.live.pushstream.b bVar2 = (com.bytedance.android.live.pushstream.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.pushstream.b.class, "com.byted.broadcast.lite");
        l.d(surfaceView, "surfaceView");
        l.d(bVar2, "liveStream");
        return (com.bytedance.android.live.pushstream.a.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.pushstream.a.b(surfaceView, bVar2), com.bytedance.android.live.pushstream.a.a_.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.pushstream.IPushStreamService
    public IPushStreamReport getStreamReporter(Room room, com.bytedance.android.live.pushstream.report.b bVar) {
        com.bytedance.android.live.pushstream.report.b bVar2 = (com.bytedance.android.live.pushstream.report.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.pushstream.report.b.class, "com.byted.broadcast.lite");
        l.d(room, "room");
        l.d(bVar2, "statusResultListener");
        return (IPushStreamReport) ZeusTransformUtils.preCheckCast(new NewPushStreamReporter(room, bVar2, 0L, 4, null), IPushStreamReport.class, "com.byted.broadcast.lite");
    }

    /* compiled from: PushStreamService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/pushstream/PushStreamService$GuestAudioFactory;", "Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "mContext", "Landroid/content/Context;", "(Lcom/bytedance/android/live/pushstream/PushStreamService;Landroid/content/Context;)V", "create", "Lcom/ss/avframework/livestreamv2/core/Client;", "config", "Lcom/ss/avframework/livestreamv2/core/interact/model/InteractConfig;", "livepushstream-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final class b implements com.bytedance.android.livesdk.chatroom.g_.e {
        final /* synthetic */ PushStreamService a;
        private final Context b;

        @Override // com.bytedance.android.livesdk.chatroom.g_.e
        public /* synthetic */ void b(boolean z) {
            e.CC.$default$b(this, z);
        }

        @Override // com.bytedance.android.livesdk.chatroom.g_.e
        public /* synthetic */ com.ss.avframework.livestreamv2.c_.j d() {
            return e.CC.$default$d(this);
        }

        @Override // com.bytedance.android.livesdk.chatroom.g_.e
        public /* synthetic */ com.bytedance.android.live.pushstream.b e() {
            return e.CC.$default$e(this);
        }

        @Override // com.bytedance.android.livesdk.chatroom.g_.e
        public /* synthetic */ void f() {
            e.CC.$default$f(this);
        }

        public b(PushStreamService pushStreamService, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = pushStreamService;
            this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.livesdk.chatroom.g_.e
        public com.ss.avframework.livestreamv2.c_.b a(com.ss.avframework.livestreamv2.c_.b_.e_.b bVar) {
            l.d(bVar, "config");
            h a = new h.a(this.b).a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_stream_project_key, "string", "ttlive_stream_project_key"))).a((com.bytedance.android.live.pushstream.c.a) ZeusTransformUtils.preCheckCast(new PushStreamLogUploader(), com.bytedance.android.live.pushstream.c.a.class, "com.byted.broadcast.lite")).a((com.bytedance.android.live.pushstream.c.b) ZeusTransformUtils.preCheckCast(new PushStreamLoggerImpl(), com.bytedance.android.live.pushstream.c.b.class, "com.byted.broadcast.lite")).a(0).a((com.bytedance.android.live.pushstream.monitor.a) ZeusTransformUtils.preCheckCast(new PushStreamMonitorReport(), com.bytedance.android.live.pushstream.monitor.a.class, "com.byted.broadcast.lite")).a(true).a();
            PushStreamService pushStreamService = this.a;
            l.b(a, "streamConfig");
            return pushStreamService.createLiveStreamWithConfig(a).a(bVar);
        }
    }
}
