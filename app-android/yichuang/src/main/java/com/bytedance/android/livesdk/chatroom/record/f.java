package com.bytedance.android.livesdk.chatroom.record;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* synthetic */ class f {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ILiveRecordService.PublishStatus.values().length];
        a = iArr;
        iArr[ILiveRecordService.PublishStatus.PUBLISH_START.ordinal()] = 1;
        iArr[ILiveRecordService.PublishStatus.PUBLISH_FAILED.ordinal()] = 2;
        iArr[ILiveRecordService.PublishStatus.PUBLISH_FINISH.ordinal()] = 3;
        iArr[ILiveRecordService.PublishStatus.PUBLISH_PROGRESS.ordinal()] = 4;
        iArr[ILiveRecordService.PublishStatus.SAVE_DRAFT_FAILED.ordinal()] = 5;
        iArr[ILiveRecordService.PublishStatus.SAVE_DRAFT_SUCCESS.ordinal()] = 6;
        iArr[ILiveRecordService.PublishStatus.UNKNOW.ordinal()] = 7;
        int[] iArr2 = new int[ILiveRecordService.RecordStatus.values().length];
        b = iArr2;
        iArr2[ILiveRecordService.RecordStatus.RECORDING.ordinal()] = 1;
    }
}
