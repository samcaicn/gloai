package org.apache.xml.dtm;

import java.io.OutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import javax.xml.transform.SourceLocator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class DTMException extends RuntimeException {
    static final long serialVersionUID = -775576419181334734L;
    Throwable containedException;
    SourceLocator locator;

    public SourceLocator getLocator() {
        return this.locator;
    }

    public void setLocator(SourceLocator location) {
        this.locator = location;
    }

    public Throwable getException() {
        return this.containedException;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        if (this.containedException == this) {
            return null;
        }
        return this.containedException;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0017, code lost:
    
        r3.containedException = r4;
     */
    @Override // java.lang.Throwable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.lang.Throwable initCause(java.lang.Throwable r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.lang.Throwable r0 = r3.containedException     // Catch: java.lang.Throwable -> L27
            r1 = 0
            if (r0 != 0) goto L15
            if (r4 != 0) goto L9
            goto L15
        L9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L27
            java.lang.String r2 = "ER_CANNOT_OVERWRITE_CAUSE"
            java.lang.String r1 = org.apache.xml.res.XMLMessages.createXMLMessage(r2, r1)     // Catch: java.lang.Throwable -> L27
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L27
            throw r0     // Catch: java.lang.Throwable -> L27
        L15:
            if (r4 == r3) goto L1b
            r3.containedException = r4     // Catch: java.lang.Throwable -> L27
            monitor-exit(r3)
            return r3
        L1b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L27
            java.lang.String r2 = "ER_SELF_CAUSATION_NOT_PERMITTED"
            java.lang.String r1 = org.apache.xml.res.XMLMessages.createXMLMessage(r2, r1)     // Catch: java.lang.Throwable -> L27
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L27
            throw r0     // Catch: java.lang.Throwable -> L27
        L27:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xml.dtm.DTMException.initCause(java.lang.Throwable):java.lang.Throwable");
    }

    public DTMException(String message) {
        super(message);
        this.containedException = null;
        this.locator = null;
    }

    public DTMException(Throwable e) {
        super(e.getMessage());
        this.containedException = e;
        this.locator = null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DTMException(java.lang.String r2, java.lang.Throwable r3) {
        /*
            r1 = this;
            if (r2 == 0) goto Lb
            int r0 = r2.length()
            if (r0 != 0) goto L9
            goto Lb
        L9:
            r0 = r2
            goto Lf
        Lb:
            java.lang.String r0 = r3.getMessage()
        Lf:
            r1.<init>(r0)
            r1.containedException = r3
            r0 = 0
            r1.locator = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xml.dtm.DTMException.<init>(java.lang.String, java.lang.Throwable):void");
    }

    public DTMException(String message, SourceLocator locator) {
        super(message);
        this.containedException = null;
        this.locator = locator;
    }

    public DTMException(String message, SourceLocator locator, Throwable e) {
        super(message);
        this.containedException = e;
        this.locator = locator;
    }

    public String getMessageAndLocation() {
        StringBuffer sbuffer = new StringBuffer();
        String message = super.getMessage();
        if (message != null) {
            sbuffer.append(message);
        }
        if (this.locator != null) {
            String systemID = this.locator.getSystemId();
            int line = this.locator.getLineNumber();
            int column = this.locator.getColumnNumber();
            if (systemID != null) {
                sbuffer.append("; SystemID: ");
                sbuffer.append(systemID);
            }
            if (line != 0) {
                sbuffer.append("; Line#: ");
                sbuffer.append(line);
            }
            if (column != 0) {
                sbuffer.append("; Column#: ");
                sbuffer.append(column);
            }
        }
        return sbuffer.toString();
    }

    public String getLocationAsString() {
        if (this.locator != null) {
            StringBuffer sbuffer = new StringBuffer();
            String systemID = this.locator.getSystemId();
            int line = this.locator.getLineNumber();
            int column = this.locator.getColumnNumber();
            if (systemID != null) {
                sbuffer.append("; SystemID: ");
                sbuffer.append(systemID);
            }
            if (line != 0) {
                sbuffer.append("; Line#: ");
                sbuffer.append(line);
            }
            if (column != 0) {
                sbuffer.append("; Column#: ");
                sbuffer.append(column);
            }
            return sbuffer.toString();
        }
        return null;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(new PrintWriter((OutputStream) System.err, true));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream s) {
        printStackTrace(new PrintWriter(s));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter s) {
        String locInfo;
        if (s == null) {
            s = new PrintWriter((OutputStream) System.err, true);
        }
        try {
            String locInfo2 = getLocationAsString();
            if (locInfo2 != null) {
                s.println(locInfo2);
            }
            super.printStackTrace(s);
        } catch (Throwable th) {
        }
        boolean isJdk14OrHigher = false;
        try {
            Throwable.class.getMethod("getCause", null);
            isJdk14OrHigher = true;
        } catch (NoSuchMethodException e) {
        }
        if (!isJdk14OrHigher) {
            Throwable exception = getException();
            for (int i = 0; i < 10 && exception != null; i++) {
                s.println("---------");
                try {
                    if ((exception instanceof DTMException) && (locInfo = ((DTMException) exception).getLocationAsString()) != null) {
                        s.println(locInfo);
                    }
                    exception.printStackTrace(s);
                } catch (Throwable th2) {
                    s.println("Could not print stack trace...");
                }
                try {
                    Method meth = exception.getClass().getMethod("getException", null);
                    if (meth != null) {
                        Throwable prev = exception;
                        exception = (Throwable) meth.invoke(exception, null);
                        if (prev == exception) {
                            return;
                        }
                    } else {
                        exception = null;
                    }
                } catch (IllegalAccessException e2) {
                    exception = null;
                } catch (NoSuchMethodException e3) {
                    exception = null;
                } catch (InvocationTargetException e4) {
                    exception = null;
                }
            }
        }
    }
}
