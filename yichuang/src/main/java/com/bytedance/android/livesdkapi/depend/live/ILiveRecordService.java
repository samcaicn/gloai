package com.bytedance.android.livesdkapi.depend.live;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ILiveRecordService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0004\u001f !\"J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\nH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\u0012H&J\b\u0010\u0014\u001a\u00020\u0012H&J\b\u0010\u0015\u001a\u00020\u0012H&J\b\u0010\u0016\u001a\u00020\u0003H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\nH&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0012H&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH&¨\u0006#"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService;", "", "addNeedDeleteVideoPath", "", "path", "", "addPublishStatusListener", "listener", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService$PublishStatusListener;", "addRecordStatsChangeListener", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService$RecordStatusChangeListener;", "changePublishStatus", "status", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService$PublishStatus;", "progress", "", "deleteLastVideo", "isClearScreen", "", "isLivePublishVideo", "isPreview", "isRecording", "release", "removePublishStatusListener", "removeRecordStatsChangeListener", "removeVideo", "setClearScreen", "clearScreen", "setRecordStatus", "recording", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService$RecordStatus;", "PublishStatus", "PublishStatusListener", "RecordStatus", "RecordStatusChangeListener", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveRecordService {

    /* compiled from: ILiveRecordService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService$PublishStatusListener;", "", "onChange", "", "status", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService$PublishStatus;", "progress", "", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface PublishStatusListener {
        void onChange(PublishStatus status, int progress);
    }

    /* compiled from: ILiveRecordService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService$RecordStatusChangeListener;", "", "onChange", "", "status", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService$RecordStatus;", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface RecordStatusChangeListener {
        void onChange(RecordStatus status);
    }

    void addNeedDeleteVideoPath(String path);

    void addPublishStatusListener(PublishStatusListener listener);

    void addRecordStatsChangeListener(RecordStatusChangeListener listener);

    void changePublishStatus(PublishStatus status, int progress);

    void deleteLastVideo();

    boolean isClearScreen();

    boolean isLivePublishVideo();

    boolean isPreview();

    boolean isRecording();

    void release();

    void removePublishStatusListener(PublishStatusListener listener);

    void removeRecordStatsChangeListener(RecordStatusChangeListener listener);

    void removeVideo(String path);

    void setClearScreen(boolean clearScreen);

    void setRecordStatus(RecordStatus recording);

    /* compiled from: ILiveRecordService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService$PublishStatus;", "", "status", "", "(Ljava/lang/String;II)V", "UNKNOW", "PUBLISH_START", "PUBLISH_PROGRESS", "PUBLISH_FAILED", "PUBLISH_FINISH", "SAVE_DRAFT_SUCCESS", "SAVE_DRAFT_FAILED", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum PublishStatus {
        UNKNOW(0),
        PUBLISH_START(1),
        PUBLISH_PROGRESS(2),
        PUBLISH_FAILED(3),
        PUBLISH_FINISH(4),
        SAVE_DRAFT_SUCCESS(5),
        SAVE_DRAFT_FAILED(6);

        public static PublishStatus valueOf(String str) {
            return (PublishStatus) ZeusTransformUtils.preCheckCast(Enum.valueOf(PublishStatus.class, str), PublishStatus.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        PublishStatus(int i) {
        }
    }

    /* compiled from: ILiveRecordService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService$RecordStatus;", "", "status", "", "(Ljava/lang/String;II)V", "UNKONW", "READY", "RECORDING", "PREVIEW", "FINISH", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum RecordStatus {
        UNKONW(0),
        READY(1),
        RECORDING(2),
        PREVIEW(3),
        FINISH(4);

        public static RecordStatus valueOf(String str) {
            return (RecordStatus) ZeusTransformUtils.preCheckCast(Enum.valueOf(RecordStatus.class, str), RecordStatus.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        RecordStatus(int i) {
        }
    }
}
