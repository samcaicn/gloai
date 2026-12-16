package gov.nist.javax.sip.message;

import android.provider.Downloads;
import gov.nist.core.InternalErrorHandler;
import gov.nist.core.Separators;
import gov.nist.javax.sip.SIPConstants;
import gov.nist.javax.sip.Utils;
import gov.nist.javax.sip.header.AlertInfo;
import gov.nist.javax.sip.header.Authorization;
import gov.nist.javax.sip.header.CSeq;
import gov.nist.javax.sip.header.CallID;
import gov.nist.javax.sip.header.Contact;
import gov.nist.javax.sip.header.ContactList;
import gov.nist.javax.sip.header.ContentLength;
import gov.nist.javax.sip.header.ContentType;
import gov.nist.javax.sip.header.ErrorInfo;
import gov.nist.javax.sip.header.ErrorInfoList;
import gov.nist.javax.sip.header.From;
import gov.nist.javax.sip.header.InReplyTo;
import gov.nist.javax.sip.header.MaxForwards;
import gov.nist.javax.sip.header.Priority;
import gov.nist.javax.sip.header.ProxyAuthenticate;
import gov.nist.javax.sip.header.ProxyAuthorization;
import gov.nist.javax.sip.header.ProxyRequire;
import gov.nist.javax.sip.header.ProxyRequireList;
import gov.nist.javax.sip.header.RSeq;
import gov.nist.javax.sip.header.RecordRouteList;
import gov.nist.javax.sip.header.RetryAfter;
import gov.nist.javax.sip.header.Route;
import gov.nist.javax.sip.header.RouteList;
import gov.nist.javax.sip.header.SIPETag;
import gov.nist.javax.sip.header.SIPHeader;
import gov.nist.javax.sip.header.SIPHeaderList;
import gov.nist.javax.sip.header.SIPHeaderNamesCache;
import gov.nist.javax.sip.header.SIPIfMatch;
import gov.nist.javax.sip.header.Server;
import gov.nist.javax.sip.header.Subject;
import gov.nist.javax.sip.header.To;
import gov.nist.javax.sip.header.Unsupported;
import gov.nist.javax.sip.header.UserAgent;
import gov.nist.javax.sip.header.Via;
import gov.nist.javax.sip.header.ViaList;
import gov.nist.javax.sip.header.WWWAuthenticate;
import gov.nist.javax.sip.header.Warning;
import gov.nist.javax.sip.parser.ParserFactory;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.text.ParseException;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.sip.InvalidArgumentException;
import javax.sip.SipException;
import javax.sip.header.CSeqHeader;
import javax.sip.header.CallIdHeader;
import javax.sip.header.ContentDispositionHeader;
import javax.sip.header.ContentEncodingHeader;
import javax.sip.header.ContentLanguageHeader;
import javax.sip.header.ContentLengthHeader;
import javax.sip.header.ContentTypeHeader;
import javax.sip.header.ExpiresHeader;
import javax.sip.header.FromHeader;
import javax.sip.header.Header;
import javax.sip.header.MaxForwardsHeader;
import javax.sip.header.RecordRouteHeader;
import javax.sip.header.ToHeader;
import javax.sip.header.ViaHeader;
import javax.sip.message.Message;
import javax.sip.message.Request;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public abstract class SIPMessage extends MessageObject implements Message, MessageExt {
    protected Object applicationData;
    protected CSeq cSeqHeader;
    protected CallID callIdHeader;
    protected ContentLength contentLengthHeader;
    protected From fromHeader;
    protected MaxForwards maxForwardsHeader;
    private String messageContent;
    private byte[] messageContentBytes;
    private Object messageContentObject;
    protected boolean nullRequest;
    protected int size;
    protected To toHeader;
    private static final String CONTENT_TYPE_LOWERCASE = SIPHeaderNamesCache.toLowerCase("Content-Type");
    private static final String ERROR_LOWERCASE = SIPHeaderNamesCache.toLowerCase("Error-Info");
    private static final String CONTACT_LOWERCASE = SIPHeaderNamesCache.toLowerCase("Contact");
    private static final String VIA_LOWERCASE = SIPHeaderNamesCache.toLowerCase("Via");
    private static final String AUTHORIZATION_LOWERCASE = SIPHeaderNamesCache.toLowerCase("Authorization");
    private static final String ROUTE_LOWERCASE = SIPHeaderNamesCache.toLowerCase("Route");
    private static final String RECORDROUTE_LOWERCASE = SIPHeaderNamesCache.toLowerCase("Record-Route");
    private static final String CONTENT_DISPOSITION_LOWERCASE = SIPHeaderNamesCache.toLowerCase("Content-Disposition");
    private static final String CONTENT_ENCODING_LOWERCASE = SIPHeaderNamesCache.toLowerCase("Content-Encoding");
    private static final String CONTENT_LANGUAGE_LOWERCASE = SIPHeaderNamesCache.toLowerCase("Content-Language");
    private static final String EXPIRES_LOWERCASE = SIPHeaderNamesCache.toLowerCase("Expires");
    private String contentEncodingCharset = MessageFactoryImpl.getDefaultContentEncodingCharset();
    protected LinkedList<String> unrecognizedHeaders = new LinkedList<>();
    protected ConcurrentLinkedQueue<SIPHeader> headers = new ConcurrentLinkedQueue<>();
    private Hashtable<String, SIPHeader> nameTable = new Hashtable<>();

    public SIPMessage() {
        try {
            attachHeader(new ContentLength(0), false);
        } catch (Exception e2) {
        }
    }

    private void attachHeader(SIPHeader sIPHeader) {
        if (sIPHeader == null) {
            throw new IllegalArgumentException("null header!");
        }
        try {
            if ((sIPHeader instanceof SIPHeaderList) && ((SIPHeaderList) sIPHeader).isEmpty()) {
                return;
            }
            attachHeader(sIPHeader, false, false);
        } catch (SIPDuplicateHeaderException e2) {
        }
    }

    private void computeContentLength(Object obj) {
        int i2 = 0;
        if (obj != null) {
            if (obj instanceof String) {
                try {
                    i2 = ((String) obj).getBytes(getCharset()).length;
                } catch (UnsupportedEncodingException e2) {
                    InternalErrorHandler.handleException(e2);
                }
            } else {
                i2 = obj instanceof byte[] ? ((byte[]) obj).length : obj.toString().length();
            }
        }
        try {
            this.contentLengthHeader.setContentLength(i2);
        } catch (InvalidArgumentException e3) {
        }
    }

    private List<SIPHeader> getHeaderList(String str) {
        SIPHeader sIPHeader = this.nameTable.get(SIPHeaderNamesCache.toLowerCase(str));
        if (sIPHeader == null) {
            return null;
        }
        if (sIPHeader instanceof SIPHeaderList) {
            return ((SIPHeaderList) sIPHeader).getHeaderList();
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(sIPHeader);
        return linkedList;
    }

    private Header getHeaderLowerCase(String str) {
        if (str == null) {
            throw new NullPointerException("bad name");
        }
        SIPHeader sIPHeader = this.nameTable.get(str);
        return sIPHeader instanceof SIPHeaderList ? ((SIPHeaderList) sIPHeader).getFirst() : sIPHeader;
    }

    private SIPHeader getSIPHeaderListLowerCase(String str) {
        return this.nameTable.get(str);
    }

    public static boolean isRequestHeader(SIPHeader sIPHeader) {
        return (sIPHeader instanceof AlertInfo) || (sIPHeader instanceof InReplyTo) || (sIPHeader instanceof Authorization) || (sIPHeader instanceof MaxForwards) || (sIPHeader instanceof UserAgent) || (sIPHeader instanceof Priority) || (sIPHeader instanceof ProxyAuthorization) || (sIPHeader instanceof ProxyRequire) || (sIPHeader instanceof ProxyRequireList) || (sIPHeader instanceof Route) || (sIPHeader instanceof RouteList) || (sIPHeader instanceof Subject) || (sIPHeader instanceof SIPIfMatch);
    }

    public static boolean isResponseHeader(SIPHeader sIPHeader) {
        return (sIPHeader instanceof ErrorInfo) || (sIPHeader instanceof ProxyAuthenticate) || (sIPHeader instanceof Server) || (sIPHeader instanceof Unsupported) || (sIPHeader instanceof RetryAfter) || (sIPHeader instanceof Warning) || (sIPHeader instanceof WWWAuthenticate) || (sIPHeader instanceof SIPETag) || (sIPHeader instanceof RSeq);
    }

    @Override // javax.sip.message.Message
    public void addFirst(Header header) throws SipException, NullPointerException {
        if (header == null) {
            throw new NullPointerException("null arg!");
        }
        try {
            attachHeader((SIPHeader) header, false, true);
        } catch (SIPDuplicateHeaderException e2) {
            throw new SipException("Cannot add header - header already exists");
        }
    }

    public void addHeader(String str) {
        String str2 = str.trim() + Separators.RETURN;
        try {
            attachHeader(ParserFactory.createParser(str).parse(), false);
        } catch (ParseException e2) {
            this.unrecognizedHeaders.add(str2);
        }
    }

    @Override // javax.sip.message.Message
    public void addHeader(Header header) {
        SIPHeader sIPHeader = (SIPHeader) header;
        try {
            if (!(header instanceof ViaHeader) && !(header instanceof RecordRouteHeader)) {
                attachHeader(sIPHeader, false, false);
            }
            attachHeader(sIPHeader, false, true);
        } catch (SIPDuplicateHeaderException e2) {
            try {
                if (header instanceof ContentLength) {
                    this.contentLengthHeader.setContentLength(((ContentLength) header).getContentLength());
                }
            } catch (InvalidArgumentException e3) {
            }
        }
    }

    @Override // javax.sip.message.Message
    public void addLast(Header header) throws SipException, NullPointerException {
        if (header == null) {
            throw new NullPointerException("null arg!");
        }
        try {
            attachHeader((SIPHeader) header, false, false);
        } catch (SIPDuplicateHeaderException e2) {
            throw new SipException("Cannot add header - header already exists");
        }
    }

    public void addUnparsed(String str) {
        this.unrecognizedHeaders.add(str);
    }

    public void attachHeader(SIPHeader sIPHeader, boolean z) throws SIPDuplicateHeaderException {
        attachHeader(sIPHeader, z, false);
    }

    public void attachHeader(SIPHeader sIPHeader, boolean z, boolean z2) throws SIPDuplicateHeaderException {
        SIPHeader sIPHeader2;
        if (sIPHeader == null) {
            throw new NullPointerException("null header");
        }
        if (!ListMap.hasList(sIPHeader) || SIPHeaderList.class.isAssignableFrom(sIPHeader.getClass())) {
            sIPHeader2 = sIPHeader;
        } else {
            SIPHeaderList<SIPHeader> list = ListMap.getList(sIPHeader);
            list.add((SIPHeaderList<SIPHeader>) sIPHeader);
            sIPHeader2 = list;
        }
        String lowerCase = SIPHeaderNamesCache.toLowerCase(sIPHeader2.getName());
        if (z) {
            this.nameTable.remove(lowerCase);
        } else if (this.nameTable.containsKey(lowerCase) && !(sIPHeader2 instanceof SIPHeaderList)) {
            if (sIPHeader2 instanceof ContentLength) {
                try {
                    this.contentLengthHeader.setContentLength(((ContentLength) sIPHeader2).getContentLength());
                    return;
                } catch (InvalidArgumentException e2) {
                    return;
                }
            }
            return;
        }
        SIPHeader sIPHeader3 = (SIPHeader) getHeader(sIPHeader.getName());
        if (sIPHeader3 != null) {
            Iterator<SIPHeader> iterator2 = this.headers.iterator2();
            while (iterator2.getHasNext()) {
                if (iterator2.next().equals(sIPHeader3)) {
                    iterator2.remove();
                }
            }
        }
        if (!this.nameTable.containsKey(lowerCase)) {
            this.nameTable.put(lowerCase, sIPHeader2);
            this.headers.add(sIPHeader2);
        } else if (sIPHeader2 instanceof SIPHeaderList) {
            SIPHeaderList sIPHeaderList = (SIPHeaderList) this.nameTable.get(lowerCase);
            if (sIPHeaderList != null) {
                sIPHeaderList.concatenate((SIPHeaderList) sIPHeader2, z2);
            } else {
                this.nameTable.put(lowerCase, sIPHeader2);
            }
        } else {
            this.nameTable.put(lowerCase, sIPHeader2);
        }
        if (sIPHeader2 instanceof From) {
            this.fromHeader = (From) sIPHeader2;
            return;
        }
        if (sIPHeader2 instanceof ContentLength) {
            this.contentLengthHeader = (ContentLength) sIPHeader2;
            return;
        }
        if (sIPHeader2 instanceof To) {
            this.toHeader = (To) sIPHeader2;
            return;
        }
        if (sIPHeader2 instanceof CSeq) {
            this.cSeqHeader = (CSeq) sIPHeader2;
        } else if (sIPHeader2 instanceof CallID) {
            this.callIdHeader = (CallID) sIPHeader2;
        } else if (sIPHeader2 instanceof MaxForwards) {
            this.maxForwardsHeader = (MaxForwards) sIPHeader2;
        }
    }

    @Override // gov.nist.core.GenericObject
    public Object clone() {
        SIPMessage sIPMessage = (SIPMessage) super.clone();
        sIPMessage.nameTable = new Hashtable<>();
        sIPMessage.fromHeader = null;
        sIPMessage.toHeader = null;
        sIPMessage.cSeqHeader = null;
        sIPMessage.callIdHeader = null;
        sIPMessage.contentLengthHeader = null;
        sIPMessage.maxForwardsHeader = null;
        if (this.headers != null) {
            sIPMessage.headers = new ConcurrentLinkedQueue<>();
            Iterator<SIPHeader> iterator2 = this.headers.iterator2();
            while (iterator2.getHasNext()) {
                sIPMessage.attachHeader((SIPHeader) iterator2.next().clone());
            }
        }
        if (this.messageContentBytes != null) {
            sIPMessage.messageContentBytes = (byte[]) this.messageContentBytes.clone();
        }
        if (this.messageContentObject != null) {
            sIPMessage.messageContentObject = makeClone(this.messageContentObject);
        }
        sIPMessage.unrecognizedHeaders = this.unrecognizedHeaders;
        return sIPMessage;
    }

    @Override // gov.nist.javax.sip.message.MessageObject, gov.nist.core.GenericObject
    public String debugDump() {
        this.stringRepresentation = "";
        sprint("SIPMessage:");
        sprint("{");
        try {
            for (Field field : getClass().getDeclaredFields()) {
                Class<?> type = field.getType();
                String name = field.getName();
                if (field.get(this) != null && SIPHeader.class.isAssignableFrom(type) && name.compareTo(Downloads.Impl.RequestHeaders.URI_SEGMENT) != 0) {
                    sprint(name + Separators.EQUALS);
                    sprint(((SIPHeader) field.get(this)).debugDump());
                }
            }
        } catch (Exception e2) {
            InternalErrorHandler.handleException(e2);
        }
        sprint("List of headers : ");
        sprint(this.headers.toString());
        sprint("messageContent = ");
        sprint("{");
        sprint(this.messageContent);
        sprint("}");
        if (getContent() != null) {
            sprint(getContent().toString());
        }
        sprint("}");
        return this.stringRepresentation;
    }

    @Override // gov.nist.javax.sip.message.MessageObject, gov.nist.core.GenericObject
    public String encode() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<SIPHeader> iterator2 = this.headers.iterator2();
        while (iterator2.getHasNext()) {
            SIPHeader next = iterator2.next();
            if (!(next instanceof ContentLength)) {
                stringBuffer.append(next.encode());
            }
        }
        Iterator<String> it = this.unrecognizedHeaders.iterator2();
        while (it.getHasNext()) {
            stringBuffer.append(it.next()).append(Separators.NEWLINE);
        }
        stringBuffer.append(this.contentLengthHeader.encode()).append(Separators.NEWLINE);
        if (this.messageContentObject != null) {
            stringBuffer.append(getContent().toString());
        } else if (this.messageContent != null || this.messageContentBytes != null) {
            String str = null;
            try {
                str = this.messageContent != null ? this.messageContent : new String(this.messageContentBytes, getCharset());
            } catch (UnsupportedEncodingException e2) {
                InternalErrorHandler.handleException(e2);
            }
            stringBuffer.append(str);
        }
        return stringBuffer.toString();
    }

    public byte[] encodeAsBytes(String str) {
        if ((this instanceof SIPRequest) && ((SIPRequest) this).isNullRequest()) {
            return "\r\n\r\n".getBytes();
        }
        try {
            ((ViaHeader) getHeader("Via")).setTransport(str);
        } catch (ParseException e2) {
            InternalErrorHandler.handleException(e2);
        }
        StringBuffer stringBuffer = new StringBuffer();
        synchronized (this.headers) {
            Iterator<SIPHeader> iterator2 = this.headers.iterator2();
            while (iterator2.getHasNext()) {
                SIPHeader next = iterator2.next();
                if (!(next instanceof ContentLength)) {
                    next.encode(stringBuffer);
                }
            }
        }
        this.contentLengthHeader.encode(stringBuffer);
        stringBuffer.append(Separators.NEWLINE);
        byte[] rawContent = getRawContent();
        if (rawContent == null) {
            try {
                return stringBuffer.toString().getBytes(getCharset());
            } catch (UnsupportedEncodingException e3) {
                InternalErrorHandler.handleException(e3);
                return null;
            }
        }
        byte[] bArr = null;
        try {
            bArr = stringBuffer.toString().getBytes(getCharset());
        } catch (UnsupportedEncodingException e4) {
            InternalErrorHandler.handleException(e4);
        }
        byte[] bArr2 = new byte[bArr.length + rawContent.length];
        System.arraycopy((Object) bArr, 0, (Object) bArr2, 0, bArr.length);
        System.arraycopy((Object) rawContent, 0, (Object) bArr2, bArr.length, rawContent.length);
        return bArr2;
    }

    public abstract String encodeMessage();

    /* JADX INFO: Access modifiers changed from: protected */
    public String encodeSIPHeaders() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<SIPHeader> iterator2 = this.headers.iterator2();
        while (iterator2.getHasNext()) {
            SIPHeader next = iterator2.next();
            if (!(next instanceof ContentLength)) {
                next.encode(stringBuffer);
            }
        }
        return this.contentLengthHeader.encode(stringBuffer).append(Separators.NEWLINE).toString();
    }

    @Override // gov.nist.core.GenericObject
    public boolean equals(Object obj) {
        if (!obj.getClass().equals(getClass())) {
            return false;
        }
        SIPMessage sIPMessage = (SIPMessage) obj;
        if (this.nameTable.size() != sIPMessage.nameTable.size()) {
            return false;
        }
        for (SIPHeader sIPHeader : this.nameTable.values()) {
            SIPHeader sIPHeader2 = sIPMessage.nameTable.get(SIPHeaderNamesCache.toLowerCase(sIPHeader.getName()));
            if (sIPHeader2 == null || !sIPHeader2.equals(sIPHeader)) {
                return false;
            }
        }
        return true;
    }

    @Override // javax.sip.message.Message
    public Object getApplicationData() {
        return this.applicationData;
    }

    public Authorization getAuthorization() {
        return (Authorization) getHeaderLowerCase(AUTHORIZATION_LOWERCASE);
    }

    public CSeqHeader getCSeq() {
        return this.cSeqHeader;
    }

    @Override // gov.nist.javax.sip.message.MessageExt
    public CSeqHeader getCSeqHeader() {
        return this.cSeqHeader;
    }

    public CallIdHeader getCallId() {
        return this.callIdHeader;
    }

    @Override // gov.nist.javax.sip.message.MessageExt
    public CallIdHeader getCallIdHeader() {
        return this.callIdHeader;
    }

    protected final String getCharset() {
        String charset;
        ContentType contentTypeHeader = getContentTypeHeader();
        if (contentTypeHeader != null && (charset = contentTypeHeader.getCharset()) != null) {
            return charset;
        }
        return this.contentEncodingCharset;
    }

    public Contact getContactHeader() {
        ContactList contactHeaders = getContactHeaders();
        if (contactHeaders != null) {
            return contactHeaders.getFirst();
        }
        return null;
    }

    public ContactList getContactHeaders() {
        return (ContactList) getSIPHeaderListLowerCase(CONTACT_LOWERCASE);
    }

    @Override // javax.sip.message.Message
    public Object getContent() {
        if (this.messageContentObject != null) {
            return this.messageContentObject;
        }
        if (this.messageContent != null) {
            return this.messageContent;
        }
        if (this.messageContentBytes != null) {
            return this.messageContentBytes;
        }
        return null;
    }

    @Override // javax.sip.message.Message
    public ContentDispositionHeader getContentDisposition() {
        return (ContentDispositionHeader) getHeaderLowerCase(CONTENT_DISPOSITION_LOWERCASE);
    }

    @Override // javax.sip.message.Message
    public ContentEncodingHeader getContentEncoding() {
        return (ContentEncodingHeader) getHeaderLowerCase(CONTENT_ENCODING_LOWERCASE);
    }

    @Override // javax.sip.message.Message
    public ContentLanguageHeader getContentLanguage() {
        return (ContentLanguageHeader) getHeaderLowerCase(CONTENT_LANGUAGE_LOWERCASE);
    }

    @Override // javax.sip.message.Message
    public ContentLengthHeader getContentLength() {
        return this.contentLengthHeader;
    }

    @Override // gov.nist.javax.sip.message.MessageExt
    public ContentLengthHeader getContentLengthHeader() {
        return getContentLength();
    }

    @Override // gov.nist.javax.sip.message.MessageExt
    public ContentType getContentTypeHeader() {
        return (ContentType) getHeaderLowerCase(CONTENT_TYPE_LOWERCASE);
    }

    public abstract String getDialogId(boolean z);

    public ErrorInfoList getErrorInfoHeaders() {
        return (ErrorInfoList) getSIPHeaderListLowerCase(ERROR_LOWERCASE);
    }

    @Override // javax.sip.message.Message
    public ExpiresHeader getExpires() {
        return (ExpiresHeader) getHeaderLowerCase(EXPIRES_LOWERCASE);
    }

    @Override // gov.nist.javax.sip.message.MessageExt
    public abstract String getFirstLine();

    public FromHeader getFrom() {
        return this.fromHeader;
    }

    @Override // gov.nist.javax.sip.message.MessageExt
    public FromHeader getFromHeader() {
        return this.fromHeader;
    }

    public String getFromTag() {
        if (this.fromHeader == null) {
            return null;
        }
        return this.fromHeader.getTag();
    }

    @Override // javax.sip.message.Message
    public Header getHeader(String str) {
        return getHeaderLowerCase(SIPHeaderNamesCache.toLowerCase(str));
    }

    public String getHeaderAsFormattedString(String str) {
        String lowerCase = str.toLowerCase();
        return this.nameTable.containsKey(lowerCase) ? this.nameTable.get(lowerCase).toString() : getHeader(str).toString();
    }

    @Override // javax.sip.message.Message
    public ListIterator<String> getHeaderNames() {
        Iterator<SIPHeader> iterator2 = this.headers.iterator2();
        LinkedList linkedList = new LinkedList();
        while (iterator2.getHasNext()) {
            linkedList.add(iterator2.next().getName());
        }
        return linkedList.listIterator();
    }

    public Iterator<SIPHeader> getHeaders() {
        return this.headers.iterator2();
    }

    @Override // javax.sip.message.Message
    public ListIterator<SIPHeader> getHeaders(String str) {
        if (str == null) {
            throw new NullPointerException("null headerName");
        }
        SIPHeader sIPHeader = this.nameTable.get(SIPHeaderNamesCache.toLowerCase(str));
        return sIPHeader == null ? new LinkedList().listIterator() : sIPHeader instanceof SIPHeaderList ? ((SIPHeaderList) sIPHeader).listIterator() : new HeaderIterator(this, sIPHeader);
    }

    public MaxForwardsHeader getMaxForwards() {
        return this.maxForwardsHeader;
    }

    public LinkedList<String> getMessageAsEncodedStrings() {
        LinkedList<String> linkedList = new LinkedList<>();
        Iterator<SIPHeader> iterator2 = this.headers.iterator2();
        while (iterator2.getHasNext()) {
            SIPHeader next = iterator2.next();
            if (next instanceof SIPHeaderList) {
                linkedList.addAll(((SIPHeaderList) next).getHeadersAsEncodedStrings());
            } else {
                linkedList.add(next.encode());
            }
        }
        return linkedList;
    }

    public String getMessageContent() throws UnsupportedEncodingException {
        if (this.messageContent == null && this.messageContentBytes == null) {
            return null;
        }
        if (this.messageContent == null) {
            this.messageContent = new String(this.messageContentBytes, getCharset());
        }
        return this.messageContent;
    }

    @Override // gov.nist.javax.sip.message.MessageExt
    public MultipartMimeContent getMultipartMimeContent() throws ParseException {
        if (this.contentLengthHeader.getContentLength() == 0) {
            return null;
        }
        MultipartMimeContentImpl multipartMimeContentImpl = new MultipartMimeContentImpl(getContentTypeHeader());
        try {
            multipartMimeContentImpl.createContentList(new String(getRawContent(), getCharset()));
            return multipartMimeContentImpl;
        } catch (UnsupportedEncodingException e2) {
            InternalErrorHandler.handleException(e2);
            return null;
        }
    }

    @Override // javax.sip.message.Message
    public byte[] getRawContent() {
        try {
            if (this.messageContentBytes == null) {
                if (this.messageContentObject != null) {
                    this.messageContentBytes = this.messageContentObject.toString().getBytes(getCharset());
                } else if (this.messageContent != null) {
                    this.messageContentBytes = this.messageContent.getBytes(getCharset());
                }
            }
            return this.messageContentBytes;
        } catch (UnsupportedEncodingException e2) {
            InternalErrorHandler.handleException(e2);
            return null;
        }
    }

    public RecordRouteList getRecordRouteHeaders() {
        return (RecordRouteList) getSIPHeaderListLowerCase(RECORDROUTE_LOWERCASE);
    }

    public RouteList getRouteHeaders() {
        return (RouteList) getSIPHeaderListLowerCase(ROUTE_LOWERCASE);
    }

    @Override // javax.sip.message.Message
    public abstract String getSIPVersion();

    public int getSize() {
        return this.size;
    }

    public ToHeader getTo() {
        return this.toHeader;
    }

    @Override // gov.nist.javax.sip.message.MessageExt
    public ToHeader getToHeader() {
        return this.toHeader;
    }

    public String getToTag() {
        if (this.toHeader == null) {
            return null;
        }
        return this.toHeader.getTag();
    }

    public Via getTopmostVia() {
        if (getViaHeaders() == null) {
            return null;
        }
        return getViaHeaders().getFirst();
    }

    @Override // gov.nist.javax.sip.message.MessageExt
    public ViaHeader getTopmostViaHeader() {
        return getTopmostVia();
    }

    public String getTransactionId() {
        Via first = getViaHeaders().isEmpty() ? null : getViaHeaders().getFirst();
        if (first != null && first.getBranch() != null && first.getBranch().toUpperCase().startsWith(SIPConstants.BRANCH_MAGIC_COOKIE_UPPER_CASE)) {
            return getCSeq().getMethod().equals(Request.CANCEL) ? (first.getBranch() + ":" + getCSeq().getMethod()).toLowerCase() : first.getBranch().toLowerCase();
        }
        StringBuffer stringBuffer = new StringBuffer();
        From from = (From) getFrom();
        if (from.hasTag()) {
            stringBuffer.append(from.getTag()).append("-");
        }
        stringBuffer.append(this.callIdHeader.getCallId()).append("-");
        stringBuffer.append(this.cSeqHeader.getSequenceNumber()).append("-").append(this.cSeqHeader.getMethod());
        if (first != null) {
            stringBuffer.append("-").append(first.getSentBy().encode());
            if (!first.getSentBy().hasPort()) {
                stringBuffer.append("-").append(5060);
            }
        }
        if (getCSeq().getMethod().equals(Request.CANCEL)) {
            stringBuffer.append(Request.CANCEL);
        }
        return stringBuffer.toString().toLowerCase().replace(":", "-").replace(Separators.AT, "-") + Utils.getSignature();
    }

    @Override // javax.sip.message.Message
    public ListIterator<String> getUnrecognizedHeaders() {
        return this.unrecognizedHeaders.listIterator();
    }

    public ViaList getViaHeaders() {
        return (ViaList) getSIPHeaderListLowerCase(VIA_LOWERCASE);
    }

    public boolean hasContent() {
        return (this.messageContent == null && this.messageContentBytes == null) ? false : true;
    }

    public boolean hasFromTag() {
        return (this.fromHeader == null || this.fromHeader.getTag() == null) ? false : true;
    }

    public boolean hasHeader(String str) {
        return this.nameTable.containsKey(SIPHeaderNamesCache.toLowerCase(str));
    }

    public boolean hasToTag() {
        return (this.toHeader == null || this.toHeader.getTag() == null) ? false : true;
    }

    @Override // javax.sip.message.Message
    public int hashCode() {
        if (this.callIdHeader != null) {
            return this.callIdHeader.getCallId().hashCode();
        }
        throw new RuntimeException("Invalid message! Cannot compute hashcode! call-id header is missing !");
    }

    public boolean isNullRequest() {
        return this.nullRequest;
    }

    @Override // gov.nist.core.GenericObject
    public boolean match(Object obj) {
        if (obj == null) {
            return true;
        }
        if (!obj.getClass().equals(getClass())) {
            return false;
        }
        Iterator<SIPHeader> headers = ((SIPMessage) obj).getHeaders();
        while (headers.getHasNext()) {
            SIPHeader next = headers.next();
            List<SIPHeader> headerList = getHeaderList(next.getHeaderName());
            if (headerList == null || headerList.size() == 0) {
                return false;
            }
            if (next instanceof SIPHeaderList) {
                ListIterator listIterator = ((SIPHeaderList) next).listIterator();
                while (listIterator.getHasNext()) {
                    SIPHeader sIPHeader = (SIPHeader) listIterator.next();
                    if (!(sIPHeader instanceof ContentLength)) {
                        ListIterator<SIPHeader> listIterator2 = headerList.listIterator();
                        boolean z = false;
                        while (true) {
                            if (!listIterator2.getHasNext()) {
                                break;
                            }
                            if (listIterator2.next().match(sIPHeader)) {
                                z = true;
                                break;
                            }
                        }
                        if (!z) {
                            return false;
                        }
                    }
                }
            } else {
                ListIterator<SIPHeader> listIterator3 = headerList.listIterator();
                boolean z2 = false;
                while (true) {
                    if (!listIterator3.getHasNext()) {
                        break;
                    }
                    if (listIterator3.next().match(next)) {
                        z2 = true;
                        break;
                    }
                }
                if (!z2) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // gov.nist.core.GenericObject
    public void merge(Object obj) {
        if (!obj.getClass().equals(getClass())) {
            throw new IllegalArgumentException("Bad class " + ((Object) obj.getClass()));
        }
        for (Object obj2 : ((SIPMessage) obj).headers.toArray()) {
            SIPHeader sIPHeader = (SIPHeader) obj2;
            List<SIPHeader> headerList = getHeaderList(sIPHeader.getHeaderName());
            if (headerList == null) {
                attachHeader(sIPHeader);
            } else {
                ListIterator<SIPHeader> listIterator = headerList.listIterator();
                while (listIterator.getHasNext()) {
                    listIterator.next().merge(sIPHeader);
                }
            }
        }
    }

    @Override // javax.sip.message.Message
    public void removeContent() {
        this.messageContent = null;
        this.messageContentBytes = null;
        this.messageContentObject = null;
        try {
            this.contentLengthHeader.setContentLength(0);
        } catch (InvalidArgumentException e2) {
        }
    }

    @Override // javax.sip.message.Message
    public void removeFirst(String str) throws NullPointerException {
        if (str == null) {
            throw new NullPointerException("Null argument Provided!");
        }
        removeHeader(str, true);
    }

    @Override // javax.sip.message.Message
    public void removeHeader(String str) {
        if (str == null) {
            throw new NullPointerException("null arg");
        }
        String lowerCase = SIPHeaderNamesCache.toLowerCase(str);
        SIPHeader remove = this.nameTable.remove(lowerCase);
        if (remove == null) {
            return;
        }
        if (remove instanceof From) {
            this.fromHeader = null;
        } else if (remove instanceof To) {
            this.toHeader = null;
        } else if (remove instanceof CSeq) {
            this.cSeqHeader = null;
        } else if (remove instanceof CallID) {
            this.callIdHeader = null;
        } else if (remove instanceof MaxForwards) {
            this.maxForwardsHeader = null;
        } else if (remove instanceof ContentLength) {
            this.contentLengthHeader = null;
        }
        Iterator<SIPHeader> iterator2 = this.headers.iterator2();
        while (iterator2.getHasNext()) {
            if (iterator2.next().getName().equalsIgnoreCase(lowerCase)) {
                iterator2.remove();
            }
        }
    }

    public void removeHeader(String str, boolean z) {
        String lowerCase = SIPHeaderNamesCache.toLowerCase(str);
        SIPHeader sIPHeader = this.nameTable.get(lowerCase);
        if (sIPHeader == null) {
            return;
        }
        if (sIPHeader instanceof SIPHeaderList) {
            SIPHeaderList sIPHeaderList = (SIPHeaderList) sIPHeader;
            if (z) {
                sIPHeaderList.removeFirst();
            } else {
                sIPHeaderList.removeLast();
            }
            if (sIPHeaderList.isEmpty()) {
                Iterator<SIPHeader> iterator2 = this.headers.iterator2();
                while (iterator2.getHasNext()) {
                    if (iterator2.next().getName().equalsIgnoreCase(lowerCase)) {
                        iterator2.remove();
                    }
                }
                this.nameTable.remove(lowerCase);
                return;
            }
            return;
        }
        this.nameTable.remove(lowerCase);
        if (sIPHeader instanceof From) {
            this.fromHeader = null;
        } else if (sIPHeader instanceof To) {
            this.toHeader = null;
        } else if (sIPHeader instanceof CSeq) {
            this.cSeqHeader = null;
        } else if (sIPHeader instanceof CallID) {
            this.callIdHeader = null;
        } else if (sIPHeader instanceof MaxForwards) {
            this.maxForwardsHeader = null;
        } else if (sIPHeader instanceof ContentLength) {
            this.contentLengthHeader = null;
        }
        Iterator<SIPHeader> iterator22 = this.headers.iterator2();
        while (iterator22.getHasNext()) {
            if (iterator22.next().getName().equalsIgnoreCase(str)) {
                iterator22.remove();
            }
        }
    }

    @Override // javax.sip.message.Message
    public void removeLast(String str) {
        if (str == null) {
            throw new NullPointerException("Null argument Provided!");
        }
        removeHeader(str, false);
    }

    @Override // javax.sip.message.Message
    public void setApplicationData(Object obj) {
        this.applicationData = obj;
    }

    public void setCSeq(CSeqHeader cSeqHeader) {
        setHeader(cSeqHeader);
    }

    public void setCallId(String str) throws ParseException {
        if (this.callIdHeader == null) {
            setHeader(new CallID());
        }
        this.callIdHeader.setCallId(str);
    }

    public void setCallId(CallIdHeader callIdHeader) {
        setHeader(callIdHeader);
    }

    @Override // javax.sip.message.Message
    public void setContent(Object obj, ContentTypeHeader contentTypeHeader) throws ParseException {
        if (obj == null) {
            throw new NullPointerException("null content");
        }
        setHeader(contentTypeHeader);
        this.messageContent = null;
        this.messageContentBytes = null;
        this.messageContentObject = null;
        if (obj instanceof String) {
            this.messageContent = (String) obj;
        } else if (obj instanceof byte[]) {
            this.messageContentBytes = (byte[]) obj;
        } else {
            this.messageContentObject = obj;
        }
        computeContentLength(obj);
    }

    @Override // javax.sip.message.Message
    public void setContentDisposition(ContentDispositionHeader contentDispositionHeader) {
        setHeader(contentDispositionHeader);
    }

    @Override // javax.sip.message.Message
    public void setContentEncoding(ContentEncodingHeader contentEncodingHeader) {
        setHeader(contentEncodingHeader);
    }

    @Override // javax.sip.message.Message
    public void setContentLanguage(ContentLanguageHeader contentLanguageHeader) {
        setHeader(contentLanguageHeader);
    }

    @Override // javax.sip.message.Message
    public void setContentLength(ContentLengthHeader contentLengthHeader) {
        try {
            this.contentLengthHeader.setContentLength(contentLengthHeader.getContentLength());
        } catch (InvalidArgumentException e2) {
        }
    }

    @Override // javax.sip.message.Message
    public void setExpires(ExpiresHeader expiresHeader) {
        setHeader(expiresHeader);
    }

    public void setFrom(FromHeader fromHeader) {
        setHeader(fromHeader);
    }

    public void setFromTag(String str) {
        try {
            this.fromHeader.setTag(str);
        } catch (ParseException e2) {
        }
    }

    public void setHeader(SIPHeaderList<Via> sIPHeaderList) {
        setHeader((Header) sIPHeaderList);
    }

    @Override // javax.sip.message.Message
    public void setHeader(Header header) {
        SIPHeader sIPHeader = (SIPHeader) header;
        if (sIPHeader == null) {
            throw new IllegalArgumentException("null header!");
        }
        try {
            if ((sIPHeader instanceof SIPHeaderList) && ((SIPHeaderList) sIPHeader).isEmpty()) {
                return;
            }
            removeHeader(sIPHeader.getHeaderName());
            attachHeader(sIPHeader, true, false);
        } catch (SIPDuplicateHeaderException e2) {
            InternalErrorHandler.handleException(e2);
        }
    }

    public void setHeaders(List<SIPHeader> list) {
        ListIterator<SIPHeader> listIterator = list.listIterator();
        while (listIterator.getHasNext()) {
            try {
                attachHeader(listIterator.next(), false);
            } catch (SIPDuplicateHeaderException e2) {
            }
        }
    }

    public void setMaxForwards(MaxForwardsHeader maxForwardsHeader) {
        setHeader(maxForwardsHeader);
    }

    public void setMessageContent(String str, String str2, String str3) {
        if (str3 == null) {
            throw new IllegalArgumentException("messgeContent is null");
        }
        setHeader(new ContentType(str, str2));
        this.messageContent = str3;
        this.messageContentBytes = null;
        this.messageContentObject = null;
        computeContentLength(str3);
    }

    public void setMessageContent(String str, String str2, byte[] bArr) {
        setHeader(new ContentType(str, str2));
        setMessageContent(bArr);
        computeContentLength(bArr);
    }

    public void setMessageContent(String str, boolean z, boolean z2, int i2) throws ParseException {
        computeContentLength(str);
        if (!z2 && ((!z && this.contentLengthHeader.getContentLength() != i2) || this.contentLengthHeader.getContentLength() < i2)) {
            throw new ParseException("Invalid content length " + this.contentLengthHeader.getContentLength() + " / " + i2, 0);
        }
        this.messageContent = str;
        this.messageContentBytes = null;
        this.messageContentObject = null;
    }

    public void setMessageContent(byte[] bArr) {
        computeContentLength(bArr);
        this.messageContentBytes = bArr;
        this.messageContent = null;
        this.messageContentObject = null;
    }

    public void setMessageContent(byte[] bArr, boolean z, int i2) throws ParseException {
        computeContentLength(bArr);
        if (!z && this.contentLengthHeader.getContentLength() < i2) {
            throw new ParseException("Invalid content length " + this.contentLengthHeader.getContentLength() + " / " + i2, 0);
        }
        this.messageContentBytes = bArr;
        this.messageContent = null;
        this.messageContentObject = null;
    }

    public void setNullRequest() {
        this.nullRequest = true;
    }

    @Override // javax.sip.message.Message
    public abstract void setSIPVersion(String str) throws ParseException;

    public void setSize(int i2) {
        this.size = i2;
    }

    public void setTo(ToHeader toHeader) {
        setHeader(toHeader);
    }

    public void setToTag(String str) {
        try {
            this.toHeader.setTag(str);
        } catch (ParseException e2) {
        }
    }

    public void setVia(List list) {
        ViaList viaList = new ViaList();
        ListIterator listIterator = list.listIterator();
        while (listIterator.getHasNext()) {
            viaList.add((ViaList) listIterator.next());
        }
        setHeader((SIPHeaderList<Via>) viaList);
    }

    @Override // javax.sip.message.Message
    public abstract String toString();
}
