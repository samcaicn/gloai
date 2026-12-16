package kotlinx.coroutines;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;

/* compiled from: Exceptions.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\n\u0010\u000b\u001a\u0004\u0018\u00010\u0000H\u0016J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0007H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016R\u0010\u0010\b\u001a\u00020\t8\u0000X\u0081\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lkotlinx/coroutines/JobCancellationException;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "Lkotlinx/coroutines/CopyableThrowable;", "message", "", "cause", "", "job", "Lkotlinx/coroutines/Job;", "(Ljava/lang/String;Ljava/lang/Throwable;Lkotlinx/coroutines/Job;)V", "createCopy", "equals", "", "other", "", "fillInStackTrace", "hashCode", "", "toString", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
/* renamed from: kotlinx.coroutines.ba, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class JobCancellationException extends CancellationException implements CopyableThrowable<JobCancellationException> {
    public final Job a;

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable, kotlinx.coroutines.ba] */
    @Override // kotlinx.coroutines.CopyableThrowable
    public /* synthetic */ JobCancellationException a() {
        return (Throwable) ZeusTransformUtils.preCheckCast(b(), Throwable.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JobCancellationException(String str, Throwable th, Job job) {
        super(str);
        Job job2 = (Job) ZeusTransformUtils.wrapperContextForParams(job, Job.class, "com.byted.broadcast.lite");
        this.a = job2;
        if (th != null) {
            initCause(th);
        }
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        if (ac.b()) {
            return super.fillInStackTrace();
        }
        return (Throwable) ZeusTransformUtils.preCheckCast(this, Throwable.class, "com.byted.broadcast.lite");
    }

    public JobCancellationException b() {
        if (!ac.b()) {
            return null;
        }
        String message = getMessage();
        if (message == null) {
            kotlin.jvm.internal.l.a();
        }
        return new JobCancellationException(message, (Throwable) ZeusTransformUtils.preCheckCast(this, Throwable.class, "com.byted.broadcast.lite"), this.a);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + this.a;
    }

    public boolean equals(Object other) {
        return other == ((JobCancellationException) ZeusTransformUtils.preCheckCast(this, JobCancellationException.class, "com.byted.broadcast.lite")) || (ZeusTransformUtils.instanceOf(other, JobCancellationException.class) && kotlin.jvm.internal.l.a((Object) ((JobCancellationException) ZeusTransformUtils.preCheckCast(other, JobCancellationException.class, "com.byted.broadcast.lite")).getMessage(), (Object) getMessage()) && kotlin.jvm.internal.l.a(((JobCancellationException) ZeusTransformUtils.preCheckCast(other, JobCancellationException.class, "com.byted.broadcast.lite")).a, this.a) && kotlin.jvm.internal.l.a(((JobCancellationException) ZeusTransformUtils.preCheckCast(other, JobCancellationException.class, "com.byted.broadcast.lite")).getCause(), getCause()));
    }

    public int hashCode() {
        String message = getMessage();
        if (message == null) {
            kotlin.jvm.internal.l.a();
        }
        int hashCode = ((message.hashCode() * 31) + this.a.hashCode()) * 31;
        Throwable cause = getCause();
        return hashCode + (cause != null ? cause.hashCode() : 0);
    }
}
