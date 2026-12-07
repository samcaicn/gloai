package com.yunke.whats4b.util;
public class XmlUtil {
    private static javax.xml.parsers.DocumentBuilder db;
    private static javax.xml.parsers.DocumentBuilderFactory dbFactory;
    private static org.w3c.dom.Document document;

    static XmlUtil()
    {
        try {
            Exception v0_0 = javax.xml.parsers.DocumentBuilderFactory.newInstance();
            com.yunke.whats4b.util.XmlUtil.dbFactory = v0_0;
            com.yunke.whats4b.util.XmlUtil.db = v0_0.newDocumentBuilder();
        } catch (Exception v0_2) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("XmlUtil ParserConfigurationException > ").append(v0_2.toString()).toString(), v0_2);
        }
        return;
    }

    public XmlUtil()
    {
        return;
    }

    public static String getAttachid(String p3)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p3)) {
                String v3_1 = com.yunke.whats4b.util.XmlUtil.db.parse(new java.io.ByteArrayInputStream(p3.getBytes()));
                com.yunke.whats4b.util.XmlUtil.document = v3_1;
                if (v3_1 != null) {
                    String v3_2 = v3_1.getElementsByTagName("attachid");
                    if (v3_2 != null) {
                        if (v3_2.getLength() > 0) {
                            return v3_2.item(0).getTextContent();
                        }
                    } else {
                        return "";
                    }
                } else {
                    return "";
                }
            } else {
                return "";
            }
        } catch (String v3_5) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getAttachid caught > ").append(v3_5.toString()).toString(), v3_5);
        }
        return "";
    }

    public static String getImgMd5(String p3)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p3)) {
                String v3_1 = com.yunke.whats4b.util.XmlUtil.db.parse(new java.io.ByteArrayInputStream(p3.getBytes()));
                com.yunke.whats4b.util.XmlUtil.document = v3_1;
                if (v3_1 != null) {
                    String v3_2 = v3_1.getElementsByTagName("img");
                    if (v3_2 != null) {
                        if (v3_2.getLength() > 0) {
                            return v3_2.item(0).getAttributes().getNamedItem("md5").getTextContent();
                        }
                    } else {
                        return "";
                    }
                } else {
                    return "";
                }
            } else {
                return "";
            }
        } catch (String v3_7) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getImgMd5 caught > ").append(v3_7.toString()).toString(), v3_7);
        }
        return "";
    }

    public static String getMd5TagInXml(String p3)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p3)) {
                String v3_1 = com.yunke.whats4b.util.XmlUtil.db.parse(new java.io.ByteArrayInputStream(p3.getBytes()));
                com.yunke.whats4b.util.XmlUtil.document = v3_1;
                if (v3_1 != null) {
                    String v3_2 = v3_1.getElementsByTagName("md5");
                    if (v3_2 != null) {
                        if (v3_2.getLength() > 0) {
                            return v3_2.item(0).getTextContent();
                        }
                    } else {
                        return "";
                    }
                } else {
                    return "";
                }
            } else {
                return "";
            }
        } catch (String v3_5) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getMd5TagInXml caught > ").append(v3_5.toString()).toString(), v3_5);
        }
        return "";
    }
}
