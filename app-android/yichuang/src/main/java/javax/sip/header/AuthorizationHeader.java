package javax.sip.header;

import java.text.ParseException;
import javax.sip.address.URI;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface AuthorizationHeader extends Header, Parameters {
    public static final String NAME = "Authorization";

    String getAlgorithm();

    String getCNonce();

    String getNonce();

    int getNonceCount();

    String getOpaque();

    String getQop();

    String getRealm();

    String getResponse();

    String getScheme();

    URI getURI();

    String getUsername();

    boolean isStale();

    void setAlgorithm(String str) throws ParseException;

    void setCNonce(String str) throws ParseException;

    void setNonce(String str) throws ParseException;

    void setNonceCount(int i) throws ParseException;

    void setOpaque(String str) throws ParseException;

    void setQop(String str) throws ParseException;

    void setRealm(String str) throws ParseException;

    void setResponse(String str) throws ParseException;

    void setScheme(String str);

    void setStale(boolean z);

    void setURI(URI uri);

    void setUsername(String str) throws ParseException;
}
