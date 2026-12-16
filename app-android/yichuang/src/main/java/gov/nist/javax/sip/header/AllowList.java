package gov.nist.javax.sip.header;

import java.text.ParseException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class AllowList extends SIPHeaderList<Allow> {
    private static final long serialVersionUID = -4699795429662562358L;

    public AllowList() {
        super(Allow.class, "Allow");
    }

    @Override // gov.nist.javax.sip.header.SIPHeaderList, gov.nist.core.GenericObject
    public Object clone() {
        AllowList allowList = new AllowList();
        allowList.clonehlist(this.hlist);
        return allowList;
    }

    public ListIterator<String> getMethods() {
        LinkedList linkedList = new LinkedList();
        Iterator iterator2 = this.hlist.iterator2();
        while (iterator2.getHasNext()) {
            linkedList.add(((Allow) iterator2.next()).getMethod());
        }
        return linkedList.listIterator();
    }

    public void setMethods(List<String> list) throws ParseException {
        ListIterator<String> listIterator = list.listIterator();
        while (listIterator.getHasNext()) {
            Allow allow = new Allow();
            allow.setMethod(listIterator.next());
            add((AllowList) allow);
        }
    }
}
