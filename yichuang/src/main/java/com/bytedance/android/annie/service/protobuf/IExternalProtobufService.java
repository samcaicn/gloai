package com.bytedance.android.annie.service.protobuf;

import com.bytedance.android.annie.service.IAnnieService;
import kotlin.Metadata;

/* compiled from: IExternalProtobufService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/annie/service/protobuf/IExternalProtobufService;", "Lcom/bytedance/android/annie/service/IAnnieService;", "obtainDecoder", "Lcom/bytedance/android/annie/service/protobuf/IExternalProtobufDecoder;", "channel", "", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.m.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IExternalProtobufService extends IAnnieService {
    IExternalProtobufDecoder a(String str);
}
