package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* compiled from: BarrageSetting.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a implements Serializable {

    @SerializedName("barrage_area")
    private int a = BarrageSettingArea.HALF.getG();

    @SerializedName("font_size")
    private int b = BarrageSettingFont.MID.getK();

    @SerializedName("alpha")
    private int c = 100;

    @SerializedName("is_gift_open")
    private boolean d = true;

    @SerializedName("is_need_roll_back")
    private boolean e = false;

    public BarrageSettingArea a() {
        return BarrageSettingArea.e.a(this.a);
    }

    public void a(BarrageSettingArea barrageSettingArea) {
        this.a = barrageSettingArea.getG();
    }

    public BarrageSettingFont b() {
        return BarrageSettingFont.i.a(this.b);
    }

    public void a(BarrageSettingFont barrageSettingFont) {
        this.b = barrageSettingFont.getK();
    }

    public int c() {
        return this.c;
    }

    public void a(int i) {
        this.c = i;
    }

    public boolean d() {
        return this.d;
    }

    public void a(boolean z) {
        this.d = z;
    }

    public boolean e() {
        return this.e;
    }

    public void b(boolean z) {
        this.e = z;
    }
}
