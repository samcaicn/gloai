package android.ss.com.vboost.c;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: Provider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public enum g {
    VENDOR(1),
    PLATFORM(2);


    /* renamed from: c, reason: collision with root package name */
    private int f107c;

    public static g valueOf(String str) {
        return (g) ZeusTransformUtils.preCheckCast(Enum.valueOf(g.class, str), g.class, "com.byted.broadcast.lite");
    }

    g(int i) {
        this.f107c = i;
    }
}
