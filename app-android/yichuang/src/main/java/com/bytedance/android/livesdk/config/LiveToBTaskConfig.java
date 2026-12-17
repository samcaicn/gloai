package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: LiveToBTaskConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/config/LiveToBTaskConfig;", "", "()V", "taskList", "", "getTaskList", "()Ljava/lang/String;", "setTaskList", "(Ljava/lang/String;)V", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.LiveToBTaskConfig, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveToBTaskConfig {

    @SerializedName("task_list")
    private String a = "{\"task_panel_title\":\"做任务赚金币\",\"entry_config\":{\"content_receive\":\"做任务领奖励\",\"box_icon_normal_url\":\"http://p3-webcast.douyinpic.com/img//webcast/normal.png~tplv-obj.image\",\"box_icon_finish_url\":\"http://p3-webcast.douyinpic.com/img//webcast/box_icon_finish_lib2.webp~tplv-obj.image\",\"box_icon_finish_static_url\":\"http://p3-webcast.douyinpic.com/img//webcast/finish_static.png~tplv-obj.image\",\"box_icon_alien_url\":\"http://p11-webcast.douyinpic.com/img//webcast/box_icon_alien_lib2.webp~tplv-obj.image\",\"reward_name\":\"金币\"},\"pangle_task_items\":[{\"type\":10001,\"name\":\"看播任务\",\"before\":{\"title\":\"看直播领奖励\",\"desc\":\"观看直播达${count_down}秒可领取奖励\",\"btn_text\":\"${count_down}秒后领取\"},\"after\":{\"title\":\"看直播领奖励\",\"desc\":\"观看直播达${count_down}秒可领取奖励\",\"btn_text\":\"已完成\"},\"close_dialog\":{\"content_text\":\"观看直播奖励\",\"button_text\":\"再看${count_down}可领奖励\"},\"freqCtr\":{\"day_limit\":1,\"life_limit\":3,\"limit_key\":\"watch_live\"},\"priority\":0},{\"type\":10002,\"name\":\"关联抖音账号\",\"before\":{\"title\":\"关联抖音账号\",\"desc\":\"现在关联抖音账号可得${amount_max}金币\",\"sub_title\":\"${amount}金币\",\"btn_text\":\"去关联\"},\"after\":{\"title\":\"关联抖音账号\",\"desc\":\"现在关联抖音账号可得${amount_max}金币\",\"sub_title\":\"${amount}金币\",\"btn_text\":\"已完成\"},\"close_dialog\":{\"content_text\":\"关联抖音账号再领${amount}金币\",\"button_text\":\"现在去关联\"},\"freqCtr\":{\"day_limit\":1,\"life_limit\":3,\"limit_key\":\"login_in\"},\"priority\":1},{\"type\":10003,\"name\":\"下单额外返金币\",\"content_new\":\"下单额外返金币\",\"before\":{\"title\":\"下单额外返金币\",\"desc\":\"现在下单可得${amount_max}金币\",\"sub_title\":\"${amount}金币\",\"btn_text\":\"去下单\"},\"progress\":{\"title\":\"下单额外返金币\",\"desc\":\"订单未确认收货，金币待入账\",\"sub_title\":\"${amount}金币\",\"btn_text\":\"已完成\"},\"after\":{\"title\":\"下单额外返金币\",\"desc\":\"已确认收货，${delay_day}天后金币入账\",\"sub_title\":\"${amount}金币\",\"btn_text\":\"已完成\"},\"close_dialog\":{\"content_text\":\"现在下单再领${amount}金币\",\"button_text\":\"去下单\"},\"freqCtr\":{\"day_limit\":1,\"life_limit\":3,\"limit_key\":\"place_order\"},\"priority\":2}]}";

    /* renamed from: a, reason: from getter */
    public final String getA() {
        return this.a;
    }
}
