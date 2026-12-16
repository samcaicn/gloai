package android.net;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class ParseException extends RuntimeException {
    public String response;

    public ParseException(String response) {
        super(response);
        this.response = response;
    }

    public ParseException(String response, Throwable cause) {
        super(response, cause);
        this.response = response;
    }
}
