package glide.w_.b;

import android.content.Context;
import android.text.TextUtils;
import com.faceunity.fulivedemo.BeautyConfig;
import com.faceunity.fulivedemo.entity.MzTxBean;
import com.faceunity.fulivedemo.entity.MzTxMode;
import com.faceunity.fulivedemo.event.SelAvtEvent;
import com.meishe.nveffectkit.beauty.NveBeautyBlurTypeEnum;
import com.meishe.nveffectkit.constants.NveDetectionModelType;
import com.meishe.nveffectkit.makeup.NveMakeupTypeEnum;
import com.meishe.nveffectkit.microShape.NveMicroShapeTypeEnum;
import com.meishe.nveffectkit.render.NveRenderConfig;
import com.meishe.nveffectkit.render.enumeration.NveFormatType;
import com.meishe.nveffectkit.render.enumeration.NveRenderError;
import com.meishe.nveffectkit.render.enumeration.NveTextureLayout;
import com.meishe.nveffectkit.render.enumeration.NveTextureType;
import com.meishe.nveffectkit.shape.NveShapeTypeEnum;
import com.six.common.app.CommonApp;
import com.six.meishelibrary.entity.MsFilterEnum;
import glide.s_.a.f.b_;
import glide.s_.a.i.c;
import glide.s_.a.i.d;
import glide.s_.a.i.e;
import glide.s_.a.i.f;
import glide.s_.a.l.g;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: MeiSheInlet.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public static volatile a p0;
    public c a;
    public glide.s_.a.f.a c;
    public b d;
    public b e;

    /* renamed from: f, reason: collision with root package name */
    public b f422f;
    public b g;
    public b h;
    public b i;
    public glide.s_.a.h.a j;
    public boolean k;
    public boolean l;
    public BeautyConfig n;
    public glide.s_.a.e.a n0;
    public boolean o;
    public Map<String, String> o0;
    public glide.s_.a.b.a p;
    public glide.s_.a.k.a q;
    public glide.s_.a.g.a r;
    public boolean m = true;
    public final Map<String, String> s = new LinkedHashMap();
    public String t = "";
    public final List<NveShapeTypeEnum> u = new ArrayList();
    public float v = 0.0f;
    public float w = 10.0f;
    public float x = 10.0f;
    public float y = 10.0f;
    public float z = 10.0f;
    public float A = 10.0f;
    public float B = 10.0f;
    public float C = 10.0f;
    public float D = 10.0f;
    public float E = 10.0f;
    public float F = 10.0f;
    public float G = 10.0f;
    public float H = 10.0f;
    public float I = 10.0f;
    public float J = 10.0f;
    public float K = 10.0f;
    public float L = 10.0f;
    public float M = 10.0f;
    public float N = -10.0f;
    public float O = 10.0f;
    public float P = 10.0f;
    public float Q = 10.0f;
    public float R = 10.0f;
    public float S = 10.0f;
    public float T = 10.0f;
    public float U = 10.0f;
    public float V = 10.0f;
    public float W = 10.0f;
    public float X = 10.0f;
    public float Y = 10.0f;
    public float Z = 10.0f;
    public float a0 = 10.0f;
    public float b0 = 10.0f;
    public float c0 = 10.0f;
    public float d0 = 10.0f;
    public float e0 = 10.0f;
    public float f0 = 10.0f;
    public float g0 = 10.0f;
    public float h0 = 10.0f;
    public float i0 = 10.0f;
    public float j0 = 10.0f;
    public float k0 = 10.0f;
    public int l0 = 0;
    public int m0 = 0;
    public final glide.s_.a.a b = glide.s_.a.a.e();

    public static String b(String str) {
        if (g.a(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || str.lastIndexOf(File.separator) >= lastIndexOf) ? "" : str.substring(lastIndexOf + 1);
    }

    public static a c() {
        if (p0 == null) {
            synchronized (a.class) {
                if (p0 == null) {
                    p0 = new a();
                }
            }
        }
        return p0;
    }

    public static NveMicroShapeTypeEnum e(String str) {
        return NveMicroShapeTypeEnum.valueOf(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int f(String str) {
        char c;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        str.hashCode();
        switch (str.hashCode()) {
            case -1081519863:
                if (str.equals("makeup")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 3641992:
                if (str.equals("warp")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 452783757:
                if (str.equals("videofx")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 497448394:
                if (str.equals("facemesh")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return 19;
            case 1:
                return 21;
            case 2:
                return 0;
            case 3:
                return 20;
            default:
                return -1;
        }
    }

    public void A(MzTxBean mzTxBean) {
        if (this.c == null) {
            glide.s_.a.f.a aVar = new glide.s_.a.f.a();
            this.c = aVar;
            aVar.d(true);
            glide.s_.a.a.e().t(this.c);
            this.b.t(this.c);
        }
        if (mzTxBean == null) {
            this.c.i(NveMakeupTypeEnum.Eyeshadow);
            this.f422f = null;
            return;
        }
        if (this.f422f != null) {
            this.c.i(NveMakeupTypeEnum.Eyeshadow);
            this.f422f = null;
        }
        String a = glide.s_.a.l.b.a(mzTxBean.getResourcesAss(), mzTxBean.getLicAss(), 19);
        b bVar = new b();
        this.f422f = bVar;
        bVar.h(a);
        glide.s_.a.f.a aVar2 = this.c;
        NveMakeupTypeEnum nveMakeupTypeEnum = NveMakeupTypeEnum.Eyeshadow;
        aVar2.f(nveMakeupTypeEnum, this.f422f);
        glide.s_.a.f.a aVar3 = this.c;
        BeautyConfig beautyConfig = this.n;
        aVar3.j(nveMakeupTypeEnum, beautyConfig.getMzStrength(beautyConfig.getSelYanYingName()));
    }

    public void B() {
        glide.s_.a.f.a aVar = this.c;
        if (aVar != null) {
            NveMakeupTypeEnum nveMakeupTypeEnum = NveMakeupTypeEnum.Eyeshadow;
            BeautyConfig beautyConfig = this.n;
            aVar.j(nveMakeupTypeEnum, beautyConfig.getMzStrength(beautyConfig.getSelYanYingName()));
        }
    }

    public void a() {
        this.b.c();
    }

    public boolean d() {
        return this.m;
    }

    public void g(Context context) {
        this.b.g(context, "assets:/meishe/lic/yc.lic");
        this.b.i(context, NveDetectionModelType.FACE, "assets:/meishe/facemodel/ms_face240_v4.0.1.next.model");
        this.b.i(context, NveDetectionModelType.ADVANCED_BEAUTY, "assets:/meishe/facemodel/advancedbeauty_v1.0.1.dat");
        this.b.i(context, NveDetectionModelType.FACE_COMMON, "assets:/meishe/facemodel/facecommon_v1.0.1.dat");
    }

    public void h() {
        if (glide.w_.a.b.b.l) {
            return;
        }
        if (this.p == null) {
            glide.s_.a.b.a aVar = new glide.s_.a.b.a();
            this.p = aVar;
            aVar.d(true);
            this.b.r(this.p);
            this.p.e("Lut Data File Path", this.t);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.o0 = new LinkedHashMap();
        linkedHashMap.put("assets:/meishe/lut/5B35D8D4-3E55-41D5-A65E-37A846EC5692.7.videofx", "assets:/meishe/lut/5B35D8D4-3E55-41D5-A65E-37A846EC5692.lic");
        linkedHashMap.put("assets:/meishe/lut/B8FEAED8-4512-46F6-A791-1EDCB4211D6B.7.videofx", "assets:/meishe/lut/B8FEAED8-4512-46F6-A791-1EDCB4211D6B.lic");
        linkedHashMap.put("assets:/meishe/lut/7D98116E-61D2-4101-AB64-3098DF88B2C5.7.videofx", "assets:/meishe/lut/7D98116E-61D2-4101-AB64-3098DF88B2C5.lic");
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            String a = glide.s_.a.l.b.a(str, (String) entry.getValue(), f(b(str)));
            if (str.contains("5B35D8D4-3E55-41D5-A65E-37A846EC5692.7.videofx")) {
                this.o0.put("冷白", a);
            }
            if (str.contains("B8FEAED8-4512-46F6-A791-1EDCB4211D6B.7.videofx")) {
                this.o0.put("粉白", a);
            }
            if (str.contains("7D98116E-61D2-4101-AB64-3098DF88B2C5.7.videofx")) {
                this.o0.put("暖白", a);
            }
            glide.w_.a.m.a.b("aaae", "美白uuid:" + a);
        }
        int i = 0;
        if (this.q == null) {
            glide.s_.a.k.a aVar2 = new glide.s_.a.k.a();
            this.q = aVar2;
            aVar2.d(true);
            this.b.v(this.q);
            this.s.clear();
            this.s.put("assets:/meishe/meixing/2AD42CB8-B66D-4E9E-ADD9-84B100567809.1.facemesh", "assets:/meishe/meixing/2AD42CB8-B66D-4E9E-ADD9-84B100567809.lic");
            this.s.put("assets:/meishe/meixing/B85D1520-C60F-4B24-A7B7-6FEB0E737F15.3.facemesh", "assets:/meishe/meixing/B85D1520-C60F-4B24-A7B7-6FEB0E737F15.lic");
            this.s.put("assets:/meishe/meixing/3D3AB6CE-0287-4065-A6F3-FC3F2803536F.4.facemesh", "assets:/meishe/meixing/3D3AB6CE-0287-4065-A6F3-FC3F2803536F.lic");
            this.s.put("assets:/meishe/meixing/A351D77A-740D-4A39-B0EA-393643159D99.4.facemesh", "assets:/meishe/meixing/A351D77A-740D-4A39-B0EA-393643159D99.lic");
            this.s.put("assets:/meishe/meixing/FF2D36C5-6C91-4750-9648-BD119967FE66.3.facemesh", "assets:/meishe/meixing/FF2D36C5-6C91-4750-9648-BD119967FE66.lic");
            this.s.put("assets:/meishe/meixing/71C4CF51-09D7-4CB0-9C24-5DE9375220AE.3.facemesh", "assets:/meishe/meixing/71C4CF51-09D7-4CB0-9C24-5DE9375220AE.lic");
            this.s.put("assets:/meishe/meixing/B0B7A240-48B9-4983-B2C8-690FFA7211EB.2.facemesh", "assets:/meishe/meixing/B0B7A240-48B9-4983-B2C8-690FFA7211EB.lic");
            this.s.put("assets:/meishe/meixing/8D676A5F-73BD-472B-9312-B6E1EF313A4C.3.facemesh", "assets:/meishe/meixing/8D676A5F-73BD-472B-9312-B6E1EF313A4C.lic");
            this.s.put("assets:/meishe/meixing/3632E2FF-8760-4D90-A2B6-FFF09C117F5D.3.facemesh", "assets:/meishe/meixing/3632E2FF-8760-4D90-A2B6-FFF09C117F5D.lic");
            this.s.put("assets:/meishe/meixing/A80CC861-A773-4B8F-9CFA-EE63DB23EEC2.3.facemesh", "assets:/meishe/meixing/A80CC861-A773-4B8F-9CFA-EE63DB23EEC2.lic");
            this.s.put("assets:/meishe/meixing/CD69D158-9023-4042-AEAD-F8E9602FADE9.3.facemesh", "assets:/meishe/meixing/CD69D158-9023-4042-AEAD-F8E9602FADE9.lic");
            this.u.clear();
            this.u.add(NveShapeTypeEnum.FACE_WIDTH);
            this.u.add(NveShapeTypeEnum.FACE_LENGTH);
            this.u.add(NveShapeTypeEnum.FACE_SIZE);
            this.u.add(NveShapeTypeEnum.FORE_HEAD);
            this.u.add(NveShapeTypeEnum.CHIN);
            this.u.add(NveShapeTypeEnum.EYE_SIZE);
            this.u.add(NveShapeTypeEnum.EYE_ANGLE);
            this.u.add(NveShapeTypeEnum.NOSE_WIDTH);
            this.u.add(NveShapeTypeEnum.NOSE_LENGTH);
            this.u.add(NveShapeTypeEnum.MOUTH_SIZE);
            this.u.add(NveShapeTypeEnum.MOUTH_CORNER);
            int i2 = 0;
            for (Map.Entry<String, String> entry2 : this.s.entrySet()) {
                String key = entry2.getKey();
                String a2 = glide.s_.a.l.b.a(key, entry2.getValue(), f(b(key)));
                glide.w_.a.m.a.b("aaae", "美型uuid:" + a2);
                this.q.h(this.u.get(i2), new glide.s_.a.k.b(0.0f, a2));
                i2++;
            }
        }
        if (this.r == null) {
            glide.s_.a.g.a aVar3 = new glide.s_.a.g.a();
            this.r = aVar3;
            this.b.u(aVar3);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("assets:/meishe/wzx/E903C455-8E23-4539-9195-816009AFE06A.3.facemesh", "assets:/meishe/wzx/E903C455-8E23-4539-9195-816009AFE06A.lic");
            linkedHashMap2.put("assets:/meishe/wzx/316E3641-98BA-4E07-958E-9ED7D7F75E97.2.warp", "assets:/meishe/wzx/316E3641-98BA-4E07-958E-9ED7D7F75E97.lic");
            linkedHashMap2.put("assets:/meishe/wzx/C1C83B8B-8086-49AC-8462-209E429C9B7A.3.facemesh", "assets:/meishe/wzx/C1C83B8B-8086-49AC-8462-209E429C9B7A.lic");
            linkedHashMap2.put("assets:/meishe/wzx/E4790833-BB9D-4EFC-86DF-D943BDC48FA4.3.facemesh", "assets:/meishe/wzx/E4790833-BB9D-4EFC-86DF-D943BDC48FA4.lic");
            linkedHashMap2.put("assets:/meishe/wzx/23A40970-CE6F-4684-AF57-F78A0CBB53D1.3.facemesh", "assets:/meishe/wzx/23A40970-CE6F-4684-AF57-F78A0CBB53D1.lic");
            linkedHashMap2.put("assets:/meishe/wzx/44E11F37-A4E5-44B5-8915-CA42B84F9F09.2.facemesh", "assets:/meishe/wzx/44E11F37-A4E5-44B5-8915-CA42B84F9F09.lic");
            linkedHashMap2.put("assets:/meishe/wzx/80329F14-8BDB-48D1-B30B-89A33438C481.4.facemesh", "assets:/meishe/wzx/80329F14-8BDB-48D1-B30B-89A33438C481.lic");
            linkedHashMap2.put("assets:/meishe/wzx/54B2B9B4-5A7A-484C-B602-39A4730115A0.4.facemesh", "assets:/meishe/wzx/54B2B9B4-5A7A-484C-B602-39A4730115A0.lic");
            linkedHashMap2.put("assets:/meishe/wzx/46B1D78F-DF5D-455A-9F97-C01B6405718F.4.facemesh", "assets:/meishe/wzx/46B1D78F-DF5D-455A-9F97-C01B6405718F.lic");
            linkedHashMap2.put("assets:/meishe/wzx/0605A846-200E-443F-B2FF-FE8339C9E571.facemesh", "assets:/meishe/wzx/0605A846-200E-443F-B2FF-FE8339C9E571.lic");
            linkedHashMap2.put("assets:/meishe/wzx/BF71EA3E-E39E-4EFD-A30E-161C3D9E454D.4.facemesh", "assets:/meishe/wzx/BF71EA3E-E39E-4EFD-A30E-161C3D9E454D.lic");
            linkedHashMap2.put("assets:/meishe/wzx/57C0BDDF-E08B-48F0-95FF-7F5171A9E6DF.4.facemesh", "assets:/meishe/wzx/57C0BDDF-E08B-48F0-95FF-7F5171A9E6DF.lic");
            linkedHashMap2.put("assets:/meishe/wzx/37552044-E743-4A60-AC6E-7AADBA1E5B3B.3.facemesh", "assets:/meishe/wzx/37552044-E743-4A60-AC6E-7AADBA1E5B3B.lic");
            linkedHashMap2.put("assets:/meishe/wzx/C2045DCA-D8C5-4C50-B942-69F749E32E93.2.facemesh", "assets:/meishe/wzx/C2045DCA-D8C5-4C50-B942-69F749E32E93.lic");
            linkedHashMap2.put("assets:/meishe/wzx/CC86C182-62D7-4F1D-AE9D-F5E4E99977A5.2.facemesh", "assets:/meishe/wzx/CC86C182-62D7-4F1D-AE9D-F5E4E99977A5.lic");
            linkedHashMap2.put("assets:/meishe/wzx/90C09073-225B-461D-8645-73CE7825BB33.2.facemesh", "assets:/meishe/wzx/90C09073-225B-461D-8645-73CE7825BB33.lic");
            linkedHashMap2.put("assets:/meishe/wzx/F77B5F0E-AF43-45DB-96BB-62419B9CECA8.2", "assets:/meishe/wzx/F77B5F0E-AF43-45DB-96BB-62419B9CECA8.lic");
            ArrayList arrayList = new ArrayList();
            arrayList.add(e(NveMicroShapeTypeEnum.JAW_WIDTH.toString()));
            arrayList.add(e(NveMicroShapeTypeEnum.HEAD_SIZE.toString()));
            arrayList.add(e(NveMicroShapeTypeEnum.CHEEKBONE_WIDTH.toString()));
            arrayList.add(e(NveMicroShapeTypeEnum.TEMPLE_WIDTH.toString()));
            arrayList.add(e(NveMicroShapeTypeEnum.NOSE_BRIDGE_WIDTH.toString()));
            arrayList.add(e(NveMicroShapeTypeEnum.NOSE_HEAD.toString()));
            arrayList.add(e(NveMicroShapeTypeEnum.EYE_DISTANCE.toString()));
            arrayList.add(e(NveMicroShapeTypeEnum.EYE_ANGLE_DEGREE.toString()));
            arrayList.add(e(NveMicroShapeTypeEnum.EYE_HEIGHT.toString()));
            arrayList.add(e(NveMicroShapeTypeEnum.EYE_WIDTH.toString()));
            arrayList.add(e(NveMicroShapeTypeEnum.EYE_ARC.toString()));
            arrayList.add(e(NveMicroShapeTypeEnum.EYE_Y_OFFSET.toString()));
            arrayList.add(e(NveMicroShapeTypeEnum.PHILTRUM.toString()));
            arrayList.add(e(NveMicroShapeTypeEnum.EYEBROW_THICKNESS.toString()));
            arrayList.add(e(NveMicroShapeTypeEnum.EYEBROW_ANGLE.toString()));
            arrayList.add(e(NveMicroShapeTypeEnum.EYEBROW_Y_OFFSET.toString()));
            arrayList.add(e(NveMicroShapeTypeEnum.EYEBROW_X_OFFSET.toString()));
            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                String str2 = (String) entry3.getKey();
                String a3 = glide.s_.a.l.b.a(str2, (String) entry3.getValue(), f(b(str2)));
                glide.w_.a.m.a.b("aaae", "微整形uuid:" + a3);
                this.r.h((NveMicroShapeTypeEnum) arrayList.get(i), new glide.s_.a.g.b(0.0f, a3));
                i++;
            }
        }
    }

    public final void i() {
        this.v = 0.0f;
        this.w = 10.0f;
        this.x = 10.0f;
        this.y = 10.0f;
        this.z = 10.0f;
        this.A = 10.0f;
        this.B = 10.0f;
        this.C = 10.0f;
        this.D = 10.0f;
        this.E = 10.0f;
        this.F = 10.0f;
        this.G = 10.0f;
        this.H = 10.0f;
        this.I = 10.0f;
        this.J = 10.0f;
        this.K = 10.0f;
        this.L = 10.0f;
        this.M = 10.0f;
        this.N = -10.0f;
        this.O = 10.0f;
        this.P = 10.0f;
        this.Q = 10.0f;
        this.R = 10.0f;
        this.S = 10.0f;
        this.T = 10.0f;
        this.U = 10.0f;
        this.V = 10.0f;
        this.W = 10.0f;
        this.X = 10.0f;
        this.Y = 10.0f;
        this.Z = 10.0f;
        this.a0 = 10.0f;
        this.b0 = 10.0f;
        this.c0 = 10.0f;
        this.d0 = 10.0f;
        this.e0 = 10.0f;
        this.f0 = 10.0f;
        this.g0 = 10.0f;
        this.h0 = 10.0f;
        this.i0 = 10.0f;
        this.j0 = 10.0f;
        this.k0 = 10.0f;
        this.l0 = 0;
        this.m0 = 0;
    }

    public void j() {
        this.m = false;
        i();
        this.b.j();
        h();
        glide.w_.a.m.a.b("aaat", "initNveEffectKit");
    }

    public int k(int i, int i2, int i3) {
        if (!this.o) {
            return i;
        }
        boolean z = glide.w_.a.b.b.l;
        if (z) {
            if (!this.k) {
                return i;
            }
        } else if (!this.l) {
            return i;
        }
        if (!z) {
            int i4 = this.l0;
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        if (i4 == 4 && this.z != glide.w_.b.b.a_.c("磨皮4")) {
                            float c = glide.w_.b.b.a_.c("磨皮4");
                            this.z = c;
                            this.p.j(c);
                            glide.w_.a.m.a.b("aaam", "精细磨皮4强度:" + this.z);
                        }
                    } else if (this.y != glide.w_.b.b.a_.c("磨皮3")) {
                        float c2 = glide.w_.b.b.a_.c("磨皮3");
                        this.y = c2;
                        this.p.j(c2);
                        glide.w_.a.m.a.b("aaam", "精细磨皮3强度:" + this.y);
                    }
                } else if (this.x != glide.w_.b.b.a_.c("磨皮2")) {
                    float c3 = glide.w_.b.b.a_.c("磨皮2");
                    this.x = c3;
                    this.p.j(c3);
                    glide.w_.a.m.a.b("aaam", "精细磨皮2强度:" + this.x);
                }
            } else if (this.w != glide.w_.b.b.a_.c("磨皮1")) {
                float c4 = glide.w_.b.b.a_.c("磨皮1");
                this.w = c4;
                this.p.j(c4);
                glide.w_.a.m.a.b("aaam", "精细磨皮1强度:" + this.w);
            }
            int i5 = this.l0;
            int i6 = glide.w_.b.b.a_.V;
            if (i5 != i6) {
                this.l0 = i6;
                if (i6 == 1) {
                    this.p.k(NveBeautyBlurTypeEnum.AdvancedBuffingSkin1);
                    this.p.j(this.w);
                } else if (i6 == 2) {
                    this.p.k(NveBeautyBlurTypeEnum.AdvancedBuffingSkin2);
                    this.p.j(this.x);
                } else if (i6 == 3) {
                    this.p.k(NveBeautyBlurTypeEnum.AdvancedBuffingSkin3);
                    this.p.j(this.y);
                } else if (i6 == 4) {
                    this.p.k(NveBeautyBlurTypeEnum.AdvancedBuffingSkin4);
                    this.p.j(this.z);
                }
            }
            int i7 = this.m0;
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 == 3 && this.C != glide.w_.b.b.a_.c("美白3")) {
                        float c5 = glide.w_.b.b.a_.c("美白3");
                        this.C = c5;
                        glide.s_.a.e.a aVar = this.n0;
                        if (aVar != null) {
                            aVar.h(c5);
                        }
                        glide.w_.a.m.a.b("aaam", "美白3强度:" + this.C);
                    }
                } else if (this.B != glide.w_.b.b.a_.c("美白2")) {
                    float c6 = glide.w_.b.b.a_.c("美白2");
                    this.B = c6;
                    glide.s_.a.e.a aVar2 = this.n0;
                    if (aVar2 != null) {
                        aVar2.h(c6);
                    }
                    glide.w_.a.m.a.b("aaam", "美白2强度:" + this.B);
                }
            } else if (this.A != glide.w_.b.b.a_.c("美白1")) {
                float c7 = glide.w_.b.b.a_.c("美白1");
                this.A = c7;
                glide.s_.a.e.a aVar3 = this.n0;
                if (aVar3 != null) {
                    aVar3.h(c7);
                }
                glide.w_.a.m.a.b("aaam", "美白1强度:" + this.A);
            }
            int i8 = this.m0;
            int i9 = glide.w_.b.b.a_.W;
            if (i8 != i9) {
                this.m0 = i9;
                if (this.n0 != null) {
                    glide.s_.a.a.e().p(this.n0);
                    this.n0 = null;
                }
                int i10 = this.m0;
                if (i10 == 1) {
                    this.n0 = new glide.s_.a.e.a(this.o0.get("粉白"));
                    glide.s_.a.a.e().a(this.n0);
                    this.n0.h(this.A);
                } else if (i10 == 2) {
                    this.n0 = new glide.s_.a.e.a(this.o0.get("冷白"));
                    glide.s_.a.a.e().a(this.n0);
                    this.n0.h(this.B);
                } else if (i10 == 3) {
                    this.n0 = new glide.s_.a.e.a(this.o0.get("暖白"));
                    glide.s_.a.a.e().a(this.n0);
                    this.n0.h(this.C);
                }
            }
            float c8 = glide.w_.b.b.a_.c("红润");
            if (c8 != this.D) {
                this.D = c8;
                this.p.m(c8);
                glide.w_.a.m.a.b("aaam", "红润强度:" + this.D);
            }
            if (this.E != glide.w_.b.b.a_.c("去油光")) {
                float c9 = glide.w_.b.b.a_.c("去油光");
                this.E = c9;
                this.p.l(c9);
            }
            if (this.F != glide.w_.b.b.a_.c("去法令纹")) {
                this.F = glide.w_.b.b.a_.c("去法令纹");
                this.r.g(e(NveMicroShapeTypeEnum.NASOLABIAL_FOLDS.toString()), this.F);
            }
            if (this.G != glide.w_.b.b.a_.c("亮眼")) {
                this.G = glide.w_.b.b.a_.c("亮眼");
                this.r.g(e(NveMicroShapeTypeEnum.BRIGHTEN_EYES.toString()), this.H);
            }
            if (this.H != glide.w_.b.b.a_.c("去黑眼圈")) {
                this.H = glide.w_.b.b.a_.c("去黑眼圈");
                this.r.g(e(NveMicroShapeTypeEnum.DARK_CIRCLES.toString()), this.H);
            }
            if (this.I != glide.w_.b.b.a_.c("美牙")) {
                this.I = glide.w_.b.b.a_.c("美牙");
                this.r.g(e(NveMicroShapeTypeEnum.WHITEN_TEETH.toString()), this.H);
            }
            if (this.J != glide.w_.b.b.a_.c("瘦脸")) {
                float c10 = glide.w_.b.b.a_.c("瘦脸");
                this.J = c10;
                this.q.g(NveShapeTypeEnum.FACE_SIZE, c10);
                glide.w_.a.m.a.b("aaam", "瘦脸强度:" + this.J);
            }
            if (this.K != glide.w_.b.b.a_.c("V脸")) {
                this.K = glide.w_.b.b.a_.c("V脸");
                this.r.g(e(NveMicroShapeTypeEnum.JAW_WIDTH.toString()), this.K);
                glide.w_.a.m.a.b("aaam", "V脸强度:" + this.K);
            }
            if (this.L != glide.w_.b.b.a_.c("窄脸")) {
                float c11 = glide.w_.b.b.a_.c("窄脸");
                this.L = c11;
                this.q.g(NveShapeTypeEnum.FACE_WIDTH, c11);
                glide.w_.a.m.a.b("aaam", "窄脸强度:" + this.L);
            }
            if (this.M != glide.w_.b.b.a_.c("小脸")) {
                float c12 = glide.w_.b.b.a_.c("小脸");
                this.M = c12;
                this.q.g(NveShapeTypeEnum.FACE_LENGTH, c12);
                glide.w_.a.m.a.b("aaam", "小脸强度:" + this.M);
            }
            if (this.N != glide.w_.b.b.a_.c("下巴")) {
                float c13 = glide.w_.b.b.a_.c("下巴");
                this.N = c13;
                this.q.g(NveShapeTypeEnum.CHIN, c13);
                glide.w_.a.m.a.b("aaam", "下巴强度:" + this.N);
            }
            if (this.O != glide.w_.b.b.a_.c("额头")) {
                float c14 = glide.w_.b.b.a_.c("额头");
                this.O = c14;
                this.q.g(NveShapeTypeEnum.FORE_HEAD, c14);
                glide.w_.a.m.a.b("aaam", "额头强度:" + this.O);
            }
            if (this.P != glide.w_.b.b.a_.c("缩头")) {
                this.P = glide.w_.b.b.a_.c("缩头");
                this.r.g(e(NveMicroShapeTypeEnum.HEAD_SIZE.toString()), this.P);
                glide.w_.a.m.a.b("aaam", "缩头强度:" + this.P);
            }
            if (this.Q != glide.w_.b.b.a_.c("颧骨")) {
                this.Q = glide.w_.b.b.a_.c("颧骨");
                this.r.g(e(NveMicroShapeTypeEnum.CHEEKBONE_WIDTH.toString()), this.Q);
                glide.w_.a.m.a.b("aaam", "颧骨强度:" + this.Q);
            }
            if (this.R != glide.w_.b.b.a_.c("太阳穴")) {
                this.R = glide.w_.b.b.a_.c("太阳穴");
                this.r.g(e(NveMicroShapeTypeEnum.TEMPLE_WIDTH.toString()), this.R);
                glide.w_.a.m.a.b("aaam", "太阳穴强度:" + this.R);
            }
            if (this.S != glide.w_.b.b.a_.c("长鼻")) {
                float c15 = glide.w_.b.b.a_.c("长鼻");
                this.S = c15;
                this.q.g(NveShapeTypeEnum.NOSE_LENGTH, c15);
                glide.w_.a.m.a.b("aaam", "长鼻强度:" + this.S);
            }
            if (this.T != glide.w_.b.b.a_.c("瘦鼻")) {
                float c16 = glide.w_.b.b.a_.c("瘦鼻");
                this.T = c16;
                this.q.g(NveShapeTypeEnum.NOSE_WIDTH, c16);
                glide.w_.a.m.a.b("aaam", "瘦鼻强度:" + this.T);
            }
            if (this.U != glide.w_.b.b.a_.c("宽鼻梁")) {
                this.U = glide.w_.b.b.a_.c("宽鼻梁");
                this.r.g(e(NveMicroShapeTypeEnum.NOSE_BRIDGE_WIDTH.toString()), this.U);
                glide.w_.a.m.a.b("aaam", "宽鼻梁强度:" + this.U);
            }
            if (this.V != glide.w_.b.b.a_.c("鼻头")) {
                this.V = glide.w_.b.b.a_.c("鼻头");
                this.r.g(e(NveMicroShapeTypeEnum.NOSE_HEAD.toString()), this.V);
                glide.w_.a.m.a.b("aaam", "鼻头强度:" + this.V);
            }
            if (this.W != glide.w_.b.b.a_.c("大眼")) {
                float c17 = glide.w_.b.b.a_.c("大眼");
                this.W = c17;
                this.q.g(NveShapeTypeEnum.EYE_SIZE, c17);
                glide.w_.a.m.a.b("aaam", "大眼强度:" + this.W);
            }
            if (this.X != glide.w_.b.b.a_.c("开眼角")) {
                float c18 = glide.w_.b.b.a_.c("开眼角");
                this.X = c18;
                this.q.g(NveShapeTypeEnum.EYE_ANGLE, c18);
                glide.w_.a.m.a.b("aaam", "开眼角强度:" + this.X);
            }
            if (this.Y != glide.w_.b.b.a_.c("眼距")) {
                this.Y = glide.w_.b.b.a_.c("眼距");
                this.r.g(e(NveMicroShapeTypeEnum.EYE_DISTANCE.toString()), this.Y);
                glide.w_.a.m.a.b("aaam", "眼距强度:" + this.Y);
            }
            if (this.Z != glide.w_.b.b.a_.c("眼睛角度")) {
                this.Z = glide.w_.b.b.a_.c("眼睛角度");
                this.r.g(e(NveMicroShapeTypeEnum.EYE_ANGLE_DEGREE.toString()), this.Z);
                glide.w_.a.m.a.b("aaam", "眼睛角度强度:" + this.Z);
            }
            if (this.a0 != glide.w_.b.b.a_.c("眼高度")) {
                this.a0 = glide.w_.b.b.a_.c("眼高度");
                this.r.g(e(NveMicroShapeTypeEnum.EYE_HEIGHT.toString()), this.a0);
                glide.w_.a.m.a.b("aaam", "眼高度强度:" + this.a0);
            }
            if (this.b0 != glide.w_.b.b.a_.c("眼宽度")) {
                this.b0 = glide.w_.b.b.a_.c("眼宽度");
                this.r.g(e(NveMicroShapeTypeEnum.EYE_WIDTH.toString()), this.b0);
                glide.w_.a.m.a.b("aaam", "眼宽度强度:" + this.b0);
            }
            if (this.c0 != glide.w_.b.b.a_.c("眼弧度")) {
                this.c0 = glide.w_.b.b.a_.c("眼弧度");
                this.r.g(e(NveMicroShapeTypeEnum.EYE_ARC.toString()), this.c0);
                glide.w_.a.m.a.b("aaam", "眼弧度强度:" + this.c0);
            }
            if (this.d0 != glide.w_.b.b.a_.c("眼上下")) {
                this.d0 = glide.w_.b.b.a_.c("眼上下");
                this.r.g(e(NveMicroShapeTypeEnum.EYE_Y_OFFSET.toString()), this.d0);
                glide.w_.a.m.a.b("aaam", "眼上下强度:" + this.d0);
            }
            if (this.e0 != glide.w_.b.b.a_.c("嘴型")) {
                float c19 = glide.w_.b.b.a_.c("嘴型");
                this.e0 = c19;
                this.q.g(NveShapeTypeEnum.MOUTH_SIZE, c19);
                glide.w_.a.m.a.b("aaam", "嘴型强度:" + this.e0);
            }
            if (this.f0 != glide.w_.b.b.a_.c("缩人中")) {
                this.f0 = glide.w_.b.b.a_.c("缩人中");
                this.r.g(e(NveMicroShapeTypeEnum.PHILTRUM.toString()), this.f0);
                glide.w_.a.m.a.b("aaam", "缩人中强度:" + this.f0);
            }
            if (this.g0 != glide.w_.b.b.a_.c("微笑嘴角")) {
                float c20 = glide.w_.b.b.a_.c("微笑嘴角");
                this.g0 = c20;
                this.q.g(NveShapeTypeEnum.MOUTH_CORNER, c20);
                glide.w_.a.m.a.b("aaam", "微笑嘴角强度:" + this.g0);
            }
            if (this.h0 != glide.w_.b.b.a_.c("眉粗细")) {
                this.h0 = glide.w_.b.b.a_.c("眉粗细");
                this.r.g(e(NveMicroShapeTypeEnum.EYEBROW_THICKNESS.toString()), this.h0);
                glide.w_.a.m.a.b("aaam", "眉粗细强度:" + this.h0);
            }
            if (this.i0 != glide.w_.b.b.a_.c("眉角度")) {
                this.i0 = glide.w_.b.b.a_.c("眉角度");
                this.r.g(e(NveMicroShapeTypeEnum.EYEBROW_ANGLE.toString()), this.i0);
                glide.w_.a.m.a.b("aaam", "眉角度强度:" + this.i0);
            }
            if (this.j0 != glide.w_.b.b.a_.c("眉上下")) {
                this.j0 = glide.w_.b.b.a_.c("眉上下");
                this.r.g(e(NveMicroShapeTypeEnum.EYEBROW_Y_OFFSET.toString()), this.j0);
                glide.w_.a.m.a.b("aaam", "眉上下强度:" + this.j0);
            }
            if (this.k0 != glide.w_.b.b.a_.c("眉间距")) {
                this.k0 = glide.w_.b.b.a_.c("眉间距");
                this.r.g(e(NveMicroShapeTypeEnum.EYEBROW_X_OFFSET.toString()), this.k0);
                glide.w_.a.m.a.b("aaam", "眉间距强度:" + this.k0);
            }
            glide.w_.b.b.b bVar = glide.w_.b.b.a_.b;
            if (bVar != null) {
                if (!TextUtils.equals(this.t, bVar.b())) {
                    String b = bVar.b();
                    this.t = b;
                    this.p.e("Lut Data File Path", b);
                    this.v = glide.w_.b.b.a_.c("滤镜");
                    if (TextUtils.isEmpty(this.t)) {
                        this.v = 0.0f;
                    }
                    this.p.e("Lut Intensity", Float.valueOf(this.v));
                    glide.w_.a.m.a.b("aaam", "滤镜类型:" + this.t);
                    glide.w_.a.m.a.b("aaam", "滤镜强度:" + this.v);
                }
                if (!TextUtils.isEmpty(this.t) && this.v != glide.w_.b.b.a_.c("滤镜")) {
                    float c21 = glide.w_.b.b.a_.c("滤镜");
                    this.v = c21;
                    this.p.e("Lut Intensity", Float.valueOf(c21));
                    glide.w_.a.m.a.b("aaam", "滤镜类型:" + this.t);
                    glide.w_.a.m.a.b("aaam", "滤镜强度:" + this.v);
                }
            }
        }
        if (this.a == null) {
            c cVar = new c();
            this.a = cVar;
            cVar.h(NveFormatType.VIDEO_FRAME_PIXEL_FROMAT_NV21.getType());
            NveRenderConfig nveRenderConfig = new NveRenderConfig();
            nveRenderConfig.f(NveRenderConfig.NveRenderMode.TEXTURE_TEXTURE);
            nveRenderConfig.e(0);
            nveRenderConfig.a();
            this.a.g(nveRenderConfig);
        }
        f fVar = new f();
        fVar.j(i);
        fVar.l(NveTextureType.NV_COMMON_TEXTURE);
        fVar.k(NveTextureLayout.UP_SIDE_DOWN);
        fVar.i(new e(i2, i3));
        fVar.h(false);
        this.a.i(fVar);
        d q = this.b.q(this.a);
        int i11 = -1;
        if (q != null && q.b().getCode() == NveRenderError.NO_ERROR.getCode()) {
            i11 = q.c().c();
        }
        if (q != null) {
            this.b.l(q);
        }
        return i11;
    }

    public synchronized void l() {
        if (!this.m) {
            glide.w_.a.m.a.f("aaam", "releaseMeiYan2:");
            this.m = true;
            this.o = false;
            glide.s_.a.f.a aVar = this.c;
            if (aVar != null) {
                aVar.c();
                this.c = null;
            }
            glide.s_.a.h.a aVar2 = this.j;
            if (aVar2 != null) {
                aVar2.c();
                this.j = null;
            }
            glide.s_.a.a aVar3 = this.b;
            if (aVar3 != null) {
                aVar3.b();
            }
            glide.s_.a.b.a aVar4 = this.p;
            if (aVar4 != null) {
                aVar4.c();
                this.p = null;
            }
            glide.s_.a.k.a aVar5 = this.q;
            if (aVar5 != null) {
                aVar5.c();
                this.q = null;
            }
            glide.s_.a.g.a aVar6 = this.r;
            if (aVar6 != null) {
                aVar6.c();
                this.r = null;
            }
            glide.s_.a.e.a aVar7 = this.n0;
            if (aVar7 != null) {
                aVar7.c();
                this.n0 = null;
            }
        }
        i();
    }

    public void m(MzTxBean mzTxBean) {
        if (this.j == null) {
            glide.s_.a.h.a aVar = new glide.s_.a.h.a();
            this.j = aVar;
            aVar.d(true);
            this.b.s(this.j);
        }
        if (mzTxBean == null) {
            this.j.g("");
            return;
        }
        glide.w_.a.m.a.b("aaat", "setAvt");
        this.j.g(glide.s_.a.l.b.a(mzTxBean.getResourcesAss(), mzTxBean.getLicAss(), 6));
    }

    public void n(BeautyConfig beautyConfig, boolean z) {
        if (z) {
            beautyConfig = new BeautyConfig();
        }
        this.n = beautyConfig;
        this.k = beautyConfig.isOpenTx();
        this.l = beautyConfig.isOpenBeauty();
        MzTxMode mzTxMode = new MzTxMode();
        glide.w_.a.m.a.b("aaat", "美颜 设置美妆");
        if (!TextUtils.isEmpty(beautyConfig.getSelMeiMaoName())) {
            MzTxBean mzTxBean = mzTxMode.getMzTxBean(mzTxMode.getMeiMaoList(), beautyConfig.getSelMeiMaoName());
            if (!TextUtils.isEmpty(mzTxBean.getLicAss())) {
                c().s(mzTxBean);
            }
        }
        if (!TextUtils.isEmpty(beautyConfig.getSelJieMaoName())) {
            MzTxBean mzTxBean2 = mzTxMode.getMzTxBean(mzTxMode.getJieMaoList(), beautyConfig.getSelJieMaoName());
            if (!TextUtils.isEmpty(mzTxBean2.getLicAss())) {
                c().o(mzTxBean2);
            }
        }
        if (!TextUtils.isEmpty(beautyConfig.getSelYanYingName())) {
            MzTxBean mzTxBean3 = mzTxMode.getMzTxBean(mzTxMode.getYanYingList(), beautyConfig.getSelYanYingName());
            if (!TextUtils.isEmpty(mzTxBean3.getLicAss())) {
                c().A(mzTxBean3);
            }
        }
        if (!TextUtils.isEmpty(beautyConfig.getSelYanXianName())) {
            MzTxBean mzTxBean4 = mzTxMode.getMzTxBean(mzTxMode.getYanXianList(), beautyConfig.getSelYanXianName());
            if (!TextUtils.isEmpty(mzTxBean4.getLicAss())) {
                c().y(mzTxBean4);
            }
        }
        if (!TextUtils.isEmpty(beautyConfig.getSelSaiHongName())) {
            MzTxBean mzTxBean5 = mzTxMode.getMzTxBean(mzTxMode.getSaiHongList(), beautyConfig.getSelSaiHongName());
            if (!TextUtils.isEmpty(mzTxBean5.getLicAss())) {
                c().w(mzTxBean5);
            }
        }
        if (!TextUtils.isEmpty(beautyConfig.getSelKouHongName())) {
            MzTxBean mzTxBean6 = mzTxMode.getMzTxBean(mzTxMode.getKouHongList(), beautyConfig.getSelKouHongName());
            if (!TextUtils.isEmpty(mzTxBean6.getLicAss())) {
                c().q(mzTxBean6);
            }
        }
        if (!TextUtils.isEmpty(beautyConfig.getSelTxName())) {
            MzTxBean mzTxBean7 = mzTxMode.getMzTxBean(mzTxMode.getTxList(), beautyConfig.getSelTxName());
            if (!TextUtils.isEmpty(mzTxBean7.getLicAss())) {
                StringBuilder sb = new StringBuilder();
                sb.append(CommonApp.e().getExternalFilesDir("ms").getAbsolutePath());
                String str = File.separator;
                sb.append(str);
                sb.append("avt");
                String sb2 = sb.toString();
                String[] split = mzTxBean7.getDownUrl().split("/");
                String str2 = sb2 + str + split[split.length - 1];
                if (glide.w_.a.m.e.r(str2)) {
                    mzTxBean7.setResourcesAss(str2);
                    m(mzTxBean7);
                    q.a.a.c.c().l(new SelAvtEvent(mzTxBean7.getName()));
                }
            }
        }
        glide.w_.b.b.a_.V = beautyConfig.getSelMeiFuType();
        glide.w_.b.b.a_.W = beautyConfig.getSelMeiBaiType();
        for (Map.Entry entry : beautyConfig.getFaceMsSkinParams().entrySet()) {
            glide.w_.b.b.a_.h((String) entry.getKey(), ((Float) entry.getValue()).floatValue());
        }
        for (Map.Entry entry2 : beautyConfig.getFaceMsShapeParams().entrySet()) {
            glide.w_.b.b.a_.h((String) entry2.getKey(), ((Float) entry2.getValue()).floatValue());
        }
        int selMsFilterPosition = beautyConfig.getSelMsFilterPosition();
        ArrayList<glide.w_.b.b.b> filtersByFilterType = MsFilterEnum.getFiltersByFilterType();
        if (filtersByFilterType.size() - 1 < selMsFilterPosition) {
            selMsFilterPosition = 0;
        }
        glide.w_.b.b.b bVar = filtersByFilterType.get(selMsFilterPosition);
        glide.w_.b.b.a_.g(bVar);
        Float f2 = (Float) beautyConfig.getMsFilterLevel().get(bVar.c());
        if (f2 == null) {
            f2 = Float.valueOf(0.4f);
        }
        glide.w_.b.b.a_.h("滤镜", f2.floatValue());
        this.o = true;
    }

    public void o(MzTxBean mzTxBean) {
        if (this.c == null) {
            glide.s_.a.f.a aVar = new glide.s_.a.f.a();
            this.c = aVar;
            aVar.d(true);
            glide.s_.a.a.e().t(this.c);
            this.b.t(this.c);
        }
        if (mzTxBean == null) {
            this.c.i(NveMakeupTypeEnum.Eyelash);
            this.e = null;
            return;
        }
        if (this.e != null) {
            this.c.i(NveMakeupTypeEnum.Eyelash);
            this.e = null;
        }
        String a = glide.s_.a.l.b.a(mzTxBean.getResourcesAss(), mzTxBean.getLicAss(), 19);
        b bVar = new b();
        this.e = bVar;
        bVar.h(a);
        glide.s_.a.f.a aVar2 = this.c;
        NveMakeupTypeEnum nveMakeupTypeEnum = NveMakeupTypeEnum.Eyelash;
        aVar2.f(nveMakeupTypeEnum, this.e);
        glide.s_.a.f.a aVar3 = this.c;
        BeautyConfig beautyConfig = this.n;
        aVar3.j(nveMakeupTypeEnum, beautyConfig.getMzStrength(beautyConfig.getSelJieMaoName()));
    }

    public void p() {
        glide.s_.a.f.a aVar = this.c;
        if (aVar != null) {
            NveMakeupTypeEnum nveMakeupTypeEnum = NveMakeupTypeEnum.Eyelash;
            BeautyConfig beautyConfig = this.n;
            aVar.j(nveMakeupTypeEnum, beautyConfig.getMzStrength(beautyConfig.getSelJieMaoName()));
        }
    }

    public void q(MzTxBean mzTxBean) {
        if (this.c == null) {
            glide.s_.a.f.a aVar = new glide.s_.a.f.a();
            this.c = aVar;
            aVar.d(true);
            glide.s_.a.a.e().t(this.c);
            this.b.t(this.c);
        }
        if (mzTxBean == null) {
            this.c.i(NveMakeupTypeEnum.Lip);
            this.i = null;
            return;
        }
        if (this.i != null) {
            this.c.i(NveMakeupTypeEnum.Lip);
            this.i = null;
        }
        String a = glide.s_.a.l.b.a(mzTxBean.getResourcesAss(), mzTxBean.getLicAss(), 19);
        b bVar = new b();
        this.i = bVar;
        bVar.h(a);
        glide.s_.a.f.a aVar2 = this.c;
        NveMakeupTypeEnum nveMakeupTypeEnum = NveMakeupTypeEnum.Lip;
        aVar2.f(nveMakeupTypeEnum, this.i);
        glide.s_.a.f.a aVar3 = this.c;
        BeautyConfig beautyConfig = this.n;
        aVar3.j(nveMakeupTypeEnum, beautyConfig.getMzStrength(beautyConfig.getSelKouHongName()));
    }

    public void r() {
        glide.s_.a.f.a aVar = this.c;
        if (aVar != null) {
            NveMakeupTypeEnum nveMakeupTypeEnum = NveMakeupTypeEnum.Lip;
            BeautyConfig beautyConfig = this.n;
            aVar.j(nveMakeupTypeEnum, beautyConfig.getMzStrength(beautyConfig.getSelKouHongName()));
        }
    }

    public void s(MzTxBean mzTxBean) {
        if (this.c == null) {
            glide.s_.a.f.a aVar = new glide.s_.a.f.a();
            this.c = aVar;
            aVar.d(true);
            glide.s_.a.a.e().t(this.c);
            this.b.t(this.c);
        }
        if (mzTxBean == null) {
            this.c.i(NveMakeupTypeEnum.Eyebrow);
            this.d = null;
            return;
        }
        if (this.d != null) {
            this.c.i(NveMakeupTypeEnum.Eyebrow);
            this.d = null;
        }
        String a = glide.s_.a.l.b.a(mzTxBean.getResourcesAss(), mzTxBean.getLicAss(), 19);
        b bVar = new b();
        this.d = bVar;
        bVar.h(a);
        glide.s_.a.f.a aVar2 = this.c;
        NveMakeupTypeEnum nveMakeupTypeEnum = NveMakeupTypeEnum.Eyebrow;
        aVar2.f(nveMakeupTypeEnum, this.d);
        glide.s_.a.f.a aVar3 = this.c;
        BeautyConfig beautyConfig = this.n;
        aVar3.j(nveMakeupTypeEnum, beautyConfig.getMzStrength(beautyConfig.getSelMeiMaoName()));
    }

    public void t() {
        glide.s_.a.f.a aVar = this.c;
        if (aVar != null) {
            NveMakeupTypeEnum nveMakeupTypeEnum = NveMakeupTypeEnum.Eyebrow;
            BeautyConfig beautyConfig = this.n;
            aVar.j(nveMakeupTypeEnum, beautyConfig.getMzStrength(beautyConfig.getSelMeiMaoName()));
        }
    }

    public void u(boolean z) {
        this.l = z;
    }

    public void v(boolean z) {
        glide.w_.a.m.a.b("aaat", "openTx:" + z);
        this.k = z;
    }

    public void w(MzTxBean mzTxBean) {
        if (this.c == null) {
            glide.s_.a.f.a aVar = new glide.s_.a.f.a();
            this.c = aVar;
            aVar.d(true);
            glide.s_.a.a.e().t(this.c);
            this.b.t(this.c);
        }
        if (mzTxBean == null) {
            this.c.i(NveMakeupTypeEnum.Blusher);
            this.h = null;
            return;
        }
        if (this.h != null) {
            this.c.i(NveMakeupTypeEnum.Blusher);
            this.h = null;
        }
        String a = glide.s_.a.l.b.a(mzTxBean.getResourcesAss(), mzTxBean.getLicAss(), 19);
        b bVar = new b();
        this.h = bVar;
        bVar.h(a);
        glide.s_.a.f.a aVar2 = this.c;
        NveMakeupTypeEnum nveMakeupTypeEnum = NveMakeupTypeEnum.Blusher;
        aVar2.f(nveMakeupTypeEnum, this.h);
        glide.s_.a.f.a aVar3 = this.c;
        BeautyConfig beautyConfig = this.n;
        aVar3.j(nveMakeupTypeEnum, beautyConfig.getMzStrength(beautyConfig.getSelSaiHongName()));
    }

    public void x() {
        glide.s_.a.f.a aVar = this.c;
        if (aVar != null) {
            NveMakeupTypeEnum nveMakeupTypeEnum = NveMakeupTypeEnum.Blusher;
            BeautyConfig beautyConfig = this.n;
            aVar.j(nveMakeupTypeEnum, beautyConfig.getMzStrength(beautyConfig.getSelSaiHongName()));
        }
    }

    public void y(MzTxBean mzTxBean) {
        if (this.c == null) {
            glide.s_.a.f.a aVar = new glide.s_.a.f.a();
            this.c = aVar;
            aVar.d(true);
            glide.s_.a.a.e().t(this.c);
            this.b.t(this.c);
        }
        if (mzTxBean == null) {
            this.c.i(NveMakeupTypeEnum.Eyeliner);
            this.g = null;
            return;
        }
        if (this.g != null) {
            this.c.i(NveMakeupTypeEnum.Eyeliner);
            this.g = null;
        }
        String a = glide.s_.a.l.b.a(mzTxBean.getResourcesAss(), mzTxBean.getLicAss(), 19);
        b bVar = new b();
        this.g = bVar;
        bVar.h(a);
        glide.s_.a.f.a aVar2 = this.c;
        NveMakeupTypeEnum nveMakeupTypeEnum = NveMakeupTypeEnum.Eyeliner;
        aVar2.f(nveMakeupTypeEnum, this.g);
        glide.s_.a.f.a aVar3 = this.c;
        BeautyConfig beautyConfig = this.n;
        aVar3.j(nveMakeupTypeEnum, beautyConfig.getMzStrength(beautyConfig.getSelYanXianName()));
    }

    public void z() {
        glide.s_.a.f.a aVar = this.c;
        if (aVar != null) {
            NveMakeupTypeEnum nveMakeupTypeEnum = NveMakeupTypeEnum.Eyeliner;
            BeautyConfig beautyConfig = this.n;
            aVar.j(nveMakeupTypeEnum, beautyConfig.getMzStrength(beautyConfig.getSelYanXianName()));
        }
    }
}
