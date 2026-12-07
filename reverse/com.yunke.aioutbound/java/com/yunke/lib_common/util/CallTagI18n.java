package com.yunke.lib_common.util;
public final class CallTagI18n {
    public static final com.yunke.lib_common.util.CallTagI18n INSTANCE;
    private static final java.util.Map TAG_MAP;
    private static final java.util.Map TIP_TYPE_MAP;

    static CallTagI18n()
    {
        com.yunke.lib_common.util.CallTagI18n.INSTANCE = new com.yunke.lib_common.util.CallTagI18n();
        kotlin.Pair v2_0 = kotlin.TuplesKt.to("高意向", Integer.valueOf(com.yunke.lib_common.R$string.call_tag_high_interested));
        kotlin.TuplesKt.to("中意向", Integer.valueOf(com.yunke.lib_common.R$string.call_tag_medium_interested));
        kotlin.TuplesKt.to("低意向", Integer.valueOf(com.yunke.lib_common.R$string.call_tag_low_interested));
        kotlin.TuplesKt.to("有意向", Integer.valueOf(com.yunke.lib_common.R$string.call_tag_high_interested));
        kotlin.TuplesKt.to("无意向", Integer.valueOf(com.yunke.lib_common.R$string.call_tag_not_interested));
        kotlin.TuplesKt.to("资料错误", Integer.valueOf(com.yunke.lib_common.R$string.call_tag_wrong_info));
        kotlin.TuplesKt.to("二次外呼", Integer.valueOf(com.yunke.lib_common.R$string.call_tag_recall));
        kotlin.TuplesKt.to("二次呼叫", Integer.valueOf(com.yunke.lib_common.R$string.call_tag_recall));
        kotlin.TuplesKt.to("无关电话", Integer.valueOf(com.yunke.lib_common.R$string.call_tag_irrelevant));
        kotlin.TuplesKt.to("未接通", Integer.valueOf(com.yunke.lib_common.R$string.call_tag_not_connected));
        com.yunke.lib_common.util.CallTagI18n.TAG_MAP = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v2_0, kotlin.TuplesKt.to("未明确", Integer.valueOf(com.yunke.lib_common.R$string.call_tag_unclear))}));
        kotlin.Pair v2_1 = kotlin.TuplesKt.to(Integer.valueOf(1), Integer.valueOf(com.yunke.lib_common.R$string.call_tag_high_interested));
        kotlin.TuplesKt.to(Integer.valueOf(9), Integer.valueOf(com.yunke.lib_common.R$string.call_tag_medium_interested));
        kotlin.TuplesKt.to(Integer.valueOf(10), Integer.valueOf(com.yunke.lib_common.R$string.call_tag_low_interested));
        kotlin.TuplesKt.to(Integer.valueOf(2), Integer.valueOf(com.yunke.lib_common.R$string.call_tag_not_interested));
        kotlin.TuplesKt.to(Integer.valueOf(3), Integer.valueOf(com.yunke.lib_common.R$string.call_tag_wrong_info));
        kotlin.TuplesKt.to(Integer.valueOf(4), Integer.valueOf(com.yunke.lib_common.R$string.call_tag_recall));
        kotlin.TuplesKt.to(Integer.valueOf(5), Integer.valueOf(com.yunke.lib_common.R$string.call_tag_irrelevant));
        com.yunke.lib_common.util.CallTagI18n.TIP_TYPE_MAP = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v2_1, kotlin.TuplesKt.to(Integer.valueOf(6), Integer.valueOf(com.yunke.lib_common.R$string.call_tag_not_connected))}));
        return;
    }

    private CallTagI18n()
    {
        return;
    }

    public final String localize(android.content.Context p1, String p2)
    {
        p1.getClass();
        if ((p2 != null) && (p2.length() != 0)) {
            String v0_6 = ((Integer) com.yunke.lib_common.util.CallTagI18n.TAG_MAP.get(p2));
            if (v0_6 == null) {
                return p2;
            } else {
                String v0_1 = p1.getString(v0_6.intValue());
                v0_1.getClass();
                return v0_1;
            }
        } else {
            if (p2 != null) {
                return p2;
            } else {
                return "";
            }
        }
    }

    public final String localizeByTipType(android.content.Context p1, int p2)
    {
        String v0_1;
        p1.getClass();
        String v0_4 = ((Integer) com.yunke.lib_common.util.CallTagI18n.TIP_TYPE_MAP.get(Integer.valueOf(p2)));
        if (v0_4 == null) {
            v0_1 = com.yunke.lib_common.R$string.call_tag_unclear;
        } else {
            v0_1 = v0_4.intValue();
        }
        String v0_2 = p1.getString(v0_1);
        v0_2.getClass();
        return v0_2;
    }
}
