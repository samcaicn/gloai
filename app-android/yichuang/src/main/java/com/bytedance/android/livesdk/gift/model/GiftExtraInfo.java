package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* compiled from: GiftExtraInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/gift/model/GiftExtraInfo;", "", "()V", "bannerGiftInfo", "", "giftBuffInfos", "", "Lcom/bytedance/android/livesdk/gift/model/GiftBuffInfo;", "giftHonorLevelUrl", "giftId", "", "giftNeedShowSweepLight", "", "subscribeGiftPackInfo", "Lcom/bytedance/android/livesdk/gift/model/SubscribeGiftPackInfo;", "livebase_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class GiftExtraInfo {

    @SerializedName("banner_gift_info")
    public String bannerGiftInfo = "";

    @SerializedName("gift_buff_infos")
    public List<GiftBuffInfo> giftBuffInfos = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");

    @SerializedName("gift_panel_top_desc_scheme_url")
    public String giftHonorLevelUrl = "";

    @SerializedName("gift_id")
    public long giftId;
    public boolean giftNeedShowSweepLight;

    @SerializedName("subscribe_gift_pack_info")
    public SubscribeGiftPackInfo subscribeGiftPackInfo;
}
