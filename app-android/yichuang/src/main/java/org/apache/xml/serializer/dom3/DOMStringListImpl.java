package org.apache.xml.serializer.dom3;

import java.util.Vector;
import org.w3c.dom.DOMStringList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
final class DOMStringListImpl implements DOMStringList {
    private Vector fStrings;

    DOMStringListImpl() {
        this.fStrings = new Vector();
    }

    DOMStringListImpl(Vector params) {
        this.fStrings = params;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DOMStringListImpl(String[] params) {
        this.fStrings = new Vector();
        if (params != null) {
            for (String str : params) {
                this.fStrings.add(str);
            }
        }
    }

    @Override // org.w3c.dom.DOMStringList
    public String item(int index) {
        try {
            return (String) this.fStrings.elementAt(index);
        } catch (ArrayIndexOutOfBoundsException e) {
            return null;
        }
    }

    @Override // org.w3c.dom.DOMStringList
    public int getLength() {
        return this.fStrings.size();
    }

    @Override // org.w3c.dom.DOMStringList
    public boolean contains(String param) {
        return this.fStrings.contains(param);
    }

    public void add(String param) {
        this.fStrings.add(param);
    }
}
