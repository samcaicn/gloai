package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.FlexImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: RoomPushMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class eb extends i {

    @SerializedName("content")
    String a;

    @SerializedName("color")
    String b;

    @SerializedName("traceid")
    String c;

    @SerializedName("icon")
    ImageModel d;

    @SerializedName("action_content")
    String e;

    @SerializedName("action_type")
    String f = IHostAction.IBeautyValueChangeService.GENDER_MALE;

    @SerializedName("push_message_display_time")
    long g;

    @SerializedName("background_image")
    FlexImageModel h;

    @SerializedName("new_background_image")
    FlexImageModel i;

    @SerializedName("action_icon")
    ImageModel j;

    @SerializedName("source")
    String k;
    private transient int l;
    private String m;

    public eb() {
        this.type = MessageType.ROOM_PUSH;
    }

    public String a() {
        return this.a;
    }

    public void a(String str) {
        this.a = str;
    }

    public String b() {
        return this.b;
    }

    public void b(String str) {
        this.b = str;
    }

    public void c(String str) {
        this.c = str;
    }

    public void a(ImageModel imageModel) {
        this.d = imageModel;
    }

    public String c() {
        return this.e;
    }

    public void d(String str) {
        this.e = str;
    }

    public String d() {
        return this.f;
    }

    public void e(String str) {
        this.f = str;
    }

    public long e() {
        return this.g;
    }

    public void a(long j) {
        this.g = j;
    }

    public ImageModel f() {
        return this.i;
    }

    public ImageModel g() {
        return this.j;
    }

    public String h() {
        return this.k;
    }

    public void f(String str) {
        this.k = str;
    }

    public int i() {
        return this.l;
    }

    public void a(int i) {
        this.l = i;
    }

    public String j() {
        return this.m;
    }

    public void g(String str) {
        this.m = str;
    }

    @Override // com.bytedance.android.livesdk.message.model.i
    public boolean supportDisplayText() {
        return (getBaseMessage() == null || getBaseMessage().displayText == null) ? false : true;
    }
}
