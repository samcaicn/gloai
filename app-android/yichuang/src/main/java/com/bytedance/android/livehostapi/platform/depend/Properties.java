package com.bytedance.android.livehostapi.platform.depend;

import com.bytedance.android.livehostapi.platform.depend.IPropertyCache;
import com.volcengine.zeus.transform.ZeusTransformUtils;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public enum Properties implements IPropertyCache.IProperty {
    GIFT_LIST("gift_list", IPropertyCache.PropertyType.String, "", true),
    LAST_SHARE_CHANNEL("last_share_channel", IPropertyCache.PropertyType.String, "", true),
    SHOW_LIVE_PORTRAIT_GUIDE("show_live_portrait_guide", IPropertyCache.PropertyType.Boolean, false, true),
    SHOW_LIVE_LANDSCAPE_GUIDE("show_live_landscape_guide", IPropertyCache.PropertyType.Boolean, false, true),
    FIRST_ENTER_LIVE_START("first_enter_live_start", IPropertyCache.PropertyType.Boolean, true, true),
    CLICK_RECORD_BUTTON_IN_END_LIVE("click_record_button_in_end_live", IPropertyCache.PropertyType.Boolean, false, true),
    HAS_SHOW_FILTER_GUIDE("has_show_filter_guide", IPropertyCache.PropertyType.Boolean, false, true),
    FAST_GIFT_HIDE_CONFIRM_GIFT("fast_gift_hide_confirm_gift", IPropertyCache.PropertyType.Long, 0L, true),
    DECORATION_ANCHOR_ID("room_decoration_anchor_id", IPropertyCache.PropertyType.Long, 0L, true),
    DECORATION_TEXT_PASS_LEVEL("room_decoration_text_pass_level", IPropertyCache.PropertyType.Integer, 31, true),
    DECORATION_CUSTOMIZE_TEXT("room_decoration_customize_text", IPropertyCache.PropertyType.String, "", true),
    DECORATION_LIST("room_decoration_list", IPropertyCache.PropertyType.String, "", true),
    SHOW_INTERACT_GUIDE("has_shown_interact_guide", IPropertyCache.PropertyType.Long, 0L, true),
    SEND_DELAY_RED_ENVELOPE("send_delay_red_envelope", IPropertyCache.PropertyType.Boolean, true, true),
    NEED_FAST_GIFT_HINT("need_fast_gift_hint", IPropertyCache.PropertyType.Boolean, true, true),
    SHOW_ROOM_DECORATION_TOAST("show_room_decoration_toast", IPropertyCache.PropertyType.Boolean, true, true),
    LOCATION_HINT_SHOWN_COUNT("location_hint_shown_count", IPropertyCache.PropertyType.Integer, 0, true),
    LIVE_INTERACT_SETTING_RED_POINT("live_interact_red_point", IPropertyCache.PropertyType.Boolean, true, true),
    LIVE_INTERACT_PK_SETTING_RED_POINT("live_interact_pk_red_point", IPropertyCache.PropertyType.Boolean, true, true),
    LIVE_INTERACT_PK_AUTO_MATCH("live_interact_pk_auto_match", IPropertyCache.PropertyType.Boolean, true, true),
    LIVE_INTERACT_PK_AUTO_START_MATCH("live_interact_pk_auto_start_match", IPropertyCache.PropertyType.Boolean, false, true),
    LIVE_INTERACT_PK_THEME("live_interact_pk_theme", IPropertyCache.PropertyType.String, "", true),
    LIVE_INTERACT_PK_TIME_INDEX("live_interact_pk_time_index", IPropertyCache.PropertyType.Integer, 1, true),
    LIVE_LAST_SHOW_RED_POINT_TIME("live_last_show_red_point_time", IPropertyCache.PropertyType.Long, 0, true),
    LIVE_INTERACT_BEAUTY_LEVEL("live_interact_beauty_level", IPropertyCache.PropertyType.Integer, 2, true);

    private final Object defVal;
    private final String key;
    private final boolean supportPersist;
    private final IPropertyCache.PropertyType type;

    public static Properties valueOf(String str) {
        return (Properties) ZeusTransformUtils.preCheckCast(Enum.valueOf(Properties.class, str), Properties.class, "com.byted.broadcast.lite");
    }

    Properties(String str, IPropertyCache.PropertyType propertyType, Object obj, boolean z) {
        this.key = str;
        this.type = propertyType;
        this.defVal = obj;
        this.supportPersist = z;
    }

    @Override // com.bytedance.android.livehostapi.platform.depend.IPropertyCache.IProperty
    public String key() {
        return this.key;
    }

    @Override // com.bytedance.android.livehostapi.platform.depend.IPropertyCache.IProperty
    public IPropertyCache.PropertyType type() {
        return this.type;
    }

    @Override // com.bytedance.android.livehostapi.platform.depend.IPropertyCache.IProperty
    public Object defValue() {
        return this.defVal;
    }

    @Override // com.bytedance.android.livehostapi.platform.depend.IPropertyCache.IProperty
    public boolean supportPersist() {
        return this.supportPersist;
    }
}
