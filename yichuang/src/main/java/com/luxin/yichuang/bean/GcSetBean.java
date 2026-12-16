package com.luxin.yichuang.bean;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GcSetBean {
    private int gcLineType;
    private int gcLoopType;
    private int gcShowType;
    private boolean isShowGc;
    private int gcTextSize = 56;
    private int gcColor = Color.parseColor("#4BFC92");
    private String gcTextType = "默认字体";

    public int getGcColor() {
        return this.gcColor;
    }

    public int getGcLineType() {
        return this.gcLineType;
    }

    public int getGcShowType() {
        return this.gcShowType;
    }

    public int getGcTextSize() {
        return this.gcTextSize;
    }

    public String getGcTextType() {
        return this.gcTextType;
    }

    public String getTTFDownloadUrl(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1833102124:
                if (str.equals("仓耳渔阳体")) {
                    c = 0;
                    break;
                }
                break;
            case -1682796006:
                if (str.equals("优设标题黑")) {
                    c = 1;
                    break;
                }
                break;
            case 112667056:
                if (str.equals("站酷快乐体")) {
                    c = 2;
                    break;
                }
                break;
            case 128369920:
                if (str.equals("站酷黄油体")) {
                    c = 3;
                    break;
                }
                break;
            case 742739046:
                if (str.equals("幼圆字体")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return "http://sucai.ycxj.top/orther/font/yuyang.ttf";
            case 1:
                return "http://sucai.ycxj.top/orther/font/youhei.ttf";
            case 2:
                return "http://sucai.ycxj.top/orther/font/kuaile.ttf";
            case 3:
                return "http://sucai.ycxj.top/orther/font/huangyou.ttf";
            case 4:
                return "http://sucai.ycxj.top/orther/font/youyuan.TTF";
            default:
                return "";
        }
    }

    public String getTTFPath(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String absolutePath = context.getExternalFilesDir("gc").getAbsolutePath();
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1833102124:
                if (str.equals("仓耳渔阳体")) {
                    c = 0;
                    break;
                }
                break;
            case -1682796006:
                if (str.equals("优设标题黑")) {
                    c = 1;
                    break;
                }
                break;
            case 112667056:
                if (str.equals("站酷快乐体")) {
                    c = 2;
                    break;
                }
                break;
            case 128369920:
                if (str.equals("站酷黄油体")) {
                    c = 3;
                    break;
                }
                break;
            case 742739046:
                if (str.equals("幼圆字体")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return absolutePath + "/ce_yyt.ttf";
            case 1:
                return absolutePath + "/ys_bth.ttf";
            case 2:
                return absolutePath + "/zk_klt.ttf";
            case 3:
                return absolutePath + "/zk_hyt.ttf";
            case 4:
                return absolutePath + "/yy_zt.ttf";
            default:
                return "";
        }
    }

    public void setGcColor(int i) {
        this.gcColor = i;
    }

    public void setGcLineType(int i) {
        this.gcLineType = i;
    }

    public void setGcShowType(int i) {
        this.gcShowType = i;
    }

    public void setGcTextSize(int i) {
        this.gcTextSize = i;
    }

    public void setGcTextType(String str) {
        this.gcTextType = str;
    }
}
