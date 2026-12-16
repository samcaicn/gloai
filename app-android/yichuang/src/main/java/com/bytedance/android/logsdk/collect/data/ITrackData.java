package com.bytedance.android.logsdk.collect.data;

import java.util.Map;
import kotlin.Metadata;

/* compiled from: ITrackData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0004H&J\b\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/logsdk/collect/data/ITrackData;", "Lcom/bytedance/android/logsdk/collect/data/IEnvData;", "getPropertyParams", "", "", "", "getSpm", "isIgnored", "", "logsdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.logsdk.a.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ITrackData extends IEnvData {
    Map<String, Object> getPropertyParams();

    String getSpm();

    boolean isIgnored();
}
