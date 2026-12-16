package com.bytedance.android.livesdk.chatroom.event;

import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;

/* compiled from: LiveSwitchVideoQualityEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ac {
    public final String a;
    public final String b;
    public final String c;
    public final LiveCoreSDKData.Quality d;
    public boolean e = false;
    public String f = "";
    public boolean g = true;

    public ac(String str, String str2, String str3, LiveCoreSDKData.Quality quality) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = quality;
    }
}
