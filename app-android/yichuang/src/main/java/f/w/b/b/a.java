package f.w.b.b;

import com.example.faceunitytest.R;
import com.six.meishelibrary.entity.MsFilterEnum;
import java.util.HashMap;
import java.util.Map;

/* compiled from: MsBeautyParameterModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class a {
    public static float A = 0.0f;
    public static float B = 0.0f;
    public static float C = 0.0f;
    public static float D = 0.0f;
    public static float E = 0.0f;
    public static float F = 0.0f;
    public static float G = 0.0f;
    public static float H = 0.0f;
    public static float I = 0.0f;
    public static float J = 0.0f;
    public static float K = 0.0f;
    public static float L = 0.0f;
    public static float M = 0.0f;
    public static float N = 0.0f;
    public static float O = 0.0f;
    public static float P = 0.0f;
    public static float Q = 0.0f;
    public static float R = 0.0f;
    public static float S = 0.0f;
    public static float T = 0.0f;
    public static float U = 0.0f;
    public static int V = 0;
    public static int W = 0;
    public static float a = 0.4f;
    public static b b = MsFilterEnum.origin.create();
    public static final Map<String, Float> c;
    public static float d;
    public static float e;

    /* renamed from: f, reason: collision with root package name */
    public static float f423f;
    public static float g;
    public static float h;
    public static float i;
    public static float j;
    public static float k;
    public static float l;
    public static float m;
    public static float n;
    public static float o;
    public static float p;
    public static float q;
    public static float r;
    public static final Map<String, Float> s;
    public static float t;
    public static float u;
    public static float v;
    public static float w;
    public static float x;
    public static float y;
    public static float z;

    static {
        HashMap hashMap = new HashMap(16);
        c = hashMap;
        d = 0.8f;
        e = 0.8f;
        f423f = 0.8f;
        g = 0.8f;
        h = 0.8f;
        i = 0.8f;
        j = 0.8f;
        k = 0.5f;
        l = 0.4f;
        m = 0.4f;
        n = 0.4f;
        o = 0.4f;
        p = 0.4f;
        q = 0.4f;
        r = 0.4f;
        HashMap hashMap2 = new HashMap();
        s = hashMap2;
        t = 0.4f;
        u = 1.0f;
        v = 0.6f;
        w = 0.3f;
        x = -0.4f;
        y = 0.0f;
        z = 0.0f;
        A = 0.5f;
        B = 0.0f;
        C = 0.0f;
        D = 0.0f;
        E = 0.0f;
        F = 0.0f;
        G = 0.0f;
        H = 0.0f;
        I = 0.0f;
        J = 0.0f;
        K = 0.0f;
        L = 0.0f;
        M = 0.0f;
        N = 0.0f;
        O = 0.0f;
        P = 0.0f;
        Q = 0.0f;
        R = 0.0f;
        S = 0.0f;
        T = 0.0f;
        U = 0.0f;
        V = 1;
        W = 2;
        hashMap.put("磨皮1", Float.valueOf(d));
        hashMap.put("磨皮2", Float.valueOf(e));
        hashMap.put("磨皮3", Float.valueOf(f423f));
        hashMap.put("磨皮4", Float.valueOf(g));
        hashMap.put("美白1", Float.valueOf(h));
        hashMap.put("美白2", Float.valueOf(i));
        hashMap.put("美白3", Float.valueOf(j));
        hashMap.put("红润", Float.valueOf(k));
        hashMap.put("去油光", Float.valueOf(l));
        hashMap.put("去法令纹", Float.valueOf(m));
        hashMap.put("锐化", Float.valueOf(n));
        hashMap.put("亮眼", Float.valueOf(o));
        hashMap.put("去黑眼圈", Float.valueOf(p));
        hashMap.put("美牙", Float.valueOf(q));
        hashMap.put("清晰度", Float.valueOf(r));
        hashMap2.put("瘦脸", Float.valueOf(t));
        hashMap2.put("V脸", Float.valueOf(u));
        hashMap2.put("窄脸", Float.valueOf(v));
        hashMap2.put("小脸", Float.valueOf(w));
        hashMap2.put("下巴", Float.valueOf(x));
        hashMap2.put("额头", Float.valueOf(y));
        hashMap2.put("缩头", Float.valueOf(z));
        hashMap2.put("颧骨", Float.valueOf(A));
        hashMap2.put("太阳穴", Float.valueOf(B));
        hashMap2.put("长鼻", Float.valueOf(C));
        hashMap2.put("瘦鼻", Float.valueOf(D));
        hashMap2.put("宽鼻梁", Float.valueOf(E));
        hashMap2.put("鼻头", Float.valueOf(F));
        hashMap2.put("大眼", Float.valueOf(G));
        hashMap2.put("开眼角", Float.valueOf(H));
        hashMap2.put("眼距", Float.valueOf(I));
        hashMap2.put("眼睛角度", Float.valueOf(J));
        hashMap2.put("眼高度", Float.valueOf(K));
        hashMap2.put("眼宽度", Float.valueOf(L));
        hashMap2.put("眼弧度", Float.valueOf(M));
        hashMap2.put("眼上下", Float.valueOf(N));
        hashMap2.put("嘴型", Float.valueOf(O));
        hashMap2.put("缩人中", Float.valueOf(P));
        hashMap2.put("微笑嘴角", Float.valueOf(Q));
        hashMap2.put("眉粗细", Float.valueOf(R));
        hashMap2.put("眉角度", Float.valueOf(S));
        hashMap2.put("眉上下", Float.valueOf(T));
        hashMap2.put("眉间距", Float.valueOf(U));
    }

    public static boolean a() {
        float f2 = t;
        Map<String, Float> map = s;
        return (Float.compare(f2, map.get(d(R.id.beauty_box_cheek_thinning)).floatValue()) == 0 && Float.compare(u, map.get(d(R.id.beauty_box_cheek_v)).floatValue()) == 0 && Float.compare(v, map.get(d(R.id.beauty_box_cheek_narrow)).floatValue()) == 0 && Float.compare(w, map.get(d(R.id.beauty_box_cheek_small)).floatValue()) == 0 && Float.compare(x, map.get(d(R.id.beauty_box_intensity_chin)).floatValue()) == 0 && Float.compare(y, map.get(d(R.id.beauty_box_intensity_forehead)).floatValue()) == 0 && Float.compare(z, map.get(d(R.id.beauty_box_suo_tou)).floatValue()) == 0 && Float.compare(A, map.get(d(R.id.beauty_box_quan_gu)).floatValue()) == 0 && Float.compare(B, map.get(d(R.id.beauty_box_tai_yang_xue)).floatValue()) == 0 && Float.compare(C, map.get(d(R.id.beauty_box_long_nose)).floatValue()) == 0 && Float.compare(D, map.get(d(R.id.beauty_box_intensity_nose)).floatValue()) == 0 && Float.compare(E, map.get(d(R.id.beauty_box_kuan_bi_liang)).floatValue()) == 0 && Float.compare(F, map.get(d(R.id.beauty_box_bi_tou)).floatValue()) == 0 && Float.compare(G, map.get(d(R.id.beauty_box_eye_enlarge)).floatValue()) == 0 && Float.compare(H, map.get(d(R.id.beauty_box_canthus)).floatValue()) == 0 && Float.compare(I, map.get(d(R.id.beauty_box_eye_space)).floatValue()) == 0 && Float.compare(J, map.get(d(R.id.beauty_box_eye_rotate)).floatValue()) == 0 && Float.compare(K, map.get(d(R.id.beauty_box_yan_gao_du)).floatValue()) == 0 && Float.compare(L, map.get(d(R.id.beauty_box_yan_kuan_du)).floatValue()) == 0 && Float.compare(M, map.get(d(R.id.beauty_box_yan_hu_du)).floatValue()) == 0 && Float.compare(N, map.get(d(R.id.beauty_box_yan_shang_xia)).floatValue()) == 0 && Float.compare(O, map.get(d(R.id.beauty_box_intensity_mouth)).floatValue()) == 0 && Float.compare(P, map.get(d(R.id.beauty_box_philtrum)).floatValue()) == 0 && Float.compare(Q, map.get(d(R.id.beauty_box_smile)).floatValue()) == 0 && Float.compare(R, map.get(d(R.id.beauty_box_mei_cu_xi)).floatValue()) == 0 && Float.compare(S, map.get(d(R.id.beauty_box_mei_jiao_du)).floatValue()) == 0 && Float.compare(T, map.get(d(R.id.beauty_box_mei_shang_xia)).floatValue()) == 0 && Float.compare(U, map.get(d(R.id.beauty_box_mei_jian_ju)).floatValue()) == 0) ? false : true;
    }

    public static boolean b() {
        if (V != 1 || W != 2) {
            return true;
        }
        float f2 = d;
        Map<String, Float> map = c;
        return (Float.compare(f2, map.get(d(R.id.beauty_box_blur_level1)).floatValue()) == 0 && Float.compare(e, map.get(d(R.id.beauty_box_blur_level2)).floatValue()) == 0 && Float.compare(f423f, map.get(d(R.id.beauty_box_blur_level3)).floatValue()) == 0 && Float.compare(g, map.get(d(R.id.beauty_box_blur_level4)).floatValue()) == 0 && Float.compare(h, map.get(d(R.id.beauty_box_color_level1)).floatValue()) == 0 && Float.compare(i, map.get(d(R.id.beauty_box_color_level2)).floatValue()) == 0 && Float.compare(j, map.get(d(R.id.beauty_box_color_level3)).floatValue()) == 0 && Float.compare(k, map.get(d(R.id.beauty_box_red_level)).floatValue()) == 0 && Float.compare(l, map.get(d(R.id.beauty_box_qu_you_guang)).floatValue()) == 0 && Float.compare(m, map.get(d(R.id.beauty_box_nasolabial)).floatValue()) == 0 && Float.compare(n, map.get(d(R.id.beauty_box_sharpen)).floatValue()) == 0 && Float.compare(o, map.get(d(R.id.beauty_box_eye_bright)).floatValue()) == 0 && Float.compare(p, map.get(d(R.id.beauty_box_pouch)).floatValue()) == 0 && Float.compare(q, map.get(d(R.id.beauty_box_tooth_whiten)).floatValue()) == 0 && Float.compare(r, map.get(d(R.id.beauty_box_qing_xi_du)).floatValue()) == 0) ? false : true;
    }

    public static float c(String str) {
        if ("瘦脸，V脸，窄脸，小脸，下巴，额头，缩头，颧骨，太阳穴，长鼻，瘦鼻，宽鼻梁，鼻头，大眼，开眼角，眼距，眼睛角度，眼高度，眼宽度，眼弧度，眼上下，嘴型，缩人中，微笑嘴角，眉粗细，眉角度，眉上下，眉间距".contains(str) && !f.w.a.b.b.x() && !f.w.a.b.b.f416f) {
            return 0.0f;
        }
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 35746:
                if (str.equals("V脸")) {
                    c2 = 0;
                    break;
                }
                break;
            case 643401:
                if (str.equals("下巴")) {
                    c2 = 1;
                    break;
                }
                break;
            case 654926:
                if (str.equals("亮眼")) {
                    c2 = 2;
                    break;
                }
                break;
            case 706519:
                if (str.equals("嘴型")) {
                    c2 = 3;
                    break;
                }
                break;
            case 738037:
                if (str.equals("大眼")) {
                    c2 = 4;
                    break;
                }
                break;
            case 763657:
                if (str.equals("小脸")) {
                    c2 = 5;
                    break;
                }
                break;
            case 918264:
                if (str.equals("滤镜")) {
                    c2 = 6;
                    break;
                }
                break;
            case 970706:
                if (str.equals("瘦脸")) {
                    c2 = 7;
                    break;
                }
                break;
            case 978389:
                if (str.equals("瘦鼻")) {
                    c2 = '\b';
                    break;
                }
                break;
            case 982561:
                if (str.equals("眼距")) {
                    c2 = '\t';
                    break;
                }
                break;
            case 1005364:
                if (str.equals("窄脸")) {
                    c2 = '\n';
                    break;
                }
                break;
            case 1031979:
                if (str.equals("缩头")) {
                    c2 = 11;
                    break;
                }
                break;
            case 1033028:
                if (str.equals("红润")) {
                    c2 = '\f';
                    break;
                }
                break;
            case 1041547:
                if (str.equals("美牙")) {
                    c2 = '\r';
                    break;
                }
                break;
            case 1204230:
                if (str.equals("锐化")) {
                    c2 = 14;
                    break;
                }
                break;
            case 1227164:
                if (str.equals("长鼻")) {
                    c2 = 15;
                    break;
                }
                break;
            case 1233975:
                if (str.equals("额头")) {
                    c2 = 16;
                    break;
                }
                break;
            case 1251041:
                if (str.equals("颧骨")) {
                    c2 = 17;
                    break;
                }
                break;
            case 1286489:
                if (str.equals("鼻头")) {
                    c2 = 18;
                    break;
                }
                break;
            case 21482667:
                if (str.equals("去油光")) {
                    c2 = 19;
                    break;
                }
                break;
            case 23159115:
                if (str.equals("太阳穴")) {
                    c2 = 20;
                    break;
                }
                break;
            case 23859491:
                if (str.equals("宽鼻梁")) {
                    c2 = 21;
                    break;
                }
                break;
            case 24353046:
                if (str.equals("开眼角")) {
                    c2 = 22;
                    break;
                }
                break;
            case 27903739:
                if (str.equals("清晰度")) {
                    c2 = 23;
                    break;
                }
                break;
            case 29923850:
                if (str.equals("眉上下")) {
                    c2 = 24;
                    break;
                }
                break;
            case 29972861:
                if (str.equals("眼上下")) {
                    c2 = 25;
                    break;
                }
                break;
            case 30085829:
                if (str.equals("眼宽度")) {
                    c2 = 26;
                    break;
                }
                break;
            case 30112923:
                if (str.equals("眼弧度")) {
                    c2 = 27;
                    break;
                }
                break;
            case 30305752:
                if (str.equals("眉粗细")) {
                    c2 = 28;
                    break;
                }
                break;
            case 30402525:
                if (str.equals("眉角度")) {
                    c2 = 29;
                    break;
                }
                break;
            case 30510898:
                if (str.equals("眉间距")) {
                    c2 = 30;
                    break;
                }
                break;
            case 30586634:
                if (str.equals("眼高度")) {
                    c2 = 31;
                    break;
                }
                break;
            case 30686763:
                if (str.equals("磨皮1")) {
                    c2 = ' ';
                    break;
                }
                break;
            case 30686764:
                if (str.equals("磨皮2")) {
                    c2 = '!';
                    break;
                }
                break;
            case 30686765:
                if (str.equals("磨皮3")) {
                    c2 = '\"';
                    break;
                }
                break;
            case 30686766:
                if (str.equals("磨皮4")) {
                    c2 = '#';
                    break;
                }
                break;
            case 31928220:
                if (str.equals("缩人中")) {
                    c2 = '$';
                    break;
                }
                break;
            case 32320866:
                if (str.equals("美白1")) {
                    c2 = '%';
                    break;
                }
                break;
            case 32320867:
                if (str.equals("美白2")) {
                    c2 = '&';
                    break;
                }
                break;
            case 32320868:
                if (str.equals("美白3")) {
                    c2 = '\'';
                    break;
                }
                break;
            case 666003023:
                if (str.equals("去法令纹")) {
                    c2 = '(';
                    break;
                }
                break;
            case 678609986:
                if (str.equals("去黑眼圈")) {
                    c2 = ')';
                    break;
                }
                break;
            case 760696449:
                if (str.equals("微笑嘴角")) {
                    c2 = '*';
                    break;
                }
                break;
            case 939821811:
                if (str.equals("眼睛角度")) {
                    c2 = '+';
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return u;
            case 1:
                return x;
            case 2:
                return o;
            case 3:
                return O;
            case 4:
                return G;
            case 5:
                return w;
            case 6:
                return a;
            case 7:
                return t;
            case '\b':
                return D;
            case '\t':
                return I;
            case '\n':
                return v;
            case 11:
                return z;
            case '\f':
                return k;
            case '\r':
                return q;
            case 14:
                return n;
            case 15:
                return C;
            case 16:
                return y;
            case 17:
                return A;
            case 18:
                return F;
            case 19:
                return l;
            case 20:
                return B;
            case 21:
                return E;
            case 22:
                return H;
            case 23:
                return r;
            case 24:
                return T;
            case 25:
                return N;
            case 26:
                return L;
            case 27:
                return M;
            case 28:
                return R;
            case 29:
                return S;
            case 30:
                return U;
            case 31:
                return K;
            case ' ':
                return d;
            case '!':
                return e;
            case '\"':
                return f423f;
            case '#':
                return g;
            case '$':
                return P;
            case '%':
                return h;
            case '&':
                return i;
            case '\'':
                return j;
            case '(':
                return m;
            case ')':
                return p;
            case '*':
                return Q;
            case '+':
                return J;
            default:
                return 0.0f;
        }
    }

    public static String d(int i2) {
        return i2 == R.id.beauty_box_blur_level ? "精细磨皮" : i2 == R.id.beauty_box_blur_level1 ? "磨皮1" : i2 == R.id.beauty_box_blur_level2 ? "磨皮2" : i2 == R.id.beauty_box_blur_level3 ? "磨皮3" : i2 == R.id.beauty_box_blur_level4 ? "磨皮4" : i2 == R.id.beauty_box_color_level ? "美白" : i2 == R.id.beauty_box_color_level1 ? "美白1" : i2 == R.id.beauty_box_color_level2 ? "美白2" : i2 == R.id.beauty_box_color_level3 ? "美白3" : i2 == R.id.beauty_box_red_level ? "红润" : i2 == R.id.beauty_box_qu_you_guang ? "去油光" : i2 == R.id.beauty_box_nasolabial ? "去法令纹" : i2 == R.id.beauty_box_sharpen ? "锐化" : i2 == R.id.beauty_box_eye_bright ? "亮眼" : i2 == R.id.beauty_box_pouch ? "去黑眼圈" : i2 == R.id.beauty_box_tooth_whiten ? "美牙" : i2 == R.id.beauty_box_qing_xi_du ? "清晰度" : i2 == R.id.beauty_box_cheek_thinning ? "瘦脸" : i2 == R.id.beauty_box_cheek_v ? "V脸" : i2 == R.id.beauty_box_cheek_narrow ? "窄脸" : i2 == R.id.beauty_box_cheek_small ? "小脸" : i2 == R.id.beauty_box_intensity_chin ? "下巴" : i2 == R.id.beauty_box_intensity_forehead ? "额头" : i2 == R.id.beauty_box_suo_tou ? "缩头" : i2 == R.id.beauty_box_quan_gu ? "颧骨" : i2 == R.id.beauty_box_tai_yang_xue ? "太阳穴" : i2 == R.id.beauty_box_long_nose ? "长鼻" : i2 == R.id.beauty_box_intensity_nose ? "瘦鼻" : i2 == R.id.beauty_box_kuan_bi_liang ? "宽鼻梁" : i2 == R.id.beauty_box_bi_tou ? "鼻头" : i2 == R.id.beauty_box_eye_enlarge ? "大眼" : i2 == R.id.beauty_box_canthus ? "开眼角" : i2 == R.id.beauty_box_eye_space ? "眼距" : i2 == R.id.beauty_box_eye_rotate ? "眼睛角度" : i2 == R.id.beauty_box_yan_gao_du ? "眼高度" : i2 == R.id.beauty_box_yan_kuan_du ? "眼宽度" : i2 == R.id.beauty_box_yan_hu_du ? "眼弧度" : i2 == R.id.beauty_box_yan_shang_xia ? "眼上下" : i2 == R.id.beauty_box_intensity_mouth ? "嘴型" : i2 == R.id.beauty_box_philtrum ? "缩人中" : i2 == R.id.beauty_box_smile ? "微笑嘴角" : i2 == R.id.beauty_box_mei_cu_xi ? "眉粗细" : i2 == R.id.beauty_box_mei_jiao_du ? "眉角度" : i2 == R.id.beauty_box_mei_shang_xia ? "眉上下" : i2 == R.id.beauty_box_mei_jian_ju ? "眉间距" : "";
    }

    public static void e() {
        Map<String, Float> map = s;
        t = map.get(d(R.id.beauty_box_cheek_thinning)).floatValue();
        u = map.get(d(R.id.beauty_box_cheek_v)).floatValue();
        v = map.get(d(R.id.beauty_box_cheek_narrow)).floatValue();
        w = map.get(d(R.id.beauty_box_cheek_small)).floatValue();
        x = map.get(d(R.id.beauty_box_intensity_chin)).floatValue();
        y = map.get(d(R.id.beauty_box_intensity_forehead)).floatValue();
        z = map.get(d(R.id.beauty_box_suo_tou)).floatValue();
        A = map.get(d(R.id.beauty_box_quan_gu)).floatValue();
        B = map.get(d(R.id.beauty_box_tai_yang_xue)).floatValue();
        C = map.get(d(R.id.beauty_box_long_nose)).floatValue();
        D = map.get(d(R.id.beauty_box_intensity_nose)).floatValue();
        E = map.get(d(R.id.beauty_box_kuan_bi_liang)).floatValue();
        F = map.get(d(R.id.beauty_box_bi_tou)).floatValue();
        G = map.get(d(R.id.beauty_box_eye_enlarge)).floatValue();
        H = map.get(d(R.id.beauty_box_canthus)).floatValue();
        I = map.get(d(R.id.beauty_box_eye_space)).floatValue();
        J = map.get(d(R.id.beauty_box_eye_rotate)).floatValue();
        K = map.get(d(R.id.beauty_box_yan_gao_du)).floatValue();
        L = map.get(d(R.id.beauty_box_yan_kuan_du)).floatValue();
        M = map.get(d(R.id.beauty_box_yan_hu_du)).floatValue();
        N = map.get(d(R.id.beauty_box_yan_shang_xia)).floatValue();
        O = map.get(d(R.id.beauty_box_intensity_mouth)).floatValue();
        P = map.get(d(R.id.beauty_box_philtrum)).floatValue();
        Q = map.get(d(R.id.beauty_box_smile)).floatValue();
        R = map.get(d(R.id.beauty_box_mei_cu_xi)).floatValue();
        S = map.get(d(R.id.beauty_box_mei_jiao_du)).floatValue();
        T = map.get(d(R.id.beauty_box_mei_shang_xia)).floatValue();
        U = map.get(d(R.id.beauty_box_mei_jian_ju)).floatValue();
    }

    public static void f() {
        Map<String, Float> map = c;
        d = map.get(d(R.id.beauty_box_blur_level1)).floatValue();
        e = map.get(d(R.id.beauty_box_blur_level2)).floatValue();
        f423f = map.get(d(R.id.beauty_box_blur_level3)).floatValue();
        g = map.get(d(R.id.beauty_box_blur_level4)).floatValue();
        h = map.get(d(R.id.beauty_box_color_level1)).floatValue();
        i = map.get(d(R.id.beauty_box_color_level2)).floatValue();
        j = map.get(d(R.id.beauty_box_color_level3)).floatValue();
        k = map.get(d(R.id.beauty_box_red_level)).floatValue();
        l = map.get(d(R.id.beauty_box_qu_you_guang)).floatValue();
        m = map.get(d(R.id.beauty_box_nasolabial)).floatValue();
        n = map.get(d(R.id.beauty_box_sharpen)).floatValue();
        o = map.get(d(R.id.beauty_box_eye_bright)).floatValue();
        p = map.get(d(R.id.beauty_box_pouch)).floatValue();
        q = map.get(d(R.id.beauty_box_tooth_whiten)).floatValue();
        r = map.get(d(R.id.beauty_box_qing_xi_du)).floatValue();
        V = 1;
        W = 2;
    }

    public static void g(b bVar) {
        b = bVar;
    }

    public static void h(String str, float f2) {
        f.w.a.m.a.b("aatt", "type:" + str);
        f.w.a.m.a.b("aatt", "value:" + f2);
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 35746:
                if (str.equals("V脸")) {
                    c2 = 0;
                    break;
                }
                break;
            case 643401:
                if (str.equals("下巴")) {
                    c2 = 1;
                    break;
                }
                break;
            case 654926:
                if (str.equals("亮眼")) {
                    c2 = 2;
                    break;
                }
                break;
            case 706519:
                if (str.equals("嘴型")) {
                    c2 = 3;
                    break;
                }
                break;
            case 738037:
                if (str.equals("大眼")) {
                    c2 = 4;
                    break;
                }
                break;
            case 763657:
                if (str.equals("小脸")) {
                    c2 = 5;
                    break;
                }
                break;
            case 918264:
                if (str.equals("滤镜")) {
                    c2 = 6;
                    break;
                }
                break;
            case 970706:
                if (str.equals("瘦脸")) {
                    c2 = 7;
                    break;
                }
                break;
            case 978389:
                if (str.equals("瘦鼻")) {
                    c2 = '\b';
                    break;
                }
                break;
            case 982561:
                if (str.equals("眼距")) {
                    c2 = '\t';
                    break;
                }
                break;
            case 1005364:
                if (str.equals("窄脸")) {
                    c2 = '\n';
                    break;
                }
                break;
            case 1031979:
                if (str.equals("缩头")) {
                    c2 = 11;
                    break;
                }
                break;
            case 1033028:
                if (str.equals("红润")) {
                    c2 = '\f';
                    break;
                }
                break;
            case 1041547:
                if (str.equals("美牙")) {
                    c2 = '\r';
                    break;
                }
                break;
            case 1042607:
                if (str.equals("美白")) {
                    c2 = 14;
                    break;
                }
                break;
            case 1204230:
                if (str.equals("锐化")) {
                    c2 = 15;
                    break;
                }
                break;
            case 1227164:
                if (str.equals("长鼻")) {
                    c2 = 16;
                    break;
                }
                break;
            case 1233975:
                if (str.equals("额头")) {
                    c2 = 17;
                    break;
                }
                break;
            case 1251041:
                if (str.equals("颧骨")) {
                    c2 = 18;
                    break;
                }
                break;
            case 1286489:
                if (str.equals("鼻头")) {
                    c2 = 19;
                    break;
                }
                break;
            case 21482667:
                if (str.equals("去油光")) {
                    c2 = 20;
                    break;
                }
                break;
            case 23159115:
                if (str.equals("太阳穴")) {
                    c2 = 21;
                    break;
                }
                break;
            case 23859491:
                if (str.equals("宽鼻梁")) {
                    c2 = 22;
                    break;
                }
                break;
            case 24353046:
                if (str.equals("开眼角")) {
                    c2 = 23;
                    break;
                }
                break;
            case 27903739:
                if (str.equals("清晰度")) {
                    c2 = 24;
                    break;
                }
                break;
            case 29923850:
                if (str.equals("眉上下")) {
                    c2 = 25;
                    break;
                }
                break;
            case 29972861:
                if (str.equals("眼上下")) {
                    c2 = 26;
                    break;
                }
                break;
            case 30085829:
                if (str.equals("眼宽度")) {
                    c2 = 27;
                    break;
                }
                break;
            case 30112923:
                if (str.equals("眼弧度")) {
                    c2 = 28;
                    break;
                }
                break;
            case 30305752:
                if (str.equals("眉粗细")) {
                    c2 = 29;
                    break;
                }
                break;
            case 30402525:
                if (str.equals("眉角度")) {
                    c2 = 30;
                    break;
                }
                break;
            case 30510898:
                if (str.equals("眉间距")) {
                    c2 = 31;
                    break;
                }
                break;
            case 30586634:
                if (str.equals("眼高度")) {
                    c2 = ' ';
                    break;
                }
                break;
            case 30686763:
                if (str.equals("磨皮1")) {
                    c2 = '!';
                    break;
                }
                break;
            case 30686764:
                if (str.equals("磨皮2")) {
                    c2 = '\"';
                    break;
                }
                break;
            case 30686765:
                if (str.equals("磨皮3")) {
                    c2 = '#';
                    break;
                }
                break;
            case 30686766:
                if (str.equals("磨皮4")) {
                    c2 = '$';
                    break;
                }
                break;
            case 31928220:
                if (str.equals("缩人中")) {
                    c2 = '%';
                    break;
                }
                break;
            case 32320866:
                if (str.equals("美白1")) {
                    c2 = '&';
                    break;
                }
                break;
            case 32320867:
                if (str.equals("美白2")) {
                    c2 = '\'';
                    break;
                }
                break;
            case 32320868:
                if (str.equals("美白3")) {
                    c2 = '(';
                    break;
                }
                break;
            case 666003023:
                if (str.equals("去法令纹")) {
                    c2 = ')';
                    break;
                }
                break;
            case 678609986:
                if (str.equals("去黑眼圈")) {
                    c2 = '*';
                    break;
                }
                break;
            case 760696449:
                if (str.equals("微笑嘴角")) {
                    c2 = '+';
                    break;
                }
                break;
            case 939821811:
                if (str.equals("眼睛角度")) {
                    c2 = ',';
                    break;
                }
                break;
            case 983523982:
                if (str.equals("精细磨皮")) {
                    c2 = '-';
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                u = f2;
                return;
            case 1:
                x = f2;
                return;
            case 2:
                o = f2;
                return;
            case 3:
                O = f2;
                return;
            case 4:
                G = f2;
                return;
            case 5:
                w = f2;
                return;
            case 6:
                a = f2;
                return;
            case 7:
                t = f2;
                return;
            case '\b':
                D = f2;
                return;
            case '\t':
                I = f2;
                return;
            case '\n':
                v = f2;
                return;
            case 11:
                z = f2;
                return;
            case '\f':
                k = f2;
                return;
            case '\r':
                q = f2;
                return;
            case 14:
            case '&':
                h = f2;
                return;
            case 15:
                n = f2;
                return;
            case 16:
                C = f2;
                return;
            case 17:
                y = f2;
                return;
            case 18:
                A = f2;
                return;
            case 19:
                F = f2;
                return;
            case 20:
                l = f2;
                return;
            case 21:
                B = f2;
                return;
            case 22:
                E = f2;
                return;
            case 23:
                H = f2;
                return;
            case 24:
                r = f2;
                return;
            case 25:
                T = f2;
                return;
            case 26:
                N = f2;
                return;
            case 27:
                L = f2;
                return;
            case 28:
                M = f2;
                return;
            case 29:
                R = f2;
                return;
            case 30:
                S = f2;
                return;
            case 31:
                U = f2;
                return;
            case ' ':
                K = f2;
                return;
            case '!':
            case '-':
                d = f2;
                return;
            case '\"':
                e = f2;
                return;
            case '#':
                f423f = f2;
                return;
            case '$':
                g = f2;
                return;
            case '%':
                P = f2;
                return;
            case '\'':
                i = f2;
                return;
            case '(':
                j = f2;
                return;
            case ')':
                m = f2;
                return;
            case '*':
                p = f2;
                return;
            case '+':
                Q = f2;
                return;
            case ',':
                J = f2;
                return;
            default:
                return;
        }
    }
}
