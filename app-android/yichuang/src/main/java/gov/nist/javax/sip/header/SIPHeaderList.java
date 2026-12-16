package gov.nist.javax.sip.header;

import com.android.internal.accessibility.common.ShortcutConstants;
import gov.nist.core.GenericObject;
import gov.nist.core.Separators;
import gov.nist.javax.sip.header.SIPHeader;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import javax.sip.header.Header;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public abstract class SIPHeaderList<HDR extends SIPHeader> extends SIPHeader implements List<HDR>, Header {
    private static boolean prettyEncode = false;
    protected List<HDR> hlist;
    private Class<HDR> myClass;

    private SIPHeaderList() {
        this.hlist = new LinkedList();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SIPHeaderList(Class<HDR> cls, String str) {
        this();
        this.headerName = str;
        this.myClass = cls;
    }

    public static void setPrettyEncode(boolean z) {
        prettyEncode = z;
    }

    @Override // java.util.List
    public void add(int i2, HDR hdr) throws IndexOutOfBoundsException {
        this.hlist.add(i2, hdr);
    }

    public void add(HDR hdr, boolean z) {
        if (z) {
            addFirst((SIPHeaderList<HDR>) hdr);
        } else {
            add((SIPHeaderList<HDR>) hdr);
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(HDR hdr) {
        this.hlist.add(hdr);
        return true;
    }

    @Override // java.util.List
    public boolean addAll(int i2, Collection<? extends HDR> collection) {
        return this.hlist.addAll(i2, collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends HDR> collection) {
        return this.hlist.addAll(collection);
    }

    @Override // java.util.List, java.util.SequencedCollection
    public void addFirst(HDR hdr) {
        this.hlist.add(0, hdr);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.hlist.clear();
    }

    @Override // gov.nist.core.GenericObject
    public Object clone() {
        try {
            SIPHeaderList sIPHeaderList = (SIPHeaderList) getClass().getConstructor(null).newInstance(null);
            sIPHeaderList.headerName = this.headerName;
            sIPHeaderList.myClass = this.myClass;
            return sIPHeaderList.clonehlist(this.hlist);
        } catch (Exception e2) {
            throw new RuntimeException("Could not clone!", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final SIPHeaderList<HDR> clonehlist(List<HDR> list) {
        if (list != null) {
            Iterator<HDR> iterator2 = list.iterator2();
            while (iterator2.getHasNext()) {
                this.hlist.add((SIPHeader) iterator2.next().clone());
            }
        }
        return this;
    }

    public void concatenate(SIPHeaderList<HDR> sIPHeaderList, boolean z) throws IllegalArgumentException {
        if (z) {
            addAll(0, sIPHeaderList);
        } else {
            addAll(sIPHeaderList);
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return this.hlist.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return this.hlist.containsAll(collection);
    }

    @Override // gov.nist.javax.sip.header.SIPObject, gov.nist.core.GenericObject
    public String debugDump() {
        return debugDump(0);
    }

    @Override // gov.nist.javax.sip.header.SIPObject, gov.nist.core.GenericObject
    public String debugDump(int i2) {
        this.stringRepresentation = "";
        String indentation = new Indentation(i2).getIndentation();
        sprint(indentation + getClass().getName());
        sprint(indentation + "{");
        Iterator<HDR> iterator2 = this.hlist.iterator2();
        while (iterator2.getHasNext()) {
            sprint(indentation + iterator2.next().debugDump());
        }
        sprint(indentation + "}");
        return this.stringRepresentation;
    }

    @Override // gov.nist.javax.sip.header.SIPHeader, gov.nist.javax.sip.header.SIPObject, gov.nist.core.GenericObject
    public String encode() {
        return encode(new StringBuffer()).toString();
    }

    @Override // gov.nist.javax.sip.header.SIPHeader, gov.nist.javax.sip.header.SIPObject, gov.nist.core.GenericObject
    public StringBuffer encode(StringBuffer stringBuffer) {
        if (this.hlist.isEmpty()) {
            stringBuffer.append(this.headerName).append(ShortcutConstants.SERVICES_SEPARATOR).append(Separators.NEWLINE);
        } else if (this.headerName.equals("WWW-Authenticate") || this.headerName.equals("Proxy-Authenticate") || this.headerName.equals("Authorization") || this.headerName.equals("Proxy-Authorization") || ((prettyEncode && (this.headerName.equals("Via") || this.headerName.equals("Route") || this.headerName.equals("Record-Route"))) || getClass().equals(ExtensionHeaderList.class))) {
            ListIterator<HDR> listIterator = this.hlist.listIterator();
            while (listIterator.getHasNext()) {
                listIterator.next().encode(stringBuffer);
            }
        } else {
            stringBuffer.append(this.headerName).append(":").append(" ");
            encodeBody(stringBuffer);
            stringBuffer.append(Separators.NEWLINE);
        }
        return stringBuffer;
    }

    @Override // gov.nist.javax.sip.header.SIPHeader
    protected String encodeBody() {
        return encodeBody(new StringBuffer()).toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gov.nist.javax.sip.header.SIPHeader
    public StringBuffer encodeBody(StringBuffer stringBuffer) {
        ListIterator<HDR> listIterator = listIterator();
        while (true) {
            HDR next = listIterator.next();
            if (next == this) {
                throw new RuntimeException("Unexpected circularity in SipHeaderList");
            }
            next.encodeBody(stringBuffer);
            if (!listIterator.getHasNext()) {
                return stringBuffer;
            }
            if (this.headerName.equals("Privacy")) {
                stringBuffer.append(";");
            } else {
                stringBuffer.append(",");
            }
        }
    }

    @Override // gov.nist.javax.sip.header.SIPObject, gov.nist.core.GenericObject
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SIPHeaderList)) {
            return false;
        }
        SIPHeaderList sIPHeaderList = (SIPHeaderList) obj;
        if (this.hlist == sIPHeaderList.hlist) {
            return true;
        }
        return this.hlist == null ? sIPHeaderList.hlist == null || sIPHeaderList.hlist.size() == 0 : this.hlist.equals(sIPHeaderList.hlist);
    }

    @Override // java.util.List
    public HDR get(int i2) {
        return this.hlist.get(i2);
    }

    public HDR getFirst() {
        if (this.hlist == null || this.hlist.isEmpty()) {
            return null;
        }
        return this.hlist.get(0);
    }

    public List<HDR> getHeaderList() {
        return this.hlist;
    }

    public List<String> getHeadersAsEncodedStrings() {
        LinkedList linkedList = new LinkedList();
        ListIterator<HDR> listIterator = this.hlist.listIterator();
        while (listIterator.getHasNext()) {
            linkedList.add(listIterator.next().toString());
        }
        return linkedList;
    }

    public HDR getLast() {
        if (this.hlist == null || this.hlist.isEmpty()) {
            return null;
        }
        return this.hlist.get(this.hlist.size() - 1);
    }

    public Class<HDR> getMyClass() {
        return this.myClass;
    }

    @Override // gov.nist.javax.sip.header.SIPHeader, javax.sip.header.Header
    public String getName() {
        return this.headerName;
    }

    @Override // gov.nist.javax.sip.header.SIPHeader, javax.sip.header.Header
    public int hashCode() {
        return this.headerName.hashCode();
    }

    public int indexOf(GenericObject genericObject) {
        return this.hlist.indexOf(genericObject);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return this.hlist.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.hlist.isEmpty();
    }

    @Override // gov.nist.javax.sip.header.SIPHeader
    public boolean isHeaderList() {
        return true;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    /* renamed from: iterator */
    public Iterator<HDR> iterator2() {
        return this.hlist.listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return this.hlist.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator<HDR> listIterator() {
        return this.hlist.listIterator(0);
    }

    @Override // java.util.List
    public ListIterator<HDR> listIterator(int i2) {
        return this.hlist.listIterator(i2);
    }

    public boolean match(SIPHeaderList<?> sIPHeaderList) {
        if (sIPHeaderList == null) {
            return true;
        }
        if (!getClass().equals(sIPHeaderList.getClass())) {
            return false;
        }
        if (this.hlist == sIPHeaderList.hlist) {
            return true;
        }
        if (this.hlist == null) {
            return false;
        }
        Iterator<?> iterator2 = sIPHeaderList.hlist.iterator2();
        while (iterator2.getHasNext()) {
            SIPHeader sIPHeader = (SIPHeader) iterator2.next();
            boolean z = false;
            Iterator<HDR> iterator22 = this.hlist.iterator2();
            while (iterator22.getHasNext() && !z) {
                z = iterator22.next().match(sIPHeader);
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public HDR remove(int i2) {
        return this.hlist.remove(i2);
    }

    public boolean remove(HDR hdr) {
        if (this.hlist.size() == 0) {
            return false;
        }
        return this.hlist.remove(hdr);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        return this.hlist.remove(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        return this.hlist.removeAll(collection);
    }

    @Override // java.util.List, java.util.SequencedCollection
    public HDR removeFirst() {
        if (this.hlist.size() != 0) {
            return this.hlist.remove(0);
        }
        return null;
    }

    @Override // java.util.List, java.util.SequencedCollection
    public HDR removeLast() {
        if (this.hlist.size() != 0) {
            return this.hlist.remove(this.hlist.size() - 1);
        }
        return null;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        return this.hlist.retainAll(collection);
    }

    @Override // java.util.List
    public HDR set(int i2, HDR hdr) {
        return this.hlist.set(i2, hdr);
    }

    protected void setMyClass(Class<HDR> cls) {
        this.myClass = cls;
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.hlist.size();
    }

    @Override // java.util.List
    public List<HDR> subList(int i2, int i3) {
        return this.hlist.subList(i2, i3);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.hlist.toArray();
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) this.hlist.toArray(tArr);
    }
}
