package f.r.a.b;

import android.text.TextUtils;

/* compiled from: TransitionsGloable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {
    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1820398361:
                if (str.equals("skip_location_1")) {
                    c = 0;
                    break;
                }
                break;
            case -1820398360:
                if (str.equals("skip_location_2")) {
                    c = 1;
                    break;
                }
                break;
            case -1428533772:
                if (str.equals("move_and_scale")) {
                    c = 2;
                    break;
                }
                break;
            case -1367982385:
                if (str.equals("big_to_smaller")) {
                    c = 3;
                    break;
                }
                break;
            case -1118360059:
                if (str.equals("top_to_bottom")) {
                    c = 4;
                    break;
                }
                break;
            case -1085344219:
                if (str.equals("bottom_to_top")) {
                    c = 5;
                    break;
                }
                break;
            case -949311866:
                if (str.equals("no_animation")) {
                    c = 6;
                    break;
                }
                break;
            case -87315416:
                if (str.equals("right_to_left")) {
                    c = 7;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c = '\b';
                    break;
                }
                break;
            case 617134474:
                if (str.equals("use_locus_anim")) {
                    c = '\t';
                    break;
                }
                break;
            case 664462176:
                if (str.equals("small_to_bigger")) {
                    c = '\n';
                    break;
                }
                break;
            case 1553519760:
                if (str.equals("left_to_right")) {
                    c = 11;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return "去位置\n1";
            case 1:
                return "去位置\n2";
            case 2:
                return "移动缩放";
            case 3:
                return "逐渐缩小";
            case 4:
                return "从上进入";
            case 5:
                return "从下进入";
            case 6:
                return "无动画";
            case 7:
                return "从右进入";
            case '\b':
                return "淡入";
            case '\t':
                return "轨迹动画";
            case '\n':
                return "逐渐放大";
            case 11:
                return "从左进入";
            default:
                return "";
        }
    }
}
