package com.bytedance.android.livesdk.chatroom.event;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.message.CommonMessageData;

/* compiled from: NormalGiftEndEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ag {
    private User a;
    private String b;
    private long c;
    private int d;
    private int e;
    private int f;
    private int g;
    private ImageModel h;
    private CommonMessageData i;
    private boolean j = false;

    public ag(User user, String str, long j) {
        this.a = user;
        this.b = str;
        this.c = j;
    }

    public int a() {
        return this.d;
    }

    public void a(int i) {
        this.d = i;
    }

    public int b() {
        return this.e;
    }

    public void b(int i) {
        this.e = i;
    }

    public int c() {
        return this.f;
    }

    public void c(int i) {
        this.f = i;
    }

    public int d() {
        return this.g;
    }

    public void d(int i) {
        this.g = i;
    }

    public CommonMessageData e() {
        return this.i;
    }

    public void a(CommonMessageData commonMessageData) {
        this.i = commonMessageData;
    }

    public User f() {
        return this.a;
    }

    public String g() {
        return this.b;
    }

    public long h() {
        return this.c;
    }

    public ImageModel i() {
        return this.h;
    }

    public void a(ImageModel imageModel) {
        this.h = imageModel;
    }

    public boolean j() {
        return this.j;
    }

    public void a(boolean z) {
        this.j = z;
    }
}
