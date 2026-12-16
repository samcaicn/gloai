package cn.sharesdk.framework.utils;

import android.text.TextUtils;
import android.util.Xml;
import java.util.HashMap;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

/* compiled from: XmlParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class o {

    /* compiled from: XmlParser.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a extends DefaultHandler {
        private HashMap<String, Object> a = new HashMap<>();
        private HashMap<String, Object> b;

        public HashMap<String, Object> a() {
            return this.a;
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] cArr, int i, int i2) {
            HashMap<String, Object> hashMap;
            String trim = String.valueOf(cArr, i, i2).trim();
            if (TextUtils.isEmpty(trim) || (hashMap = this.b) == null) {
                return;
            }
            hashMap.put("value", trim);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(String str, String str2, String str3) {
            this.b = null;
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) {
            if (this.b != null) {
                HashMap<String, Object> hashMap = new HashMap<>();
                this.b.put(str2, hashMap);
                this.b = hashMap;
            } else {
                HashMap<String, Object> hashMap2 = new HashMap<>();
                this.b = hashMap2;
                this.a.put(str2, hashMap2);
            }
            int length = attributes.getLength();
            for (int i = 0; i < length; i++) {
                this.b.put(attributes.getLocalName(i), attributes.getValue(i));
            }
        }
    }

    public HashMap<String, Object> a(String str) {
        a aVar = new a();
        Xml.parse(str, aVar);
        return aVar.a();
    }
}
