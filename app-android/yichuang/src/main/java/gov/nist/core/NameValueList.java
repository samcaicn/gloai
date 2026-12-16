package gov.nist.core;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class NameValueList implements Serializable, Cloneable, Map<String, NameValue> {
    private static final long serialVersionUID = -6998271876574260243L;
    private Map<String, NameValue> hmap;
    private String separator;

    public NameValueList() {
        this.separator = ";";
        this.hmap = new LinkedHashMap();
    }

    public NameValueList(boolean z) {
        this.separator = ";";
        if (z) {
            this.hmap = new ConcurrentHashMap();
        } else {
            this.hmap = new LinkedHashMap();
        }
    }

    @Override // java.util.Map
    public void clear() {
        this.hmap.clear();
    }

    public Object clone() {
        NameValueList nameValueList = new NameValueList();
        nameValueList.setSeparator(this.separator);
        Iterator<NameValue> iterator2 = this.hmap.values().iterator2();
        while (iterator2.getHasNext()) {
            nameValueList.set((NameValue) iterator2.next().clone());
        }
        return nameValueList;
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.hmap.containsKey(obj.toString().toLowerCase());
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.hmap.containsValue(obj);
    }

    public boolean delete(String str) {
        String lowerCase = str.toLowerCase();
        if (!this.hmap.containsKey(lowerCase)) {
            return false;
        }
        this.hmap.remove(lowerCase);
        return true;
    }

    public String encode() {
        return encode(new StringBuffer()).toString();
    }

    public StringBuffer encode(StringBuffer stringBuffer) {
        if (!this.hmap.isEmpty()) {
            Iterator<NameValue> iterator2 = this.hmap.values().iterator2();
            if (iterator2.getHasNext()) {
                while (true) {
                    NameValue next = iterator2.next();
                    if (next instanceof GenericObject) {
                        next.encode(stringBuffer);
                    } else {
                        stringBuffer.append(next.toString());
                    }
                    if (!iterator2.getHasNext()) {
                        break;
                    }
                    stringBuffer.append(this.separator);
                }
            }
        }
        return stringBuffer;
    }

    @Override // java.util.Map
    public Set<Map.Entry<String, NameValue>> entrySet() {
        return this.hmap.entrySet();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        NameValueList nameValueList = (NameValueList) obj;
        if (this.hmap.size() != nameValueList.hmap.size()) {
            return false;
        }
        for (String str : this.hmap.keySet()) {
            NameValue nameValue = getNameValue(str);
            NameValue nameValue2 = nameValueList.hmap.get(str);
            if (nameValue2 == null || !nameValue2.equals(nameValue)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Map
    public NameValue get(Object obj) {
        return this.hmap.get(obj.toString().toLowerCase());
    }

    public NameValue getNameValue(String str) {
        return this.hmap.get(str.toLowerCase());
    }

    public Iterator<String> getNames() {
        return this.hmap.keySet().iterator2();
    }

    public String getParameter(String str) {
        Object value = getValue(str);
        if (value == null) {
            return null;
        }
        return value instanceof GenericObject ? ((GenericObject) value).encode() : value.toString();
    }

    public Object getValue(String str) {
        NameValue nameValue = getNameValue(str.toLowerCase());
        if (nameValue != null) {
            return nameValue.getValueAsObject();
        }
        return null;
    }

    public boolean hasNameValue(String str) {
        return this.hmap.containsKey(str.toLowerCase());
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.hmap.keySet().hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.hmap.isEmpty();
    }

    public Iterator<NameValue> iterator() {
        return this.hmap.values().iterator2();
    }

    @Override // java.util.Map
    public Set<String> keySet() {
        return this.hmap.keySet();
    }

    @Override // java.util.Map
    public NameValue put(String str, NameValue nameValue) {
        return this.hmap.put(str, nameValue);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends NameValue> map) {
        this.hmap.putAll(map);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Map
    public NameValue remove(Object obj) {
        return this.hmap.remove(obj.toString().toLowerCase());
    }

    public void set(NameValue nameValue) {
        this.hmap.put(nameValue.getName().toLowerCase(), nameValue);
    }

    public void set(String str, Object obj) {
        this.hmap.put(str.toLowerCase(), new NameValue(str, obj));
    }

    public void setSeparator(String str) {
        this.separator = str;
    }

    @Override // java.util.Map
    public int size() {
        return this.hmap.size();
    }

    public String toString() {
        return encode();
    }

    @Override // java.util.Map
    public Collection<NameValue> values() {
        return this.hmap.values();
    }
}
