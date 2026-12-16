package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ShortTermIndicatorConfig {

    @SerializedName("elements")
    public Map<Integer, Element> elements;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Element {

        @SerializedName("priority")
        public int priority;

        @SerializedName("type")
        public int type;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum ElementType {
        Unknown(0),
        CNYALuckyBox(1),
        DTaskLuckyBox(2),
        OfficialInteractiveLuckyBox(3),
        RegularLuckyBox(4),
        PortalLuckyBox(5),
        GiftVote(6),
        Lottery(7),
        CommerceRaffleTicket(8),
        Portal(9),
        PopularCard(10),
        PortalInvitation(12),
        LiveTC(22),
        CommerceLottery(27);

        public final int typeId;

        public static ElementType valueOf(String str) {
            return (ElementType) ZeusTransformUtils.preCheckCast(Enum.valueOf(ElementType.class, str), ElementType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        ElementType(int i) {
            this.typeId = i;
        }

        public static ElementType getByTypeId(int i) {
            for (ElementType elementType : values()) {
                if (elementType.typeId == i) {
                    return elementType;
                }
            }
            return null;
        }
    }
}
