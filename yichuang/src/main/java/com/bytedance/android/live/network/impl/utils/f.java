package com.bytedance.android.live.network.impl.utils;

import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.network.a_;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.model.d;
import com.bytedance.android.livesdk.log.h;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: TrialBroadcastHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f {
    public HashMap<String, String> a;
    public Map<String, String> b;
    private Map<String, String> c;
    private long d;
    private long e;
    private boolean f;
    private boolean g;
    private boolean h;
    private String i;
    private int j;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TrialBroadcastHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        public static f a = new f();
    }

    public boolean f() {
        return false;
    }

    private f() {
        this.c = null;
        this.d = 0L;
        this.e = 0L;
        this.f = false;
        this.g = false;
        this.h = false;
    }

    public static f a() {
        return a.a;
    }

    public boolean b() {
        return f() && this.f;
    }

    public boolean c() {
        if (!b()) {
            return false;
        }
        au.a("完成实名认证即可拥有完整直播体验");
        return true;
    }

    public boolean a(String str) {
        if (TextUtils.equals(str, "/webcast/room/create/")) {
            return f();
        }
        return b();
    }

    public void a(boolean z) {
        this.f = z;
        e();
    }

    public String d() {
        long j = this.d;
        if (j == 0) {
            return IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        long j2 = this.e;
        return j2 == 0 ? IHostAction.IBeautyValueChangeService.GENDER_MALE : String.valueOf((j2 - j) / 1000);
    }

    public void b(boolean z) {
        com.bytedance.android.live.core.b_.a.e("TrialBroadcastHelper", "setEnableTrialLive = " + z);
        this.g = z;
        e();
    }

    public void e() {
        boolean b = b();
        if (this.h == b) {
            return;
        }
        this.h = b;
        i a2 = h.a().a(d.class);
        if (b) {
            a2.a("is_trial", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        } else {
            a2.a("is_trial");
        }
    }

    public HashMap<String, String> g() {
        return this.a;
    }

    public Map<String, String> h() {
        return this.b;
    }

    public void i() {
        this.c = null;
        this.d = 0L;
        this.e = 0L;
        a(false);
        b(false);
        this.a = null;
        this.b = null;
        this.i = null;
        this.j = 0;
    }

    public String a(a.C0017a c0017a, String str) {
        String b = c0017a.b();
        if (!a().a(b)) {
            return str;
        }
        if (this.c == null) {
            j();
        }
        Map<String, String> map = this.c;
        if (map == null || map.size() == 0 || TextUtils.isEmpty(b) || !this.c.containsKey(b)) {
            return str;
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(this.c.get(b), String.class, "com.byted.broadcast.lite");
        return TextUtils.isEmpty(str2) ? str : str.replace(b, str2);
    }

    private void j() {
        String str = (String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_TRIAL_MOCK_LIST.getValue(), String.class, "com.byted.broadcast.lite");
        if (!TextUtils.isEmpty(str)) {
            Map<String, String> b = b(str);
            this.c = b;
            if (b != null && !b.isEmpty()) {
                return;
            }
        }
        this.c = b("{\n   \"/webcast/gift/set_room_supported/\":\"/webcast/stub/gift/set_room_supported/\",\n   \"/webcast/room/info/\":\"/webcast/stub/room/info/\",\n   \"/webcast/room/internal_ci_info/\":\"/webcast/stub/room/internal_ci_info/\",\n   \"/webcast/room/in_room_banner/\":\"/webcast/stub/room/in_room_banner/\",\n   \"/webcast/lottery/melon/check_user_right/\":\"/webcast/stub/lottery/melon/check_user_right/\",\n   \"/webcast/room/decoration/set/\":\"/webcast/stub/room/decoration/set/\",\n   \"/webcast/room/decoration/\":\"/webcast/stub/room/decoration/\",\n   \"/webcast/room/decoration/audit_text/\":\"/webcast/stub/room/decoration/audit_text/\",\n   \"/webcast/room/ping/anchor/\":\"/webcast/stub/room/ping/anchor/\",\n   \"/webcast/assets/effects/\":\"/webcast/stub/assets/effects/\",\n   \"/webcast/linkmic_audience/list/\":\"/webcast/stub/linkmic_audience/list/\",\n   \"/webcast/linkmic_audience/get_settings/\":\"/webcast/stub/linkmic_audience/get_settings/\",\n   \"/webcast/linkmic_audience/turn_on/\":\"/webcast/stub/linkmic_audience/turn_on/\",\n   \"/webcast/linkmic_audience/join_channel/\":\"/webcast/stub/linkmic_audience/join_channel/\",\n   \"/webcast/room/chat/\":\"/webcast/stub/room/chat/\",\n   \"/webcast/room/chat/guidance/\":\"/webcast/stub/room/chat/guidance/\",\n   \"/webcast/linkmic/apply/\":\"/webcast/stub/linkmic/apply/\",\n   \"/webcast/linkmic/invite/\":\"/webcast/stub/linkmic/invite/\",\n   \"/webcast/room/interact_entrance/\":\"/webcast/stub/room/interact_entrance/\",\n   \"/webcast/linkmic/rivals/\":\"/webcast/stub/linkmic/rivals/\",\n   \"/webcast/linkmic/battle/auto_match/\":\"/webcast/stub/linkmic/battle/auto_match/\",\n   \"/webcast/gift/send/\":\"/webcast/stub/gift/send/\",\n   \"/webcast/fansclub/modify_name/\":\"/webcast/stub/fansclub/modify_name/\",\n   \"/webcast/room/update_room_challenge/\":\"/webcast/stub/room/update_room_challenge/\",\n   \"/webcast/linkmic/settings/\":\"/webcast/stub/linkmic/settings/\",\n   \"/webcast/linkmic/update_settings/\":\"/webcast/stub/linkmic/update_settings/\",\n   \"/webcast/room/like/\":\"/webcast/stub/room/like/\",\n   \"/webcast/lottery/melon/create_lottery/\":\"/webcast/stub/lottery/melon/create_lottery/\",\n   \"/webcast/gift/vote/create/\":\"/webcast/stub/gift/vote/create/\",\n   \"/webcast/wish/make/\":\"/webcast/stub/wish/make/\",\n   \"/webcast/room/silence/list/\":\"/webcast/stub/room/silence/list/\",\n   \"/webcast/room/silence/\":\"/webcast/stub/room/silence/\",\n   \"/webcast/room/unsilence/\":\"/webcast/stub/room/unsilence/\",\n   \"/webcast/user/admin/update/\":\"/webcast/user/admin/update/\",\n   \"/webcast/diamond/first_charge/\":\"/webcast/stub/diamond/first_charge/\",\n   \"/webcast/diamond/\":\"/webcast/stub/diamond/\",\n   \"/webcast/linkmic_audience/init/\":\"/webcast/stub/linkmic_audience/init/\",\n   \"/webcast/linkmic/battle/feedback/\":\"/webcast/stub/battle/feedback/\",\n   \"/webcast/screen_chat/\":\"/webcast/stub/screen_chat/\",\n   \"/webcast/interact/draw_something/start/\":\"/webcast/stub/interact/draw_something/start/\",\n   \"/webcast/room/create/\":\"/webcast/stub/room/create/\"\n}");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.bytedance.android.live.network.impl.c.f$1] */
    private Map<String, String> b(String str) {
        try {
            return (Map) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(str, new TypeToken<HashMap<String, String>>() { // from class: com.bytedance.android.live.network.impl.c.f.1
            }.getType()), Map.class, "com.byted.broadcast.lite");
        } catch (Exception e) {
            com.bytedance.android.live.core.b_.a.e("TrialBroadcastHelper", "getMockList " + e.getMessage());
            return null;
        }
    }
}
