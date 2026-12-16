package com.bytedance.android.live.liveinteract.api.c;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LinkMonitorEventConst.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static Map<String, Integer> f4432a;

    static {
        HashMap hashMap = new HashMap();
        f4432a = hashMap;
        hashMap.put("rtc_turn_on", 10001);
        f4432a.put("rtc_turn_on_success", 10002);
        f4432a.put("rtc_turn_on_failed", 10003);
        f4432a.put("rtc_turn_off", 10004);
        f4432a.put("rtc_turn_off_success", 10005);
        f4432a.put("rtc_turn_off_failed", 10006);
        f4432a.put("rtc_first_frame", 10007);
        f4432a.put("rtc_user_leave", 10008);
        f4432a.put("rtc_user_join", 10009);
        f4432a.put("rtc_on_error", 10010);
        f4432a.put("rtc_mix_stream", 10011);
        f4432a.put("rtc_mix_sei", 10012);
        f4432a.put("rtc_mute_other", 10013);
        f4432a.put("rtc_switch_audio", 10014);
        f4432a.put("rtc_first_audio_frame", 10015);
        f4432a.put("rtc_mute_allremote", 10016);
        f4432a.put("rtc_mute_audio", 10017);
        f4432a.put("rtc_unmute_audio", 10018);
        f4432a.put("sei_too_long", 10019);
        f4432a.put("rtc_start_time_out", 10020);
        f4432a.put("rtc_stop_time_out", 10021);
        f4432a.put("join_channel_success", 20001);
        f4432a.put("join_channel_failed", 20002);
        f4432a.put("leave_channel_success", 20003);
        f4432a.put("leave_channel_failed", 20004);
        f4432a.put("finish_link_mic_success", 20005);
        f4432a.put("finish_link_mic_failed", 20006);
        f4432a.put("start_link_mic_success", 20007);
        f4432a.put("start_link_mic_failed", 20008);
        f4432a.put("guest_reply_success", 20007);
        f4432a.put("guest_reply_failed", 20008);
        f4432a.put("guest_apply_success", 20009);
        f4432a.put("guest_apply_failed", 20010);
        f4432a.put("guest_receive_kickout_msg", 2011);
        f4432a.put("guest_receive_permit_msg", 20012);
        f4432a.put("guest_receive_invite_msg", 20013);
        f4432a.put("kickout_audience_success", 20014);
        f4432a.put("kickout_audience_failed", 20015);
        f4432a.put("silence_audience_success", 20016);
        f4432a.put("silence_audience_failed", 20017);
        f4432a.put("unsilence_audience_success", 20018);
        f4432a.put("unsilence_audience_failed", 20019);
        f4432a.put("permit_audience_success", 20020);
        f4432a.put("permit_audience_failed", 20021);
        f4432a.put("invite_audience_success", 20022);
        f4432a.put("invite_audience_failed", 20023);
        f4432a.put("anchor_receive_auto_join_msg", 20024);
        f4432a.put("anchor_receive_reply_msg", 20025);
        f4432a.put("anchor_receive_admin_agree_msg", 20026);
        f4432a.put("anchor_continue_room_linkmic", 20027);
        f4432a.put("pk_first_frame_log_time_error", 20028);
        f4432a.put("self_mute_state_error", 20029);
        f4432a.put("self_not_on_seat", 20030);
        f4432a.put("kickout_when_rtc_user_lost", 20031);
        f4432a.put("on_pause_mute_error", 20032);
        f4432a.put("self_silence_but_not_mute", 20032);
    }

    public static int a(String str, int i, boolean z) {
        if (f4432a.containsKey(str)) {
            return ((Integer) ZeusTransformUtils.preCheckCast(f4432a.get(str), Integer.class, "com.byted.broadcast.lite")).intValue() + (i * 100000) + (z ? 1000000 : 2000000);
        }
        return 0;
    }
}
