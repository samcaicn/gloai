package com.six.common.net.requestBean;

import android.os.Build;
import com.six.common.app.CommonApp;
import glide.w_.a.b.a;
import glide.w_.a.m.c;
import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class EquipmentRequest implements Serializable {
    public String pid = a.c;
    public int productId = 15;
    public String channel = c.n();
    public String code = new glide.w_.a.f.k_.c(CommonApp.e()).a().toString();
    public String version = c.B();
    public String osVersion = Build.VERSION.RELEASE;
    public String brand = Build.BRAND;
    public String model = Build.MODEL;
    public String os = "android";
    public String rate = c.y() + "x" + c.x();
    public String lnt = "1";
    public String lat = "1";
    public String ip = c.t(CommonApp.e());
    public String IMEI = c.r();
    public String IMSI = c.s();
    public int packType = glide.w_.a.f.a_.a_;
}
