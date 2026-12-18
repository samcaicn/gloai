package com.faceunity.fulivedemo;

import android.text.TextUtils;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.example.faceunitytest.R;
import com.faceunity.fulivedemo.entity.BeautyParameterModel;
import glide.w_.a.b.b;
import glide.w_.a.m.a;
import glide.w_.a.m.f;
import glide.w_.a.m.i;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class BeautyConfig implements Serializable {
    private String selJieMaoName;
    private String selKouHongName;
    private String selMeiMaoName;
    private String selSaiHongName;
    private String selTxName;
    private String selYanXianName;
    private String selYanYingName;
    private String selBeautyViewName = "美肤";
    private String selFaceSkinViewName = "精细磨皮";
    private String selFaceShapeViewName = "瘦脸";
    private int selFilterPosition = 0;
    private boolean isOpenBeauty = true;
    private boolean isOpenTx = true;
    private String selMzTabName = "眉毛";
    private Map<String, Float> mzStrengthMap = new LinkedHashMap();
    private final Map<String, Float> faceSkinParams = new HashMap(16);
    private final Map<String, Float> faceShapeParams = new HashMap(16);
    private final Map<String, Float> filterLevel = new HashMap(16);
    private int selMsFilterPosition = 0;
    private final Map<String, Float> filterMsLevel = new HashMap();
    private String selMsFaceSkinViewName = "磨皮1";
    private String selMsFaceShapeViewName = "瘦脸";
    private final Map<String, Float> faceMsSkinParams = new HashMap();
    private final Map<String, Float> faceMsShapeParams = new HashMap();
    public int selMeiFuType = 1;
    public int selMeiBaiType = 2;

    public Map<String, Float> getFaceMsShapeParams() {
        return this.faceMsShapeParams;
    }

    public Map<String, Float> getFaceMsSkinParams() {
        return this.faceMsSkinParams;
    }

    public Map<String, Float> getFaceShapeParams() {
        return this.faceShapeParams;
    }

    public Map<String, Float> getFaceSkinParams() {
        return this.faceSkinParams;
    }

    public Map<String, Float> getFilterLevel() {
        return this.filterLevel;
    }

    public Map<String, Float> getMsFilterLevel() {
        return this.filterMsLevel;
    }

    public float getMzStrength(String str) {
        Float f2 = this.mzStrengthMap.get(str);
        if (f2 != null) {
            return f2.floatValue();
        }
        return 0.5f;
    }

    public Map<String, Float> getMzStrengthMap() {
        return this.mzStrengthMap;
    }

    public String getSelBeautyViewName() {
        return this.selBeautyViewName;
    }

    public String getSelFaceShapeViewName() {
        return this.selFaceShapeViewName;
    }

    public String getSelFaceSkinViewName() {
        return this.selFaceSkinViewName;
    }

    public int getSelFilterPosition() {
        return this.selFilterPosition;
    }

    public String getSelJieMaoName() {
        if (b.s()) {
            return this.selJieMaoName;
        }
        return TextUtils.equals("暗黑睫毛", this.selJieMaoName) ? this.selJieMaoName : BuildConfig.FLAVOR;
    }

    public String getSelKouHongName() {
        if (b.s()) {
            return this.selKouHongName;
        }
        return TextUtils.equals("暗黑口红", this.selKouHongName) ? this.selKouHongName : BuildConfig.FLAVOR;
    }

    public int getSelMeiBaiType() {
        return this.selMeiBaiType;
    }

    public int getSelMeiFuType() {
        return this.selMeiFuType;
    }

    public String getSelMeiMaoName() {
        if (b.s()) {
            return this.selMeiMaoName;
        }
        return TextUtils.equals("暗黑眉毛", this.selMeiMaoName) ? this.selMeiMaoName : BuildConfig.FLAVOR;
    }

    public String getSelMsFaceShapeViewName() {
        return this.selMsFaceShapeViewName;
    }

    public String getSelMsFaceSkinViewName() {
        return this.selMsFaceSkinViewName;
    }

    public int getSelMsFilterPosition() {
        return this.selMsFilterPosition;
    }

    public String getSelMzTabName() {
        return this.selMzTabName;
    }

    public String getSelSaiHongName() {
        if (b.s()) {
            return this.selSaiHongName;
        }
        return TextUtils.equals("烟熏腮红", this.selSaiHongName) ? this.selSaiHongName : BuildConfig.FLAVOR;
    }

    public String getSelTxName() {
        if (this.selTxName == null) {
            this.selTxName = BuildConfig.FLAVOR;
        }
        if (b.s()) {
            return this.selTxName;
        }
        return b.o() ? "眼镜1_鳌拜_大发辫".contains(this.selTxName) ? this.selTxName : BuildConfig.FLAVOR : TextUtils.equals("花环", this.selTxName) ? this.selTxName : BuildConfig.FLAVOR;
    }

    public String getSelYanXianName() {
        if (b.s()) {
            return this.selYanXianName;
        }
        return TextUtils.equals("暗黑眼线", this.selYanXianName) ? this.selYanXianName : BuildConfig.FLAVOR;
    }

    public String getSelYanYingName() {
        if (b.s()) {
            return this.selYanYingName;
        }
        return TextUtils.equals("暗黑眼影", this.selYanYingName) ? this.selYanYingName : BuildConfig.FLAVOR;
    }

    public int getViewId(String str) {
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
            case 970706:
                if (str.equals("瘦脸")) {
                    c2 = 6;
                    break;
                }
                break;
            case 978389:
                if (str.equals("瘦鼻")) {
                    c2 = 7;
                    break;
                }
                break;
            case 982561:
                if (str.equals("眼距")) {
                    c2 = '\b';
                    break;
                }
                break;
            case 1005364:
                if (str.equals("窄脸")) {
                    c2 = '\t';
                    break;
                }
                break;
            case 1031979:
                if (str.equals("缩头")) {
                    c2 = '\n';
                    break;
                }
                break;
            case 1033028:
                if (str.equals("红润")) {
                    c2 = 11;
                    break;
                }
                break;
            case 1041547:
                if (str.equals("美牙")) {
                    c2 = '\f';
                    break;
                }
                break;
            case 1042607:
                if (str.equals("美白")) {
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
            case 983523982:
                if (str.equals("精细磨皮")) {
                    c2 = ',';
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return R.id.beauty_box_cheek_v;
            case 1:
                return R.id.beauty_box_intensity_chin;
            case 2:
                return R.id.beauty_box_eye_bright;
            case 3:
                return R.id.beauty_box_intensity_mouth;
            case 4:
                return R.id.beauty_box_eye_enlarge;
            case 5:
                return R.id.beauty_box_cheek_small;
            case 6:
                return R.id.beauty_box_cheek_thinning;
            case 7:
                return R.id.beauty_box_intensity_nose;
            case '\b':
                return R.id.beauty_box_eye_space;
            case '\t':
                return R.id.beauty_box_cheek_narrow;
            case '\n':
                return R.id.beauty_box_suo_tou;
            case 11:
                return R.id.beauty_box_red_level;
            case '\f':
                return R.id.beauty_box_tooth_whiten;
            case '\r':
                return R.id.beauty_box_color_level;
            case 14:
                return R.id.beauty_box_sharpen;
            case 15:
                return R.id.beauty_box_long_nose;
            case 16:
                return R.id.beauty_box_intensity_forehead;
            case 17:
                return R.id.beauty_box_quan_gu;
            case 18:
                return R.id.beauty_box_bi_tou;
            case 19:
                return R.id.beauty_box_qu_you_guang;
            case 20:
                return R.id.beauty_box_tai_yang_xue;
            case 21:
                return R.id.beauty_box_kuan_bi_liang;
            case 22:
                return R.id.beauty_box_canthus;
            case 23:
                return R.id.beauty_box_qing_xi_du;
            case 24:
                return R.id.beauty_box_mei_shang_xia;
            case 25:
                return R.id.beauty_box_yan_shang_xia;
            case 26:
                return R.id.beauty_box_yan_kuan_du;
            case 27:
                return R.id.beauty_box_yan_hu_du;
            case 28:
                return R.id.beauty_box_mei_cu_xi;
            case 29:
                return R.id.beauty_box_mei_jiao_du;
            case 30:
                return R.id.beauty_box_mei_jian_ju;
            case 31:
                return R.id.beauty_box_yan_gao_du;
            case ' ':
                return R.id.beauty_box_blur_level1;
            case '!':
                return R.id.beauty_box_blur_level2;
            case '\"':
                return R.id.beauty_box_blur_level3;
            case '#':
                return R.id.beauty_box_blur_level4;
            case '$':
                return R.id.beauty_box_philtrum;
            case '%':
                return R.id.beauty_box_color_level1;
            case '&':
                return R.id.beauty_box_color_level2;
            case '\'':
                return R.id.beauty_box_color_level3;
            case '(':
                return R.id.beauty_box_nasolabial;
            case ')':
                return R.id.beauty_box_pouch;
            case '*':
                return R.id.beauty_box_smile;
            case '+':
                return R.id.beauty_box_eye_rotate;
            case ',':
                return R.id.beauty_box_blur_level;
            default:
                return 0;
        }
    }

    public String getViewName(int i) {
        return i == R.id.beauty_box_blur_level ? "精细磨皮" : i == R.id.beauty_box_blur_level1 ? "磨皮1" : i == R.id.beauty_box_blur_level2 ? "磨皮2" : i == R.id.beauty_box_blur_level3 ? "磨皮3" : i == R.id.beauty_box_blur_level4 ? "磨皮4" : i == R.id.beauty_box_color_level ? "美白" : i == R.id.beauty_box_color_level1 ? "美白1" : i == R.id.beauty_box_color_level2 ? "美白2" : i == R.id.beauty_box_color_level3 ? "美白3" : i == R.id.beauty_box_red_level ? "红润" : i == R.id.beauty_box_qu_you_guang ? "去油光" : i == R.id.beauty_box_nasolabial ? "去法令纹" : i == R.id.beauty_box_sharpen ? "锐化" : i == R.id.beauty_box_eye_bright ? "亮眼" : i == R.id.beauty_box_pouch ? "去黑眼圈" : i == R.id.beauty_box_tooth_whiten ? "美牙" : i == R.id.beauty_box_qing_xi_du ? "清晰度" : i == R.id.beauty_box_cheek_thinning ? "瘦脸" : i == R.id.beauty_box_cheek_v ? "V脸" : i == R.id.beauty_box_cheek_narrow ? "窄脸" : i == R.id.beauty_box_cheek_small ? "小脸" : i == R.id.beauty_box_intensity_chin ? "下巴" : i == R.id.beauty_box_intensity_forehead ? "额头" : i == R.id.beauty_box_suo_tou ? "缩头" : i == R.id.beauty_box_quan_gu ? "颧骨" : i == R.id.beauty_box_tai_yang_xue ? "太阳穴" : i == R.id.beauty_box_long_nose ? "长鼻" : i == R.id.beauty_box_intensity_nose ? "瘦鼻" : i == R.id.beauty_box_kuan_bi_liang ? "宽鼻梁" : i == R.id.beauty_box_bi_tou ? "鼻头" : i == R.id.beauty_box_eye_enlarge ? "大眼" : i == R.id.beauty_box_canthus ? "开眼角" : i == R.id.beauty_box_eye_space ? "眼距" : i == R.id.beauty_box_eye_rotate ? "眼睛角度" : i == R.id.beauty_box_yan_gao_du ? "眼高度" : i == R.id.beauty_box_yan_kuan_du ? "眼宽度" : i == R.id.beauty_box_yan_hu_du ? "眼弧度" : i == R.id.beauty_box_yan_shang_xia ? "眼上下" : i == R.id.beauty_box_intensity_mouth ? "嘴型" : i == R.id.beauty_box_philtrum ? "缩人中" : i == R.id.beauty_box_smile ? "微笑嘴角" : i == R.id.beauty_box_mei_cu_xi ? "眉粗细" : i == R.id.beauty_box_mei_jiao_du ? "眉角度" : i == R.id.beauty_box_mei_shang_xia ? "眉上下" : i == R.id.beauty_box_mei_jian_ju ? "眉间距" : BuildConfig.FLAVOR;
    }

    public boolean isOpenBeauty() {
        return this.isOpenBeauty;
    }

    public boolean isOpenTx() {
        return this.isOpenTx;
    }

    public void putFaceMsSkinParamAll(Map<String, Float> map) {
        this.faceMsSkinParams.clear();
        this.faceMsSkinParams.putAll(map);
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void putFaceShapeParam(String str, float f2) {
        this.faceShapeParams.put(str, Float.valueOf(f2));
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void putFaceShapeParamAll(Map<String, Float> map) {
        this.faceShapeParams.clear();
        this.faceShapeParams.putAll(map);
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void putFaceSkinParam(String str, float f2) {
        this.faceSkinParams.put(str, Float.valueOf(f2));
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void putFaceSkinParamAll(Map<String, Float> map) {
        this.faceSkinParams.clear();
        this.faceSkinParams.putAll(map);
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void putFilterData(String str, float f2) {
        this.filterLevel.put(str, Float.valueOf(f2));
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void putMsFaceShapeParam(String str, float f2) {
        this.faceMsShapeParams.put(str, Float.valueOf(f2));
        a.b("aatt", "viewName:" + str);
        a.b("aatt", "value:" + f2);
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void putMsFaceShapeParamAll(Map<String, Float> map) {
        this.faceMsShapeParams.clear();
        this.faceMsShapeParams.putAll(map);
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void putMsFaceSkinParam(String str, float f2) {
        this.faceMsSkinParams.put(str, Float.valueOf(f2));
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void putMsFilterData(String str, float f2) {
        this.filterMsLevel.put(str, Float.valueOf(f2));
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void setMsSelFilterPosition(int i) {
        this.selMsFilterPosition = i;
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void setOpenBeauty(boolean z) {
        this.isOpenBeauty = z;
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void setOpenTx(boolean z) {
        this.isOpenTx = z;
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void setSelBeautyViewName(String str) {
        this.selBeautyViewName = str;
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void setSelFaceShapeViewId(String str) {
        this.selFaceShapeViewName = str;
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void setSelFaceSkinViewId(String str) {
        this.selFaceSkinViewName = str;
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void setSelFilterPosition(int i) {
        this.selFilterPosition = i;
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void setSelJieMaoName(String str) {
        this.selJieMaoName = str;
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void setSelKouHongName(String str) {
        this.selKouHongName = str;
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void setSelMeiBaiType(int i) {
        this.selMeiBaiType = i;
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void setSelMeiFuType(int i) {
        this.selMeiFuType = i;
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void setSelMeiMaoName(String str) {
        this.selMeiMaoName = str;
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void setSelMsFaceShapeViewId(String str) {
        this.selMsFaceShapeViewName = str;
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void setSelMsFaceSkinViewId(String str) {
        this.selMsFaceSkinViewName = str;
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void setSelMzTabName(String str) {
        this.selMzTabName = str;
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void setSelSaiHongName(String str) {
        this.selSaiHongName = str;
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void setSelTxName(String str) {
        this.selTxName = str;
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void setSelYanXianName(String str) {
        this.selYanXianName = str;
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }

    public void setSelYanYingName(String str) {
        this.selYanYingName = str;
        i.m(BeautyParameterModel.BEAUTY_CONFIG_KEY, glide.a(this));
    }
}
