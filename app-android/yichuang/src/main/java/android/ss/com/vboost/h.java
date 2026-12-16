package android.ss.com.vboost;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: Status.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public enum h {
    BEGIN(1),
    END(2);


    /* renamed from: c, reason: collision with root package name */
    private int f165c;

    public static h valueOf(String str) {
        return (h) ZeusTransformUtils.preCheckCast(Enum.valueOf(h.class, str), h.class, "com.byted.broadcast.lite");
    }

    h(int i) {
        this.f165c = i;
    }
}
