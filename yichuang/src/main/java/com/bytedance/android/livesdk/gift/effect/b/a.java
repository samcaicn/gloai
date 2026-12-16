package com.bytedance.android.livesdk.gift.effect.b;

import android.text.Spannable;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.el;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: EffectMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private long a;
    private long b;
    private int c;
    private String d;
    private boolean e;
    private User f;
    private User g;
    private String h;
    private el i;
    private long j;
    private int k;
    private Spannable n;
    private String o;
    private boolean l = true;
    private boolean m = true;
    private boolean p = false;

    public long a() {
        return this.a;
    }

    public a a(long j) {
        this.a = j;
        return this;
    }

    public long b() {
        return this.b;
    }

    public a b(long j) {
        this.b = j;
        return this;
    }

    public int c() {
        return this.c;
    }

    public a a(int i) {
        this.c = i;
        return this;
    }

    public String d() {
        return this.d;
    }

    public a a(String str) {
        this.d = str;
        return this;
    }

    public boolean e() {
        return this.e;
    }

    public a a(boolean z) {
        this.e = z;
        return this;
    }

    public a a(User user) {
        this.f = user;
        return this;
    }

    public User f() {
        return this.g;
    }

    public a b(User user) {
        this.g = user;
        return this;
    }

    public String g() {
        return this.h;
    }

    public a b(String str) {
        this.h = str;
        return this;
    }

    public el h() {
        return this.i;
    }

    public a a(el elVar) {
        this.i = elVar;
        return this;
    }

    public long i() {
        return this.j;
    }

    public a c(long j) {
        this.j = j;
        return this;
    }

    public a b(int i) {
        this.k = i;
        return this;
    }

    public a b(boolean z) {
        this.l = z;
        return this;
    }

    public boolean j() {
        return this.m;
    }

    public a c(boolean z) {
        this.m = z;
        return this;
    }

    public Spannable k() {
        return this.n;
    }

    public a a(Spannable spannable) {
        this.n = (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite");
        return this;
    }

    public String l() {
        return this.o;
    }

    public a c(String str) {
        this.o = str;
        return this;
    }

    public a d(boolean z) {
        this.p = z;
        return this;
    }

    public boolean m() {
        return this.p;
    }
}
