package org.apache.http.cta;

import android.os.IBinder;
import android.os.Process;
import dalvik.system.PathClassLoader;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.util.zip.GZIPInputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.HttpStatus;
import org.apache.http.HttpVersion;
import org.apache.http.RequestLine;
import org.apache.http.StatusLine;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.message.BasicHttpResponse;
import org.apache.http.message.BasicStatusLine;
import org.apache.http.params.HttpParams;
import org.apache.http.params.HttpProtocolParams;
import org.apache.http.protocol.HTTP;
import org.apache.http.util.EncodingUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_18_039.dex */
public final class CtaAdapter {
    private static Value flag = Value.NULL_VALUE;
    private static Method ctaPermissionChecker = null;
    private static String jarPath = "system_ext/framework/mediatek-cta.jar";
    private static String className = "com.mediatek.cta.CtaUtils";
    private static String methodName = "enforceCheckPermission";
    private static String mmsPermission = "com.mediatek.permission.CTA_SEND_MMS";
    private static String emailPermission = "com.mediatek.permission.CTA_SEND_EMAIL";
    private static String mmsMessage = "Send MMS";
    private static String emailMessage = "Send emails";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_18_039.dex */
    enum Value {
        NULL_VALUE,
        CTA_ENABLE,
        CTA_DISABLE
    }

