package glide.r_.a.g;

import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.zb.ZbSettingConfig;
import glide.w_.a.m.i;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FrameShowBlConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public static boolean a = true;
    public static int b = glide.w_.a.m.c.x();
    public static float c;
    public static float d;

    /* compiled from: FrameShowBlConfig.java */
    /* renamed from: glide.r_.a.g.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class C0174a extends Thread {

        /* compiled from: FrameShowBlConfig.java */
        /* renamed from: glide.r_.a.g.a$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0175a extends TypeToken<List<BgBean>> {
            public C0175a(C0174a c0174a) {
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x0119  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0187  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x01f4  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x0273  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x028b  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x0373 A[ADDED_TO_REGION, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:82:0x00dc  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x00e1  */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 925
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.g.a.C0174a.run():void");
        }
    }

    public static void a() {
        if (i.a("is_change_full_position")) {
            return;
        }
        String h = i.h(ZbSettingConfig.ZB_SETTING_CONFIG);
        ZbSettingConfig zbSettingConfig = TextUtils.isEmpty(h) ? null : (ZbSettingConfig) glide.w_.a.m.f.b(h, ZbSettingConfig.class);
        if (zbSettingConfig == null) {
            zbSettingConfig = new ZbSettingConfig();
        }
        if (zbSettingConfig.isShow16bi9()) {
            new C0174a().start();
        } else {
            i.j("is_change_full_position", true);
        }
    }

    public static List<Float> b(float f2, float f3, float f4, float f5, float f6, float f7) {
        return c(f2, f3, f4, f5, f6, f7, false);
    }

    public static List<Float> c(float f2, float f3, float f4, float f5, float f6, float f7, boolean z) {
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        ArrayList arrayList = new ArrayList();
        if (f4 > 0.0f) {
            float y = glide.w_.a.m.c.y();
            float x = glide.w_.a.m.c.x();
            if (z) {
                x = 1.7777778f * y;
            }
            float f14 = f4 / f5;
            float f15 = f2 / f3;
            float f16 = y / x;
            if (f14 > f15) {
                float f17 = (f3 / f5) * f4;
                float f18 = (f6 + ((f17 - f2) / 2.0f)) / f17;
                if (f14 > f16) {
                    float f19 = x / f5;
                    float f20 = f4 * f19;
                    glide.w_.a.m.a.b("aaax", "情况一_bgWhBl > oldPmWhBl_并且_bgWhBl > curPmWhBl:");
                    glide.w_.a.m.a.b("aaax", "getPosition_newAmplify:" + f19);
                    glide.w_.a.m.a.b("aaax", "getPosition_oldBgWidth:" + f17);
                    glide.w_.a.m.a.b("aaax", "getPosition_newBgWidth:" + f20);
                    f8 = f20 / f17;
                    float f21 = (f20 * f18) - ((f20 - y) / 2.0f);
                    f13 = f7 * f8;
                    f12 = f21;
                } else {
                    float f22 = y / f14;
                    glide.w_.a.m.a.b("aaax", "情况二_bgWhBl > oldPmWhBl_并且_bgWhBl <= curPmWhBl:");
                    glide.w_.a.m.a.b("aaax", "getPosition_oldBgWidth:" + f17);
                    glide.w_.a.m.a.b("aaax", "getPosition_newBgWidth:" + y);
                    glide.w_.a.m.a.b("aaax", "getPosition_newBgHeight:" + f22);
                    float f23 = y / f17;
                    f12 = y * f18;
                    f13 = (f7 * f23) - ((f22 - x) / 2.0f);
                    f8 = f23;
                }
                f11 = f12;
                f10 = f13;
            } else if (f14 <= f15) {
                float f24 = f2 / f14;
                float f25 = (f7 + ((f24 - f3) / 2.0f)) / f24;
                float f26 = f6 / f2;
                if (f14 > f16) {
                    float f27 = x / f5;
                    float f28 = f4 * f27;
                    float f29 = f28 / f14;
                    glide.w_.a.m.a.b("aaax", "情况三_bgWhBl <= oldPmWhBl_并且_bgWhBl > curPmWhBl:");
                    glide.w_.a.m.a.b("aaax", "getPosition_newAmplify:" + f27);
                    glide.w_.a.m.a.b("aaax", "getPosition_oldBgWidth:" + f2);
                    glide.w_.a.m.a.b("aaax", "getPosition_newBgWidth:" + f28);
                    glide.w_.a.m.a.b("aaax", "getPosition_newBgHeight:" + f29);
                    f8 = f28 / f2;
                    f9 = (f28 * f26) - ((f28 - y) / 2.0f);
                    f10 = f29 * f25;
                    arrayList.add(Float.valueOf(f8));
                    arrayList.add(Float.valueOf(f9));
                    arrayList.add(Float.valueOf(f10));
                    return arrayList;
                }
                float f30 = y / f14;
                glide.w_.a.m.a.b("aaax", "情况四_bgWhBl <= oldPmWhBl_并且_bgWhBl >= curPmWhBl:");
                glide.w_.a.m.a.b("aaax", "getPosition_oldBgWidth:" + f2);
                glide.w_.a.m.a.b("aaax", "getPosition_newBgWidth:" + y);
                glide.w_.a.m.a.b("aaax", "getPosition_newBgHeight:" + f30);
                float f31 = y / f2;
                f10 = (f30 * f25) - ((f30 - x) / 2.0f);
                f11 = f6 * f31;
                f8 = f31;
            }
            f9 = f11;
            arrayList.add(Float.valueOf(f8));
            arrayList.add(Float.valueOf(f9));
            arrayList.add(Float.valueOf(f10));
            return arrayList;
        }
        f8 = 1.0f;
        f9 = f6;
        f10 = f7;
        arrayList.add(Float.valueOf(f8));
        arrayList.add(Float.valueOf(f9));
        arrayList.add(Float.valueOf(f10));
        return arrayList;
    }
}
