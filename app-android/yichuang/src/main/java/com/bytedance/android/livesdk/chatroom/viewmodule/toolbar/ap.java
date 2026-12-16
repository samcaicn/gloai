package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ToolbarSecondButton.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public enum ap {
    FansGroup(ZeusTransformUtils.mapRes(R.string.ttlive_live_profile_manage_fans_group_list, "string", "ttlive_live_profile_manage_fans_group_list"));

    private int b;

    public static ap valueOf(String str) {
        return (ap) ZeusTransformUtils.preCheckCast(Enum.valueOf(ap.class, str), ap.class, "com.byted.broadcast.lite");
    }

    ap(int i) {
        this.b = i;
    }
}
