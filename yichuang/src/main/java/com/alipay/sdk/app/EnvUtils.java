package com.alipay.sdk.app;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class EnvUtils {

    /* renamed from: a, reason: collision with root package name */
    public static EnvEnum f9263a = EnvEnum.ONLINE;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public enum EnvEnum {
        ONLINE,
        SANDBOX
    }

    public static boolean a() {
        return f9263a == EnvEnum.SANDBOX;
    }
}
