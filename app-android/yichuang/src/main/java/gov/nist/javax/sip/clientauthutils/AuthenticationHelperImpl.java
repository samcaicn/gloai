package gov.nist.javax.sip.clientauthutils;

import gov.nist.javax.sip.SipStackImpl;
import gov.nist.javax.sip.message.SIPRequest;
import gov.nist.javax.sip.stack.SIPClientTransaction;
import java.text.ParseException;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Timer;
import javax.sip.ClientTransaction;
import javax.sip.DialogState;
import javax.sip.InvalidArgumentException;
import javax.sip.SipException;
import javax.sip.SipProvider;
import javax.sip.address.Hop;
import javax.sip.address.SipURI;
import javax.sip.address.URI;
import javax.sip.header.AuthorizationHeader;
import javax.sip.header.CSeqHeader;
import javax.sip.header.Header;
import javax.sip.header.HeaderFactory;
import javax.sip.header.ProxyAuthenticateHeader;
import javax.sip.header.ViaHeader;
import javax.sip.header.WWWAuthenticateHeader;
import javax.sip.message.Request;
import javax.sip.message.Response;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class AuthenticationHelperImpl implements AuthenticationHelper {
    private Object accountManager;
    private CredentialsCache cachedCredentials;
    private HeaderFactory headerFactory;
    private SipStackImpl sipStack;
    Timer timer;

    public AuthenticationHelperImpl(SipStackImpl sipStack, AccountManager accountManager, HeaderFactory headerFactory) {
        this.accountManager = null;
        this.accountManager = accountManager;
        this.headerFactory = headerFactory;
        this.sipStack = sipStack;
        this.cachedCredentials = new CredentialsCache(sipStack.getTimer());
    }

    public AuthenticationHelperImpl(SipStackImpl sipStack, SecureAccountManager accountManager, HeaderFactory headerFactory) {
        this.accountManager = null;
        this.accountManager = accountManager;
        this.headerFactory = headerFactory;
        this.sipStack = sipStack;
        this.cachedCredentials = new CredentialsCache(sipStack.getTimer());
    }

    @Override // gov.nist.javax.sip.clientauthutils.AuthenticationHelper
    public ClientTransaction handleChallenge(Response challenge, ClientTransaction challengedTransaction, SipProvider transactionCreator, int cacheTime) throws SipException, NullPointerException {
        Request reoriginatedRequest;
        ListIterator authHeaders;
        CSeqHeader cSeq;
        Request reoriginatedRequest2;
        SIPRequest challengedRequest;
        AuthorizationHeader authorization;
        String sipDomain;
        try {
            if (this.sipStack.isLoggingEnabled()) {
                this.sipStack.getStackLogger().logDebug("handleChallenge: " + challenge);
            }
            SIPRequest challengedRequest2 = (SIPRequest) challengedTransaction.getRequest();
            if (challengedRequest2.getToTag() == null && challengedTransaction.getDialog() != null && challengedTransaction.getDialog().getState() == DialogState.CONFIRMED) {
                Request reoriginatedRequest3 = challengedTransaction.getDialog().createRequest(challengedRequest2.getMethod());
                Iterator<String> headerNames = challengedRequest2.getHeaderNames();
                while (headerNames.hasNext()) {
                    String headerName = headerNames.next();
                    if (reoriginatedRequest3.getHeader(headerName) != null) {
                        ListIterator<Header> iterator = reoriginatedRequest3.getHeaders(headerName);
                        while (iterator.hasNext()) {
                            reoriginatedRequest3.addHeader(iterator.next());
                        }
                    }
                }
                reoriginatedRequest = reoriginatedRequest3;
                removeBranchID(reoriginatedRequest);
                if (challenge != null || reoriginatedRequest == null) {
                    throw new NullPointerException("A null argument was passed to handle challenge.");
                }
                if (challenge.getStatusCode() == 401) {
                    ListIterator authHeaders2 = challenge.getHeaders("WWW-Authenticate");
                    authHeaders = authHeaders2;
                } else {
                    if (challenge.getStatusCode() != 407) {
                        throw new IllegalArgumentException("Unexpected status code ");
                    }
                    ListIterator authHeaders3 = challenge.getHeaders("Proxy-Authenticate");
                    authHeaders = authHeaders3;
                }
                if (authHeaders == null) {
                    throw new IllegalArgumentException("Could not find WWWAuthenticate or ProxyAuthenticate headers");
                }
                reoriginatedRequest.removeHeader("Authorization");
                reoriginatedRequest.removeHeader("Proxy-Authorization");
                CSeqHeader cSeq2 = (CSeqHeader) reoriginatedRequest.getHeader("CSeq");
                try {
                    cSeq2.setSeqNumber(cSeq2.getSeqNumber() + 1);
                    if (challengedRequest2.getRouteHeaders() == null) {
                        Hop hop = ((SIPClientTransaction) challengedTransaction).getNextHop();
                        SipURI sipUri = (SipURI) reoriginatedRequest.getRequestURI();
                        if (!hop.getHost().equalsIgnoreCase(sipUri.getHost()) && !hop.equals(this.sipStack.getRouter(challengedRequest2).getOutboundProxy())) {
                            sipUri.setMAddrParam(hop.getHost());
                        }
                        if (hop.getPort() != -1) {
                            sipUri.setPort(hop.getPort());
                        }
                    }
                    ClientTransaction retryTran = transactionCreator.getNewClientTransaction(reoriginatedRequest);
                    while (authHeaders.hasNext()) {
                        WWWAuthenticateHeader authHeader = (WWWAuthenticateHeader) authHeaders.next();
                        String realm = authHeader.getRealm();
                        String str = "";
                        if (this.accountManager instanceof SecureAccountManager) {
                            UserCredentialHash credHash = ((SecureAccountManager) this.accountManager).getCredentialHash(challengedTransaction, realm);
                            URI uri = reoriginatedRequest.getRequestURI();
                            String sipDomain2 = credHash.getSipDomain();
                            authorization = getAuthorization(reoriginatedRequest.getMethod(), uri.toString(), reoriginatedRequest.getContent() == null ? "" : new String(reoriginatedRequest.getRawContent()), authHeader, credHash);
                            cSeq = cSeq2;
                            reoriginatedRequest2 = reoriginatedRequest;
                            challengedRequest = challengedRequest2;
                            sipDomain = sipDomain2;
                        } else {
                            UserCredentials userCreds = ((AccountManager) this.accountManager).getCredentials(challengedTransaction, realm);
                            String sipDomain3 = userCreds.getSipDomain();
                            if (userCreds == null) {
                                throw new SipException("Cannot find user creds for the given user name and realm");
                            }
                            String method = reoriginatedRequest.getMethod();
                            String uri2 = reoriginatedRequest.getRequestURI().toString();
                            if (reoriginatedRequest.getContent() != null) {
                                str = new String(reoriginatedRequest.getRawContent());
                            }
                            cSeq = cSeq2;
                            String str2 = str;
                            reoriginatedRequest2 = reoriginatedRequest;
                            challengedRequest = challengedRequest2;
                            authorization = getAuthorization(method, uri2, str2, authHeader, userCreds);
                            sipDomain = sipDomain3;
                        }
                        if (this.sipStack.isLoggingEnabled()) {
                            this.sipStack.getStackLogger().logDebug("Created authorization header: " + authorization.toString());
                        }
                        if (cacheTime != 0) {
                            this.cachedCredentials.cacheAuthorizationHeader(sipDomain, authorization, cacheTime);
                        }
                        reoriginatedRequest2.addHeader(authorization);
                        reoriginatedRequest = reoriginatedRequest2;
                        cSeq2 = cSeq;
                        challengedRequest2 = challengedRequest;
                    }
                    if (this.sipStack.isLoggingEnabled()) {
                        this.sipStack.getStackLogger().logDebug("Returning authorization transaction." + retryTran);
                    }
                    return retryTran;
                } catch (InvalidArgumentException e) {
                    throw new SipException("Invalid CSeq -- could not increment : " + cSeq2.getSeqNumber());
                }
            }
            Request reoriginatedRequest4 = (Request) challengedRequest2.clone();
            reoriginatedRequest = reoriginatedRequest4;
            removeBranchID(reoriginatedRequest);
            if (challenge != null) {
            }
            throw new NullPointerException("A null argument was passed to handle challenge.");
        } catch (SipException ex) {
            throw ex;
        } catch (Exception ex2) {
            this.sipStack.getStackLogger().logError("Unexpected exception ", ex2);
            throw new SipException("Unexpected exception ", ex2);
        }
    }

    private AuthorizationHeader getAuthorization(String method, String uri, String requestBody, WWWAuthenticateHeader authHeader, UserCredentials userCredentials) {
        AuthorizationHeader authorization;
        String qopList = authHeader.getQop();
        String qop = qopList != null ? "auth" : null;
        String response = MessageDigestAlgorithm.calculateResponse(authHeader.getAlgorithm(), userCredentials.getUserName(), authHeader.getRealm(), userCredentials.getPassword(), authHeader.getNonce(), "00000001", "xyz", method, uri, requestBody, qop, this.sipStack.getStackLogger());
        try {
            if (authHeader instanceof ProxyAuthenticateHeader) {
                authorization = this.headerFactory.createProxyAuthorizationHeader(authHeader.getScheme());
            } else {
                AuthorizationHeader authorization2 = this.headerFactory.createAuthorizationHeader(authHeader.getScheme());
                authorization = authorization2;
            }
            authorization.setUsername(userCredentials.getUserName());
            authorization.setRealm(authHeader.getRealm());
            authorization.setNonce(authHeader.getNonce());
            try {
                authorization.setParameter("uri", uri);
                authorization.setResponse(response);
                if (authHeader.getAlgorithm() != null) {
                    authorization.setAlgorithm(authHeader.getAlgorithm());
                }
                if (authHeader.getOpaque() != null) {
                    authorization.setOpaque(authHeader.getOpaque());
                }
                if (qop != null) {
                    authorization.setQop(qop);
                    authorization.setCNonce("xyz");
                    authorization.setNonceCount(Integer.parseInt("00000001"));
                }
                authorization.setResponse(response);
                return authorization;
            } catch (ParseException e) {
                throw new RuntimeException("Failed to create an authorization header!");
            }
        } catch (ParseException e2) {
        }
    }

    private AuthorizationHeader getAuthorization(String method, String uri, String requestBody, WWWAuthenticateHeader authHeader, UserCredentialHash userCredentials) {
        AuthorizationHeader authorization;
        String qopList = authHeader.getQop();
        String qop = qopList != null ? "auth" : null;
        String response = MessageDigestAlgorithm.calculateResponse(authHeader.getAlgorithm(), userCredentials.getHashUserDomainPassword(), authHeader.getNonce(), "00000001", "xyz", method, uri, requestBody, qop, this.sipStack.getStackLogger());
        try {
            if (authHeader instanceof ProxyAuthenticateHeader) {
                authorization = this.headerFactory.createProxyAuthorizationHeader(authHeader.getScheme());
            } else {
                AuthorizationHeader authorization2 = this.headerFactory.createAuthorizationHeader(authHeader.getScheme());
                authorization = authorization2;
            }
            authorization.setUsername(userCredentials.getUserName());
            authorization.setRealm(authHeader.getRealm());
            authorization.setNonce(authHeader.getNonce());
            try {
                authorization.setParameter("uri", uri);
                authorization.setResponse(response);
                if (authHeader.getAlgorithm() != null) {
                    authorization.setAlgorithm(authHeader.getAlgorithm());
                }
                if (authHeader.getOpaque() != null) {
                    authorization.setOpaque(authHeader.getOpaque());
                }
                if (qop != null) {
                    authorization.setQop(qop);
                    authorization.setCNonce("xyz");
                    authorization.setNonceCount(Integer.parseInt("00000001"));
                }
                authorization.setResponse(response);
                return authorization;
            } catch (ParseException e) {
                throw new RuntimeException("Failed to create an authorization header!");
            }
        } catch (ParseException e2) {
        }
    }

    private void removeBranchID(Request request) {
        ViaHeader viaHeader = (ViaHeader) request.getHeader("Via");
        viaHeader.removeParameter("branch");
    }

    @Override // gov.nist.javax.sip.clientauthutils.AuthenticationHelper
    public void setAuthenticationHeaders(Request request) {
        SIPRequest sipRequest = (SIPRequest) request;
        String callId = sipRequest.getCallId().getCallId();
        request.removeHeader("Authorization");
        Collection<AuthorizationHeader> authHeaders = this.cachedCredentials.getCachedAuthorizationHeaders(callId);
        if (authHeaders == null) {
            if (this.sipStack.isLoggingEnabled()) {
                this.sipStack.getStackLogger().logDebug("Could not find authentication headers for " + callId);
            }
        } else {
            for (AuthorizationHeader authHeader : authHeaders) {
                request.addHeader(authHeader);
            }
        }
    }

    @Override // gov.nist.javax.sip.clientauthutils.AuthenticationHelper
    public void removeCachedAuthenticationHeaders(String callId) {
        if (callId == null) {
            throw new NullPointerException("Null callId argument ");
        }
        this.cachedCredentials.removeAuthenticationHeader(callId);
    }
}
