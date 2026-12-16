package com.bytedance.android.livesdk.chatroom.event;

import android.os.Bundle;
import com.bytedance.android.live.base.model.user.User;

/* compiled from: WannaSendGiftEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class bg {
    private User a;
    private Bundle b;
    private long c;
    private int d;
    private String e;
    private int f;
    private LocateGiftInfo g;

    public bg(User user, LocateGiftInfo locateGiftInfo, Bundle bundle, String str, int i, int i2) {
        this.d = 1;
        this.f = 1;
        this.g = null;
        this.g = locateGiftInfo;
        this.a = user;
        this.b = bundle;
        this.e = str;
        this.d = i;
        this.f = i2;
    }

    public bg(User user, LocateGiftInfo locateGiftInfo, Bundle bundle, String str, int i) {
        this(user, locateGiftInfo, bundle, str, i, 1);
    }

    public bg(Bundle bundle, int i) {
        this(null, null, bundle, "", 1, i);
    }

    public bg(int i) {
        this.d = 1;
        this.f = 1;
        this.g = null;
        this.d = i;
    }

    public User a() {
        return this.a;
    }

    public long b() {
        return this.c;
    }

    public Bundle c() {
        return this.b;
    }

    public int d() {
        return this.d;
    }

    public LocateGiftInfo e() {
        LocateGiftInfo locateGiftInfo = this.g;
        return locateGiftInfo != null ? locateGiftInfo : LocateGiftInfo.getDefault();
    }

    public String f() {
        return this.e;
    }
}
