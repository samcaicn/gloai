package gov.nist.javax.sip.message;

import gov.nist.core.InternalErrorHandler;
import gov.nist.javax.sip.SIPConstants;
import gov.nist.javax.sip.address.GenericURI;
import gov.nist.javax.sip.address.SipUri;
import gov.nist.javax.sip.header.CSeq;
import gov.nist.javax.sip.header.CallID;
import gov.nist.javax.sip.header.ContactList;
import gov.nist.javax.sip.header.ContentLength;
import gov.nist.javax.sip.header.ContentType;
import gov.nist.javax.sip.header.Expires;
import gov.nist.javax.sip.header.From;
import gov.nist.javax.sip.header.ProxyAuthorization;
import gov.nist.javax.sip.header.RecordRouteList;
import gov.nist.javax.sip.header.RequestLine;
import gov.nist.javax.sip.header.RouteList;
import gov.nist.javax.sip.header.SIPHeader;
import gov.nist.javax.sip.header.SIPHeaderList;
import gov.nist.javax.sip.header.TimeStamp;
import gov.nist.javax.sip.header.To;
import gov.nist.javax.sip.header.Via;
import gov.nist.javax.sip.header.ViaList;
import gov.nist.javax.sip.stack.SIPTransactionStack;
import java.io.UnsupportedEncodingException;
import java.text.ParseException;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import javax.sip.InvalidArgumentException;
import javax.sip.SipException;
import javax.sip.address.URI;
import javax.sip.header.Header;
import javax.sip.header.ServerHeader;
import javax.sip.message.Request;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public final class SIPRequest extends SIPMessage implements Request, RequestExt {
    private static final String DEFAULT_TRANSPORT = "udp";
    private static final String DEFAULT_USER = "ip";
    private static final long serialVersionUID = 3360720013577322927L;
    private transient Object inviteTransaction;
    private transient Object messageChannel;
    private RequestLine requestLine;
    private transient Object transactionPointer;
    private static final Set<String> targetRefreshMethods = new HashSet();
    private static final Hashtable<String, String> nameTable = new Hashtable<>();

    static {
        targetRefreshMethods.add("INVITE");
        targetRefreshMethods.add(Request.UPDATE);
        targetRefreshMethods.add("SUBSCRIBE");
        targetRefreshMethods.add("NOTIFY");
        targetRefreshMethods.add(Request.REFER);
        putName("INVITE");
        putName("BYE");
        putName(Request.CANCEL);
        putName("ACK");
        putName(Request.PRACK);
        putName(Request.INFO);
        putName("MESSAGE");
        putName("NOTIFY");
        putName("OPTIONS");
        putName(Request.PRACK);
        putName("PUBLISH");
        putName(Request.REFER);
        putName("REGISTER");
        putName("SUBSCRIBE");
        putName(Request.UPDATE);
    }

    public static String getCannonicalName(String str) {
        return nameTable.containsKey(str) ? nameTable.get(str) : str;
    }

    public static boolean isDialogCreating(String str) {
        return SIPTransactionStack.isDialogCreated(str);
    }

    public static boolean isTargetRefresh(String str) {
        return targetRefreshMethods.contains(str);
    }

    private final boolean mustCopyRR(int i2) {
        return i2 > 100 && i2 < 300 && isDialogCreating(getMethod()) && getToTag() == null;
    }

    private static void putName(String str) {
        nameTable.put(str, str);
    }

    public void checkHeaders() throws ParseException {
        if (getCSeq() == null) {
            throw new ParseException("Missing a required header : CSeq", 0);
        }
        if (getTo() == null) {
            throw new ParseException("Missing a required header : To", 0);
        }
        if (this.callIdHeader == null || this.callIdHeader.getCallId() == null || this.callIdHeader.getCallId().equals("")) {
            throw new ParseException("Missing a required header : Call-ID", 0);
        }
        if (getFrom() == null) {
            throw new ParseException("Missing a required header : From", 0);
        }
        if (getViaHeaders() == null) {
            throw new ParseException("Missing a required header : Via", 0);
        }
        if (getTopmostVia() == null) {
            throw new ParseException("No via header in request! ", 0);
        }
        if (getMethod().equals("NOTIFY")) {
            if (getHeader("Subscription-State") == null) {
                throw new ParseException("Missing a required header : Subscription-State", 0);
            }
            if (getHeader("Event") == null) {
                throw new ParseException("Missing a required header : Event", 0);
            }
        } else if (getMethod().equals("PUBLISH") && getHeader("Event") == null) {
            throw new ParseException("Missing a required header : Event", 0);
        }
        if (this.requestLine.getMethod().equals("INVITE") || this.requestLine.getMethod().equals("SUBSCRIBE") || this.requestLine.getMethod().equals(Request.REFER)) {
            if (getContactHeader() == null && getToTag() == null) {
                throw new ParseException("Missing a required header : Contact", 0);
            }
            if ((this.requestLine.getUri() instanceof SipUri) && "sips".equalsIgnoreCase(((SipUri) this.requestLine.getUri()).getScheme())) {
                SipUri sipUri = (SipUri) getContactHeader().getAddress().getURI();
                if (!sipUri.getScheme().equals("sips")) {
                    throw new ParseException("Scheme for contact should be sips:" + ((Object) sipUri), 0);
                }
            }
        }
        if (getContactHeader() == null && (getMethod().equals("INVITE") || getMethod().equals(Request.REFER) || getMethod().equals("SUBSCRIBE"))) {
            throw new ParseException("Contact Header is Mandatory for a SIP INVITE", 0);
        }
        if (this.requestLine != null && this.requestLine.getMethod() != null && getCSeq().getMethod() != null && this.requestLine.getMethod().compareTo(getCSeq().getMethod()) != 0) {
            throw new ParseException("CSEQ method mismatch with  Request-Line ", 0);
        }
    }

    @Override // gov.nist.javax.sip.message.SIPMessage, gov.nist.core.GenericObject
    public Object clone() {
        SIPRequest sIPRequest = (SIPRequest) super.clone();
        sIPRequest.transactionPointer = null;
        if (this.requestLine != null) {
            sIPRequest.requestLine = (RequestLine) this.requestLine.clone();
        }
        return sIPRequest;
    }

    public SIPRequest createACKRequest() {
        RequestLine requestLine = (RequestLine) this.requestLine.clone();
        requestLine.setMethod("ACK");
        return createSIPRequest(requestLine, false);
    }

    public SIPRequest createAckRequest(To to) {
        SIPHeader sIPHeader;
        SIPRequest sIPRequest = new SIPRequest();
        sIPRequest.setRequestLine((RequestLine) this.requestLine.clone());
        sIPRequest.setMethod("ACK");
        Iterator<SIPHeader> headers = getHeaders();
        while (headers.getHasNext()) {
            SIPHeader next = headers.next();
            if (!(next instanceof RouteList) && !(next instanceof ProxyAuthorization)) {
                if (next instanceof ContentLength) {
                    sIPHeader = (SIPHeader) next.clone();
                    try {
                        ((ContentLength) sIPHeader).setContentLength(0);
                    } catch (InvalidArgumentException e2) {
                    }
                } else if (!(next instanceof ContentType)) {
                    if (next instanceof CSeq) {
                        CSeq cSeq = (CSeq) next.clone();
                        try {
                            cSeq.setMethod("ACK");
                        } catch (ParseException e3) {
                        }
                        sIPHeader = cSeq;
                    } else if (next instanceof To) {
                        sIPHeader = to != null ? to : (SIPHeader) next.clone();
                    } else if (!(next instanceof ContactList) && !(next instanceof Expires)) {
                        sIPHeader = next instanceof ViaList ? (SIPHeader) ((ViaList) next).getFirst().clone() : (SIPHeader) next.clone();
                    }
                }
                try {
                    sIPRequest.attachHeader(sIPHeader, false);
                } catch (SIPDuplicateHeaderException e4) {
                    e4.printStackTrace();
                }
            }
        }
        if (MessageFactoryImpl.getDefaultUserAgentHeader() != null) {
            sIPRequest.setHeader(MessageFactoryImpl.getDefaultUserAgentHeader());
        }
        return sIPRequest;
    }

    public SIPRequest createBYERequest(boolean z) {
        RequestLine requestLine = (RequestLine) this.requestLine.clone();
        requestLine.setMethod("BYE");
        return createSIPRequest(requestLine, z);
    }

    public SIPRequest createCancelRequest() throws SipException {
        if (!getMethod().equals("INVITE")) {
            throw new SipException("Attempt to create CANCEL for " + getMethod());
        }
        SIPRequest sIPRequest = new SIPRequest();
        sIPRequest.setRequestLine((RequestLine) this.requestLine.clone());
        sIPRequest.setMethod(Request.CANCEL);
        sIPRequest.setHeader((Header) this.callIdHeader.clone());
        sIPRequest.setHeader((Header) this.toHeader.clone());
        sIPRequest.setHeader((Header) this.cSeqHeader.clone());
        try {
            sIPRequest.getCSeq().setMethod(Request.CANCEL);
        } catch (ParseException e2) {
            e2.printStackTrace();
        }
        sIPRequest.setHeader((Header) this.fromHeader.clone());
        sIPRequest.addFirst((Header) getTopmostVia().clone());
        sIPRequest.setHeader((Header) this.maxForwardsHeader.clone());
        if (getRouteHeaders() != null) {
            sIPRequest.setHeader((Header) getRouteHeaders().clone());
        }
        if (MessageFactoryImpl.getDefaultUserAgentHeader() != null) {
            sIPRequest.setHeader(MessageFactoryImpl.getDefaultUserAgentHeader());
        }
        return sIPRequest;
    }

    public final SIPRequest createErrorAck(To to) throws SipException, ParseException {
        SIPRequest sIPRequest = new SIPRequest();
        sIPRequest.setRequestLine((RequestLine) this.requestLine.clone());
        sIPRequest.setMethod("ACK");
        sIPRequest.setHeader((Header) this.callIdHeader.clone());
        sIPRequest.setHeader((Header) this.maxForwardsHeader.clone());
        sIPRequest.setHeader((Header) this.fromHeader.clone());
        sIPRequest.setHeader((Header) to.clone());
        sIPRequest.addFirst((Header) getTopmostVia().clone());
        sIPRequest.setHeader((Header) this.cSeqHeader.clone());
        sIPRequest.getCSeq().setMethod("ACK");
        if (getRouteHeaders() != null) {
            sIPRequest.setHeader((SIPHeaderList<Via>) getRouteHeaders().clone());
        }
        if (MessageFactoryImpl.getDefaultUserAgentHeader() != null) {
            sIPRequest.setHeader(MessageFactoryImpl.getDefaultUserAgentHeader());
        }
        return sIPRequest;
    }

    public SIPResponse createResponse(int i2) {
        return createResponse(i2, SIPResponse.getReasonPhrase(i2));
    }

    public SIPResponse createResponse(int i2, String str) {
        SIPResponse sIPResponse = new SIPResponse();
        try {
            sIPResponse.setStatusCode(i2);
            if (str != null) {
                sIPResponse.setReasonPhrase(str);
            } else {
                sIPResponse.setReasonPhrase(SIPResponse.getReasonPhrase(i2));
            }
            Iterator<SIPHeader> headers = getHeaders();
            while (headers.getHasNext()) {
                SIPHeader next = headers.next();
                if ((next instanceof From) || (next instanceof To) || (next instanceof ViaList) || (next instanceof CallID) || (((next instanceof RecordRouteList) && mustCopyRR(i2)) || (next instanceof CSeq) || (next instanceof TimeStamp))) {
                    try {
                        sIPResponse.attachHeader((SIPHeader) next.clone(), false);
                    } catch (SIPDuplicateHeaderException e2) {
                        e2.printStackTrace();
                    }
                }
            }
            if (MessageFactoryImpl.getDefaultServerHeader() != null) {
                sIPResponse.setHeader(MessageFactoryImpl.getDefaultServerHeader());
            }
            if (sIPResponse.getStatusCode() == 100) {
                sIPResponse.getTo().removeParameter("tag");
            }
            ServerHeader defaultServerHeader = MessageFactoryImpl.getDefaultServerHeader();
            if (defaultServerHeader != null) {
                sIPResponse.setHeader(defaultServerHeader);
            }
            return sIPResponse;
        } catch (ParseException e3) {
            throw new IllegalArgumentException("Bad code " + i2);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:4|(4:46|47|48|49)(2:6|(2:44|45)(2:8|(3:39|40|(1:42)(1:43))(2:10|(3:34|35|(1:37)(1:38))(2:12|(5:27|28|29|30|31)(2:14|(2:18|19))))))|20|21|23|19|2) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b0, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b1, code lost:
    
        r3.printStackTrace();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public gov.nist.javax.sip.message.SIPRequest createSIPRequest(gov.nist.javax.sip.header.RequestLine r7, boolean r8) {
        /*
            r6 = this;
            gov.nist.javax.sip.message.SIPRequest r0 = new gov.nist.javax.sip.message.SIPRequest
            r0.<init>()
            r0.requestLine = r7
            java.util.Iterator r1 = r6.getHeaders()
        Lb:
            boolean r2 = r1.getHasNext()
            if (r2 == 0) goto Lb6
            java.lang.Object r2 = r1.next()
            gov.nist.javax.sip.header.SIPHeader r2 = (gov.nist.javax.sip.header.SIPHeader) r2
            boolean r3 = r2 instanceof gov.nist.javax.sip.header.CSeq
            r4 = 0
            if (r3 == 0) goto L2e
            java.lang.Object r3 = r2.clone()
            gov.nist.javax.sip.header.CSeq r3 = (gov.nist.javax.sip.header.CSeq) r3
            r2 = r3
            java.lang.String r5 = r7.getMethod()     // Catch: java.text.ParseException -> L2b
            r3.setMethod(r5)     // Catch: java.text.ParseException -> L2b
            goto L2c
        L2b:
            r5 = move-exception
        L2c:
            goto Lac
        L2e:
            boolean r3 = r2 instanceof gov.nist.javax.sip.header.ViaList
            if (r3 == 0) goto L49
            r3 = r2
            gov.nist.javax.sip.header.ViaList r3 = (gov.nist.javax.sip.header.ViaList) r3
            gov.nist.javax.sip.header.SIPHeader r3 = r3.getFirst()
            gov.nist.javax.sip.header.Via r3 = (gov.nist.javax.sip.header.Via) r3
            java.lang.Object r3 = r3.clone()
            gov.nist.javax.sip.header.Via r3 = (gov.nist.javax.sip.header.Via) r3
            java.lang.String r5 = "branch"
            r3.removeParameter(r5)
            r2 = r3
            goto Lac
        L49:
            boolean r3 = r2 instanceof gov.nist.javax.sip.header.To
            if (r3 == 0) goto L6d
            r3 = r2
            gov.nist.javax.sip.header.To r3 = (gov.nist.javax.sip.header.To) r3
            if (r8 == 0) goto L5f
            gov.nist.javax.sip.header.From r5 = new gov.nist.javax.sip.header.From
            r5.<init>(r3)
            r2 = r5
            r5 = r2
            gov.nist.javax.sip.header.From r5 = (gov.nist.javax.sip.header.From) r5
            r5.removeTag()
            goto L6c
        L5f:
            java.lang.Object r5 = r3.clone()
            r2 = r5
            gov.nist.javax.sip.header.SIPHeader r2 = (gov.nist.javax.sip.header.SIPHeader) r2
            r5 = r2
            gov.nist.javax.sip.header.To r5 = (gov.nist.javax.sip.header.To) r5
            r5.removeTag()
        L6c:
            goto Lac
        L6d:
            boolean r3 = r2 instanceof gov.nist.javax.sip.header.From
            if (r3 == 0) goto L91
            r3 = r2
            gov.nist.javax.sip.header.From r3 = (gov.nist.javax.sip.header.From) r3
            if (r8 == 0) goto L83
            gov.nist.javax.sip.header.To r5 = new gov.nist.javax.sip.header.To
            r5.<init>(r3)
            r2 = r5
            r5 = r2
            gov.nist.javax.sip.header.To r5 = (gov.nist.javax.sip.header.To) r5
            r5.removeTag()
            goto L90
        L83:
            java.lang.Object r5 = r3.clone()
            r2 = r5
            gov.nist.javax.sip.header.SIPHeader r2 = (gov.nist.javax.sip.header.SIPHeader) r2
            r5 = r2
            gov.nist.javax.sip.header.From r5 = (gov.nist.javax.sip.header.From) r5
            r5.removeTag()
        L90:
            goto Lac
        L91:
            boolean r3 = r2 instanceof gov.nist.javax.sip.header.ContentLength
            if (r3 == 0) goto La2
            java.lang.Object r3 = r2.clone()
            gov.nist.javax.sip.header.ContentLength r3 = (gov.nist.javax.sip.header.ContentLength) r3
            r3.setContentLength(r4)     // Catch: javax.sip.InvalidArgumentException -> L9f
            goto La0
        L9f:
            r5 = move-exception
        La0:
            r2 = r3
        La1:
            goto Lac
        La2:
            boolean r3 = r2 instanceof gov.nist.javax.sip.header.CallID
            if (r3 != 0) goto La1
            boolean r3 = r2 instanceof gov.nist.javax.sip.header.MaxForwards
            if (r3 != 0) goto La1
            goto Lb
        Lac:
            r0.attachHeader(r2, r4)     // Catch: gov.nist.javax.sip.message.SIPDuplicateHeaderException -> Lb0
            goto Lb4
        Lb0:
            r3 = move-exception
            r3.printStackTrace()
        Lb4:
            goto Lb
        Lb6:
            javax.sip.header.UserAgentHeader r2 = gov.nist.javax.sip.message.MessageFactoryImpl.getDefaultUserAgentHeader()
            if (r2 == 0) goto Lc3
            javax.sip.header.UserAgentHeader r2 = gov.nist.javax.sip.message.MessageFactoryImpl.getDefaultUserAgentHeader()
            r0.setHeader(r2)
        Lc3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: gov.nist.javax.sip.message.SIPRequest.createSIPRequest(gov.nist.javax.sip.header.RequestLine, boolean):gov.nist.javax.sip.message.SIPRequest");
    }

    @Override // gov.nist.javax.sip.message.SIPMessage, gov.nist.javax.sip.message.MessageObject, gov.nist.core.GenericObject
    public String debugDump() {
        String debugDump = super.debugDump();
        this.stringRepresentation = "";
        sprint(SIPRequest.class.getName());
        sprint("{");
        if (this.requestLine != null) {
            sprint(this.requestLine.debugDump());
        }
        sprint(debugDump);
        sprint("}");
        return this.stringRepresentation;
    }

    @Override // gov.nist.javax.sip.message.SIPMessage, gov.nist.javax.sip.message.MessageObject, gov.nist.core.GenericObject
    public String encode() {
        if (this.requestLine == null) {
            return isNullRequest() ? "\r\n\r\n" : super.encode();
        }
        setRequestLineDefaults();
        return this.requestLine.encode() + super.encode();
    }

    @Override // gov.nist.javax.sip.message.SIPMessage
    public byte[] encodeAsBytes(String str) {
        if (isNullRequest()) {
            return "\r\n\r\n".getBytes();
        }
        if (this.requestLine == null) {
            return new byte[0];
        }
        byte[] bArr = null;
        if (this.requestLine != null) {
            try {
                bArr = this.requestLine.encode().getBytes("UTF-8");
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
        if (this.requestLine == null) {
            return isNullRequest() ? "\r\n\r\n" : super.encodeSIPHeaders();
        }
        setRequestLineDefaults();
        return this.requestLine.encode() + super.encodeSIPHeaders();
    }

    @Override // gov.nist.javax.sip.message.SIPMessage, gov.nist.core.GenericObject
    public boolean equals(Object obj) {
        return getClass().equals(obj.getClass()) && this.requestLine.equals(((SIPRequest) obj).requestLine) && super.equals(obj);
    }

    @Override // gov.nist.javax.sip.message.SIPMessage
    public String getDialogId(boolean z) {
        StringBuffer stringBuffer = new StringBuffer(((CallID) getCallId()).getCallId());
        From from = (From) getFrom();
        To to = (To) getTo();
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
        From from = (From) getFrom();
        StringBuffer stringBuffer = new StringBuffer(((CallID) getCallId()).getCallId());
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
        if (this.requestLine == null) {
            return null;
        }
        return this.requestLine.encode();
    }

    public Object getInviteTransaction() {
        return this.inviteTransaction;
    }

    public String getMergeId() {
        String fromTag = getFromTag();
        String cSeq = this.cSeqHeader.toString();
        String callId = this.callIdHeader.getCallId();
        String uri = getRequestURI().toString();
        if (fromTag != null) {
            return new StringBuffer().append(uri).append(":").append(fromTag).append(":").append(cSeq).append(":").append(callId).toString();
        }
        return null;
    }

    @Override // gov.nist.javax.sip.message.SIPMessage
    public LinkedList getMessageAsEncodedStrings() {
        LinkedList<String> messageAsEncodedStrings = super.getMessageAsEncodedStrings();
        if (this.requestLine != null) {
            setRequestLineDefaults();
            messageAsEncodedStrings.addFirst(this.requestLine.encode());
        }
        return messageAsEncodedStrings;
    }

    public Object getMessageChannel() {
        return this.messageChannel;
    }

    @Override // javax.sip.message.Request
    public String getMethod() {
        if (this.requestLine == null) {
            return null;
        }
        return this.requestLine.getMethod();
    }

    public RequestLine getRequestLine() {
        return this.requestLine;
    }

    @Override // javax.sip.message.Request
    public URI getRequestURI() {
        if (this.requestLine == null) {
            return null;
        }
        return this.requestLine.getUri();
    }

    @Override // gov.nist.javax.sip.message.SIPMessage, javax.sip.message.Message
    public String getSIPVersion() {
        return this.requestLine.getSipVersion();
    }

    public Object getTransaction() {
        return this.transactionPointer;
    }

    public String getViaHost() {
        return getViaHeaders().getFirst().getHost();
    }

    public int getViaPort() {
        Via first = getViaHeaders().getFirst();
        if (first.hasPort()) {
            return first.getPort();
        }
        return 5060;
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
        SIPRequest sIPRequest = (SIPRequest) obj;
        RequestLine requestLine = sIPRequest.requestLine;
        if (this.requestLine != null || requestLine == null) {
            return this.requestLine == requestLine ? super.match(obj) : this.requestLine.match(sIPRequest.requestLine) && super.match(obj);
        }
        return false;
    }

    protected void setDefaults() {
        String method;
        GenericURI uri;
        if (this.requestLine == null || (method = this.requestLine.getMethod()) == null || (uri = this.requestLine.getUri()) == null) {
            return;
        }
        if ((method.compareTo("REGISTER") == 0 || method.compareTo("INVITE") == 0) && (uri instanceof SipUri)) {
            SipUri sipUri = (SipUri) uri;
            sipUri.setUserParam("ip");
            try {
                sipUri.setTransportParam("udp");
            } catch (ParseException e2) {
            }
        }
    }

    public void setInviteTransaction(Object obj) {
        this.inviteTransaction = obj;
    }

    public void setMessageChannel(Object obj) {
        this.messageChannel = obj;
    }

    @Override // javax.sip.message.Request
    public void setMethod(String str) {
        if (str == null) {
            throw new IllegalArgumentException("null method");
        }
        if (this.requestLine == null) {
            this.requestLine = new RequestLine();
        }
        String cannonicalName = getCannonicalName(str);
        this.requestLine.setMethod(cannonicalName);
        if (this.cSeqHeader != null) {
            try {
                this.cSeqHeader.setMethod(cannonicalName);
            } catch (ParseException e2) {
            }
        }
    }

    public void setRequestLine(RequestLine requestLine) {
        this.requestLine = requestLine;
    }

    protected void setRequestLineDefaults() {
        CSeq cSeq;
        if (this.requestLine.getMethod() != null || (cSeq = (CSeq) getCSeq()) == null) {
            return;
        }
        this.requestLine.setMethod(getCannonicalName(cSeq.getMethod()));
    }

    @Override // javax.sip.message.Request
    public void setRequestURI(URI uri) {
        if (uri == null) {
            throw new NullPointerException("Null request URI");
        }
        if (this.requestLine == null) {
            this.requestLine = new RequestLine();
        }
        this.requestLine.setUri((GenericURI) uri);
        this.nullRequest = false;
    }

    @Override // gov.nist.javax.sip.message.SIPMessage, javax.sip.message.Message
    public void setSIPVersion(String str) throws ParseException {
        if (str == null || !str.equalsIgnoreCase(SIPConstants.SIP_VERSION_STRING)) {
            throw new ParseException("sipVersion", 0);
        }
        this.requestLine.setSipVersion(str);
    }

    public void setTransaction(Object obj) {
        this.transactionPointer = obj;
    }

    @Override // gov.nist.javax.sip.message.SIPMessage, javax.sip.message.Message
    public String toString() {
        return encode();
    }
}
