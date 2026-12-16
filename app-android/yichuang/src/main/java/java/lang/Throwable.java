package java.lang;

import dalvik.annotation.optimization.FastNative;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StreamCorruptedException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import libcore.util.EmptyArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class Throwable implements Serializable {
    private static final String CAUSE_CAPTION = "Caused by: ";
    private static Throwable[] EMPTY_THROWABLE_ARRAY = null;
    private static final String NULL_CAUSE_MESSAGE = "Cannot suppress a null exception.";
    private static final String SELF_SUPPRESSION_MESSAGE = "Self-suppression not permitted";
    private static final String SUPPRESSED_CAPTION = "Suppressed: ";
    private static final long serialVersionUID = -3042686055658047285L;
    private transient Object backtrace;
    private Throwable cause;
    private String detailMessage;
    private StackTraceElement[] stackTrace;
    private List<Throwable> suppressedExceptions;

    @FastNative
    private static native Object nativeFillInStackTrace();

    @FastNative
    private static native StackTraceElement[] nativeGetStackTrace(Object obj);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private static class SentinelHolder {
        public static final StackTraceElement STACK_TRACE_ELEMENT_SENTINEL = new StackTraceElement(String.EMPTY, String.EMPTY, null, Integer.MIN_VALUE);
        public static final StackTraceElement[] STACK_TRACE_SENTINEL = {STACK_TRACE_ELEMENT_SENTINEL};

        private SentinelHolder() {
        }
    }

    public Throwable() {
        this.cause = this;
        this.stackTrace = EmptyArray.STACK_TRACE_ELEMENT;
        this.suppressedExceptions = Collections.emptyList();
        fillInStackTrace();
    }

    public Throwable(String message) {
        this.cause = this;
        this.stackTrace = EmptyArray.STACK_TRACE_ELEMENT;
        this.suppressedExceptions = Collections.emptyList();
        fillInStackTrace();
        this.detailMessage = message;
    }

    public Throwable(String message, Throwable cause) {
        this.cause = this;
        this.stackTrace = EmptyArray.STACK_TRACE_ELEMENT;
        this.suppressedExceptions = Collections.emptyList();
        fillInStackTrace();
        this.detailMessage = message;
        this.cause = cause;
    }

    public Throwable(Throwable cause) {
        this.cause = this;
        this.stackTrace = EmptyArray.STACK_TRACE_ELEMENT;
        this.suppressedExceptions = Collections.emptyList();
        fillInStackTrace();
        this.detailMessage = cause == null ? null : cause.toString();
        this.cause = cause;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Throwable(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        this.cause = this;
        this.stackTrace = EmptyArray.STACK_TRACE_ELEMENT;
        this.suppressedExceptions = Collections.emptyList();
        if (writableStackTrace) {
            fillInStackTrace();
        } else {
            this.stackTrace = null;
        }
        this.detailMessage = message;
        this.cause = cause;
        if (!enableSuppression) {
            this.suppressedExceptions = null;
        }
    }

    public String getMessage() {
        return this.detailMessage;
    }

    public String getLocalizedMessage() {
        return getMessage();
    }

    public synchronized Throwable getCause() {
        return this.cause == this ? null : this.cause;
    }

    public synchronized Throwable initCause(Throwable cause) {
        if (this.cause != this) {
            throw new IllegalStateException("Can't overwrite cause with " + Objects.toString(cause, "a null"), this);
        }
        if (cause == this) {
            throw new IllegalArgumentException("Self-causation not permitted", this);
        }
        this.cause = cause;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void setCause(Throwable t) {
        this.cause = t;
    }

    public String toString() {
        String s = getClass().getName();
        String message = getLocalizedMessage();
        return message != null ? s + ": " + message : s;
    }

    public void printStackTrace() {
        printStackTrace(System.err);
    }

    public void printStackTrace(PrintStream s) {
        printStackTrace(new WrappedPrintStream(s));
    }

    private void printStackTrace(PrintStreamOrWriter s) {
        Set<Throwable> dejaVu = Collections.newSetFromMap(new IdentityHashMap());
        dejaVu.add(this);
        synchronized (s.lock()) {
            s.println(this);
            StackTraceElement[] trace = getOurStackTrace();
            for (StackTraceElement traceElement : trace) {
                s.println("\tat " + ((Object) traceElement));
            }
            for (Throwable se : getSuppressed()) {
                se.printEnclosedStackTrace(s, trace, SUPPRESSED_CAPTION, "\t", dejaVu);
            }
            Throwable ourCause = getCause();
            if (ourCause != null) {
                ourCause.printEnclosedStackTrace(s, trace, CAUSE_CAPTION, String.EMPTY, dejaVu);
            }
        }
    }

    private void printEnclosedStackTrace(PrintStreamOrWriter s, StackTraceElement[] enclosingTrace, String caption, String prefix, Set<Throwable> dejaVu) {
        if (dejaVu.contains(this)) {
            s.println(prefix + caption + "[CIRCULAR REFERENCE: " + ((Object) this) + "]");
            return;
        }
        dejaVu.add(this);
        StackTraceElement[] trace = getOurStackTrace();
        int m = trace.length - 1;
        int m2 = m;
        for (int n = enclosingTrace.length - 1; m2 >= 0 && n >= 0 && trace[m2].equals(enclosingTrace[n]); n--) {
            m2--;
        }
        int framesInCommon = (trace.length - 1) - m2;
        s.println(prefix + caption + ((Object) this));
        for (int i = 0; i <= m2; i++) {
            s.println(prefix + "\tat " + ((Object) trace[i]));
        }
        if (framesInCommon != 0) {
            s.println(prefix + "\t... " + framesInCommon + " more");
        }
        Throwable[] suppressed = getSuppressed();
        int i2 = 0;
        for (int length = suppressed.length; i2 < length; length = length) {
            Throwable se = suppressed[i2];
            se.printEnclosedStackTrace(s, trace, SUPPRESSED_CAPTION, prefix + "\t", dejaVu);
            i2++;
            suppressed = suppressed;
        }
        Throwable ourCause = getCause();
        if (ourCause != null) {
            ourCause.printEnclosedStackTrace(s, trace, CAUSE_CAPTION, prefix, dejaVu);
        }
    }

    public void printStackTrace(PrintWriter s) {
        printStackTrace(new WrappedPrintWriter(s));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static abstract class PrintStreamOrWriter {
        abstract Object lock();

        abstract void println(Object obj);

        private PrintStreamOrWriter() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class WrappedPrintStream extends PrintStreamOrWriter {
        private final PrintStream printStream;

        WrappedPrintStream(PrintStream printStream) {
            super();
            this.printStream = printStream;
        }

        @Override // java.lang.Throwable.PrintStreamOrWriter
        Object lock() {
            return this.printStream;
        }

        @Override // java.lang.Throwable.PrintStreamOrWriter
        void println(Object o) {
            this.printStream.println(o);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private static class WrappedPrintWriter extends PrintStreamOrWriter {
        private final PrintWriter printWriter;

        WrappedPrintWriter(PrintWriter printWriter) {
            super();
            this.printWriter = printWriter;
        }

        @Override // java.lang.Throwable.PrintStreamOrWriter
        Object lock() {
            return this.printWriter;
        }

        @Override // java.lang.Throwable.PrintStreamOrWriter
        void println(Object o) {
            this.printWriter.println(o);
        }
    }

    @NeverInline
    public synchronized Throwable fillInStackTrace() {
        if (this.stackTrace != null || this.backtrace != null) {
            this.backtrace = nativeFillInStackTrace();
            this.stackTrace = EmptyArray.STACK_TRACE_ELEMENT;
        }
        return this;
    }

    public StackTraceElement[] getStackTrace() {
        return (StackTraceElement[]) getOurStackTrace().clone();
    }

    private synchronized StackTraceElement[] getOurStackTrace() {
        if (this.stackTrace != EmptyArray.STACK_TRACE_ELEMENT && (this.stackTrace != null || this.backtrace == null)) {
            if (this.stackTrace == null) {
                return EmptyArray.STACK_TRACE_ELEMENT;
            }
            return this.stackTrace;
        }
        this.stackTrace = nativeGetStackTrace(this.backtrace);
        this.backtrace = null;
        if (this.stackTrace == null) {
            return EmptyArray.STACK_TRACE_ELEMENT;
        }
        return this.stackTrace;
    }

    public void setStackTrace(StackTraceElement[] stackTrace) {
        StackTraceElement[] defensiveCopy = (StackTraceElement[]) stackTrace.clone();
        for (int i = 0; i < defensiveCopy.length; i++) {
            if (defensiveCopy[i] == null) {
                throw new NullPointerException("stackTrace[" + i + "]");
            }
        }
        synchronized (this) {
            if (this.stackTrace == null && this.backtrace == null) {
                return;
            }
            this.stackTrace = defensiveCopy;
        }
    }

    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        List<Throwable> candidateSuppressedExceptions = this.suppressedExceptions;
        this.suppressedExceptions = Collections.emptyList();
        StackTraceElement[] candidateStackTrace = this.stackTrace;
        this.stackTrace = new StackTraceElement[0];
        if (candidateSuppressedExceptions != null) {
            int suppressedSize = validateSuppressedExceptionsList(candidateSuppressedExceptions);
            if (suppressedSize > 0) {
                ArrayList<Throwable> suppList = new ArrayList<>(Math.min(100, suppressedSize));
                for (Throwable t : candidateSuppressedExceptions) {
                    Objects.requireNonNull(t, NULL_CAUSE_MESSAGE);
                    if (t == this) {
                        throw new IllegalArgumentException(SELF_SUPPRESSION_MESSAGE);
                    }
                    suppList.add(t);
                }
                this.suppressedExceptions = suppList;
            }
        } else {
            this.suppressedExceptions = null;
        }
        if (candidateStackTrace != null) {
            StackTraceElement[] candidateStackTrace2 = (StackTraceElement[]) candidateStackTrace.clone();
            if (candidateStackTrace2.length >= 1) {
                if (candidateStackTrace2.length == 1 && SentinelHolder.STACK_TRACE_ELEMENT_SENTINEL.equals(candidateStackTrace2[0])) {
                    this.stackTrace = null;
                    return;
                }
                for (StackTraceElement ste : candidateStackTrace2) {
                    Objects.requireNonNull(ste, "null StackTraceElement in serial stream.");
                }
                this.stackTrace = candidateStackTrace2;
            }
        }
    }

    private int validateSuppressedExceptionsList(List<Throwable> deserSuppressedExceptions) throws IOException {
        int size = deserSuppressedExceptions.size();
        if (size < 0) {
            throw new StreamCorruptedException("Negative list size reported.");
        }
        return size;
    }

    private synchronized void writeObject(ObjectOutputStream s) throws IOException {
        getOurStackTrace();
        StackTraceElement[] oldStackTrace = this.stackTrace;
        try {
            if (this.stackTrace == null) {
                try {
                    this.stackTrace = SentinelHolder.STACK_TRACE_SENTINEL;
                } catch (Throwable th) {
                    th = th;
                    this.stackTrace = oldStackTrace;
                    throw th;
                }
            }
            s.defaultWriteObject();
            this.stackTrace = oldStackTrace;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final synchronized void addSuppressed(Throwable exception) {
        if (exception == this) {
            throw new IllegalArgumentException(SELF_SUPPRESSION_MESSAGE, exception);
        }
        Objects.requireNonNull(exception, NULL_CAUSE_MESSAGE);
        if (this.suppressedExceptions == null) {
            return;
        }
        if (this.suppressedExceptions.isEmpty()) {
            this.suppressedExceptions = new ArrayList(1);
        }
        this.suppressedExceptions.add(exception);
    }

    public final synchronized Throwable[] getSuppressed() {
        if (EMPTY_THROWABLE_ARRAY == null) {
            EMPTY_THROWABLE_ARRAY = new Throwable[0];
        }
        if (this.suppressedExceptions != null && !this.suppressedExceptions.isEmpty()) {
            return (Throwable[]) this.suppressedExceptions.toArray(EMPTY_THROWABLE_ARRAY);
        }
        return EMPTY_THROWABLE_ARRAY;
    }
}
