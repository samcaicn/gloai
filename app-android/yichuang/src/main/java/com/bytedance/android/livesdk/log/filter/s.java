package com.bytedance.android.livesdk.log.filter;

import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LoginParamsFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class s extends a<LoginParams> {
    public LoginParams a;

    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public /* synthetic */ void a(Object obj) {
        a((LoginParams) ZeusTransformUtils.preCheckCast(obj, LoginParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(LoginParams loginParams) {
        String b = loginParams.b();
        if (b == null && k.a()) {
            throw new IllegalArgumentException("login params source cant be null");
        }
        a(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE, b);
        if ("silent_auth_guide".equals(b) || "silent_auth_guide_agreement".equals(b) || "silent_lite_interaction".equals(b)) {
            a("is_skip_confirm", "1");
        } else {
            a("is_skip_confirm", Room.USER_FROM_TIMELINE);
        }
        if (loginParams.e()) {
            a("is_coupon", "1");
        } else {
            a("is_coupon", Room.USER_FROM_TIMELINE);
        }
        if (loginParams.f()) {
            a("is_coin", "1");
        } else {
            a("is_coin", Room.USER_FROM_TIMELINE);
        }
        this.a = loginParams;
    }
}
