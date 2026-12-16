package com.motion.core.olive.decoder.jpeg;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class JpegSpec {
    public static final int APP_MARKER_BYTES = 2;
    public static final int MARKER = 255;
    public static final int MARKER_APP0 = 224;
    public static final int MARKER_APP1 = 225;
    public static final int MARKER_APP2 = 226;
    public static final int MARKER_APP3 = 227;
    public static final int MARKER_APP4 = 228;
    public static final int MARKER_APP5 = 229;
    public static final int MARKER_APP6 = 230;
    public static final int MARKER_APP7 = 231;
    public static final int MARKER_APP8 = 232;
    public static final int MARKER_APP9 = 233;
    public static final int MARKER_APPA = 234;
    public static final int MARKER_APPB = 235;
    public static final int MARKER_APPC = 236;
    public static final int MARKER_APPD = 237;
    public static final int MARKER_APPE = 238;
    public static final int MARKER_APPF = 239;
    public static final Set<Integer> MARKER_APP_SET;
    public static final int MARKER_COM = 254;
    public static final int MARKER_DHT = 196;
    public static final int MARKER_DQT = 219;
    public static final int MARKER_EOI = 217;
    public static final int MARKER_FIELD_LENGTH_BYTES = 2;
    public static final int MARKER_SOF0 = 192;
    public static final int MARKER_SOF1 = 193;
    public static final int MARKER_SOF10 = 202;
    public static final int MARKER_SOF11 = 203;
    public static final int MARKER_SOF13 = 205;
    public static final int MARKER_SOF14 = 206;
    public static final int MARKER_SOF15 = 207;
    public static final int MARKER_SOF2 = 194;
    public static final int MARKER_SOF3 = 195;
    public static final int MARKER_SOF5 = 197;
    public static final int MARKER_SOF6 = 198;
    public static final int MARKER_SOF7 = 199;
    public static final int MARKER_SOF9 = 201;
    public static final int MARKER_SOI = 216;
    public static final int MARKER_SOS = 218;

    static {
        Set<Integer> appSet = new HashSet<>();
        appSet.add(224);
        appSet.add(225);
        appSet.add(226);
        appSet.add(227);
        appSet.add(228);
        appSet.add(229);
        appSet.add(230);
        appSet.add(231);
        appSet.add(232);
        appSet.add(233);
        appSet.add(234);
        appSet.add(235);
        appSet.add(236);
        appSet.add(237);
        appSet.add(238);
        appSet.add(239);
        MARKER_APP_SET = Collections.unmodifiableSet(appSet);
    }

    private JpegSpec() {
    }
}
