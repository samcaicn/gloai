package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.applog.GameReportHelper;
import kotlin.Metadata;

/* compiled from: IPlayerBusinessManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J'\u0010\u0002\u001a\u0004\u0018\u0001H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H&¢\u0006\u0002\u0010\u0007J-\u0010\b\u001a\u00020\t\"\b\b\u0000\u0010\u0003*\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00062\u0006\u0010\u0002\u001a\u0002H\u0003H&¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerBusinessManager;", "", "business", "T", "Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerBusiness;", "type", "Ljava/lang/Class;", "(Ljava/lang/Class;)Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerBusiness;", GameReportHelper.REGISTER, "", "(Ljava/lang/Class;Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerBusiness;)V", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IPlayerBusinessManager {
    <T extends IPlayerBusiness> T business(Class<T> type);

    <T extends IPlayerBusiness> void register(Class<T> type, T business);
}
