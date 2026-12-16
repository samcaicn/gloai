package com.bytedance.android.annie.scheme.convert.factory;

import android.os.Parcelable;
import com.bytedance.android.annie.scheme.CommonParamsParse;
import com.bytedance.android.annie.scheme.H5ParamsParse;
import com.bytedance.android.annie.scheme.LynxParamsParse;
import com.bytedance.android.annie.scheme.convert.HybridTypeParam;
import com.bytedance.android.annie.scheme.convert.ParamsContext;
import com.bytedance.android.annie.service.alog.ALogger;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: HybridParamsFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u001c\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u001c\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002¨\u0006\f"}, d2 = {"Lcom/bytedance/android/annie/scheme/convert/factory/HybridParamsFactory;", "", "()V", "getCommonParams", "Landroid/os/Parcelable;", "paramsContext", "Lcom/bytedance/android/annie/scheme/convert/ParamsContext;", "hybridParams", "Lcom/bytedance/android/annie/scheme/convert/HybridTypeParam;", "getH5Params", "getHybridParams", "getLynxParams", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.i.a.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HybridParamsFactory {

    /* renamed from: a, reason: collision with root package name */
    public static final HybridParamsFactory f1538a = new HybridParamsFactory();

    private HybridParamsFactory() {
    }

    @JvmStatic
    public static final Parcelable a(ParamsContext paramsContext, HybridTypeParam hybridTypeParam) {
        Parcelable c2;
        l.d(hybridTypeParam, "hybridParams");
        int i = b.f1539a[hybridTypeParam.getF1535a().ordinal()];
        if (i == 1) {
            c2 = f1538a.c(paramsContext, hybridTypeParam);
        } else if (i == 2) {
            c2 = f1538a.d(paramsContext, hybridTypeParam);
        } else {
            if (i != 3) {
                throw new kotlin.l();
            }
            c2 = f1538a.b(paramsContext, hybridTypeParam);
        }
        ALogger aLogger = ALogger.f1693a;
        StringBuilder sb = new StringBuilder();
        sb.append("HybridParamsFactory->getHybridParams: ");
        sb.append(c2 != null ? c2.toString() : null);
        aLogger.b("tag_hybrid_parse", sb.toString());
        return c2;
    }

    private final Parcelable b(ParamsContext paramsContext, HybridTypeParam hybridTypeParam) {
        Parcelable a2;
        int i = b.f1540b[hybridTypeParam.getF1536b().ordinal()];
        if (i == 1) {
            a2 = new CommonParamsParse().a(paramsContext);
        } else {
            if (i != 2) {
                throw new kotlin.l();
            }
            a2 = new CommonParamsParse().a(paramsContext, hybridTypeParam.getF1537c());
        }
        ALogger aLogger = ALogger.f1693a;
        StringBuilder sb = new StringBuilder();
        sb.append("HybridParamsFactory->getCommonParams: ");
        sb.append(a2 != null ? a2.toString() : null);
        aLogger.b("tag_hybrid_parse", sb.toString());
        return a2;
    }

    private final Parcelable c(ParamsContext paramsContext, HybridTypeParam hybridTypeParam) {
        Parcelable a2;
        int i = b.f1541c[hybridTypeParam.getF1536b().ordinal()];
        if (i == 1) {
            a2 = new H5ParamsParse().a(paramsContext);
        } else {
            if (i != 2) {
                throw new kotlin.l();
            }
            a2 = new H5ParamsParse().a(paramsContext, hybridTypeParam.getF1537c());
        }
        ALogger aLogger = ALogger.f1693a;
        StringBuilder sb = new StringBuilder();
        sb.append("HybridParamsFactory->getH5Params: ");
        sb.append(a2 != null ? a2.toString() : null);
        aLogger.b("tag_hybrid_parse", sb.toString());
        return a2;
    }

    private final Parcelable d(ParamsContext paramsContext, HybridTypeParam hybridTypeParam) {
        Parcelable a2;
        int i = b.d[hybridTypeParam.getF1536b().ordinal()];
        if (i == 1) {
            a2 = new LynxParamsParse().a(paramsContext);
        } else {
            if (i != 2) {
                throw new kotlin.l();
            }
            a2 = new LynxParamsParse().a(paramsContext, hybridTypeParam.getF1537c());
        }
        ALogger aLogger = ALogger.f1693a;
        StringBuilder sb = new StringBuilder();
        sb.append("HybridParamsFactory->getLynxParams: ");
        sb.append(a2 != null ? a2.toString() : null);
        aLogger.b("tag_hybrid_parse", sb.toString());
        return a2;
    }
}
