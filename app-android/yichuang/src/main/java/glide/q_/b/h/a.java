package glide.q_.b.h;

import com.lansosdk.svga.proto.AudioEntity;

/* compiled from: SVGAAudioEntity.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class a {
    public Integer a;

    public a(AudioEntity audioEntity) {
        l.m.b.f.f(audioEntity, "audioItem");
        String str = audioEntity.audioKey;
        Integer num = audioEntity.startFrame;
        if (num != null) {
            num.intValue();
        }
        Integer num2 = audioEntity.endFrame;
        if (num2 != null) {
            num2.intValue();
        }
        Integer num3 = audioEntity.startTime;
        if (num3 != null) {
            num3.intValue();
        }
        Integer num4 = audioEntity.totalTime;
        if (num4 != null) {
            num4.intValue();
        }
    }

    public final Integer a() {
        return this.a;
    }

    public final void b(Integer num) {
        this.a = num;
    }
}
