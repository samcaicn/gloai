package gov.nist.javax.sip.message;

import com.android.ims.rcs.uce.util.NetworkSipCode;
import com.oplus.favorite.OplusFavoriteResult;
import gov.nist.core.InternalErrorHandler;
import gov.nist.javax.sip.Utils;
import gov.nist.javax.sip.address.SipUri;
import gov.nist.javax.sip.header.CSeq;
import gov.nist.javax.sip.header.CallID;
import gov.nist.javax.sip.header.ContactList;
import gov.nist.javax.sip.header.ContentLength;
import gov.nist.javax.sip.header.ContentType;
import gov.nist.javax.sip.header.From;
import gov.nist.javax.sip.header.MaxForwards;
import gov.nist.javax.sip.header.ReasonList;
import gov.nist.javax.sip.header.RecordRouteList;
import gov.nist.javax.sip.header.RequireList;
import gov.nist.javax.sip.header.SIPHeader;
import gov.nist.javax.sip.header.StatusLine;
import gov.nist.javax.sip.header.To;
import gov.nist.javax.sip.header.Via;
import gov.nist.javax.sip.header.ViaList;
import gov.nist.javax.sip.header.extensions.SessionExpires;
import java.io.UnsupportedEncodingException;
import java.text.ParseException;
import java.util.Iterator;
import java.util.LinkedList;
import javax.sip.header.ReasonHeader;
import javax.sip.header.ServerHeader;
import javax.sip.message.Request;
import javax.sip.message.Response;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public final class SIPResponse extends SIPMessage implements Response, ResponseExt {
    protected StatusLine statusLine;

    public static String getReasonPhrase(int i2) {
        switch (i2) {
            case 100:
                return "Trying";
            case 180:
                return "Ringing";
            case 181:
                return "Call is being forwarded";
            case 182:
                return "Queued";
            case 183:
                return "Session progress";
            case 200:
                return NetworkSipCode.SIP_OK;
            case 202:
                return NetworkSipCode.SIP_ACCEPTED;
            case 300:
                return "Multiple choices";
            case 301:
                return "Moved permanently";
            case 302:
                return "Moved Temporarily";
            case 305:
                return "Use proxy";
            case 380:
                return "Alternative service";
            case 400:
                return "Bad request";
            case 401:
                return "Unauthorized";
            case 402:
                return "Payment required";
            case 403:
                return "Forbidden";
            case 404:
                return OplusFavoriteResult.ERROR_NOT_FOUND;
            case 405:
                return "Method not allowed";
            case 406:
                return "Not acceptable";
            case 407:
                return "Proxy Authentication required";
            case 408:
                return "Request timeout";
            case 410:
                return "Gone";
            case 412:
                return "Conditional request failed";
            case 413:
                return "Request entity too large";
            case 414:
                return "Request-URI too large";
            case 415:
                return "Unsupported media type";
            case 416:
                return "Unsupported URI Scheme";
            case 420:
                return "Bad extension";
            case 421:
                return "Etension Required";
            case 423:
                return "Interval too brief";
            case 480:
                return "Temporarily Unavailable";
            case 481:
                return "Call leg/Transaction does not exist";
            case 482:
                return "Loop detected";
            case 483:
                return "Too many hops";
            case 484:
                return "Address incomplete";
            case 485:
                return "Ambiguous";
            case 486:
                return "Busy here";
            case 487:
                return "Request Terminated";
            case 488:
                return "Not Acceptable here";
            case 489:
                return "Bad Event";
            case 491:
                return "Request Pending";
            case 493:
                return "Undecipherable";
            case 500:
                return "Server Internal Error";
            case 501:
                return "Not implemented";
            case 502:
                return "Bad gateway";
            case 503:
                return "Service unavailable";
            case 504:
                return "Gateway timeout";
            case 505:
                return "SIP version not supported";
            case 513:
                return "Message Too Large";
            case 600:
                return "Busy everywhere";
            case 603:
                return "Decline";
            case 604:
                return "Does not exist anywhere";
            case 606:
                return "Session Not acceptable";
            default:
                return "Unknown Status";
        }
    }

    public static boolean isFinalResponse(int i2) {
        return i2 >= 200 && i2 < 700;
    }

    private final void setBranch(Via via, String str) {
        String branch;
        if (str.equals("ACK")) {
            branch = this.statusLine.getStatusCode() >= 300 ? getTopmostVia().getBranch() : Utils.getInstance().generateBranchId();
        } else if (!str.equals(Request.CANCEL)) {
            return;
        } else {
            branch = getTopmostVia().getBranch();
        }
        try {
            via.setBranch(branch);
        } catch (ParseException e2) {
            e2.printStackTrace();
        }
    }

    public void checkHeaders() throws ParseException {
        if (getCSeq() == null) {
            throw new ParseException("CSeq Is missing ", 0);
        }
        if (getTo() == null) {
            throw new ParseException("To Is missing ", 0);
        }
        if (getFrom() == null) {
            throw new ParseException("From Is missing ", 0);
        }
        if (getViaHeaders() == null) {
            throw new ParseException("Via Is missing ", 0);
        }
        if (getCallId() == null) {
            throw new ParseException("Call-ID Is missing ", 0);
        }
        if (getStatusCode() > 699) {
            throw new ParseException("Unknown error code!" + getStatusCode(), 0);
        }
    }

    @Override // gov.nist.javax.sip.message.SIPMessage, gov.nist.core.GenericObject
    public Object clone() {
        SIPResponse sIPResponse = (SIPResponse) super.clone();
        if (this.statusLine != null) {
            sIPResponse.statusLine = (StatusLine) this.statusLine.clone();
        }
        return sIPResponse;
    }

    public SIPRequest createRequest(SipUri sipUri, Via via, CSeq cSeq, From from, To to) {
        SIPRequest sIPRequest = new SIPRequest();
        String method = cSeq.getMethod();
        sIPRequest.setMethod(method);
        sIPRequest.setRequestURI(sipUri);
        setBranch(via, method);
        sIPRequest.setHeader(via);
        sIPRequest.setHeader(cSeq);
        Iterator<SIPHeader> headers = getHeaders();
        while (headers.getHasNext()) {
            SIPHeader next = headers.next();
            if (!SIPMessage.isResponseHeader(next) && !(next instanceof ViaList) && !(next instanceof CSeq) && !(next instanceof ContentType) && !(next instanceof ContentLength) && !(next instanceof RecordRouteList) && !(next instanceof RequireList) && !(next instanceof ContactList) && !(next instanceof ContentLength) && !(next instanceof ServerHeader) && !(next instanceof ReasonHeader) && !(next instanceof SessionExpires) && !(next instanceof ReasonList)) {
                if (next instanceof To) {
                    next = to;
                } else if (next instanceof From) {
                    next = from;
                }
                try {
                    sIPRequest.attachHeader(next, false);
                } catch (SIPDuplicateHeaderException e2) {
                    e2.printStackTrace();
                }
            }
        }
        try {
            sIPRequest.attachHeader(new MaxForwards(70), false);
        } catch (Exception e3) {
        }
        if (MessageFactoryImpl.getDefaultUserAgentHeader() != null) {
            sIPRequest.setHeader(MessageFactoryImpl.getDefaultUserAgentHeader());
        }
        return sIPRequest;
    }

    @Override // gov.nist.javax.sip.message.SIPMessage, gov.nist.javax.sip.message.MessageObject, gov.nist.core.GenericObject
    public String debugDump() {
        String debugDump = super.debugDump();
        this.stringRepresentation = "";
        sprint(SIPResponse.class.getCanonicalName());
        sprint("{");
        if (this.statusLine != null) {
            sprint(this.statusLine.debugDump());
        }
        sprint(debugDump);
        sprint("}");
        return this.stringRepresentation;
    }

    @Override // gov.nist.javax.sip.message.SIPMessage, gov.nist.javax.sip.message.MessageObject, gov.nist.core.GenericObject
    public String encode() {
        return this.statusLine != null ? this.statusLine.encode() + super.encode() : super.encode();
    }

    @Override // gov.nist.javax.sip.message.SIPMessage
    public byte[] encodeAsBytes(String str) {
        byte[] bArr = null;
        if (this.statusLine != null) {
            try {
                bArr = this.statusLine.encode().getBytes("UTF-8");
            } catch (UnsupportedEncodingException e2) {
                InternalErrorHandler.handleException(e2);
            }
        }
        byte[] encodeAsBytes = super.encodeAsBytes(str);
        byte[] bArr2 = new byte[bArr.length + encodeAsBytes.length];
        System.arraycopy((Object) bArr, 0, (Object) bArr2, 0, bArr.length);
        System.arraycopy((Object) encodeAsBytes, 0, (Object) bArr2, bArr.length, encodeAsBytes.length);
        return bArr2;
    }

    @Override // gov.nist.javax.sip.message.SIPMessage
    public String encodeMessage() {
        return this.statusLine != null ? this.statusLine.encode() + super.encodeSIPHeaders() : super.encodeSIPHeaders();
    }

    @Override // gov.nist.javax.sip.message.SIPMessage, gov.nist.core.GenericObject
    public boolean equals(Object obj) {
        return getClass().equals(obj.getClass()) && this.statusLine.equals(((SIPResponse) obj).statusLine) && super.equals(obj);
    }

    @Override // gov.nist.javax.sip.message.SIPMessage
    public String getDialogId(boolean z) {
        CallID callID = (CallID) getCallId();
        From from = (From) getFrom();
        To to = (To) getTo();
        StringBuffer stringBuffer = new StringBuffer(callID.getCallId());
        if (z) {
            if (to.getTag() != null) {
                stringBuffer.append(":");
                stringBuffer.append(to.getTag());
            }
            if (from.getTag() != null) {
                stringBuffer.append(":");
                stringBuffer.append(from.getTag());
            }
        } else {
            if (from.getTag() != null) {
                stringBuffer.append(":");
                stringBuffer.append(from.getTag());
            }
            if (to.getTag() != null) {
                stringBuffer.append(":");
                stringBuffer.append(to.getTag());
            }
        }
        return stringBuffer.toString().toLowerCase();
    }

    public String getDialogId(boolean z, String str) {
        CallID callID = (CallID) getCallId();
        From from = (From) getFrom();
        StringBuffer stringBuffer = new StringBuffer(callID.getCallId());
        if (z) {
            if (str != null) {
                stringBuffer.append(":");
                stringBuffer.append(str);
            }
            if (from.getTag() != null) {
                stringBuffer.append(":");
                stringBuffer.append(from.getTag());
            }
        } else {
            if (from.getTag() != null) {
                stringBuffer.append(":");
                stringBuffer.append(from.getTag());
            }
            if (str != null) {
                stringBuffer.append(":");
                stringBuffer.append(str);
            }
        }
        return stringBuffer.toString().toLowerCase();
    }

    @Override // gov.nist.javax.sip.message.SIPMessage, gov.nist.javax.sip.message.MessageExt
    public String getFirstLine() {
        if (this.statusLine == null) {
            return null;
        }
        return this.statusLine.encode();
    }

    @Override // gov.nist.javax.sip.message.SIPMessage
    public LinkedList getMessageAsEncodedStrings() {
        LinkedList<String> messageAsEncodedStrings = super.getMessageAsEncodedStrings();
        if (this.statusLine != null) {
            messageAsEncodedStrings.addFirst(this.statusLine.encode());
        }
        return messageAsEncodedStrings;
    }

    @Override // javax.sip.message.Response
    public String getReasonPhrase() {
        return (this.statusLine == null || this.statusLine.getReasonPhrase() == null) ? "" : this.statusLine.getReasonPhrase();
    }

    @Override // gov.nist.javax.sip.message.SIPMessage, javax.sip.message.Message
    public String getSIPVersion() {
        return this.statusLine.getSipVersion();
    }

    @Override // javax.sip.message.Response
    public int getStatusCode() {
        return this.statusLine.getStatusCode();
    }

    public StatusLine getStatusLine() {
        return this.statusLine;
    }

    public boolean isFinalResponse() {
        return isFinalResponse(this.statusLine.getStatusCode());
    }

    @Override // gov.nist.javax.sip.message.SIPMessage, gov.nist.core.GenericObject
    public boolean match(Object obj) {
        if (obj == null) {
            return true;
        }
        if (!obj.getClass().equals(getClass())) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        SIPResponse sIPResponse = (SIPResponse) obj;
        StatusLine statusLine = sIPResponse.statusLine;
        if (this.statusLine != null || statusLine == null) {
            return this.statusLine == statusLine ? super.match(obj) : this.statusLine.match(sIPResponse.statusLine) && super.match(obj);
        }
        return false;
    }

    @Override // javax.sip.message.Response
    public void setReasonPhrase(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Bad reason phrase");
        }
        if (this.statusLine == null) {
            this.statusLine = new StatusLine();
        }
        this.statusLine.setReasonPhrase(str);
    }

    @Override // gov.nist.javax.sip.message.SIPMessage, javax.sip.message.Message
    public void setSIPVersion(String str) {
        this.statusLine.setSipVersion(str);
    }

    @Override // javax.sip.message.Response
    public void setStatusCode(int i2) throws ParseException {
        if (i2 < 100 || i2 > 699) {
            throw new ParseException("bad status code", 0);
        }
        if (this.statusLine == null) {
            this.statusLine = new StatusLine();
        }
        this.statusLine.setStatusCode(i2);
    }

    public void setStatusLine(StatusLine statusLine) {
        this.statusLine = statusLine;
    }

    @Override // gov.nist.javax.sip.message.SIPMessage, javax.sip.message.Message
    public String toString() {
        return this.statusLine == null ? "" : this.statusLine.encode() + super.encode();
    }
}
