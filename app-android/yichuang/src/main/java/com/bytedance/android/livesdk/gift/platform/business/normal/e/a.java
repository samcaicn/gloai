package com.bytedance.android.livesdk.gift.platform.business.normal.e;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.message.Text;

/* compiled from: BaseGiftMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private long a;
    private long b;
    private String c;
    private Text d;
    private User e;
    private User f;
    private boolean g = true;
    private int h = 1;

    public a(long j) {
        this.a = j;
    }

    public a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public long h() {
        return this.a;
    }

    public long i() {
        return this.b;
    }

    public String j() {
        return this.c;
    }

    public void a(String str) {
        this.c = str;
    }

    public User k() {
        return this.e;
    }

    public String l() {
        User user = this.e;
        return user != null ? user.getId() : "";
    }

    public Text m() {
        return this.d;
    }

    public void a(Text text) {
        this.d = text;
    }

    public void a(User user) {
        this.e = user;
    }

    public User n() {
        return this.f;
    }

    public void b(User user) {
        this.f = user;
    }

    public void a(boolean z) {
        this.g = z;
    }

    public int o() {
        return this.h;
    }

    public void b(int i) {
        this.h = i;
    }
}
