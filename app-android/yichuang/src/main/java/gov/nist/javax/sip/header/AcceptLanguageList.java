package gov.nist.javax.sip.header;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class AcceptLanguageList extends SIPHeaderList<AcceptLanguage> {
    private static final long serialVersionUID = -3289606805203488840L;

    @Override // gov.nist.javax.sip.header.SIPHeaderList, gov.nist.core.GenericObject
    public Object clone() {
        AcceptLanguageList retval = new AcceptLanguageList();
        retval.clonehlist(this.hlist);
        return retval;
    }

    public AcceptLanguageList() {
        super(AcceptLanguage.class, "Accept-Language");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // gov.nist.javax.sip.header.SIPHeaderList
    /* renamed from: getFirst */
    public AcceptLanguage mo92getFirst() {
        AcceptLanguage retval = (AcceptLanguage) super.mo92getFirst();
        if (retval != null) {
            return retval;
        }
        return new AcceptLanguage();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // gov.nist.javax.sip.header.SIPHeaderList
    /* renamed from: getLast */
    public AcceptLanguage mo93getLast() {
        AcceptLanguage retval = (AcceptLanguage) super.mo93getLast();
        if (retval != null) {
            return retval;
        }
        return new AcceptLanguage();
    }
}
