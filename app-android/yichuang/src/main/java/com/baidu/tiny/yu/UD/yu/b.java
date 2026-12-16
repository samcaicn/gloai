package com.baidu.tiny.yu.UD.yu;

import android.content.IntentFilter;
import android.text.TextUtils;
import com.baidu.tiny.Tiny;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
class b extends DefaultHandler {
    private ArrayList<com.baidu.tiny.yu.UD.yu.yu.a> a;
    private ArrayList<com.baidu.tiny.yu.UD.yu.yu.a> b;
    private ArrayList<com.baidu.tiny.yu.UD.yu.yu.a> c;
    private String d;
    private com.baidu.tiny.yu.UD.yu.yu.a e;
    private IntentFilter f;
    private List<IntentFilter> g;
    private List<String> h;
    private List<String> i;
    private List<com.baidu.tiny.yu.UD.yu.yu.b> j;

    public List<com.baidu.tiny.yu.UD.yu.yu.a> a() {
        return this.a;
    }

    public List<com.baidu.tiny.yu.UD.yu.yu.a> b() {
        return this.c;
    }

    public List<com.baidu.tiny.yu.UD.yu.yu.a> c() {
        return this.b;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String str, String str2, String str3) throws SAXException {
        char c;
        super.endElement(str, str2, str3);
        int hashCode = str3.hashCode();
        if (hashCode == -1655966961) {
            if (str3.equals("activity")) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode == -1029793847) {
            if (str3.equals("intent-filter")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != -808719889) {
            if (hashCode == 1984153269 && str3.equals("service")) {
                c = 2;
            }
            c = 65535;
        } else {
            if (str3.equals("receiver")) {
                c = 3;
            }
            c = 65535;
        }
        switch (c) {
            case 0:
                List<String> list = this.h;
                if (list != null) {
                    Iterator<String> it = list.iterator();
                    while (it.hasNext()) {
                        this.f.addAction(it.next());
                    }
                }
                List<String> list2 = this.i;
                if (list2 != null) {
                    Iterator<String> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        this.f.addCategory(it2.next());
                    }
                }
                List<com.baidu.tiny.yu.UD.yu.yu.b> list3 = this.j;
                if (list3 != null) {
                    for (com.baidu.tiny.yu.UD.yu.yu.b bVar : list3) {
                        if (!TextUtils.isEmpty(bVar.a)) {
                            this.f.addDataScheme(bVar.a);
                        }
                        if (!TextUtils.isEmpty(bVar.b) && !TextUtils.isEmpty(bVar.c)) {
                            this.f.addDataAuthority(bVar.b, bVar.c);
                        }
                        if (!TextUtils.isEmpty(bVar.e)) {
                            this.f.addDataPath(bVar.e, bVar.a());
                        }
                        try {
                            if (!TextUtils.isEmpty(bVar.d)) {
                                this.f.addDataType(bVar.d);
                            }
                        } catch (IntentFilter.MalformedMimeTypeException e) {
                            ab.yu.yu.ab.a.d(Tiny.TAG, e.toString());
                        }
                    }
                }
                this.h = null;
                this.i = null;
                this.j = null;
                return;
            case 1:
                this.a.add(this.e);
                return;
            case 2:
                this.b.add(this.e);
                return;
            case 3:
                this.c.add(this.e);
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
        char c;
        super.startElement(str, str2, str3, attributes);
        switch (str3.hashCode()) {
            case -1655966961:
                if (str3.equals("activity")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1422950858:
                if (str3.equals("action")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -1029793847:
                if (str3.equals("intent-filter")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -808719889:
                if (str3.equals("receiver")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 3076010:
                if (str3.equals("data")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 50511102:
                if (str3.equals("category")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 130625071:
                if (str3.equals("manifest")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1984153269:
                if (str3.equals("service")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                this.d = attributes.getValue("package");
                return;
            case 1:
                if (this.a == null) {
                    this.a = new ArrayList<>();
                }
                this.e = new com.baidu.tiny.yu.UD.yu.yu.a();
                this.g = new ArrayList();
                com.baidu.tiny.yu.UD.yu.yu.a aVar = this.e;
                aVar.b = this.g;
                aVar.a = a(attributes.getValue("android:name"));
                return;
            case 2:
                if (this.b == null) {
                    this.b = new ArrayList<>();
                }
                this.e = new com.baidu.tiny.yu.UD.yu.yu.a();
                this.g = new ArrayList();
                com.baidu.tiny.yu.UD.yu.yu.a aVar2 = this.e;
                aVar2.b = this.g;
                aVar2.a = a(attributes.getValue("android:name"));
                return;
            case 3:
                if (this.c == null) {
                    this.c = new ArrayList<>();
                }
                this.e = new com.baidu.tiny.yu.UD.yu.yu.a();
                this.g = new ArrayList();
                com.baidu.tiny.yu.UD.yu.yu.a aVar3 = this.e;
                aVar3.b = this.g;
                aVar3.a = a(attributes.getValue("android:name"));
                return;
            case 4:
                this.f = new IntentFilter();
                this.g.add(this.f);
                return;
            case 5:
                if (this.h == null) {
                    this.h = new ArrayList();
                }
                this.h.add(attributes.getValue("android:name"));
                return;
            case 6:
                if (this.i == null) {
                    this.i = new ArrayList();
                }
                this.i.add(attributes.getValue("android:name"));
                return;
            case 7:
                if (this.j == null) {
                    this.j = new ArrayList();
                }
                com.baidu.tiny.yu.UD.yu.yu.b bVar = new com.baidu.tiny.yu.UD.yu.yu.b();
                bVar.a = attributes.getValue("android:scheme");
                bVar.d = attributes.getValue("android:mimeType");
                bVar.b = attributes.getValue("android:host");
                bVar.c = attributes.getValue("android:port");
                bVar.e = attributes.getValue("android:path");
                bVar.f = attributes.getValue("android:pathPattern");
                bVar.g = attributes.getValue("android:pathPrefix");
                this.j.add(bVar);
                return;
            default:
                return;
        }
    }

    private String a(String str) {
        if (!str.startsWith(".")) {
            return str;
        }
        return (this.d + str).intern();
    }
}
