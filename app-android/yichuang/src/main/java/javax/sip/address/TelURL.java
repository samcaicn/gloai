package javax.sip.address;

import java.text.ParseException;
import javax.sip.header.Parameters;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface TelURL extends URI, Parameters {
    String getIsdnSubAddress();

    String getPhoneContext();

    String getPhoneNumber();

    String getPostDial();

    boolean isGlobal();

    void setGlobal(boolean z);

    void setIsdnSubAddress(String str) throws ParseException;

    void setPhoneContext(String str) throws ParseException;

    void setPhoneNumber(String str) throws ParseException;

    void setPostDial(String str) throws ParseException;
}
