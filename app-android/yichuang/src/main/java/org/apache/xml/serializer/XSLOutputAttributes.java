package org.apache.xml.serializer;

import java.util.Vector;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public interface XSLOutputAttributes {
    String getDoctypePublic();

    String getDoctypeSystem();

    String getEncoding();

    boolean getIndent();

    int getIndentAmount();

    String getMediaType();

    boolean getOmitXMLDeclaration();

    String getOutputProperty(String str);

    String getOutputPropertyDefault(String str);

    String getStandalone();

    String getVersion();

    void setCdataSectionElements(Vector vector);

    void setDoctype(String str, String str2);

    void setDoctypePublic(String str);

    void setDoctypeSystem(String str);

    void setEncoding(String str);

    void setIndent(boolean z);

    void setMediaType(String str);

    void setOmitXMLDeclaration(boolean z);

    void setOutputProperty(String str, String str2);

    void setOutputPropertyDefault(String str, String str2);

    void setStandalone(String str);

    void setVersion(String str);
}
