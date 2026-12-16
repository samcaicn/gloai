package com.bytedance.android.livehostapi.business.depend.livead.model;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.i;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdItem;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: LiveAdLiteItem.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0016R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livehostapi/business/depend/livead/model/LiveAdLiteItem;", "Lcom/bytedance/android/livehostapi/business/depend/livead/ILiveAdItem;", "()V", "bottomIcon", "Lcom/bytedance/android/live/base/model/UrlModel;", "id", "", "mpUrl", "openUrl", "webTitle", "webUrl", "getIconUrl", "getId", "getLogExtra", "getMpUrl", "getOpenUrl", "getWebTitle", "getWebUrl", "Companion", "hostapp-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveAdLiteItem implements ILiveAdItem {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("live_icon_url")
    private i bottomIcon;

    @SerializedName("id")
    private String id;

    @SerializedName("mp_url")
    private String mpUrl;

    @SerializedName("open_url")
    private String openUrl;

    @SerializedName("web_title")
    private String webTitle;

    @SerializedName("web_url")
    private String webUrl;

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdItem
    public String getLogExtra() {
        return "";
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdItem
    public String getId() {
        return this.id;
    }

    /* compiled from: LiveAdLiteItem.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livehostapi/business/depend/livead/model/LiveAdLiteItem$Companion;", "", "()V", "covertFromStr", "Lcom/bytedance/android/livehostapi/business/depend/livead/ILiveAdItem;", "str", "", "hostapp-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [com.bytedance.android.livehostapi.business.depend.livead.model.LiveAdLiteItem$Companion$covertFromStr$type$1] */
        public final ILiveAdItem covertFromStr(String str) {
            if (str != null) {
                try {
                    return (ILiveAdItem) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(str, new TypeToken<LiveAdLiteItem>() { // from class: com.bytedance.android.livehostapi.business.depend.livead.model.LiveAdLiteItem$Companion$covertFromStr$type$1
                    }.getType()), ILiveAdItem.class, "com.byted.broadcast.lite");
                } catch (Exception unused) {
                }
            }
            return null;
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdItem
    public String getWebTitle() {
        return this.webTitle;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdItem
    public String getWebUrl() {
        return this.webUrl;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdItem
    public String getOpenUrl() {
        return this.openUrl;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdItem
    /* renamed from: getIconUrl, reason: from getter */
    public i getBottomIcon() {
        return this.bottomIcon;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdItem
    public String getMpUrl() {
        return this.mpUrl;
    }
}
