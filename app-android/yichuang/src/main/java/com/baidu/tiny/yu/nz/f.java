package com.baidu.tiny.yu.nz;

import android.util.Xml;
import com.baidu.tiny.Tiny;
import com.baidu.tiny.yu.P.c;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class f {
    public static List<com.baidu.tiny.yu.P.c> a(String str) throws XmlPullParserException, IOException {
        LinkedList linkedList = new LinkedList();
        if (str == null) {
            return linkedList;
        }
        XmlPullParser newPullParser = Xml.newPullParser();
        try {
            newPullParser.setInput(new StringReader(str));
            com.baidu.tiny.yu.P.c cVar = null;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
                if (eventType == 2) {
                    int i = 0;
                    if ("plugin".equals(newPullParser.getName())) {
                        com.baidu.tiny.yu.P.c cVar2 = new com.baidu.tiny.yu.P.c();
                        linkedList.add(cVar2);
                        int attributeCount = newPullParser.getAttributeCount();
                        while (i < attributeCount) {
                            String attributeName = newPullParser.getAttributeName(i);
                            if ("name".equals(attributeName)) {
                                cVar2.a = newPullParser.getAttributeValue(i);
                            } else if ("version".equals(attributeName)) {
                                cVar2.b = newPullParser.getAttributeValue(i);
                            } else if ("pkgname".equals(attributeName)) {
                                cVar2.c = newPullParser.getAttributeValue(i);
                            }
                            i++;
                        }
                        cVar = cVar2;
                    } else if ("download".equals(newPullParser.getName()) && cVar != null) {
                        cVar.e = new c.a();
                        int attributeCount2 = newPullParser.getAttributeCount();
                        while (i < attributeCount2) {
                            String attributeName2 = newPullParser.getAttributeName(i);
                            if ("url".equals(attributeName2)) {
                                cVar.e.a = newPullParser.getAttributeValue(i);
                            } else if ("md5".equals(attributeName2)) {
                                cVar.e.b = newPullParser.getAttributeValue(i);
                            }
                            i++;
                        }
                    } else if ("entity".equals(newPullParser.getName()) && cVar != null) {
                        if (cVar.d == null) {
                            cVar.d = new ArrayList();
                        }
                        c.b bVar = new c.b();
                        int attributeCount3 = newPullParser.getAttributeCount();
                        while (i < attributeCount3) {
                            String attributeName3 = newPullParser.getAttributeName(i);
                            if ("type".equals(attributeName3)) {
                                bVar.c = newPullParser.getAttributeValue(i);
                            } else if ("cls".equals(attributeName3)) {
                                bVar.a = newPullParser.getAttributeValue(i);
                            } else if ("params".equals(attributeName3)) {
                                bVar.b = newPullParser.getAttributeValue(i);
                            } else if ("autoStart".equals(attributeName3)) {
                                bVar.d = Boolean.parseBoolean(newPullParser.getAttributeValue(i));
                            }
                            i++;
                        }
                        cVar.d.add(bVar);
                    }
                }
            }
            return linkedList;
        } catch (IOException e) {
            ab.yu.yu.ab.a.d(Tiny.TAG, e.toString());
            ab.yu.yu.ab.a.b(Tiny.TAG, "parse plugiginfo xml failed");
            throw e;
        } catch (XmlPullParserException e2) {
            ab.yu.yu.ab.a.d(Tiny.TAG, e2.toString());
            ab.yu.yu.ab.a.b(Tiny.TAG, "parse plugiginfo xml failed");
            throw e2;
        }
    }
}
