package com.bytedance.android.livesdk.chatroom.record;

import com.bytedance.android.livesdk.al.g;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: LiveRecordService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0001$B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\bH\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\nH\u0016J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\fH\u0016J\u0018\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0010H\u0016J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u001b\u001a\u00020\u0004H\u0016J\b\u0010\u001c\u001a\u00020\u0004H\u0016J\b\u0010\u001d\u001a\u00020\u0010H\u0016J\u0010\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\nH\u0016J\u0010\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\fH\u0016J\u0010\u0010 \u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\bH\u0016J\u0010\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0004H\u0016J\u0010\u0010#\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/record/LiveRecordService;", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService;", "()V", "isClearScreen", "", "isLivePublishVideo", "needClearRecordFilePathList", "", "", "publishStatusChangeListenerList", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService$PublishStatusListener;", "recordStatusChangeListenerList", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService$RecordStatusChangeListener;", "recording", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService$RecordStatus;", "addNeedDeleteVideoPath", "", "path", "addPublishStatusListener", "listener", "addRecordStatsChangeListener", "changePublishStatus", "status", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService$PublishStatus;", "progress", "", "deleteLastVideo", "isPreview", "isRecording", "release", "removePublishStatusListener", "removeRecordStatsChangeListener", "removeVideo", "setClearScreen", "clearScreen", "setRecordStatus", "Provider", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.record.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveRecordService implements ILiveRecordService {
    private List<String> a = (List) ZeusTransformUtils.preCheckCast(new CopyOnWriteArrayList(), List.class, "com.byted.broadcast.lite");
    private ILiveRecordService.RecordStatus b = ILiveRecordService.RecordStatus.UNKONW;
    private List<ILiveRecordService.RecordStatusChangeListener> c = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private List<ILiveRecordService.PublishStatusListener> d = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private boolean e;
    private boolean f;

    public void setRecordStatus(ILiveRecordService.RecordStatus recording) {
        l.d(recording, "recording");
        this.b = recording;
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((ILiveRecordService.RecordStatusChangeListener) ZeusTransformUtils.preCheckCast(it.next(), ILiveRecordService.RecordStatusChangeListener.class, "com.byted.broadcast.lite")).onChange(recording);
        }
    }

    public boolean isRecording() {
        return this.b == ILiveRecordService.RecordStatus.RECORDING;
    }

    public boolean isPreview() {
        return this.b == ILiveRecordService.RecordStatus.PREVIEW;
    }

    /* renamed from: isLivePublishVideo, reason: from getter */
    public boolean getE() {
        return this.e;
    }

    /* renamed from: isClearScreen, reason: from getter */
    public boolean getF() {
        return this.f;
    }

    public void setClearScreen(boolean clearScreen) {
        this.f = clearScreen;
    }

    public void changePublishStatus(ILiveRecordService.PublishStatus status, int progress) {
        l.d(status, "status");
        if (status == ILiveRecordService.PublishStatus.PUBLISH_START) {
            this.e = true;
        }
        if (this.e) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.d, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((ILiveRecordService.PublishStatusListener) ZeusTransformUtils.preCheckCast(it.next(), ILiveRecordService.PublishStatusListener.class, "com.byted.broadcast.lite")).onChange(status, progress);
            }
            if (status == ILiveRecordService.PublishStatus.PUBLISH_FAILED || status == ILiveRecordService.PublishStatus.PUBLISH_FINISH) {
                this.e = false;
            }
        }
    }

    public void addRecordStatsChangeListener(ILiveRecordService.RecordStatusChangeListener listener) {
        ILiveRecordService.RecordStatusChangeListener recordStatusChangeListener = (ILiveRecordService.RecordStatusChangeListener) ZeusTransformUtils.wrapperContextForParams(listener, ILiveRecordService.RecordStatusChangeListener.class, "com.byted.broadcast.lite");
        l.d(recordStatusChangeListener, "listener");
        if (this.c.contains(recordStatusChangeListener)) {
            return;
        }
        this.c.add(recordStatusChangeListener);
    }

    public void removeRecordStatsChangeListener(ILiveRecordService.RecordStatusChangeListener listener) {
        ILiveRecordService.RecordStatusChangeListener recordStatusChangeListener = (ILiveRecordService.RecordStatusChangeListener) ZeusTransformUtils.wrapperContextForParams(listener, ILiveRecordService.RecordStatusChangeListener.class, "com.byted.broadcast.lite");
        l.d(recordStatusChangeListener, "listener");
        if (this.c.contains(recordStatusChangeListener)) {
            this.c.remove(recordStatusChangeListener);
        }
    }

    public void addPublishStatusListener(ILiveRecordService.PublishStatusListener listener) {
        ILiveRecordService.PublishStatusListener publishStatusListener = (ILiveRecordService.PublishStatusListener) ZeusTransformUtils.wrapperContextForParams(listener, ILiveRecordService.PublishStatusListener.class, "com.byted.broadcast.lite");
        l.d(publishStatusListener, "listener");
        if (this.d.contains(publishStatusListener)) {
            return;
        }
        this.d.add(publishStatusListener);
    }

    public void removePublishStatusListener(ILiveRecordService.PublishStatusListener listener) {
        ILiveRecordService.PublishStatusListener publishStatusListener = (ILiveRecordService.PublishStatusListener) ZeusTransformUtils.wrapperContextForParams(listener, ILiveRecordService.PublishStatusListener.class, "com.byted.broadcast.lite");
        l.d(publishStatusListener, "listener");
        if (this.d.contains(publishStatusListener)) {
            this.d.remove(publishStatusListener);
        }
    }

    public void addNeedDeleteVideoPath(String path) {
        l.d(path, "path");
        this.a.add(path);
    }

    public void deleteLastVideo() {
        String str = (String) ZeusTransformUtils.preCheckCast(s.j(this.a), String.class, "com.byted.broadcast.lite");
        if (str != null) {
            this.a.remove(str);
            b bVar = new b();
            String[][] strArr = new String[1];
            String[] strArr2 = new String[1];
            for (int i = 0; i < 1; i++) {
                strArr2[i] = str;
            }
            strArr[0] = strArr2;
            bVar.execute1(strArr);
        }
    }

    public void removeVideo(String path) {
        l.d(path, "path");
        if (this.a.contains(path)) {
            this.a.remove(path);
        }
    }

    public void release() {
        b bVar = new b();
        Object[] array = ((Collection) ZeusTransformUtils.preCheckCast(this.a, Collection.class, "com.byted.broadcast.lite")).toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        bVar.execute1(new String[][]{(String[]) array});
        this.a.clear();
        changePublishStatus(ILiveRecordService.PublishStatus.PUBLISH_FAILED, 0);
        this.d.clear();
        setRecordStatus(ILiveRecordService.RecordStatus.UNKONW);
        this.c.clear();
        this.b = ILiveRecordService.RecordStatus.UNKONW;
        this.e = false;
        this.f = false;
    }

    /* compiled from: LiveRecordService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/record/LiveRecordService$Provider;", "Lcom/bytedance/android/livesdk/service/LiveImplProvider$Provider;", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService;", "()V", "setup", "Lcom/bytedance/android/livesdk/service/LiveImplProvider$Provider$Config;", "config", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.record.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements g.b<ILiveRecordService> {
        @Override // com.bytedance.android.livesdk.al.g.b
        public g.b.a<ILiveRecordService> setup(g.b.a<ILiveRecordService> aVar) {
            l.d(aVar, "config");
            g.b.a<ILiveRecordService> a = aVar.a(new LiveRecordService()).a();
            l.b(a, "config.provideWith(LiveR…dService()).asSingleton()");
            return a;
        }
    }
}
