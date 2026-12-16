package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;

/* compiled from: GiftGroupMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class az extends i {
    public long a;
    public int b;
    private User c;
    private long d;
    private String e;
    private int f;
    private int g;
    private int h;
    private int i;
    private ImageModel j;
    private boolean k = false;

    public boolean canText() {
        return true;
    }

    public az() {
        this.type = MessageType.GIFT_GROUP;
    }

    public int a() {
        return this.g;
    }

    public void a(int i) {
        this.g = i;
    }

    public void b(int i) {
        this.h = i;
    }

    public int b() {
        return this.i;
    }

    public void c(int i) {
        this.i = i;
    }

    public ImageModel c() {
        return this.j;
    }

    public void a(ImageModel imageModel) {
        this.j = imageModel;
    }

    public User d() {
        return this.c;
    }

    public void a(User user) {
        this.c = user;
    }

    public void d(int i) {
        this.f = i;
    }

    public long e() {
        return this.d;
    }

    public void a(long j) {
        this.d = j;
    }

    public String f() {
        return this.e;
    }

    public void a(String str) {
        this.e = str;
    }

    public void b(long j) {
        this.a = j;
    }

    public boolean isCurrentRoom(long j) {
        return this.a == j;
    }

    @Override // com.bytedance.android.livesdk.message.model.i
    public boolean supportDisplayText() {
        return (getBaseMessage() == null || getBaseMessage().displayText == null) ? false : true;
    }

    public boolean g() {
        return this.k;
    }

    public void a(boolean z) {
        this.k = z;
    }
}
