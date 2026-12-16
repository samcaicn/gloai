package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class PKIconBubble {
    public static final Text EMPTY_TEXT = new Text();

    @SerializedName("bubble_type")
    public int bubbleType;

    @SerializedName("display_icon")
    public ImageModel displayIcon;

    @SerializedName("display_text")
    public Text displayTest = EMPTY_TEXT;

    @SerializedName(ILiveRoomPlayFragment.ENTER_ROOM_SCHEME)
    public String schema = "";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum PKIconBubbleType {
        PKIconBubbleTypeDefault,
        PKIconBubbleTypeStarActivity,
        PKIconBubbleTypeFateMatch;

        public static PKIconBubbleType valueOf(String str) {
            return (PKIconBubbleType) ZeusTransformUtils.preCheckCast(Enum.valueOf(PKIconBubbleType.class, str), PKIconBubbleType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public ImageModel getDisplayIcon() {
        ImageModel imageModel = this.displayIcon;
        if (imageModel == null || imageModel.getUrls() == null || this.displayIcon.getUrls().size() <= 0) {
            return null;
        }
        return this.displayIcon;
    }
}
