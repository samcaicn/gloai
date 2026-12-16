package com.ss.ugc.effectplatform.model;

import c.a.d.a.j;
import com.ss.texturerender.effect.AbsEffect;
import com.ss.ugc.effectplatform.ErrorConstants;
import com.ss.ugc.effectplatform.exception.JsonException;
import com.ss.ugc.effectplatform.exception.MD5Exception;
import com.ss.ugc.effectplatform.exception.NetException;
import com.ss.ugc.effectplatform.exception.StatusCodeException;
import com.ss.ugc.effectplatform.exception.UnzipException;
import com.ss.ugc.effectplatform.exception.UrlNotExistException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ExceptionResult.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0002\u0010\u0007B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\bB\u0017\b\u0016\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0002\u0010\tB;\b\u0016\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u0017\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006J\u0016\u0010\u0018\u001a\u00020\u00192\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006J$\u0010\u001a\u001a\u00020\u00192\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bJ\b\u0010\u001b\u001a\u00020\u000bH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\bR\u0016\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "", "errorCode", "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(ILjava/lang/Exception;)V", "(I)V", "(Ljava/lang/Exception;)V", "requestUrl", "", "selectedHost", "remoteIp", "(Ljava/lang/Exception;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getErrorCode", "()I", "setErrorCode", "msg", "getMsg", "()Ljava/lang/String;", "setMsg", "(Ljava/lang/String;)V", "getException", "setException", "", "setTrackParams", "toString", "effect_model_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.model.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ExceptionResult {
    private int a;
    private String b;
    private Exception c;

    /* renamed from: d, reason: collision with root package name */
    private String f1134d;

    /* renamed from: e, reason: collision with root package name */
    private String f1135e;

    /* renamed from: f, reason: collision with root package name */
    private String f1136f;

    /* renamed from: a, reason: from getter */
    public final int getA() {
        return this.a;
    }

    public final void a(String str) {
        this.b = str;
    }

    /* renamed from: b, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final Exception getC() {
        return this.c;
    }

    public ExceptionResult(int i) {
        this.a = -1;
        this.a = i;
        this.b = ErrorConstants.a.a(i);
        this.c = (Exception) ZeusTransformUtils.preCheckCast(null, Exception.class, "com.byted.broadcast.lite");
    }

    public ExceptionResult(Exception exc) {
        this(exc, null, null, null);
    }

    public final void a(String str, String str2, String str3) {
        this.f1134d = str;
        this.f1135e = str2;
        this.f1136f = str3;
    }

    public ExceptionResult(Exception exc, String str, String str2, String str3) {
        this.a = -1;
        this.f1134d = str;
        this.f1135e = str2;
        this.f1136f = str3;
        this.c = exc;
        if (ZeusTransformUtils.instanceOf(exc, NetException.class)) {
            this.a = ((NetException) ZeusTransformUtils.preCheckCast(exc, NetException.class, "com.byted.broadcast.lite")).getA();
            this.b = exc.getMessage();
            return;
        }
        if (ZeusTransformUtils.instanceOf(exc, StatusCodeException.class)) {
            this.a = ((StatusCodeException) ZeusTransformUtils.preCheckCast(exc, StatusCodeException.class, "com.byted.broadcast.lite")).getA();
            this.b = exc.getMessage();
            return;
        }
        if (ZeusTransformUtils.instanceOf(exc, JsonException.class)) {
            this.a = AbsEffect.OPTION_EFFECT_INT_VIEWPORT_X;
            this.b = exc.getMessage();
            return;
        }
        if (ZeusTransformUtils.instanceOf(exc, UrlNotExistException.class)) {
            this.a = 10015;
            this.b = exc.getMessage();
            return;
        }
        if (ZeusTransformUtils.instanceOf(exc, UnzipException.class)) {
            this.a = 10013;
            this.b = exc.getMessage();
            return;
        }
        if (ZeusTransformUtils.instanceOf(exc, MD5Exception.class)) {
            this.a = AbsEffect.OPTION_EFFECT_INT_NEED_CLEAR_BEFORE_DRAW;
            this.b = exc.getMessage();
            return;
        }
        if (ZeusTransformUtils.instanceOf(exc, j.class)) {
            this.a = 10012;
            this.b = exc.getMessage();
            return;
        }
        boolean z = true;
        if (exc != null) {
            this.a = l.a((Object) "network unavailable", (Object) exc.getMessage()) ? AbsEffect.OPTION_EFFECT_INT_ORDER : 10005;
            String message = exc.getMessage();
            this.b = message;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(message, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence != null && charSequence.length() != 0) {
                z = false;
            }
            if (z) {
                this.b = exc.toString();
                return;
            }
            return;
        }
        this.a = 1;
        this.b = ErrorConstants.a.a(this.a);
    }

    public String toString() {
        if (this.c != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("ExceptionResult{errorCode=");
            sb.append(this.a);
            sb.append(", msg='");
            sb.append(this.b);
            sb.append('\'');
            sb.append(", requestUrl='");
            sb.append(this.f1134d);
            sb.append('\'');
            sb.append(", selectedHost='");
            sb.append(this.f1135e);
            sb.append('\'');
            sb.append(", remoteIp='");
            sb.append(this.f1136f);
            sb.append('\'');
            sb.append(", exception=");
            Exception exc = this.c;
            if (exc == null) {
                l.a();
            }
            sb.append(exc.getMessage());
            sb.append('}');
            return sb.toString();
        }
        return "ExceptionResult{errorCode=" + this.a + ", msg='" + this.b + ", requestUrl='" + this.f1134d + "', selectedHost='" + this.f1135e + "', remoteIp='" + this.f1136f + "'}";
    }
}
