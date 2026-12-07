package com.yunke.helper.utils;
public class m {

    public m()
    {
        return;
    }

    public static String a(String p7)
    {
        String v0_1 = new StringBuffer();
        String v7_4 = p7.toCharArray();
        String v1_2 = new net.sourceforge.pinyin4j.format.HanyuPinyinOutputFormat();
        v1_2.setCaseType(net.sourceforge.pinyin4j.format.HanyuPinyinCaseType.LOWERCASE);
        v1_2.setToneType(net.sourceforge.pinyin4j.format.HanyuPinyinToneType.WITHOUT_TONE);
        int v2_0 = v7_4.length;
        int v4 = 0;
        while (v4 < v2_0) {
            char v5_0 = v7_4[v4];
            try {
                if (v5_0 <= 128) {
                    v0_1.append(v5_0);
                } else {
                    char v5_1 = net.sourceforge.pinyin4j.PinyinHelper.toHanyuPinyinStringArray(v5_0, v1_2);
                    if (v5_1 != 0) {
                        v0_1.append(v5_1[0].charAt(0));
                    }
                }
                v4++;
            } catch (net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination) {
            }
        }
        return v0_1.toString().replaceAll("\\W", "").trim();
    }

    public static String b(String p8)
    {
        net.sourceforge.pinyin4j.format.HanyuPinyinOutputFormat v0_1 = new net.sourceforge.pinyin4j.format.HanyuPinyinOutputFormat();
        v0_1.setCaseType(net.sourceforge.pinyin4j.format.HanyuPinyinCaseType.LOWERCASE);
        v0_1.setToneType(net.sourceforge.pinyin4j.format.HanyuPinyinToneType.WITHOUT_TONE);
        v0_1.setVCharType(net.sourceforge.pinyin4j.format.HanyuPinyinVCharType.WITH_V);
        char[] v8_1 = p8.trim().toCharArray();
        String v1_0 = "";
        try {
            int v2 = v8_1.length;
            int v4 = 0;
        } catch (net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination) {
            return v1_0;
        }
        while (v4 < v2) {
            String v5_0 = v8_1[v4];
            if (!Character.toString(v5_0).matches("[\一-\龥]+")) {
                StringBuilder v6_3 = new StringBuilder();
                v6_3.append(v1_0);
                v6_3.append(Character.toString(v5_0));
                v1_0 = v6_3.toString();
            } else {
                String v5_2 = net.sourceforge.pinyin4j.PinyinHelper.toHanyuPinyinStringArray(v5_0, v0_1);
                StringBuilder v6_5 = new StringBuilder();
                v6_5.append(v1_0);
                v6_5.append(v5_2[0]);
                v1_0 = v6_5.toString();
            }
            v4++;
        }
        return v1_0;
    }
}
