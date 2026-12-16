package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public enum ToolbarButton {
    KTV(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_anchor_ktv_access, "drawable", "ttlive_ic_anchor_ktv_access"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_anchor_ktv_access, "drawable", "ttlive_ic_anchor_ktv_access"), ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_toolbar_anchor_ktv_access, "string", "ttlive_broadcast_toolbar_anchor_ktv_access"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_anchor_ktv_access_broadcast, "drawable", "ttlive_ic_anchor_ktv_access_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_anchor_ktv_access_broadcast, "drawable", "ttlive_ic_anchor_ktv_access_broadcast"), ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_toolbar_anchor_ktv_access, "string", "ttlive_broadcast_toolbar_anchor_ktv_access")),
    INTERACTION_AUDIENCE(ZeusTransformUtils.mapRes(R.layout.ttlive_layout_toolbar_audience_interact, "layout", "ttlive_layout_toolbar_audience_interact")),
    INTERACTION_ROOM(ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_interact_room_opend, "layout", "ttlive_view_toolbar_interact_room_opend"), ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_interact_room_opend, "layout", "ttlive_view_toolbar_interact_room_opend")),
    INTERACTION(ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_interact, "layout", "ttlive_view_toolbar_interact"), ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_interact, "layout", "ttlive_view_toolbar_interact")),
    INTERACTION_MORE(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_guest_no_bg, "drawable", "ttlive_ic_audience_guest_no_bg"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_guest_no_bg, "drawable", "ttlive_ic_audience_guest_no_bg"), ZeusTransformUtils.mapRes(R.string.ttlive_interaction_more, "string", "ttlive_interaction_more")),
    PK(ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_pk, "layout", "ttlive_view_toolbar_pk"), ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_pk, "layout", "ttlive_view_toolbar_pk")),
    RECHARGE_GUIDE(ZeusTransformUtils.mapRes(R.layout.ttlive_layout_toolbar_recharge_guide, "layout", "ttlive_layout_toolbar_recharge_guide")),
    CLOSE_ROOM(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_toolbar_close_live, "drawable", "ttlive_ic_toolbar_close_live"), 0, 0, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_toolbar_close_broadcast, "drawable", "ttlive_ic_toolbar_close_broadcast"), 0, 0),
    RED_ENVELOPE(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_red_envelope, "drawable", "ttlive_selector_action_btn_red_envelope"), ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_red_envelope, "drawable", "ttlive_selector_action_btn_red_envelope"), 0),
    MORE(ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_more, "layout", "ttlive_view_toolbar_more"), ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_more_broadcast, "layout", "ttlive_view_toolbar_more_broadcast")),
    BARRAGE_SETTING(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_barrage_setting, "drawable", "ttlive_ic_barrage_setting"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_barrage_setting, "drawable", "ttlive_ic_barrage_setting"), ZeusTransformUtils.mapRes(R.string.ttlive_barrage_setting, "string", "ttlive_barrage_setting")),
    SHARE(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_share_bottom, "drawable", "ttlive_selector_action_btn_share_bottom"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_share_fold, "drawable", "ttlive_ic_share_fold"), ZeusTransformUtils.mapRes(R.string.ttlive_share, "string", "ttlive_share"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_share_broadcast, "drawable", "ttlive_ic_share_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_share_broadcast, "drawable", "ttlive_ic_share_broadcast"), 0),
    BROADCAST_SHARE(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_broadcast_share, "drawable", "ttlive_selector_action_btn_broadcast_share"), ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_share, "drawable", "ttlive_selector_action_btn_share"), ZeusTransformUtils.mapRes(R.string.ttlive_share, "string", "ttlive_share"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_share_broadcast, "drawable", "ttlive_ic_share_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_share_broadcast, "drawable", "ttlive_ic_share_broadcast"), 0),
    MANAGE(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_room_manage_broadcast, "drawable", "ttlive_ic_room_manage_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_room_manage_broadcast, "drawable", "ttlive_ic_room_manage_broadcast"), ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_toolbar_room_manager, "string", "ttlive_broadcast_toolbar_room_manager"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_room_manage_broadcast, "drawable", "ttlive_ic_room_manage_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_room_manage_broadcast, "drawable", "ttlive_ic_room_manage_broadcast"), ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_toolbar_room_manager, "string", "ttlive_broadcast_toolbar_room_manager")),
    MANAGE_UNFOLD(ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_manage_unfold, "layout", "ttlive_view_toolbar_manage_unfold")),
    MINI_APP(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_mini_app, "drawable", "ttlive_ic_mini_app"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_mini_app, "drawable", "ttlive_ic_mini_app"), ZeusTransformUtils.mapRes(R.string.ttlive_mini_app, "string", "ttlive_mini_app"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_broadcast_mini_app, "drawable", "ttlive_ic_broadcast_mini_app"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_broadcast_mini_app_more, "drawable", "ttlive_ic_broadcast_mini_app_more"), ZeusTransformUtils.mapRes(R.string.ttlive_mini_app, "string", "ttlive_mini_app")),
    CLEAR_SCREEN(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_clear_screen_off, "drawable", "ttlive_ic_clear_screen_off"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_clear_screen_off, "drawable", "ttlive_ic_clear_screen_off"), ZeusTransformUtils.mapRes(R.string.ttlive_clear_screen, "string", "ttlive_clear_screen")),
    REPORT(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_report_anchor, "drawable", "ttlive_ic_report_anchor"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_report_anchor, "drawable", "ttlive_ic_report_anchor"), ZeusTransformUtils.mapRes(R.string.ttlive_report_anchor, "string", "ttlive_report_anchor")),
    VIP_IM(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_vip_im, "drawable", "ttlive_ic_vip_im"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_vip_im, "drawable", "ttlive_ic_vip_im"), ZeusTransformUtils.mapRes(R.string.ttlive_vip_im, "string", "ttlive_vip_im")),
    RECORD(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_record_unfolded_bg, "drawable", "ttlive_ic_record_unfolded_bg"), ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_record, "drawable", "ttlive_selector_action_btn_record"), ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_toolbar_record, "string", "ttlive_broadcast_toolbar_record"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_record_unfolded, "drawable", "ttlive_ic_record_unfolded"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_broadcast_live_record, "drawable", "ttlive_ic_broadcast_live_record"), 0),
    RECORD_LANDSCAPE(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_record_landscape, "drawable", "ttlive_ic_record_landscape"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_record_landscape, "drawable", "ttlive_ic_record_landscape"), ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_toolbar_record, "string", "ttlive_broadcast_toolbar_record")),
    ANCHOR_BACKTRACK(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_anchorbacktrack_loading, "drawable", "ttlive_ic_anchorbacktrack_loading"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_anchorbacktrack_loading, "drawable", "ttlive_ic_anchorbacktrack_loading"), ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_toolbar_name, "string", "ttlive_anchor_backtrack_toolbar_name"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_anchorbacktrack_loading, "drawable", "ttlive_ic_anchorbacktrack_loading"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_anchorbacktrack_loading, "drawable", "ttlive_ic_anchorbacktrack_loading"), 0),
    BARRAGE(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_barrage, "drawable", "ttlive_ic_live_barrage"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_barrage, "drawable", "ttlive_ic_live_barrage"), 0),
    BROADCAST_BARRAGE(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_game_broadcast_barrage, "drawable", "ttlive_ic_game_broadcast_barrage"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_game_broadcast_barrage, "drawable", "ttlive_ic_game_broadcast_barrage"), 0),
    BLOCK(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_block, "drawable", "ttlive_ic_live_block"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_block, "drawable", "ttlive_ic_live_block"), 0),
    BLOCK_MEDIA(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_media_block, "drawable", "ttlive_ic_live_media_block"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_media_block, "drawable", "ttlive_ic_live_media_block"), 0),
    VOTE(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_vote, "drawable", "ttlive_ic_vote"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_vote, "drawable", "ttlive_ic_vote"), ZeusTransformUtils.mapRes(R.string.ttlive_live_behavior_vote, "string", "ttlive_live_behavior_vote"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_vote_broadcast, "drawable", "ttlive_ic_vote_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_vote_broadcast, "drawable", "ttlive_ic_vote_broadcast"), 0),
    INCOME_MORE(ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_income_more, "layout", "ttlive_view_toolbar_income_more"), ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_income_more_broadcast, "layout", "ttlive_view_toolbar_income_more_broadcast")),
    COMMERCE(ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_common, "layout", "ttlive_view_toolbar_common"), ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_common, "layout", "ttlive_view_toolbar_common")),
    COMMERCE_MORE(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_broadcast_commerce_more, "drawable", "ttlive_ic_broadcast_commerce_more"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_broadcast_commerce_more, "drawable", "ttlive_ic_broadcast_commerce_more"), ZeusTransformUtils.mapRes(R.string.ttlive_toolbar_commerce_more, "string", "ttlive_toolbar_commerce_more"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_broadcast_commerce_more, "drawable", "ttlive_ic_broadcast_commerce_more"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_broadcast_commerce_more, "drawable", "ttlive_ic_broadcast_commerce_more"), ZeusTransformUtils.mapRes(R.string.ttlive_toolbar_commerce_more, "string", "ttlive_toolbar_commerce_more")),
    LOTTERY(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_toolbar_lottery, "drawable", "ttlive_ic_toolbar_lottery"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_toolbar_lottery, "drawable", "ttlive_ic_toolbar_lottery"), ZeusTransformUtils.mapRes(R.string.ttlive_lottery_default_feature_name, "string", "ttlive_lottery_default_feature_name"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_toolbar_lottery_broadcast, "drawable", "ttlive_ic_toolbar_lottery_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_toolbar_lottery_broadcast, "drawable", "ttlive_ic_toolbar_lottery_broadcast"), ZeusTransformUtils.mapRes(R.string.ttlive_lottery_default_feature_name, "string", "ttlive_lottery_default_feature_name")),
    WISH_LIST(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_wish_list, "drawable", "ttlive_ic_wish_list"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_wish_list, "drawable", "ttlive_ic_wish_list"), ZeusTransformUtils.mapRes(R.string.ttlive_wish_list_default_feature_name, "string", "ttlive_wish_list_default_feature_name"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_wish_list, "drawable", "ttlive_ic_wish_list"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_wish_list, "drawable", "ttlive_ic_wish_list"), ZeusTransformUtils.mapRes(R.string.ttlive_wish_list_default_feature_name, "string", "ttlive_wish_list_default_feature_name")),
    BROADCAST_EFFECT(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_effect_more, "drawable", "ttlive_ic_effect_more"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_effect_more, "drawable", "ttlive_ic_effect_more"), 0, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_effect_more_broadcast, "drawable", "ttlive_ic_effect_more_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_effect_more_broadcast, "drawable", "ttlive_ic_effect_more_broadcast"), 0),
    DECORATION(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_decoration, "drawable", "ttlive_selector_action_btn_decoration"), ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_decoration, "drawable", "ttlive_selector_action_btn_decoration"), ZeusTransformUtils.mapRes(R.string.ttlive_live_decoration, "string", "ttlive_live_decoration"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_decoration_broadcast, "drawable", "ttlive_ic_decoration_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_decoration_broadcast, "drawable", "ttlive_ic_decoration_broadcast"), ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_toolbar_decoration, "string", "ttlive_broadcast_toolbar_decoration")),
    REVERSE_CAMERA(0, ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_reverse_camera, "drawable", "ttlive_selector_action_btn_reverse_camera"), ZeusTransformUtils.mapRes(R.string.ttlive_reverse_camera, "string", "ttlive_reverse_camera"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_reverse_camera_broadcast, "drawable", "ttlive_ic_reverse_camera_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_reverse_camera_broadcast, "drawable", "ttlive_ic_reverse_camera_broadcast"), 0),
    STICKER(0, ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_sticker, "drawable", "ttlive_selector_action_btn_sticker"), ZeusTransformUtils.mapRes(R.string.ttlive_live_sticker, "string", "ttlive_live_sticker"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_sticker_broadcast, "drawable", "ttlive_ic_sticker_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_sticker_broadcast, "drawable", "ttlive_ic_sticker_broadcast"), 0),
    BEAUTY(0, ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_tool_beauty, "drawable", "ttlive_selector_action_btn_tool_beauty"), ZeusTransformUtils.mapRes(R.string.ttlive_live_start_live_set_beauty, "string", "ttlive_live_start_live_set_beauty"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_beauty_broadcast, "drawable", "ttlive_ic_beauty_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_beauty_broadcast, "drawable", "ttlive_ic_beauty_broadcast"), ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_toolbar_beauty, "string", "ttlive_broadcast_toolbar_beauty")),
    SOUND_EFFECT(0, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_sound_effect, "drawable", "ttlive_ic_sound_effect"), ZeusTransformUtils.mapRes(R.string.ttlive_sound_effect, "string", "ttlive_sound_effect")),
    FILTER(0, ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_tool_filter, "drawable", "ttlive_selector_action_btn_tool_filter"), ZeusTransformUtils.mapRes(R.string.ttlive_filter, "string", "ttlive_filter")),
    GESTURE_MAGIC(0, ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_tool_gesture_magic, "drawable", "ttlive_selector_action_btn_tool_gesture_magic"), ZeusTransformUtils.mapRes(R.string.ttlive_live_gesture_magic, "string", "ttlive_live_gesture_magic"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_gesture_broadcast, "drawable", "ttlive_ic_gesture_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_gesture_broadcast, "drawable", "ttlive_ic_gesture_broadcast"), 0),
    REVERSE_MIRROR(0, ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_reverse_mirror_enabled, "drawable", "ttlive_selector_action_btn_reverse_mirror_enabled"), ZeusTransformUtils.mapRes(R.string.ttlive_reverse_mirror, "string", "ttlive_reverse_mirror"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_reverse_mirror_enable_broadcast, "drawable", "ttlive_ic_reverse_mirror_enable_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_reverse_mirror_enable_broadcast, "drawable", "ttlive_ic_reverse_mirror_enable_broadcast"), 0),
    POI(0, ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_tool_poi, "drawable", "ttlive_selector_action_btn_tool_poi"), ZeusTransformUtils.mapRes(R.string.ttlive_poi, "string", "ttlive_poi"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_poi_enable_broadcast, "drawable", "ttlive_ic_poi_enable_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_poi_enable_broadcast, "drawable", "ttlive_ic_poi_enable_broadcast"), 0),
    SWITCH_SCREEN_ORIENTATION(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_switch_to_portrait, "drawable", "ttlive_selector_action_btn_switch_to_portrait"), ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_switch_orientation, "drawable", "ttlive_selector_action_btn_switch_orientation"), ZeusTransformUtils.mapRes(R.string.ttlive_live_switch_to_landscape, "string", "ttlive_live_switch_to_landscape")),
    SWITCH_VIDEO_QUALITY(ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_video_quality, "layout", "ttlive_view_toolbar_video_quality")),
    PUSH_URL(0, ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_push_url, "drawable", "ttlive_selector_action_btn_push_url"), ZeusTransformUtils.mapRes(R.string.ttlive_push_url, "string", "ttlive_push_url")),
    BROADCAST_PAUSE(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_broadcast_pause_live, "drawable", "ttlive_bg_broadcast_pause_live"), ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_broadcast_pause_live, "drawable", "ttlive_bg_broadcast_pause_live"), ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_pause_live, "string", "ttlive_broadcast_pause_live")),
    QUESTION_AND_ANSWER(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_question_mark, "drawable", "ttlive_ic_question_mark"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_question_mark, "drawable", "ttlive_ic_question_mark"), ZeusTransformUtils.mapRes(R.string.ttlive_question_and_answer, "string", "ttlive_question_and_answer")),
    FAST_GIFT(ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_fast_gift, "layout", "ttlive_view_toolbar_fast_gift")),
    USER_FIRST_RECHARGE(ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_first_recharge, "layout", "ttlive_view_toolbar_first_recharge")),
    CASH_EXCHANGE(ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_cash_exchange, "layout", "ttlive_view_toolbar_cash_exchange")),
    GIFT(ZeusTransformUtils.mapRes(R.layout.ttlive_layout_toolbar_gift, "layout", "ttlive_layout_toolbar_gift")),
    BROADCAST_GIFT(0, 0, ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_toolbar_gift, "string", "ttlive_broadcast_toolbar_gift"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_gift_broadcast, "drawable", "ttlive_ic_gift_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_gift_broadcast, "drawable", "ttlive_ic_gift_broadcast"), ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_toolbar_gift, "string", "ttlive_broadcast_toolbar_gift")),
    BGM(0, 0, 0, 0, ZeusTransformUtils.mapRes(R.drawable.ttlive_toolbar_icon_bgm, "drawable", "ttlive_toolbar_icon_bgm"), ZeusTransformUtils.mapRes(R.string.ttlive_toolbar_title_bgm, "string", "ttlive_toolbar_title_bgm")),
    GIFT_ANIMATION(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_gift_animation_enabled, "drawable", "ttlive_selector_action_btn_gift_animation_enabled"), ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_gift_animation_enabled, "drawable", "ttlive_selector_action_btn_gift_animation_enabled"), 0),
    GIFT_EFFECT(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_gift_effect_open, "drawable", "ttlive_ic_gift_effect_open"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_gift_effect_open, "drawable", "ttlive_ic_gift_effect_open"), ZeusTransformUtils.mapRes(R.string.ttlive_toolbar_gift_effect, "string", "ttlive_toolbar_gift_effect")),
    DUTY_GIFT(ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_duty_gift, "layout", "ttlive_view_toolbar_duty_gift")),
    DRIVE(0, 0, ZeusTransformUtils.mapRes(R.string.ttlive_drive, "string", "ttlive_drive")),
    TURNTABLE_V2(0, 0, ZeusTransformUtils.mapRes(R.string.ttlive_turntable, "string", "ttlive_turntable")),
    AUDIO_TOGGLE(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_audio_on, "drawable", "ttlive_ic_live_audio_on"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_audio_on, "drawable", "ttlive_ic_live_audio_on"), ZeusTransformUtils.mapRes(R.string.ttlive_permissions_record_audio, "string", "ttlive_permissions_record_audio")),
    RADIO_COVER(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_radio_cover, "drawable", "ttlive_ic_live_radio_cover"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_radio_cover, "drawable", "ttlive_ic_live_radio_cover"), 0),
    MESSAGE_PUSH(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_message_push, "drawable", "ttlive_ic_message_push"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_message_push, "drawable", "ttlive_ic_message_push"), ZeusTransformUtils.mapRes(R.string.ttlive_message_push, "string", "ttlive_message_push")),
    GAME_QUIZ(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_game_quiz, "drawable", "ttlive_selector_game_quiz"), 0, 0),
    AUTO_REPLY(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_auto_reply, "drawable", "ttlive_selector_action_btn_auto_reply"), ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_auto_reply, "drawable", "ttlive_selector_action_btn_auto_reply"), ZeusTransformUtils.mapRes(R.string.ttlive_auto_reply, "string", "ttlive_auto_reply")),
    DIVIDER(ZeusTransformUtils.mapRes(R.layout.ttlive_toolbar_divider, "layout", "ttlive_toolbar_divider")),
    XT_LANDSCAPE_SHARE(ZeusTransformUtils.mapRes(R.drawable.ttlive_xt_landscape_share, "drawable", "ttlive_xt_landscape_share"), ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_share, "drawable", "ttlive_selector_action_btn_share"), ZeusTransformUtils.mapRes(R.string.ttlive_share, "string", "ttlive_share")),
    HOUR_RANK(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_hour_rank_tool_bar, "drawable", "ttlive_ic_hour_rank_tool_bar"), 0, 0),
    AUTO_CAR(ZeusTransformUtils.mapRes(R.layout.ttlive_auto_car_toolbar, "layout", "ttlive_auto_car_toolbar")),
    DOUYIN_CLOSE(ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_douyin_close, "layout", "ttlive_view_toolbar_douyin_close")),
    PROMOTION_VIDEO(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_extra_promotion, "drawable", "ttlive_ic_extra_promotion"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_extra_promotion, "drawable", "ttlive_ic_extra_promotion"), ZeusTransformUtils.mapRes(R.string.ttlive_live_help_promotion_video, "string", "ttlive_live_help_promotion_video"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_extra_promotion_broadcast, "drawable", "ttlive_ic_extra_promotion_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_extra_promotion_broadcast, "drawable", "ttlive_ic_extra_promotion_broadcast"), ZeusTransformUtils.mapRes(R.string.ttlive_live_help_promotion_video, "string", "ttlive_live_help_promotion_video")),
    DOU_PLUS_PROMOTE(ZeusTransformUtils.mapRes(R.drawable.ttlive_dou_plus_before, "drawable", "ttlive_dou_plus_before"), ZeusTransformUtils.mapRes(R.drawable.ttlive_dou_plus_before, "drawable", "ttlive_dou_plus_before"), ZeusTransformUtils.mapRes(R.string.ttlive_dou_plus_promote_live, "string", "ttlive_dou_plus_promote_live"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_dou_plus_broadcast, "drawable", "ttlive_ic_dou_plus_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_dou_plus_broadcast, "drawable", "ttlive_ic_dou_plus_broadcast"), 0),
    DOU_PLUS_PROMOTE_AUDIENCE(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_dou_plus_broadcast, "drawable", "ttlive_ic_dou_plus_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_dou_plus_broadcast, "drawable", "ttlive_ic_dou_plus_broadcast"), ZeusTransformUtils.mapRes(R.string.ttlive_dou_plus_promote_live_audience, "string", "ttlive_dou_plus_promote_live_audience"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_dou_plus_broadcast, "drawable", "ttlive_ic_dou_plus_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_dou_plus_broadcast, "drawable", "ttlive_ic_dou_plus_broadcast"), 0),
    HOTSOON_PROMOTION(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_help_promotion, "drawable", "ttlive_ic_help_promotion"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_help_promotion, "drawable", "ttlive_ic_help_promotion"), ZeusTransformUtils.mapRes(R.string.ttlive_promotion, "string", "ttlive_promotion")),
    PROMOTION_CARD(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_promotion_card, "drawable", "ttlive_selector_action_btn_promotion_card"), ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_promotion_card, "drawable", "ttlive_selector_action_btn_promotion_card"), 0),
    TURNTABLE(ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_turn_table, "layout", "ttlive_view_toolbar_turn_table")),
    RECREATION_CENTER(ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_recreation_center, "layout", "ttlive_view_toolbar_recreation_center")),
    DOUYIN_OFFICIAL_IMMERSE(ZeusTransformUtils.mapRes(R.layout.ttlive_toolbar_douyin_official_immerse, "layout", "ttlive_toolbar_douyin_official_immerse")),
    DOUYIN_OFFICIAL_QUALITY(ZeusTransformUtils.mapRes(R.layout.ttlive_toolbar_douyin_official_quality, "layout", "ttlive_toolbar_douyin_official_quality")),
    DOUYIN_OFFICIAL_EFFECT(ZeusTransformUtils.mapRes(R.drawable.ttlive_douyin_official_effect_open, "drawable", "ttlive_douyin_official_effect_open"), ZeusTransformUtils.mapRes(R.drawable.ttlive_douyin_official_effect_open, "drawable", "ttlive_douyin_official_effect_open"), 0),
    DOUYIN_GAME(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_broadcast_game, "drawable", "ttlive_ic_broadcast_game"), ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_game_more, "drawable", "ttlive_icon_game_more"), ZeusTransformUtils.mapRes(R.string.ttlive_live_eye_blink_game_hint, "string", "ttlive_live_eye_blink_game_hint"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_game_broadcast, "drawable", "ttlive_ic_game_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_game_broadcast, "drawable", "ttlive_ic_game_broadcast"), 0),
    XT_GAMELIVE_INTERACTION(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_interaction, "drawable", "ttlive_ic_interaction"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_interaction, "drawable", "ttlive_ic_interaction"), ZeusTransformUtils.mapRes(R.string.ttlive_interaction, "string", "ttlive_interaction")),
    BROADCAST_TASK(ZeusTransformUtils.mapRes(R.drawable.ttlive_anchor_task_entry, "drawable", "ttlive_anchor_task_entry"), ZeusTransformUtils.mapRes(R.drawable.ttlive_anchor_task_entry, "drawable", "ttlive_anchor_task_entry"), ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_task_entry, "string", "ttlive_broadcast_task_entry"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_task_broadcast, "drawable", "ttlive_ic_task_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_task_broadcast, "drawable", "ttlive_ic_task_broadcast"), 0),
    COMMENT(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_comment_broadcast, "drawable", "ttlive_ic_comment_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_comment_broadcast, "drawable", "ttlive_ic_comment_broadcast"), ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_toolbar_comment, "string", "ttlive_broadcast_toolbar_comment")),
    AUDIO_COMMENT(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audio_comment_broadcast, "drawable", "ttlive_ic_audio_comment_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audio_comment_broadcast, "drawable", "ttlive_ic_audio_comment_broadcast"), ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_toolbar_audio_comment, "string", "ttlive_broadcast_toolbar_audio_comment")),
    DRAW_AND_GUESS(ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_draw_and_guess, "drawable", "ttlive_icon_draw_and_guess"), ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_draw_and_guess, "drawable", "ttlive_icon_draw_and_guess"), ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_toolbar_draw_and_guess, "string", "ttlive_broadcast_toolbar_draw_and_guess"), ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_draw_and_guess_broadcast, "drawable", "ttlive_icon_draw_and_guess_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_draw_and_guess_broadcast, "drawable", "ttlive_icon_draw_and_guess_broadcast"), ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_toolbar_draw_and_guess, "string", "ttlive_broadcast_toolbar_draw_and_guess")),
    COMMERCE_LIVE_AD(ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_commerce_ad, "layout", "ttlive_view_toolbar_commerce_ad")),
    TRANSFORM_WIDGET(ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_transform_widget, "layout", "ttlive_view_toolbar_transform_widget"), ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_transform_widget, "layout", "ttlive_view_toolbar_transform_widget")),
    TRANSFORM_WIDGET_MORE(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_transform_widget, "drawable", "ttlive_ic_transform_widget"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_transform_widget, "drawable", "ttlive_ic_transform_widget"), ZeusTransformUtils.mapRes(R.string.ttlive_transform_widget, "string", "ttlive_transform_widget"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_transform_widget, "drawable", "ttlive_ic_transform_widget"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_transform_widget, "drawable", "ttlive_ic_transform_widget"), ZeusTransformUtils.mapRes(R.string.ttlive_transform_widget, "string", "ttlive_transform_widget")),
    GAME_EXIT(ZeusTransformUtils.mapRes(R.layout.ttlive_toolbar_game_exit, "layout", "ttlive_toolbar_game_exit"), ZeusTransformUtils.mapRes(R.layout.ttlive_toolbar_game_exit, "layout", "ttlive_toolbar_game_exit")),
    PLAY_SETTING(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_toolbar_button_play_setting, "drawable", "ttlive_ic_toolbar_button_play_setting"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_toolbar_button_play_setting, "drawable", "ttlive_ic_toolbar_button_play_setting"), ZeusTransformUtils.mapRes(R.string.ttlive_play_setting, "string", "ttlive_play_setting")),
    INTERACT_GAME_EXIT(ZeusTransformUtils.mapRes(R.layout.ttlive_toolbar_game_exit, "layout", "ttlive_toolbar_game_exit"), ZeusTransformUtils.mapRes(R.layout.ttlive_toolbar_game_exit, "layout", "ttlive_toolbar_game_exit")),
    AUDIENCE_RECORD(0, 0, ZeusTransformUtils.mapRes(R.string.ttlive_audience_toolbar_record, "string", "ttlive_audience_toolbar_record"), 0, 0, 0),
    AIRDROP_GIFT(ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_airdrop_gift, "layout", "ttlive_view_toolbar_airdrop_gift")),
    AUDIENCE_LANDSCAPE(ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_audience_record_landscape, "layout", "ttlive_view_toolbar_audience_record_landscape")),
    AUDIENCE_RESOLUTION(ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_resolution_hd, "drawable", "ttlive_icon_toolbar_resolution_hd"), ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_resolution_hd, "drawable", "ttlive_icon_toolbar_resolution_hd"), ZeusTransformUtils.mapRes(R.string.ttlive_audience_resolution, "string", "ttlive_audience_resolution")),
    IN_ROOM_RESOLUTION(ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_resolution_hd, "drawable", "ttlive_icon_toolbar_resolution_hd"), ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_resolution_hd, "drawable", "ttlive_icon_toolbar_resolution_hd"), ZeusTransformUtils.mapRes(R.string.ttlive_audience_resolution, "string", "ttlive_audience_resolution"), ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_resolution_hd, "drawable", "ttlive_icon_toolbar_resolution_hd"), ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_resolution_hd, "drawable", "ttlive_icon_toolbar_resolution_hd"), ZeusTransformUtils.mapRes(R.string.ttlive_audience_resolution, "string", "ttlive_audience_resolution")),
    ROOM_INTRO(0, ZeusTransformUtils.mapRes(R.drawable.ttlive_toolbar_room_intro, "drawable", "ttlive_toolbar_room_intro"), ZeusTransformUtils.mapRes(R.string.ttlive_room_intro, "string", "ttlive_room_intro")),
    RECHARGE_RECORD(0, ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_recharge_record, "drawable", "ttlive_icon_toolbar_recharge_record"), ZeusTransformUtils.mapRes(R.string.ttlive_toolbar_recharge_record, "string", "ttlive_toolbar_recharge_record")),
    MESSAGE_BOX(0, ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_notification, "drawable", "ttlive_icon_toolbar_notification"), ZeusTransformUtils.mapRes(R.string.ttlive_notification, "string", "ttlive_notification")),
    GAME_GUESS(ZeusTransformUtils.mapRes(R.layout.ttlive_toolbar_game_guess, "layout", "ttlive_toolbar_game_guess"), ZeusTransformUtils.mapRes(R.layout.ttlive_toolbar_game_guess, "layout", "ttlive_toolbar_game_guess")),
    MINOR_REFUND(ZeusTransformUtils.mapRes(R.drawable.ttlive_minor_refund_icon, "drawable", "ttlive_minor_refund_icon"), ZeusTransformUtils.mapRes(R.drawable.ttlive_minor_refund_icon, "drawable", "ttlive_minor_refund_icon"), ZeusTransformUtils.mapRes(R.string.ttlive_minor_refund, "string", "ttlive_minor_refund")),
    REVOKE_AUTH(ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_revoke_auth, "drawable", "ttlive_icon_toolbar_revoke_auth"), ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_revoke_auth, "drawable", "ttlive_icon_toolbar_revoke_auth"), ZeusTransformUtils.mapRes(R.string.ttlive_revoke_auth, "string", "ttlive_revoke_auth"));

    private static Map<String, ToolbarButton> nameEnumMap;
    private int broadcastDrawableFolded;
    private int broadcastDrawableUnfolded;
    private int broadcastLayoutId;
    private int broadcastTitleId;
    private int drawableFolded;
    private int drawableUnfolded;
    private int layoutId;
    private int titleId;

    public static ToolbarButton valueOf(String str) {
        return (ToolbarButton) ZeusTransformUtils.preCheckCast(Enum.valueOf(ToolbarButton.class, str), ToolbarButton.class, "com.byted.broadcast.lite");
    }

    static {
        ToolbarButton[] values = values();
        nameEnumMap = new HashMap(values.length);
        for (ToolbarButton toolbarButton : values) {
            nameEnumMap.put(toolbarButton.name(), toolbarButton);
        }
    }

    ToolbarButton(int i) {
        this.layoutId = ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_common, "layout", "ttlive_view_toolbar_common");
        this.broadcastLayoutId = ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_common, "layout", "ttlive_view_toolbar_common");
        this.layoutId = i;
    }

    ToolbarButton(int i, int i2, int i3) {
        this(i, i2, i3, 0, 0, 0);
    }

    ToolbarButton(int i, int i2) {
        this.layoutId = ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_common, "layout", "ttlive_view_toolbar_common");
        this.broadcastLayoutId = ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_common, "layout", "ttlive_view_toolbar_common");
        this.layoutId = i;
        this.broadcastLayoutId = i2;
    }

    ToolbarButton(int i, int i2, int i3, int i4, int i5, int i6) {
        this.layoutId = ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_common, "layout", "ttlive_view_toolbar_common");
        this.broadcastLayoutId = ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_common, "layout", "ttlive_view_toolbar_common");
        this.drawableUnfolded = i;
        this.drawableFolded = i2;
        this.titleId = i3;
        this.broadcastDrawableUnfolded = i4;
        this.broadcastDrawableFolded = i5;
        this.broadcastTitleId = i6;
    }

    public int getDrawableUnfolded() {
        return this.drawableUnfolded;
    }

    public int getDrawableFolded() {
        return this.drawableFolded;
    }

    public int getTitleId() {
        return this.titleId;
    }

    public int getLayoutId() {
        return this.layoutId;
    }

    public int getBroadcastDrawableFolded() {
        int i = this.broadcastDrawableFolded;
        return i == 0 ? this.drawableFolded : i;
    }

    public int getBroadcastDrawableUnfolded() {
        int i = this.broadcastDrawableUnfolded;
        return i == 0 ? this.drawableUnfolded : i;
    }

    public int getBroadcastLayoutId() {
        int i = this.broadcastLayoutId;
        return i == 0 ? this.layoutId : i;
    }

    public int getBroadcastTitleId() {
        int i = this.broadcastTitleId;
        return i == 0 ? this.titleId : i;
    }

    public String getTag() {
        return getClass().getName();
    }

    public ExtendedToolbarButton extended() {
        return ExtendedToolbarButton.a(this);
    }

    public static ToolbarButton fromName(String str) {
        return (ToolbarButton) ZeusTransformUtils.preCheckCast(nameEnumMap.get(str), ToolbarButton.class, "com.byted.broadcast.lite");
    }
}
