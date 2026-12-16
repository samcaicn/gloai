package gov.nist.javax.sip;

import javax.sip.Dialog;
import javax.sip.SipProvider;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface DialogExt extends Dialog {
    void disableSequenceNumberValidation();

    @Override // javax.sip.Dialog
    SipProvider getSipProvider();

    @Override // javax.sip.Dialog
    void setBackToBackUserAgent();
}
