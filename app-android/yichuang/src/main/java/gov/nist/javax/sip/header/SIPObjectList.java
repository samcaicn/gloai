package gov.nist.javax.sip.header;

import gov.nist.core.GenericObject;
import gov.nist.core.GenericObjectList;
import java.util.ListIterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class SIPObjectList extends GenericObjectList {
    private static final long serialVersionUID = -3015154738977508905L;

    public SIPObjectList() {
    }

    public SIPObjectList(String str) {
        super(str);
    }

    public void concatenate(SIPObjectList sIPObjectList) {
        super.concatenate((GenericObjectList) sIPObjectList);
    }

    public void concatenate(SIPObjectList sIPObjectList, boolean z) {
        super.concatenate((GenericObjectList) sIPObjectList, z);
    }

    @Override // gov.nist.core.GenericObjectList
    public String debugDump(int i2) {
        return super.debugDump(i2);
    }

    @Override // gov.nist.core.GenericObjectList
    public GenericObject first() {
        return (SIPObject) super.first();
    }

    @Override // gov.nist.core.GenericObjectList
    public void mergeObjects(GenericObjectList genericObjectList) {
        ListIterator<GenericObject> listIterator = listIterator();
        ListIterator<GenericObject> listIterator2 = genericObjectList.listIterator();
        while (listIterator.getHasNext()) {
            GenericObject next = listIterator.next();
            while (listIterator2.getHasNext()) {
                next.merge(listIterator2.next());
            }
        }
    }

    @Override // gov.nist.core.GenericObjectList
    public GenericObject next() {
        return (SIPObject) super.next();
    }
}
