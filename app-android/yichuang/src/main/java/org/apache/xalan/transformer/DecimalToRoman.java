package org.apache.xalan.transformer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class DecimalToRoman {
    public String m_postLetter;
    public long m_postValue;
    public String m_preLetter;
    public long m_preValue;

    public DecimalToRoman(long postValue, String postLetter, long preValue, String preLetter) {
        this.m_postValue = postValue;
        this.m_postLetter = postLetter;
        this.m_preValue = preValue;
        this.m_preLetter = preLetter;
    }
}
