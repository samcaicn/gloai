package org.apache.xml.utils;

import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class NameSpace implements Serializable {
    static final long serialVersionUID = 1471232939184881839L;
    public NameSpace m_next = null;
    public String m_prefix;
    public String m_uri;

    public NameSpace(String prefix, String uri) {
        this.m_prefix = prefix;
        this.m_uri = uri;
    }
}
