package com.android.org.bouncycastle.jce.provider;

import com.android.org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import com.android.org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import com.android.org.bouncycastle.jcajce.provider.config.ProviderConfigurationPermission;
import com.android.org.bouncycastle.jce.spec.ECParameterSpec;
import javax.crypto.spec.DHParameterSpec;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class BouncyCastleProviderConfiguration implements ProviderConfiguration {
    public volatile Object dhDefaultParams;
    public ThreadLocal dhThreadSpec;
    public ThreadLocal ecThreadSpec;
    public static final ProviderConfigurationPermission BC_EC_LOCAL_PERMISSION = new ProviderConfigurationPermission("threadLocalEcImplicitlyCa");
    public static final ProviderConfigurationPermission BC_EC_PERMISSION = new ProviderConfigurationPermission("ecImplicitlyCa");
    public static final ProviderConfigurationPermission BC_DH_LOCAL_PERMISSION = new ProviderConfigurationPermission("threadLocalDhDefaultParams");
    public static final ProviderConfigurationPermission BC_DH_PERMISSION = new ProviderConfigurationPermission("DhDefaultParams");
    public static final ProviderConfigurationPermission BC_EC_CURVE_PERMISSION = new ProviderConfigurationPermission("acceptableEcCurves");
    public static final ProviderConfigurationPermission BC_ADDITIONAL_EC_CURVE_PERMISSION = new ProviderConfigurationPermission("additionalEcParameters");

    public final void setParameter(String str, Object obj) {
        ECParameterSpec eCParameterSpec;
        SecurityManager securityManager = System.getSecurityManager();
        if (str.equals("threadLocalEcImplicitlyCa")) {
            if (securityManager != null) {
                securityManager.checkPermission(BC_EC_LOCAL_PERMISSION);
            }
            if (!(obj instanceof ECParameterSpec) && obj != null) {
                eCParameterSpec = EC5Util.convertSpec((java.security.spec.ECParameterSpec) obj);
            } else {
                eCParameterSpec = (ECParameterSpec) obj;
            }
            if (eCParameterSpec == null) {
                this.ecThreadSpec.remove();
                return;
            } else {
                this.ecThreadSpec.set(eCParameterSpec);
                return;
            }
        }
        if (str.equals("ecImplicitlyCa")) {
            if (securityManager != null) {
                securityManager.checkPermission(BC_EC_PERMISSION);
            }
            if (!(obj instanceof ECParameterSpec) && obj != null) {
                EC5Util.convertSpec((java.security.spec.ECParameterSpec) obj);
                return;
            } else {
                return;
            }
        }
        if (str.equals("threadLocalDhDefaultParams")) {
            if (securityManager != null) {
                securityManager.checkPermission(BC_DH_LOCAL_PERMISSION);
            }
            if (!(obj instanceof DHParameterSpec) && !(obj instanceof DHParameterSpec[]) && obj != null) {
                throw new IllegalArgumentException("not a valid DHParameterSpec");
            }
            if (obj == null) {
                this.dhThreadSpec.remove();
                return;
            } else {
                this.dhThreadSpec.set(obj);
                return;
            }
        }
        if (str.equals("DhDefaultParams")) {
            if (securityManager != null) {
                securityManager.checkPermission(BC_DH_PERMISSION);
            }
            if (!(obj instanceof DHParameterSpec) && !(obj instanceof DHParameterSpec[]) && obj != null) {
                throw new IllegalArgumentException("not a valid DHParameterSpec or DHParameterSpec[]");
            }
            this.dhDefaultParams = obj;
            return;
        }
        if (str.equals("acceptableEcCurves")) {
            if (securityManager != null) {
                securityManager.checkPermission(BC_EC_CURVE_PERMISSION);
            }
        } else if (str.equals("additionalEcParameters")) {
            if (securityManager != null) {
                securityManager.checkPermission(BC_ADDITIONAL_EC_CURVE_PERMISSION);
            }
        }
    }
}
