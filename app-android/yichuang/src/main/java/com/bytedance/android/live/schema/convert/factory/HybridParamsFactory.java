package com.bytedance.android.live.schema.convert.factory;

import android.os.Parcelable;
import com.bytedance.android.live.core.b.a;
import com.bytedance.android.live.schema.CommonParamsParse;
import com.bytedance.android.live.schema.H5ParamsParse;
import com.bytedance.android.live.schema.LynxParamsParse;
import com.bytedance.android.live.schema.convert.HybridTypeParam;
import com.bytedance.android.live.schema.convert.ParamsContext;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: HybridParamsFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u001c\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u001c\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/schema/convert/factory/HybridParamsFactory;", "", "()V", "getCommonParams", "Landroid/os/Parcelable;", "paramsContext", "Lcom/bytedance/android/live/schema/convert/ParamsContext;", "hybridParams", "Lcom/bytedance/android/live/schema/convert/HybridTypeParam;", "getH5Params", "getHybridParams", "getLynxParams", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.i.a.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HybridParamsFactory {

    /* renamed from: a, reason: collision with root package name */
    public static final HybridParamsFactory f4270a = new HybridParamsFactory();

    private HybridParamsFactory() {
    }

    @JvmStatic
    public static final Parcelable a(ParamsContext paramsContext, HybridTypeParam hybridTypeParam) {
        Parcelable c2;
        l.d(hybridTypeParam, "hybridParams");
        int i = b.f4271a[hybridTypeParam.getF4267a().ordinal()];
        if (i == 1) {
            c2 = f4270a.c(paramsContext, hybridTypeParam);
        } else if (i == 2) {
            c2 = f4270a.d(paramsContext, hybridTypeParam);
        } else {
            if (i != 3) {
                throw new kotlin.l();
            }
            c2 = f4270a.b(paramsContext, hybridTypeParam);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("HybridParamsFactory->getHybridParams: ");
        sb.append(c2 != null ? c2.toString() : null);
        a.c("tag_hybrid_parse", sb.toString());
        return c2;
    }

    private final Parcelable b(ParamsContext paramsContext, HybridTypeParam hybridTypeParam) {
        Parcelable a2;
        int i = b.f4272b[hybridTypeParam.getF4268b().ordinal()];
        if (i == 1) {
            a2 = new CommonParamsParse().a(paramsContext);
        } else {
            if (i != 2) {
                throw new kotlin.l();
            }
            a2 = new CommonParamsParse().a(paramsContext, hybridTypeParam.getF4269c());
        }
        StringBuilder sb = new StringBuilder();
        sb.append("HybridParamsFactory->getCommonParams: ");
        sb.append(a2 != null ? a2.toString() : null);
        a.c("tag_hybrid_parse", sb.toString());
        return a2;
    }

    private final Parcelable c(ParamsContext paramsContext, HybridTypeParam hybridTypeParam) {
        Parcelable a2;
        int i = b.f4273c[hybridTypeParam.getF4268b().ordinal()];
        if (i == 1) {
            a2 = new H5ParamsParse().a(paramsContext);
        } else {
            if (i != 2) {
                throw new kotlin.l();
            }
            a2 = new H5ParamsParse().a(paramsContext, hybridTypeParam.getF4269c());
        }
        StringBuilder sb = new StringBuilder();
        sb.append("HybridParamsFactory->getH5Params: ");
        sb.append(a2 != null ? a2.toString() : null);
        a.c("tag_hybrid_parse", sb.toString());
        return a2;
    }

    private final Parcelable d(ParamsContext paramsContext, HybridTypeParam hybridTypeParam) {
        Parcelable a2;
        int i = b.d[hybridTypeParam.getF4268b().ordinal()];
        if (i == 1) {
            a2 = new LynxParamsParse().a(paramsContext);
        } else {
            if (i != 2) {
                throw new kotlin.l();
            }
            a2 = new LynxParamsParse().a(paramsContext, hybridTypeParam.getF4269c());
        }
        StringBuilder sb = new StringBuilder();
        sb.append("HybridParamsFactory->getLynxParams: ");
        sb.append(a2 != null ? a2.toString() : null);
        a.c("tag_hybrid_parse", sb.toString());
        return a2;
    }
}
