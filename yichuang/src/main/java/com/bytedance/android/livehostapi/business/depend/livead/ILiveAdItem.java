package com.bytedance.android.livehostapi.business.depend.livead;

import com.bytedance.android.live.base.model.i;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

/* compiled from: ILiveAdItem.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\b\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\t\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\n\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livehostapi/business/depend/livead/ILiveAdItem;", "", "getIconUrl", "Lcom/bytedance/android/live/base/model/UrlModel;", "getId", "", "getLogExtra", "getMpUrl", "getOpenUrl", "getWebTitle", "getWebUrl", "hostapp-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ILiveAdItem {
    i getIconUrl();

    String getId();

    String getLogExtra();

    String getMpUrl();

    String getOpenUrl();

    String getWebTitle();

    String getWebUrl();
}