    public static boolean isSendingPermitted(HttpRequest request, HttpParams defaultParams) {
        System.out.println("[apache]:check permission begin!");
        try {
            if (isMms(request, defaultParams)) {
                Class<?> serviceManager = Class.forName("android.os.ServiceManager");
                Method getService = serviceManager.getDeclaredMethod("getService", String.class);
                getService.setAccessible(true);
                Object serviceManagerObject = serviceManager.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                IBinder permisisonBinder = (IBinder) getService.invoke(serviceManagerObject, "security_permission");
                Class<?> stub = Class.forName("android.os.ISecurityPermissionService$Stub");
                Method asInterface = stub.getDeclaredMethod("asInterface", IBinder.class);
                asInterface.setAccessible(true);
                Class<?> permissionController = Class.forName("android.os.ISecurityPermissionService");
                Method checkPermission = permissionController.getDeclaredMethod("checkOplusPermission", String.class, Integer.TYPE, Integer.TYPE);
                checkPermission.setAccessible(true);
                Object permissionControllerObject = asInterface.invoke(null, permisisonBinder);
                Boolean checkResult = (Boolean) checkPermission.invoke(permissionControllerObject, "android.permission.SEND_MMS", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myUid()));
                System.out.println("check result isSendingPermitted:" + checkResult);
                return checkResult.booleanValue();
            }
        } catch (Exception ex) {
            System.out.println("[apache] ex:" + ex);
        }
        try {
            if (ctaPermissionChecker == null && flag == Value.NULL_VALUE) {
                ClassLoader classLoader = new PathClassLoader(jarPath, CtaAdapter.class.getClassLoader());
                Class<?> cls = Class.forName(className, false, classLoader);
                ctaPermissionChecker = cls.getDeclaredMethod(methodName, String.class, String.class);
                ctaPermissionChecker.setAccessible(true);
                flag = Value.CTA_ENABLE;
            }
        } catch (ReflectiveOperationException e) {
            flag = Value.CTA_DISABLE;
            System.out.println("[apache] e:" + e);
            if (e.getCause() instanceof SecurityException) {
                throw new SecurityException(e.getCause());
            }
            boolean z = e.getCause() instanceof ClassNotFoundException;
        } catch (Throwable ee) {
            if (ee instanceof NoClassDefFoundError) {
                flag = Value.CTA_DISABLE;
                System.out.println("[apache] ee:" + ee);
            }
        }
        if (isMms(request, defaultParams)) {
            return ((Boolean) ctaPermissionChecker.invoke(null, mmsPermission, mmsMessage)).booleanValue();
        }
        if (isEmail(request)) {
            return ((Boolean) ctaPermissionChecker.invoke(null, emailPermission, emailMessage)).booleanValue();
        }
        return true;
    }

    private static boolean isMms(HttpRequest request, HttpParams defaultParams) {
        Header httpHeader;
        RequestLine reqLine = request.getRequestLine();
        if (reqLine.getMethod().equals(HttpPost.METHOD_NAME)) {
            String userAgent = HttpProtocolParams.getUserAgent(defaultParams);
            if (userAgent != null && userAgent.indexOf("MMS") != -1) {
                return isMmsSendPdu(request);
            }
            if (request instanceof HttpEntityEnclosingRequest) {
                HttpEntity entity = ((HttpEntityEnclosingRequest) request).getEntity();
                if (entity != null && (httpHeader = entity.getContentType()) != null && httpHeader.getValue() != null && httpHeader.getValue().startsWith("application/vnd.wap.mms-message")) {
                    return isMmsSendPdu(request);
                }
                Header[] headers = request.getHeaders(HTTP.CONTENT_TYPE);
                if (headers != null) {
                    for (Header header : headers) {
                        if (header.getValue().indexOf("application/vnd.wap.mms-message") != -1) {
                            return isMmsSendPdu(request);
                        }
                    }
                }
                Header[] headers2 = request.getHeaders("ACCEPT");
                if (headers2 != null) {
                    for (Header header2 : headers2) {
                        if (header2.getValue().indexOf("application/vnd.wap.mms-message") != -1) {
                            System.out.println("header done");
                            return isMmsSendPdu(request);
                        }
                    }
                }
            }
        }
        System.out.println("[apache]:not MMS!");
        return false;
    }

    private static boolean isEmail(HttpRequest request) {
        RequestLine reqLine = request.getRequestLine();
        System.out.println("isEmailSend:" + reqLine.getMethod());
        if (reqLine.getMethod().equals(HttpPost.METHOD_NAME) || reqLine.getMethod().equals(HttpPut.METHOD_NAME)) {
            Header[] hs = request.getAllHeaders();
            System.out.println("getAllHeaders:" + reqLine.getMethod());
            for (Header h : hs) {
                System.out.println("test:" + h.getName() + ":" + h.getValue());
            }
            if (request instanceof HttpEntityEnclosingRequest) {
                HttpEntity entity = ((HttpEntityEnclosingRequest) request).getEntity();
                if (entity != null) {
                    Header httpHeader = entity.getContentType();
                    System.out.println("httpHeader:" + httpHeader);
                    if (httpHeader != null && httpHeader.getValue() != null && (httpHeader.getValue().startsWith("message/rfc822") || httpHeader.getValue().startsWith("application/vnd.ms-sync.wbxml"))) {
                        return true;
                    }
                }
                Header[] headers = request.getHeaders(HTTP.CONTENT_TYPE);
                if (headers != null) {
                    for (Header header : headers) {
                        if (header.getValue().startsWith("message/rfc822") || header.getValue().startsWith("application/vnd.ms-sync.wbxml")) {
                            return true;
                        }
                    }
                }
            }
        }
        System.out.println("[apache]:not Email!");
        return false;
    }

    private static boolean isMmsSendPdu(HttpRequest request) {
        PrintStream printStream;
        StringBuilder sb;
        if (request instanceof HttpEntityEnclosingRequest) {
            System.out.println("[apache]:Check isMmsSendPdu");
            HttpEntity entity = ((HttpEntityEnclosingRequest) request).getEntity();
            if (entity != null) {
                InputStream nis = null;
                InputStream is = null;
                byte[] buf = new byte[2];
                try {
                    try {
                        is = entity.getContent();
                        Header contentEncoding = entity.getContentEncoding();
                        nis = (contentEncoding == null || !contentEncoding.getValue().equals("gzip")) ? is : new GZIPInputStream(is);
                        int len = nis.read(buf);
                        System.out.println("PDU read len:" + len);
                        if (len == 2) {
                            System.out.println("MMS PDU Type:" + (buf[0] & 255) + ":" + (buf[1] & 255));
                            if ((buf[0] & 255) == 140) {
                                if ((buf[1] & 255) == 128) {
                                    try {
                                    } catch (IOException e) {
                                        System.out.println("[apache]:" + e);
                                    }
                                    if (nis == null) {
                                        if (is != null) {
                                            is.close();
                                        }
                                        return true;
                                    }
                                    nis.close();
                                    return true;
                                }
                            }
                        }
                        try {
                            if (nis != null) {
                                nis.close();
                            } else if (is != null) {
                                is.close();
                            }
                        } catch (IOException e2) {
                            e = e2;
                            printStream = System.out;
                            sb = new StringBuilder();
                            printStream.println(sb.append("[apache]:").append(e).toString());
                            System.out.println("[apache]:not MMS!");
                            return false;
                        }
                    } catch (Throwable th) {
                        try {
                        } catch (IOException e3) {
                            System.out.println("[apache]:" + e3);
                        }
                        if (nis == null) {
                            if (is != null) {
                                is.close();
                            }
                            throw th;
                        }
                        nis.close();
                        throw th;
                    }
                } catch (IOException e4) {
                    System.out.println("[apache]:" + e4);
                    try {
                        if (nis != null) {
                            nis.close();
                        } else if (is != null) {
                            is.close();
                        }
                    } catch (IOException e5) {
                        e = e5;
                        printStream = System.out;
                        sb = new StringBuilder();
                        printStream.println(sb.append("[apache]:").append(e).toString());
                        System.out.println("[apache]:not MMS!");
                        return false;
                    }
                } catch (IndexOutOfBoundsException ee) {
                    System.out.println("[apache]:" + ee);
                    try {
                        if (nis != null) {
                            nis.close();
                        } else if (is != null) {
                            is.close();
                        }
                    } catch (IOException e6) {
                        e = e6;
                        printStream = System.out;
                        sb = new StringBuilder();
                        printStream.println(sb.append("[apache]:").append(e).toString());
                        System.out.println("[apache]:not MMS!");
                        return false;
                    }
                }
            }
        }
        System.out.println("[apache]:not MMS!");
        return false;
    }

    public static HttpResponse returnBadHttpResponse() {
        StatusLine statusLine = new BasicStatusLine(HttpVersion.HTTP_1_1, HttpStatus.SC_BAD_REQUEST, "Bad Request");
        HttpResponse response = new BasicHttpResponse(statusLine);
        byte[] msg = EncodingUtils.getAsciiBytes("User Permission is denied");
        ByteArrayEntity entity = new ByteArrayEntity(msg);
        entity.setContentType("text/plain; charset=US-ASCII");
        response.setEntity(entity);
        return response;
    }
}
